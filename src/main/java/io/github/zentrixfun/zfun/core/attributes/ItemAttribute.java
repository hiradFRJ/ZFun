package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import javax.annotation.Nonnull;

/**
 * An empty interface that only serves the purpose of bundling together all
 * interfaces of that kind.
 *
 * An {@link ItemAttribute} must be attached to a {@link ZentrixFunItem}.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunItem
 * @see ItemHandler
 *
 */
public interface ItemAttribute {

    /**
     * Returns the identifier of the associated {@link ZentrixFunItem}.
     *
     * @return the identifier of the {@link ZentrixFunItem}
     */
    @Nonnull
    String getId();
}
