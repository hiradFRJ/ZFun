package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

class DebugFishCommand extends SubCommand {

    @ParametersAreNonnullByDefault
    DebugFishCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "debug_fish", false);
    }

    @Override
    protected @Nonnull String getDescription() {
        return "commands.debug_fish";
    }

    @Override
    public void onExecute(CommandSender sender, String[] args) {
        if (sender instanceof Player player && sender.hasPermission("zentrixfun.debugging")) {
            player.getInventory().addItem(ZentrixFunItems.DEBUG_FISH.item());
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
        }
    }
}
