package io.github.zentrixfun.zfun.implementation.items.magical;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.items.settings.IntRangeSetting;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link TelepositionScroll} is a magical {@link ZentrixFunItem} that makes nearby any {@link LivingEntity}
 * turn around by 180 degrees.
 * The radius is configurable.
 *
 * @author TheBusyBiscuit
 *
 */
public class TelepositionScroll extends SimpleZentrixFunItem<ItemUseHandler> {

    private final ItemSetting<Integer> radius = new IntRangeSetting(this, "radius", 1, 10, Integer.MAX_VALUE);

    @ParametersAreNonnullByDefault
    public TelepositionScroll(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemSetting(radius);
    }

    @Override
    public ItemUseHandler getItemHandler() {
        return e -> {
            int range = radius.getValue();

            for (Entity n : e.getPlayer().getNearbyEntities(range, range, range)) {
                if (n instanceof LivingEntity
                        && !(n instanceof ArmorStand)
                        && !n.getUniqueId().equals(e.getPlayer().getUniqueId())) {
                    float yaw = n.getLocation().getYaw() + 180F;

                    if (yaw > 360F) {
                        yaw = yaw - 360F;
                    }

                    n.teleport(new Location(
                            n.getWorld(),
                            n.getLocation().getX(),
                            n.getLocation().getY(),
                            n.getLocation().getZ(),
                            yaw,
                            n.getLocation().getPitch()));
                }
            }
        };
    }
}
