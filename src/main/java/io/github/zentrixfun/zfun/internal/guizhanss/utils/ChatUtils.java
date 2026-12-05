package io.github.zentrixfun.zfun.internal.guizhanss.utils;

import io.github.bakedlibs.dough.common.ChatColors;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import org.bukkit.command.CommandSender;

/**
 * Chat-related methods
 * @author ybw0014
 */
public class ChatUtils {
    private ChatUtils() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Sends a message with ZentrixFun prefix
     * @param sender Message recipient
     * @param message The message
     */
    public static void sendMessage(CommandSender sender, String message) {
        sender.sendMessage(ZentrixFun.getLocalization().getChatPrefix() + ChatColors.color(message));
    }

    /**
     * Sends a message with ZentrixFun prefix
     * @param sender Message recipient
     * @param message The message
     * @param function A {@link Function} to process the message
     */
    public static void sendMessage(CommandSender sender, String message, UnaryOperator<String> function) {
        sendMessage(sender, function.apply(message));
    }
}
