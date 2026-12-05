package io.github.zentrixfun.zfun.implementation.items.cargo;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import javax.annotation.Nonnull;
import org.bukkit.block.Block;

/**
 * This interface marks a {@link ZentrixFunItem} as a {@link CargoNode}.
 * <p>
 * Do not implement this interface yourself, it will not have any effect.
 *
 * @author TheBusyBiscuit
 *
 */
public interface CargoNode {

    /**
     * This returns the selected channel for the given {@link Block}.
     *
     * @param b
     *            The {@link Block}
     *
     * @return The channel which this {@link CargoNode} is currently on
     */
    int getSelectedChannel(@Nonnull Block b);

    /**
     * This returns whether this {@link CargoNode} has item filtering capabilities.
     *
     * @return Whether this {@link CargoNode} can filter items
     */
    boolean hasItemFilter();
}
