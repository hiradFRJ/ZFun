package io.github.zentrixfun.zfun.core.guide.options;

import io.github.bakedlibs.dough.data.persistent.PersistentDataAPI;
import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.core.config.ZentrixFunConfigManager;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * {@link LearningAnimationOption} represents a setting in the ZentrixFun guide book.
 * It allows users to disable/enable the "learning animation",
 * the information in chat when doing a ZentrixFun research.
 *
 * @author martinbrom
 */
class LearningAnimationOption implements ZentrixFunGuideOption<Boolean> {

    @Nonnull
    @Override
    public ZentrixFunAddon getAddon() {
        return ZentrixFun.instance();
    }

    @Nonnull
    @Override
    public NamespacedKey getKey() {
        return new NamespacedKey(ZentrixFun.instance(), "research_learning_animation");
    }

    @Nonnull
    @Override
    public Optional<ItemStack> getDisplayItem(@Nonnull Player p, @Nonnull ItemStack guide) {
        ZentrixFunConfigManager cfgManager = ZentrixFun.getConfigManager();

        if (!cfgManager.isResearchingEnabled() || cfgManager.isLearningAnimationDisabled()) {
            return Optional.empty();
        } else {
            boolean enabled = getSelectedOption(p, guide).orElse(true);
            String optionState = enabled ? "enabled" : "disabled";
            List<String> lore = ZentrixFun.getLocalization()
                    .getMessages(p, "guide.options.learning-animation." + optionState + ".text");
            lore.add("");
            lore.add("&7\u21E8 "
                    + ZentrixFun.getLocalization()
                            .getMessage(p, "guide.options.learning-animation." + optionState + ".click"));

            ItemStack item = ItemStackFactory.create(enabled ? Material.MAP : Material.PAPER, lore);
            return Optional.of(item);
        }
    }

    @Override
    public void onClick(@Nonnull Player p, @Nonnull ItemStack guide) {
        setSelectedOption(p, guide, !getSelectedOption(p, guide).orElse(true));
        ZentrixFunGuideSettings.openSettings(p, guide);
    }

    @Override
    public Optional<Boolean> getSelectedOption(@Nonnull Player p, @Nonnull ItemStack guide) {
        NamespacedKey key = getKey();
        boolean value = !PersistentDataAPI.hasByte(p, key) || PersistentDataAPI.getByte(p, key) == (byte) 1;
        return Optional.of(value);
    }

    @Override
    public void setSelectedOption(@Nonnull Player p, @Nonnull ItemStack guide, @Nonnull Boolean value) {
        PersistentDataAPI.setByte(p, getKey(), (byte) (value.booleanValue() ? 1 : 0));
    }
}
