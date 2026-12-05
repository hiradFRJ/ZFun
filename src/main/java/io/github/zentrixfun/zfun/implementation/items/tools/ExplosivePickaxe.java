package io.github.zentrixfun.zfun.implementation.items.tools;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link ExplosivePickaxe} is a pickaxe which can destroy {@link Block}s
 * in a size of 3 by 3. It also creates a explosion animation.
 *
 * @author TheBusyBiscuit
 *
 * @see ExplosiveShovel
 * @see ExplosiveTool
 *
 */
public class ExplosivePickaxe extends ExplosiveTool {

    @ParametersAreNonnullByDefault
    public ExplosivePickaxe(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }
}
