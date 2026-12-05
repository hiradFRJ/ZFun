package io.github.zentrixfun.zfun.internal.xzavier.storage.event;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunChunkData;
import javax.annotation.Nonnull;
import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class ZentrixFunChunkDataLoadEvent extends Event {
    private static final HandlerList handlers = new HandlerList();
    private final ZentrixFunChunkData chunkData;

    public ZentrixFunChunkDataLoadEvent(ZentrixFunChunkData chunkData) {
        this.chunkData = chunkData;
    }

    public ZentrixFunChunkData getChunkData() {
        return chunkData;
    }

    public World getWorld() {
        return getChunk().getWorld();
    }

    public Chunk getChunk() {
        return chunkData.getChunk();
    }

    public static @Nonnull HandlerList getHandlerList() {
        return handlers;
    }

    @Override
    public @Nonnull HandlerList getHandlers() {
        return getHandlerList();
    }
}
