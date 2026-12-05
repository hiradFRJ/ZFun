package io.github.zentrixfun.zfun.core.commands.subcommands;

import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.commands.SubCommand;
import io.github.zentrixfun.zfun.core.debug.Debug;
import io.github.zentrixfun.zfun.core.debug.TestCase;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import org.bukkit.command.CommandSender;

/**
 * The debug command will allow server owners to get information for us developers.
 * We can put debug messages in the code and they can trigger it for us to see what exactly is going on.
 *
 * @author WalshyDev
 */
public class DebugCommand extends SubCommand {

    protected DebugCommand(@Nonnull ZentrixFun plugin, @Nonnull ZentrixFunCommand cmd) {
        super(plugin, cmd, "debug", false);
    }

    @Override
    protected @Nonnull String getDescription() {
        return "commands.debug.description";
    }

    @Override
    public void onExecute(@Nonnull CommandSender sender, @Nonnull String[] args) {
        if (!sender.hasPermission("zentrixfun.command.debug")) {
            ZentrixFun.getLocalization().sendMessage(sender, "messages.no-permission", true);
            return;
        }

        if (args.length == 1) {
            String currentCase = String.join(", ", Debug.getTestCase());
            if (!currentCase.isEmpty()) {
                ZentrixFun.getLocalization()
                        .sendMessage(
                                sender, "commands.debug.current", true, msg -> msg.replace("%test_case%", currentCase));
            } else {
                ZentrixFun.getLocalization().sendMessage(sender, "commands.debug.none-running", true);
            }
            return;
        }

        String test = args[1];

        switch (test.toLowerCase()) {
            case "disable", "off" -> {
                if (ZentrixFun.getSQLProfiler().isProfiling()) {
                    ZentrixFun.getSQLProfiler().stop();
                }

                Debug.disableTestCase();
                ZentrixFun.getLocalization().sendMessage(sender, "commands.debug.disabled");
            }
            default -> {
                if (TestCase.DATABASE.toString().equals(test)) {
                    if (ZentrixFun.getSQLProfiler().isProfiling()) {
                        ZentrixFun.getLocalization().sendMessage(sender, "zf-cn.timings.running");
                    } else {
                        ZentrixFun.getSQLProfiler().start();
                        ZentrixFun.getSQLProfiler().subscribe(sender);
                        ZentrixFun.getLocalization().sendMessage(sender, "zf-cn.timings.started");
                    }
                }
                Debug.addTestCase(test);
                ZentrixFun.getLocalization()
                        .sendMessage(sender, "commands.debug.running", msg -> msg.replace("%test%", test));
            }
        }
    }
}
