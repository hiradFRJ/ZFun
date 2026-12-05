package io.github.zentrixfun.zfun.implementation.listeners.crafting;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.utils.tags.ZentrixFunTag;
import javax.annotation.Nonnull;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

/**
 * This {@link Listener} prevents any {@link ZentrixFunItem} from being used in a
 * Cauldron.
 * This is mainly used to prevent the discoloring of leather armor.
 *
 * @author TheBusyBiscuit
 *
 */
public class CauldronListener implements ZentrixFunCraftingListener {

    public CauldronListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCauldronUse(PlayerInteractEvent e) {
        if (e.getAction() == Action.RIGHT_CLICK_BLOCK) {
            Block block = e.getClickedBlock();

            if (block.getType() == Material.CAULDRON) {
                ItemStack item = e.getItem();

                if (item != null && ZentrixFunTag.LEATHER_ARMOR.isTagged(item.getType())) {
                    ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);

                    if (isUnallowed(sfItem)) {
                        e.setCancelled(true);
                        ZentrixFun.getLocalization().sendMessage(e.getPlayer(), "cauldron.no-discoloring");
                    }
                }
            }
        }
    }
}
