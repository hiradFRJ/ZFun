package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.WitherProof;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.utils.tags.ZentrixFunTag;
import io.papermc.lib.PaperLib;
import io.papermc.lib.features.blockstatesnapshot.BlockStateSnapshotResult;
import java.util.Objects;
import javax.annotation.Nonnull;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Skull;
import org.bukkit.block.data.type.Piston;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.block.BlockPistonEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.inventory.ItemStack;

/**
 * This {@link Listener} is responsible for listening to any physics-based events, such
 * as {@link EntityChangeBlockEvent} or a {@link BlockPistonEvent}.
 * <p>
 * This ensures that a {@link Piston} cannot be abused to break ZentrixFun blocks.
 *
 * @author VoidAngel
 * @author Poslovitch
 * @author TheBusyBiscuit
 * @author AccelShark
 */
public class BlockPhysicsListener implements Listener {

    public BlockPhysicsListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockFall(EntityChangeBlockEvent e) {
        var blockData = StorageCacheUtils.getDataContainer(e.getBlock().getLocation());
        if (blockData == null) {
            return;
        }

        switch (e.getEntity().getType()) {
            case FALLING_BLOCK -> {
                e.setCancelled(true);
                var block = (FallingBlock) e.getEntity();

                if (block.getDropItem()) {
                    block.getWorld()
                            .dropItemNaturally(
                                    block.getLocation(),
                                    new ItemStack(block.getBlockData().getMaterial(), 1));
                }
            }

            case WITHER -> {
                // fix issue 1126
                // the wither break is handled in the WitherListener, then the data is removed there, so it will
                // conflict with this listener
                var block = e.getBlock();
                var item = ZentrixFunItem.getById(blockData.getSfId());
                var controller = ZentrixFun.getDatabaseManager().getBlockDataController();
                if (item != null) {
                    if (item instanceof WitherProof witherProof) {
                        witherProof.onAttackEvent(e);
                        if (!e.isCancelled()) {
                            return;
                        }
                    }
                    controller.removeBlock(block.getLocation());
                    block.setType(Material.AIR);
                    for (var drop : item.getDrops()) {
                        if (drop != null && !drop.getType().isAir()) {
                            block.getWorld().dropItemNaturally(block.getLocation(), drop);
                        }
                    }
                }
            }
                // fix: issue 1126 there is not such EntityChangeBlockEvent about WitherSkull
                // Don't move my machine :|
            case ENDERMAN -> e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPistonExtend(BlockPistonExtendEvent e) {
        if (StorageCacheUtils.hasZentrixFunBlock(e.getBlock().getLocation())) {
            e.setCancelled(true);
        } else {
            for (Block b : e.getBlocks()) {
                if (StorageCacheUtils.hasZentrixFunBlock(b.getLocation())
                        || (b.getRelative(e.getDirection()).getType() == Material.AIR
                                && StorageCacheUtils.hasZentrixFunBlock(
                                        b.getRelative(e.getDirection()).getLocation()))) {
                    e.setCancelled(true);
                    break;
                }
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPistonRetract(BlockPistonRetractEvent e) {
        if (StorageCacheUtils.hasZentrixFunBlock(e.getBlock().getLocation())) {
            e.setCancelled(true);
        } else if (e.isSticky()) {
            for (Block b : e.getBlocks()) {
                if (StorageCacheUtils.hasZentrixFunBlock(b.getLocation())
                        || (b.getRelative(e.getDirection()).getType() == Material.AIR
                                && StorageCacheUtils.hasZentrixFunBlock(
                                        b.getRelative(e.getDirection()).getLocation()))) {
                    e.setCancelled(true);
                    break;
                }
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onLiquidFlow(BlockFromToEvent e) {
        Block block = e.getToBlock();
        Material type = block.getType();

        // Check if this Material can be destroyed by fluids
        if (ZentrixFunTag.FLUID_SENSITIVE_MATERIALS.isTagged(type)) {
            // Check if this Block holds any data
            if (StorageCacheUtils.hasZentrixFunBlock(block.getLocation())) {
                e.setCancelled(true);
            }
            return;
        }

        BlockStateSnapshotResult state = PaperLib.getBlockState(block, false);

        // Check the skull if it had lost its data, but name still remained.
        if (state.getState() instanceof Skull) {
            Skull skull = (Skull) state.getState();

            if (skull.hasOwner() && Objects.equals(skull.getOwningPlayer().getName(), "CS-CoreLib")) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onBucketUse(PlayerBucketEmptyEvent e) {
        // Fix for placing water on player heads
        Location l = e.getBlockClicked().getRelative(e.getBlockFace()).getLocation();

        if (StorageCacheUtils.hasZentrixFunBlock(l)) {
            e.setCancelled(true);
        }
    }
}
