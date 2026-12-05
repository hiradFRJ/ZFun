package io.github.zentrixfun.zfun.internal.norain.listener;

import io.github.zentrixfun.zfun.internal.xzavier.storage.migrator.BlockStorageMigrator;
import io.github.zentrixfun.zfun.internal.xzavier.storage.migrator.PlayerProfileMigrator;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class ZentrixFunMigrateListener implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        var p = e.getPlayer();

        if ((PlayerProfileMigrator.getInstance().hasOldData()
                        || BlockStorageMigrator.getInstance().hasOldData())
                && p.hasPermission("zentrixfun.command.migrate")) {
            p.sendMessage(
                    ChatColor.translateAlternateColorCodes(
                            '&',
                            "&cDetected legacy data stored in files. Please run /zf migrate to move the old data into the database!"));
        }
    }

    public void register(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }
}
