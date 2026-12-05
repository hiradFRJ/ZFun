package io.github.zentrixfun.zfun.core.networks.energy;

import io.github.zentrixfun.zfun.core.attributes.EnergyNetComponent;
import io.github.zentrixfun.zfun.implementation.items.electric.Capacitor;
import io.github.zentrixfun.zfun.implementation.items.electric.EnergyConnector;
import io.github.zentrixfun.zfun.implementation.items.electric.reactors.Reactor;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AGenerator;
import org.bukkit.block.Block;

/**
 * This enum contains the different types of components an {@link EnergyNet}
 * can have.
 *
 * @author TheBusyBiscuit
 * @author Linox
 * @see EnergyNetComponent
 * @see EnergyNet
 */
public enum EnergyNetComponentType {

    /**
     * A Generator generates Energy and feeds it into the network.
     * Also see: {@link AGenerator} or {@link Reactor}
     */
    GENERATOR,

    /**
     * A {@link Capacitor} stores energy from the network and provides it to any consumers.
     * It can be used as a buffer.
     */
    CAPACITOR,

    /**
     * A Consumer consumes energy from the network, most often linked to {@link AContainer}
     * or other types of machinery.
     */
    CONSUMER,

    /**
     * A Connector transmits energy through the network.
     * Also see: {@link EnergyConnector}
     */
    CONNECTOR,

    /**
     * A fallback value to use when a {@link Block} cannot be classified as any of the
     * other options.
     */
    NONE;
}
