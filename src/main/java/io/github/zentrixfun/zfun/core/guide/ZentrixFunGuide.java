package io.github.zentrixfun.zfun.core.guide;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.guide.SurvivalZentrixFunGuide;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import io.github.zentrixfun.zfun.utils.itemstack.ZentrixFunGuideItem;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * This is a static utility class that provides convenient access to the methods
 * of {@link ZentrixFunGuideImplementation} that abstracts away the actual implementation.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunGuideImplementation
 * @see SurvivalZentrixFunGuide
 *
 */
public final class ZentrixFunGuide {

    private ZentrixFunGuide() {}

    @Nonnull
    public static ItemStack getItem(@Nonnull ZentrixFunGuideMode design) {
        return ZentrixFun.getRegistry().getZentrixFunGuide(design).getItem();
    }

    public static void openCheatMenu(@Nonnull Player p) {
        openMainMenuAsync(p, ZentrixFunGuideMode.CHEAT_MODE, 1);
    }

    public static void openGuide(@Nonnull Player p, @Nullable ItemStack guide) {
        if (getItem(ZentrixFunGuideMode.CHEAT_MODE).equals(guide)) {
            openGuide(p, ZentrixFunGuideMode.CHEAT_MODE);
        } else {
            /*
             * When using /zf cheat or /zf open_guide the ItemStack is null anyway,
             * so we don't even need to check here at this point.
             */
            openGuide(p, ZentrixFunGuideMode.SURVIVAL_MODE);
        }
    }

    public static void openGuide(@Nonnull Player p, @Nonnull ZentrixFunGuideMode mode) {
        if (!ZentrixFun.getWorldSettingsService().isWorldEnabled(p.getWorld())) {
            return;
        }

        Optional<PlayerProfile> optional = PlayerProfile.find(p);

        if (optional.isPresent()) {
            PlayerProfile profile = optional.get();
            ZentrixFunGuideImplementation guide = ZentrixFun.getRegistry().getZentrixFunGuide(mode);
            profile.getGuideHistory().openLastEntry(guide);
        } else {
            openMainMenuAsync(p, mode, 1);
        }
    }

    @ParametersAreNonnullByDefault
    private static void openMainMenuAsync(Player player, ZentrixFunGuideMode mode, int selectedPage) {
        if (!PlayerProfile.get(player, profile -> ZentrixFun.runSync(() -> openMainMenu(profile, mode, selectedPage)))) {
            ZentrixFun.getLocalization().sendMessage(player, "messages.opening-guide");
        }
    }

    @ParametersAreNonnullByDefault
    public static void openMainMenu(PlayerProfile profile, ZentrixFunGuideMode mode, int selectedPage) {
        ZentrixFun.getRegistry().getZentrixFunGuide(mode).openMainMenu(profile, selectedPage);
    }

    @ParametersAreNonnullByDefault
    public static void openItemGroup(
            PlayerProfile profile, ItemGroup itemGroup, ZentrixFunGuideMode mode, int selectedPage) {
        ZentrixFun.getRegistry().getZentrixFunGuide(mode).openItemGroup(profile, itemGroup, selectedPage);
    }

    @ParametersAreNonnullByDefault
    public static void openSearch(PlayerProfile profile, String input, ZentrixFunGuideMode mode, boolean addToHistory) {
        ZentrixFunGuideImplementation guide = ZentrixFun.getRegistry().getZentrixFunGuide(mode);
        guide.openSearch(profile, input, addToHistory);
    }

    @ParametersAreNonnullByDefault
    public static void displayItem(PlayerProfile profile, ItemStack item, boolean addToHistory) {
        ZentrixFun.getRegistry()
                .getZentrixFunGuide(ZentrixFunGuideMode.SURVIVAL_MODE)
                .displayItem(profile, item, 0, addToHistory);
    }

    @ParametersAreNonnullByDefault
    public static void displayItem(PlayerProfile profile, ZentrixFunItem item, boolean addToHistory) {
        ZentrixFun.getRegistry()
                .getZentrixFunGuide(ZentrixFunGuideMode.SURVIVAL_MODE)
                .displayItem(profile, item, addToHistory);
    }

    /**
     * This method checks if a given {@link ItemStack} is a {@link ZentrixFunGuide}.
     *
     * @param item
     *            The {@link ItemStack} to check
     *
     * @return Whether this {@link ItemStack} represents a {@link ZentrixFunGuide}
     */
    public static boolean isGuideItem(@Nullable ItemStack item) {
        if (item == null || item.getType() != Material.ENCHANTED_BOOK) {
            return false;
        } else if (item instanceof ZentrixFunGuideItem) {
            return true;
        } else {
            return ZentrixFunUtils.isItemSimilar(item, getItem(ZentrixFunGuideMode.SURVIVAL_MODE), true)
                    || ZentrixFunUtils.isItemSimilar(item, getItem(ZentrixFunGuideMode.CHEAT_MODE), true);
        }
    }

    /**
     * Get the default mode for the ZentrixFun guide.
     * Currently this is only {@link ZentrixFunGuideMode#SURVIVAL_MODE}.
     *
     * @return The default {@link ZentrixFunGuideMode}.
     */
    @Nonnull
    public static ZentrixFunGuideMode getDefaultMode() {
        return ZentrixFunGuideMode.SURVIVAL_MODE;
    }
}
