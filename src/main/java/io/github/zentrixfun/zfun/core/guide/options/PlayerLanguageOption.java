package io.github.zentrixfun.zfun.core.guide.options;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import io.github.bakedlibs.dough.data.persistent.PersistentDataAPI;
import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.api.events.PlayerLanguageChangeEvent;
import io.github.zentrixfun.zfun.core.services.localization.Language;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.utils.ChatUtils;
import io.github.zentrixfun.zfun.utils.ChestMenuUtils;
import io.github.zentrixfun.zfun.utils.HeadTexture;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;

import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu;

class PlayerLanguageOption implements ZentrixFunGuideOption<String> {

    @Override
    public ZentrixFunAddon getAddon() {
        return ZentrixFun.instance();
    }

    @Override
    public NamespacedKey getKey() {
        return ZentrixFun.getLocalization().getKey();
    }

    @Override
    public Optional<ItemStack> getDisplayItem(Player p, ItemStack guide) {
        if (ZentrixFun.getLocalization().isEnabled()) {
            Language language = ZentrixFun.getLocalization().getLanguage(p);
            String languageName = language.isDefault()
                    ? (ZentrixFun.getLocalization().getMessage(p, "languages.default")
                            + ChatColor.DARK_GRAY
                            + " ("
                            + language.getName(p)
                            + ")")
                    : ZentrixFun.getLocalization().getMessage(p, "languages." + language.getId());

            List<String> lore = new ArrayList<>();
            lore.add("");
            lore.add("&e&o" + ZentrixFun.getLocalization().getMessage(p, "guide.work-in-progress"));
            lore.add("");
            lore.addAll(ZentrixFun.getLocalization()
                    .getMessages(
                            p,
                            "guide.languages.description",
                            msg -> msg.replace(
                                    "%contributors%",
                                    String.valueOf(ZentrixFun.getGitHubService()
                                            .getContributors()
                                            .size()))));
            lore.add("");
            lore.add("&7\u21E8 &e" + ZentrixFun.getLocalization().getMessage(p, "guide.languages.change"));

            ItemStack item = ItemStackFactory.create(
                    language.getItem(),
                    "&7"
                            + ZentrixFun.getLocalization().getMessage(p, "guide.languages.selected-language")
                            + " &a"
                            + languageName,
                    lore.toArray(new String[0]));
            return Optional.of(item);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public void onClick(Player p, ItemStack guide) {
        openLanguageSelection(p, guide);
    }

    @Override
    public Optional<String> getSelectedOption(Player p, ItemStack guide) {
        return Optional.of(ZentrixFun.getLocalization().getLanguage(p).getId());
    }

    @Override
    public void setSelectedOption(Player p, ItemStack guide, String value) {
        if (value == null) {
            PersistentDataAPI.remove(p, getKey());
        } else {
            PersistentDataAPI.setString(p, getKey(), value);
        }
    }

    private void openLanguageSelection(Player p, ItemStack guide) {
        ChestMenu menu = new ChestMenu(ZentrixFun.getLocalization().getMessage(p, "guide.title.languages"));

        menu.setEmptySlotsClickable(false);
        menu.addMenuOpeningHandler(SoundEffect.GUIDE_LANGUAGE_OPEN_SOUND::playFor);

        for (int i = 0; i < 9; i++) {
            if (i == 1) {
                menu.addItem(
                        1,
                        ChestMenuUtils.getBackButton(
                                p, "", "&7" + ZentrixFun.getLocalization().getMessage(p, "guide.back.settings")),
                        (pl, slot, item, action) -> {
                            ZentrixFunGuideSettings.openSettings(pl, guide);
                            return false;
                        });
            } else if (i == 7) {
                menu.addItem(
                        7,
                        ItemStackFactory.create(
                                ZentrixFunUtils.getCustomHead(HeadTexture.ADD_NEW_LANGUAGE.getTexture()),
                                ZentrixFun.getLocalization().getMessage(p, "guide.languages.translations.name"),
                                "",
                                "&7\u21E8 &e"
                                        + ZentrixFun.getLocalization()
                                                .getMessage(p, "guide.languages.translations.lore")),
                        (pl, slot, item, action) -> {
                            ChatUtils.sendURL(pl, "https://slimefun-wiki.guizhanss.cn/Translating-Slimefun");
                            pl.closeInventory();
                            return false;
                        });
            } else {
                menu.addItem(i, ChestMenuUtils.getBackground(), ChestMenuUtils.getEmptyClickHandler());
            }
        }

        Language defaultLanguage = ZentrixFun.getLocalization().getDefaultLanguage();
        String defaultLanguageString = ZentrixFun.getLocalization().getMessage(p, "languages.default");

        menu.addItem(
                9,
                ItemStackFactory.create(
                        defaultLanguage.getItem(),
                        ChatColor.GRAY
                                + defaultLanguageString
                                + ChatColor.DARK_GRAY
                                + " ("
                                + defaultLanguage.getName(p)
                                + ")",
                        "",
                        "&7\u21E8 &e" + ZentrixFun.getLocalization().getMessage(p, "guide.languages.select-default")),
                (pl, i, item, action) -> {
                    ZentrixFun.instance()
                            .getServer()
                            .getPluginManager()
                            .callEvent(new PlayerLanguageChangeEvent(
                                    pl, ZentrixFun.getLocalization().getLanguage(pl), defaultLanguage));
                    setSelectedOption(pl, guide, null);

                    ZentrixFun.getLocalization()
                            .sendMessage(
                                    pl, "guide.languages.updated", msg -> msg.replace("%lang%", defaultLanguageString));

                    ZentrixFunGuideSettings.openSettings(pl, guide);
                    return false;
                });

        int slot = 10;

        for (Language language : ZentrixFun.getLocalization().getLanguages()) {
            menu.addItem(
                    slot,
                    ItemStackFactory.create(
                            language.getItem(),
                            ChatColor.GREEN + language.getName(p),
                            "&b" + language.getTranslationProgress() + '%',
                            "",
                            "&7\u21E8 &e" + ZentrixFun.getLocalization().getMessage(p, "guide.languages.select")),
                    (pl, i, item, action) -> {
                        ZentrixFun.instance()
                                .getServer()
                                .getPluginManager()
                                .callEvent(new PlayerLanguageChangeEvent(
                                        pl, ZentrixFun.getLocalization().getLanguage(pl), language));
                        setSelectedOption(pl, guide, language.getId());

                        String name = language.getName(pl);
                        ZentrixFun.getLocalization()
                                .sendMessage(pl, "guide.languages.updated", msg -> msg.replace("%lang%", name));

                        ZentrixFunGuideSettings.openSettings(pl, guide);
                        return false;
                    });

            slot++;
        }

        menu.open(p);
    }
}
