package io.github.zentrixfun.zfun.implementation.items.backpacks;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.player.PlayerBackpack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.DistinctiveItem;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.listeners.BackpackListener;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import io.github.zentrixfun.zfun.utils.tags.ZentrixFunTag;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * This class represents a {@link ZentrixFunItem} that is considered a Backpack.
 * Right-Clicking will open the {@link Inventory} of the currently held Backpack.
 *
 * @author TheBusyBiscuit
 *
 * @see BackpackListener
 * @see PlayerBackpack
 *
 */
public class ZentrixFunBackpack extends SimpleZentrixFunItem<ItemUseHandler> implements DistinctiveItem, NotPlaceable {
    private final int size;

    @ParametersAreNonnullByDefault
    public ZentrixFunBackpack(
            int size, ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        this.size = size;
    }

    /**
     * This returns the size of this {@link ZentrixFunBackpack}.
     *
     * @return The size of this backpack
     */
    public int getSize() {
        return size;
    }

    /**
     * This method returns whether a given {@link ItemStack} is allowed to be stored
     * in this {@link ZentrixFunBackpack}.
     *
     * @param item
     *            The {@link ItemStack} to check for
     *
     * @param itemAsZentrixFunItem
     *            The same {@link ItemStack} as a {@link ZentrixFunItem}, might be null
     *
     * @return Whether the given {@link ItemStack} is allowed to be put into this {@link ZentrixFunBackpack}
     */
    public boolean isItemAllowed(@Nonnull ItemStack item, @Nullable ZentrixFunItem itemAsZentrixFunItem) {
        // Shulker Boxes are not allowed!
        if (ZentrixFunTag.SHULKER_BOXES.isTagged(item.getType())) {
            return false;
        }

        return !(itemAsZentrixFunItem instanceof ZentrixFunBackpack);
    }

    @Override
    public ItemUseHandler getItemHandler() {
        return e -> {
            e.cancel();

            BackpackListener listener = ZentrixFun.getBackpackListener();

            if (listener != null) {
                listener.openBackpack(e.getPlayer(), e.getItem(), this);
            }
        };
    }

    @Override
    public boolean canStack(@Nonnull ItemMeta itemMetaOne, @Nonnull ItemMeta itemMetaTwo) {
        var uuid1 = PlayerBackpack.getBackpackUUID(itemMetaOne);
        var uuid2 = PlayerBackpack.getBackpackUUID(itemMetaTwo);
        if (uuid1.isPresent() || uuid2.isPresent()) {
            return uuid1.equals(uuid2);
        }

        boolean hasLoreItem = itemMetaTwo.hasLore();
        boolean hasLoreSfItem = itemMetaOne.hasLore();

        if (hasLoreItem && hasLoreSfItem && ZentrixFunUtils.equalsLore(itemMetaTwo.getLore(), itemMetaOne.getLore())) {
            return true;
        }
        return !hasLoreItem && !hasLoreSfItem;
    }
}
