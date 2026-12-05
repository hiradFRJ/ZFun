package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.block.BlockFace;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

class TeleporterCommand extends SubCommand {

    @ParametersAreNonnullByDefault
    TeleporterCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "teleporter", false);
    }

    @Override
    public void onExecute(CommandSender sender, String[] args) {
        if (sender instanceof Player player) {
            if (sender.hasPermission("zentrixfun.command.teleporter")) {
                if (args.length == 1) {
                    ZentrixFun.getGPSNetwork()
                            .getTeleportationManager()
                            .openTeleporterGUI(
                                    player,
                                    player.getUniqueId(),
                                    player.getLocation().getBlock().getRelative(BlockFace.DOWN),
                                    999999999);
                } else if (args.length == 2) {

                    @SuppressWarnings("deprecation")
                    OfflinePlayer targetPlayer = Bukkit.getOfflinePlayer(args[1]);

                    if (targetPlayer.getName() != null) {
                        ZentrixFun.getGPSNetwork()
                                .getTeleportationManager()
                                .openTeleporterGUI(
                                        player,
                                        targetPlayer.getUniqueId(),
                                        player.getLocation().getBlock().getRelative(BlockFace.DOWN),
                                        999999999);
                    } else {
                        ZentrixFun.getLocalization()
                                .sendMessage(
                                        sender, "messages.unknown-player", msg -> msg.replace("%player%", args[1]));
                    }
                } else {
                    ZentrixFun.getLocalization()
                            .sendMessage(
                                    sender, "messages.usage", msg -> msg.replace("%usage%", "/zf teleporter [Player]"));
                }
            } else {
                ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission");
            }
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.only-players");
        }
    }
}
