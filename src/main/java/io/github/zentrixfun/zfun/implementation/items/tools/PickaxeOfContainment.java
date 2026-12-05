package io.github.zentrixfun.zfun.implementation.items.tools;

import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSpawnReason;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ToolUseHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.blocks.AbstractMonsterSpawner;
import io.github.zentrixfun.zfun.implementation.items.blocks.BrokenSpawner;
import io.github.zentrixfun.zfun.implementation.items.blocks.RepairedSpawner;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import io.papermc.lib.PaperLib;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link PickaxeOfContainment} is a Pickaxe that allows you to break Spawners.
 * Upon breaking a Spawner, a {@link BrokenSpawner} will be dropped.
 * But it also allows you to break a {@link RepairedSpawner}.
 *
 * @author TheBusyBiscuit
 *
 * @see BrokenSpawner
 * @see RepairedSpawner
 *
 */
public class PickaxeOfContainment extends SimpleZentrixFunItem<ToolUseHandler> {

    @ParametersAreNonnullByDefault
    public PickaxeOfContainment(
            ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public @Nonnull ToolUseHandler getItemHandler() {
        return (e, tool, fortune, drops) -> {
            Block b = e.getBlock();

            if (b.getType() == Material.SPAWNER) {
                ItemStack spawner = breakSpawner(b);
                if (spawner != null) {
                    ZentrixFunUtils.spawnItem(
                            b.getLocation(), spawner, ItemSpawnReason.BROKEN_SPAWNER_DROP, true, e.getPlayer());

                    e.setExpToDrop(0);
                    e.setDropItems(false);
                }
            }
        };
    }

    private @Nullable ItemStack breakSpawner(@Nonnull Block b) {
        AbstractMonsterSpawner spawner;

        /*
        If the spawner's BlockStorage has BlockInfo, then it's not a vanilla spawner
        and should not give a broken spawner but a repaired one instead.
        */
        ZentrixFunItem item = StorageCacheUtils.getZentrixFunItem(b.getLocation());
        if (item instanceof RepairedSpawner) {
            spawner = (AbstractMonsterSpawner) ZentrixFunItems.REPAIRED_SPAWNER.getItem();
        } else if (item == null) {
            spawner = (AbstractMonsterSpawner) ZentrixFunItems.BROKEN_SPAWNER.getItem();
        } else {
            // do not drop anything when mining other addon's spawner-material machine
            return null;
        }

        BlockState state = PaperLib.getBlockState(b, false).getState();

        if (state instanceof CreatureSpawner creatureSpawner) {
            // Fallback to pig in 1.19.3+
            EntityType entityType =
                    Optional.ofNullable(creatureSpawner.getSpawnedType()).orElse(EntityType.PIG);
            return spawner.getItemForEntityType(entityType);
        }

        return new ItemStack(Material.SPAWNER);
    }
}
