package io.github.zentrixfun.zfun.internal.xzavier.storage.controller.attributes;

import io.github.zentrixfun.zfun.internal.norain.api.menu.UniversalMenu;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalData;
import lombok.Getter;

/**
 * Declares the traits available for {@link ZentrixFunUniversalData}.
 * A universal data entry can have one or multiple traits.
 * <p>By default, every universal data entry behaves as a key-value container.</p>
 *
 * @see ZentrixFunUniversalData
 * @see ZentrixFunUniversalBlockData
 */
@Getter
public enum UniversalDataTrait {
    /**
     * Indicates that the universal data belongs to a {@link ZentrixFunUniversalBlockData}.
     */
    BLOCK("location"),

    /**
     * Indicates that the universal data owns a {@link UniversalMenu}.
     */
    INVENTORY("");

    private final String reservedKey;

    UniversalDataTrait(String reservedKey) {
        this.reservedKey = reservedKey;
    }

    public static boolean isReservedKey(String key) {
        for (UniversalDataTrait trait : UniversalDataTrait.values()) {
            if (trait.getReservedKey().equals(key)) {
                return true;
            }
        }

        return false;
    }
}
