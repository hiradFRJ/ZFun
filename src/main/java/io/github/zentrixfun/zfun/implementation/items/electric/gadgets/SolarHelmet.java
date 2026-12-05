package io.github.zentrixfun.zfun.implementation.items.electric.gadgets;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemSetting;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.items.settings.DoubleRangeSetting;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.Rechargeable;
import io.github.zentrixfun.zfun.implementation.tasks.armor.SolarHelmetTask;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

/**
 * The {@link SolarHelmet} can be worn by {@link Player}.
 * As long as that {@link Player} has contact with sunlight, the helmet will charge any
 * {@link Rechargeable} {@link ZentrixFunItem} that this {@link Player} is currently wearing
 * or holding.
 *
 * @author TheBusyBiscuit
 *
 * @see SolarHelmetTask
 * @see Rechargeable
 *
 */
public class SolarHelmet extends ZentrixFunItem {

    private final ItemSetting<Double> charge;

    @ParametersAreNonnullByDefault
    public SolarHelmet(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            double defaultChargingLevel) {
        super(itemGroup, item, recipeType, recipe);

        if (defaultChargingLevel <= 0) {
            throw new IllegalArgumentException("A Solar Helmet must have a positive charging level!");
        }

        charge = new DoubleRangeSetting(this, "charge-amount", 0.01, defaultChargingLevel, Double.MAX_VALUE);
        addItemSetting(charge);
    }

    /**
     * This method recharges the equipment of the given {@link Player} by the configured
     * factor of this {@link SolarHelmet}.
     *
     * @param p
     *            The {@link Player} wearing this {@link SolarHelmet}
     */
    public void rechargeItems(@Nonnull Player p) {
        PlayerInventory inv = p.getInventory();

        // No need to charge the helmet since that slot is occupied by the Solar Helmet
        recharge(inv.getChestplate());
        recharge(inv.getLeggings());
        recharge(inv.getBoots());

        recharge(inv.getItemInMainHand());
        recharge(inv.getItemInOffHand());
    }

    private void recharge(@Nullable ItemStack item) {
        ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);

        if (sfItem instanceof Rechargeable rechargeable) {
            rechargeable.addItemCharge(item, charge.getValue().floatValue());
        }
    }
}
