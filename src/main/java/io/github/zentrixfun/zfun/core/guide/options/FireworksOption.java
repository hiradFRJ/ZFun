package io.github.zentrixfun.zfun.core.guide.options;

import java.util.List;
import java.util.Optional;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import io.github.bakedlibs.dough.data.persistent.PersistentDataAPI;
import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.core.config.ZentrixFunConfigManager;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;

class FireworksOption implements ZentrixFunGuideOption<Boolean> {

    @Override
    public ZentrixFunAddon getAddon() {
        return ZentrixFun.instance();
    }

    @Override
    public NamespacedKey getKey() {
        return new NamespacedKey(ZentrixFun.instance(), "research_fireworks");
    }

    // TODO: Merge it with the commented-out code
    /*
    @Override
    public Optional<ItemStack> getDisplayItem(Player p, ItemStack guide) {
        ZentrixFunRegistry registry = ZentrixFun.getRegistry();

        if (registry.isResearchingEnabled() && registry.isResearchFireworkEnabled()) {
            boolean enabled = getSelectedOption(p, guide).orElse(true);

            String optionState = enabled ? "enabled" : "disabled";
            List<String> lore = ZentrixFun.getLocalization().getMessages(p, "guide.options.fireworks." + optionState + ".text");
            lore.add("");
            lore.add("&7\u21E8 " + ZentrixFun.getLocalization().getMessage(p, "guide.options.fireworks." + optionState + ".click"));

            ItemStack item = ItemStackFactory.create(Material.FIREWORK_ROCKET, lore);
            return Optional.of(item);
        } else {
            return Optional.empty();
        }
    }
     */
    @Override
    public Optional<ItemStack> getDisplayItem(Player p, ItemStack guide) {
        ZentrixFunConfigManager cfgManager = ZentrixFun.getConfigManager();

        if (cfgManager.isResearchingEnabled() && cfgManager.isResearchFireworkEnabled()) {
            boolean enabled = getSelectedOption(p, guide).orElse(true);
            ItemStack item = ItemStackFactory.create(
                    Material.FIREWORK_ROCKET,
                    "&bFirework Effect: &" + (enabled ? "aEnabled" : "4Disabled"),
                    "",
                    "&7You can now choose whether",
                    "&7to show a firework effect",
                    "&7when unlocking a new item.",
                    "",
                    "&7\u21E8 &eClick to " + (enabled ? "disable" : "enable") + " firework effect");
            return Optional.of(item);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public void onClick(Player p, ItemStack guide) {
        setSelectedOption(p, guide, !getSelectedOption(p, guide).orElse(true));
        ZentrixFunGuideSettings.openSettings(p, guide);
    }

    @Override
    public Optional<Boolean> getSelectedOption(Player p, ItemStack guide) {
        NamespacedKey key = getKey();
        boolean value = !PersistentDataAPI.hasByte(p, key) || PersistentDataAPI.getByte(p, key) == (byte) 1;
        return Optional.of(value);
    }

    @Override
    public void setSelectedOption(Player p, ItemStack guide, Boolean value) {
        PersistentDataAPI.setByte(p, getKey(), value.booleanValue() ? (byte) 1 : (byte) 0);
    }
}
