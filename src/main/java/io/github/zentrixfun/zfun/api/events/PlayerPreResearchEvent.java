package io.github.zentrixfun.zfun.api.events;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.apache.commons.lang.Validate;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.researches.Research;
import io.github.zentrixfun.zfun.implementation.guide.CheatSheetZentrixFunGuide;
import io.github.zentrixfun.zfun.implementation.guide.SurvivalZentrixFunGuide;

/**
 * This {@link Event} is called whenever a {@link Player} clicks to unlock a {@link Research}.
 * This is called before {@link Research#canUnlock(Player)}.
 * The {@link Event} is not called for {@link CheatSheetZentrixFunGuide}.
 *
 * @author uiytt
 *
 * @see SurvivalZentrixFunGuide
 *
 */
public class PlayerPreResearchEvent extends Event implements Cancellable {

    private static final HandlerList handlers = new HandlerList();

    private final Player player;
    private final Research research;
    private final ZentrixFunItem zentrixfunItem;
    private boolean cancelled;

    @ParametersAreNonnullByDefault
    public PlayerPreResearchEvent(Player p, Research research, ZentrixFunItem zentrixfunItem) {
        Validate.notNull(p, "The Player cannot be null");
        Validate.notNull(research, "Research cannot be null");
        Validate.notNull(zentrixfunItem, "ZentrixFunItem cannot be null");

        this.player = p;
        this.research = research;
        this.zentrixfunItem = zentrixfunItem;
    }

    @Nonnull
    public Player getPlayer() {
        return player;
    }

    @Nonnull
    public Research getResearch() {
        return research;
    }

    @Nonnull
    public ZentrixFunItem getZentrixFunItem() {
        return zentrixfunItem;
    }

    @Nonnull
    public static HandlerList getHandlerList() {
        return handlers;
    }

    @Nonnull
    @Override
    public HandlerList getHandlers() {
        return getHandlerList();
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
}
