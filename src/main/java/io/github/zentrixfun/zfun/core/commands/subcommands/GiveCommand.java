package io.github.zentrixfun.zfun.core.commands.subcommands;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import io.github.bakedlibs.dough.common.CommonPatterns;
import io.github.bakedlibs.dough.common.PlayerList;
import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.core.multiblocks.MultiBlockMachine;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;

class GiveCommand extends SubCommand {

    private static final String PLACEHOLDER_PLAYER = "%player%";
    private static final String PLACEHOLDER_ITEM = "%item%";
    private static final String PLACEHOLDER_AMOUNT = "%amount%";

    @ParametersAreNonnullByDefault
    GiveCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "give", false);
    }

    @Override
    public void onExecute(CommandSender sender, String[] args) {
        if (sender.hasPermission("zentrixfun.cheat.items") || !(sender instanceof Player)) {
            if (args.length > 2) {
                Optional<Player> player = PlayerList.findByName(args[1]);

                if (player.isPresent()) {
                    Player p = player.get();

                    ZentrixFunItem sfItem = ZentrixFunItem.getById(args[2].toUpperCase(Locale.ROOT));

                    if (sfItem != null) {
                        giveItem(sender, p, sfItem, args);
                    } else {
                        ZentrixFun.getLocalization()
                                .sendMessage(
                                        sender,
                                        "messages.invalid-item",
                                        true,
                                        msg -> msg.replace(PLACEHOLDER_ITEM, args[2]));
                    }
                } else {
                    ZentrixFun.getLocalization()
                            .sendMessage(
                                    sender,
                                    "messages.not-online",
                                    true,
                                    msg -> msg.replace(PLACEHOLDER_PLAYER, args[1]));
                }
            } else {
                ZentrixFun.getLocalization()
                        .sendMessage(
                                sender,
                                "messages.usage",
                                true,
                                msg -> msg.replace("%usage%", "/zf give <Player> <ZentrixFun Item> [Amount]"));
            }
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
        }
    }

    private void giveItem(CommandSender sender, Player p, ZentrixFunItem sfItem, String[] args) {
        if (sfItem instanceof MultiBlockMachine) {
            ZentrixFun.getLocalization().sendMessage(sender, "guide.cheat.no-multiblocks");
        } else {
            int amount = parseAmount(args);

            if (amount > 0) {
                ZentrixFun.getLocalization().sendMessage(p, "messages.given-item", true, msg -> msg.replace(
                                PLACEHOLDER_ITEM, sfItem.getItemName())
                        .replace(PLACEHOLDER_AMOUNT, String.valueOf(amount)));
                Map<Integer, ItemStack> excess =
                        p.getInventory().addItem(ItemStackFactory.create(sfItem.getItem(), amount));
                if (ZentrixFun.getCfg().getBoolean("options.drop-excess-zf-give-items") && !excess.isEmpty()) {
                    for (ItemStack is : excess.values()) {
                        p.getWorld().dropItem(p.getLocation(), is);
                    }
                }

                ZentrixFun.getLocalization()
                        .sendMessage(sender, "messages.give-item", true, msg -> msg.replace(PLACEHOLDER_PLAYER, args[1])
                                .replace(PLACEHOLDER_ITEM, sfItem.getItemName())
                                .replace(PLACEHOLDER_AMOUNT, String.valueOf(amount)));
            } else {
                ZentrixFun.getLocalization()
                        .sendMessage(
                                sender,
                                "messages.invalid-amount",
                                true,
                                msg -> msg.replace(PLACEHOLDER_AMOUNT, args[3]));
            }
        }
    }

    private int parseAmount(String[] args) {
        int amount = 1;

        if (args.length == 4) {
            if (CommonPatterns.NUMERIC.matcher(args[3]).matches()) {
                amount = Integer.parseInt(args[3]);
            } else {
                return 0;
            }
        }

        return amount;
    }
}
