package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.Rechargeable;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * {@link ChargeCommand} adds an in game command which charges any {@link Rechargeable}
 * item to maximum charge, defined by {@link Rechargeable#getMaxItemCharge(ItemStack)}.
 *
 * @author FluffyBear
 *
 */
class ChargeCommand extends SubCommand {

    @ParametersAreNonnullByDefault
    ChargeCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "charge", false);
    }

    @Override
    protected String getDescription() {
        return "commands.charge.description";
    }

    @Override
    public void onExecute(CommandSender sender, String[] args) {
        if (sender instanceof Player player) {
            if (sender.hasPermission("zentrixfun.command.charge")) {
                ItemStack item = player.getInventory().getItemInMainHand();
                ZentrixFunItem zentrixfunItem = ZentrixFunItem.getByItem(item);

                if (zentrixfunItem instanceof Rechargeable rechargeableItem) {
                    rechargeableItem.setItemCharge(item, rechargeableItem.getMaxItemCharge(item));
                    ZentrixFun.getLocalization().sendMessage(sender, "commands.charge.charge-success", true);
                } else {
                    ZentrixFun.getLocalization().sendMessage(sender, "commands.charge.not-rechargeable", true);
                }
            } else {
                ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
            }
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.only-players", true);
        }
    }
}
