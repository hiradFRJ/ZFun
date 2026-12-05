package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

/**
 * {@link ReloadCommand} is to handle reloading of zentrixfun configs
 *
 * @author StarWishsama
 */
public class ReloadCommand extends SubCommand {
    @ParametersAreNonnullByDefault
    ReloadCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "reload", false);
    }

    @Nonnull
    @Override
    protected String getDescription() {
        return "commands.reload.description";
    }

    @Override
    public void onExecute(@Nonnull CommandSender sender, @Nonnull String[] args) {
        if (sender.hasPermission("zentrixfun.command.reload") || sender instanceof ConsoleCommandSender) {
            if (ZentrixFun.getConfigManager().load(true)) {
                ZentrixFun.getLocalization().sendMessage(sender, "commands.reload.reload-success", true);
            } else {
                ZentrixFun.getLocalization().sendMessage(sender, "commands.reload.reload-failed", true);
            }
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
        }
    }
}
