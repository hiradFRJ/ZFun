package io.github.zentrixfun.zfun.implementation.items.tools;

import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.DamageableItem;
import io.github.zentrixfun.zfun.core.handlers.ToolUseHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.utils.tags.ZentrixFunTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Effect;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link SmeltersPickaxe} automatically smelts any ore you mine.
 *
 * @author TheBusyBiscuit
 *
 */
public class SmeltersPickaxe extends SimpleZentrixFunItem<ToolUseHandler> implements DamageableItem {

    @ParametersAreNonnullByDefault
    public SmeltersPickaxe(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public @Nonnull ToolUseHandler getItemHandler() {
        return (e, tool, fortune, drops) -> {
            Block b = e.getBlock();

            if (ZentrixFunTag.SMELTERS_PICKAXE_BLOCKS.isTagged(b.getType())
                    && !StorageCacheUtils.hasZentrixFunBlock(b.getLocation())) {
                Collection<ItemStack> blockDrops = b.getDrops(tool);
                List<ItemStack> itemDrops = new ArrayList<>();
                for (ItemStack drop : blockDrops) {
                    if (drop != null && !drop.getType().isAir()) {
                        smelt(b, drop, fortune);
                        itemDrops.add(drop);
                    }
                }
                // stop blockListener from dropping origin drops
                e.setDropItems(false);
                // drop smelted manually
                for (ItemStack itemDrop : itemDrops) {
                    b.getWorld().dropItemNaturally(b.getLocation(), itemDrop);
                }
                damageItem(e.getPlayer(), tool);
            }
        };
    }

    @ParametersAreNonnullByDefault
    private void smelt(Block b, ItemStack drop, int fortune) {
        Optional<ItemStack> furnaceOutput = ZentrixFun.getMinecraftRecipeService().getFurnaceOutput(drop);

        if (furnaceOutput.isPresent()) {
            b.getWorld().playEffect(b.getLocation(), Effect.MOBSPAWNER_FLAMES, 1);
            drop.setType(furnaceOutput.get().getType());
        }

        // Fixes #3116
        drop.setAmount(fortune);
    }

    @Override
    public boolean isDamageable() {
        return true;
    }
}
