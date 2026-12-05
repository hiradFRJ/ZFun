package io.github.zentrixfun.zfun.integrations;

import com.gmail.nossr50.events.skills.salvage.McMMOPlayerSalvageCheckEvent;
import com.gmail.nossr50.mcMMO;
import com.gmail.nossr50.util.skills.SkillUtils;
import io.github.zentrixfun.zfun.api.events.AutoDisenchantEvent;
import io.github.zentrixfun.zfun.api.events.BlockPlacerPlaceEvent;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.VanillaItem;
import javax.annotation.Nonnull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

/**
 * This handles all integrations with {@link mcMMO}.
 *
 * @author TheBusyBiscuit
 *
 */
class McMMOIntegration implements Listener {

    private final ZentrixFun plugin;

    McMMOIntegration(@Nonnull ZentrixFun plugin) {
        this.plugin = plugin;
    }

    public void register() {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockPlacerPlace(BlockPlacerPlaceEvent e) {
        // This registers blocks placed by the BlockPlacer as "player-placed"
        try {
            mcMMO.getPlaceStore().setTrue(e.getBlock());
        } catch (Exception | LinkageError x) {
            ZentrixFun.getIntegrations().logError("mcMMO", x);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onItemSalvage(McMMOPlayerSalvageCheckEvent e) {
        // Prevent ZentrixFun items from being salvaged
        if (!isSalvageable(e.getSalvageItem())) {
            e.setCancelled(true);
            ZentrixFun.getLocalization().sendMessage(e.getPlayer(), "anvil.mcmmo-salvaging");
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onAutoDisenchant(AutoDisenchantEvent e) {
        try {
            SkillUtils.removeAbilityBuff(e.getItem());
        } catch (Exception | LinkageError x) {
            ZentrixFun.getIntegrations().logError("mcMMO", x);
        }
    }

    /**
     * This method checks if an {@link ItemStack} can be salvaged or not.
     * We basically don't want players to salvage any {@link ZentrixFunItem} unless
     * it is a {@link VanillaItem}.
     *
     * @param item
     *            The {@link ItemStack} to check
     *
     * @return Whether this item can be safely salvaged
     */
    private boolean isSalvageable(@Nonnull ItemStack item) {
        ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);
        return sfItem == null || sfItem instanceof VanillaItem;
    }
}
