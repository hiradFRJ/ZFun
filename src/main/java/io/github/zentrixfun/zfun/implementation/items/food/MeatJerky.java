package io.github.zentrixfun.zfun.implementation.items.food;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.items.settings.IntRangeSetting;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemConsumptionHandler;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * {@link MeatJerky} is just a piece of meat that gives some extra saturation.
 * {@link MeatJerky} is available for all meat variants.
 *
 * @author TheBusyBiscuit
 *
 * @see MonsterJerky
 *
 */
public class MeatJerky extends SimpleZentrixFunItem<ItemConsumptionHandler> {

    private final ItemSetting<Integer> saturation =
            new IntRangeSetting(this, "saturation-level", 0, 6, Integer.MAX_VALUE);

    @ParametersAreNonnullByDefault
    public MeatJerky(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemSetting(saturation);
    }

    @Override
    public ItemConsumptionHandler getItemHandler() {
        return (e, p, item) -> p.setSaturation(p.getSaturation() + saturation.getValue());
    }
}
