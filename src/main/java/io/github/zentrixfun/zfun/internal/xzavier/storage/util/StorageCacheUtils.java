package io.github.zentrixfun.zfun.internal.xzavier.storage.util;

import io.github.zentrixfun.zfun.internal.norain.api.menu.UniversalMenu;
import io.github.zentrixfun.zfun.internal.norain.utils.TaskUtil;
import io.github.zentrixfun.zfun.internal.xzavier.storage.callback.IAsyncReadCallback;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ADataContainer;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.AZentrixFunDataContainer;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalData;
import io.github.bakedlibs.dough.blocks.BlockPosition;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenu;
import org.bukkit.Location;
import org.bukkit.block.Block;

/**
 * Utils to access the cached block data.
 * It is safe to use when the target block is in a loaded chunk (such as in block events).
 * By default, please use
 * {@link io.github.zentrixfun.zfun.internal.xzavier.storage.controller.BlockDataController#getBlockData}
 */
public class StorageCacheUtils {
    private static final Set<ADataContainer> loadingData = new CopyOnWriteArraySet<>();

    @ParametersAreNonnullByDefault
    public static boolean hasZentrixFunBlock(Location l) {
        return hasBlock(l) || hasUniversalBlock(l);
    }

    @ParametersAreNonnullByDefault
    public static boolean hasBlock(Location l) {
        return getBlock(l) != null;
    }

    @ParametersAreNonnullByDefault
    public static boolean hasUniversalBlock(Location l) {
        var uniDataByNBT = TaskUtil.runSyncMethod(() -> ZentrixFun.getBlockDataService()
                .getUniversalDataUUID(l.getBlock())
                .isPresent());

        if (uniDataByNBT) {
            return true;
        }

        return ZentrixFun.getDatabaseManager()
                .getBlockDataController()
                .getUniversalBlockDataFromCache(l)
                .isPresent();
    }

    @ParametersAreNonnullByDefault
    @Nullable public static ZentrixFunBlockData getBlock(Location l) {
        return ZentrixFun.getDatabaseManager().getBlockDataController().getBlockDataFromCache(l);
    }

    @ParametersAreNonnullByDefault
    @Nullable public static AZentrixFunDataContainer getDataContainer(Location l) {
        var blockData = getBlock(l);
        if (blockData != null) {
            return blockData;
        }

        return getUniversalBlock(l);
    }

    @ParametersAreNonnullByDefault
    public static boolean isBlock(Location l, String id) {
        var blockData = getBlock(l);
        return blockData != null && id.equals(blockData.getSfId());
    }

    /**
     * @deprecated use {@link #getZentrixFunItem(Location)} instead
     */
    @Deprecated(forRemoval = true)
    @ParametersAreNonnullByDefault
    @Nullable public static ZentrixFunItem getSfItem(Location l) {
        return getZentrixFunItem(l);
    }

    @ParametersAreNonnullByDefault
    @Nullable public static ZentrixFunItem getZentrixFunItem(Location l) {
        var blockData = getBlock(l);

        if (blockData != null) {
            return ZentrixFunItem.getById(blockData.getSfId());
        } else {
            var universalData = getUniversalBlock(l.getBlock());
            return universalData == null ? null : ZentrixFunItem.getById(universalData.getSfId());
        }
    }

    @ParametersAreNonnullByDefault
    @Nullable public static String getData(Location loc, String key) {
        var blockData = getBlock(loc);

        if (blockData != null) {
            return blockData.getData(key);
        } else {
            var uniData = getUniversalBlock(loc.getBlock());

            if (uniData == null) {
                return null;
            }

            return uniData.getData(key);
        }
    }

    @ParametersAreNonnullByDefault
    @Nullable public static String getUniversalBlockData(UUID uuid, Location loc, String key) {
        var universalData = getUniversalBlock(uuid, loc);
        return universalData == null ? null : universalData.getData(key);
    }

    @ParametersAreNonnullByDefault
    public static void setData(Location loc, String key, String val) {
        var block = getBlock(loc);
        if (block != null) {
            block.setData(key, val);
        } else {
            var uni = getUniversalBlock(loc.getBlock());

            if (uni != null) {
                uni.setData(key, val);
            }
        }
    }

    @ParametersAreNonnullByDefault
    public static void removeData(Location loc, String key) {
        var block = getBlock(loc);
        if (block != null) {
            block.removeData(key);
        } else {
            var uni = getUniversalBlock(loc.getBlock());

            if (uni != null) {
                uni.removeData(key);
            }
        }
    }

    @ParametersAreNonnullByDefault
    @Nullable public static BlockMenu getMenu(Location loc) {
        var blockData = getBlock(loc);
        if (blockData == null) {
            return null;
        }

        if (!blockData.isDataLoaded()) {
            requestLoad(blockData);
            return null;
        }

        return blockData.getBlockMenu();
    }

    @ParametersAreNonnullByDefault
    @Nullable public static ZentrixFunUniversalBlockData getUniversalBlock(UUID uuid) {
        var uniData = ZentrixFun.getDatabaseManager().getBlockDataController().getUniversalBlockDataFromCache(uuid);

        if (uniData == null) {
            return null;
        }

        if (!uniData.isDataLoaded()) {
            requestLoad(uniData);
            return null;
        }

        return uniData;
    }

    @ParametersAreNonnullByDefault
    @Nullable public static ZentrixFunUniversalBlockData getUniversalBlock(UUID uuid, Location l) {
        return getUniversalBlock(uuid, l, true);
    }

