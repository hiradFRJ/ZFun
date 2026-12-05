package io.github.zentrixfun.zfun.internal.xzavier.storage.listener;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.WorldLoadEvent;

public class WorldListener implements Listener {

    @EventHandler
    public void onChunkLoad(WorldLoadEvent e) {
        ZentrixFun.getDatabaseManager().getBlockDataController().loadWorld(e.getWorld());
    }
}
