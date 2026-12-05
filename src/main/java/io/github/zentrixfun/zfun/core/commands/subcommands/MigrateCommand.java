package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.internal.xzavier.storage.migrator.BlockStorageMigrator;
import io.github.zentrixfun.zfun.internal.xzavier.storage.migrator.MigrateStatus;
import io.github.zentrixfun.zfun.internal.xzavier.storage.migrator.PlayerProfileMigrator;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.logging.Level;
import javax.annotation.Nonnull;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

public class MigrateCommand extends SubCommand {
    MigrateCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "migrate", false);
    }

    @Nonnull
    @Override
    protected String getDescription() {
        return "commands.migrate.description";
    }

    @Override
    public void onExecute(@Nonnull CommandSender sender, @Nonnull String[] args) {
        if (sender.hasPermission("zentrixfun.command.migrate") || sender instanceof ConsoleCommandSender) {
            if (args.length > 1 && args[1].equalsIgnoreCase("confirm")) {
                ZentrixFun.getLocalization().sendMessage(sender, "commands.migrate.started", true);

                Bukkit.getScheduler().runTaskAsynchronously(ZentrixFun.instance(), () -> {
                    try {
                        var status = PlayerProfileMigrator.getInstance().migrateData();
                        sendMigrateStatus("playerdata", sender, status);
                    } catch (Exception e) {
                        ZentrixFun.getLocalization().sendMessage(sender, "commands.migrate.failed", true);
                        plugin.getLogger().log(Level.WARNING, "An unexpected error occurred while migrating data", e);
                    }
                });

                Bukkit.getScheduler().runTaskAsynchronously(ZentrixFun.instance(), () -> {
                    try {
                        var status = BlockStorageMigrator.getInstance().migrateData();
                        sendMigrateStatus("blockdata", sender, status);
                    } catch (Exception e) {
                        ZentrixFun.getLocalization().sendMessage(sender, "commands.migrate.failed", true);
                        plugin.getLogger().log(Level.WARNING, "An unexpected error occurred while migrating data", e);
                    }
                });
            } else {
                ZentrixFun.getLocalization().sendMessage(sender, "commands.migrate.confirm", true);
            }
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
        }
    }

    private void sendMigrateStatus(@Nonnull String migrateType, @Nonnull CommandSender sender, MigrateStatus status) {
        switch (status) {
            case SUCCESS -> ZentrixFun.getLocalization()
                    .sendMessage(
                            sender,
                            "commands.migrate.success",
                            true,
                            msg -> msg.replace("%migrate_type%", migrateType));
            case FAILED -> ZentrixFun.getLocalization().sendMessage(sender, "commands.migrate.failed", true);
            case MIGRATING -> ZentrixFun.getLocalization().sendMessage(sender, "commands.migrate.in-progress", true);
            case MIGRATED -> ZentrixFun.getLocalization().sendMessage(sender, "commands.migrate.already-migrated", true);
        }
    }
}