    @ParametersAreNonnullByDefault
    @Nullable public static ZentrixFunUniversalBlockData getUniversalBlock(UUID uuid, Location l, boolean updateLastPresent) {
        var uniData = getUniversalBlock(uuid);

        if (uniData != null && updateLastPresent) {
            uniData.setLastPresent(new BlockPosition(l));
        }

        return uniData;
    }

    /**
     * Get universal data from location
     *
     * @param location {@link Location}
     * @return {@link ZentrixFunUniversalBlockData}
     */
    @ParametersAreNonnullByDefault
    @Nullable public static ZentrixFunUniversalBlockData getUniversalBlock(Location location) {
        return ZentrixFun.getDatabaseManager()
                .getBlockDataController()
                .getUniversalBlockDataFromCache(location)
                .orElse(null);
    }

    /**
     * Get universal data from block
     *
     * @param block {@link Block}
     * @return {@link ZentrixFunUniversalBlockData}
     */
    @ParametersAreNonnullByDefault
    @Nullable public static ZentrixFunUniversalBlockData getUniversalBlock(Block block) {
        return getUniversalBlock(block.getLocation());
    }

    /**
     * Get universal menu from block
     *
     * @param block {@link Block}
     * @return {@link ZentrixFunUniversalData}
     */
    @ParametersAreNonnullByDefault
    @Nullable public static UniversalMenu getUniversalMenu(Block block) {
        var uniData = getUniversalBlock(block);

        if (uniData == null) {
            return null;
        }

        return uniData.getMenu();
    }

    @ParametersAreNonnullByDefault
    @Nullable public static UniversalMenu getUniversalMenu(UUID uuid, Location l) {
        var uniData = ZentrixFun.getDatabaseManager().getBlockDataController().getUniversalBlockDataFromCache(uuid);

        if (uniData == null) {
            return null;
        }

        if (!uniData.isDataLoaded()) {
            requestLoad(uniData);
            return null;
        }

        uniData.setLastPresent(new BlockPosition(l));

        return uniData.getMenu();
    }

    public static boolean isBlockPendingRemove(@Nonnull Block block) {
        if (hasBlock(block.getLocation())) {
            return getBlock(block.getLocation()).isPendingRemove();
        }

        if (hasUniversalBlock(block.getLocation())) {
            return getUniversalBlock(block).isPendingRemove();
        }

        return false;
    }

    public static void requestLoad(AZentrixFunDataContainer data) {
        if (data instanceof ZentrixFunBlockData blockData) {
            requestLoad(blockData);
        } else if (data instanceof ZentrixFunUniversalData uniData) {
            requestLoad(uniData);
        }
    }

    public static void requestLoad(ZentrixFunBlockData data) {
        if (data.isDataLoaded()) {
            return;
        }

        if (loadingData.contains(data)) {
            return;
        }

        synchronized (loadingData) {
            if (loadingData.contains(data)) {
                return;
            }
            loadingData.add(data);
        }

        ZentrixFun.getDatabaseManager().getBlockDataController().loadBlockDataAsync(data, new IAsyncReadCallback<>() {
            @Override
            public void onResult(ZentrixFunBlockData result) {
                loadingData.remove(data);
            }
        });
    }

    public static void requestLoad(ZentrixFunUniversalBlockData data) {
        if (data.isDataLoaded()) {
            return;
        }

        if (loadingData.contains(data)) {
            return;
        }

        synchronized (loadingData) {
            if (loadingData.contains(data)) {
                return;
            }
            loadingData.add(data);
        }

        ZentrixFun.getDatabaseManager().getBlockDataController().loadUniversalDataAsync(data, new IAsyncReadCallback<>() {
            @Override
            public void onResult(ZentrixFunUniversalData result) {
                loadingData.remove(data);
            }
        });
    }

    public static void move(AZentrixFunDataContainer data, Location to) {
        ZentrixFun.getDatabaseManager().getBlockDataController().move(data, to);
    }

    public static void executeAfterLoad(AZentrixFunDataContainer data, Runnable execute, boolean runOnMainThread) {
        if (data instanceof ZentrixFunBlockData blockData) {
            executeAfterLoad(blockData, execute, runOnMainThread);
        } else if (data instanceof ZentrixFunUniversalData universalData) {
            executeAfterLoad(universalData, execute, runOnMainThread);
        }
    }

    public static void executeAfterLoad(ZentrixFunBlockData data, Runnable execute, boolean runOnMainThread) {
        if (data.isDataLoaded()) {
            execute.run();
            return;
        }

        ZentrixFun.getDatabaseManager().getBlockDataController().loadBlockDataAsync(data, new IAsyncReadCallback<>() {
            @Override
            public boolean runOnMainThread() {
                return runOnMainThread;
            }

            @Override
            public void onResult(ZentrixFunBlockData result) {
                execute.run();
            }
        });
    }

    public static void executeAfterLoad(ZentrixFunUniversalData data, Runnable execute, boolean runOnMainThread) {
        if (data.isDataLoaded()) {
            execute.run();
            return;
        }

        ZentrixFun.getDatabaseManager().getBlockDataController().loadUniversalDataAsync(data, new IAsyncReadCallback<>() {
            @Override
            public boolean runOnMainThread() {
                return runOnMainThread;
            }

            @Override
            public void onResult(ZentrixFunUniversalData result) {
                execute.run();
            }
        });
    }
}
