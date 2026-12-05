package io.github.zentrixfun.zfun.implementation.listeners.entity;

import io.github.bakedlibs.dough.items.ItemUtils;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.core.attributes.ProtectionType;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.Optional;
import javax.annotation.Nonnull;
import org.bukkit.entity.Bee;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link Listener} for Hazmat Suit's {@link Bee} sting protection.
 * Only applied if the whole set is worn.
 *
 * @author Linox
 *
 */
public class BeeListener implements Listener {

    public BeeListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        if (e.getDamager() instanceof Bee && e.getEntity() instanceof Player) {
            Player p = (Player) e.getEntity();
            Optional<PlayerProfile> optional = PlayerProfile.find(p);

            if (!optional.isPresent()) {
                PlayerProfile.request(p);
                return;
            }

            PlayerProfile profile = optional.get();

            if (profile.hasFullProtectionAgainst(ProtectionType.BEES)) {
                for (ItemStack armor : p.getInventory().getArmorContents()) {
                    if (armor != null) {
                        ItemUtils.damageItem(armor, 1, false);
                    }
                }

                e.setDamage(0D);
            }
        }
    }
}
