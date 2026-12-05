package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.interactions.InteractionResult;
import javax.annotation.Nonnull;
import org.bukkit.Location;

/**
 * Implement this interface for any {@link ZentrixFunItem} to provide methods for
 * external code to 'interact' with the item when placed as a block in the world.
 *
 * @author Sefiraat
 */
@FunctionalInterface
public interface ExternallyInteractable {

    /**
     * This method should be used by the implementing class to fulfill the actions needed
     * when being interacted with returning the result of the interaction.
     *
     * @param location
     *                 The {@link Location} of the Block being targeted for the interaction.
     *
     * @return The {@link InteractionResult} denoting the result of the interaction.
     */
    @Nonnull
    InteractionResult onInteract(@Nonnull Location location);
}
