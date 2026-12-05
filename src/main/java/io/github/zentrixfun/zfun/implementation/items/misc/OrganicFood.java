package io.github.zentrixfun.zfun.implementation.items.misc;

import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.FoodFabricator;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.accelerators.AnimalGrowthAccelerator;

/**
 * {@link OrganicFood} is created using a {@link FoodFabricator} and can
 * be used to fuel an {@link AnimalGrowthAccelerator}.
 *
 * @author TheBusyBiscuit
 *
 * @see AnimalGrowthAccelerator
 *
 */
public class OrganicFood extends ZentrixFunItem {

    public static final int OUTPUT = 2;

    @ParametersAreNonnullByDefault
    public OrganicFood(ItemGroup itemGroup, ZentrixFunItemStack item, Material ingredient) {
        super(
                itemGroup,
                item,
                RecipeType.FOOD_FABRICATOR,
                new ItemStack[] {
                    ZentrixFunItems.TIN_CAN.item(), new ItemStack(ingredient), null, null, null, null, null, null, null
                },
                new ZentrixFunItemStack(item, OUTPUT).item());
    }
}
