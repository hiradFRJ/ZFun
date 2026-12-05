package io.github.zentrixfun.zfun.core.handlers;

import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;

/**
 * If this {@link ItemHandler} is added to a {@link ZentrixFunItem} it will listen
 * for any {@link EntityDeathEvent} that was triggered by a {@link Player} using
 * the {@link ZentrixFunItem} this {@link EntityKillHandler} was linked to.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemHandler
 * @see SimpleZentrixFunItem
 *
 */
@FunctionalInterface
public interface EntityKillHandler extends ItemHandler {

    void onKill(EntityDeathEvent e, Entity entity, Player killer, ItemStack item);

    @Override
    default Class<? extends ItemHandler> getIdentifier() {
        return EntityKillHandler.class;
    }
}
