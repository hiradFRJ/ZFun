package io.github.zentrixfun.zfun.internal.norain.api.menu;

import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenuPreset;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.DirtyChestMenu;
import org.bukkit.Location;
import org.bukkit.block.Block;

public abstract class UniversalMenuPreset extends BlockMenuPreset {
    /**
     * Creates a new ChestMenu with the specified
     * Title
     *
     * @param title The title of the Menu
     */
    public UniversalMenuPreset(@Nonnull String id, @Nonnull String title) {
        super(id, title);
    }

    /**
     * Creates a new menu instance
     *
     * @param menu {@link UniversalMenu} universal menu
     * @param b Current instance corresponding block, block may be null
     */
    public void newInstance(@Nonnull UniversalMenu menu, @Nullable Block b) {
        // This method can optionally be overridden by implementations
    }

    @Override
    protected void clone(@Nonnull DirtyChestMenu menu) {
        if (menu instanceof UniversalMenu universalMenu) {
            var uniData = StorageCacheUtils.getUniversalBlock(universalMenu.getUuid());

            if (uniData == null) {
                return;
            }

            clone(universalMenu, uniData.getLastPresent().toLocation());
        }
    }

    protected void clone(@Nonnull UniversalMenu menu, @Nullable Location lastPresent) {
        menu.setPlayerInventoryClickable(true);

        for (int slot : occupiedSlots) {
            menu.addItem(slot, getItemInSlot(slot));
        }

        if (isSizeAutomaticallyInferred()) {
            menu.addItem(getSize() - 1, null);
        }

        Block b = null;

        if (lastPresent != null) {
            b = lastPresent.getBlock();
        }

        newInstance(menu, b);

        for (int slot = 0; slot < 54; slot++) {
            if (getMenuClickHandler(slot) != null) {
                menu.addMenuClickHandler(slot, getMenuClickHandler(slot));
            }
        }

        menu.addMenuOpeningHandler(getMenuOpeningHandler());
        menu.addMenuCloseHandler(getMenuCloseHandler());
    }

    @Nullable public static UniversalMenuPreset getPreset(@Nullable String id) {
        if (id == null) {
            return null;
        } else {
            var preset = ZentrixFun.getRegistry().getMenuPresets().get(id);
            if (preset instanceof UniversalMenuPreset uniPreset) {
                return uniPreset;
            } else {
                return null;
            }
        }
    }
}
