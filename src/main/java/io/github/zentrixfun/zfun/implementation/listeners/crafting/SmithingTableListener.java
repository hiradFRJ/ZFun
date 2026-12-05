package io.github.zentrixfun.zfun.implementation.listeners.crafting;

import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import org.bukkit.event.Event.Result;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareSmithingEvent;
import org.bukkit.event.inventory.SmithItemEvent;

/**
 * This {@link Listener} prevents any {@link ZentrixFunItem} from being used in a
 * smithing table.
 *
 * @author Sefiraat
 * @author iTwins
 */
public class SmithingTableListener implements ZentrixFunCraftingListener {

    public SmithingTableListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(ignoreCancelled = true)
    public void onSmith(SmithItemEvent e) {
        ZentrixFunItem sfItem = ZentrixFunItem.getByItem(e.getInventory().getContents()[materialSlot()]);
        if (sfItem != null && !sfItem.isUseableInWorkbench()) {
            e.setResult(Result.DENY);
            ZentrixFun.getLocalization().sendMessage(e.getWhoClicked(), "smithing_table.not-working", true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPrepareSmith(PrepareSmithingEvent e) {
        if (e.getInventory().getResult() != null) {
            ZentrixFunItem sfItem = ZentrixFunItem.getByItem(e.getInventory().getContents()[materialSlot()]);
            if (sfItem != null && !sfItem.isUseableInWorkbench()) {
                e.setResult(null);
            }
        }
    }

    private int materialSlot() {
        if (ZentrixFun.getMinecraftVersion().isAtLeast(MinecraftVersion.MINECRAFT_1_20)) {
            return 2;
        }
        return 1;
    }
}
