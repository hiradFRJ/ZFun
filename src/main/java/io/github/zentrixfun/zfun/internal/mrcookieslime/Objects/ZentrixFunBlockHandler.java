package io.github.zentrixfun.zfun.internal.mrcookieslime.Objects;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.handlers.BlockBreakHandler;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.UnregisterReason;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

/**
 * A {@link ZentrixFunBlockHandler} handles breaking and placing of blocks.
 * You can use this class to initialize block data but also to correctly
 * destroy blocks.
 * <p>
 * {@code ZentrixFunItem.registerBlockHandler(String, ZentrixFunBlockHandler); }
 *
 * @author TheBusyBiscuit
 *
 * @deprecated Please use the {@link BlockBreakHandler} instead.
 */
@Deprecated
@FunctionalInterface
public interface ZentrixFunBlockHandler {

    /**
     * This method gets called when the {@link Block} is broken.
     * The {@link Player} will be null if the {@link Block} exploded
     *
     * @param p
     *            The {@link Player} who broke the {@link Block}
     * @param b
     *            The {@link Block} that was broken
     * @param item
     *            The {@link ZentrixFunItem} that was stored in that {@link Block}
     * @param reason
     *            The reason for the {@link Block} breaking
     * @return Whether the {@link Event} should be cancelled
     */
    boolean onBreak(Player p, Block b, ZentrixFunItem item, UnregisterReason reason);
}
