package io.github.zentrixfun.zfun.implementation.items.electric.reactors;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.Radioactive;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.MachineFuel;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link NuclearReactor} is an implementation of {@link Reactor} that uses
 * any {@link Radioactive} material to generate energy.
 * It needs water coolant as well as a steady supply of Reactor Coolant Cells
 *
 * @author TheBusyBiscuit
 *
 * @see NetherStarReactor
 *
 */
public abstract class NuclearReactor extends Reactor {

    @ParametersAreNonnullByDefault
    protected NuclearReactor(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    protected void registerDefaultFuelTypes() {
        registerFuel(new MachineFuel(1200, ZentrixFunItems.URANIUM, ZentrixFunItems.NEPTUNIUM));
        registerFuel(new MachineFuel(600, ZentrixFunItems.NEPTUNIUM, ZentrixFunItems.PLUTONIUM));
        registerFuel(new MachineFuel(1500, ZentrixFunItems.BOOSTED_URANIUM, null));
    }

    @Override
    public ItemStack getProgressBar() {
        return ZentrixFunItems.LAVA_CRYSTAL.item();
    }

    @Override
    public ItemStack getCoolant() {
        return ZentrixFunItems.REACTOR_COOLANT_CELL.item();
    }

    @Override
    public ItemStack getFuelIcon() {
        return ZentrixFunItems.URANIUM.item();
    }

    @Override
    public void extraTick(@Nonnull Location l) {
        // This machine does not need to perform anything while ticking
        // The Nether Star Reactor uses this method to generate the Wither Effect
    }
}
