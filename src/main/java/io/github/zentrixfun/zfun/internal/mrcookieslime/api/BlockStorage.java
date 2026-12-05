package io.github.zentrixfun.zfun.internal.mrcookieslime.api;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

import io.github.bakedlibs.dough.blocks.BlockPosition;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.BlockDataConfigWrapper;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunChunkData;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import me.mrCookieSlime.CSCoreLibPlugin.Configuration.Config;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenu;

// This class really needs a VERY big overhaul

/**
 * Deprecated: use {@link io.github.zentrixfun.zfun.internal.xzavier.storage.controller.BlockDataController} instead
 */
@Deprecated
public class BlockStorage {

    private static final Config emptyData = new EmptyBlockData();

    @Nullable public static BlockStorage getStorage(@Nonnull World world) {
        return null;
    }

    public static void store(Block block, ItemStack item) {
        ZentrixFunItem sfitem = ZentrixFunItem.getByItem(item);

        if (sfitem != null) {
            ZentrixFun.getDatabaseManager().getBlockDataController().createBlock(block.getLocation(), sfitem.getId());
        }
    }

    public static void store(Block block, String item) {
        ZentrixFun.getDatabaseManager().getBlockDataController().createBlock(block.getLocation(), item);
    }

    /**
     * Retrieves the ZentrixFunItem's ItemStack from the specified Block.
     * If the specified Block is registered in BlockStorage,
     * its data will be erased from it, regardless of the returned value.
     *
     * @param block
     *            the block to retrieve the ItemStack from
     *
     * @return the ZentrixFunItem's ItemStack corresponding to the block if it has one, otherwise null
     */
    @Nullable public static ItemStack retrieve(@Nonnull Block block) {
        ZentrixFunItem item = check(block);

        if (item == null) {
            return null;
        } else {
            clearBlockInfo(block);
            return item.getItem();
        }
    }

    private static ZentrixFunBlockData getBlockData(Location l) {
        var re = ZentrixFun.getDatabaseManager().getBlockDataController().getBlockData(l);
        if (re == null) {
            return null;
        }

        if (!re.isDataLoaded()) {
            ZentrixFun.getDatabaseManager().getBlockDataController().loadBlockData(re);
        }
        return re;
    }

    public static String getLocationInfo(Location l, String key) {
        var data = getBlockData(l);
        return data == null ? null : "id".equals(key) ? data.getSfId() : data.getData(key);
    }

    public static String getLocationInfo(BlockPosition l, String key) {
        return getLocationInfo(l.toLocation()).getString(key);
    }

    public static void addBlockInfo(Location l, String key, String value) {
        addBlockInfo(l, key, value, false);
    }

    public static void addBlockInfo(BlockPosition l, String key, String value) {
        addBlockInfo(l.toLocation(), key, value, false);
    }

    public static void addBlockInfo(Block block, String key, String value) {
        addBlockInfo(block.getLocation(), key, value);
    }

    public static void addBlockInfo(Block block, String key, String value, boolean updateTicker) {
        addBlockInfo(block.getLocation(), key, value, updateTicker);
    }

    public static void addBlockInfo(BlockPosition l, String key, String value, boolean updateTicker) {
        addBlockInfo(l.toLocation(), key, value, updateTicker);
    }

    public static void addBlockInfo(Location l, String key, String value, boolean updateTicker) {
        if ("id".equals(key)) {
            ZentrixFun.getDatabaseManager().getBlockDataController().createBlock(l, value);
            return;
        }
        var data = getBlockData(l);
        if (data != null) {
            if (value == null) {
                data.removeData(key);
            } else {
                data.setData(key, value);
            }
        }
    }

    public static boolean hasBlockInfo(Block block) {
        return hasBlockInfo(block.getLocation());
    }

    public static boolean hasBlockInfo(Location l) {
        return getBlockData(l) != null;
    }

    public static void clearBlockInfo(Block block) {
        clearBlockInfo(block.getLocation());
    }

    public static void clearBlockInfo(Location l) {
        clearBlockInfo(l, true);
    }

    public static void clearBlockInfo(Block b, boolean destroy) {
        clearBlockInfo(b.getLocation(), destroy);
    }

    public static void clearBlockInfo(Location l, boolean destroy) {
        ZentrixFun.getDatabaseManager().getBlockDataController().removeBlock(l);
    }

    @Nullable public static ZentrixFunItem check(@Nonnull Block b) {
        String id = checkID(b);
        return id == null ? null : ZentrixFunItem.getById(id);
    }

    @Nullable public static ZentrixFunItem check(@Nonnull Location l) {
        String id = checkID(l);
        return id == null ? null : ZentrixFunItem.getById(id);
    }

    public static boolean check(Block block, String zentrixfunItem) {
        String id = checkID(block);
        return id != null && id.equals(zentrixfunItem);
    }

    @Nullable public static String checkID(@Nonnull Block b) {
        return checkID(b.getLocation());
    }

    @Nullable public static String checkID(@Nonnull Location l) {
        return getLocationInfo(l, "id");
    }

    public static boolean check(@Nonnull Location l, @Nullable String zentrixfunItem) {
        if (zentrixfunItem == null) {
            return false;
        }

        String id = checkID(l);
        return id != null && id.equals(zentrixfunItem);
    }

    public static BlockMenu getInventory(Block b) {
        return getInventory(b.getLocation());
    }

    public static boolean hasInventory(Block b) {
        var data = getBlockData(b.getLocation());
        return data != null && data.getBlockMenu() != null;
    }

    public static BlockMenu getInventory(Location l) {
        var data = getBlockData(l);
        return data == null ? null : data.getBlockMenu();
    }

    private static ZentrixFunChunkData getChunkData(Chunk c) {
        return ZentrixFun.getDatabaseManager().getBlockDataController().getChunkData(c);
    }

    public static void setChunkInfo(World world, int x, int z, String key, String value) {
        getChunkData(world.getChunkAt(x, z)).setData(key, value);
    }

    public static boolean hasChunkInfo(World world, int x, int z) {
        return !getChunkData(world.getChunkAt(x, z)).getAllData().isEmpty();
    }

    public static String getChunkInfo(World world, int x, int z, String key) {
        return getChunkData(world.getChunkAt(x, z)).getData(key);
    }

    public static Config getLocationInfo(Location location) {
        var re = getBlockData(location);
        return re == null ? emptyData : new BlockDataConfigWrapper(re);
    }

    public static void deleteLocationInfoUnsafely(Location l, boolean destroy) {
        var blockData = getBlockData(l);

        if (blockData == null) {
            return;
        }

        ZentrixFun.getDatabaseManager().getBlockDataController().removeBlock(l);
    }
}
