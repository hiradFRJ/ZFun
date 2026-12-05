package io.github.zentrixfun.zfun.implementation.items.weapons;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.BowShootHandler;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.entity.Arrow;
import org.bukkit.inventory.ItemStack;

/**
 * This class represents a {@link ZentrixFunItem} that is a Bow.
 * It comes with a {@link BowShootHandler} to handle actions that shall be performed
 * whenever an {@link Arrow} fired from this {@link ZentrixFunBow} hits a target.
 *
 * @author TheBusyBiscuit
 *
 */
public abstract class ZentrixFunBow extends ZentrixFunItem {

    @ParametersAreNonnullByDefault
    protected ZentrixFunBow(ItemGroup itemGroup, ZentrixFunItemStack item, ItemStack[] recipe) {
        super(itemGroup, item, RecipeType.MAGIC_WORKBENCH, recipe);
    }

    @Override
    public void preRegister() {
        super.preRegister();
        addItemHandler(onShoot());
    }

    @Nonnull
    public abstract BowShootHandler onShoot();
}
