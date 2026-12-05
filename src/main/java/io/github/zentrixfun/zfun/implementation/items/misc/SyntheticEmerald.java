package io.github.zentrixfun.zfun.implementation.items.misc;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.listeners.VillagerTradingListener;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.entity.Villager;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link SyntheticEmerald} is an almost normal emerald.
 * It can even be used to trade with {@link Villager Villagers}.
 *
 * @author TheBusyBiscuit
 *
 * @see VillagerTradingListener
 *
 */
public class SyntheticEmerald extends ZentrixFunItem {

    @ParametersAreNonnullByDefault
    public SyntheticEmerald(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        setUseableInWorkbench(true);
    }
}
