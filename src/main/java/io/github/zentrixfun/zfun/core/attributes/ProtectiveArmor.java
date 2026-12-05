package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.implementation.items.armor.HazmatArmorPiece;
import io.github.zentrixfun.zfun.implementation.items.armor.ZentrixFunArmorPiece;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

/**
 * Implement this interface to a {@link ZentrixFunArmorPiece} to protect
 * the {@link Player} who wears that {@link ZentrixFunArmorPiece} from
 * {@link ProtectionType} damage.
 *
 * <b>Important:</b> You need to specify which {@link ProtectionType} damages
 * to protect the {@link Player} from.
 *
 * @author Linox
 * @see ZentrixFunArmorPiece
 * @see HazmatArmorPiece
 * @see ItemAttribute
 */
public interface ProtectiveArmor extends ItemAttribute {

    /**
     * This returns which {@link ProtectionType} damages this {@link ItemAttribute}
     * will protect the {@link Player} from.
     *
     * @return The {@link ProtectionType}s.
     */
    @Nonnull
    ProtectionType[] getProtectionTypes();

    /**
     * This returns whether the full set is required for {@link Player}'s protection on
     * assigned {@link ProtectionType} damages.
     *
     * @return Whether or not he full set is required.
     */
    boolean isFullSetRequired();

    /**
     * This returns the armor set {@link NamespacedKey} of this {@link ZentrixFunArmorPiece}.
     *
     * @return The set {@link NamespacedKey}, <code>null</code> if none is found.
     */
    @Nullable NamespacedKey getArmorSetId();
}
