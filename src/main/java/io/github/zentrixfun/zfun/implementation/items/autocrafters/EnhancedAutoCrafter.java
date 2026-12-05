package io.github.zentrixfun.zfun.implementation.items.autocrafters;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.rotations.NotDiagonallyRotatable;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.EnhancedCraftingTable;
import io.github.zentrixfun.zfun.implementation.listeners.AutoCrafterListener;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link EnhancedAutoCrafter} is an implementation of the {@link AbstractAutoCrafter}.
 * It can craft items that are crafted using the {@link EnhancedCraftingTable}.
 *
 * @author TheBusyBiscuit
 *
 * @see AbstractAutoCrafter
 * @see VanillaAutoCrafter
 * @see ZentrixFunItemRecipe
 * @see AutoCrafterListener
 *
 */
public class EnhancedAutoCrafter extends ZentrixFunAutoCrafter implements NotDiagonallyRotatable {

    @ParametersAreNonnullByDefault
    public EnhancedAutoCrafter(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe, RecipeType.ENHANCED_CRAFTING_TABLE);
    }
}
