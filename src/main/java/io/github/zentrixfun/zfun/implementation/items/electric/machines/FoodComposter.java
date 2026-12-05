package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.RecipeDisplayItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.misc.OrganicFertilizer;

import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;

public class FoodComposter extends AContainer implements RecipeDisplayItem {

    public FoodComposter(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    protected void registerDefaultRecipes() {
        registerRecipe(30, ZentrixFunItems.WHEAT_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.WHEAT_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.CARROT_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.CARROT_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.POTATO_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.POTATO_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.SEEDS_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.SEEDS_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.BEETROOT_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.BEETROOT_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.MELON_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.MELON_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.APPLE_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.APPLE_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.KELP_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.KELP_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.COCOA_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.COCOA_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.SWEET_BERRIES_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.SWEET_BERRIES_FERTILIZER, OrganicFertilizer.OUTPUT));
        registerRecipe(30, ZentrixFunItems.SEAGRASS_ORGANIC_FOOD, new ZentrixFunItemStack(ZentrixFunItems.SEAGRASS_FERTILIZER, OrganicFertilizer.OUTPUT));
    }

    @Override
    public String getMachineIdentifier() {
        return "FOOD_COMPOSTER";
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.GOLDEN_HOE);
    }

}
