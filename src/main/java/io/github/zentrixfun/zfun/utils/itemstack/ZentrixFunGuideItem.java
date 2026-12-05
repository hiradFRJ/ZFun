package io.github.zentrixfun.zfun.utils.itemstack;

import io.github.bakedlibs.dough.common.ChatColors;
import io.github.bakedlibs.dough.data.persistent.PersistentDataAPI;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideImplementation;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideMode;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * This is just a helper {@link ItemStack} class for the {@link ZentrixFunGuide} {@link ItemStack}.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunGuide
 * @see ZentrixFunGuideImplementation
 *
 */
public class ZentrixFunGuideItem extends ItemStack {

    public ZentrixFunGuideItem(@Nonnull ZentrixFunGuideImplementation implementation, @Nonnull String name) {
        super(Material.ENCHANTED_BOOK);

        ItemMeta meta = getItemMeta();
        meta.setDisplayName(ChatColors.color(name));

        List<String> lore = new ArrayList<>();
        ZentrixFunGuideMode type = implementation.getMode();
        lore.add(type == ZentrixFunGuideMode.CHEAT_MODE ? ChatColors.color("&4&lAdmin-Only") : "");
        lore.add(ChatColors.color("&eRight-Click &8\u21E8 &7Browse Items"));
        lore.add(ChatColors.color("&eShift + Right-Click &8\u21E8 &7Open Settings / About"));

        meta.setLore(lore);

        PersistentDataAPI.setString(meta, ZentrixFun.getRegistry().getGuideDataKey(), type.name());
        ZentrixFun.getItemTextureService().setTexture(meta, "ZENTRIXFUN_GUIDE");

        setItemMeta(meta);
    }
}
