package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

/**
 * This is our class for the /zf unbanitem subcommand.
 *
 * @author Ddggdd135
 */
public class UnbanItemCommand extends SubCommand {

    private static final String PLACEHOLDER_ITEM = "%item%";

    @ParametersAreNonnullByDefault
    public UnbanItemCommand(ZentrixFun plugin, ZentrixFunCommand cmd) {
        super(plugin, cmd, "unbanitem", false);
    }

    @Override
    public void onExecute(@Nonnull CommandSender sender, @Nonnull String[] args) {
        if (sender.hasPermission("zentrixfun.command.unbanitem") || sender instanceof ConsoleCommandSender) {
            if (args.length >= 2) {
                ZentrixFunItem item = ZentrixFunItem.getById(args[1]);
                if (item != null) {
                    item.enable();
                    ZentrixFun.getItemCfg().setValue(args[1] + ".enabled", true);
                    ZentrixFun.getItemCfg().save();
                    ZentrixFun.getLocalization().sendMessage(sender, "commands.unbanitem.success", true);
                    return;
                }
                ZentrixFun.getLocalization()
                        .sendMessage(
                                sender, "messages.invalid-item", true, msg -> msg.replace(PLACEHOLDER_ITEM, args[1]));
            }
            ZentrixFun.getLocalization()
                    .sendMessage(
                            sender,
                            "messages.usage",
                            true,
                            msg -> msg.replace("%usage%", "/zf unbanitem <ZentrixFun Item>"));
        } else {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
        }
    }

    @Nonnull
    @Override
    public String getDescription() {
        return "commands.unbanitem.description";
    }
}
