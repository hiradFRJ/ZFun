package io.github.zentrixfun.zfun.implementation.items.androids;

import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.bakedlibs.dough.protection.Interaction;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.UUID;
import java.util.function.Predicate;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;

public class ButcherAndroid extends ProgrammableAndroid {

    private static final String METADATA_KEY = "android_killer";

    @ParametersAreNonnullByDefault
    public ButcherAndroid(
            ItemGroup itemGroup, int tier, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, tier, item, recipeType, recipe);
    }

    @Override
    public AndroidType getAndroidType() {
        return AndroidType.FIGHTER;
    }

    @Override
    protected void attack(Block b, BlockFace face, Predicate<LivingEntity> predicate) {
        double damage = getTier() >= 3 ? 20D : 4D * getTier();
        double radius = 4.0 + getTier();

        for (Entity n : b.getWorld()
                .getNearbyEntities(
                        b.getLocation(),
                        radius,
                        radius,
                        radius,
                        n -> n instanceof LivingEntity livingEntity
                                && !(n instanceof ArmorStand)
                                && !(n instanceof Player)
                                && n.isValid()
                                && predicate.test(livingEntity))) {
            // Check if our android is facing this entity.
            boolean willAttack =
                    switch (face) {
                        case NORTH -> n.getLocation().getZ() < b.getZ();
                        case EAST -> n.getLocation().getX() > b.getX();
                        case SOUTH -> n.getLocation().getZ() > b.getZ();
                        case WEST -> n.getLocation().getX() < b.getX();
                        default -> false;
                    };

            if (willAttack) {
                if (n.hasMetadata(METADATA_KEY)) {
                    n.removeMetadata(METADATA_KEY, ZentrixFun.instance());
                }

                OfflinePlayer owner =
                        Bukkit.getOfflinePlayer(UUID.fromString(StorageCacheUtils.getData(b.getLocation(), "owner")));
                if (!ZentrixFun.getProtectionManager().hasPermission(owner, n.getLocation(), Interaction.ATTACK_ENTITY)) {
                    return;
                }

                n.setMetadata(METADATA_KEY, new FixedMetadataValue(ZentrixFun.instance(), new AndroidInstance(this, b)));

                ((LivingEntity) n).damage(damage);
                break;
            }
        }
    }
}
