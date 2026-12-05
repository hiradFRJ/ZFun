package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.misc.OrganicFood;

import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;

public class FoodFabricator extends AContainer {

    public FoodFabricator(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    protected void registerDefaultRecipes() {
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.WHEAT) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.WHEAT_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.CARROT) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.CARROT_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.POTATO) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.POTATO_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.WHEAT_SEEDS) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.SEEDS_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.BEETROOT) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.BEETROOT_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.MELON_SLICE) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.MELON_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.APPLE) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.APPLE_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.DRIED_KELP) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.KELP_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.COCOA_BEANS) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.COCOA_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.SWEET_BERRIES) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.SWEET_BERRIES_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
        registerRecipe(12, new ItemStack[] { ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.SEAGRASS) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.SEAGRASS_ORGANIC_FOOD, OrganicFood.OUTPUT).item() });
    }

    @Override
    public String getMachineIdentifier() {
        return "FOOD_FABRICATOR";
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.GOLDEN_HOE);
    }

}
