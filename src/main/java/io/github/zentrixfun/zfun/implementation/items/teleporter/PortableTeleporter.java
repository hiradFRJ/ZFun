package io.github.zentrixfun.zfun.implementation.items.teleporter;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.items.settings.IntRangeSetting;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.Rechargeable;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * This item allows a {@link Player} to access and teleport to his waypoints
 * from anywhere.
 *
 * @author martinbrom
 *
 * @see Teleporter
 */
public class PortableTeleporter extends SimpleZentrixFunItem<ItemUseHandler> implements Rechargeable {

    private static final int CAPACITY = 50;
    private static final int DEFAULT_COST = 10;

    private final ItemSetting<Integer> cost =
            new IntRangeSetting(this, "teleportation-cost", 0, DEFAULT_COST, CAPACITY);

    @ParametersAreNonnullByDefault
    public PortableTeleporter(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemSetting(cost);
    }

    @Nonnull
    @Override
    public ItemUseHandler getItemHandler() {
        return e -> {
            ItemStack item = e.getItem();
            e.cancel();

            if (removeItemCharge(item, cost.getValue())) {
                Player p = e.getPlayer();
                ZentrixFun.getGPSNetwork()
                        .getTeleportationManager()
                        .openTeleporterGUI(
                                p, p.getUniqueId(), p.getLocation().getBlock().getRelative(BlockFace.DOWN));
            }
        };
    }

    @Override
    public float getMaxItemCharge(ItemStack item) {
        return CAPACITY;
    }
}
