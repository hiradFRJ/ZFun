package io.github.zentrixfun.zfun.implementation.items.autocrafters;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.rotations.NotDiagonallyRotatable;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.ArmorForge;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link ArmorAutoCrafter} is an implementation of the {@link AbstractAutoCrafter}.
 * It can craft items that are crafted using the {@link ArmorForge}.
 *
 * @author TheBusyBiscuit
 *
 * @see ArmorForge
 * @see AbstractAutoCrafter
 * @see ZentrixFunAutoCrafter
 * @see ZentrixFunItemRecipe
 *
 */
public class ArmorAutoCrafter extends ZentrixFunAutoCrafter implements NotDiagonallyRotatable {

    @ParametersAreNonnullByDefault
    public ArmorAutoCrafter(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe, RecipeType.ARMOR_FORGE);
    }
}
