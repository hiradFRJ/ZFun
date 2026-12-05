package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.handlers.ItemConsumptionHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;

/**
 * This {@link Listener} is responsible for handling the {@link ItemConsumptionHandler}
 * for any {@link ZentrixFunItem}.
 *
 * @author TheBusyBiscuit
 *
 */
public class ZentrixFunItemConsumeListener implements Listener {

    public ZentrixFunItemConsumeListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onConsume(PlayerItemConsumeEvent e) {
        Player p = e.getPlayer();
        ItemStack item = e.getItem();
        ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);

        if (sfItem != null) {
            if (sfItem.canUse(p, true)) {
                sfItem.callItemHandler(ItemConsumptionHandler.class, handler -> handler.onConsume(e, p, item));
            } else {
                e.setCancelled(true);
            }
        }
    }
}
