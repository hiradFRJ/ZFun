package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.bakedlibs.dough.common.PlayerList;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.Optional;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

class StatsCommand extends SubCommand {

    @ParametersAreNonnullByDefault
    StatsCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "stats", false);
    }

    @Override
    public void onExecute(CommandSender sender, String[] args) {
        // Check if researching is even enabled
        if (!ZentrixFun.getConfigManager().isResearchingEnabled()) {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.researching-is-disabled");
            return;
        }

        if (args.length > 1) {
            if (sender.hasPermission("zentrixfun.stats.others") || sender instanceof ConsoleCommandSender) {
                Optional<Player> player = PlayerList.findByName(args[1]);

                if (player.isPresent()) {
                    PlayerProfile.get(player.get(), profile -> profile.sendStats(sender));
                } else {
                    ZentrixFun.getLocalization()
                            .sendMessage(sender, "messages.not-online", true, msg -> msg.replace("%player%", args[1]));
                }
            } else {
                ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
            }
        } else if (sender instanceof Player player) {
            PlayerProfile.get(player, profile -> profile.sendStats(sender));
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.only-players", true);
        }
    }
}
