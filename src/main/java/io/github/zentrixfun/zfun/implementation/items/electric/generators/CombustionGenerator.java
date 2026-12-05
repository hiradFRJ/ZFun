package io.github.zentrixfun.zfun.implementation.items.electric.generators;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.rotations.NotDiagonallyRotatable;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AGenerator;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.MachineFuel;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CombustionGenerator extends AGenerator implements NotDiagonallyRotatable {

    @ParametersAreNonnullByDefault
    public CombustionGenerator(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    protected void registerDefaultFuelTypes() {
        registerFuel(new MachineFuel(30, ZentrixFunItems.OIL_BUCKET.item()));
        registerFuel(new MachineFuel(90, ZentrixFunItems.FUEL_BUCKET.item()));
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.FLINT_AND_STEEL);
    }
}
