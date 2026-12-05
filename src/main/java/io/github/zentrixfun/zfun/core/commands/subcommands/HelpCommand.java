package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.command.CommandSender;

class HelpCommand extends SubCommand {

    @ParametersAreNonnullByDefault
    HelpCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "help", false);
    }

    @Override
    public void onExecute(CommandSender sender, String[] args) {
        cmd.sendHelp(sender);
    }
}
