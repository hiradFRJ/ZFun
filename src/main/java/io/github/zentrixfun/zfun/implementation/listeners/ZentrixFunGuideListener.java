package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.api.events.PlayerRightClickEvent;
import io.github.zentrixfun.zfun.api.events.ZentrixFunGuideOpenEvent;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideMode;
import io.github.zentrixfun.zfun.core.guide.options.ZentrixFunGuideSettings;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event.Result;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;

public class ZentrixFunGuideListener implements Listener {

    private final boolean giveOnFirstJoin;

    public ZentrixFunGuideListener(@Nonnull ZentrixFun plugin, boolean giveOnFirstJoin) {
        this.giveOnFirstJoin = giveOnFirstJoin;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        if (giveOnFirstJoin && !e.getPlayer().hasPlayedBefore()) {
            Player p = e.getPlayer();

            if (!ZentrixFun.getWorldSettingsService().isWorldEnabled(p.getWorld())) {
                return;
            }

            ZentrixFunGuideMode type = ZentrixFunGuide.getDefaultMode();
            p.getInventory().addItem(ZentrixFunGuide.getItem(type).clone());
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteract(PlayerRightClickEvent e) {
        Player p = e.getPlayer();

        if (tryOpenGuide(p, e, ZentrixFunGuideMode.SURVIVAL_MODE) == Result.ALLOW) {
            if (p.isSneaking()) {
                ZentrixFunGuideSettings.openSettings(p, e.getItem());
            } else {
                openGuide(p, e, ZentrixFunGuideMode.SURVIVAL_MODE);
            }
        } else if (tryOpenGuide(p, e, ZentrixFunGuideMode.CHEAT_MODE) == Result.ALLOW) {
            if (p.isSneaking()) {
                ZentrixFunGuideSettings.openSettings(
                        p,
                        p.hasPermission("zentrixfun.cheat.items")
                                ? e.getItem()
                                : ZentrixFunGuide.getItem(ZentrixFunGuideMode.SURVIVAL_MODE));
            } else {
                /*
                 * We rather just run the command here, all
                 * necessary permission checks will be handled there.
                 */
                p.chat("/zf cheat");
            }
        }
    }

    @ParametersAreNonnullByDefault
    private void openGuide(Player p, PlayerRightClickEvent e, ZentrixFunGuideMode layout) {
        ZentrixFunGuideOpenEvent event = new ZentrixFunGuideOpenEvent(p, e.getItem(), layout);
        Bukkit.getPluginManager().callEvent(event);

        if (!event.isCancelled()) {
            e.cancel();
            ZentrixFunGuide.openGuide(p, event.getGuideLayout());
        }
    }

    @Nonnull
    @ParametersAreNonnullByDefault
    private Result tryOpenGuide(Player p, PlayerRightClickEvent e, ZentrixFunGuideMode layout) {
        ItemStack item = e.getItem();
        if (ZentrixFunUtils.isItemSimilar(item, ZentrixFunGuide.getItem(layout), false, false)) {

            if (!ZentrixFun.getWorldSettingsService().isWorldEnabled(p.getWorld())) {
                ZentrixFun.getLocalization().sendMessage(p, "messages.disabled-item", true, msg -> {
                    if (item.hasItemMeta()) {
                        return msg.replace(
                                "%item_name%",
                                ChatColor.stripColor(item.getItemMeta().getDisplayName()));
                    } else {
                        return msg;
                    }
                });
                return Result.DENY;
            }

            return Result.ALLOW;
        }

        return Result.DEFAULT;
    }
}
