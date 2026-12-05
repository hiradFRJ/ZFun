package io.github.zentrixfun.zfun.implementation.items.androids;

import io.github.zentrixfun.zfun.internal.norain.api.menu.UniversalMenu;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.bakedlibs.dough.protection.Interaction;
import io.github.zentrixfun.zfun.api.events.AndroidFarmEvent;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Bukkit;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;
import org.bukkit.block.data.BlockData;
import org.bukkit.inventory.ItemStack;

public class FarmerAndroid extends ProgrammableAndroid {

    @ParametersAreNonnullByDefault
    public FarmerAndroid(
            ItemGroup itemGroup, int tier, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, tier, item, recipeType, recipe);
    }

    @Override
    public AndroidType getAndroidType() {
        return getTier() == 1 ? AndroidType.FARMER : AndroidType.ADVANCED_FARMER;
    }

    @Override
    protected void farm(Block b, UniversalMenu menu, Block block, boolean isAdvanced) {
        OfflinePlayer owner = Bukkit.getOfflinePlayer(
                UUID.fromString(StorageCacheUtils.getUniversalBlockData(menu.getUuid(), b.getLocation(), "owner")));
        if (!ZentrixFun.getProtectionManager().hasPermission(owner, block, Interaction.BREAK_BLOCK)) {
            return;
        }

        Material blockType = block.getType();
        BlockData data = block.getBlockData();
        ItemStack drop = null;

        if (!block.getWorld().getWorldBorder().isInside(block.getLocation())) {
            return;
        }

        if (data instanceof Ageable ageable && ageable.getAge() >= ageable.getMaximumAge()) {
            drop = getDropFromCrop(blockType);
        }

        AndroidInstance instance = new AndroidInstance(this, b);

        AndroidFarmEvent event = new AndroidFarmEvent(block, instance, isAdvanced, drop);
        Bukkit.getPluginManager().callEvent(event);

        if (!event.isCancelled()) {
            drop = event.getDrop();

            if (drop != null && menu.pushItem(drop, getOutputSlots()) == null) {
                block.getWorld().playEffect(block.getLocation(), Effect.STEP_SOUND, blockType);

                if (data instanceof Ageable ageable) {
                    ageable.setAge(0);
                    block.setBlockData(data);
                }
            }
        }
    }

    private ItemStack getDropFromCrop(Material crop) {
        Random random = ThreadLocalRandom.current();

        return switch (crop) {
            case WHEAT -> new ItemStack(Material.WHEAT, random.nextInt(2) + 1);
            case POTATOES -> new ItemStack(Material.POTATO, random.nextInt(3) + 1);
            case CARROTS -> new ItemStack(Material.CARROT, random.nextInt(3) + 1);
            case BEETROOTS -> new ItemStack(Material.BEETROOT, random.nextInt(3) + 1);
            case COCOA -> new ItemStack(Material.COCOA_BEANS, random.nextInt(3) + 1);
            case NETHER_WART -> new ItemStack(Material.NETHER_WART, random.nextInt(3) + 1);
            case SWEET_BERRY_BUSH -> new ItemStack(Material.SWEET_BERRIES, random.nextInt(3) + 1);
            default -> null;
        };
    }
}
