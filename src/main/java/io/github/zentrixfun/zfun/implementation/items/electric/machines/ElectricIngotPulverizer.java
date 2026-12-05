package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.NotHopperable;
import io.github.zentrixfun.zfun.core.attributes.RecipeDisplayItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import java.util.ArrayList;
import java.util.List;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.MachineRecipe;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link ElectricIngotPulverizer} is an implementation of {@link AContainer} that allows
 * you to turn various ZentrixFun Ingots back into their dusts.
 *
 * @author John000708
 *
 * @see ElectricIngotFactory
 *
 */
public class ElectricIngotPulverizer extends AContainer implements RecipeDisplayItem, NotHopperable {

    public ElectricIngotPulverizer(
            ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.IRON_PICKAXE);
    }

    @Override
    public List<ItemStack> getDisplayRecipes() {
        List<ItemStack> displayRecipes = new ArrayList<>(recipes.size() * 2);

        for (MachineRecipe recipe : recipes) {
            displayRecipes.add(recipe.getInput()[0]);
            displayRecipes.add(recipe.getOutput()[0]);
        }

        return displayRecipes;
    }

    @Override
    protected void registerDefaultRecipes() {
        // this is an extra recipe on top of PostSetup.loadSmelteryRecipes() for converting
        // Vanilla Gold Ingot to ZentrixFun gold dust and Vanilla Copper Ingot into ZentrixFun copper dust
        registerRecipe(3, new ItemStack(Material.GOLD_INGOT), ZentrixFunItems.GOLD_DUST.item());

        if (ZentrixFun.getMinecraftVersion().isAtLeast(MinecraftVersion.MINECRAFT_1_17)) {
            registerRecipe(3, new ItemStack(Material.COPPER_INGOT), ZentrixFunItems.COPPER_DUST.item());
        }
    }

    @Override
    public String getMachineIdentifier() {
        return "ELECTRIC_INGOT_PULVERIZER";
    }
}
