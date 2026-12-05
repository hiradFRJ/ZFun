package io.github.zentrixfun.zfun.implementation.items;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemState;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * Represents a vanilla item that is overridden by ZentrixFun (like {@code ELYTRA}).
 * <p>
 * A {@link VanillaItem} uses a non-modified {@link ItemStack} (no display name neither lore).
 * When a {@link VanillaItem} gets disabled, its {@link ItemState} goes on {@code State.VANILLA} which
 * automatically
 * replace it in the recipes by its vanilla equivalent.
 *
 * A {@link VanillaItem} is also automatically useable in workbenches.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunItem
 *
 */
public class VanillaItem extends ZentrixFunItem {

    /**
     * Instantiates a new {@link VanillaItem} with the given arguments.
     *
     * @param itemGroup
     *            the {@link ItemGroup} to bind this {@link VanillaItem} to
     * @param item
     *            the item corresponding to this {@link VanillaItem}
     * @param id
     *            the id of this {@link VanillaItem}
     * @param recipeType
     *            the type of the recipe to obtain this {@link VanillaItem}
     * @param recipe
     *            the recipe to obtain this {@link VanillaItem}
     */
    @ParametersAreNonnullByDefault
    public VanillaItem(ItemGroup itemGroup, ItemStack item, String id, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, id, recipeType, recipe);

        useableInWorkbench = true;
    }
}
