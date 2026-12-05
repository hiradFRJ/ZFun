package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.api.events.ExplosiveToolBreakBlocksEvent;
import io.github.zentrixfun.zfun.api.events.ZentrixFunBlockBreakEvent;
import io.github.zentrixfun.zfun.api.events.ZentrixFunBlockPlaceEvent;
import io.github.zentrixfun.zfun.api.network.Network;
import io.github.zentrixfun.zfun.core.networks.NetworkManager;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

/**
 * This {@link Listener} is responsible for all updates to a {@link Network}.
 *
 * @author meiamsome
 * @author TheBusyBiscuit
 *
 * @see Network
 * @see NetworkManager
 *
 */
public class NetworkListener implements Listener {

    /**
     * Our {@link NetworkManager} instance.
     */
    private final NetworkManager manager;

    public NetworkListener(@Nonnull ZentrixFun plugin, @Nonnull NetworkManager manager) {
        this.manager = manager;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onBlockBreak(ZentrixFunBlockBreakEvent e) {
        manager.updateAllNetworks(e.getBlockBroken().getLocation());
    }

    @EventHandler
    public void onBlockPlace(ZentrixFunBlockPlaceEvent e) {
        manager.updateAllNetworks(e.getBlockPlaced().getLocation());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onExplosiveToolUse(ExplosiveToolBreakBlocksEvent e) {
        // Fixes #3013 - Also update networks when using an explosive tool
        for (Block b : e.getAdditionalBlocks()) {
            manager.updateAllNetworks(b.getLocation());
        }
    }
}
