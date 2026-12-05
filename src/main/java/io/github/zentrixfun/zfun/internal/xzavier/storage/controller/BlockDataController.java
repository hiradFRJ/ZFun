package io.github.zentrixfun.zfun.internal.xzavier.storage.controller;

import io.github.zentrixfun.zfun.internal.norain.api.menu.UniversalMenu;
import io.github.zentrixfun.zfun.internal.norain.api.menu.UniversalMenuPreset;
import io.github.zentrixfun.zfun.internal.norain.utils.InventoryUtil;
import io.github.zentrixfun.zfun.internal.norain.utils.StringUtil;
import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.IDataSourceAdapter;
import io.github.zentrixfun.zfun.internal.xzavier.storage.callback.IAsyncReadCallback;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.DataScope;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.DataType;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.FieldKey;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.RecordKey;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.RecordSet;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.ScopeKey;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.attributes.UniversalBlock;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.attributes.UniversalDataTrait;
import io.github.zentrixfun.zfun.internal.xzavier.storage.event.ZentrixFunChunkDataLoadEvent;
import io.github.zentrixfun.zfun.internal.xzavier.storage.task.DelayedSavingLooperTask;
import io.github.zentrixfun.zfun.internal.xzavier.storage.task.DelayedTask;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.DataUtils;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.InvSnapshot;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.InvStorageUtils;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.LocationUtils;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenu;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenuPreset;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

/**
 * Controller responsible for ZentrixFun block data.
 * <p>
 * Manages all ZentrixFun block data within chunks, including {@link ZentrixFunBlockData} and
 * {@link ZentrixFunUniversalData} records.
 *
 * @author Xzavier0722
 * @author NoRainCity
 */
public class BlockDataController extends ADataController {
    /**
     * Pending delayed write tasks.
     */
    private final Map<LinkedKey, DelayedTask> delayedWriteTasks;
    /**
     * Cached chunk data.
     */
    private final Map<String, ZentrixFunChunkData> loadedChunk;
    /**
     * Cached universal data entries.
     */
    private final Map<UUID, ZentrixFunUniversalData> loadedUniversalData;
    /**
     * Cached block inventory snapshots.
     */
    private final Map<String, InvSnapshot> invSnapshots;
    /**
     * Global controller lock used to guard data loading. See {@link ScopedLock}.
     */
    private final ScopedLock lock;
    /**
     * Flag indicating whether delayed saving is enabled.
     */
    private boolean enableDelayedSaving = false;

    private int delayedSecond = 0;
    private BukkitTask looperTask;
    /** Chunk data load mode configuration. */
    private ChunkDataLoadMode chunkDataLoadMode;

    /**
     * Flag marking whether data loading is currently in progress during initialization.
     */
    BlockDataController() {
        super(DataType.BLOCK_STORAGE);
        delayedWriteTasks = new ConcurrentHashMap<>();
        loadedChunk = new ConcurrentHashMap<>();
        loadedUniversalData = new ConcurrentHashMap<>();
        invSnapshots = new ConcurrentHashMap<>();
        lock = new ScopedLock();
    }

    /**
     * Initializes the data controller.
     *
     * @param dataAdapter    the {@link IDataSourceAdapter} to use
     * @param maxReadThread  maximum number of database read threads
     * @param maxWriteThread maximum number of database write threads
     */
    @Override
    public void init(IDataSourceAdapter<?> dataAdapter, int maxReadThread, int maxWriteThread) {
        super.init(dataAdapter, maxReadThread, maxWriteThread);
        this.chunkDataLoadMode = ZentrixFun.getDatabaseManager().getChunkDataLoadMode();
        initLoadData();
    }

    /**
     * initializeloaddata
     */
    private void initLoadData() {
        switch (chunkDataLoadMode) {
            case LOAD_WITH_CHUNK -> loadLoadedChunks();
            case LOAD_ON_STARTUP -> loadLoadedWorlds();
        }

        Bukkit.getScheduler().runTaskLater(ZentrixFun.instance(), this::loadUniversalRecord, 1);
    }

    /** Loads data for every world that is currently loaded on the server. */
    private void loadLoadedWorlds() {
        Bukkit.getScheduler()
                .runTaskLater(
                        ZentrixFun.instance(),
                        () -> {
                            for (var world : Bukkit.getWorlds()) {
                                loadWorld(world);
                            }
                        },
                        1);
    }

    /** Loads data for every chunk that is already loaded on the server. */
    private void loadLoadedChunks() {
        Bukkit.getScheduler()
                .runTaskLater(
                        ZentrixFun.instance(),
                        () -> {
                            for (var world : Bukkit.getWorlds()) {
                                for (var chunk : world.getLoadedChunks()) {
                                    loadChunk(chunk, false, true);
                                }
                            }
                        },
                        1);
    }

    /**
     * Initializes the delayed saving task.
     *
     * @param p               plugin instance
     * @param delayedSecond   initial delay before the first execution
     * @param forceSavePeriod period in seconds for the forced save
     */
    public void initDelayedSaving(Plugin p, int delayedSecond, int forceSavePeriod) {
        checkDestroy();
        if (delayedSecond < 1 || forceSavePeriod < 1) {
            throw new IllegalArgumentException("save period second must be greater than 0!");
        }
        enableDelayedSaving = true;
        this.delayedSecond = delayedSecond;
        looperTask = Bukkit.getScheduler()
                .runTaskTimerAsynchronously(
                        p,
                        new DelayedSavingLooperTask(
                                forceSavePeriod, () -> new HashMap<>(delayedWriteTasks), delayedWriteTasks::remove),
                        20,
                        20);
    }

    public boolean isDelayedSavingEnabled() {
        return enableDelayedSaving;
    }

    public void setDelayedSavingEnable(boolean isEnable) {
        enableDelayedSaving = isEnable;
    }

    /**
     * Creates a new ZentrixFun block data instance at the given location.
     *
     * @param l    the ZentrixFun block {@link Location}
     * @param sfId the ZentrixFun item ID {@link ZentrixFunItem#getId()}
     * @return the created block data entry
     */
    @Nonnull
    public ZentrixFunBlockData createBlock(Location l, String sfId) {
        checkDestroy();
        var sfItem = ZentrixFunItem.getById(sfId);

        if (sfItem instanceof UniversalBlock) {
            throw new IllegalArgumentException("Cannot create normal block data on UniversalBlock!");
        }

        var re = getChunkDataCache(l.getChunk(), true).createBlockData(l, sfId);
        if (ZentrixFun.getRegistry().getTickerBlocks().contains(sfId)) {
            ZentrixFun.getTickerTask().enableTicker(l);
        }
        return re;
    }

    /**
     * Creates a new universal ZentrixFun data entry.
     * Provides a key-value storage map for downstream use.
     *
     * @param sfId the ZentrixFun item ID {@link ZentrixFunItem#getId()}
     * @return the universal data entry
     */
    @Nonnull
    public ZentrixFunUniversalData createUniversalData(String sfId) {
        return createUniversalData(UUID.randomUUID(), sfId);
    }

