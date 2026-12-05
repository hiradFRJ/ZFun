package io.github.zentrixfun.zfun.core.guide;

import io.github.zentrixfun.zfun.internal.norain.VaultIntegration;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.api.researches.Research;
import io.github.zentrixfun.zfun.core.guide.options.ZentrixFunGuideSettings;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.guide.SurvivalZentrixFunGuide;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * This interface is used for the different implementations that add behaviour
 * to the {@link ZentrixFunGuide}.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunGuideMode
 * @see SurvivalZentrixFunGuide
 *
 */
public interface ZentrixFunGuideImplementation {

    /**
     * Every {@link ZentrixFunGuideImplementation} can be associated with a
     * {@link ZentrixFunGuideMode}.
     *
     * @return The mode this {@link ZentrixFunGuideImplementation} represents
     */
    @Nonnull
    ZentrixFunGuideMode getMode();

    /**
     * Returns the {@link ItemStack} representation for this {@link ZentrixFunGuideImplementation}.
     * In other words: The {@link ItemStack} you hold in your hand and that you use to
     * open your {@link ZentrixFunGuide}
     *
     * @return The {@link ItemStack} representation for this {@link ZentrixFunGuideImplementation}
     */
    @Nonnull
    ItemStack getItem();

    @ParametersAreNonnullByDefault
    void openMainMenu(PlayerProfile profile, int page);

    @ParametersAreNonnullByDefault
    void openItemGroup(PlayerProfile profile, ItemGroup group, int page);

    @ParametersAreNonnullByDefault
    void openSearch(PlayerProfile profile, String input, boolean addToHistory);

    @ParametersAreNonnullByDefault
    void displayItem(PlayerProfile profile, ItemStack item, int index, boolean addToHistory);

    @ParametersAreNonnullByDefault
    void displayItem(PlayerProfile profile, ZentrixFunItem item, boolean addToHistory);

    @ParametersAreNonnullByDefault
    default void unlockItem(Player p, ZentrixFunItem sfitem, Consumer<Player> callback) {
        Research research = sfitem.getResearch();

        if (p.getGameMode() == GameMode.CREATIVE && ZentrixFun.getConfigManager().isFreeCreativeResearchingEnabled()) {
            research.unlock(p, true, callback);
        } else {
            if (VaultIntegration.isEnabled()) {
                VaultIntegration.withdrawPlayer(p, research.getCurrencyCost());
            } else {
                p.setLevel(p.getLevel() - research.getLevelCost());
            }

            boolean skipLearningAnimation = ZentrixFun.getConfigManager().isLearningAnimationDisabled()
                    || !ZentrixFunGuideSettings.hasLearningAnimationEnabled(p);
            research.unlock(p, skipLearningAnimation, callback);
        }
    }
}
