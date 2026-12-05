package io.github.zentrixfun.zfun.implementation.items.armor;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.ProtectionType;
import io.github.zentrixfun.zfun.core.attributes.ProtectiveArmor;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

/**
 * Represents 1 {@link ZentrixFunArmorPiece} of the Hazmat armor set.
 * One of the very few utilisations of {@link ProtectiveArmor}.
 *
 * @author Linox
 *
 * @see ZentrixFunArmorPiece
 * @see ProtectiveArmor
 *
 */
public class HazmatArmorPiece extends ZentrixFunArmorPiece implements ProtectiveArmor {

    private final NamespacedKey namespacedKey;
    private final ProtectionType[] types;

    @ParametersAreNonnullByDefault
    public HazmatArmorPiece(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            PotionEffect[] effects) {
        super(itemGroup, item, recipeType, recipe, effects);

        types = new ProtectionType[] {ProtectionType.BEES, ProtectionType.RADIATION};
        namespacedKey = new NamespacedKey(ZentrixFun.instance(), "hazmat_suit");
    }

    @Override
    public ProtectionType[] getProtectionTypes() {
        return types;
    }

    @Override
    public boolean isFullSetRequired() {
        return true;
    }

    @Override
    public NamespacedKey getArmorSetId() {
        return namespacedKey;
    }
}