    /**
     * Creates a new universal ZentrixFun data entry.
     * Provides a key-value storage map for downstream use.
     *
     * @param uuid the identifier for the universal data
     * @param sfId the ZentrixFun item ID {@link ZentrixFunItem#getId()}
     * @return the universal data entry
     */
    @Nonnull
    public ZentrixFunUniversalData createUniversalData(UUID uuid, String sfId) {
        checkDestroy();

        if (getUniversalDataFromCache(uuid) != null || getUniversalData(uuid) != null) {
            throw new IllegalArgumentException("A universal data with this UUID already exists: " + uuid);
        }

        var uniData = new ZentrixFunUniversalData(uuid, sfId);

        uniData.setIsDataLoaded(true);

        loadedUniversalData.put(uuid, uniData);

        ZentrixFun.getDatabaseManager().getBlockDataController().saveUniversalData(uniData);

        return uniData;
    }

    /**
     * Creates a new universal ZentrixFun block data entry at the given location.
     *
     * @param l    the ZentrixFun block {@link Location}
     * @param sfId the ZentrixFun item ID {@link ZentrixFunItem#getId()}
     * @return the universal block data entry
     */
    @Nonnull
    @ParametersAreNonnullByDefault
    public ZentrixFunUniversalBlockData createUniversalBlock(Location l, String sfId) {
        checkDestroy();

        var uuid = UUID.randomUUID();
        var uniData = new ZentrixFunUniversalBlockData(uuid, sfId, l);

        uniData.setIsDataLoaded(true);

        uniData.initTraits();

        loadedUniversalData.put(uuid, uniData);

        var preset = UniversalMenuPreset.getPreset(sfId);
        if (preset != null) {
            uniData.setMenu(new UniversalMenu(preset, uuid, l));
        }

        if (ZentrixFun.getRegistry().getTickerBlocks().contains(sfId)) {
            ZentrixFun.getTickerTask().enableTicker(l, uuid);
        }

        ZentrixFun.getDatabaseManager().getBlockDataController().saveUniversalData(uniData);

        if (ZentrixFun.getBlockDataService().isTileEntity(l.getBlock().getType())) {
            ZentrixFun.getBlockDataService().updateUniversalDataUUID(l.getBlock(), uniData.getKey());
        }

        uniData.initLastPresent();

        return uniData;
    }

    void saveNewBlock(Location l, String sfId) {
        var lKey = LocationUtils.getLocKey(l);

        var key = new RecordKey(DataScope.BLOCK_RECORD);
        // key.addCondition(FieldKey.LOCATION, lKey);

        var data = new RecordSet();
        data.put(FieldKey.LOCATION, lKey);
        data.put(FieldKey.CHUNK, LocationUtils.getChunkKey(l.getChunk()));
        data.put(FieldKey.ZENTRIXFUN_ID, sfId);

        var scopeKey = new LocationKey(DataScope.NONE, l);
        removeDelayedDataUpdates(scopeKey); // Shouldn't have.. But for safe..
        scheduleWriteTask(scopeKey, key, data, true);
    }

    /**
     * Immediately schedules a save for the provided universal data entry.
     *
     * @param universalData the universal data entry to persist
     */
    void saveUniversalData(ZentrixFunUniversalData universalData) {
        var uuid = universalData.getKey();
        var sfId = universalData.getSfId();
        var traitsStr = StringUtil.getTraitsStr(universalData.getTraits());

        var key = new RecordKey(DataScope.UNIVERSAL_RECORD);

        var data = new RecordSet();
        data.put(FieldKey.UNIVERSAL_UUID, uuid);
        data.put(FieldKey.ZENTRIXFUN_ID, sfId);
        data.put(FieldKey.UNIVERSAL_TRAITS, traitsStr);

        var scopeKey = new UUIDKey(DataScope.NONE, uuid);
        removeDelayedDataUpdates(scopeKey); // Shouldn't have.. But for safe..
        scheduleWriteTask(scopeKey, key, data, true);
    }

    /**
     * Removes any ZentrixFun data stored at the provided location.
     *
     * @param l the target {@link Location}
     */
    public void removeBlock(Location l) {
        checkDestroy();

        var removed = getChunkDataCache(l.getChunk(), true).removeBlockData(l);

        if (removed == null) {
            removeUniversalBlockData(l);

            return;
        }
        // fix issue # 992 # 1099
        invSnapshots.remove(removed.getKey());

        if (!removed.isDataLoaded()) {
            return;
        }

        if (ZentrixFun.getRegistry().getTickerBlocks().contains(removed.getSfId())) {
            ZentrixFun.getTickerTask().disableTicker(l);
        }

        var menu = removed.getBlockMenu();
        if (menu != null) {
            menu.lock();
        }
    }

    /**
     * Removes the ZentrixFun block data stored at the given location.
     *
     * @param l the block {@link Location}
     */
    public void removeBlockData(Location l) {
        checkDestroy();

        var removed = getChunkDataCache(l.getChunk(), true).removeBlockData(l);

        if (removed == null || !removed.isDataLoaded()) {
            return;
        }

        var menu = removed.getBlockMenu();
        if (menu != null) {
            InventoryUtil.closeInventory(menu.toInventory());
        }

        if (ZentrixFun.getRegistry().getTickerBlocks().contains(removed.getSfId())) {
            ZentrixFun.getTickerTask().disableTicker(l);
        }
    }

    /**
     * Removes the universal block data associated with the given location, if present.
     *
     * @param l the block {@link Location}
     */
    public void removeUniversalBlockData(Location l) {
        checkDestroy();

        var toRemove = getUniversalBlockDataFromCache(l);

        if (toRemove.isEmpty()) {
            return;
        }

        removeUniversalBlockData(toRemove.get().getUUID());
    }

    /**
     * Removes the universal block data associated with the provided UUID.
     *
     * @param uuid the universal block data identifier
     */
    public void removeUniversalBlockData(UUID uuid) {
        checkDestroy();

        var toRemove = loadedUniversalData.get(uuid);

        if (toRemove == null) {
            return;
        }

        if (!toRemove.isDataLoaded()) {
            return;
        }

        toRemove.setPendingRemove(true);

        if (toRemove instanceof ZentrixFunUniversalBlockData ubd) {
            ubd.setPendingRemove(true);

            var menu = ubd.getMenu();
            if (menu != null) {
                menu.lock();
            }

            removeUniversalBlockDirectly(uuid);

            if (ZentrixFun.getRegistry().getTickerBlocks().contains(toRemove.getSfId())) {
                ZentrixFun.getTickerTask().disableTicker(ubd.getLastPresent().toLocation());
            }
        }

        loadedUniversalData.remove(uuid);
    }

    void removeBlockDirectly(Location l) {
        checkDestroy();
        var scopeKey = new LocationKey(DataScope.NONE, l);
        removeDelayedDataUpdates(scopeKey);

        var key = new RecordKey(DataScope.BLOCK_RECORD);
        key.addCondition(FieldKey.LOCATION, LocationUtils.getLocKey(l));
        scheduleDeleteTask(scopeKey, key, true);
    }

    void removeUniversalBlockDirectly(UUID uuid) {
        checkDestroy();
        var scopeKey = new UUIDKey(DataScope.NONE, uuid);
        removeDelayedDataUpdates(scopeKey);

        var key = new RecordKey(DataScope.UNIVERSAL_RECORD);
        key.addCondition(FieldKey.UNIVERSAL_UUID, uuid.toString());
        scheduleDeleteTask(scopeKey, key, true);
    }

