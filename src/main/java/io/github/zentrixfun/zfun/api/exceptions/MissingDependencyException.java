package io.github.zentrixfun.zfun.api.exceptions;

import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import javax.annotation.ParametersAreNonnullByDefault;

/**
 * A {@link MissingDependencyException} is thrown when a {@link ZentrixFunAddon} tried
 * to register Items without marking ZentrixFun as a dependency.
 *
 * @author TheBusyBiscuit
 * @see ZentrixFunAddon
 */
public class MissingDependencyException extends RuntimeException {

    private static final long serialVersionUID = -2255888430181930571L;

    /**
     * This constructs a new {@link MissingDependencyException} for the given
     * {@link ZentrixFunAddon} and the given dependency ("ZentrixFun")
     *
     * @param addon      The {@link ZentrixFunAddon} that caused this exception
     * @param dependency The dependency that is required ("ZentrixFun")
     */
    @ParametersAreNonnullByDefault
    public MissingDependencyException(ZentrixFunAddon addon, String dependency) {
        super("ZentrixFun Addon \""
                + addon.getName()
                + "\" forgot to define \""
                + dependency
                + "\" as a depend or softdepend inside the plugin.yml file");
    }
}
