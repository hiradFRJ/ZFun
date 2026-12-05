package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.bakedlibs.dough.protection.Interaction;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenuPreset;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.DirtyChestMenu;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.item_transport.ItemTransportFlow;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class HeatedPressureChamber extends AContainer {

    @ParametersAreNonnullByDefault
    public HeatedPressureChamber(
            ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        new BlockMenuPreset(getId(), getItemName()) {

            @Override
            public void init() {
                constructMenu(this);
            }

            @Override
            public boolean canOpen(Block b, Player p) {
                return p.hasPermission("zentrixfun.inventory.bypass")
                        || ZentrixFun.getProtectionManager()
                                .hasPermission(p, b.getLocation(), Interaction.INTERACT_BLOCK);
            }

            @Override
            public int[] getSlotsAccessedByItemTransport(ItemTransportFlow flow) {
                return new int[0];
            }

            @Override
            public int[] getSlotsAccessedByItemTransport(DirtyChestMenu menu, ItemTransportFlow flow, ItemStack item) {
                if (flow == ItemTransportFlow.WITHDRAW) {
                    return getOutputSlots();
                }

                List<Integer> slots = new ArrayList<>();

                for (int slot : getInputSlots()) {
                    if (ZentrixFunUtils.isItemSimilar(menu.getItemInSlot(slot), item, true)) {
                        slots.add(slot);
                    }
                }

                if (slots.isEmpty()) {
                    return getInputSlots();
                } else {
                    Collections.sort(slots, compareSlots(menu));
                    int[] array = new int[slots.size()];

                    for (int i = 0; i < slots.size(); i++) {
                        array[i] = slots.get(i);
                    }

                    return array;
                }
            }
        };
    }

    private Comparator<Integer> compareSlots(DirtyChestMenu menu) {
        return Comparator.comparingInt(slot -> menu.getItemInSlot(slot).getAmount());
    }

    @Override
    protected void registerDefaultRecipes() {
        registerRecipe(45, new ItemStack[] {ZentrixFunItems.OIL_BUCKET}, new ItemStack[] {
            ItemStackFactory.create(ZentrixFunItems.PLASTIC_SHEET, 8)
        });
        registerRecipe(30, new ItemStack[] {ZentrixFunItems.GOLD_24K, ZentrixFunItems.URANIUM}, new ItemStack[] {
            ZentrixFunItems.BLISTERING_INGOT
        });
        registerRecipe(30, new ItemStack[] {ZentrixFunItems.BLISTERING_INGOT, ZentrixFunItems.CARBONADO}, new ItemStack[] {
            ZentrixFunItems.BLISTERING_INGOT_2
        });
        registerRecipe(
                60,
                new ItemStack[] {ZentrixFunItems.BLISTERING_INGOT_2, new ItemStack(Material.NETHER_STAR)},
                new ItemStack[] {ZentrixFunItems.BLISTERING_INGOT_3});
        registerRecipe(90, new ItemStack[] {ZentrixFunItems.PLUTONIUM, ZentrixFunItems.URANIUM}, new ItemStack[] {
            ZentrixFunItems.BOOSTED_URANIUM
        });
        registerRecipe(60, new ItemStack[] {ZentrixFunItems.NETHER_ICE, ZentrixFunItems.PLUTONIUM}, new ItemStack[] {
            ItemStackFactory.create(ZentrixFunItems.ENRICHED_NETHER_ICE, 4)
        });
        registerRecipe(45, new ItemStack[] {ZentrixFunItems.ENRICHED_NETHER_ICE}, new ItemStack[] {
            ItemStackFactory.create(ZentrixFunItems.NETHER_ICE_COOLANT_CELL, 8)
        });
        registerRecipe(8, new ItemStack[] {ZentrixFunItems.MAGNESIUM_DUST, ZentrixFunItems.SALT}, new ItemStack[] {
            ZentrixFunItems.MAGNESIUM_SALT
        });
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.FLINT_AND_STEEL);
    }

    @Override
    public String getMachineIdentifier() {
        return "HEATED_PRESSURE_CHAMBER";
    }
}
