package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.RecipeDisplayItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;

import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;

public class CarbonPress extends AContainer implements RecipeDisplayItem {

    @ParametersAreNonnullByDefault
    public CarbonPress(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    protected void registerDefaultRecipes() {
        registerRecipe(15, new ItemStack[] { new ItemStack(Material.CHARCOAL, 4) }, new ItemStack[] { new ItemStack(Material.COAL) });
        registerRecipe(20, new ItemStack[] { new ItemStack(Material.COAL, 8) }, new ItemStack[] { ZentrixFunItems.CARBON.item() });
        registerRecipe(180, new ItemStack[] { new ItemStack(Material.COAL_BLOCK, 8) }, new ItemStack[] { new ZentrixFunItemStack(ZentrixFunItems.CARBON, 9).item() });
        registerRecipe(30, new ItemStack[] { ItemStackFactory.create(ZentrixFunItems.CARBON.item(), 4) }, new ItemStack[] { ZentrixFunItems.COMPRESSED_CARBON.item() });
        registerRecipe(60, new ItemStack[] { ZentrixFunItems.CARBON_CHUNK.item(), ZentrixFunItems.SYNTHETIC_DIAMOND.item() }, new ItemStack[] { ZentrixFunItems.RAW_CARBONADO.item() });
        registerRecipe(60, new ItemStack[] { ZentrixFunItems.CARBON_CHUNK.item() }, new ItemStack[] { ZentrixFunItems.SYNTHETIC_DIAMOND.item() });
        registerRecipe(90, new ItemStack[] { ZentrixFunItems.RAW_CARBONADO.item() }, new ItemStack[] { ZentrixFunItems.CARBONADO.item() });
    }

    @Override
    public String getMachineIdentifier() {
        return "CARBON_PRESS";
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.DIAMOND_PICKAXE);
    }

}
