package io.github.zentrixfun.zfun.api.events;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

/**
 * This {@link Event} is fired whenever a {@link ZentrixFunItem} is placed as a {@link Block} in the world.
 *
 * @author J3fftw1
 */
public class ZentrixFunBlockPlaceEvent extends Event implements Cancellable {

    private static final HandlerList handlers = new HandlerList();

    private final Block blockPlaced;
    private final ZentrixFunItem zentrixfunItem;
    private final ItemStack placedItem;
    private final Player player;

    private boolean cancelled = false;

    /**
     * @param player
     *        The {@link Player} who placed this {@link ZentrixFunItem}
     * @param placedItem
     *        The {@link ItemStack} held by the {@link Player}
     * @param blockPlaced
     *        The {@link Block} placed by the {@link Player}
     * @param zentrixfunItem
     *        The {@link ZentrixFunItem} within the {@link ItemStack}
     */
    @ParametersAreNonnullByDefault
    public ZentrixFunBlockPlaceEvent(Player player, ItemStack placedItem, Block blockPlaced, ZentrixFunItem zentrixfunItem) {
        super();

        this.player = player;
        this.placedItem = placedItem;
        this.blockPlaced = blockPlaced;
        this.zentrixfunItem = zentrixfunItem;
    }

    /**
     * This gets the placed {@link Block}
     *
     * @return The placed {@link Block}
     */
    public @Nonnull Block getBlockPlaced() {
        return blockPlaced;
    }

    /**
     * This gets the {@link ZentrixFunItem} being placed
     *
     * @return The {@link ZentrixFunItem} being placed
     */
    public @Nonnull ZentrixFunItem getZentrixFunItem() {
        return zentrixfunItem;
    }

    /**
     * This gets the placed {@link ItemStack}.
     *
     * @return The placed {@link ItemStack}
     */
    public @Nonnull ItemStack getItemStack() {
        return placedItem;
    }

    /**
     * This gets the {@link Player}
     *
     * @return The {@link Player}
     */
    public @Nonnull Player getPlayer() {
        return player;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public static @Nonnull HandlerList getHandlerList() {
        return handlers;
    }

    @Override
    public @Nonnull HandlerList getHandlers() {
        return getHandlerList();
    }
}
