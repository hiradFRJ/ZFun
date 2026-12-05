package io.github.zentrixfun.zfun.implementation.items.weapons;

import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.items.settings.IntRangeSetting;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.EntityKillHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Material;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Piglin;
import org.bukkit.entity.Player;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.WitherSkeleton;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

/**
 * The {@link SwordOfBeheading} is a special kind of sword which allows you to obtain
 * {@link Zombie}, {@link Skeleton}, {@link Creeper} and {@link Piglin} skulls when killing the respective
 * {@link Monster}.
 * Additionally, you can also obtain the head of a {@link Player} by killing them too.
 * This sword also allows you to have a higher chance of getting the skull of a {@link WitherSkeleton} too.
 *
 * All chances are managed by an {@link ItemSetting} and can be configured.
 *
 * @author TheBusyBiscuit
 *
 */
public class SwordOfBeheading extends SimpleZentrixFunItem<EntityKillHandler> {

    private final ItemSetting<Integer> chanceZombie = new IntRangeSetting(this, "chance.ZOMBIE", 0, 40, 100);
    private final ItemSetting<Integer> chanceSkeleton = new IntRangeSetting(this, "chance.SKELETON", 0, 40, 100);
    private final ItemSetting<Integer> chanceWitherSkeleton =
            new IntRangeSetting(this, "chance.WITHER_SKELETON", 0, 25, 100);
    private final ItemSetting<Integer> chanceCreeper = new IntRangeSetting(this, "chance.CREEPER", 0, 40, 100);
    private final ItemSetting<Integer> chancePiglin = new IntRangeSetting(this, "chance.PIGLIN", 0, 40, 100);
    private final ItemSetting<Integer> chancePlayer = new IntRangeSetting(this, "chance.PLAYER", 0, 70, 100);

    @ParametersAreNonnullByDefault
    public SwordOfBeheading(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemSetting(chanceZombie, chanceSkeleton, chanceWitherSkeleton, chanceCreeper, chancePiglin, chancePlayer);
    }

    @Override
    public EntityKillHandler getItemHandler() {
        return (e, entity, killer, item) -> {
            Random random = ThreadLocalRandom.current();

            switch (e.getEntityType()) {
                case ZOMBIE -> {
                    if (random.nextInt(100) < chanceZombie.getValue()) {
                        e.getDrops().add(new ItemStack(Material.ZOMBIE_HEAD));
                    }
                }
                case SKELETON -> {
                    if (random.nextInt(100) < chanceSkeleton.getValue()) {
                        e.getDrops().add(new ItemStack(Material.SKELETON_SKULL));
                    }
                }
                case CREEPER -> {
                    if (random.nextInt(100) < chanceCreeper.getValue()) {
                        e.getDrops().add(new ItemStack(Material.CREEPER_HEAD));
                    }
                }
                case WITHER_SKELETON -> {
                    if (random.nextInt(100) < chanceWitherSkeleton.getValue()) {
                        e.getDrops().add(new ItemStack(Material.WITHER_SKELETON_SKULL));
                    }
                }
                case PIGLIN -> {
                    if (ZentrixFun.getMinecraftVersion().isAtLeast(MinecraftVersion.MINECRAFT_1_20)
                            && random.nextInt(100) < chancePiglin.getValue()) {
                        e.getDrops().add(new ItemStack(Material.PIGLIN_HEAD));
                    }
                }
                case PLAYER -> {
                    if (random.nextInt(100) < chancePlayer.getValue()) {
                        ItemStack skull = new ItemStack(Material.PLAYER_HEAD);

                        ItemMeta meta = skull.getItemMeta();
                        ((SkullMeta) meta).setOwningPlayer((Player) e.getEntity());
                        skull.setItemMeta(meta);

                        e.getDrops().add(skull);
                    }
                }
                default -> {}
            }
        };
    }
}
