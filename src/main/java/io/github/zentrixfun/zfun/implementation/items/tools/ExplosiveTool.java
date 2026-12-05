package io.github.zentrixfun.zfun.implementation.items.tools;

import io.github.zentrixfun.zfun.internal.norain.compatibillty.VersionedEvent;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import dev.lone.itemsadder.api.CustomBlock;
import io.github.bakedlibs.dough.protection.Interaction;
import io.github.zentrixfun.zfun.api.events.ExplosiveToolBreakBlocksEvent;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.DamageableItem;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import io.github.zentrixfun.zfun.core.handlers.BlockBreakHandler;
import io.github.zentrixfun.zfun.core.handlers.ToolUseHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.utils.tags.ZentrixFunTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Bukkit;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.inventory.ItemStack;

/**
 * This {@link ZentrixFunItem} is a super class for items like the {@link ExplosivePickaxe} or {@link ExplosiveShovel}.
 *
 * @author TheBusyBiscuit
 * @see ExplosivePickaxe
 * @see ExplosiveShovel
 */
public class ExplosiveTool extends SimpleZentrixFunItem<ToolUseHandler> implements NotPlaceable, DamageableItem {

    private final ItemSetting<Boolean> damageOnUse = new ItemSetting<>(this, "damage-on-use", true);
    private final ItemSetting<Boolean> callExplosionEvent = new ItemSetting<>(this, "call-explosion-event", false);

    @ParametersAreNonnullByDefault
    public ExplosiveTool(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemSetting(damageOnUse, callExplosionEvent);
    }

    @Nonnull
    @Override
    public ToolUseHandler getItemHandler() {
        return (e, tool, fortune, drops) -> {
            Player p = e.getPlayer();

            if (!p.isSneaking()) {
                Block b = e.getBlock();

                b.getWorld().createExplosion(b.getLocation(), 0);
                SoundEffect.EXPLOSIVE_TOOL_EXPLODE_SOUND.playAt(b);

                List<Block> blocks = findBlocks(b);

                breakBlocks(e, p, tool, b, blocks, drops);
            }
        };
    }

    @ParametersAreNonnullByDefault
    private void breakBlocks(
            BlockBreakEvent e, Player p, ItemStack item, Block b, List<Block> blocks, List<ItemStack> drops) {
        List<Block> blocksToDestroy = new ArrayList<>();

        if (callExplosionEvent.getValue()) {
            BlockExplodeEvent blockExplodeEvent = VersionedEvent.newBlockExplodeEvent(b, blocks, 0);
            Bukkit.getServer().getPluginManager().callEvent(blockExplodeEvent);

            if (!blockExplodeEvent.isCancelled()) {
                for (Block block : blockExplodeEvent.blockList()) {
                    if (canBreak(p, block)) {
                        if (ZentrixFun.getIntegrations().isCustomBlock(block)) {
                            drops.addAll(CustomBlock.byAlreadyPlaced(block).getLoot());
                            CustomBlock.remove(block.getLocation());
                        }
                        blocksToDestroy.add(block);
                    }
                }
            }
        } else {
            for (Block block : blocks) {
                if (canBreak(p, block)) {
                    if (ZentrixFun.getIntegrations().isCustomBlock(block)) {
                        drops.addAll(CustomBlock.byAlreadyPlaced(block).getLoot());
                        CustomBlock.remove(block.getLocation());
                    }
                    blocksToDestroy.add(block);
                }
            }
        }

        ExplosiveToolBreakBlocksEvent event = new ExplosiveToolBreakBlocksEvent(p, b, blocksToDestroy, item, this);
        Bukkit.getServer().getPluginManager().callEvent(event);

    /*
     * Fix: https://github.com/SlimefunGuguProject/Slimefun4/issues/853
     *
     * To address the issue we sort the list so that player heads are processed first.
     * See breakBlock for the detailed handling logic.
     */
        if (Bukkit.getPluginManager().isPluginEnabled("ExoticGarden")) {
            blocksToDestroy.sort((block1, block2) -> Boolean.compare(
                    block2.getType().equals(Material.PLAYER_HEAD),
                    block1.getType().equals(Material.PLAYER_HEAD)));
        }

        if (!event.isCancelled()) {
            for (Block block : blocksToDestroy) {
                breakBlock(e, p, item, block, drops);
            }
        }
    }

    @Nonnull
    private List<Block> findBlocks(@Nonnull Block b) {
        List<Block> blocks = new ArrayList<>(26);

        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    // We can skip the center block since that will break as usual
                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }

