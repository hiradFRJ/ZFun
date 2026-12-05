package io.github.zentrixfun.zfun.implementation.items.weapons;

import java.util.concurrent.ThreadLocalRandom;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.internal.norain.compatibillty.CompatibilityUtil;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.items.settings.IntRangeSetting;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.WeaponUseHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;

/**
 * The {@link VampireBlade} is a weapon that applies a Healing effect to any {@link Player}
 * who damages another {@link LivingEntity} with this sword.
 *
 * @author TheBusyBiscuit
 *
 */
public class VampireBlade extends SimpleZentrixFunItem<WeaponUseHandler> {

    private static final double HEALING_AMOUNT = 4.0;

    private final ItemSetting<Integer> chance = new IntRangeSetting(this, "chance", 0, 45, 100);

    @ParametersAreNonnullByDefault
    public VampireBlade(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemSetting(chance);
    }

    @Override
    public @Nonnull WeaponUseHandler getItemHandler() {
        return (e, p, item) -> {
            if (ThreadLocalRandom.current().nextInt(100) < getChance()) {
                SoundEffect.VAMPIRE_BLADE_HEALING_SOUND.playFor(p);
                double health = p.getHealth() + HEALING_AMOUNT;
                double maxHealth =
                        p.getAttribute(CompatibilityUtil.getMaxHealth()).getValue();
                p.setHealth(Math.min(health, maxHealth));
            }
        };
    }

    /**
     * This method returns the chance of a {@link VampireBlade} to apply its healing effect.
     *
     * @return The chance for a healing effect
     */
    public int getChance() {
        return chance.getValue();
    }
}