    /**
     * Get zentrixfun block data at specific location
     *
     * @param l zentrixfun block location {@link Location}
     * @return {@link ZentrixFunBlockData}
     */
    @Nullable @ParametersAreNonnullByDefault
    public ZentrixFunBlockData getBlockData(Location l) {
        checkDestroy();
        if (chunkDataLoadMode.readCacheOnly()) {
            return getBlockDataFromCache(l);
        }
        var chunkData = getChunkDataCache(l, false);
        // fix issue #935
        if (chunkData != null) {
            var lKey = LocationUtils.getLocKey(l);
            var re = chunkData.getBlockCacheInternal(lKey);
            if (re != null || chunkData.hasBlockCache(lKey) || chunkData.isDataLoaded()) {
                return re;
            }
        }

        return loadBlockData(l);
    }

    private ZentrixFunBlockData loadBlockData(Location l) {
        var lKey = LocationUtils.getLocKey(l);
        var key = new RecordKey(DataScope.BLOCK_RECORD);
        key.addCondition(FieldKey.LOCATION, lKey);
        key.addField(FieldKey.ZENTRIXFUN_ID);

        var result = getData(key);
        var re =
                result.isEmpty() ? null : new ZentrixFunBlockData(l, result.get(0).get(FieldKey.ZENTRIXFUN_ID));
        if (re != null) {
            // fix issue #935
            ZentrixFunChunkData chunkData = getChunkDataCache(l, true);
            chunkData.addBlockCacheInternal(re, false);
            re = chunkData.getBlockCacheInternal(lKey);
        }
        return re;
    }

    public CompletableFuture<ZentrixFunBlockData> getBlockDataAsync(Location l) {
        checkDestroy();
        if (chunkDataLoadMode.readCacheOnly()) {
            return CompletableFuture.completedFuture(getBlockDataFromCache(l));
        }

        var chunkData = getChunkDataCache(l, false);
        // fix issue #935
        if (chunkData != null) {
            var lKey = LocationUtils.getLocKey(l);
            var re = chunkData.getBlockCacheInternal(lKey);
            if (re != null || chunkData.hasBlockCache(lKey) || chunkData.isDataLoaded()) {
                return CompletableFuture.completedFuture(re);
            }
        }
        return CompletableFuture.supplyAsync(() -> loadBlockData(l), this.readExecutor);
    }

    /**
     * Get zentrixfun block data at specific location asynchronous
     *
     * @param l        zentrixfun block location {@link Location}
     * @param callback operation when block data fetched {@link IAsyncReadCallback}
     */
    public void getBlockDataAsync(Location l, IAsyncReadCallback<ZentrixFunBlockData> callback) {
        scheduleReadTask(() -> invokeCallback(callback, getBlockData(l)));
    }

    /**
     * Get zentrixfun block data at specific location from cache
     *
     * @param l zentrixfun block location {@link Location}
     * @return {@link ZentrixFunBlockData}
     */
    public ZentrixFunBlockData getBlockDataFromCache(Location l) {
        return getBlockDataFromCache(LocationUtils.getChunkKey(l), LocationUtils.getLocKey(l));
    }

    /**
     * Loads {@link ZentrixFunUniversalData} from the database.
     */
    @Nullable public ZentrixFunUniversalData getUniversalData(@Nonnull UUID uuid) {
        checkDestroy();

        var key = new RecordKey(DataScope.UNIVERSAL_RECORD);
        key.addCondition(FieldKey.UNIVERSAL_UUID, uuid.toString());
        key.addField(FieldKey.ZENTRIXFUN_ID);
        key.addField(FieldKey.UNIVERSAL_TRAITS);

        var result = getData(key);

        if (result.isEmpty()) {
            return null;
        }

        var traits = StringUtil.getTraitsFromStr(result.get(0).get(FieldKey.UNIVERSAL_TRAITS));

        if (traits.contains(UniversalDataTrait.BLOCK)) {
            var ubd = new ZentrixFunUniversalBlockData(uuid, result.get(0).get(FieldKey.ZENTRIXFUN_ID));
            traits.forEach(ubd::addTrait);
            return ubd;
        } else {
            return new ZentrixFunUniversalData(uuid, result.get(0).get(FieldKey.ZENTRIXFUN_ID), traits);
        }
    }

    /**
     * Get zentrixfun universal data
     *
     * @param uuid universal data uuid {@link UUID}
     */
    @Nullable public ZentrixFunUniversalBlockData getUniversalBlockData(@Nonnull UUID uuid) {
        ZentrixFunUniversalData universalData = getUniversalData(uuid);

        if (universalData instanceof ZentrixFunUniversalBlockData ubd) {
            return ubd;
        } else {
            return null;
        }
    }

    /**
     * Get zentrixfun universal data asynchronous
     *
     * @param uuid     universal data uuid {@link UUID}
     * @param callback operation when block data fetched {@link IAsyncReadCallback}
     */
    public void getUniversalBlockData(@Nonnull UUID uuid, IAsyncReadCallback<ZentrixFunUniversalBlockData> callback) {
        scheduleReadTask(() -> invokeCallback(callback, getUniversalBlockData(uuid)));
    }

    /**
     * Retrieves {@link ZentrixFunUniversalData} from the cache.
     *
     * @param uuid universal data UUID
     * @return the cached {@link ZentrixFunUniversalData}
     */
    @Nullable public ZentrixFunUniversalData getUniversalDataFromCache(@Nonnull UUID uuid) {
        checkDestroy();

        return loadedUniversalData.get(uuid);
    }

    /**
     * Get zentrixfun universal data from cache
     *
     * @param uuid universal data uuid {@link UUID}
     */
    @Nullable public ZentrixFunUniversalBlockData getUniversalBlockDataFromCache(@Nonnull UUID uuid) {
        var cache = getUniversalDataFromCache(uuid);

        if (cache instanceof ZentrixFunUniversalBlockData ubd) {
            return ubd;
        } else {
            return null;
        }
    }

    /**
     * Get zentrixfun universal data from cache by location
     *
     * @param l ZentrixFun block location {@link Location}
     */
    public Optional<ZentrixFunUniversalBlockData> getUniversalBlockDataFromCache(@Nonnull Location l) {
        checkDestroy();

        for (ZentrixFunUniversalData uniData : loadedUniversalData.values()) {
            if (uniData instanceof ZentrixFunUniversalBlockData ubd) {
                if (!ubd.isDataLoaded() || ubd.getLastPresent() == null) {
                    continue;
                }

                if (l.equals(ubd.getLastPresent().toLocation())) {
                    return Optional.of(ubd);
                }
            }
        }

        return Optional.empty();
    }

    /**
     * @deprecated use {@link #move(ZentrixFunBlockData, Location)} instead
     */
    @Deprecated(forRemoval = true)
    public void setBlockDataLocation(ZentrixFunBlockData blockData, Location target) {
        move(blockData, target);
    }

    /**
     * Move block data to specific location
     * <p>
     * Similar to original BlockStorage#move.
     *
     * @param data   the block data {@link ZentrixFunBlockData} need to move
     * @param target move target {@link Location}
     */
    public void move(AZentrixFunDataContainer data, Location target) {
        if (data instanceof ZentrixFunBlockData blockData) {
            move(blockData, target);
        } else if (data instanceof ZentrixFunUniversalBlockData universalBlockData) {
            move(universalBlockData, target);
        }
    }

