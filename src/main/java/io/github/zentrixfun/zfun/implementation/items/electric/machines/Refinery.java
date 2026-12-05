package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.RecipeDisplayItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class Refinery extends AContainer implements RecipeDisplayItem {

    public Refinery(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    protected void registerDefaultRecipes() {
        registerRecipe(40, ZentrixFunItems.OIL_BUCKET, ZentrixFunItems.FUEL_BUCKET);
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.FLINT_AND_STEEL);
    }

    @Override
    public String getMachineIdentifier() {
        return "REFINERY";
    }
}
