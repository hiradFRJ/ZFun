package io.github.zentrixfun.zfun.api.exceptions;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.core.attributes.DamageableItem;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * A {@link WrongItemStackException} is thrown when someone tries to alter an {@link ItemStack}
 * but actually wanted to alter a different one.
 *
 * If for example a {@link DamageableItem} accidentally damages the original {@link ZentrixFunItem}
 * instead of the held {@link ItemStack}, this will be thrown.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunItemStack
 * @see ZentrixFunItem
 *
 */
public class WrongItemStackException extends RuntimeException {

    private static final long serialVersionUID = 9144658137363309071L;

    /**
     * This constructs a new {@link WrongItemStackException} with the given error context.
     *
     * @param message An error message to display
     */
    @ParametersAreNonnullByDefault
    public WrongItemStackException(String message) {
        super("You probably wanted to alter a different ItemStack: " + message);
    }
}