    private void move(ZentrixFunBlockData blockData, Location target) {
        if (LocationUtils.isSameLoc(blockData.getLocation(), target)) {
            return;
        }

        var hasTicker = false;

        if (blockData.isDataLoaded() && ZentrixFun.getRegistry().getTickerBlocks().contains(blockData.getSfId())) {
            ZentrixFun.getTickerTask().disableTicker(blockData.getLocation());
            hasTicker = true;
        }

        BlockMenu menu = null;

        if (blockData.isDataLoaded() && blockData.getBlockMenu() != null) {
            menu = blockData.getBlockMenu();
            menu.lock();
        }

        try {
            var chunk = blockData.getLocation().getChunk();
            var chunkData = getChunkDataCache(chunk, false);
            if (chunkData != null) {
                chunkData.removeBlockDataCacheInternal(blockData.getKey());
            }

            var newBlockData = new ZentrixFunBlockData(target, blockData);
            var key = new RecordKey(DataScope.BLOCK_RECORD);
            if (LocationUtils.isSameChunk(blockData.getLocation().getChunk(), target.getChunk())) {
                if (chunkData == null) {
                    chunkData = getChunkDataCache(chunk, true);
                }
                key.addField(FieldKey.CHUNK);
            } else {
                chunkData = getChunkDataCache(target.getChunk(), true);
            }

            chunkData.addBlockCacheInternal(newBlockData, true);

            if (menu != null) {
                newBlockData.setBlockMenu(new BlockMenu(menu.getPreset(), target, menu.getInventory()));
            }

            key.addField(FieldKey.LOCATION);
            key.addCondition(FieldKey.LOCATION, blockData.getKey());

            var data = new RecordSet();
            data.put(FieldKey.LOCATION, newBlockData.getKey());
            data.put(FieldKey.CHUNK, chunkData.getKey());
            data.put(FieldKey.ZENTRIXFUN_ID, blockData.getSfId());
            var scopeKey = new LocationKey(DataScope.NONE, blockData.getLocation());
            synchronized (delayedWriteTasks) {
                var it = delayedWriteTasks.entrySet().iterator();
                while (it.hasNext()) {
                    var next = it.next();
                    if (scopeKey.equals(next.getKey().getParent())) {
                        next.getValue().runUnsafely();
                        it.remove();
                    }
                }
            }

            scheduleWriteTask(scopeKey, key, data, true);

            if (hasTicker) {
                ZentrixFun.getTickerTask().enableTicker(target);
            }
        } finally {
            if (menu != null) {
                menu.unlock();
            }
        }
    }

    private void move(ZentrixFunUniversalBlockData uniData, Location target) {
        var loc = uniData.getLastPresent().toLocation();

        if (LocationUtils.isSameLoc(loc, target)) {
            return;
        }

        var hasTicker = false;

        if (uniData.isDataLoaded() && ZentrixFun.getRegistry().getTickerBlocks().contains(uniData.getSfId())) {
            ZentrixFun.getTickerTask().disableTicker(loc);
            hasTicker = true;
        }

        UniversalMenu menu = null;

        if (uniData.isDataLoaded() && uniData.getMenu() != null) {
            menu = uniData.getMenu();
            menu.lock();
        }

        try {
            uniData.setLastPresent(target);

            ZentrixFun.getBlockDataService()
                    .updateUniversalDataUUID(
                            target.getBlock(), uniData.getUUID().toString());

            if (menu != null) {
                menu.update(target);
            }

            if (hasTicker) {
                ZentrixFun.getTickerTask().enableTicker(target, uniData.getUUID());
            }
        } finally {
            if (menu != null) {
                menu.unlock();
            }
        }
    }

    private ZentrixFunBlockData getBlockDataFromCache(String cKey, String lKey) {
        checkDestroy();
        var chunkData = loadedChunk.get(cKey);
        return chunkData == null ? null : chunkData.getBlockCacheInternal(lKey);
    }

    public void loadChunk(Chunk chunk, boolean isNewChunk) {
        loadChunk(chunk, isNewChunk, false);
    }

    public void loadChunk(Chunk chunk, boolean isNewChunk, boolean forceReadData) {
        checkDestroy();
        var chunkData = getChunkDataCache(chunk, true);
        // what if the database already contains data here but the WORLD CHUNK is newly generated

        // escape all return if forceRead Flag is true
        if (forceReadData) {
            if (chunkDataLoadMode.readCacheOnly()) {
                // if readCache only , then all the chunkData get from cache is DataLoaded
                // since we removed initLoading, so we set DataLoad false here, so it will trigger the loadChunkData
                chunkData.setIsDataLoaded(false);
            }
            // else force loading, escape all returns
        } else {
            // not force loading
            if (isNewChunk) {
                chunkData.setIsDataLoaded(true);
                Bukkit.getPluginManager().callEvent(new ZentrixFunChunkDataLoadEvent(chunkData));
                return;
            }

            if (chunkData.isDataLoaded()) {
                return;
            }
        }

        loadChunkData(chunkData);

    // Load block data grouped by chunk

        var key = new RecordKey(DataScope.BLOCK_RECORD);
        key.addField(FieldKey.LOCATION);
        key.addField(FieldKey.ZENTRIXFUN_ID);
        key.addCondition(FieldKey.CHUNK, chunkData.getKey());

        getData(key).forEach(block -> {
            var lKey = block.get(FieldKey.LOCATION);
            var sfId = block.get(FieldKey.ZENTRIXFUN_ID);
            var sfItem = ZentrixFunItem.getById(sfId);
            if (sfItem == null) {
                return;
            }

            var cache = getBlockDataFromCache(chunkData.getKey(), lKey);
            var blockData = cache == null ? new ZentrixFunBlockData(LocationUtils.toLocation(lKey), sfId) : cache;
            chunkData.addBlockCacheInternal(blockData, false);

            if (sfItem.loadDataByDefault()) {
                scheduleReadTask(() -> loadBlockData(blockData));
            }
        });

        Bukkit.getPluginManager().callEvent(new ZentrixFunChunkDataLoadEvent(chunkData));
    }

    public void loadWorld(World world) {
        var start = System.currentTimeMillis();
        var worldName = world.getName();
        logger.log(Level.INFO, "Loading ZentrixFun block data for world {0}...", worldName);
        var chunkKeys = new HashSet<String>();
        var key = new RecordKey(DataScope.CHUNK_DATA);
        key.addField(FieldKey.CHUNK);
        key.addCondition(FieldKey.CHUNK, worldName + ";%");
        getData(key, true).forEach(data -> chunkKeys.add(data.get(FieldKey.CHUNK)));

        key = new RecordKey(DataScope.BLOCK_RECORD);
        key.addField(FieldKey.CHUNK);
        key.addCondition(FieldKey.CHUNK, world.getName() + ";%");
        getData(key, true).forEach(data -> chunkKeys.add(data.get(FieldKey.CHUNK)));

        chunkKeys.forEach(cKey -> loadChunk(LocationUtils.toChunk(world, cKey), false, true));
        logger.log(
                Level.INFO, "World {0} data loaded in {1}ms", new Object[] {worldName, (System.currentTimeMillis() - start)});
    }

