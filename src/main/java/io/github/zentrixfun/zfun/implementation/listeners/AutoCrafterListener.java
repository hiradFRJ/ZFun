package io.github.zentrixfun.zfun.implementation.listeners;

import io.github.zentrixfun.zfun.api.events.PlayerRightClickEvent;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.autocrafters.AbstractAutoCrafter;
import io.github.zentrixfun.zfun.implementation.items.autocrafters.EnhancedAutoCrafter;
import io.github.zentrixfun.zfun.implementation.items.autocrafters.VanillaAutoCrafter;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.Multimeter;
import java.util.Optional;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.GameRule;
import org.bukkit.Keyed;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.Event.Result;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;

/**
 * This {@link Listener} is responsible for providing interactions to the auto crafters.
 * See Issue #2896 with the {@link EnhancedAutoCrafter}, any {@link ZentrixFunItem} which
 * overrides the right click functonality would be ignored.
 * This {@link Listener} resolves that issue.
 *
 * @author TheBusyBiscuit
 * @author LilBC
 *
 * @see VanillaAutoCrafter
 * @see EnhancedAutoCrafter
 */
public class AutoCrafterListener implements Listener {

    @ParametersAreNonnullByDefault
    public AutoCrafterListener(ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onInteract(PlayerRightClickEvent e) {
        Optional<Block> clickedBlock = e.getClickedBlock();

        // We want to make sure we used the main hand, the interaction was not cancelled and a Block was
        // clicked.
        if (e.getHand() == EquipmentSlot.HAND && e.useBlock() != Result.DENY && clickedBlock.isPresent()) {
            Optional<ZentrixFunItem> zentrixfunBlock = e.getZentrixFunBlock();

            // Check if the clicked Block is a ZentrixFun block.
            if (!zentrixfunBlock.isPresent()) {
                return;
            }

            ZentrixFunItem block = zentrixfunBlock.get();

            // Fixes #2957
            if (block instanceof AbstractAutoCrafter crafter && crafter.canUse(e.getPlayer(), true)) {
                Optional<ZentrixFunItem> zentrixfunItem = e.getZentrixFunItem();

                if (!e.getPlayer().isSneaking()
                        && zentrixfunItem.isPresent()
                        && zentrixfunItem.get() instanceof Multimeter) {
                    // Allow Multimeters to pass through and do their job
                    return;
                }

                // Prevent blocks from being placed, food from being eaten, etc...
                e.cancel();

                // Check for the "doLimitedCrafting" gamerule when using a Vanilla Auto-Crafter
                if (block instanceof VanillaAutoCrafter) {
                    boolean doLimitedCrafting = e.getPlayer().getWorld().getGameRuleValue(GameRule.DO_LIMITED_CRAFTING);

                    // Check if the recipe of the item is disabled.
                    if (doLimitedCrafting && !hasUnlockedRecipe(e.getPlayer(), e.getItem())) {
                        ZentrixFun.getLocalization()
                                .sendMessage(e.getPlayer(), "messages.auto-crafting.recipe-unavailable");
                        return;
                    }
                }

                // Fixes 2896 - Forward the interaction before items get handled.
                try {
                    crafter.onRightClick(clickedBlock.get(), e.getPlayer());
                } catch (Exception | LinkageError x) {
                    crafter.error("Something went wrong while right-clicking an Auto-Crafter", x);
                }
            }
        }
    }

    @ParametersAreNonnullByDefault
    private boolean hasUnlockedRecipe(Player p, ItemStack item) {
        for (Recipe recipe : ZentrixFun.getMinecraftRecipeService().getRecipesFor(item)) {
            if (recipe instanceof Keyed keyed && !p.hasDiscoveredRecipe(keyed.getKey())) {
                return false;
            }
        }

        return true;
    }
}
