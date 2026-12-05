package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.tasks.armor.RadiationTask;
import io.github.zentrixfun.zfun.utils.RadiationUtils;
import javax.annotation.Nonnull;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;

/**
 * {@link RadioactivityListener} handles radioactivity level resets
 * on death
 *
 * @author Semisol
 */
public class RadioactivityListener implements Listener {

    public RadioactivityListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onPlayerDeath(@Nonnull PlayerDeathEvent e) {
        addGracePeriod(e.getEntity());
    }

    @EventHandler
    public void onPlayerJoin(@Nonnull PlayerJoinEvent e) {
        addGracePeriod(e.getPlayer());
    }

    private void addGracePeriod(@Nonnull Player entity) {
        RadiationUtils.clearExposure(entity);
        RadiationTask.addGracePeriod(entity);
    }
}