    public void loadUniversalRecord() {
        var uniKey = new RecordKey(DataScope.UNIVERSAL_RECORD);
        uniKey.addField(FieldKey.UNIVERSAL_UUID);
        uniKey.addField(FieldKey.ZENTRIXFUN_ID);
        uniKey.addField(FieldKey.UNIVERSAL_TRAITS);

        var uniRecord = getData(uniKey);

        uniRecord.forEach(data -> {
            var sfId = data.get(FieldKey.ZENTRIXFUN_ID);
            var sfItem = ZentrixFunItem.getById(sfId);

            if (sfItem == null) {
                return;
            }

            var uuid = data.getUUID(FieldKey.UNIVERSAL_UUID);
            var traitsData = data.get(FieldKey.UNIVERSAL_TRAITS);
            var traits = new HashSet<UniversalDataTrait>();

            // Read trait(s) of universal data
            if (traitsData != null && !traitsData.isBlank()) {
                for (String traitStr : traitsData.split(",")) {
                    try {
                        traits.add(UniversalDataTrait.valueOf(traitStr.toUpperCase()));
                    } catch (IllegalArgumentException e) {
                        logger.log(Level.WARNING, "Invalid trait '{0}' for universal data {1}.", new Object[] {
                            traitStr, uuid
                        });
                    }
                }
            }

            var uniData = traits.contains(UniversalDataTrait.BLOCK)
                    ? new ZentrixFunUniversalBlockData(uuid, sfId)
                    : new ZentrixFunUniversalData(uuid, sfId);

            traits.forEach(uniData::addTrait);

            scheduleReadTask(() -> loadUniversalData(uniData));
        });
    }

    private void loadChunkData(ZentrixFunChunkData chunkData) {
        if (chunkData.isDataLoaded()) {
            return;
        }
        var key = new RecordKey(DataScope.CHUNK_DATA);
        key.addField(FieldKey.DATA_KEY);
        key.addField(FieldKey.DATA_VALUE);
        key.addCondition(FieldKey.CHUNK, chunkData.getKey());

        lock.lock(key);
        try {
            if (chunkData.isDataLoaded()) {
                return;
            }
            getData(key)
                    .forEach(data -> chunkData.setCacheInternal(
                            data.get(FieldKey.DATA_KEY),
                            DataUtils.blockDataDebase64(data.get(FieldKey.DATA_VALUE)),
                            false));
            chunkData.setIsDataLoaded(true);
        } finally {
            lock.unlock(key);
        }
    }

