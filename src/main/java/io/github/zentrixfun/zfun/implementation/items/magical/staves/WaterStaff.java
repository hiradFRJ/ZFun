package io.github.zentrixfun.zfun.implementation.items.magical.staves;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link WaterStaff} is a magical {@link ZentrixFunItem}.
 * When you right-click it, any fire on your {@link Player} will be extinguished.
 *
 * @author TheBusyBiscuit
 *
 */
public class WaterStaff extends SimpleZentrixFunItem<ItemUseHandler> {

    @ParametersAreNonnullByDefault
    public WaterStaff(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public ItemUseHandler getItemHandler() {
        return e -> {
            Player p = e.getPlayer();

            p.setFireTicks(0);
            ZentrixFun.getLocalization().sendMessage(p, "messages.fire-extinguish", true);
        };
    }
}
