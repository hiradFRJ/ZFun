package io.github.zentrixfun.zfun.implementation.listeners;

import java.util.EnumSet;
import java.util.Set;
import java.util.logging.Level;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Skull;
import org.bukkit.block.data.Directional;
import org.bukkit.block.data.Rotatable;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;

import io.github.bakedlibs.dough.common.ChatColors;

import io.github.zentrixfun.zfun.internal.norain.utils.TaskUtil;
import io.github.zentrixfun.zfun.internal.xzavier.storage.callback.IAsyncReadCallback;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.AZentrixFunDataContainer;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.LocationUtils;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.EnergyNetComponent;
import io.github.zentrixfun.zfun.core.attributes.EnergyNetProvider;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.core.networks.energy.EnergyNet;
import io.github.zentrixfun.zfun.implementation.items.electric.EnergyRegulator;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.utils.HeadTexture;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import io.github.zentrixfun.zfun.utils.tags.ZentrixFunTag;
import io.github.zentrixfun.zfun.utils.Utils;

/**
 * This {@link Listener} is responsible for handling our debugging tool, the debug fish.
 * This is where the functionality of this item is implemented.
 *
 * @author TheBusyBiscuit
 *
 */
public class DebugFishListener implements Listener {

    private final String greenCheckmark;
    private final String redCross;

    public DebugFishListener(@Nonnull ZentrixFun plugin) {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);

