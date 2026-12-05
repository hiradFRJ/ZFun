package io.github.zentrixfun.zfun.implementation.items.food;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemConsumptionHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

/**
 * {@link MonsterJerky} is basically just Rotten Flesh but without the Hunger Effect.
 *
 * @author TheBusyBiscuit
 *
 * @see MeatJerky
 *
 */
public class MonsterJerky extends SimpleZentrixFunItem<ItemConsumptionHandler> {

    @ParametersAreNonnullByDefault
    public MonsterJerky(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public ItemConsumptionHandler getItemHandler() {
        return (e, p, item) -> ZentrixFun.runSync(
                () -> {
                    if (p.hasPotionEffect(PotionEffectType.HUNGER)) {
                        p.removePotionEffect(PotionEffectType.HUNGER);
                    }

                    p.addPotionEffect(new PotionEffect(PotionEffectType.SATURATION, 5, 0));
                },
                1L);
    }
}
