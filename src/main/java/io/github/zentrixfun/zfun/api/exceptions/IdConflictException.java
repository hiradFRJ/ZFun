package io.github.zentrixfun.zfun.api.exceptions;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import javax.annotation.ParametersAreNonnullByDefault;

/**
 * An {@link IdConflictException} is thrown whenever two Addons try to add
 * a {@link ZentrixFunItem} with the same id.
 *
 * @author TheBusyBiscuit
 *
 */
public class IdConflictException extends RuntimeException {

    private static final long serialVersionUID = -733012666374895255L;

    /**
     * Constructs a new {@link IdConflictException} with the given items.
     *
     * @param item1
     *            The first {@link ZentrixFunItem} with this id
     * @param item2
     *            The second {@link ZentrixFunItem} with this id
     */
    @ParametersAreNonnullByDefault
    public IdConflictException(ZentrixFunItem item1, ZentrixFunItem item2) {
        super("Two items have conflicting ids: " + item1.toString() + " and " + item2.toString());
    }
}
