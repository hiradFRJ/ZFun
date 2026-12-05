package io.github.zentrixfun.zfun.core.handlers;

import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.food.DietCookie;
import io.github.zentrixfun.zfun.implementation.items.food.FortuneCookie;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;

/**
 * This {@link ItemHandler} is triggered when the {@link ZentrixFunItem} it was assigned to
 * has been consumed.
 *
 * This {@link ItemHandler} only works for food or potions.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemHandler
 * @see SimpleZentrixFunItem
 *
 * @see FortuneCookie
 * @see DietCookie
 *
 */
@FunctionalInterface
public interface ItemConsumptionHandler extends ItemHandler {

    /**
     * This method gets fired whenever a {@link PlayerItemConsumeEvent} involving this
     * {@link ZentrixFunItem} has been triggered.
     *
     * @param e
     *            The {@link PlayerItemConsumeEvent} that was fired
     * @param p
     *            The {@link Player} who consumed the given {@link ItemStack}
     * @param item
     *            The {@link ItemStack} that was consumed
     */
    void onConsume(PlayerItemConsumeEvent e, Player p, ItemStack item);

    @Override
    default Class<? extends ItemHandler> getIdentifier() {
        return ItemConsumptionHandler.class;
    }
}
