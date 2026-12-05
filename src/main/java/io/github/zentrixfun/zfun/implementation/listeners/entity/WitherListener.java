package io.github.zentrixfun.zfun.implementation.listeners.entity;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.WitherProof;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import javax.annotation.Nonnull;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Wither;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityChangeBlockEvent;

/**
 * This {@link Listener} is responsible for implementing the functionality of blocks that
 * were marked as {@link WitherProof} to not be destroyed by a {@link Wither}.
 *
 * @author TheBusyBiscuit
 *
 * @see WitherProof
 *
 */
public class WitherListener implements Listener {

    public WitherListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(ignoreCancelled = true)
    public void onWitherDestroy(EntityChangeBlockEvent e) {
        if (e.getEntity().getType() == EntityType.WITHER) {
            var controller = ZentrixFun.getDatabaseManager().getBlockDataController();
            var block = e.getBlock();
            var blockData = controller.getBlockDataFromCache(block.getLocation());
            var item = blockData == null ? null : ZentrixFunItem.getById(blockData.getSfId());

            // Hardened Glass is excluded from here
            if (item instanceof WitherProof witherProofBlock
                    && !item.getId().equals(ZentrixFunItems.HARDENED_GLASS.getItemId())) {
                e.setCancelled(true);
                witherProofBlock.onAttack(block, (Wither) e.getEntity());
                return;
            }

            if (item != null) {
                controller.removeBlock(blockData.getLocation());
                block.setType(Material.AIR);

                for (var drop : item.getDrops()) {
                    if (drop != null && !drop.getType().isAir()) {
                        block.getWorld().dropItemNaturally(block.getLocation(), drop);
                    }
                }
            }
        }
    }
}
