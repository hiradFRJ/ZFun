package io.github.zentrixfun.zfun.internal.xzavier.chat.listener;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerChatListener implements Listener {

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onChat(AsyncPlayerChatEvent e) {
        ZentrixFun.getChatCatcher().pollCatcher(e.getPlayer().getUniqueId()).ifPresent(h -> {
            e.setCancelled(true);
            ZentrixFun.runSync(() -> h.accept(e.getMessage()));
        });
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onLeave(PlayerQuitEvent e) {
        ZentrixFun.getChatCatcher().pollCatcher(e.getPlayer().getUniqueId());
    }
}
