package io.github.zentrixfun.zfun.implementation.items.electric.generators;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.AZentrixFunDataContainer;
import io.github.zentrixfun.zfun.api.events.PlayerRightClickEvent;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.EnergyNetProvider;
import io.github.zentrixfun.zfun.core.handlers.BlockUseHandler;
import io.github.zentrixfun.zfun.core.networks.energy.EnergyNet;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.World.Environment;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link SolarGenerator} is a simple {@link EnergyNetProvider} which generates energy if
 * it has direct contact with sunlight.
 *
 * Some versions of the {@link SolarGenerator} will even generate energy at night, this is determined by
 * {@link #getNightEnergy()}.
 *
 * @author TheBusyBiscuit
 *
 * @see EnergyNet
 * @see EnergyNetProvider
 *
 */
public class SolarGenerator extends ZentrixFunItem implements EnergyNetProvider {

    private final ItemSetting<Boolean> useNightEnergyInOtherDimensions =
            new ItemSetting<>(this, "other-dimensions-use-night-energy", false);
    private final int dayEnergy;
    private final int nightEnergy;
    private final int capacity;

    @ParametersAreNonnullByDefault
    public SolarGenerator(
            ItemGroup itemGroup,
            int dayEnergy,
            int nightEnergy,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            int capacity) {
        super(itemGroup, item, recipeType, recipe);

        this.dayEnergy = dayEnergy;
        this.nightEnergy = nightEnergy;
        this.capacity = capacity;

        addItemSetting(useNightEnergyInOtherDimensions);
    }

    @ParametersAreNonnullByDefault
    public SolarGenerator(
            ItemGroup itemGroup,
            int dayEnergy,
            int nightEnergy,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe) {
        this(itemGroup, dayEnergy, nightEnergy, item, recipeType, recipe, 0);
    }

    /**
     * This method returns the amount of energy that this {@link SolarGenerator}
     * produces during the day.
     *
     * @return The amount of energy generated at daylight
     */
    public int getDayEnergy() {
        return dayEnergy;
    }

    /**
     * This method returns the amount of energy that this {@link SolarGenerator}
     * produces during the night.
     *
     * @return The amount of energy generated at night time
     */
    public int getNightEnergy() {
        return nightEnergy;
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Override
    public int getGeneratedOutput(@Nonnull Location l, @Nonnull AZentrixFunDataContainer data) {
        World world = l.getWorld();

        if (world.getEnvironment() != Environment.NORMAL) {
            if (useNightEnergyInOtherDimensions.getValue()) {
                return getNightEnergy();
            }

            return 0;
        } else {
            boolean isDaytime = isDaytime(world);

            // Performance optimization for daytime-only solar generators
            if (!isDaytime && getNightEnergy() < 1) {
                return 0;
            } else if (!world.isChunkLoaded(l.getBlockX() >> 4, l.getBlockZ() >> 4)
                    || l.getBlock().getLightFromSky() < 15) {
                return 0;
            } else {
                return isDaytime ? getDayEnergy() : getNightEnergy();
            }
        }
    }

    /**
     * This method returns whether a given {@link World} has daytime.
     * It will also return false if a thunderstorm is active in this world.
     *
     * @param world
     *            The {@link World} to check
     *
     * @return Whether the given {@link World} has daytime and no active thunderstorm
     */
    private boolean isDaytime(World world) {
        long time = world.getTime();
        return !world.hasStorm() && !world.isThundering() && (time < 12300 || time > 23850);
    }

    @Override
    public void preRegister() {
        super.preRegister();

        // This prevents Players from toggling the Daylight sensor
        BlockUseHandler handler = PlayerRightClickEvent::cancel;
        addItemHandler(handler);
    }
}
