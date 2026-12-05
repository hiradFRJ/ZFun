package io.github.zentrixfun.zfun.api.events;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * This {@link Event} is fired after {@link ZentrixFun} finishes loading the
 * {@link ZentrixFunItem} registry. We recommend listening to this event if you
 * want to register recipes using items from other addons.
 *
 * @author ProfElements
 */
public class ZentrixFunItemRegistryFinalizedEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    public ZentrixFunItemRegistryFinalizedEvent() {}

    @Nonnull
    public static HandlerList getHandlerList() {
        return handlers;
    }

    @Nonnull
    @Override
    public HandlerList getHandlers() {
        return getHandlerList();
    }
}