                    blocks.add(b.getRelative(x, y, z));
                }
            }
        }

        return blocks;
    }

    @Override
    public boolean isDamageable() {
        return damageOnUse.getValue();
    }

    protected boolean canBreak(@Nonnull Player p, @Nonnull Block b) {
        if (b.isEmpty() || b.isLiquid()) {
            return false;
        } else if (ZentrixFunTag.UNBREAKABLE_MATERIALS.isTagged(b.getType())) {
            return false;
        } else if (!b.getWorld().getWorldBorder().isInside(b.getLocation())) {
            return false;
        } else {
            return ZentrixFun.getProtectionManager().hasPermission(p, b.getLocation(), Interaction.BREAK_BLOCK);
        }
    }

    @ParametersAreNonnullByDefault
    private void breakBlock(BlockBreakEvent event, Player player, ItemStack item, Block block, List<ItemStack> drops) {
        ZentrixFun.getProtectionManager().logAction(player, block, Interaction.BREAK_BLOCK);
        Material material = block.getType();

        block.getWorld().playEffect(block.getLocation(), Effect.STEP_SOUND, material);
        Location blockLocation = block.getLocation();

        Optional<ZentrixFunItem> blockItem = Optional.ofNullable(StorageCacheUtils.getZentrixFunItem(blockLocation));

        AtomicBoolean isUseVanillaBlockBreaking = new AtomicBoolean(true);

        blockItem.ifPresentOrElse(
                sfItem -> {
                    /*
                     * Fix: https://github.com/SlimefunGuguProject/Slimefun4/issues/853
                     *
                     * ExoticGarden's MagicalEssence and MagicalFruit return true for useVanillaBlockBreaking,
                     * which triggers breakNaturally instead of treating them as ZentrixFun items.
                     *
                     * Sorting the blocks ensures player heads are evaluated first. If the block directly below
                     * the head is a leaf from an Exotic Garden plant, we replace it with air and remove the
                     * associated ZentrixFun block data so the plant does not duplicate.
                     */
                    if (Bukkit.getPluginManager().isPluginEnabled("ExoticGarden")
                            && block.getType().equals(Material.PLAYER_HEAD)) {
                        Location leavesLocation = blockLocation.clone();
                        leavesLocation.setY(leavesLocation.getY() - 1);

                        Block leaveBlock = leavesLocation.getBlock();
                        Material leaveBlockType = leaveBlock.getType();

                        if (Tag.LEAVES.isTagged(leaveBlockType)) {
                            Optional<ZentrixFunItem> optionalLeavesBlockSfItem =
                                    Optional.ofNullable(StorageCacheUtils.getZentrixFunItem(leavesLocation));

                            optionalLeavesBlockSfItem.ifPresent(leavesSfItem -> {
                                Collection<ItemStack> sfItemDrops = sfItem.getDrops();
                                Collection<ItemStack> leavesSfItemDrops = leavesSfItem.getDrops();

                                if (Arrays.equals(sfItemDrops.toArray(), leavesSfItemDrops.toArray())) {
                                    leaveBlock.setType(Material.AIR);
                                    ZentrixFun.getDatabaseManager()
                                            .getBlockDataController()
                                            .removeBlock(leavesLocation);

                                    isUseVanillaBlockBreaking.set(false);
                                }
                            });
                        }
                    }

                    if (isUseVanillaBlockBreaking.get()) {
                        isUseVanillaBlockBreaking.set(sfItem.useVanillaBlockBreaking());
                    }

                    if (isUseVanillaBlockBreaking.get()) {
                        block.breakNaturally(item);
                    } else {
                        /*
                         * Fixes #2989
                         * We create a dummy here to pass onto the BlockBreakHandler.
                         * This will set the correct block context.
                         */
                        BlockBreakEvent dummyEvent = new BlockBreakEvent(block, event.getPlayer());

                        /*
                         * Fixes #3036 and handling in general.
                         * Call the BlockBreakHandler if the block has one to allow for proper handling.
                         */
                        sfItem.callItemHandler(
                                BlockBreakHandler.class, handler -> handler.onPlayerBreak(dummyEvent, item, drops));

                        // Make sure the event wasn't cancelled by the BlockBreakHandler.
                        if (!dummyEvent.isCancelled()) {
                            drops.addAll(sfItem.getDrops(player));
                            block.setType(Material.AIR);
                            ZentrixFun.getDatabaseManager()
                                    .getBlockDataController()
                                    .removeBlock(blockLocation);
                        }
                    }
                },
                () -> block.breakNaturally(item));

        damageItem(player, item);
    }
}