    public void loadBlockData(ZentrixFunBlockData blockData) {
        if (blockData.isDataLoaded()) {
            return;
        }
        var key = new RecordKey(DataScope.BLOCK_DATA);
        key.addCondition(FieldKey.LOCATION, blockData.getKey());
        key.addField(FieldKey.DATA_KEY);
        key.addField(FieldKey.DATA_VALUE);

        lock.lock(key);
        try {
            if (blockData.isDataLoaded()) {
                return;
            }

            var sfItem = ZentrixFunItem.getById(blockData.getSfId());
            var universal = sfItem instanceof UniversalBlock;

            var kvData = getData(key);

            var menuKey = new RecordKey(DataScope.BLOCK_INVENTORY);
            menuKey.addCondition(FieldKey.LOCATION, blockData.getKey());
            menuKey.addField(FieldKey.INVENTORY_SLOT);
            menuKey.addField(FieldKey.INVENTORY_ITEM);

            var invData = getData(menuKey);

            if (universal) {
                migrateUniversalData(blockData.getLocation(), blockData.getSfId(), kvData, invData);
            } else {
                kvData.forEach(recordSet -> blockData.setCacheInternal(
                        recordSet.get(FieldKey.DATA_KEY),
                        DataUtils.blockDataDebase64(recordSet.get(FieldKey.DATA_VALUE)),
                        false));

                blockData.setIsDataLoaded(true);

                var menuPreset = BlockMenuPreset.getPreset(blockData.getSfId());

                if (menuPreset != null) {
                    var inv = new ItemStack[54];

                    for (RecordSet record : invData) {
                        var slot = record.getInt(FieldKey.INVENTORY_SLOT);

                        try {
                            inv[slot] = record.getItemStack(FieldKey.INVENTORY_ITEM);
                        } catch (Exception ex) {
                            inv[slot] = null;
                            ZentrixFun.logger()
                                    .log(
                                            Level.SEVERE,
                                            "加载目标物品失败, 请检查实际数据 ["
                                                    + LocationUtils.locationToString(blockData.getLocation()) + ":"
                                                    + slot + "]",
                                            ex);
                        }
                    }

                    blockData.setBlockMenu(new BlockMenu(menuPreset, blockData.getLocation(), inv));

                    var content = blockData.getMenuContents();
                    if (content != null) {
                        invSnapshots.put(blockData.getKey(), new InvSnapshot(content));
                    }
                }
            }

            if (sfItem != null && sfItem.isTicking()) {
                ZentrixFun.getTickerTask().enableTicker(blockData.getLocation());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load block data: " + blockData.getKey(), e);
        } finally {
            lock.unlock(key);
        }
    }

    public void loadDataAsync(AZentrixFunDataContainer container, IAsyncReadCallback<AZentrixFunDataContainer> callback) {
        scheduleReadTask(() -> {
            if (container instanceof ZentrixFunBlockData blockData) {
                loadBlockData(blockData);
            } else if (container instanceof ZentrixFunUniversalData uniData) {
                loadUniversalData(uniData);
            }

            invokeCallback(callback, container);
        });
    }

    public void loadBlockDataAsync(ZentrixFunBlockData blockData, IAsyncReadCallback<ZentrixFunBlockData> callback) {
        scheduleReadTask(() -> {
            loadBlockData(blockData);
            invokeCallback(callback, blockData);
        });
    }

    public void loadBlockDataAsync(
            List<ZentrixFunBlockData> blockDataList, IAsyncReadCallback<List<ZentrixFunBlockData>> callback) {
        scheduleReadTask(() -> blockDataList.forEach(this::loadBlockData));
        invokeCallback(callback, blockDataList);
    }

    @ParametersAreNonnullByDefault
    public void loadUniversalData(ZentrixFunUniversalData uniData) {
        if (uniData.isDataLoaded()) {
            return;
        }

    // Build query conditions for universal data key-value storage
        var key = new RecordKey(DataScope.UNIVERSAL_DATA);
        key.addCondition(FieldKey.UNIVERSAL_UUID, uniData.getKey());
        key.addField(FieldKey.DATA_KEY);
        key.addField(FieldKey.DATA_VALUE);

        lock.lock(key);

        try {
            if (uniData.isDataLoaded()) {
                return;
            }

            getData(key)
                    .forEach(recordSet -> uniData.setCacheInternal(
                            recordSet.get(FieldKey.DATA_KEY),
                            DataUtils.blockDataDebase64(recordSet.get(FieldKey.DATA_VALUE)),
                            false));

            uniData.setIsDataLoaded(true);

            loadedUniversalData.putIfAbsent(uniData.getUUID(), uniData);

            if (uniData instanceof ZentrixFunUniversalBlockData ubd) {
                if (ubd.hasTrait(UniversalDataTrait.BLOCK)) {
                    // Initialize the last known location
                    var lStr = ubd.getData(UniversalDataTrait.BLOCK.getReservedKey());

                    if (lStr != null && !lStr.isBlank()) {
                        ubd.setLastPresent(LocationUtils.toLocation(lStr));
                    }

                    var sfItem = ZentrixFunItem.getById(ubd.getSfId());

                    if (sfItem != null && sfItem.isTicking() && ubd.getLastPresent() != null) {
                        ZentrixFun.getTickerTask()
                                .enableTicker(ubd.getLastPresent().toLocation(), ubd.getUUID());
                    }
                }
            }

            if (uniData.hasTrait(UniversalDataTrait.INVENTORY)) {
                // Load menu contents
                var menuPreset = UniversalMenuPreset.getPreset(uniData.getSfId());
                if (menuPreset != null) {
                    var menuKey = new RecordKey(DataScope.UNIVERSAL_INVENTORY);
                    menuKey.addCondition(FieldKey.UNIVERSAL_UUID, uniData.getKey());
                    menuKey.addField(FieldKey.INVENTORY_SLOT);
                    menuKey.addField(FieldKey.INVENTORY_ITEM);

                    var inv = new ItemStack[54];

                    for (RecordSet recordSet : getData(menuKey)) {
                        var slot = recordSet.getInt(FieldKey.INVENTORY_SLOT);
                        try {
                            inv[slot] = recordSet.getItemStack(FieldKey.INVENTORY_ITEM);
                        } catch (Exception ex) {
                            inv[slot] = null;
                            ZentrixFun.logger()
                                    .log(Level.SEVERE, "加载目标物品失败, 请检查实际数据 [" + uniData.getKey() + ":" + slot + "]", ex);
                        }
                    }

                    Location location = null;

                    if (uniData instanceof ZentrixFunUniversalBlockData ubd && ubd.hasTrait(UniversalDataTrait.BLOCK)) {
                        if (ubd.getLastPresent() != null) {
                            location = ubd.getLastPresent().toLocation();
                        }
                    }

                    uniData.setMenu(new UniversalMenu(menuPreset, uniData.getUUID(), location, inv));

                    var content = uniData.getMenuContents();

                    if (content != null) {
                        invSnapshots.put(uniData.getKey(), new InvSnapshot(content));
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load universal data: " + uniData.getKey(), e);
        } finally {
            lock.unlock(key);
        }
    }

    @ParametersAreNonnullByDefault
    public void loadUniversalDataAsync(
            ZentrixFunUniversalData uniData, IAsyncReadCallback<ZentrixFunUniversalData> callback) {
        scheduleReadTask(() -> {
            loadUniversalData(uniData);
            invokeCallback(callback, uniData);
        });
    }

    public ZentrixFunChunkData getChunkData(Chunk chunk) {
        checkDestroy();
        loadChunk(chunk, false);
        return getChunkDataCache(chunk, false);
    }

    public CompletableFuture<ZentrixFunChunkData> getChunkDataAsync(Chunk chunk) {
        checkDestroy();
        ZentrixFunChunkData cdata = getChunkDataCache(chunk, true);
        if (cdata.isDataLoaded()) {
            return CompletableFuture.completedFuture(cdata);
        }
        return CompletableFuture.runAsync(() -> loadChunk(chunk, false), readExecutor)
                .thenApply((v) -> getChunkDataCache(chunk, false));
    }

    public void getChunkDataAsync(Chunk chunk, IAsyncReadCallback<ZentrixFunChunkData> callback) {
        scheduleReadTask(() -> invokeCallback(callback, getChunkData(chunk)));
    }

    public void saveAllBlockInventories() {
        var chunks = new HashSet<>(loadedChunk.values());
        chunks.forEach(chunk -> chunk.getAllCacheInternal().forEach(block -> {
            if (block.isPendingRemove() || !block.isDataLoaded()) {
                return;
            }
            var menu = block.getBlockMenu();
            if (menu == null || !menu.isDirty()) {
                return;
            }

            saveBlockInventory(block);
        }));
    }

    public void saveAllUniversalInventories() {
        var uniData = new HashSet<>(loadedUniversalData.values());
        uniData.forEach(data -> {
            if (data.isPendingRemove() || !data.isDataLoaded()) {
                return;
            }
            var menu = data.getMenu();
            if (menu == null || !menu.isDirty()) {
                return;
            }

            saveUniversalInventory(data);
        });
    }

    public void saveBlockInventory(ZentrixFunBlockData blockData) {
        var newInv = blockData.getMenuContents();
        InvSnapshot lastSave;
        if (newInv == null) {
            lastSave = invSnapshots.remove(blockData.getKey());
            if (lastSave == null) {
                return;
            }
        } else {
            lastSave = invSnapshots.put(blockData.getKey(), new InvSnapshot(newInv));
        }

        var changed = InvStorageUtils.getChangedSlots(lastSave, newInv);
        if (changed.isEmpty()) {
            return;
        }

        changed.forEach(slot -> saveBlockInventorySlot(blockData, slot));
    }

    public void saveBlockInventorySlot(ZentrixFunBlockData blockData, int slot) {
        scheduleDelayedBlockInvUpdate(blockData, slot);
    }

    public Set<ZentrixFunChunkData> getAllLoadedChunkData() {
        return new HashSet<>(loadedChunk.values());
    }

    public void removeAllDataInChunk(Chunk chunk) {
        var cKey = LocationUtils.getChunkKey(chunk);
        var cache = loadedChunk.remove(cKey);

        if (cache != null && cache.isDataLoaded()) {
            cache.getAllBlockData().forEach(this::clearBlockCacheAndTasks);
        }
        deleteChunkAndBlockDataDirectly(cKey);
    }

    public void removeAllDataInChunkAsync(Chunk chunk, Runnable onFinishedCallback) {
        scheduleWriteTask(() -> {
            removeAllDataInChunk(chunk);
            onFinishedCallback.run();
        });
    }

    public void removeAllDataInWorld(World world) {
        // 1. remove block cache
        var loadedBlockData = new HashSet<ZentrixFunBlockData>();
        for (var chunkData : getAllLoadedChunkData(world)) {
            loadedBlockData.addAll(chunkData.getAllBlockData());
            chunkData.removeAllCacheInternal();
        }

        // 2. remove ticker and delayed tasks
        loadedBlockData.forEach(this::clearBlockCacheAndTasks);

        // 3. remove from database
        var prefix = world.getName() + ";";
        deleteChunkAndBlockDataDirectly(prefix + "%");

        // 4. remove chunk cache
        loadedChunk.entrySet().removeIf(entry -> entry.getKey().startsWith(prefix));
    }

    public void removeAllDataInWorldAsync(World world, Runnable onFinishedCallback) {
        scheduleWriteTask(() -> {
            removeAllDataInWorld(world);
            onFinishedCallback.run();
        });
    }

    public void saveUniversalInventory(@Nonnull ZentrixFunUniversalData universalData) {
        var universalID = universalData.getUUID();

        var currentInv = universalData.getMenuContents();
        InvSnapshot lastSave;

        if (currentInv == null) {
            lastSave = invSnapshots.remove(universalID.toString());
            if (lastSave == null) {
                return;
            }
        } else {
            lastSave = invSnapshots.put(universalID.toString(), new InvSnapshot(currentInv));
        }

        var changed = InvStorageUtils.getChangedSlots(lastSave, currentInv);
        if (changed.isEmpty()) {
            return;
        }

        changed.forEach(slot -> scheduleDelayedUniversalInvUpdate(universalData, slot));
    }

    public Set<ZentrixFunChunkData> getAllLoadedChunkData(World world) {
        var prefix = world.getName() + ";";
        var re = new HashSet<ZentrixFunChunkData>();
        loadedChunk.forEach((k, v) -> {
            if (k.startsWith(prefix)) {
                re.add(v);
            }
        });
        return re;
    }

    public void removeFromAllChunkInWorld(World world, String key) {
        var req = new RecordKey(DataScope.CHUNK_DATA);
        req.addCondition(FieldKey.CHUNK, world.getName() + ";%");
        req.addCondition(FieldKey.DATA_KEY, key);
        deleteData(req);
        getAllLoadedChunkData(world).forEach(data -> data.removeData(key));
    }

    public void removeFromAllChunkInWorldAsync(World world, String key, Runnable onFinishedCallback) {
        scheduleWriteTask(() -> {
            removeFromAllChunkInWorld(world, key);
            onFinishedCallback.run();
        });
    }

    private void scheduleDelayedBlockInvUpdate(ZentrixFunBlockData blockData, int slot) {
        var scopeKey = new LocationKey(DataScope.NONE, blockData.getLocation());
        var reqKey = new RecordKey(DataScope.BLOCK_INVENTORY);
        reqKey.addCondition(FieldKey.LOCATION, blockData.getKey());
        reqKey.addCondition(FieldKey.INVENTORY_SLOT, slot + "");
        reqKey.addField(FieldKey.INVENTORY_ITEM);

        if (enableDelayedSaving) {
            scheduleDelayedUpdateTask(
                    new LinkedKey(scopeKey, reqKey),
                    () -> scheduleBlockInvUpdate(
                            scopeKey, reqKey, blockData.getKey(), blockData.getMenuContents(), slot));
        } else {
            scheduleBlockInvUpdate(scopeKey, reqKey, blockData.getKey(), blockData.getMenuContents(), slot);
        }
    }

    private void scheduleBlockInvUpdate(ScopeKey scopeKey, RecordKey reqKey, String lKey, ItemStack[] inv, int slot) {
        var item = inv != null && slot < inv.length ? inv[slot] : null;

        if (item == null) {
            scheduleDeleteTask(scopeKey, reqKey, true);
        } else {
            try {
                var data = new RecordSet();
                data.put(FieldKey.LOCATION, lKey);
                data.put(FieldKey.INVENTORY_SLOT, slot + "");
                data.put(FieldKey.INVENTORY_ITEM, item);
                scheduleWriteTask(scopeKey, reqKey, data, true);
            } catch (IllegalArgumentException e) {
                ZentrixFun.logger().log(Level.WARNING, e.getMessage());
            }
        }
    }

    /**
     * Save universal inventory by async way
     *
     * @param ubd  {@link ZentrixFunUniversalBlockData}
     * @param slot updated item slot
     */
    private void scheduleDelayedUniversalInvUpdate(ZentrixFunUniversalData ubd, int slot) {
        var scopeKey = new UUIDKey(DataScope.NONE, ubd.getKey());
        var reqKey = new RecordKey(DataScope.UNIVERSAL_INVENTORY);
        reqKey.addCondition(FieldKey.UNIVERSAL_UUID, ubd.getKey());
        reqKey.addCondition(FieldKey.INVENTORY_SLOT, slot + "");
        reqKey.addField(FieldKey.INVENTORY_ITEM);

        if (enableDelayedSaving) {
            scheduleDelayedUpdateTask(
                    new LinkedKey(scopeKey, reqKey),
                    () -> scheduleUniversalInvUpdate(scopeKey, reqKey, ubd.getKey(), ubd.getMenuContents(), slot));
        } else {
            scheduleUniversalInvUpdate(scopeKey, reqKey, ubd.getKey(), ubd.getMenuContents(), slot);
        }
    }

    private void scheduleUniversalInvUpdate(
            ScopeKey scopeKey, RecordKey reqKey, String uuid, ItemStack[] inv, int slot) {
        var item = inv != null && slot < inv.length ? inv[slot] : null;

        if (item == null) {
            scheduleDeleteTask(scopeKey, reqKey, true);
        } else {
            try {
                var data = new RecordSet();
                data.put(FieldKey.UNIVERSAL_UUID, uuid);
                data.put(FieldKey.INVENTORY_SLOT, slot + "");
                data.put(FieldKey.INVENTORY_ITEM, item);
                scheduleWriteTask(scopeKey, reqKey, data, true);
            } catch (IllegalArgumentException e) {
                ZentrixFun.logger().log(Level.WARNING, e.getMessage());
            }
        }
    }

    @Override
    public void shutdown() {
        saveAllBlockInventories();
        saveAllUniversalInventories();
        if (enableDelayedSaving) {
            looperTask.cancel();
            executeAllDelayedTasks();
        }
        super.shutdown();
    }

    void scheduleDelayedBlockDataUpdate(ZentrixFunBlockData blockData, String key) {
        var scopeKey = new LocationKey(DataScope.NONE, blockData.getLocation());
        var reqKey = new RecordKey(DataScope.BLOCK_DATA);
        reqKey.addCondition(FieldKey.LOCATION, blockData.getKey());
        reqKey.addCondition(FieldKey.DATA_KEY, key);
        if (enableDelayedSaving) {
            scheduleDelayedUpdateTask(
                    new LinkedKey(scopeKey, reqKey),
                    () -> scheduleBlockDataUpdate(scopeKey, reqKey, blockData.getKey(), key, blockData.getData(key)));
        } else {
            scheduleBlockDataUpdate(scopeKey, reqKey, blockData.getKey(), key, blockData.getData(key));
        }
    }

    void scheduleDelayedUniversalDataUpdate(ZentrixFunUniversalData universalData, String key) {
        var scopeKey = new UUIDKey(DataScope.NONE, universalData.getKey());
        var reqKey = new RecordKey(DataScope.UNIVERSAL_DATA);
        reqKey.addCondition(FieldKey.UNIVERSAL_UUID, universalData.getKey());
        reqKey.addCondition(FieldKey.DATA_KEY, key);

        if (enableDelayedSaving) {
            scheduleDelayedUpdateTask(
                    new LinkedKey(scopeKey, reqKey),
                    () -> scheduleUniversalDataUpdate(
                            scopeKey, reqKey, universalData.getKey(), key, universalData.getData(key)));
        } else {
            scheduleUniversalDataUpdate(scopeKey, reqKey, universalData.getKey(), key, universalData.getData(key));
        }
    }

    private void removeDelayedDataUpdates(ScopeKey scopeKey) {
        synchronized (delayedWriteTasks) {
            delayedWriteTasks
                    .entrySet()
                    .removeIf(each -> scopeKey.equals(each.getKey().getParent()));
        }
    }

    private void scheduleBlockDataUpdate(ScopeKey scopeKey, RecordKey reqKey, String lKey, String key, String val) {
        if (val == null) {
            scheduleDeleteTask(scopeKey, reqKey, false);
        } else {
            var data = new RecordSet();
            reqKey.addField(FieldKey.DATA_VALUE);
            data.put(FieldKey.LOCATION, lKey);
            data.put(FieldKey.DATA_KEY, key);
            data.put(FieldKey.DATA_VALUE, DataUtils.blockDataBase64(val));
            scheduleWriteTask(scopeKey, reqKey, data, true);
        }
    }

    private void scheduleUniversalDataUpdate(ScopeKey scopeKey, RecordKey reqKey, String uuid, String key, String val) {
        if (val == null) {
            scheduleDeleteTask(scopeKey, reqKey, false);
        } else {
            var data = new RecordSet();
            reqKey.addField(FieldKey.DATA_VALUE);
            data.put(FieldKey.UNIVERSAL_UUID, uuid);
            data.put(FieldKey.DATA_KEY, key);
            data.put(FieldKey.DATA_VALUE, DataUtils.blockDataBase64(val));
            scheduleWriteTask(scopeKey, reqKey, data, true);
        }
    }

    void scheduleDelayedChunkDataUpdate(ZentrixFunChunkData chunkData, String key) {
        var scopeKey = new ChunkKey(DataScope.NONE, chunkData.getChunk());
        var reqKey = new RecordKey(DataScope.CHUNK_DATA);
        reqKey.addCondition(FieldKey.CHUNK, chunkData.getKey());
        reqKey.addCondition(FieldKey.DATA_KEY, key);

        if (enableDelayedSaving) {
            scheduleDelayedUpdateTask(
                    new LinkedKey(scopeKey, reqKey),
                    () -> scheduleChunkDataUpdate(scopeKey, reqKey, chunkData.getKey(), key, chunkData.getData(key)));
        } else {
            scheduleChunkDataUpdate(scopeKey, reqKey, chunkData.getKey(), key, chunkData.getData(key));
        }
    }

    private void scheduleDelayedUpdateTask(LinkedKey key, Runnable run) {
        synchronized (delayedWriteTasks) {
            var task = delayedWriteTasks.get(key);

            if (task != null && !task.isExecuted()) {
                task.setRunAfter(delayedSecond, TimeUnit.SECONDS);
                return;
            }

            task = new DelayedTask(delayedSecond, TimeUnit.SECONDS, run);
            delayedWriteTasks.put(key, task);
        }
    }

    private void scheduleChunkDataUpdate(ScopeKey scopeKey, RecordKey reqKey, String cKey, String key, String val) {
        if (val == null) {
            scheduleDeleteTask(scopeKey, reqKey, false);
        } else {
            var data = new RecordSet();
            reqKey.addField(FieldKey.DATA_VALUE);
            data.put(FieldKey.CHUNK, cKey);
            data.put(FieldKey.DATA_KEY, key);
            data.put(FieldKey.DATA_VALUE, DataUtils.blockDataBase64(val));
            scheduleWriteTask(scopeKey, reqKey, data, false);
        }
    }

    private void executeAllDelayedTasks() {
        synchronized (delayedWriteTasks) {
            delayedWriteTasks.values().forEach(DelayedTask::runUnsafely);
        }
    }

    public ZentrixFunChunkData getChunkDataFromCache(Location chunk) {
        return getChunkDataCache(chunk, false);
    }

    public ZentrixFunChunkData getChunkDataFromCache(Chunk chunk) {
        return getChunkDataCache(chunk, false);
    }

    private ZentrixFunChunkData getChunkDataCache(Chunk chunk, boolean createOnNotExists) {
        return createOnNotExists
                ? loadedChunk.computeIfAbsent(LocationUtils.getChunkKey(chunk), k -> {
                    var re = new ZentrixFunChunkData(chunk);
                    if (chunkDataLoadMode.readCacheOnly()) {
                        re.setIsDataLoaded(true);
                    }
                    return re;
                })
                : loadedChunk.get(LocationUtils.getChunkKey(chunk));
    }

    // Fixed #935: use cache chunk data to generate chunkKey by location first.
    private ZentrixFunChunkData getChunkDataCache(Location loc, boolean createOnNotExists) {
        var re = loadedChunk.get(LocationUtils.getChunkKey(loc));
        if (re != null) {
            return re;
        } else {
            // If cache not exists, use `getChunkDataCache` and trigger chunk loading
            return getChunkDataCache(loc.getChunk(), createOnNotExists);
        }
    }

    private void deleteChunkAndBlockDataDirectly(String cKey) {
        var req = new RecordKey(DataScope.BLOCK_RECORD);
        req.addCondition(FieldKey.CHUNK, cKey);
        deleteData(req);

        req = new RecordKey(DataScope.CHUNK_DATA);
        req.addCondition(FieldKey.CHUNK, cKey);
        deleteData(req);
    }

    private void clearBlockCacheAndTasks(ZentrixFunBlockData blockData) {
        var l = blockData.getLocation();
        if (blockData.isDataLoaded() && ZentrixFun.getRegistry().getTickerBlocks().contains(blockData.getSfId())) {
            ZentrixFun.getTickerTask().disableTicker(l);
        }
        ZentrixFun.getNetworkManager().updateAllNetworks(l);

        var scopeKey = new LocationKey(DataScope.NONE, l);
        removeDelayedDataUpdates(scopeKey);
        abortScopeTask(scopeKey);
    }

    /**
     * Migrates legacy ZentrixFun machine data into universal data storage.
     */
    private void migrateUniversalData(
            @Nonnull Location l,
            @Nonnull String sfId,
            @Nonnull List<RecordSet> kvData,
            @Nonnull List<RecordSet> invData) {
        try {
            if (l == null || sfId == null) {
                return;
            }

            var universalData = createUniversalBlock(l, sfId);

            ZentrixFun.runSync(
                    () -> {
                        if (ZentrixFun.getBlockDataService()
                                .isTileEntity(l.getBlock().getType())) {
                            ZentrixFun.getBlockDataService()
                                    .updateUniversalDataUUID(l.getBlock(), String.valueOf(universalData.getUUID()));
                        }
                    },
                    10L);

            kvData.forEach(recordSet -> universalData.setData(
                    recordSet.get(FieldKey.DATA_KEY), DataUtils.blockDataDebase64(recordSet.get(FieldKey.DATA_VALUE))));

            var preset = UniversalMenuPreset.getPreset(sfId);
            if (preset != null) {
                final var inv = new ItemStack[54];

                for (RecordSet record : invData) {
                    var slot = record.getInt(FieldKey.INVENTORY_SLOT);
                    try {
                        inv[slot] = record.getItemStack(FieldKey.INVENTORY_ITEM);
                    } catch (Exception ex) {
                        inv[slot] = null;
                        ZentrixFun.logger()
                                .log(
                                        Level.SEVERE,
                                        "加载目标物品失败, 请检查实际数据 [" + universalData.getKey() + ":" + slot + "]",
                                        ex);
                    }
                }

                universalData.setMenu(new UniversalMenu(preset, universalData.getUUID(), l, inv));

                var content = universalData.getMenuContents();
                if (content != null) {
                    invSnapshots.put(universalData.getKey(), new InvSnapshot(content));
                }
            }

            removeBlockData(l);

            if (ZentrixFun.getRegistry().getTickerBlocks().contains(universalData.getSfId())) {
                ZentrixFun.getTickerTask()
                        .enableTicker(universalData.getLastPresent().toLocation(), universalData.getUUID());
            }
        } catch (Exception e) {
            ZentrixFun.logger().log(Level.WARNING, "An error occurred while migrating machine data", e);
        }
    }
}
