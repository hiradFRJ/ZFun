package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.AZentrixFunDataContainer;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.BlockDataConfigWrapper;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.core.networks.energy.EnergyNet;
import io.github.zentrixfun.zfun.core.networks.energy.EnergyNetComponentType;
import io.github.zentrixfun.zfun.implementation.items.electric.AbstractEnergyProvider;
import io.github.zentrixfun.zfun.implementation.items.electric.reactors.Reactor;
import javax.annotation.Nonnull;
import me.mrCookieSlime.CSCoreLibPlugin.Configuration.Config;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AGenerator;
import org.bukkit.Location;

/**
 * An {@link EnergyNetProvider} is an extension of {@link EnergyNetComponent} which provides
 * energy to an {@link EnergyNet}.
 * It must be implemented on any Generator or {@link Reactor}.
 *
 * @author TheBusyBiscuit
 * @see EnergyNet
 * @see EnergyNetComponent
 * @see AbstractEnergyProvider
 * @see AGenerator
 * @see Reactor
 */
public interface EnergyNetProvider extends EnergyNetComponent {

    @Override
    @Nonnull
    default EnergyNetComponentType getEnergyComponentType() {
        return EnergyNetComponentType.GENERATOR;
    }

    /**
     * @deprecated use {@link EnergyNetProvider#getGeneratedOutput(Location, AZentrixFunDataContainer)} instead
     *
     * @param l The {@link Location} of this {@link EnergyNetProvider}
     * @param data The stored {@link ZentrixFunBlockData}
     * @return The generated output energy of this {@link EnergyNetProvider}
     */
    @Deprecated(forRemoval = true)
    default int getGeneratedOutput(@Nonnull Location l, @Nonnull ZentrixFunBlockData data) {
        return getGeneratedOutput(l, new BlockDataConfigWrapper(data));
    }

    /**
     * This method returns how much energy this {@link EnergyNetProvider} provides to the {@link EnergyNet}.
     * Stored energy does not have to be handled in here.
     * <br/>
     * if your machine outputs energy values higher than Integer.MAX_VALUE,
     * please return Integer.MAX_VALUE here
     * and override {@link EnergyNetProvider#getGeneratedOutputLong(Location, ZentrixFunBlockData)} instead.
     *
     * @param l    The {@link Location} of this {@link EnergyNetProvider}
     * @param data The stored {@link ZentrixFunBlockData}
     * @return The generated output energy of this {@link EnergyNetProvider}.
     */
    default int getGeneratedOutput(@Nonnull Location l, @Nonnull AZentrixFunDataContainer data) {
        if (data instanceof ZentrixFunBlockData blockData) {
            return getGeneratedOutput(l, blockData);
        }

        throw new IllegalStateException(
                "You must implement getGeneratedOutput for " + data.getClass().getName());
    }

    /**
     * @deprecated use {@link EnergyNetProvider#getGeneratedOutputLong(Location, ZentrixFunBlockData)} instead
     *
     * This method only for backward compatibility.
     *
     * @param l The {@link Location} of this {@link EnergyNetProvider}
     * @param data The stored {@link Config}
     * @return The generated output energy of this {@link EnergyNetProvider}
     */
    @Deprecated(forRemoval = true)
    default int getGeneratedOutput(@Nonnull Location l, @Nonnull Config data) {
        return 0;
    }

    /**
     * @deprecated use {@link EnergyNetProvider#getGeneratedOutputLong(Location, AZentrixFunDataContainer)} instead
     *
     * @param l    The {@link Location} of this {@link EnergyNetProvider}
     * @param data The stored block data
     * @return The generated output energy of this {@link EnergyNetProvider}.
     */
    @Deprecated(forRemoval = true)
    default long getGeneratedOutputLong(@Nonnull Location l, @Nonnull ZentrixFunBlockData data) {
        return getGeneratedOutput(l, (AZentrixFunDataContainer) data);
    }

    /**
     * This method returns how much energy this {@link EnergyNetProvider} provides to the {@link EnergyNet}.
     * We call this method every time we tick a energy regulator, so make sure to keep it light and fast.
     * Stored energy does not have to be handled in here.
     *
     * @param l    The {@link Location} of this {@link EnergyNetProvider}
     * @param data The stored block data
     * @return The generated output energy of this {@link EnergyNetProvider}.
     */
    default long getGeneratedOutputLong(@Nonnull Location l, @Nonnull AZentrixFunDataContainer data) {
        if (data instanceof ZentrixFunBlockData blockData) {
            return getGeneratedOutputLong(l, blockData);
        }

        return getGeneratedOutput(l, data);
    }

    /**
     * This method returns whether the given {@link Location} is going to explode on the
     * next tick.
     *
     * @param l    The {@link Location} of this {@link EnergyNetProvider}
     * @param data The stored block data
     * @return Whether or not this {@link Location} will explode.
     */
    default boolean willExplode(@Nonnull Location l, @Nonnull AZentrixFunDataContainer data) {
        if (data instanceof ZentrixFunBlockData blockData) {
            return willExplode(l, blockData);
        }

        throw new IllegalStateException(
                "You must implement willExplode for " + data.getClass().getName());
    }

    /**
     * @deprecated Use {@link EnergyNetProvider#willExplode(Location, AZentrixFunDataContainer)} instead
     *
     * @param l    The {@link Location} of this {@link EnergyNetProvider}
     * @param data The stored block data
     * @return Whether or not this {@link Location} will explode.
     */
    @Deprecated(forRemoval = true)
    default boolean willExplode(@Nonnull Location l, @Nonnull ZentrixFunBlockData data) {
        return willExplode(l, new BlockDataConfigWrapper(data));
    }

    /**
     * @deprecated use {@link EnergyNetProvider#willExplode(Location, ZentrixFunBlockData)} instead
     *
     * This method only for backward compatibility.
     *
     * @param l    The {@link Location} of this {@link EnergyNetProvider}
     * @param data The stored block data
     * @return Whether or not this {@link Location} will explode.
     */
    @Deprecated(forRemoval = true)
    default boolean willExplode(@Nonnull Location l, @Nonnull Config data) {
        return false;
    }
}
