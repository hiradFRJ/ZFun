package io.github.zentrixfun.zfun.internal.xzavier.storage.controller;

import io.github.zentrixfun.zfun.internal.xzavier.storage.util.LocationUtils;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.ParametersAreNullableByDefault;
import lombok.ToString;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenu;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

/**
 * Data container used by ZentrixFun to store machine and block item state.
 * <p>Contains the associated key-value storage, location information, and optional menu data.
 * This is the primary storage class for block data in ZentrixFun.</p>
 *
 * @author Xzavier0722
 *
 * @see AZentrixFunDataContainer
 */
@ToString
public class ZentrixFunBlockData extends AZentrixFunDataContainer {
    private final Location location;
    private volatile BlockMenu menu;

    @ParametersAreNonnullByDefault
    ZentrixFunBlockData(Location location, String sfId) {
        super(LocationUtils.getLocKey(location), sfId);
        this.location = location;
    }

    @ParametersAreNonnullByDefault
    ZentrixFunBlockData(Location location, ZentrixFunBlockData other) {
        super(LocationUtils.getLocKey(location), other, other.getSfId());
        this.location = location;
    }

    @Nonnull
    public Location getLocation() {
        return location;
    }

    @Nonnull
    public String getSfId() {
        return super.getSfId();
    }

    @ParametersAreNonnullByDefault
    public void setData(String key, String val) {
        checkData();

        if (isPendingRemove()) {
            // someone is modifying a removed blockData or a virtual blockData, DO NOT SAVE
            return;
        }

        setCacheInternal(key, val, true);
        ZentrixFun.getDatabaseManager().getBlockDataController().scheduleDelayedBlockDataUpdate(this, key);
    }

    @ParametersAreNonnullByDefault
    public void removeData(String key) {
        if (removeCacheInternal(key) != null || !isDataLoaded()) {
            ZentrixFun.getDatabaseManager().getBlockDataController().scheduleDelayedBlockDataUpdate(this, key);
        }
    }

    @ParametersAreNullableByDefault
    void setBlockMenu(BlockMenu blockMenu) {
        menu = blockMenu;
    }

    @Nullable public BlockMenu getBlockMenu() {
        return menu;
    }

    @Nullable public ItemStack[] getMenuContents() {
        if (menu == null) {
            return null;
        }
        var re = new ItemStack[54];
        var presetSlots = menu.getPreset().getPresetSlots();
        var inv = menu.toInventory().getContents();
        for (var i = 0; i < inv.length; i++) {
            if (presetSlots.contains(i)) {
                continue;
            }
            re[i] = inv[i];
        }

        return re;
    }
}
