package io.github.zentrixfun.zfun.implementation.setup;

import java.time.LocalDate;
import java.time.Month;

import javax.annotation.Nonnull;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.items.groups.FlexItemGroup;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideMode;
import io.github.zentrixfun.zfun.utils.ChatUtils;

/**
 * A super ordinary class.
 *
 * @author TheBusyBiscuit
 *
 */
class RickFlexGroup extends FlexItemGroup {

    // Never instantiate more than once.
    RickFlexGroup(@Nonnull NamespacedKey key) {
        super(key, ItemStackFactory.create(Material.NETHER_STAR, "&6&lSuper secret items"), 1);
    }

    // Gonna override this method
    @Override
    public boolean isVisible(Player p, PlayerProfile profile, ZentrixFunGuideMode layout) {
        // Give me the current date
        LocalDate date = LocalDate.now();

        // You can see where this is going
        return date.getMonth() == Month.APRIL && date.getDayOfMonth() == 1;
    }

    @Override
    public void open(Player p, PlayerProfile profile, ZentrixFunGuideMode layout) {
        // Up the game with this easter egg
        ChatUtils.sendURL(p, "https://youtu.be/dQw4w9WgXcQ");
        ChatUtils.sendURL(p, "https://www.bilibili.com/video/BV1GJ411x7h7");
        p.closeInventory();
    }
}
