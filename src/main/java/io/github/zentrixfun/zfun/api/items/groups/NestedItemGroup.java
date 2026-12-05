package io.github.zentrixfun.zfun.api.items.groups;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.apache.commons.lang.Validate;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.core.guide.GuideHistory;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideMode;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.guide.SurvivalZentrixFunGuide;
import io.github.zentrixfun.zfun.utils.ChestMenuUtils;

import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu;

public class NestedItemGroup extends FlexItemGroup {

    private static final int GROUP_SIZE = 36;
    private final List<SubItemGroup> subGroups = new ArrayList<>();

    @ParametersAreNonnullByDefault
    public NestedItemGroup(NamespacedKey key, ItemStack item) {
        this(key, item, 3);
    }

    @ParametersAreNonnullByDefault
    public NestedItemGroup(NamespacedKey key, ItemStack item, int tier) {
        super(key, item, tier);
    }

    /**
     * This will add the given {@link SubItemGroup} to this {@link NestedItemGroup}.
     *
     * @param group
     *            The {@link SubItemGroup} to add.
     */
    public void addSubGroup(@Nonnull SubItemGroup group) {
        Validate.notNull(group, "The sub item group cannot be null!");

        subGroups.add(group);
    }

    /**
     * This will remove the given {@link SubItemGroup} from this {@link NestedItemGroup} (if present).
     *
     * @param group
     *            The {@link SubItemGroup} to remove.
     */
    public void removeSubGroup(@Nonnull SubItemGroup group) {
        Validate.notNull(group, "The sub item group cannot be null!");

        subGroups.remove(group);
    }

    @Override
    @ParametersAreNonnullByDefault
    public boolean isVisible(Player p, PlayerProfile profile, ZentrixFunGuideMode mode) {
        return mode == ZentrixFunGuideMode.SURVIVAL_MODE;
    }

    @Override
    @ParametersAreNonnullByDefault
    public void open(Player p, PlayerProfile profile, ZentrixFunGuideMode mode) {
        openGuide(p, profile, mode, 1);
    }

    @ParametersAreNonnullByDefault
    private void openGuide(Player p, PlayerProfile profile, ZentrixFunGuideMode mode, int page) {
        GuideHistory history = profile.getGuideHistory();

        if (mode == ZentrixFunGuideMode.SURVIVAL_MODE) {
            history.add(this, page);
        }

        ChestMenu menu = new ChestMenu(ZentrixFun.getLocalization().getMessage(p, "guide.title.main"));
        SurvivalZentrixFunGuide guide =
                (SurvivalZentrixFunGuide) ZentrixFun.getRegistry().getZentrixFunGuide(mode);

        menu.setEmptySlotsClickable(false);
        menu.addMenuOpeningHandler(SoundEffect.GUIDE_BUTTON_CLICK_SOUND::playFor);
        guide.createHeader(p, profile, menu);

        menu.addItem(1, ChestMenuUtils.getBackButton(p, "", ChatColor.GRAY + ZentrixFun.getLocalization().getMessage(p, "guide.back.guide")));
        menu.addMenuClickHandler(1, (pl, s, is, action) -> {
            ZentrixFunGuide.openMainMenu(profile, mode, history.getMainMenuPage());
            return false;
        });

        int index = 9;

        int target = (GROUP_SIZE * (page - 1)) - 1;

        while (target < (subGroups.size() - 1) && index < GROUP_SIZE + 9) {
            target++;

            SubItemGroup itemGroup = subGroups.get(target);
            if (!itemGroup.isVisibleInNested(p)) {
                continue;
            }

            menu.addItem(index, itemGroup.getItem(p));
            menu.addMenuClickHandler(index, (pl, slot, item, action) -> {
                ZentrixFunGuide.openItemGroup(profile, itemGroup, mode, 1);
                return false;
            });

            index++;
        }

        int pages = target == subGroups.size() - 1 ? page : (subGroups.size() - 1) / GROUP_SIZE + 1;

        menu.addItem(46, ChestMenuUtils.getPreviousButton(p, page, pages));
        menu.addMenuClickHandler(46, (pl, slot, item, action) -> {
            int next = page - 1;

            if (next != page && next > 0) {
                openGuide(p, profile, mode, next);
            }

            return false;
        });

        menu.addItem(52, ChestMenuUtils.getNextButton(p, page, pages));
        menu.addMenuClickHandler(52, (pl, slot, item, action) -> {
            int next = page + 1;

            if (next != page && next <= pages) {
                openGuide(p, profile, mode, next);
            }

            return false;
        });

        menu.open(p);
    }
}
