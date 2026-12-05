package io.github.zentrixfun.zfun.core.guide;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import javax.annotation.Nonnull;

/**
 * This enum holds the different designs a {@link ZentrixFunGuide} can have.
 * Each constant corresponds to a {@link ZentrixFunGuideImplementation}.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunGuide
 * @see ZentrixFunGuideImplementation
 *
 */
public enum ZentrixFunGuideMode {

    /**
     * This design is the standard layout used in survival mode.
     */
    SURVIVAL_MODE("Survival Mode"),

    /**
     * This is an admin-only design which creates a {@link ZentrixFunGuide} that allows
     * you to spawn in any {@link ZentrixFunItem}
     */
    CHEAT_MODE("Cheat Mode");

    private final String displayName;

    ZentrixFunGuideMode(@Nonnull String displayName) {
        this.displayName = displayName;
    }

    /**
     * Get the display name of the guide mode.
     *
     * @return The display name of the guide mode
     */
    public @Nonnull String getDisplayName() {
        return displayName;
    }
}
