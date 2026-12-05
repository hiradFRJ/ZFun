package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.handlers.BowShootHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.weapons.ZentrixFunBow;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;

/**
 * This {@link Listener} is responsible for tracking {@link Arrow Arrows} fired from a
 * {@link ZentrixFunBow}.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunBow
 *
 */
public class ZentrixFunBowListener implements Listener {

    private final Map<UUID, ZentrixFunBow> projectiles = new HashMap<>();

    public void register(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    /**
     * This returns a {@link HashMap} holding the {@link UUID} of a {@link Arrow} and the
     * associated {@link ZentrixFunBow} with which this {@link Arrow} was fired from.
     *
     * @return A {@link HashMap} with all actively tracked {@link Arrow Arrows}
     */
    @Nonnull
    public Map<UUID, ZentrixFunBow> getProjectileData() {
        return projectiles;
    }

    @EventHandler
    public void onBowUse(EntityShootBowEvent e) {
        if (e.getEntity() instanceof Player && e.getProjectile() instanceof Arrow) {
            ZentrixFunItem bow = ZentrixFunItem.getByItem(e.getBow());

            if (bow instanceof ZentrixFunBow zentrixfunBow) {
                projectiles.put(e.getProjectile().getUniqueId(), zentrixfunBow);
            }
        }
    }

    @EventHandler
    public void onArrowHit(ProjectileHitEvent e) {
        ZentrixFun.runSync(
                () -> {
                    if (e.getEntity().isValid() && e.getEntity() instanceof Arrow) {
                        projectiles.remove(e.getEntity().getUniqueId());
                    }
                },
                4L);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onArrowSuccessfulHit(EntityDamageByEntityEvent e) {
        if (e.getDamager() instanceof Arrow
                && e.getEntity() instanceof LivingEntity
                && e.getCause() != EntityDamageEvent.DamageCause.ENTITY_EXPLOSION) {
            ZentrixFunBow bow = projectiles.remove(e.getDamager().getUniqueId());

            if (!e.isCancelled() && bow != null) {
                bow.callItemHandler(BowShootHandler.class, handler -> handler.onHit(e, (LivingEntity) e.getEntity()));
            }
        }
    }
}
