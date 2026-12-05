package io.github.zentrixfun.zfun.implementation.items.armor;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

/**
 * {@link LongFallBoots} are a pair of boots which negate fall damage.
 * Nameworthy examples of this are Slime Boots and Bee Boots.
 * <p>
 * <i>Yes, you just found a Portal reference :P</i>
 *
 * @author TheBusyBiscuit
 *
 */
public class LongFallBoots extends ZentrixFunArmorPiece {

    private final SoundEffect soundEffect;

    /**
     * @deprecated In RC-35, marked for removal in RC-36
     */
    @Deprecated
    @ParametersAreNonnullByDefault
    public LongFallBoots(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            PotionEffect[] effects) {
        this(itemGroup, item, recipeType, recipe, effects, SoundEffect.SLIME_BOOTS_FALL_SOUND);
    }

    @ParametersAreNonnullByDefault
    public LongFallBoots(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            PotionEffect[] effects,
            SoundEffect soundEffect) {
        super(itemGroup, item, recipeType, recipe, effects);

        this.soundEffect = soundEffect;
    }

    /**
     * This returns the {@link SoundEffect} that is played upon landing with these boots.
     *
     * @return The {@link SoundEffect} played when landing
     */
    @Nonnull
    public SoundEffect getSoundEffect() {
        return soundEffect;
    }
}
