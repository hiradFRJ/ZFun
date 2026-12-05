package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.internal.xzavier.storage.callback.IAsyncReadCallback;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.AZentrixFunDataContainer;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.EnergyNetComponent;
import io.github.zentrixfun.zfun.core.attributes.WitherProof;
import io.github.zentrixfun.zfun.core.handlers.BlockBreakHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.cargo.CargoNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.ExplosionResult;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link ExplosionsListener} is a {@link Listener} which listens to any explosion events.
 * Any {@link WitherProof} block is excluded from these explosions and this {@link Listener} also
 * calls the explosive part of the {@link BlockBreakHandler}.
 *
 * @author TheBusyBiscuit
 * @see BlockBreakHandler
 * @see WitherProof
 */
public class ExplosionsListener implements Listener {

    public ExplosionsListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityExplode(EntityExplodeEvent e) {
        /**
         * Wind charge **doesn't** break block but spigot still give us break list,
         * so we just ignore it.
         */
        if (ZentrixFun.getMinecraftVersion().isAtLeast(MinecraftVersion.MINECRAFT_1_21)
                && (e.getEntityType() == EntityType.WIND_CHARGE
                        || e.getEntityType() == EntityType.BREEZE_WIND_CHARGE)) {
            return;
        }

        removeResistantBlocks(e.blockList().iterator());
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockExplode(BlockExplodeEvent e) {
        if (ZentrixFun.getMinecraftVersion().isAtLeast(MinecraftVersion.MINECRAFT_1_21)
                && e.getExplosionResult() == ExplosionResult.TRIGGER_BLOCK) {
            return;
        }

        removeResistantBlocks(e.blockList().iterator());
    }

    private void removeResistantBlocks(@Nonnull Iterator<Block> blocks) {
        while (blocks.hasNext()) {
            Block block = blocks.next();
            var loc = block.getLocation();
            var blockData = StorageCacheUtils.getDataContainer(loc);
            ZentrixFunItem item = blockData == null ? null : ZentrixFunItem.getById(blockData.getSfId());

            if (item != null) {
                blocks.remove();
                // add WitherProof api
                if (item instanceof WitherProof) {
                    continue;
                } else {
                    Runnable destroyTask = () -> {
                        block.setType(Material.AIR);
                        ZentrixFun.getDatabaseManager().getBlockDataController().removeBlock(loc);
                        updateNearbyNetwork(item, loc);
                    };
                    // fix # 1187, the callBreakHandler returns true if there is no handler exist actually, so it
                    // shouldn't be added a !
                    callBreakHandler(item, blockData, block, destroyTask);
                }
            }
        }
    }

    private void callBreakHandler(
            ZentrixFunItem item, AZentrixFunDataContainer blockData, Block block, Runnable destroyBlockCb) {
        if (!item.callItemHandler(BlockBreakHandler.class, handler -> {
            if (blockData.isDataLoaded()) {
                handleExplosion(handler, block, item, destroyBlockCb);
            } else {
                ZentrixFun.getDatabaseManager()
                        .getBlockDataController()
                        .loadDataAsync(blockData, new IAsyncReadCallback<>() {
                            @Override
                            public boolean runOnMainThread() {
                                return true;
                            }

                            @Override
                            public void onResult(AZentrixFunDataContainer result) {
                                handleExplosion(handler, block, item, destroyBlockCb);
                            }
                        });
            }
        })) {
            destroyBlockCb.run();
        }
    }

    @ParametersAreNonnullByDefault
    private void handleExplosion(BlockBreakHandler handler, Block block, ZentrixFunItem item, Runnable destroyBlockCb) {
        if (handler.isExplosionAllowed(block)) {
            // fix : 1187, machine should drop themselves first, in explosion
            List<ItemStack> drops = new ArrayList<>(item.getDrops());
            handler.onExplode(block, drops);

            for (ItemStack drop : drops) {
                if (drop != null && !drop.getType().isAir()) {
                    block.getWorld().dropItemNaturally(block.getLocation(), drop);
                }
            }

            destroyBlockCb.run();
        }
    }

    @ParametersAreNonnullByDefault
    private void updateNearbyNetwork(ZentrixFunItem item, Location loc) {
        if (!(item instanceof EnergyNetComponent) && !(item instanceof CargoNode)) {
            return;
        }
        ZentrixFun.getNetworkManager().updateAllNetworks(loc);
    }
}
