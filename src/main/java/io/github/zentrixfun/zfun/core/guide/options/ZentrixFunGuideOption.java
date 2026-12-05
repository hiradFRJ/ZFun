package io.github.zentrixfun.zfun.core.guide.options;

import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import java.util.Optional;
import javax.annotation.Nonnull;
import org.bukkit.Keyed;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * This interface represents an option in the {@link ZentrixFunGuide}.
 *
 * @author TheBusyBiscuit
 *
 * @param <T>
 *            The type of value for this option
 */
public interface ZentrixFunGuideOption<T> extends Keyed {

    /**
     * This returns the {@link ZentrixFunAddon} which added this {@link ZentrixFunGuideOption}.
     *
     * @return The registering {@link ZentrixFunAddon}
     */
    @Nonnull
    ZentrixFunAddon getAddon();

    Optional<ItemStack> getDisplayItem(Player p, ItemStack guide);

    void onClick(Player p, ItemStack guide);

    Optional<T> getSelectedOption(Player p, ItemStack guide);

    void setSelectedOption(Player p, ItemStack guide, T value);
}
