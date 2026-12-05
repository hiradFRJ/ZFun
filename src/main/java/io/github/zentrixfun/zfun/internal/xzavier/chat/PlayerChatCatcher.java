package io.github.zentrixfun.zfun.internal.xzavier.chat;

import io.github.zentrixfun.zfun.internal.xzavier.chat.listener.PlayerChatListener;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Bukkit;

public class PlayerChatCatcher {
    private final Map<UUID, Consumer<String>> catchers;

    public PlayerChatCatcher(ZentrixFun plugin) {
        catchers = new HashMap<>();
        Bukkit.getPluginManager().registerEvents(new PlayerChatListener(), plugin);
    }

    public void scheduleCatcher(UUID pUuid, Consumer<String> handler) {
        catchers.put(pUuid, handler);
    }

    public Optional<Consumer<String>> pollCatcher(UUID pUuid) {
        return Optional.ofNullable(catchers.remove(pUuid));
    }
}
