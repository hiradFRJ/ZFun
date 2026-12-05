package io.github.zentrixfun.zfun.implementation.setup;

import io.github.zentrixfun.zfun.api.events.ZentrixFunItemRegistryFinalizedEvent;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.GrindStone;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.MakeshiftSmeltery;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.OreCrusher;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.Smeltery;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.stream.Stream;
import javax.annotation.Nonnull;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.MachineRecipe;
import io.github.zentrixfun.zfun.internal.guizhanss.utils.WikiUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.inventory.ItemStack;

public final class PostSetup {

    private PostSetup() {}

    public static void setupWiki() {
        ZentrixFun.logger().log(Level.INFO, "Loading Wiki pages...");

        WikiUtils.setupJson(ZentrixFun.instance(), (page) -> page.replace("#", "?id="));
    }

    public static void loadItems() {
        Iterator<ZentrixFunItem> iterator =
                ZentrixFun.getRegistry().getEnabledZentrixFunItems().iterator();

        while (iterator.hasNext()) {
            ZentrixFunItem item = iterator.next();

            if (item == null) {
                ZentrixFun.logger().log(Level.WARNING, "Removed bugged Item ('NULL?')");
                iterator.remove();
            } else {
                try {
                    item.load();
                } catch (Exception | LinkageError x) {
                    item.error("Failed to properly load this Item", x);
                }
            }
        }

        Bukkit.getPluginManager().callEvent(new ZentrixFunItemRegistryFinalizedEvent());

        loadOreGrinderRecipes();
        loadSmelteryRecipes();

        CommandSender sender = Bukkit.getConsoleSender();

        int total = ZentrixFun.getRegistry().getEnabledZentrixFunItems().size();
        int zentrixfunOnly = countNonAddonItems();

        sender.sendMessage("");
        sender.sendMessage(ChatColor.GREEN
                + "######################### - ZentrixFun v"
                + ZentrixFun.getVersion()
                + " - #########################");
        sender.sendMessage("");
        sender.sendMessage(ChatColor.GREEN
                + "Successfully loaded "
                + total
                + " items and "
                + ZentrixFun.getRegistry().getResearches().size()
                + " researches");
        if (!ZentrixFun.getInstalledAddons().isEmpty()) {
            sender.sendMessage(ChatColor.GREEN
                + "( "
                + zentrixfunOnly
                + " items from core, "
                + (total - zentrixfunOnly)
                + " items from "
                + ZentrixFun.getInstalledAddons().size()
                + " addons )");
        } else {
            sender.sendMessage(ChatColor.GREEN + "No addons detected.");
        }
        sender.sendMessage("");

        sender.sendMessage("");
        sender.sendMessage(ChatColor.GREEN + " - Source:       https://github.com/womzil/Slimefun4");
        sender.sendMessage(ChatColor.GREEN + " - Bug Reports:  https://github.com/womzil/Slimefun4/issues");

        sender.sendMessage("");

        ZentrixFun.getItemCfg().save();
        ZentrixFun.getResearchCfg().save();
        ZentrixFun.getConfigManager().setAutoLoadingMode(true);
    }

    /**
     * This method counts the amount of {@link ZentrixFunItem ZentrixFunItems} registered
     * by ZentrixFun itself and not by any addons.
     *
     * @return The amount of {@link ZentrixFunItem ZentrixFunItems} added by ZentrixFun itself
     */
    private static int countNonAddonItems() {
        // @formatter:off
        return (int) ZentrixFun.getRegistry().getEnabledZentrixFunItems().stream()
                .filter(item -> item.getAddon() instanceof ZentrixFun)
                .count();
        // @formatter:on
    }

