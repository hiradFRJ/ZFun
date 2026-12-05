package io.github.zentrixfun.zfun.implementation.items.tools;

import io.github.zentrixfun.zfun.internal.norain.utils.InventoryUtil;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link PortableDustbin} is one of the oldest items in ZentrixFun.
 * It simply opens an empty {@link Inventory} in which you can dump any
 * unwanted {@link ItemStack}. When closing the {@link Inventory}, all items
 * will be voided.
 *
 * @author TheBusyBiscuit
 */
public class PortableDustbin extends SimpleZentrixFunItem<ItemUseHandler> implements NotPlaceable {

    @ParametersAreNonnullByDefault
    public PortableDustbin(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public @Nonnull ItemUseHandler getItemHandler() {
        return e -> {
            e.cancel();

            Player p = e.getPlayer();
            var dustbin = Bukkit.createInventory(null, 9 * 3, ChatColor.DARK_RED + "Portable Dustbin");
            InventoryUtil.openInventory(p, dustbin);
            SoundEffect.PORTABLE_DUSTBIN_OPEN_SOUND.playFor(p);
        };
    }
}
