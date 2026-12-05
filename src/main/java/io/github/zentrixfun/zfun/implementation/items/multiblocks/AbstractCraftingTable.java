package io.github.zentrixfun.zfun.implementation.items.multiblocks;

import io.github.bakedlibs.dough.items.ItemUtils;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.player.PlayerBackpack;
import io.github.zentrixfun.zfun.core.multiblocks.MultiBlockMachine;
import io.github.zentrixfun.zfun.implementation.items.backpacks.ZentrixFunBackpack;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import io.github.zentrixfun.zfun.utils.ThreadUtils;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

/**
 * This abstract super class is responsible for some utility methods for machines which
 * are capable of upgrading backpacks.
 *
 * @author TheBusyBiscuit
 *
 * @see EnhancedCraftingTable
 * @see MagicWorkbench
 * @see ArmorForge
 *
 */
abstract class AbstractCraftingTable extends MultiBlockMachine {

    @ParametersAreNonnullByDefault
    AbstractCraftingTable(ItemGroup itemGroup, ZentrixFunItemStack item, ItemStack[] recipe, BlockFace trigger) {
        super(itemGroup, item, recipe, trigger);
    }

    protected @Nonnull Inventory createVirtualInventory(@Nonnull Inventory inv) {
        Inventory fakeInv = Bukkit.createInventory(null, 9, "Fake Inventory");

        for (int j = 0; j < inv.getContents().length; j++) {
            ItemStack stack = inv.getContents()[j];

            /*
             * Fixes #2103 - Properly simulating the consumption
             * (which may leave behind empty buckets or glass bottles)
             */
            if (stack != null) {
                stack = stack.clone();
                ItemUtils.consumeItem(stack, true);
            }

            fakeInv.setItem(j, stack);
        }

        return fakeInv;
    }

    // Return: true if upgrade from existing backpack, else false
    @ParametersAreNonnullByDefault
    protected boolean upgradeBackpack(
            Player p, Inventory inv, ZentrixFunBackpack backpack, ItemStack output, Runnable onReadyCb) {
        ItemStack input = null;

        var contents = inv.getContents();
        for (int j = 0; j < 9; j++) {
            var item = contents[j];
            if (item != null
                    && item.getType() != Material.AIR
                    && ZentrixFunItem.getByItem(item) instanceof ZentrixFunBackpack) {
                input = inv.getContents()[j];
                break;
            }
        }

        if (input == null) {
            return false;
        }

        // Fixes #2574 - Carry over the Soulbound status
        if (ZentrixFunUtils.isSoulbound(input)) {
            ZentrixFunUtils.setSoulbound(output, true);
        }

        int size = backpack.getSize();
        PlayerBackpack.getAsync(input)
                .thenAcceptAsync(
                        (result) -> {
                            if (result != null) {
                                result.setSize(size);
                                PlayerBackpack.bindItem(output, result);
                            }
                            onReadyCb.run();
                        },
                        ThreadUtils.getMainDelayedExecutor());

        return true;
    }
}
