package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.api.events.AndroidMineEvent;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.handlers.BlockBreakHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * This {@link Listener} makes sure that an {@link AndroidMineEvent} gets properly propagated
 * to the {@link BlockBreakHandler#onAndroidBreak(AndroidMineEvent)} method of a placed block.
 * If that block is a {@link ZentrixFunItem} of course.
 *
 * @author TheBusyBiscuit
 *
 * @see BlockBreakHandler
 *
 */
public class MiningAndroidListener implements Listener {

    public MiningAndroidListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(ignoreCancelled = true)
    public void onAndroidMine(AndroidMineEvent e) {
        ZentrixFunItem zentrixfunItem =
                StorageCacheUtils.getZentrixFunItem(e.getBlock().getLocation());

        // Fixes #2839 - Can't believe we forgot a null check here
        if (zentrixfunItem != null) {
            zentrixfunItem.callItemHandler(BlockBreakHandler.class, handler -> {
                if (handler.isAndroidAllowed(e.getBlock())) {
                    handler.onAndroidBreak(e);
                } else {
                    e.setCancelled(true);
                }
            });
        }
    }
}
