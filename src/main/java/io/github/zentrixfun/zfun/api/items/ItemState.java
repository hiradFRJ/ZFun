package io.github.zentrixfun.zfun.api.items;

import io.github.zentrixfun.zfun.implementation.items.VanillaItem;

/**
 * Defines whether a ZentrixFunItem is enabled, disabled or fall-back to its vanilla behavior.
 *
 * @author Poslovitch
 * @see ZentrixFunItem
 */
public enum ItemState {

    /**
     * This {@link ZentrixFunItem} has not been registered (yet).
     */
    UNREGISTERED,

    /**
     * This {@link ZentrixFunItem} is enabled.
     */
    ENABLED,

    /**
     * This {@link ZentrixFunItem} is disabled and is not a {@link VanillaItem}.
     */
    DISABLED,

    /**
     * This {@link ZentrixFunItem} has fallen back to its vanilla behavior, because it is disabled and an instance of
     * {@link VanillaItem}.
     */
    VANILLA_FALLBACK;
}
