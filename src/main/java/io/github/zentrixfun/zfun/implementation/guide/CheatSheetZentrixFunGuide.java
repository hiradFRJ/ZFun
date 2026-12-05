package io.github.zentrixfun.zfun.implementation.guide;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.groups.FlexItemGroup;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideMode;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.utils.ChestMenuUtils;
import io.github.zentrixfun.zfun.utils.itemstack.ZentrixFunGuideItem;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;

/**
 * This is an admin-variant of the {@link SurvivalZentrixFunGuide} which allows a {@link Player}
 * to spawn in a {@link ZentrixFunItem} via click rather than showing their {@link Recipe}.
 *
 * @author TheBusyBiscuit
 *
 */
public class CheatSheetZentrixFunGuide extends SurvivalZentrixFunGuide {

    private final ItemStack item;

    public CheatSheetZentrixFunGuide() {
        item = new ZentrixFunGuideItem(this, "&cZentrixFun Guide &4(Cheat Sheet)");
    }

    /**
     * Returns a {@link List} of visible {@link ItemGroup} instances that the {@link ZentrixFunGuide} would display.
     *
     * @param p
     *            The {@link Player} who opened his {@link ZentrixFunGuide}
     * @param profile
     *            The {@link PlayerProfile} of the {@link Player}
     *
     * @return a {@link List} of visible {@link ItemGroup} instances
     */
    @Override
    protected List<ItemGroup> getVisibleItemGroups(@Nonnull Player p, @Nonnull PlayerProfile profile) {
        List<ItemGroup> groups = new LinkedList<>();

        for (ItemGroup group : ZentrixFun.getRegistry().getAllItemGroups()) {
            if (!(group instanceof FlexItemGroup flexItemGroup) || flexItemGroup.isVisible(p, profile, getMode())) {
                groups.add(group);
            }
        }

        return groups;
    }

    @Override
    public @Nonnull ZentrixFunGuideMode getMode() {
        return ZentrixFunGuideMode.CHEAT_MODE;
    }

    @Override
    public @Nonnull ItemStack getItem() {
        return item;
    }

    @Override
    @ParametersAreNonnullByDefault
    public void createHeader(Player p, PlayerProfile profile, ChestMenu menu) {
        super.createHeader(p, profile, menu);

        // Remove Settings Panel
        menu.addItem(1, ChestMenuUtils.getBackground());
        menu.addMenuClickHandler(1, ChestMenuUtils.getEmptyClickHandler());
    }
}
