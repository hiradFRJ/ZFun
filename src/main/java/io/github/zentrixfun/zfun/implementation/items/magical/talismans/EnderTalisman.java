package io.github.zentrixfun.zfun.implementation.items.magical.talismans;

import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.NamespacedKey;
import org.bukkit.block.EnderChest;
import org.bukkit.inventory.ItemStack;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.items.groups.LockedItemGroup;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;

/**
 * An {@link EnderTalisman} is a special version of {@link Talisman}
 * that works while it is in your {@link EnderChest}.
 *
 * @author TheBusyBiscuit
 *
 */
class EnderTalisman extends Talisman {

    private static final LockedItemGroup ENDER_TALISMANS_ITEMGROUP = new LockedItemGroup(new NamespacedKey(ZentrixFun.instance(), "ender_talismans"), ItemStackFactory.create(ZentrixFunItems.ENDER_TALISMAN.item(), "&7Talismans - &aTier II"), 3, Talisman.TALISMANS_ITEMGROUP.getKey());

    @ParametersAreNonnullByDefault
    public EnderTalisman(Talisman parent, ZentrixFunItemStack item) {
        super(ENDER_TALISMANS_ITEMGROUP, item, new ItemStack[] { ZentrixFunItems.ENDER_LUMP_3.item(), null, ZentrixFunItems.ENDER_LUMP_3.item(), null, parent.getItem(), null, ZentrixFunItems.ENDER_LUMP_3.item(), null, ZentrixFunItems.ENDER_LUMP_3.item() }, parent.isConsumable(), parent.isEventCancelled(), parent.getMessageSuffix(), parent.getChance(), parent.getEffects());
    }

    @Override
    void loadEnderTalisman() {
        /*
         * Let's override that, otherwise we would be creating Ender Talismans
         * for every Ender Talisman too.
         */
    }

    @Override
    public void postRegister() {
        /*
         * Let's override that, otherwise we would be creating Ender Talismans
         * for every Ender Talisman too.
         */
    }
}
