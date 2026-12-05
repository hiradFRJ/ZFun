package io.github.zentrixfun.zfun.internal.xzavier.storage.listener;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.ChunkLoadEvent;

public class ChunkListener implements Listener {

    @EventHandler
    public void onChunkLoad(ChunkLoadEvent e) {
        ZentrixFun.getDatabaseManager().getBlockDataController().loadChunk(e.getChunk(), e.isNewChunk());
    }
}
