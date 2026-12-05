package io.github.zentrixfun.zfun.implementation.listeners.crafting;

import io.github.zentrixfun.zfun.internal.norain.ZentrixFunExtended;
import io.github.zentrixfun.zfun.internal.norain.compatibillty.VersionedEvent;
import io.github.bakedlibs.dough.versions.MinecraftVersion;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.Nonnull;
import org.bukkit.block.Crafter;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

public class VanillaCrafterListener implements ZentrixFunCraftingListener {
    public VanillaCrafterListener(@Nonnull ZentrixFun plugin) {
        if (ZentrixFunExtended.getMinecraftVersion().isAtLeast(MinecraftVersion.parse("1.20.3")))
            plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(ignoreCancelled = true)
    public void onCrafter(InventoryClickEvent e) {
        Inventory clickedInventory = e.getClickedInventory();
        Inventory topInventory = VersionedEvent.getTopInventory(e);

        if (clickedInventory != null
                && topInventory.getType() == InventoryType.CRAFTER
                && topInventory.getHolder(false) instanceof Crafter
                && e.getWhoClicked() instanceof Player player) {

            if (e.getAction() == InventoryAction.HOTBAR_SWAP) {
                e.setCancelled(true);
                return;
            }

            if (clickedInventory.getType() == InventoryType.CRAFTER) {
                e.setCancelled(isCraftingUnallowed(ZentrixFunItem.getByItem(e.getCursor())));
            } else {
                e.setCancelled(isCraftingUnallowed(ZentrixFunItem.getByItem(e.getCurrentItem())));
            }

            if (e.getResult() == Event.Result.DENY) {
                ZentrixFun.getLocalization().sendMessage((Player) e.getWhoClicked(), "crafter.not-working", true);
            }
        }
    }

    @EventHandler
    public void hopperOnCrafter(InventoryMoveItemEvent e) {
        if (e.getDestination().getType() == InventoryType.CRAFTER && isCraftingUnallowed(e.getItem())) {
            e.setCancelled(true);
        }
    }
}
