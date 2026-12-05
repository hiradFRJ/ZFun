package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.armor.Parachute;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.JetBoots;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.Jetpack;
import io.github.zentrixfun.zfun.implementation.items.magical.InfusedMagnet;
import io.github.zentrixfun.zfun.implementation.tasks.player.InfusedMagnetTask;
import io.github.zentrixfun.zfun.implementation.tasks.player.JetBootsTask;
import io.github.zentrixfun.zfun.implementation.tasks.player.JetpackTask;
import io.github.zentrixfun.zfun.implementation.tasks.player.ParachuteTask;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleSneakEvent;

/**
 * This {@link Listener} is responsible for listening to the {@link PlayerToggleSneakEvent}
 * to start tasks for various gadgets that are activated by pressing shift,
 * like the {@link Jetpack} or {@link JetBoots}
 *
 * @author TheBusyBiscuit
 *
 * @see JetpackTask
 * @see JetBootsTask
 * @see ParachuteTask
 * @see InfusedMagnetTask
 *
 */
public class GadgetsListener implements Listener {

    public GadgetsListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onToggleSneak(PlayerToggleSneakEvent e) {
        if (e.isSneaking()) {
            Player p = e.getPlayer();

            if (p.getInventory().getChestplate() != null) {
                ZentrixFunItem chestplate =
                        ZentrixFunItem.getByItem(p.getInventory().getChestplate());
                handleChestplate(p, chestplate);
            }

            if (p.getInventory().getBoots() != null) {
                ZentrixFunItem boots = ZentrixFunItem.getByItem(p.getInventory().getBoots());
                handleBoots(p, boots);
            }

            if (ZentrixFunUtils.containsSimilarItem(p.getInventory(), ZentrixFunItems.INFUSED_MAGNET.item(), true)) {
                InfusedMagnet magnet = (InfusedMagnet) ZentrixFunItems.INFUSED_MAGNET.getItem();

                if (magnet.canUse(p, true)) {
                    new InfusedMagnetTask(p, magnet.getRadius()).scheduleRepeating(0, 8);
                }
            }
        }
    }

    private void handleChestplate(@Nonnull Player p, @Nullable ZentrixFunItem chestplate) {
        if (chestplate == null || !chestplate.canUse(p, true)) {
            return;
        }

        if (chestplate instanceof Jetpack jetpack) {
            double thrust = jetpack.getThrust();

            if (thrust > 0.2) {
                new JetpackTask(p, (Jetpack) chestplate).scheduleRepeating(0, 3);
            }
        } else if (chestplate instanceof Parachute) {
            new ParachuteTask(p).scheduleRepeating(0, 3);
        }
    }

    private void handleBoots(@Nonnull Player p, @Nullable ZentrixFunItem boots) {
        if (boots instanceof JetBoots jetBoots && boots.canUse(p, true)) {
            double speed = jetBoots.getSpeed();

            if (speed > 0.2) {
                new JetBootsTask(p, (JetBoots) boots).scheduleRepeating(0, 2);
            }
        }
    }
}
