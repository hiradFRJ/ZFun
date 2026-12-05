package io.github.zentrixfun.zfun.api.exceptions;

import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import javax.annotation.ParametersAreNonnullByDefault;

/**
 * A {@link PrematureCodeException} is thrown when a {@link ZentrixFunAddon} tried
 * to access ZentrixFun code before ZentrixFun was enabled.
 * Always let your code inside onEnable() or later, never on class initialization.
 *
 * @author TheBusyBiscuit
 */
public class PrematureCodeException extends RuntimeException {

    private static final long serialVersionUID = -7409054512888866955L;

    /**
     * This constructs a new {@link PrematureCodeException} with the given error context.
     *
     * @param message An error message to display
     */
    @ParametersAreNonnullByDefault
    public PrematureCodeException(String message) {
        super("ZentrixFun code was invoked before ZentrixFun finished loading: " + message);
    }
}
