package io.github.zentrixfun.zfun.api.items;

import io.github.zentrixfun.zfun.api.exceptions.IncompatibleItemHandlerException;
import io.github.zentrixfun.zfun.core.handlers.BlockUseHandler;
import io.github.zentrixfun.zfun.core.handlers.BowShootHandler;
import io.github.zentrixfun.zfun.core.handlers.EntityInteractHandler;
import io.github.zentrixfun.zfun.core.handlers.EntityKillHandler;
import io.github.zentrixfun.zfun.core.handlers.ItemConsumptionHandler;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import java.util.Optional;
import javax.annotation.Nonnull;

/**
 * An {@link ItemHandler} represents a certain action that a {@link ZentrixFunItem}
 * can perform.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemUseHandler
 * @see ItemConsumptionHandler
 * @see BlockUseHandler
 * @see EntityKillHandler
 * @see EntityInteractHandler
 * @see BowShootHandler
 */
@FunctionalInterface
public interface ItemHandler {

    /**
     * This method is used to check whether a given {@link ZentrixFunItem} is compatible
     * with this {@link ItemHandler}, it will return an {@link IncompatibleItemHandlerException}
     * if the items are not compatible.
     *
     * @param item
     *            The {@link ZentrixFunItem} to validate
     *
     * @return An {@link Optional} describing the result, it will contain an {@link IncompatibleItemHandlerException}
     *         should there be an issue
     */
    @Nonnull
    default Optional<IncompatibleItemHandlerException> validate(@Nonnull ZentrixFunItem item) {
        return Optional.empty();
    }

    /**
     * This method returns the identifier for this {@link ItemHandler}.
     * We use a {@link Class} identifier to group Item Handlers together.
     *
     * @return The {@link Class} identifier for this {@link ItemHandler}
     */
    @Nonnull
    Class<? extends ItemHandler> getIdentifier();
}
