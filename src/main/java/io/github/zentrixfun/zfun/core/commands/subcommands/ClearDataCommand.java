package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.BlockDataController;
import io.github.zentrixfun.zfun.api.geo.GEOResource;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.*;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

public class ClearDataCommand extends SubCommand {
    public static final List<String> ValidClearTypes = List.of("block", "oil");

    @ParametersAreNonnullByDefault
    public ClearDataCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "cleardata", false);
    }

    @Override
    public void onExecute(@Nonnull CommandSender sender, @Nonnull String[] args) {
        if (sender.hasPermission("zentrixfun.command.cleardata") || sender instanceof ConsoleCommandSender) {
            if (args.length == 4 && args[3].equalsIgnoreCase("confirm")) {
                List<World> worlds = new ArrayList<>();
                List<String> clearTypes = new ArrayList<>();
                String block = ZentrixFun.getLocalization().getMessage("commands.cleardata.block");
                String oil = ZentrixFun.getLocalization().getMessage("commands.cleardata.oil");
                BlockDataController controller = ZentrixFun.getDatabaseManager().getBlockDataController();
                if (args[1].equals("*")) {
                    worlds.addAll(Bukkit.getWorlds());
                } else {
                    World toAdd = Bukkit.getWorld(args[1]);
                    if (toAdd == null) {
                        ZentrixFun.getLocalization().sendMessage(sender, "commands.cleardata.worldNotFound", true);
                        return;
                    }

                    worlds.add(toAdd);
                }

                if (args[2].equals("*")) {
                    clearTypes.addAll(ValidClearTypes);
                } else if (ValidClearTypes.contains(args[2])) {
                    clearTypes.add(args[2]);
                }

                for (World world : worlds) {
                    for (String cleartype : clearTypes) {
                        if (cleartype.equals("block")) {
                            controller.removeAllDataInWorldAsync(
                                    world,
                                    () -> ZentrixFun.runSync(() -> ZentrixFun.getLocalization()
                                            .sendMessage(sender, "commands.cleardata.success", true, msg -> msg.replace(
                                                            "{0}", world.getName())
                                                    .replace("{1}", block))));
                        } else if (cleartype.equals("oil")) {
                            GEOResource oilresource = null;
                            for (GEOResource resource :
                                    ZentrixFun.getRegistry().getGEOResources().values()) {
                                if (resource.getKey()
                                        .toString()
                                        .equals(new NamespacedKey(ZentrixFun.instance(), "oil").toString())) {
                                    oilresource = resource;
                                }
                            }
                            controller.removeFromAllChunkInWorldAsync(
                                    world,
                                    oilresource.getKey().toString().replace(":", "-"),
                                    () -> ZentrixFun.runSync(() -> ZentrixFun.getLocalization()
                                            .sendMessage(sender, "commands.cleardata.success", true, msg -> msg.replace(
                                                            "{0}", world.getName())
                                                    .replace("{1}", oil))));
                        }
                    }
                }
                return;
            } else if (args.length == 3) {
                ZentrixFun.getLocalization().sendMessage(sender, "commands.cleardata.confirm", true);
                return;
            }
            ZentrixFun.getLocalization()
                    .sendMessage(
                            sender,
                            "messages.usage",
                            true,
                            msg -> msg.replace("%usage%", "/zf cleardata <World> <Type>"));
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
        }
    }

    @Nonnull
    @Override
    public String getDescription() {
        return "commands.cleardata.description";
    }
}
