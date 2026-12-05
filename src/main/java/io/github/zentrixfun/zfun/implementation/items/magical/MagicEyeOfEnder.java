package io.github.zentrixfun.zfun.implementation.items.magical;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;

/**
 * The {@link MagicEyeOfEnder} allows you to launch an {@link EnderPearl}
 * out of thin air as long as you are wearing Ender Armor.
 *
 * @author TheBusyBiscuit
 *
 */
public class MagicEyeOfEnder extends SimpleZentrixFunItem<ItemUseHandler> {

    @ParametersAreNonnullByDefault
    public MagicEyeOfEnder(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public @Nonnull ItemUseHandler getItemHandler() {
        return e -> {
            e.cancel();

            Player p = e.getPlayer();

            if (hasArmor(p.getInventory())) {
                p.launchProjectile(EnderPearl.class);
                SoundEffect.MAGICAL_EYE_OF_ENDER_USE_SOUND.playFor(p);
            } else {
                // add message to warn player
        ZentrixFun.getLocalization()
            .sendMessage(p, "messages.usage", true, msg -> msg.replace("%usage%", "Wear the full Ender Armor set to launch pearls"));
            }
        };
    }

    private boolean hasArmor(@Nonnull PlayerInventory inv) {
        // @formatter:off
        return ZentrixFunItem.getByItem(inv.getHelmet()) == ZentrixFunItems.ENDER_HELMET.getItem()
                && ZentrixFunItem.getByItem(inv.getChestplate()) == ZentrixFunItems.ENDER_CHESTPLATE.getItem()
                && ZentrixFunItem.getByItem(inv.getLeggings()) == ZentrixFunItems.ENDER_LEGGINGS.getItem()
                && ZentrixFunItem.getByItem(inv.getBoots()) == ZentrixFunItems.ENDER_BOOTS.getItem();
        // @formatter:on
    }
}
