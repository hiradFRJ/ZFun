package io.github.zentrixfun.zfun.implementation.items.tools;

import io.github.bakedlibs.dough.items.ItemUtils;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.items.settings.IntRangeSetting;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.listeners.GrapplingHookListener;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Bat;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

/**
 * The {@link GrapplingHook} is a simple {@link ZentrixFunItem} which allows a {@link Player}
 * to launch towards a target destination via right click.
 * It also has a cool visual effect where it shows a leash following a fired {@link Arrow}.
 *
 * @author TheBusyBiscuit
 *
 * @see GrapplingHookListener
 *
 */
public class GrapplingHook extends SimpleZentrixFunItem<ItemUseHandler> {

    private final ItemSetting<Boolean> consumeOnUse = new ItemSetting<>(this, "consume-on-use", true);
    private final ItemSetting<Integer> despawnTicks =
            new IntRangeSetting(this, "despawn-seconds", 0, 60, Integer.MAX_VALUE);

    @ParametersAreNonnullByDefault
    public GrapplingHook(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemSetting(despawnTicks);
        addItemSetting(consumeOnUse);
    }

    @Override
    public @Nonnull ItemUseHandler getItemHandler() {
        return e -> {
            Player p = e.getPlayer();
            UUID uuid = p.getUniqueId();
            boolean isConsumed = consumeOnUse.getValue() && p.getGameMode() != GameMode.CREATIVE;

            if (e.getClickedBlock().isEmpty()
                    && !ZentrixFun.getGrapplingHookListener().isGrappling(uuid)) {
                e.cancel();

                if (p.getInventory().getItemInOffHand().getType() == Material.BOW) {
                    // Cancel, to fix dupe #740
                    return;
                }

                ItemStack item = e.getItem();

                if (item.getType() == Material.LEAD && isConsumed) {
                    // If consume on use is enabled, consume one item
                    ItemUtils.consumeItem(item, false);
                }

                Vector direction = p.getEyeLocation().getDirection().multiply(2.0);
                Arrow arrow = p.getWorld()
                        .spawn(
                                p.getEyeLocation().add(direction.getX(), direction.getY(), direction.getZ()),
                                Arrow.class);
                arrow.setShooter(p);
                arrow.setVelocity(direction);

                Bat bat = (Bat) p.getWorld().spawnEntity(p.getLocation(), EntityType.BAT);
                bat.setInvulnerable(true);
                bat.setCanPickupItems(false);
                bat.setAI(false);
                bat.setSilent(true);
                bat.setInvisible(true);
                bat.setLeashHolder(arrow);

                boolean state = item.getType() != Material.SHEARS;
                ZentrixFun.getGrapplingHookListener()
                        .addGrapplingHook(p, arrow, bat, state, despawnTicks.getValue(), isConsumed);
            }
        };
    }
}