        greenCheckmark = "&2\u2714";
        redCross = "&4\u2718";
    }

    @EventHandler
    public void onDebug(PlayerInteractEvent e) {
        if (e.getAction() == Action.PHYSICAL || e.getHand() != EquipmentSlot.HAND) {
            return;
        }

        Player p = e.getPlayer();

        if (ZentrixFunUtils.isItemSimilar(e.getItem(), ZentrixFunItems.DEBUG_FISH.item(), true, false)) {
            e.setCancelled(true);

            if (p.hasPermission("zentrixfun.debugging")) {
                if (e.getAction() == Action.LEFT_CLICK_BLOCK) {
                    onLeftClick(p, e.getClickedBlock(), e);
                } else if (e.getAction() == Action.RIGHT_CLICK_BLOCK) {
                    onRightClick(p, e.getClickedBlock(), e.getBlockFace());
                }
            } else {
                ZentrixFun.getLocalization().sendMessage(p, "messages.no-permission", true);
            }
        }
    }

    @ParametersAreNonnullByDefault
    private void onLeftClick(Player p, Block b, PlayerInteractEvent e) {
        if (p.isSneaking()) {
            var controller = ZentrixFun.getDatabaseManager().getBlockDataController();
            var loc = b.getLocation();
            if (controller.getBlockDataFromCache(loc) != null) {
                controller.removeBlock(loc);
            }
        } else {
            e.setCancelled(false);
        }
    }

    @ParametersAreNonnullByDefault
    private void onRightClick(Player p, Block b, BlockFace face) {
        if (p.isSneaking()) {
            // Fixes #2655 - Delaying the placement to prevent a new event from being fired
            ZentrixFun.runSync(
                    () -> {
                        Block block = b.getRelative(face);
                        block.setType(Material.PLAYER_HEAD);

                Utils.applyHeadHashToBlock(block, HeadTexture.MISSING_TEXTURE.getTextureHash(), HeadTexture.MISSING_TEXTURE.getUniqueId());
                        SoundEffect.DEBUG_FISH_CLICK_SOUND.playFor(p);
                    },
                    2L);
            return;
        }

        if (StorageCacheUtils.hasZentrixFunBlock(b.getLocation())) {
            var data = StorageCacheUtils.getDataContainer(b.getLocation());

            try {
                if (data == null) {
                    TaskUtil.runSyncMethod(() -> ZentrixFun.getBlockDataService()
                            .getUniversalDataUUID(b)
                            .ifPresentOrElse(
                                    (uuid) -> {
                    p.sendMessage(ChatColors.color(
                        "&cDetected a corrupted universal data item. UUID: " + uuid + ". Please check whether the corresponding record exists in the database!"));
                                        sendVanillaInfo(p, b);
                                    },
                                    () -> sendVanillaInfo(p, b)));

                    return;
                }

                if (data.isDataLoaded()) {
                    sendInfo(p, b, data);
                } else {
                    if (data instanceof ZentrixFunBlockData blockData) {
                        ZentrixFun.getDatabaseManager()
                                .getBlockDataController()
                                .loadBlockDataAsync(blockData, new IAsyncReadCallback<>() {
                                    @Override
                                    public boolean runOnMainThread() {
                                        return true;
                                    }

                                    @Override
                                    public void onResult(ZentrixFunBlockData result) {
                                        sendInfo(p, b, result);
                                    }
                                });
                    } else {
                        ZentrixFunUniversalData universalData = (ZentrixFunUniversalData) data;
                        ZentrixFun.getDatabaseManager()
                                .getBlockDataController()
                                .loadUniversalDataAsync(universalData, new IAsyncReadCallback<>() {
                                    @Override
                                    public boolean runOnMainThread() {
                                        return true;
                                    }

                                    @Override
                                    public void onResult(ZentrixFunUniversalData result) {
                                        sendInfo(p, b, result);
                                    }
                                });
                    }
                }
            } catch (Exception x) {
                ZentrixFun.logger().log(Level.SEVERE, "An Exception occurred while using a Debug-Fish", x);
            }
        } else {
            sendVanillaInfo(p, b);
        }
    }

    private void sendVanillaInfo(Player p, Block b) {
        // Read applicable ZentrixFun tags
        Set<ZentrixFunTag> tags = EnumSet.noneOf(ZentrixFunTag.class);

        for (ZentrixFunTag tag : ZentrixFunTag.values()) {
            if (tag.isTagged(b.getType())) {
                tags.add(tag);
            }
        }

        if (!tags.isEmpty()) {
            p.sendMessage(" ");
            p.sendMessage(
                    ChatColors.color("&dZentrixFun tags for: &e") + b.getType().name());

            for (ZentrixFunTag tag : tags) {
                p.sendMessage(ChatColors.color("&d* &e") + tag.name());
            }

            p.sendMessage(" ");
        }
    }

    @ParametersAreNonnullByDefault
    private void sendInfo(Player p, Block b, AZentrixFunDataContainer data) {
        ZentrixFunItem item = ZentrixFunItem.getById(data.getSfId());

        p.sendMessage(" ");
        p.sendMessage(
                ChatColors.color("&d" + b.getType() + " &e@ X: " + b.getX() + " Y: " + b.getY() + " Z: " + b.getZ()));
        p.sendMessage(ChatColors.color("&dId: " + "&e" + item.getId()));
        p.sendMessage(ChatColors.color("&dPlugin: " + "&e" + item.getAddon().getName()));

        if (b.getState() instanceof Skull) {
            p.sendMessage(ChatColors.color("&dSkull: " + greenCheckmark));

            // Check if the skull is a wall skull, and if so use Directional instead of Rotatable.
            if (b.getType() == Material.PLAYER_WALL_HEAD) {
                p.sendMessage(ChatColors.color("  &dFacing: &e" + ((Directional) b.getBlockData()).getFacing()));
            } else {
                p.sendMessage(ChatColors.color("  &dRotation: &e" + ((Rotatable) b.getBlockData()).getRotation()));
            }
        }

        if ((data instanceof ZentrixFunBlockData bd && bd.getBlockMenu() != null)
                || (data instanceof ZentrixFunUniversalData ud && ud.getMenu() != null)) {
            p.sendMessage(ChatColors.color("&dInventory: " + greenCheckmark));
        } else {
            p.sendMessage(ChatColors.color("&dInventory: " + redCross));
        }

        if (data instanceof ZentrixFunUniversalData universalData) {
            p.sendMessage(ChatColors.color("&dUniversal Item: " + greenCheckmark));
            p.sendMessage(ChatColors.color("    &dUUID: " + universalData.getUUID()));
            p.sendMessage(ChatColors.color("    &dTrait: " + universalData.getTraits()));
        }

        if (item.isTicking()) {
            p.sendMessage(ChatColors.color("&dTicker: " + greenCheckmark));
            p.sendMessage(ChatColors.color(
                    "  &dAsync: &e" + (item.getBlockTicker().isSynchronized() ? redCross : greenCheckmark)));
        } else if (item instanceof EnergyNetProvider) {
            p.sendMessage(ChatColors.color("&dTicker: &3Indirect (Generator)"));
        } else {
            p.sendMessage(ChatColors.color("&dTicker: " + redCross));
        }

        ZentrixFun.getTickerTask().getTickLocations(p.getLocation().getChunk()).stream()
                .filter(l -> l.getLocation().equals(b.getLocation()))
                .findFirst()
                .ifPresent(tickLoc -> p.sendMessage(ChatColors.color(
                        "&dIn Ticker Queue " + (tickLoc.isUniversal() ? "(Universal)" : "") + ": " + greenCheckmark)));

        if (ZentrixFun.getProfiler().hasTimings(b)) {
            p.sendMessage(
                    ChatColors.color("  &dTimings: &e" + ZentrixFun.getProfiler().getTime(b)));
            p.sendMessage(ChatColors.color(
                    "  &dTotal Timings: &e" + ZentrixFun.getProfiler().getTime(item)));
            p.sendMessage(ChatColors.color(
                    "  &dChunk Timings: &e" + ZentrixFun.getProfiler().getTime(b.getChunk())));
        }

        if (item instanceof EnergyRegulator) {
            p.sendMessage(ChatColors.color("&dEnergy Regulator"));
            EnergyNet network = EnergyNet.getNetworkFromLocationOrCreate(b.getLocation());
            p.sendMessage(ChatColors.color("&dNetwork range: " + network.getRange()));
            p.sendMessage(ChatColors.color("&dNetwork components:"));
            p.sendMessage(ChatColors.color("  &d- Network capacitors:"));
            network.getCapacitors()
                    .forEach((loc, component) -> p.sendMessage(
                            ChatColors.color("&d " + component.getId() + " - " + LocationUtils.locationToString(loc))));
            p.sendMessage(ChatColors.color("  &d- Network consumers:"));
            network.getConsumers()
                    .forEach((loc, component) -> p.sendMessage(
                            ChatColors.color("&d " + component.getId() + " - " + LocationUtils.locationToString(loc))));
            p.sendMessage(ChatColors.color("  &d- Network generators:"));
            network.getGenerators()
                    .forEach((loc, component) -> p.sendMessage(
                            ChatColors.color("&d " + component.getId() + " - " + LocationUtils.locationToString(loc))));
        }

        if (item instanceof EnergyNetComponent component) {
            p.sendMessage(ChatColors.color("&dEnergyNet Component"));
            p.sendMessage(ChatColors.color("  &dType: &e" + component.getEnergyComponentType()));

            if (component.isChargeable()) {
                p.sendMessage(ChatColors.color("  &dChargeable: " + greenCheckmark));
                p.sendMessage(ChatColors.color("  &dEnergy: &e" + component.getChargeLong(b.getLocation()) + " / "
                        + component.getCapacityLong()));
            } else {
                p.sendMessage(ChatColors.color("&dChargeable: " + redCross));
            }
        }

        data.getAllData().forEach((k, v) -> p.sendMessage(ChatColors.color("&6" + k + ": " + v)));
        p.sendMessage(" ");
    }
}
