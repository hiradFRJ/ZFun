package io.github.zentrixfun.zfun.implementation.tasks;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ChunkDataLoadMode;
import io.github.zentrixfun.zfun.internal.xzavier.storage.listener.ChunkListener;
import io.github.zentrixfun.zfun.internal.xzavier.storage.listener.WorldListener;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.listeners.TeleporterListener;
import io.github.zentrixfun.zfun.implementation.setup.PostSetup;
import javax.annotation.Nonnull;
import org.bukkit.Bukkit;

/**
 * This Task initializes all items, some listeners and various other stuff.
 * This has been moved to its own class to make timings log easier to read, so
 * they say "ZentrixFunStartupTask" instead of "ZentrixFun:lambda:123456789".
 *
 * @author TheBusyBiscuit
 *
 */
public class ZentrixFunStartupTask implements Runnable {

    private final ZentrixFun plugin;
    private final Runnable runnable;

    /**
     * This initializes our {@link ZentrixFunStartupTask} for the given {@link ZentrixFun}.
     *
     * @param plugin
     *            The main instance of our {@link ZentrixFun}
     * @param runnable
     *            A {@link Runnable} containing additional operations that need to be run
     */
    public ZentrixFunStartupTask(@Nonnull ZentrixFun plugin, @Nonnull Runnable runnable) {
        this.plugin = plugin;
        this.runnable = runnable;
    }

    @Override
    public void run() {
        runnable.run();

        // Load all items
        PostSetup.loadItems();

        // Load all worlds
        ZentrixFun.getWorldSettingsService().load(Bukkit.getWorlds());

        // Load/Unload Worlds, only after all plugins have started up. Fixes #2862
        plugin.getServer().getPluginManager().registerEvents(new ChunkListener(), plugin);
        if (ZentrixFun.getDatabaseManager().getChunkDataLoadMode() == ChunkDataLoadMode.LOAD_ON_STARTUP) {
            plugin.getServer().getPluginManager().registerEvents(new WorldListener(), plugin);
        }

        // Only load this Listener if the corresponding items are enabled
        if (isEnabled("ELEVATOR_PLATE", "GPS_ACTIVATION_DEVICE_SHARED", "GPS_ACTIVATION_DEVICE_PERSONAL")) {
            new TeleporterListener(plugin);
        }
    }

    private boolean isEnabled(String... itemIds) {
        for (String id : itemIds) {
            ZentrixFunItem item = ZentrixFunItem.getById(id);

            if (item != null && !item.isDisabled()) {
                return true;
            }
        }

        return false;
    }
}
