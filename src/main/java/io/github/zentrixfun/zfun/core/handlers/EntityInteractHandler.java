package io.github.zentrixfun.zfun.core.handlers;

import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.listeners.entity.EntityInteractionListener;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

/**
 * This is triggered when a {@link Player} interacts with an {@link Entity}.
 *
 * @author Linox
 *
 * @see EntityInteractionListener
 * @see ItemHandler
 * @see SimpleZentrixFunItem
 *
 */
@FunctionalInterface
public interface EntityInteractHandler extends ItemHandler {

    /**
     * This function is triggered when a {@link Player} right clicks with the assigned {@link ZentrixFunItem}
     * in his hand.
     *
     * @param e
     *            The {@link PlayerInteractAtEntityEvent} which was called
     * @param item
     *            The {@link ItemStack} that was held and used while triggering
     * @param offHand
     *            <code>true</code> if the {@link EquipmentSlot} is off hand
     */
    void onInteract(PlayerInteractEntityEvent e, ItemStack item, boolean offHand);

    @Override
    default Class<? extends ItemHandler> getIdentifier() {
        return EntityInteractHandler.class;
    }
}
