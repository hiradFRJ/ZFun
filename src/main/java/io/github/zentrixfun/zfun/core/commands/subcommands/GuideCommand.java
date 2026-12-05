package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideMode;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

class GuideCommand extends SubCommand {

    @ParametersAreNonnullByDefault
    GuideCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "guide", false);
    }

    @Override
    public void onExecute(CommandSender sender, String[] args) {
        if (sender instanceof Player player) {
            if (sender.hasPermission("zentrixfun.command.guide")) {
                ZentrixFunGuideMode design = ZentrixFunGuide.getDefaultMode();
                player.getInventory().addItem(ZentrixFunGuide.getItem(design).clone());
            } else {
                ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
            }
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.only-players", true);
        }
    }
}
