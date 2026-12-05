package io.github.zentrixfun.zfun.core.guide.options;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideMode;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.utils.ChatUtils;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;

class GuideModeOption implements ZentrixFunGuideOption<ZentrixFunGuideMode> {

    @Nonnull
    @Override
    public ZentrixFunAddon getAddon() {
        return ZentrixFun.instance();
    }

    @Nonnull
    @Override
    public NamespacedKey getKey() {
        return new NamespacedKey(ZentrixFun.instance(), "guide_mode");
    }

    @Nonnull
    @Override
    public Optional<ItemStack> getDisplayItem(Player p, ItemStack guide) {
        if (!p.hasPermission("zentrixfun.cheat.items")) {
            // Only Players with the appropriate permission can access the cheat sheet
            return Optional.empty();
        }

        Optional<ZentrixFunGuideMode> current = getSelectedOption(p, guide);

        if (current.isPresent()) {
            ZentrixFunGuideMode selectedMode = current.get();
            ItemStack item = new ItemStack(Material.AIR);

            if (selectedMode == ZentrixFunGuideMode.SURVIVAL_MODE) {
                item.setType(Material.CHEST);
            } else {
                item.setType(Material.COMMAND_BLOCK);
            }

            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName(ChatColor.GRAY + ZentrixFun.getLocalization().getMessage(p, "guide.modes.selected") +
                    ChatColor.YELLOW + ZentrixFun.getLocalization().getMessage(p, "guide.modes." + selectedMode.name()));
            List<String> lore = new ArrayList<>();
            lore.add("");
            lore.add((selectedMode == ZentrixFunGuideMode.SURVIVAL_MODE ? ChatColor.GREEN : ChatColor.GRAY) + ZentrixFun.getLocalization().getMessage(p, "guide.modes.SURVIVAL_MODE"));
            lore.add((selectedMode == ZentrixFunGuideMode.CHEAT_MODE ? ChatColor.GREEN : ChatColor.GRAY) + ZentrixFun.getLocalization().getMessage(p, "guide.modes.CHEAT_MODE"));

            lore.add("");
            lore.add(ChatColor.GRAY + "\u21E8 " + ChatColor.YELLOW + ZentrixFun.getLocalization().getMessage(p, "guide.modes.change"));
            meta.setLore(lore);
            item.setItemMeta(meta);

            return Optional.of(item);
        }

        return Optional.empty();
    }

    @Override
    public void onClick(@Nonnull Player p, @Nonnull ItemStack guide) {
        Optional<ZentrixFunGuideMode> current = getSelectedOption(p, guide);

        if (current.isPresent()) {
            ZentrixFunGuideMode next = getNextMode(p, current.get());
            setSelectedOption(p, guide, next);
        }

        ZentrixFunGuideSettings.openSettings(p, guide);
    }

    @Nonnull
    private ZentrixFunGuideMode getNextMode(@Nonnull Player p, @Nonnull ZentrixFunGuideMode mode) {
        if (p.hasPermission("zentrixfun.cheat.items")) {
            if (mode == ZentrixFunGuideMode.SURVIVAL_MODE) {
                return ZentrixFunGuideMode.CHEAT_MODE;
            } else {
                return ZentrixFunGuideMode.SURVIVAL_MODE;
            }
        } else {
            return ZentrixFunGuideMode.SURVIVAL_MODE;
        }
    }

    @Nonnull
    @Override
    public Optional<ZentrixFunGuideMode> getSelectedOption(@Nonnull Player p, @Nonnull ItemStack guide) {
        if (ZentrixFunUtils.isItemSimilar(guide, ZentrixFunGuide.getItem(ZentrixFunGuideMode.CHEAT_MODE), true, false)) {
            return Optional.of(ZentrixFunGuideMode.CHEAT_MODE);
        } else {
            return Optional.of(ZentrixFunGuideMode.SURVIVAL_MODE);
        }
    }

    @Override
    @ParametersAreNonnullByDefault
    public void setSelectedOption(Player p, ItemStack guide, ZentrixFunGuideMode value) {
        guide.setItemMeta(ZentrixFunGuide.getItem(value).getItemMeta());
    }

}
