package io.github.zentrixfun.zfun.implementation.items.misc;

import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.FoodComposter;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.accelerators.CropGrowthAccelerator;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.accelerators.TreeGrowthAccelerator;

/**
 * {@link OrganicFertilizer} is used to fuel a {@link CropGrowthAccelerator}
 * or {@link TreeGrowthAccelerator}. And can be crafted using a {@link FoodComposter}.
 *
 * @author TheBusyBiscuit
 *
 * @see CropGrowthAccelerator
 * @see TreeGrowthAccelerator
 *
 */
public class OrganicFertilizer extends ZentrixFunItem {

    public static final int OUTPUT = 2;

    @ParametersAreNonnullByDefault
    public OrganicFertilizer(ItemGroup itemGroup, ZentrixFunItemStack item, ZentrixFunItemStack ingredient) {
        super(
                itemGroup,
                item,
                RecipeType.FOOD_COMPOSTER,
                new ItemStack[] {ingredient.item(), null, null, null, null, null, null, null, null},
                new ZentrixFunItemStack(item, OUTPUT));
    }
}