    private static void loadOreGrinderRecipes() {
        List<ItemStack[]> grinderRecipes = new ArrayList<>();

        GrindStone grinder = (GrindStone) ZentrixFunItems.GRIND_STONE.getItem();
        if (grinder != null) {
            ItemStack[] input = null;

            for (ItemStack[] recipe : grinder.getRecipes()) {
                if (input == null) {
                    input = recipe;
                } else {
                    if (input[0] != null && recipe[0] != null) {
                        grinderRecipes.add(new ItemStack[] {input[0], recipe[0]});
                    }

                    input = null;
                }
            }
        }

        OreCrusher crusher = (OreCrusher) ZentrixFunItems.ORE_CRUSHER.getItem();
        if (crusher != null) {
            ItemStack[] input = null;

            for (ItemStack[] recipe : crusher.getRecipes()) {
                if (input == null) {
                    input = recipe;
                } else {
                    if (input[0] != null && recipe[0] != null) {
                        grinderRecipes.add(new ItemStack[] {input[0], recipe[0]});
                    }

                    input = null;
                }
            }
        }

        // Favour 8 Cobblestone -> 1 Sand Recipe over 1 Cobblestone -> 1 Gravel Recipe
        Stream<ItemStack[]> stream = grinderRecipes.stream();

        if (!ZentrixFun.getCfg().getBoolean("options.legacy-ore-grinder")) {
            stream = stream.sorted((a, b) -> Integer.compare(b[0].getAmount(), a[0].getAmount()));
        }

        stream.forEach(recipe -> registerMachineRecipe(
                "ELECTRIC_ORE_GRINDER", 4, new ItemStack[] {recipe[0]}, new ItemStack[] {recipe[1]}));
    }

    private static void loadSmelteryRecipes() {
        Smeltery smeltery = (Smeltery) ZentrixFunItems.SMELTERY.getItem();

        if (smeltery != null && !smeltery.isDisabled()) {
            MakeshiftSmeltery makeshiftSmeltery = ((MakeshiftSmeltery) ZentrixFunItems.MAKESHIFT_SMELTERY.getItem());
            ItemStack[] input = null;

            for (ItemStack[] output : smeltery.getRecipes()) {
                if (input == null) {
                    input = output;
                } else {
                    if (input[0] != null && output[0] != null) {
                        addSmelteryRecipe(input, output, makeshiftSmeltery);
                    }

                    input = null;
                }
            }

            for (ZentrixFunItem item : ZentrixFun.getRegistry().getEnabledZentrixFunItems()) {
                if (item instanceof AContainer machine) {
                    if (machine.getMachineIdentifier().equals("ELECTRIC_SMELTERY")) {
                        List<MachineRecipe> recipes = machine.getMachineRecipes();
                        Collections.sort(
                                recipes,
                                Comparator.comparingInt(recipe -> recipe == null ? 0 : -recipe.getInput().length));
                    }
                }
            }
        }
    }

    private static void addSmelteryRecipe(ItemStack[] input, ItemStack[] output, MakeshiftSmeltery makeshiftSmeltery) {
        List<ItemStack> ingredients = new ArrayList<>();

        // Filter out 'null' items
        for (ItemStack item : input) {
            if (item != null) {
                ingredients.add(item);
            }
        }

        // We want to redirect Dust to Ingot Recipes
        if (ingredients.size() == 1 && isDust(ingredients.get(0))) {
            makeshiftSmeltery.addRecipe(new ItemStack[] {ingredients.get(0)}, output[0]);

            registerMachineRecipe(
                    "ELECTRIC_INGOT_FACTORY", 8, new ItemStack[] {ingredients.get(0)}, new ItemStack[] {output[0]});
            registerMachineRecipe(
                    "ELECTRIC_INGOT_PULVERIZER", 3, new ItemStack[] {output[0]}, new ItemStack[] {ingredients.get(0)});
        } else {
            registerMachineRecipe(
                    "ELECTRIC_SMELTERY", 12, ingredients.toArray(new ItemStack[0]), new ItemStack[] {output[0]});
        }
    }

    private static boolean isDust(@Nonnull ItemStack item) {
        ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);
        return sfItem != null && sfItem.getId().endsWith("_DUST");
    }

    private static void registerMachineRecipe(String machine, int seconds, ItemStack[] input, ItemStack[] output) {
        for (ZentrixFunItem item : ZentrixFun.getRegistry().getEnabledZentrixFunItems()) {
            if (item instanceof AContainer container
                    && container.getMachineIdentifier().equals(machine)) {
                container.registerRecipe(seconds, input, output);
            }
        }
    }
}
