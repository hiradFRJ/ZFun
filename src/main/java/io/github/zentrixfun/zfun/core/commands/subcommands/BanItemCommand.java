package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * This is our class for the /zf banitem subcommand.
 *
 * @author Ddggdd135
 */
public class BanItemCommand extends SubCommand {

    private static final String PLACEHOLDER_ITEM = "%item%";

    @ParametersAreNonnullByDefault
    public BanItemCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "banitem", false);
    }

    @Override
    public void onExecute(@Nonnull CommandSender sender, @Nonnull String[] args) {
        if (sender.hasPermission("zentrixfun.command.banitem") || sender instanceof ConsoleCommandSender) {
            if (args.length >= 2) {
                ZentrixFunItem item = ZentrixFunItem.getById(args[1]);
                if (item != null) {
                    banItem(item, sender);
                    return;
                }
                ZentrixFun.getLocalization()
                        .sendMessage(
                                sender, "messages.invalid-item", true, msg -> msg.replace(PLACEHOLDER_ITEM, args[1]));
                return;
            }
            if (sender instanceof Player player) {
                ItemStack itemOnHand = player.getInventory().getItemInMainHand();
                if (!itemOnHand.getType().isAir()) {
                    ZentrixFunItem item = ZentrixFunItem.getByItem(itemOnHand);
                    if (item != null) {
                        banItem(item, sender);
                        return;
                    }
                }
                ZentrixFun.getLocalization().sendMessage(sender, "invalid-item-in-hand", true);
                return;
            }
            ZentrixFun.getLocalization()
                    .sendMessage(
                            sender,
                            "messages.usage",
                            true,
                            msg -> msg.replace("%usage%", "/zf banitem <ZentrixFun Item>"));
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
        }
    }

    @Nonnull
    @Override
    public String getDescription() {
        return "commands.banitem.description";
    }

    private static void banItem(ZentrixFunItem zentrixfunItem, CommandSender sender) {
        zentrixfunItem.disable();
        ZentrixFun.getItemCfg().setValue(zentrixfunItem.getId() + ".enabled", false);
        ZentrixFun.getItemCfg().save();
        ZentrixFun.getLocalization().sendMessage(sender, "commands.banitem.success", true);
    }
}
