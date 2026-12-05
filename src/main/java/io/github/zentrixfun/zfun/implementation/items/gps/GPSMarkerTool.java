package io.github.zentrixfun.zfun.implementation.items.gps;

import io.github.zentrixfun.zfun.api.gps.Waypoint;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link GPSMarkerTool} allows you to create a {@link Waypoint} at your current
 * {@link Location}.
 *
 * @author TheBusyBiscuit
 *
 */
public class GPSMarkerTool extends SimpleZentrixFunItem<ItemUseHandler> implements NotPlaceable {

    @ParametersAreNonnullByDefault
    public GPSMarkerTool(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public ItemUseHandler getItemHandler() {
        return e -> {
            e.cancel();

            if (e.getClickedBlock().isPresent()) {
                Block b = e.getClickedBlock().get().getRelative(e.getClickedFace());
                Location l = b.getLocation();
                l.setYaw(e.getPlayer().getLocation().getYaw());
                ZentrixFun.getGPSNetwork().createWaypoint(e.getPlayer(), l);
            }
        };
    }
}
