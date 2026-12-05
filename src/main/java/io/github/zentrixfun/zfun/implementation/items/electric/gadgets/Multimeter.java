package io.github.zentrixfun.zfun.implementation.items.electric.gadgets;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.EnergyNetComponent;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.core.networks.energy.EnergyNet;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.utils.NumberUtils;
import java.util.Optional;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link Multimeter} is used to measure charge and capacity of any {@link EnergyNetComponent}.
 *
 * @author TheBusyBiscuit
 *
 * @see EnergyNet
 * @see EnergyNetComponent
 *
 */
public class Multimeter extends SimpleZentrixFunItem<ItemUseHandler> {

    @ParametersAreNonnullByDefault
    public Multimeter(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public ItemUseHandler getItemHandler() {
        return e -> {
            Optional<ZentrixFunItem> block = e.getZentrixFunBlock();

            if (e.getClickedBlock().isPresent() && block.isPresent()) {
                ZentrixFunItem item = block.get();

                if (item instanceof EnergyNetComponent component && component.isChargeable()) {
                    e.cancel();

                    Location l = e.getClickedBlock().get().getLocation();
                    String stored = NumberUtils.getCompactDouble(component.getChargeLong(l)) + " J";
                    String capacity = NumberUtils.getCompactDouble(component.getCapacityLong()) + " J";

                    Player p = e.getPlayer();
                    p.sendMessage("");
                    ZentrixFun.getLocalization()
                            .sendMessage(p, "messages.multimeter", false, str -> str.replace("%stored%", stored)
                                    .replace("%capacity%", capacity));
                    p.sendMessage("");
                }
            }
        };
    }
}
