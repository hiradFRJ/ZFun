package io.github.zentrixfun.zfun.implementation.items.armor;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

public class ZentrixFunArmorPiece extends ZentrixFunItem {

    private final PotionEffect[] effects;

    @ParametersAreNonnullByDefault
    public ZentrixFunArmorPiece(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            @Nullable PotionEffect[] effects) {
        super(itemGroup, item, recipeType, recipe);

        this.effects = effects == null ? new PotionEffect[0] : effects;
    }

    /**
     * An Array of {@link PotionEffect PotionEffects} which get applied to a {@link Player} wearing
     * this {@link ZentrixFunArmorPiece}.
     *
     * @return An array of effects
     */
    public PotionEffect[] getPotionEffects() {
        return effects;
    }
}
