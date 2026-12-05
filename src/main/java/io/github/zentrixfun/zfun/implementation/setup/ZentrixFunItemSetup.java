package io.github.zentrixfun.zfun.implementation.setup;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import io.github.zentrixfun.zfun.internal.xzavier.autocrafter.CrafterSmartPort;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.Radioactivity;
import io.github.zentrixfun.zfun.core.handlers.RainbowTickHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.EnchantedItem;
import io.github.zentrixfun.zfun.implementation.items.HiddenItem;
import io.github.zentrixfun.zfun.implementation.items.RadioactiveItem;
import io.github.zentrixfun.zfun.implementation.items.VanillaItem;
import io.github.zentrixfun.zfun.implementation.items.altar.AncientAltar;
import io.github.zentrixfun.zfun.implementation.items.altar.AncientPedestal;
import io.github.zentrixfun.zfun.implementation.items.androids.AndroidInterface;
import io.github.zentrixfun.zfun.implementation.items.androids.ButcherAndroid;
import io.github.zentrixfun.zfun.implementation.items.androids.FarmerAndroid;
import io.github.zentrixfun.zfun.implementation.items.androids.FishermanAndroid;
import io.github.zentrixfun.zfun.implementation.items.androids.MinerAndroid;
import io.github.zentrixfun.zfun.implementation.items.androids.ProgrammableAndroid;
import io.github.zentrixfun.zfun.implementation.items.androids.WoodcutterAndroid;
import io.github.zentrixfun.zfun.implementation.items.armor.ElytraCap;
import io.github.zentrixfun.zfun.implementation.items.armor.EnderBoots;
import io.github.zentrixfun.zfun.implementation.items.armor.FarmerShoes;
import io.github.zentrixfun.zfun.implementation.items.armor.HazmatArmorPiece;
import io.github.zentrixfun.zfun.implementation.items.armor.LongFallBoots;
import io.github.zentrixfun.zfun.implementation.items.armor.Parachute;
import io.github.zentrixfun.zfun.implementation.items.armor.RainbowArmorPiece;
import io.github.zentrixfun.zfun.implementation.items.armor.ZentrixFunArmorPiece;
import io.github.zentrixfun.zfun.implementation.items.armor.StomperBoots;
import io.github.zentrixfun.zfun.implementation.items.autocrafters.ArmorAutoCrafter;
import io.github.zentrixfun.zfun.implementation.items.autocrafters.EnhancedAutoCrafter;
import io.github.zentrixfun.zfun.implementation.items.autocrafters.VanillaAutoCrafter;
import io.github.zentrixfun.zfun.implementation.items.backpacks.Cooler;
import io.github.zentrixfun.zfun.implementation.items.backpacks.EnderBackpack;
import io.github.zentrixfun.zfun.implementation.items.backpacks.RestoredBackpack;
import io.github.zentrixfun.zfun.implementation.items.backpacks.ZentrixFunBackpack;
import io.github.zentrixfun.zfun.implementation.items.backpacks.SoulboundBackpack;
import io.github.zentrixfun.zfun.implementation.items.blocks.BlockPlacer;
import io.github.zentrixfun.zfun.implementation.items.blocks.BrokenSpawner;
import io.github.zentrixfun.zfun.implementation.items.blocks.Composter;
import io.github.zentrixfun.zfun.implementation.items.blocks.Crucible;
import io.github.zentrixfun.zfun.implementation.items.blocks.EnhancedFurnace;
import io.github.zentrixfun.zfun.implementation.items.blocks.HardenedGlass;
import io.github.zentrixfun.zfun.implementation.items.blocks.HologramProjector;
import io.github.zentrixfun.zfun.implementation.items.blocks.IgnitionChamber;
import io.github.zentrixfun.zfun.implementation.items.blocks.OutputChest;
import io.github.zentrixfun.zfun.implementation.items.blocks.RainbowBlock;
import io.github.zentrixfun.zfun.implementation.items.blocks.RepairedSpawner;
import io.github.zentrixfun.zfun.implementation.items.blocks.UnplaceableBlock;
import io.github.zentrixfun.zfun.implementation.items.blocks.WitherProofBlock;
import io.github.zentrixfun.zfun.implementation.items.cargo.AdvancedCargoOutputNode;
import io.github.zentrixfun.zfun.implementation.items.cargo.CargoConnectorNode;
import io.github.zentrixfun.zfun.implementation.items.cargo.CargoInputNode;
import io.github.zentrixfun.zfun.implementation.items.cargo.CargoManager;
import io.github.zentrixfun.zfun.implementation.items.cargo.CargoOutputNode;
import io.github.zentrixfun.zfun.implementation.items.cargo.ReactorAccessPort;
import io.github.zentrixfun.zfun.implementation.items.cargo.TrashCan;
import io.github.zentrixfun.zfun.implementation.items.electric.Capacitor;
import io.github.zentrixfun.zfun.implementation.items.electric.EnergyConnector;
import io.github.zentrixfun.zfun.implementation.items.electric.EnergyRegulator;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.JetBoots;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.Jetpack;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.MultiTool;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.Multimeter;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.SolarHelmet;
import io.github.zentrixfun.zfun.implementation.items.electric.generators.BioGenerator;
import io.github.zentrixfun.zfun.implementation.items.electric.generators.CoalGenerator;
import io.github.zentrixfun.zfun.implementation.items.electric.generators.CombustionGenerator;
import io.github.zentrixfun.zfun.implementation.items.electric.generators.LavaGenerator;
import io.github.zentrixfun.zfun.implementation.items.electric.generators.MagnesiumGenerator;
import io.github.zentrixfun.zfun.implementation.items.electric.generators.SolarGenerator;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.AutoAnvil;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.AutoBrewer;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.AutoDrier;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.CarbonPress;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ChargingBench;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectricDustWasher;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectricFurnace;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectricGoldPan;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectricIngotFactory;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectricIngotPulverizer;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectricOreGrinder;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectricPress;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectricSmeltery;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.ElectrifiedCrucible;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.FluidPump;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.FoodComposter;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.FoodFabricator;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.Freezer;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.HeatedPressureChamber;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.Refinery;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.accelerators.AnimalGrowthAccelerator;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.accelerators.CropGrowthAccelerator;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.accelerators.TreeGrowthAccelerator;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.enchanting.AutoDisenchanter;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.enchanting.AutoEnchanter;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.enchanting.BookBinder;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.entities.AutoBreeder;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.entities.ExpCollector;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.entities.IronGolemAssembler;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.entities.ProduceCollector;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.entities.WitherAssembler;
import io.github.zentrixfun.zfun.implementation.items.electric.reactors.NetherStarReactor;
import io.github.zentrixfun.zfun.implementation.items.electric.reactors.NuclearReactor;
import io.github.zentrixfun.zfun.implementation.items.elevator.ElevatorPlate;
import io.github.zentrixfun.zfun.implementation.items.food.BirthdayCake;
import io.github.zentrixfun.zfun.implementation.items.food.DietCookie;
import io.github.zentrixfun.zfun.implementation.items.food.FortuneCookie;
import io.github.zentrixfun.zfun.implementation.items.food.HeavyCream;
import io.github.zentrixfun.zfun.implementation.items.food.Juice;
import io.github.zentrixfun.zfun.implementation.items.food.MagicSugar;
import io.github.zentrixfun.zfun.implementation.items.food.MeatJerky;
import io.github.zentrixfun.zfun.implementation.items.food.MonsterJerky;
import io.github.zentrixfun.zfun.implementation.items.geo.GEOMiner;
import io.github.zentrixfun.zfun.implementation.items.geo.GEOScanner;
import io.github.zentrixfun.zfun.implementation.items.geo.OilPump;
import io.github.zentrixfun.zfun.implementation.items.geo.PortableGEOScanner;
import io.github.zentrixfun.zfun.implementation.items.gps.GPSControlPanel;
import io.github.zentrixfun.zfun.implementation.items.gps.GPSMarkerTool;
import io.github.zentrixfun.zfun.implementation.items.gps.GPSTransmitter;
import io.github.zentrixfun.zfun.implementation.items.magical.BeeWings;
import io.github.zentrixfun.zfun.implementation.items.magical.InfernalBonemeal;
import io.github.zentrixfun.zfun.implementation.items.magical.InfusedHopper;
import io.github.zentrixfun.zfun.implementation.items.magical.InfusedMagnet;
import io.github.zentrixfun.zfun.implementation.items.magical.KnowledgeFlask;
import io.github.zentrixfun.zfun.implementation.items.magical.KnowledgeTome;
import io.github.zentrixfun.zfun.implementation.items.magical.MagicEyeOfEnder;
import io.github.zentrixfun.zfun.implementation.items.magical.MagicalZombiePills;
import io.github.zentrixfun.zfun.implementation.items.magical.SoulboundItem;
import io.github.zentrixfun.zfun.implementation.items.magical.TelepositionScroll;
import io.github.zentrixfun.zfun.implementation.items.magical.runes.ElementalRune;
import io.github.zentrixfun.zfun.implementation.items.magical.runes.EnchantmentRune;
import io.github.zentrixfun.zfun.implementation.items.magical.runes.SoulboundRune;
import io.github.zentrixfun.zfun.implementation.items.magical.runes.VillagerRune;
import io.github.zentrixfun.zfun.implementation.items.magical.staves.StormStaff;
import io.github.zentrixfun.zfun.implementation.items.magical.staves.WaterStaff;
import io.github.zentrixfun.zfun.implementation.items.magical.staves.WindStaff;
import io.github.zentrixfun.zfun.implementation.items.magical.talismans.MagicianTalisman;
import io.github.zentrixfun.zfun.implementation.items.magical.talismans.Talisman;
import io.github.zentrixfun.zfun.implementation.items.medical.Bandage;
import io.github.zentrixfun.zfun.implementation.items.medical.Medicine;
import io.github.zentrixfun.zfun.implementation.items.medical.Splint;
import io.github.zentrixfun.zfun.implementation.items.medical.Vitamins;
import io.github.zentrixfun.zfun.implementation.items.misc.AlloyIngot;
import io.github.zentrixfun.zfun.implementation.items.misc.BasicCircuitBoard;
import io.github.zentrixfun.zfun.implementation.items.misc.CoolantCell;
import io.github.zentrixfun.zfun.implementation.items.misc.GoldIngot;
import io.github.zentrixfun.zfun.implementation.items.misc.OrganicFertilizer;
import io.github.zentrixfun.zfun.implementation.items.misc.OrganicFood;
import io.github.zentrixfun.zfun.implementation.items.misc.SteelThruster;
import io.github.zentrixfun.zfun.implementation.items.misc.StrangeNetherGoo;
import io.github.zentrixfun.zfun.implementation.items.misc.SyntheticEmerald;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.ArmorForge;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.AutomatedPanningMachine;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.Compressor;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.EnhancedCraftingTable;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.GrindStone;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.Juicer;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.MagicWorkbench;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.MakeshiftSmeltery;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.OreCrusher;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.OreWasher;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.PressureChamber;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.Smeltery;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.TableSaw;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.miner.AdvancedIndustrialMiner;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.miner.IndustrialMiner;
import io.github.zentrixfun.zfun.implementation.items.seasonal.ChristmasPresent;
import io.github.zentrixfun.zfun.implementation.items.seasonal.EasterEgg;
import io.github.zentrixfun.zfun.implementation.items.teleporter.PersonalActivationPlate;
import io.github.zentrixfun.zfun.implementation.items.teleporter.PortableTeleporter;
import io.github.zentrixfun.zfun.implementation.items.teleporter.SharedActivationPlate;
import io.github.zentrixfun.zfun.implementation.items.teleporter.Teleporter;
import io.github.zentrixfun.zfun.implementation.items.teleporter.TeleporterPylon;
import io.github.zentrixfun.zfun.implementation.items.tools.ClimbingPick;
import io.github.zentrixfun.zfun.implementation.items.tools.ExplosivePickaxe;
import io.github.zentrixfun.zfun.implementation.items.tools.ExplosiveShovel;
import io.github.zentrixfun.zfun.implementation.items.tools.GoldPan;
import io.github.zentrixfun.zfun.implementation.items.tools.GrapplingHook;
import io.github.zentrixfun.zfun.implementation.items.tools.LumberAxe;
import io.github.zentrixfun.zfun.implementation.items.tools.NetherGoldPan;
import io.github.zentrixfun.zfun.implementation.items.tools.PickaxeOfContainment;
import io.github.zentrixfun.zfun.implementation.items.tools.PickaxeOfTheSeeker;
import io.github.zentrixfun.zfun.implementation.items.tools.PickaxeOfVeinMining;
import io.github.zentrixfun.zfun.implementation.items.tools.PortableCrafter;
import io.github.zentrixfun.zfun.implementation.items.tools.PortableDustbin;
import io.github.zentrixfun.zfun.implementation.items.tools.SmeltersPickaxe;
import io.github.zentrixfun.zfun.implementation.items.tools.TapeMeasure;
import io.github.zentrixfun.zfun.implementation.items.weapons.ExplosiveBow;
import io.github.zentrixfun.zfun.implementation.items.weapons.IcyBow;
import io.github.zentrixfun.zfun.implementation.items.weapons.SeismicAxe;
import io.github.zentrixfun.zfun.implementation.items.weapons.SwordOfBeheading;
import io.github.zentrixfun.zfun.implementation.items.weapons.VampireBlade;
import io.github.zentrixfun.zfun.utils.ColoredMaterial;
import io.github.zentrixfun.zfun.utils.HeadTexture;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import io.github.zentrixfun.zfun.utils.compatibility.VersionedPotionEffectType;

/**
 * This class holds the recipes of all items.
 * This is the place where all items from ZentrixFun are registered.
 *
 */
public final class ZentrixFunItemSetup {

    private static boolean registeredItems = false;

    private ZentrixFunItemSetup() {}

    public static void setup(@Nonnull ZentrixFun plugin) {
        if (registeredItems) {
            throw new UnsupportedOperationException("ZentrixFun Items can only be registered once!");
        }

        registeredItems = true;
        DefaultItemGroups itemGroups = new DefaultItemGroups();

        // @formatter:off (We will need to refactor this one day)
        new ZentrixFunItem(itemGroups.weapons, ZentrixFunItems.GRANDMAS_WALKING_STICK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.OAK_LOG), null, null, new ItemStack(Material.OAK_LOG), null, null, new ItemStack(Material.OAK_LOG), null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.weapons, ZentrixFunItems.GRANDPAS_WALKING_STICK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.LEATHER), new ItemStack(Material.OAK_LOG), new ItemStack(Material.LEATHER), null, new ItemStack(Material.OAK_LOG), null, null, new ItemStack(Material.OAK_LOG), null})
                .register(plugin);

        new PortableCrafter(itemGroups.usefulItems, ZentrixFunItems.PORTABLE_CRAFTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.BOOK), new ItemStack(Material.CRAFTING_TABLE), null, null, null, null, null, null, null})
                .register(plugin);

        new FortuneCookie(itemGroups.food, ZentrixFunItems.FORTUNE_COOKIE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.COOKIE), new ItemStack(Material.PAPER), null, null, null, null, null, null, null})
                .register(plugin);

        new DietCookie(itemGroups.food, ZentrixFunItems.DIET_COOKIE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {new ItemStack(Material.COOKIE), ZentrixFunItems.ELYTRA_SCALE.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new OutputChest(itemGroups.basicMachines, ZentrixFunItems.OUTPUT_CHEST, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.LEAD_INGOT.item(), new ItemStack(Material.HOPPER), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), new ItemStack(Material.CHEST), ZentrixFunItems.LEAD_INGOT.item(), null, ZentrixFunItems.LEAD_INGOT.item(), null})
                .register(plugin);

        new EnhancedCraftingTable(itemGroups.basicMachines, ZentrixFunItems.ENHANCED_CRAFTING_TABLE).register(plugin);

        new PortableDustbin(itemGroups.usefulItems, ZentrixFunItems.PORTABLE_DUSTBIN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT), null, new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT)})
                .register(plugin);

        new MeatJerky(itemGroups.food, ZentrixFunItems.BEEF_JERKY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SALT.item(), new ItemStack(Material.COOKED_BEEF), null, null, null, null, null, null, null})
                .register(plugin);

        new MeatJerky(itemGroups.food, ZentrixFunItems.PORK_JERKY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SALT.item(), new ItemStack(Material.COOKED_PORKCHOP), null, null, null, null, null, null, null})
                .register(plugin);

        new MeatJerky(itemGroups.food, ZentrixFunItems.CHICKEN_JERKY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SALT.item(), new ItemStack(Material.COOKED_CHICKEN), null, null, null, null, null, null, null})
                .register(plugin);

        new MeatJerky(itemGroups.food, ZentrixFunItems.MUTTON_JERKY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SALT.item(), new ItemStack(Material.COOKED_MUTTON), null, null, null, null, null, null, null})
                .register(plugin);

        new MeatJerky(itemGroups.food, ZentrixFunItems.RABBIT_JERKY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SALT.item(), new ItemStack(Material.COOKED_RABBIT), null, null, null, null, null, null, null})
                .register(plugin);

        new MeatJerky(itemGroups.food, ZentrixFunItems.FISH_JERKY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SALT.item(), new ItemStack(Material.COOKED_COD), null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.food, ZentrixFunItems.KELP_COOKIE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.DRIED_KELP), null, new ItemStack(Material.DRIED_KELP), new ItemStack(Material.SUGAR), new ItemStack(Material.DRIED_KELP), null, new ItemStack(Material.DRIED_KELP), null},
                new ZentrixFunItemStack(ZentrixFunItems.KELP_COOKIE, 2).item())
                .register(plugin);

        new GrindStone(itemGroups.basicMachines, ZentrixFunItems.GRIND_STONE).register(plugin);
        new ArmorForge(itemGroups.basicMachines, ZentrixFunItems.ARMOR_FORGE).register(plugin);

        OreCrusher oreCrusher = new OreCrusher(itemGroups.basicMachines, ZentrixFunItems.ORE_CRUSHER);
        oreCrusher.register(plugin);

        new Compressor(itemGroups.basicMachines, ZentrixFunItems.COMPRESSOR).register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.MAGIC_LUMP_1, RecipeType.GRIND_STONE,
                new ItemStack[] {new ItemStack(Material.NETHER_WART), null, null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.MAGIC_LUMP_1, 2).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.MAGIC_LUMP_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_1.item(), ZentrixFunItems.MAGIC_LUMP_1.item(), null, ZentrixFunItems.MAGIC_LUMP_1.item(), ZentrixFunItems.MAGIC_LUMP_1.item(), null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.MAGIC_LUMP_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_2.item(), ZentrixFunItems.MAGIC_LUMP_2.item(), null, ZentrixFunItems.MAGIC_LUMP_2.item(), ZentrixFunItems.MAGIC_LUMP_2.item(), null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.ENDER_LUMP_1, RecipeType.GRIND_STONE,
                new ItemStack[] {new ItemStack(Material.ENDER_EYE), null, null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.ENDER_LUMP_1, 2).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.ENDER_LUMP_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_1.item(), ZentrixFunItems.ENDER_LUMP_1.item(), null, ZentrixFunItems.ENDER_LUMP_1.item(), ZentrixFunItems.ENDER_LUMP_1.item(), null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.ENDER_LUMP_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_2.item(), ZentrixFunItems.ENDER_LUMP_2.item(), null, ZentrixFunItems.ENDER_LUMP_2.item(), ZentrixFunItems.ENDER_LUMP_2.item(), null, null, null, null})
                .register(plugin);

        new EnderBackpack(itemGroups.magicalGadgets, ZentrixFunItems.ENDER_BACKPACK, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_2.item(), new ItemStack(Material.LEATHER), ZentrixFunItems.ENDER_LUMP_2.item(), new ItemStack(Material.LEATHER), new ItemStack(Material.CHEST), new ItemStack(Material.LEATHER), ZentrixFunItems.ENDER_LUMP_2.item(), new ItemStack(Material.LEATHER), ZentrixFunItems.ENDER_LUMP_2.item()})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalArmor, ZentrixFunItems.ENDER_HELMET, RecipeType.ARMOR_FORGE,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_1.item(), new ItemStack(Material.ENDER_EYE), ZentrixFunItems.ENDER_LUMP_1.item(), new ItemStack(Material.OBSIDIAN), null, new ItemStack(Material.OBSIDIAN), null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalArmor, ZentrixFunItems.ENDER_CHESTPLATE, RecipeType.ARMOR_FORGE,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_1.item(), null, ZentrixFunItems.ENDER_LUMP_1.item(), new ItemStack(Material.OBSIDIAN), new ItemStack(Material.ENDER_EYE), new ItemStack(Material.OBSIDIAN), new ItemStack(Material.OBSIDIAN), new ItemStack(Material.OBSIDIAN), new ItemStack(Material.OBSIDIAN)})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalArmor, ZentrixFunItems.ENDER_LEGGINGS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_1.item(), new ItemStack(Material.ENDER_EYE), ZentrixFunItems.ENDER_LUMP_1.item(), new ItemStack(Material.OBSIDIAN), null, new ItemStack(Material.OBSIDIAN), new ItemStack(Material.OBSIDIAN), null, new ItemStack(Material.OBSIDIAN)})
                .register(plugin);

        new EnderBoots(itemGroups.magicalArmor, ZentrixFunItems.ENDER_BOOTS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {null, null, null, ZentrixFunItems.ENDER_LUMP_1.item(), null, ZentrixFunItems.ENDER_LUMP_1.item(), new ItemStack(Material.OBSIDIAN), null, new ItemStack(Material.OBSIDIAN)})
                .register(plugin);

        new MagicEyeOfEnder(itemGroups.magicalGadgets, ZentrixFunItems.MAGIC_EYE_OF_ENDER, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_2.item(), new ItemStack(Material.ENDER_PEARL), ZentrixFunItems.ENDER_LUMP_2.item(), new ItemStack(Material.ENDER_PEARL), new ItemStack(Material.ENDER_EYE), new ItemStack(Material.ENDER_PEARL), ZentrixFunItems.ENDER_LUMP_2.item(), new ItemStack(Material.ENDER_PEARL), ZentrixFunItems.ENDER_LUMP_2.item()})
                .register(plugin);

        new MagicSugar(itemGroups.food, ZentrixFunItems.MAGIC_SUGAR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.SUGAR), new ItemStack(Material.REDSTONE), new ItemStack(Material.GLOWSTONE_DUST), null, null, null, null, null, null})
                .register(plugin);

        new MonsterJerky(itemGroups.food, ZentrixFunItems.MONSTER_JERKY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SALT.item(), new ItemStack(Material.ROTTEN_FLESH), null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.SLIME_HELMET, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.SLIME_BALL), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.IRON_INGOT), null, new ItemStack(Material.IRON_INGOT), null, null, null}, null)
                .register(plugin);

        new ZentrixFunArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.SLIME_CHESTPLATE, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.SLIME_BALL), null, new ItemStack(Material.SLIME_BALL), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.IRON_INGOT)}, null)
                .register(plugin);

        new ZentrixFunArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.SLIME_LEGGINGS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.SLIME_BALL), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.IRON_INGOT), null, new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT), null, new ItemStack(Material.IRON_INGOT)},
                new PotionEffect[] {new PotionEffect(PotionEffectType.SPEED, 300, 2)})
                .register(plugin);

        new LongFallBoots(itemGroups.magicalArmor, ZentrixFunItems.SLIME_BOOTS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {null, null, null, new ItemStack(Material.SLIME_BALL), null, new ItemStack(Material.SLIME_BALL), new ItemStack(Material.IRON_INGOT), null, new ItemStack(Material.IRON_INGOT)},
                new PotionEffect[] {new PotionEffect(VersionedPotionEffectType.JUMP_BOOST, 300, 5)},
                SoundEffect.SLIME_BOOTS_FALL_SOUND)
                .register(plugin);

        new SwordOfBeheading(itemGroups.weapons, ZentrixFunItems.SWORD_OF_BEHEADING, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.EMERALD), null, ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.EMERALD), ZentrixFunItems.MAGIC_LUMP_2.item(), null, new ItemStack(Material.BLAZE_ROD), null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.MAGICAL_BOOK_COVER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.MAGIC_LUMP_2.item(), null, ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.BOOK), ZentrixFunItems.MAGIC_LUMP_2.item(), null, ZentrixFunItems.MAGIC_LUMP_2.item(), null})
                .register(plugin);

        new UnplaceableBlock(itemGroups.magicalResources, ZentrixFunItems.MAGICAL_GLASS, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_2.item(), ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.MAGIC_LUMP_2.item(), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), new ItemStack(Material.GLASS_PANE), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.MAGIC_LUMP_2.item(), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.MAGIC_LUMP_2.item()})
                .register(plugin);

        new BasicCircuitBoard(itemGroups.technicalComponents, ZentrixFunItems.BASIC_CIRCUIT_BOARD, RecipeType.MOB_DROP,
                new ItemStack[] {null, null, null, null, ItemStackFactory.create(ZentrixFunUtils.getCustomHead(HeadTexture.IRON_GOLEM.getTexture()), "&aIron Golem"), null, null, null, null})
                .register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.ADVANCED_CIRCUIT_BOARD, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.LAPIS_BLOCK), new ItemStack(Material.LAPIS_BLOCK), new ItemStack(Material.LAPIS_BLOCK), new ItemStack(Material.REDSTONE_BLOCK), ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), new ItemStack(Material.REDSTONE_BLOCK), new ItemStack(Material.LAPIS_BLOCK), new ItemStack(Material.LAPIS_BLOCK), new ItemStack(Material.LAPIS_BLOCK)})
                .register(plugin);

        new GoldPan(itemGroups.tools, ZentrixFunItems.GOLD_PAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.STONE), new ItemStack(Material.BOWL), new ItemStack(Material.STONE), new ItemStack(Material.STONE), new ItemStack(Material.STONE), new ItemStack(Material.STONE)})
                .register(plugin);

        new NetherGoldPan(itemGroups.tools, ZentrixFunItems.NETHER_GOLD_PAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.NETHER_BRICK), ZentrixFunItems.GOLD_PAN.item(), new ItemStack(Material.NETHER_BRICK), new ItemStack(Material.NETHER_BRICK), new ItemStack(Material.NETHER_BRICK), new ItemStack(Material.NETHER_BRICK)})
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.SIFTED_ORE, RecipeType.GOLD_PAN,
                new ItemStack[] {new ItemStack(Material.GRAVEL), null, null, null, null, null, null, null, null})
                .register(plugin);

        new MakeshiftSmeltery(itemGroups.basicMachines, ZentrixFunItems.MAKESHIFT_SMELTERY).register(plugin);
        new Smeltery(itemGroups.basicMachines, ZentrixFunItems.SMELTERY).register(plugin);

        new IgnitionChamber(itemGroups.basicMachines, ZentrixFunItems.IGNITION_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.IRON_INGOT), new ItemStack(Material.FLINT_AND_STEEL), new ItemStack(Material.IRON_INGOT), new ItemStack(Material.IRON_INGOT), ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), new ItemStack(Material.IRON_INGOT), null, new ItemStack(Material.OBSERVER), null})
                .register(plugin);

        new PressureChamber(itemGroups.basicMachines, ZentrixFunItems.PRESSURE_CHAMBER).register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.REDSTONE), null, ZentrixFunItems.ZINC_INGOT.item(), ZentrixFunItems.SULFATE.item(), ZentrixFunItems.COPPER_INGOT.item(), ZentrixFunItems.ZINC_INGOT.item(), ZentrixFunItems.SULFATE.item(), ZentrixFunItems.COPPER_INGOT.item()})
                .register(plugin);

        registerArmorSet(itemGroups.magicalArmor, new ItemStack(Material.GLOWSTONE), new ItemStack[] {ZentrixFunItems.GLOWSTONE_HELMET.item(), ZentrixFunItems.GLOWSTONE_CHESTPLATE.item(), ZentrixFunItems.GLOWSTONE_LEGGINGS.item(), ZentrixFunItems.GLOWSTONE_BOOTS.item()}, "GLOWSTONE", false,
                new PotionEffect[][] {
                        new PotionEffect[] {new PotionEffect(PotionEffectType.NIGHT_VISION, 600, 0)},
                        new PotionEffect[] {new PotionEffect(PotionEffectType.NIGHT_VISION, 600, 0)},
                        new PotionEffect[] {new PotionEffect(PotionEffectType.NIGHT_VISION, 600, 0)},
                        new PotionEffect[] {new PotionEffect(PotionEffectType.NIGHT_VISION, 600, 0)}
                }, plugin);

        DyeColor[] rainbowArmorColors = {
                DyeColor.RED,
                DyeColor.ORANGE,
                DyeColor.YELLOW,
                DyeColor.LIME,
                DyeColor.LIGHT_BLUE,
                DyeColor.PURPLE,
                DyeColor.MAGENTA
        };

        new RainbowArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.RAINBOW_HELMET, RecipeType.ARMOR_FORGE,
                new ItemStack[] { ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), null, ZentrixFunItems.RAINBOW_LEATHER.item(), null, null, null },
                rainbowArmorColors)
                .register(plugin);

        new RainbowArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.RAINBOW_CHESTPLATE, RecipeType.ARMOR_FORGE,
                new ItemStack[] { ZentrixFunItems.RAINBOW_LEATHER.item(), null, ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item() },
                rainbowArmorColors)
                .register(plugin);

        new RainbowArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.RAINBOW_LEGGINGS, RecipeType.ARMOR_FORGE,
                new ItemStack[] { ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), null, ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), null, ZentrixFunItems.RAINBOW_LEATHER.item() },
                rainbowArmorColors)
                .register(plugin);

        new RainbowArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.RAINBOW_BOOTS, RecipeType.ARMOR_FORGE,
                new ItemStack[] { null, null, null, ZentrixFunItems.RAINBOW_LEATHER.item(), null, ZentrixFunItems.RAINBOW_LEATHER.item(), ZentrixFunItems.RAINBOW_LEATHER.item(), null, ZentrixFunItems.RAINBOW_LEATHER.item() },
                rainbowArmorColors)
                .register(plugin);


        registerArmorSet(itemGroups.armor, ZentrixFunItems.DAMASCUS_STEEL_INGOT, new ItemStack[] {ZentrixFunItems.DAMASCUS_STEEL_HELMET.item(), ZentrixFunItems.DAMASCUS_STEEL_CHESTPLATE.item(), ZentrixFunItems.DAMASCUS_STEEL_LEGGINGS.item(), ZentrixFunItems.DAMASCUS_STEEL_BOOTS.item()}, "DAMASCUS_STEEL", false, new PotionEffect[0][0], plugin);

        registerArmorSet(itemGroups.armor, ZentrixFunItems.REINFORCED_ALLOY_INGOT, new ItemStack[] {ZentrixFunItems.REINFORCED_ALLOY_HELMET.item(), ZentrixFunItems.REINFORCED_ALLOY_CHESTPLATE.item(), ZentrixFunItems.REINFORCED_ALLOY_LEGGINGS.item(), ZentrixFunItems.REINFORCED_ALLOY_BOOTS.item()}, "REINFORCED_ALLOY", false, new PotionEffect[0][0], plugin);

        registerArmorSet(itemGroups.armor, new ItemStack(Material.CACTUS), new ItemStack[] {ZentrixFunItems.CACTUS_HELMET.item(), ZentrixFunItems.CACTUS_CHESTPLATE.item(), ZentrixFunItems.CACTUS_LEGGINGS.item(), ZentrixFunItems.CACTUS_BOOTS.item()}, "CACTUS", false, new PotionEffect[0][0], plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.REINFORCED_ALLOY_INGOT,
                new ItemStack[] {ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.GOLD_24K.item(), null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.HARDENED_METAL_INGOT,
                new ItemStack[] {ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item(), null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.DAMASCUS_STEEL_INGOT,
                new ItemStack[] {ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.IRON_DUST.item(), ZentrixFunItems.CARBON.item(), new ItemStack(Material.IRON_INGOT), null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.STEEL_INGOT,
                new ItemStack[] {ZentrixFunItems.IRON_DUST.item(), ZentrixFunItems.CARBON.item(), new ItemStack(Material.IRON_INGOT), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.BRONZE_INGOT,
                new ItemStack[] {ZentrixFunItems.COPPER_DUST.item(), ZentrixFunItems.TIN_DUST.item(), ZentrixFunItems.COPPER_INGOT.item(), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.DURALUMIN_INGOT,
                new ItemStack[] {ZentrixFunItems.ALUMINUM_DUST.item(), ZentrixFunItems.COPPER_DUST.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.BILLON_INGOT,
                new ItemStack[] {ZentrixFunItems.SILVER_DUST.item(), ZentrixFunItems.COPPER_DUST.item(), ZentrixFunItems.SILVER_INGOT.item(), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.BRASS_INGOT,
                new ItemStack[] {ZentrixFunItems.COPPER_DUST.item(), ZentrixFunItems.ZINC_DUST.item(), ZentrixFunItems.COPPER_INGOT.item(), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.ALUMINUM_BRASS_INGOT,
                new ItemStack[] {ZentrixFunItems.ALUMINUM_DUST.item(), ZentrixFunItems.BRASS_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.ALUMINUM_BRONZE_INGOT,
                new ItemStack[] {ZentrixFunItems.ALUMINUM_DUST.item(), ZentrixFunItems.BRONZE_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.CORINTHIAN_BRONZE_INGOT,
                new ItemStack[] {ZentrixFunItems.SILVER_DUST.item(), ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.COPPER_DUST.item(), ZentrixFunItems.BRONZE_INGOT.item(), null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.SOLDER_INGOT,
                new ItemStack[] {ZentrixFunItems.LEAD_DUST.item(), ZentrixFunItems.TIN_DUST.item(), ZentrixFunItems.LEAD_INGOT.item(), null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.SYNTHETIC_SAPPHIRE, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.ALUMINUM_DUST.item(), new ItemStack(Material.GLASS), new ItemStack(Material.GLASS_PANE), ZentrixFunItems.ALUMINUM_INGOT.item(), new ItemStack(Material.LAPIS_LAZULI), null, null, null, null})
                .setUseableInWorkbench(true)
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.SYNTHETIC_DIAMOND, RecipeType.PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.CARBON_CHUNK.item(), null, null, null, null, null, null, null, null})
                .setUseableInWorkbench(true)
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.RAW_CARBONADO, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.SYNTHETIC_DIAMOND.item(), ZentrixFunItems.CARBON_CHUNK.item(), new ItemStack(Material.GLASS_PANE), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.NICKEL_INGOT,
                new ItemStack[] {ZentrixFunItems.IRON_DUST.item(), new ItemStack(Material.IRON_INGOT), ZentrixFunItems.COPPER_DUST.item(), null, null, null, null, null, null})
                .register(plugin);

        new AlloyIngot(itemGroups.resources, ZentrixFunItems.COBALT_INGOT,
                new ItemStack[] {ZentrixFunItems.IRON_DUST.item(), ZentrixFunItems.COPPER_DUST.item(), ZentrixFunItems.NICKEL_INGOT.item(), null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.CARBONADO, RecipeType.PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.RAW_CARBONADO.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.FERROSILICON, RecipeType.SMELTERY,
                new ItemStack[] {new ItemStack(Material.IRON_INGOT), ZentrixFunItems.IRON_DUST.item(), ZentrixFunItems.SILICON.item(), null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.IRON_DUST, RecipeType.ORE_CRUSHER,
                new ItemStack[] {new ItemStack(Material.IRON_ORE), null, null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.IRON_DUST, oreCrusher.isOreDoublingEnabled() ? 2 : 1).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.GOLD_DUST, RecipeType.ORE_CRUSHER,
                new ItemStack[] {new ItemStack(Material.GOLD_ORE), null, null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.GOLD_DUST, oreCrusher.isOreDoublingEnabled() ? 2 : 1).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.COPPER_DUST, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.TIN_DUST, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.SILVER_DUST, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.LEAD_DUST, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.ALUMINUM_DUST, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.ZINC_DUST, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.MAGNESIUM_DUST, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.COPPER_INGOT, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.COPPER_DUST.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.TIN_INGOT, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.TIN_DUST.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.SILVER_INGOT, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.SILVER_DUST.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.LEAD_INGOT, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.LEAD_DUST.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.ALUMINUM_INGOT, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.ALUMINUM_DUST.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.ZINC_INGOT, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.ZINC_DUST.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.MAGNESIUM_INGOT, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.MAGNESIUM_DUST.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.SULFATE, RecipeType.ORE_CRUSHER,
                new ItemStack[] {new ItemStack(Material.NETHERRACK, 16), null, null, null, null, null, null, null, null})
                .register(plugin);

        new UnplaceableBlock(itemGroups.resources, ZentrixFunItems.CARBON, RecipeType.COMPRESSOR,
                new ItemStack[] {new ItemStack(Material.COAL, 8), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.WHEAT_FLOUR, RecipeType.GRIND_STONE,
                new ItemStack[] {new ItemStack(Material.WHEAT), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.STEEL_PLATE, RecipeType.COMPRESSOR,
                new ItemStack[] {new ZentrixFunItemStack(ZentrixFunItems.STEEL_INGOT, 8).item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new UnplaceableBlock(itemGroups.resources, ZentrixFunItems.COMPRESSED_CARBON, RecipeType.COMPRESSOR,
                new ItemStack[] {new ZentrixFunItemStack(ZentrixFunItems.CARBON, 4).item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new UnplaceableBlock(itemGroups.resources, ZentrixFunItems.CARBON_CHUNK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), new ItemStack(Material.FLINT), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.COMPRESSED_CARBON.item()})
                .register(plugin);

        new SteelThruster(itemGroups.technicalComponents, ZentrixFunItems.STEEL_THRUSTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.REDSTONE), null, ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item(), ZentrixFunItems.STEEL_PLATE.item(), new ItemStack(Material.FIRE_CHARGE), ZentrixFunItems.STEEL_PLATE.item()})
                .register(plugin);

        new ZentrixFunItem(itemGroups.technicalComponents, ZentrixFunItems.POWER_CRYSTAL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.REDSTONE), ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), ZentrixFunItems.SYNTHETIC_DIAMOND.item(), ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), new ItemStack(Material.REDSTONE)})
                .register(plugin);

        new Jetpack(itemGroups.technicalGadgets, ZentrixFunItems.DURALUMIN_JETPACK,
                new ItemStack[] {ZentrixFunItems.DURALUMIN_INGOT.item(), null, ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.35, 20)
                .register(plugin);

        new Jetpack(itemGroups.technicalGadgets, ZentrixFunItems.SOLDER_JETPACK,
                new ItemStack[] {ZentrixFunItems.SOLDER_INGOT.item(), null, ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.4, 30)
                .register(plugin);

        new Jetpack(itemGroups.technicalGadgets, ZentrixFunItems.BILLON_JETPACK,
                new ItemStack[] {ZentrixFunItems.BILLON_INGOT.item(), null, ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.45, 45)
                .register(plugin);

        new Jetpack(itemGroups.technicalGadgets, ZentrixFunItems.STEEL_JETPACK,
                new ItemStack[] {ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.5, 60)
                .register(plugin);

        new Jetpack(itemGroups.technicalGadgets, ZentrixFunItems.DAMASCUS_STEEL_JETPACK,
                new ItemStack[] {ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), null, ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.55, 75)
                .register(plugin);

        new Jetpack(itemGroups.technicalGadgets, ZentrixFunItems.REINFORCED_ALLOY_JETPACK,
                new ItemStack[] {ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), null, ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.6, 100)
                .register(plugin);

        new Jetpack(itemGroups.technicalGadgets, ZentrixFunItems.CARBONADO_JETPACK,
                new ItemStack[] {ZentrixFunItems.CARBON_CHUNK.item(), null, ZentrixFunItems.CARBON_CHUNK.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.LARGE_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.7, 150)
                .register(plugin);

        new Jetpack(itemGroups.technicalGadgets, ZentrixFunItems.ARMORED_JETPACK,
                new ItemStack[] {ZentrixFunItems.STEEL_PLATE.item(), null, ZentrixFunItems.STEEL_PLATE.item(), ZentrixFunItems.STEEL_PLATE.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.STEEL_PLATE.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.5, 50)
                .register(plugin);

        new Parachute(itemGroups.technicalGadgets, ZentrixFunItems.PARACHUTE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CHAIN.item(), null, ZentrixFunItems.CHAIN.item(), null, null, null})
                .register(plugin);

        new HologramProjector(itemGroups.technicalGadgets, ZentrixFunItems.HOLOGRAM_PROJECTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.POWER_CRYSTAL.item(), null, ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), null, ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), null},
                new ZentrixFunItemStack(ZentrixFunItems.HOLOGRAM_PROJECTOR, 3).item())
                .register(plugin);

        new UnplaceableBlock(itemGroups.misc, ZentrixFunItems.CHAIN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.STEEL_INGOT.item(), null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHAIN, 8).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.HOOK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.STEEL_INGOT.item(), null, null, null})
                .register(plugin);

        new GrapplingHook(itemGroups.tools, ZentrixFunItems.GRAPPLING_HOOK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, ZentrixFunItems.HOOK.item(), null, ZentrixFunItems.CHAIN.item(), null, ZentrixFunItems.CHAIN.item(), null, null})
                .register(plugin);

        new MagicWorkbench(itemGroups.basicMachines, ZentrixFunItems.MAGIC_WORKBENCH).register(plugin);

        new ZentrixFunItem(itemGroups.magicalGadgets, ZentrixFunItems.STAFF_ELEMENTAL, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.MAGICAL_BOOK_COVER.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, new ItemStack(Material.STICK), ZentrixFunItems.MAGICAL_BOOK_COVER.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, null})
                .register(plugin);

        new WindStaff(itemGroups.magicalGadgets, ZentrixFunItems.STAFF_WIND, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, new ItemStack(Material.FEATHER), ZentrixFunItems.ENDER_LUMP_3.item(), null, ZentrixFunItems.STAFF_ELEMENTAL.item(), new ItemStack(Material.FEATHER), ZentrixFunItems.STAFF_ELEMENTAL.item(), null, null})
                .register(plugin);

        new WaterStaff(itemGroups.magicalGadgets, ZentrixFunItems.STAFF_WATER, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, new ItemStack(Material.LILY_PAD), ZentrixFunItems.MAGIC_LUMP_2.item(), null, ZentrixFunItems.STAFF_ELEMENTAL.item(), new ItemStack(Material.LILY_PAD), ZentrixFunItems.STAFF_ELEMENTAL.item(), null, null})
                .register(plugin);

        new EnchantedItem(itemGroups.magicalGadgets, ZentrixFunItems.STAFF_FIRE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, null, ZentrixFunItems.LAVA_CRYSTAL.item(), null, ZentrixFunItems.STAFF_ELEMENTAL.item(), null, ZentrixFunItems.STAFF_ELEMENTAL.item(), null, null})
                .register(plugin);

        List<String> multiToolItems = new ArrayList<>(
            List.of("PORTABLE_CRAFTER", "MAGIC_EYE_OF_ENDER", "STAFF_ELEMENTAL_WIND", "GRAPPLING_HOOK")
        );

        List<String> additionalMultiToolItems = new ArrayList<>(
            List.of("GOLD_PAN", "NETHER_GOLD_PAN", "STAFF_ELEMENTAL_WATER", "STAFF_ELEMENTAL_STORM")
        );

        new MultiTool(itemGroups.technicalGadgets, ZentrixFunItems.DURALUMIN_MULTI_TOOL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.DURALUMIN_INGOT.item(), null, ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), null, ZentrixFunItems.DURALUMIN_INGOT.item(), null},
                20, multiToolItems)
                .register(plugin);

        new MultiTool(itemGroups.technicalGadgets, ZentrixFunItems.SOLDER_MULTI_TOOL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SOLDER_INGOT.item(), null, ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.SOLDER_INGOT.item(), null, ZentrixFunItems.SOLDER_INGOT.item(), null},
                30, multiToolItems)
                .register(plugin);

        new MultiTool(itemGroups.technicalGadgets, ZentrixFunItems.BILLON_MULTI_TOOL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BILLON_INGOT.item(), null, ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.BILLON_INGOT.item(), null, ZentrixFunItems.BILLON_INGOT.item(), null},
                40, multiToolItems)
                .register(plugin);

        new MultiTool(itemGroups.technicalGadgets, ZentrixFunItems.STEEL_MULTI_TOOL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.STEEL_INGOT.item(), null},
                50, multiToolItems)
                .register(plugin);

        new MultiTool(itemGroups.technicalGadgets, ZentrixFunItems.DAMASCUS_STEEL_MULTI_TOOL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), null, ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), null, ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), null},
                60, multiToolItems)
                .register(plugin);

        new MultiTool(itemGroups.technicalGadgets, ZentrixFunItems.REINFORCED_ALLOY_MULTI_TOOL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), null, ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), null, ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), null},
                75, multiToolItems)
                .register(plugin);

        new MultiTool(itemGroups.technicalGadgets, ZentrixFunItems.CARBONADO_MULTI_TOOL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CARBONADO.item(), null, ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.LARGE_CAPACITOR.item(), ZentrixFunItems.CARBONADO.item(), null, ZentrixFunItems.CARBONADO.item(), null},
                100, Stream.concat(multiToolItems.stream(), additionalMultiToolItems.stream()).toList())
                .register(plugin);

        new OreWasher(itemGroups.basicMachines, ZentrixFunItems.ORE_WASHER).register(plugin);

        new GoldIngot(itemGroups.resources, 24, ZentrixFunItems.GOLD_24K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_22K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 22, ZentrixFunItems.GOLD_22K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_20K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 20, ZentrixFunItems.GOLD_20K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_18K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 18, ZentrixFunItems.GOLD_18K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_16K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 16, ZentrixFunItems.GOLD_16K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_14K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 14, ZentrixFunItems.GOLD_14K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_12K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 12, ZentrixFunItems.GOLD_12K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_10K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 10, ZentrixFunItems.GOLD_10K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_8K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 8, ZentrixFunItems.GOLD_8K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_6K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 6, ZentrixFunItems.GOLD_6K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), ZentrixFunItems.GOLD_4K.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new GoldIngot(itemGroups.resources, 4, ZentrixFunItems.GOLD_4K, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_DUST.item(), null, null, null, null, null, null, null, null})
                .setUseableInWorkbench(true)
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.STONE_CHUNK, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.SILICON, RecipeType.SMELTERY,
                new ItemStack[] {new ItemStack(Material.QUARTZ_BLOCK), null, null, null, null, null, null, null, null})
                .register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.SOLAR_PANEL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.GLASS), new ItemStack(Material.GLASS), new ItemStack(Material.GLASS), ZentrixFunItems.SILICON.item(), ZentrixFunItems.SILICON.item(), ZentrixFunItems.SILICON.item(), ZentrixFunItems.FERROSILICON.item(), ZentrixFunItems.FERROSILICON.item(), ZentrixFunItems.FERROSILICON.item()})
                .register(plugin);

        new SolarHelmet(itemGroups.technicalGadgets, ZentrixFunItems.SOLAR_HELMET, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.SOLAR_PANEL.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), null, ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), null, ZentrixFunItems.MEDIUM_CAPACITOR.item()},
                0.1)
                .register(plugin);

        new UnplaceableBlock(itemGroups.magicalResources, ZentrixFunItems.LAVA_CRYSTAL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.BLAZE_POWDER), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.BLAZE_POWDER), ZentrixFunItems.FIRE_RUNE.item(), new ItemStack(Material.BLAZE_POWDER), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.BLAZE_POWDER), ZentrixFunItems.MAGIC_LUMP_1.item()})
                .register(plugin);

        new StormStaff(itemGroups.magicalGadgets, ZentrixFunItems.STAFF_STORM, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.LIGHTNING_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.LIGHTNING_RUNE.item(), ZentrixFunItems.STAFF_WATER.item(), ZentrixFunItems.MAGIC_SUGAR.item(), ZentrixFunItems.STAFF_WIND.item(), ZentrixFunItems.LIGHTNING_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.LIGHTNING_RUNE.item()})
                .register(plugin);

        ItemStack weaknessPotion = new ItemStack(Material.POTION);
        PotionMeta meta = (PotionMeta) weaknessPotion.getItemMeta();
        if (ZentrixFun.getMinecraftVersion().isBefore(20, 2)) {
            meta.setBasePotionData(new PotionData(PotionType.WEAKNESS, false, false));
        } else {
            meta.setBasePotionType(PotionType.WEAKNESS);
        }
        weaknessPotion.setItemMeta(meta);

        new MagicalZombiePills(itemGroups.magicalGadgets, ZentrixFunItems.MAGICAL_ZOMBIE_PILLS, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {new ItemStack(Material.GOLD_INGOT), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.GOLD_INGOT), new ItemStack(Material.APPLE), weaknessPotion, new ItemStack(Material.APPLE), new ItemStack(Material.GOLD_INGOT), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.GOLD_INGOT)},
                new ZentrixFunItemStack(ZentrixFunItems.MAGICAL_ZOMBIE_PILLS, 2).item())
                .register(plugin);

        new SmeltersPickaxe(itemGroups.tools, ZentrixFunItems.SMELTERS_PICKAXE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.LAVA_CRYSTAL.item(), ZentrixFunItems.LAVA_CRYSTAL.item(), ZentrixFunItems.LAVA_CRYSTAL.item(), null, ZentrixFunItems.FERROSILICON.item(), null, null, ZentrixFunItems.FERROSILICON.item(), null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.COMMON_TALISMAN, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_2.item(), ZentrixFunItems.GOLD_8K.item(), ZentrixFunItems.MAGIC_LUMP_2.item(), null, new ItemStack(Material.EMERALD), null, ZentrixFunItems.MAGIC_LUMP_2.item(), ZentrixFunItems.GOLD_8K.item(), ZentrixFunItems.MAGIC_LUMP_2.item()})
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_ANVIL,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.ANVIL), ZentrixFunItems.COMMON_TALISMAN.item(), new ItemStack(Material.ANVIL), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                true, false, "anvil")
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_MINER,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), ZentrixFunItems.COMMON_TALISMAN.item(), ZentrixFunItems.SIFTED_ORE.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                false, false, "miner", 20)
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_FARMER,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.DIAMOND_HOE), ZentrixFunItems.COMMON_TALISMAN.item(),  new ItemStack(Material.DIAMOND_HOE), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                false, false, "farmer", 20)
                .register(plugin);


        new Talisman(ZentrixFunItems.TALISMAN_HUNTER,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), ZentrixFunItems.COMMON_TALISMAN.item(), ZentrixFunItems.MONSTER_JERKY.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                false, false, "hunter", 20)
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_LAVA,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.LAVA_CRYSTAL.item(), ZentrixFunItems.COMMON_TALISMAN.item(), new ItemStack(Material.LAVA_BUCKET), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                true, true, "lava", new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 3600, 4))
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_WATER,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.WATER_BUCKET), ZentrixFunItems.COMMON_TALISMAN.item(), new ItemStack(Material.FISHING_ROD), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                true, true, "water", new PotionEffect(PotionEffectType.WATER_BREATHING, 3600, 4))
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_ANGEL,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.FEATHER), ZentrixFunItems.COMMON_TALISMAN.item(), new ItemStack(Material.FEATHER), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                false, true, "angel", 75)
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_FIRE,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.LAVA_CRYSTAL.item(), ZentrixFunItems.COMMON_TALISMAN.item(), ZentrixFunItems.LAVA_CRYSTAL.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                true, true, "fire", new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 3600, 4))
                .register(plugin);

        new MagicianTalisman(ZentrixFunItems.TALISMAN_MAGICIAN,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_3.item(), null, ZentrixFunItems.ENDER_LUMP_3.item(), new ItemStack(Material.ENCHANTING_TABLE), ZentrixFunItems.COMMON_TALISMAN.item(), new ItemStack(Material.ENCHANTING_TABLE), ZentrixFunItems.ENDER_LUMP_3.item(), null, ZentrixFunItems.ENDER_LUMP_3.item()})
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_TRAVELLER,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.STAFF_WIND.item(), ZentrixFunItems.TALISMAN_ANGEL.item(), ZentrixFunItems.STAFF_WIND.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                false, false, "traveller", 60, new PotionEffect(PotionEffectType.SPEED, 3600, 2))
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_WARRIOR,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.COMMON_TALISMAN.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                true, true, "warrior", new PotionEffect(VersionedPotionEffectType.STRENGTH, 3600, 2))
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_KNIGHT,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.TALISMAN_WARRIOR.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                "knight", 30, new PotionEffect(PotionEffectType.REGENERATION, 100, 3))
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_CAVEMAN,
                new ItemStack[] { ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.GOLDEN_PICKAXE), ZentrixFunItems.TALISMAN_MINER.item(), ZentrixFunItems.EARTH_RUNE.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()},
                false, false, "caveman", 50, new PotionEffect(VersionedPotionEffectType.HASTE, 800, 2))
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_WISE,
                new ItemStack[] { ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.MAGICAL_GLASS.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.TALISMAN_MAGICIAN.item(), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.MAGICAL_GLASS.item(), ZentrixFunItems.MAGIC_LUMP_3.item()},
                false, false, "wise", 20)
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.GILDED_IRON, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.IRON_DUST.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new SyntheticEmerald(itemGroups.resources, ZentrixFunItems.SYNTHETIC_EMERALD, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), ZentrixFunItems.ALUMINUM_DUST.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), new ItemStack(Material.GLASS_PANE), null, null, null, null, null})
                .register(plugin);

        registerArmorSet(itemGroups.armor, ZentrixFunItems.CHAIN, new ItemStack[] {
                new ItemStack(Material.CHAINMAIL_HELMET), new ItemStack(Material.CHAINMAIL_CHESTPLATE), new ItemStack(Material.CHAINMAIL_LEGGINGS), new ItemStack(Material.CHAINMAIL_BOOTS)
        }, "CHAIN", true, new PotionEffect[0][0], plugin);

        new Talisman(ZentrixFunItems.TALISMAN_WHIRLWIND,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.STAFF_WIND.item(), ZentrixFunItems.TALISMAN_TRAVELLER.item(), ZentrixFunItems.STAFF_WIND.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()}
                , false, true, "whirlwind", 60)
                .register(plugin);

        new Talisman(ZentrixFunItems.TALISMAN_WIZARD,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_3.item(), null, ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.MAGIC_EYE_OF_ENDER.item(), ZentrixFunItems.TALISMAN_MAGICIAN.item(), ZentrixFunItems.MAGIC_EYE_OF_ENDER.item(), ZentrixFunItems.ENDER_LUMP_3.item(), null, ZentrixFunItems.ENDER_LUMP_3.item()},
                false, false, "wizard", 60)
                .register(plugin);

        new LumberAxe(itemGroups.tools, ZentrixFunItems.LUMBER_AXE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.SYNTHETIC_DIAMOND.item(), ZentrixFunItems.SYNTHETIC_DIAMOND.item(), null, ZentrixFunItems.SYNTHETIC_EMERALD.item(), ZentrixFunItems.GILDED_IRON.item(), null, null, ZentrixFunItems.GILDED_IRON.item(), null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.SALT, RecipeType.ORE_WASHER,
                new ItemStack[] {new ItemStack(Material.SAND, 2), null, null, null, null, null, null, null, null})
                .register(plugin);

        new HeavyCream(itemGroups.misc, ZentrixFunItems.HEAVY_CREAM, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.MILK_BUCKET), null, null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.HEAVY_CREAM, 2).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.CHEESE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.MILK_BUCKET), ZentrixFunItems.SALT.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.BUTTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.HEAVY_CREAM.item(), ZentrixFunItems.SALT.item(), null, null, null, null, null, null, null})
                .register(plugin);

        registerArmorSet(itemGroups.armor, ZentrixFunItems.GILDED_IRON, new ItemStack[] {
                ZentrixFunItems.GILDED_IRON_HELMET.item(), ZentrixFunItems.GILDED_IRON_CHESTPLATE.item(), ZentrixFunItems.GILDED_IRON_LEGGINGS.item(), ZentrixFunItems.GILDED_IRON_BOOTS.item()
        }, "GILDED_IRON", false, new PotionEffect[0][0], plugin);

        new ZentrixFunItem(itemGroups.technicalComponents, ZentrixFunItems.REINFORCED_CLOTH, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.CLOTH.item(), null, ZentrixFunItems.CLOTH.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.CLOTH.item(), null, ZentrixFunItems.CLOTH.item(), null}, new ZentrixFunItemStack(ZentrixFunItems.REINFORCED_CLOTH, 2).item())
                .register(plugin);

        new HazmatArmorPiece(itemGroups.armor, ZentrixFunItems.SCUBA_HELMET, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.ORANGE_WOOL), ZentrixFunItems.REINFORCED_CLOTH.item(), new ItemStack(Material.ORANGE_WOOL), ZentrixFunItems.REINFORCED_CLOTH.item(), new ItemStack(Material.GLASS_PANE), ZentrixFunItems.REINFORCED_CLOTH.item(), null, null, null},
                new PotionEffect[] {new PotionEffect(PotionEffectType.WATER_BREATHING, 300, 1)})
                .register(plugin);

        new HazmatArmorPiece(itemGroups.armor, ZentrixFunItems.HAZMAT_CHESTPLATE, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.ORANGE_WOOL), null, new ItemStack(Material.ORANGE_WOOL), ZentrixFunItems.REINFORCED_CLOTH.item(), ZentrixFunItems.REINFORCED_CLOTH.item(), ZentrixFunItems.REINFORCED_CLOTH.item(), new ItemStack(Material.BLACK_WOOL), ZentrixFunItems.REINFORCED_CLOTH.item(), new ItemStack(Material.BLACK_WOOL)},
                new PotionEffect[] {new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 300, 1)})
                .register(plugin);

        new HazmatArmorPiece(itemGroups.armor, ZentrixFunItems.HAZMAT_LEGGINGS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.BLACK_WOOL), ZentrixFunItems.REINFORCED_CLOTH.item(), new ItemStack(Material.BLACK_WOOL), ZentrixFunItems.REINFORCED_CLOTH.item(), null, ZentrixFunItems.REINFORCED_CLOTH.item(), ZentrixFunItems.REINFORCED_CLOTH.item(), null, ZentrixFunItems.REINFORCED_CLOTH.item()}, new PotionEffect[0])
                .register(plugin);

        new HazmatArmorPiece(itemGroups.armor, ZentrixFunItems.HAZMAT_BOOTS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_CLOTH.item(), null, ZentrixFunItems.REINFORCED_CLOTH.item(), ZentrixFunItems.REINFORCED_CLOTH.item(), null, ZentrixFunItems.REINFORCED_CLOTH.item(), new ItemStack(Material.BLACK_WOOL), null, new ItemStack(Material.BLACK_WOOL)}, new PotionEffect[0])
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.CRUSHED_ORE, RecipeType.ORE_CRUSHER,
                new ItemStack[] {ZentrixFunItems.SIFTED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.PULVERIZED_ORE, RecipeType.ORE_CRUSHER,
                new ItemStack[] {ZentrixFunItems.CRUSHED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.PURE_ORE_CLUSTER, RecipeType.ORE_WASHER,
                new ItemStack[] {ZentrixFunItems.PULVERIZED_ORE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new RadioactiveItem(itemGroups.misc, Radioactivity.LOW, ZentrixFunItems.TINY_URANIUM, RecipeType.ORE_CRUSHER,
                new ItemStack[] {ZentrixFunItems.PURE_ORE_CLUSTER.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new RadioactiveItem(itemGroups.misc, Radioactivity.MODERATE, ZentrixFunItems.SMALL_URANIUM, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.TINY_URANIUM.item(), ZentrixFunItems.TINY_URANIUM.item(), ZentrixFunItems.TINY_URANIUM.item(), ZentrixFunItems.TINY_URANIUM.item(), ZentrixFunItems.TINY_URANIUM.item(), ZentrixFunItems.TINY_URANIUM.item(), ZentrixFunItems.TINY_URANIUM.item(), ZentrixFunItems.TINY_URANIUM.item(), ZentrixFunItems.TINY_URANIUM.item()})
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.HIGH, ZentrixFunItems.URANIUM, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SMALL_URANIUM.item(), ZentrixFunItems.SMALL_URANIUM.item(), null, ZentrixFunItems.SMALL_URANIUM.item(), ZentrixFunItems.SMALL_URANIUM.item(), null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.REDSTONE_ALLOY, RecipeType.SMELTERY,
                new ItemStack[] {new ItemStack(Material.REDSTONE), new ItemStack(Material.REDSTONE_BLOCK), ZentrixFunItems.FERROSILICON.item(), ZentrixFunItems.HARDENED_METAL_INGOT.item(), null, null, null, null, null})
                .register(plugin);

        registerArmorSet(itemGroups.armor, ZentrixFunItems.GOLD_12K, new ItemStack[] {
                ZentrixFunItems.GOLDEN_HELMET_12K.item(), ZentrixFunItems.GOLDEN_CHESTPLATE_12K.item(), ZentrixFunItems.GOLDEN_LEGGINGS_12K.item(), ZentrixFunItems.GOLDEN_BOOTS_12K.item()
        }, "GOLD_12K", false, new PotionEffect[0][0], plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.CLOTH, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.WHITE_WOOL), null, null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CLOTH, 8).item())
                .register(plugin);

        new Bandage(itemGroups.usefulItems, ZentrixFunItems.RAG, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item(), new ItemStack(Material.STRING), null, new ItemStack(Material.STRING), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item()},
                new ZentrixFunItemStack(ZentrixFunItems.RAG, 2).item(), 0)
                .register(plugin);

        new Bandage(itemGroups.usefulItems, ZentrixFunItems.BANDAGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.RAG.item(), new ItemStack(Material.STRING), ZentrixFunItems.RAG.item(), null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.BANDAGE, 4).item(), 1)
                .register(plugin);

        new Splint(itemGroups.usefulItems, ZentrixFunItems.SPLINT, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.IRON_INGOT), null, new ItemStack(Material.STICK), new ItemStack(Material.STICK), new ItemStack(Material.STICK), null, new ItemStack(Material.IRON_INGOT), null},
                new ZentrixFunItemStack(ZentrixFunItems.SPLINT, 4).item())
                .register(plugin);

        new UnplaceableBlock(itemGroups.misc, ZentrixFunItems.TIN_CAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.TIN_INGOT.item(), ZentrixFunItems.TIN_INGOT.item(), ZentrixFunItems.TIN_INGOT.item(), ZentrixFunItems.TIN_INGOT.item(), null, ZentrixFunItems.TIN_INGOT.item(), ZentrixFunItems.TIN_INGOT.item(), ZentrixFunItems.TIN_INGOT.item(), ZentrixFunItems.TIN_INGOT.item()},
                new ZentrixFunItemStack(ZentrixFunItems.TIN_CAN, 8).item())
                .register(plugin);

        new Vitamins(itemGroups.usefulItems, ZentrixFunItems.VITAMINS, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.TIN_CAN.item(), new ItemStack(Material.APPLE), new ItemStack(Material.RED_MUSHROOM), new ItemStack(Material.SUGAR), null, null, null, null, null})
                .register(plugin);

        new Medicine(itemGroups.usefulItems, ZentrixFunItems.MEDICINE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.VITAMINS.item(), new ItemStack(Material.GLASS_BOTTLE), ZentrixFunItems.HEAVY_CREAM.item(), null, null, null, null, null, null})
                .register(plugin);

        new ZentrixFunArmorPiece(itemGroups.technicalGadgets, ZentrixFunItems.NIGHT_VISION_GOGGLES, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.COAL_BLOCK), new ItemStack(Material.COAL_BLOCK), new ItemStack(Material.COAL_BLOCK), new ItemStack(Material.LIME_STAINED_GLASS_PANE), new ItemStack(Material.COAL_BLOCK), new ItemStack(Material.LIME_STAINED_GLASS_PANE), new ItemStack(Material.COAL_BLOCK), null, new ItemStack(Material.COAL_BLOCK)},
                new PotionEffect[] {new PotionEffect(PotionEffectType.NIGHT_VISION, 600, 20)})
                .register(plugin);

        new PickaxeOfContainment(itemGroups.tools, ZentrixFunItems.PICKAXE_OF_CONTAINMENT, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.FERROSILICON.item(), ZentrixFunItems.FERROSILICON.item(), ZentrixFunItems.FERROSILICON.item(), null, ZentrixFunItems.GILDED_IRON.item(), null, null, ZentrixFunItems.GILDED_IRON.item(), null})
                .register(plugin);

        new TableSaw(itemGroups.basicMachines, ZentrixFunItems.TABLE_SAW).register(plugin);

        new ZentrixFunArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.SLIME_HELMET_STEEL, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.SLIME_BALL), ZentrixFunItems.STEEL_PLATE.item(), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), null, new ItemStack(Material.SLIME_BALL), null, null, null}, null)
                .register(plugin);

        new ZentrixFunArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.SLIME_CHESTPLATE_STEEL, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.SLIME_BALL), null, new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), ZentrixFunItems.STEEL_PLATE.item(), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL)}, null)
                .register(plugin);

        new ZentrixFunArmorPiece(itemGroups.magicalArmor, ZentrixFunItems.SLIME_LEGGINGS_STEEL, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.SLIME_BALL), ZentrixFunItems.STEEL_PLATE.item(), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), null, new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), null, new ItemStack(Material.SLIME_BALL)},
                new PotionEffect[] {new PotionEffect(PotionEffectType.SPEED, 300, 2)})
                .register(plugin);

        new LongFallBoots(itemGroups.magicalArmor, ZentrixFunItems.SLIME_BOOTS_STEEL, RecipeType.ARMOR_FORGE,
                new ItemStack[] {null, null, null, new ItemStack(Material.SLIME_BALL), null, new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), ZentrixFunItems.STEEL_PLATE.item(), new ItemStack(Material.SLIME_BALL)},
                new PotionEffect[] {new PotionEffect(VersionedPotionEffectType.JUMP_BOOST, 300, 5)},
                SoundEffect.SLIME_BOOTS_FALL_SOUND)
                .register(plugin);

        new VampireBlade(itemGroups.weapons, ZentrixFunItems.BLADE_OF_VAMPIRES, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, new ItemStack(Material.WITHER_SKELETON_SKULL), null, null, new ItemStack(Material.WITHER_SKELETON_SKULL), null, null, new ItemStack(Material.BLAZE_ROD), null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.GOLD_24K_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.GOLD_24K.item()})
                .register(plugin);

        new Composter(itemGroups.basicMachines, ZentrixFunItems.COMPOSTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.OAK_SLAB), null, new ItemStack(Material.OAK_SLAB), new ItemStack(Material.OAK_SLAB), null, new ItemStack(Material.OAK_SLAB), new ItemStack(Material.OAK_SLAB), new ItemStack(Material.CAULDRON), new ItemStack(Material.OAK_SLAB)})
                .register(plugin);

        new FarmerShoes(itemGroups.magicalArmor, ZentrixFunItems.FARMER_SHOES, RecipeType.ARMOR_FORGE,
                new ItemStack[] {null, null, null, new ItemStack(Material.HAY_BLOCK), null, new ItemStack(Material.HAY_BLOCK), new ItemStack(Material.HAY_BLOCK), null, new ItemStack(Material.HAY_BLOCK)})
                .register(plugin);

        new ExplosivePickaxe(itemGroups.tools, ZentrixFunItems.EXPLOSIVE_PICKAXE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {new ItemStack(Material.TNT), ZentrixFunItems.SYNTHETIC_DIAMOND.item(), new ItemStack(Material.TNT), null, ZentrixFunItems.FERROSILICON.item(), null, null, ZentrixFunItems.FERROSILICON.item(), null})
                .register(plugin);

        new ExplosiveShovel(itemGroups.tools, ZentrixFunItems.EXPLOSIVE_SHOVEL, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.SYNTHETIC_DIAMOND.item(), null, null, new ItemStack(Material.TNT), null, null, ZentrixFunItems.FERROSILICON.item(), null})
                .register(plugin);

        new AutomatedPanningMachine(itemGroups.basicMachines, ZentrixFunItems.AUTOMATED_PANNING_MACHINE).register(plugin);

        new IndustrialMiner(itemGroups.basicMachines, ZentrixFunItems.INDUSTRIAL_MINER, Material.IRON_BLOCK, false, 3).register(plugin);
        new AdvancedIndustrialMiner(itemGroups.basicMachines, ZentrixFunItems.ADVANCED_INDUSTRIAL_MINER).register(plugin);

        new StomperBoots(itemGroups.magicalArmor, ZentrixFunItems.BOOTS_OF_THE_STOMPER, RecipeType.ARMOR_FORGE,
                new ItemStack[] {null, null, null, new ItemStack(Material.YELLOW_WOOL), null, new ItemStack(Material.YELLOW_WOOL), new ItemStack(Material.PISTON), null, new ItemStack(Material.PISTON)})
                .register(plugin);

        new PickaxeOfTheSeeker(itemGroups.tools, ZentrixFunItems.PICKAXE_OF_THE_SEEKER, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {new ItemStack(Material.COMPASS), ZentrixFunItems.SYNTHETIC_DIAMOND.item(), new ItemStack(Material.COMPASS), null, ZentrixFunItems.FERROSILICON.item(), null, null, ZentrixFunItems.FERROSILICON.item(), null})
                .register(plugin);

        new ZentrixFunBackpack(9, itemGroups.usefulItems, ZentrixFunItems.BACKPACK_SMALL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.LEATHER), null, new ItemStack(Material.LEATHER), ZentrixFunItems.GOLD_6K.item(), new ItemStack(Material.CHEST), ZentrixFunItems.GOLD_6K.item(), new ItemStack(Material.LEATHER), new ItemStack(Material.LEATHER), new ItemStack(Material.LEATHER)})
                .register(plugin);

        new ZentrixFunBackpack(18, itemGroups.usefulItems, ZentrixFunItems.BACKPACK_MEDIUM, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.LEATHER), null, new ItemStack(Material.LEATHER), ZentrixFunItems.GOLD_10K.item(), ZentrixFunItems.BACKPACK_SMALL.item(), ZentrixFunItems.GOLD_10K.item(), new ItemStack(Material.LEATHER), new ItemStack(Material.LEATHER), new ItemStack(Material.LEATHER)})
                .register(plugin);

        new ZentrixFunBackpack(27, itemGroups.usefulItems, ZentrixFunItems.BACKPACK_LARGE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.LEATHER), null, new ItemStack(Material.LEATHER), ZentrixFunItems.GOLD_14K.item(), ZentrixFunItems.BACKPACK_MEDIUM.item(), ZentrixFunItems.GOLD_14K.item(), new ItemStack(Material.LEATHER), new ItemStack(Material.LEATHER), new ItemStack(Material.LEATHER)})
                .register(plugin);

        new ZentrixFunBackpack(36, itemGroups.usefulItems, ZentrixFunItems.WOVEN_BACKPACK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CLOTH.item(), null, ZentrixFunItems.CLOTH.item(), ZentrixFunItems.GOLD_16K.item(), ZentrixFunItems.BACKPACK_LARGE.item(), ZentrixFunItems.GOLD_16K.item(), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item()})
                .register(plugin);

        new Crucible(itemGroups.basicMachines, ZentrixFunItems.CRUCIBLE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.TERRACOTTA), null, new ItemStack(Material.TERRACOTTA), new ItemStack(Material.TERRACOTTA), null, new ItemStack(Material.TERRACOTTA), new ItemStack(Material.TERRACOTTA), new ItemStack(Material.FLINT_AND_STEEL), new ItemStack(Material.TERRACOTTA)})
                .register(plugin);

        new ZentrixFunBackpack(45, itemGroups.usefulItems, ZentrixFunItems.GILDED_BACKPACK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GOLD_22K.item(), null, ZentrixFunItems.GOLD_22K.item(), new ItemStack(Material.LEATHER), ZentrixFunItems.WOVEN_BACKPACK.item(), new ItemStack(Material.LEATHER), ZentrixFunItems.GOLD_22K.item(), null, ZentrixFunItems.GOLD_22K.item()})
                .register(plugin);

        new ZentrixFunBackpack(54, itemGroups.usefulItems, ZentrixFunItems.RADIANT_BACKPACK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GOLD_24K.item(), null, ZentrixFunItems.GOLD_24K.item(), new ItemStack(Material.LEATHER), ZentrixFunItems.GILDED_BACKPACK.item(), new ItemStack(Material.LEATHER), ZentrixFunItems.GOLD_24K.item(), null, ZentrixFunItems.GOLD_24K.item()})
                .register(plugin);

        new RestoredBackpack(itemGroups.usefulItems).register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.MAGNET, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.NICKEL_INGOT.item(), ZentrixFunItems.ALUMINUM_DUST.item(), ZentrixFunItems.IRON_DUST.item(), ZentrixFunItems.COBALT_INGOT.item(), null, null, null, null, null})
                .register(plugin);

        new InfusedMagnet(itemGroups.magicalGadgets, ZentrixFunItems.INFUSED_MAGNET, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.ENDER_LUMP_2.item(), ZentrixFunItems.MAGNET.item(), ZentrixFunItems.ENDER_LUMP_2.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()})
                .register(plugin);

        new ZentrixFunItem(itemGroups.tools, ZentrixFunItems.COBALT_PICKAXE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.COBALT_INGOT.item(), ZentrixFunItems.COBALT_INGOT.item(), ZentrixFunItems.COBALT_INGOT.item(), null, ZentrixFunItems.NICKEL_INGOT.item(), null, null, ZentrixFunItems.NICKEL_INGOT.item(), null})
                .register(plugin);

        new UnplaceableBlock(itemGroups.magicalResources, ZentrixFunItems.NECROTIC_SKULL, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item(), null, new ItemStack(Material.WITHER_SKELETON_SKULL), null, ZentrixFunItems.MAGIC_LUMP_3.item(), null, ZentrixFunItems.MAGIC_LUMP_3.item()})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.ESSENCE_OF_AFTERLIFE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.AIR_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.EARTH_RUNE.item(), ZentrixFunItems.NECROTIC_SKULL.item(), ZentrixFunItems.FIRE_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.WATER_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item()})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.SYNTHETIC_SHULKER_SHELL, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.ENDER_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.REINFORCED_PLATE.item(), new ItemStack(Material.TURTLE_HELMET), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.ENDER_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item()})
                .setUseableInWorkbench(true)
                .register(plugin);

        new SoulboundBackpack(36, itemGroups.magicalGadgets, ZentrixFunItems.BOUND_BACKPACK, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_2.item(), null, ZentrixFunItems.ENDER_LUMP_2.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.WOVEN_BACKPACK.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.ENDER_LUMP_2.item(), null, ZentrixFunItems.ENDER_LUMP_2.item()})
                .register(plugin);

        new JetBoots(itemGroups.technicalGadgets, ZentrixFunItems.DURALUMIN_JETBOOTS,
                new ItemStack[] {null, null, null, ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.35, 20)
                .register(plugin);

        new JetBoots(itemGroups.technicalGadgets, ZentrixFunItems.SOLDER_JETBOOTS,
                new ItemStack[] {null, null, null, ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.4, 30)
                .register(plugin);

        new JetBoots(itemGroups.technicalGadgets, ZentrixFunItems.BILLON_JETBOOTS,
                new ItemStack[] {null, null, null, ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.45, 40)
                .register(plugin);

        new JetBoots(itemGroups.technicalGadgets, ZentrixFunItems.STEEL_JETBOOTS,
                new ItemStack[] {null, null, null, ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.5, 50)
                .register(plugin);

        new JetBoots(itemGroups.technicalGadgets, ZentrixFunItems.DAMASCUS_STEEL_JETBOOTS,
                new ItemStack[] {null, null, null, ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.55, 75)
                .register(plugin);

        new JetBoots(itemGroups.technicalGadgets, ZentrixFunItems.REINFORCED_ALLOY_JETBOOTS,
                new ItemStack[] {null, null, null, ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.6, 100)
                .register(plugin);

        new JetBoots(itemGroups.technicalGadgets, ZentrixFunItems.CARBONADO_JETBOOTS,
                new ItemStack[] {null, null, null, ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.LARGE_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.7, 125)
                .register(plugin);

        new JetBoots(itemGroups.technicalGadgets, ZentrixFunItems.ARMORED_JETBOOTS,
                new ItemStack[] {null, null, null, ZentrixFunItems.STEEL_PLATE.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.STEEL_PLATE.item(), ZentrixFunItems.STEEL_THRUSTER.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.STEEL_THRUSTER.item()},
                0.45, 50)
                .register(plugin);

        new SeismicAxe(itemGroups.weapons, ZentrixFunItems.SEISMIC_AXE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.HARDENED_METAL_INGOT.item(), null, ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.STAFF_ELEMENTAL.item(), null, null, ZentrixFunItems.STAFF_ELEMENTAL.item(), null})
                .register(plugin);

        new PickaxeOfVeinMining(itemGroups.tools, ZentrixFunItems.PICKAXE_OF_VEIN_MINING, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {new ItemStack(Material.EMERALD_ORE), ZentrixFunItems.SYNTHETIC_DIAMOND.item(), new ItemStack(Material.EMERALD_ORE), null, ZentrixFunItems.GILDED_IRON.item(), null, null, ZentrixFunItems.GILDED_IRON.item(), null})
                .register(plugin);

        new ClimbingPick(itemGroups.tools, ZentrixFunItems.CLIMBING_PICK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.STEEL_INGOT.item(), null, new ItemStack(Material.STICK), null, null, new ItemStack(Material.STICK), null})
                .register(plugin);

        new SoulboundItem(itemGroups.weapons, ZentrixFunItems.SOULBOUND_SWORD, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_SWORD), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.weapons, ZentrixFunItems.SOULBOUND_TRIDENT, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.TRIDENT), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.weapons, ZentrixFunItems.SOULBOUND_BOW, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.BOW), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.tools, ZentrixFunItems.SOULBOUND_PICKAXE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_PICKAXE), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.tools, ZentrixFunItems.SOULBOUND_AXE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_AXE), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.tools, ZentrixFunItems.SOULBOUND_SHOVEL, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_SHOVEL), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.tools, ZentrixFunItems.SOULBOUND_HOE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_HOE), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.magicalArmor, ZentrixFunItems.SOULBOUND_HELMET, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_HELMET), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.magicalArmor, ZentrixFunItems.SOULBOUND_CHESTPLATE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_CHESTPLATE), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.magicalArmor, ZentrixFunItems.SOULBOUND_LEGGINGS, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_LEGGINGS), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new SoulboundItem(itemGroups.magicalArmor, ZentrixFunItems.SOULBOUND_BOOTS, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null, null, new ItemStack(Material.DIAMOND_BOOTS), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new Juicer(itemGroups.basicMachines, ZentrixFunItems.JUICER).register(plugin);

        new Juice(itemGroups.food, ZentrixFunItems.APPLE_JUICE, RecipeType.JUICER,
                new ItemStack[] {new ItemStack(Material.APPLE), null, null, null, null, null, null, null, null})
                .register(plugin);

        new Juice(itemGroups.food, ZentrixFunItems.CARROT_JUICE, RecipeType.JUICER,
                new ItemStack[] {new ItemStack(Material.CARROT), null, null, null, null, null, null, null, null})
                .register(plugin);

        new Juice(itemGroups.food, ZentrixFunItems.MELON_JUICE, RecipeType.JUICER,
                new ItemStack[] {new ItemStack(Material.MELON_SLICE), null, null, null, null, null, null, null, null})
                .register(plugin);

        new Juice(itemGroups.food, ZentrixFunItems.PUMPKIN_JUICE, RecipeType.JUICER,
                new ItemStack[] {new ItemStack(Material.PUMPKIN), null, null, null, null, null, null, null, null})
                .register(plugin);

        new Juice(itemGroups.food, ZentrixFunItems.SWEET_BERRY_JUICE, RecipeType.JUICER,
                new ItemStack[] {new ItemStack(Material.SWEET_BERRIES), null, null, null, null, null, null, null, null})
                .register(plugin);

        new Juice(itemGroups.food, ZentrixFunItems.GOLDEN_APPLE_JUICE, RecipeType.JUICER,
                new ItemStack[] {new ItemStack(Material.GOLDEN_APPLE), null, null, null, null, null, null, null, null})
                .register(plugin);

        new VanillaItem(itemGroups.food, new ItemStack(Material.ENCHANTED_GOLDEN_APPLE), "ENCHANTED_GOLDEN_APPLE", RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GOLD_24K_BLOCK.item(), ZentrixFunItems.GOLD_24K_BLOCK.item(), ZentrixFunItems.GOLD_24K_BLOCK.item(), ZentrixFunItems.GOLD_24K_BLOCK.item(), new ItemStack(Material.APPLE), ZentrixFunItems.GOLD_24K_BLOCK.item(), ZentrixFunItems.GOLD_24K_BLOCK.item(), ZentrixFunItems.GOLD_24K_BLOCK.item(), ZentrixFunItems.GOLD_24K_BLOCK.item()})
                .register(plugin);

        new BrokenSpawner(itemGroups.magicalResources, ZentrixFunItems.BROKEN_SPAWNER, new RecipeType(new NamespacedKey(plugin, "pickaxe_of_containment"), ZentrixFunItems.PICKAXE_OF_CONTAINMENT),
                new ItemStack[] {null, null, null, null, new ItemStack(Material.SPAWNER), null, null, null, null})
                .register(plugin);

        new RepairedSpawner(itemGroups.magicalGadgets, ZentrixFunItems.REPAIRED_SPAWNER, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.ENDER_RUNE.item(), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.BROKEN_SPAWNER.item(), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.ENDER_RUNE.item()})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 1, 1, 1, ZentrixFunItems.ENHANCED_FURNACE,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), new ItemStack(Material.FURNACE), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 2, 1, 1, ZentrixFunItems.ENHANCED_FURNACE_2,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 2, 2, 1, ZentrixFunItems.ENHANCED_FURNACE_3,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_2.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 3, 2, 1, ZentrixFunItems.ENHANCED_FURNACE_4,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_3.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 3, 2, 2, ZentrixFunItems.ENHANCED_FURNACE_5,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_4.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 3, 3, 2, ZentrixFunItems.ENHANCED_FURNACE_6,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_5.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 4, 3, 2, ZentrixFunItems.ENHANCED_FURNACE_7,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_6.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 4, 4, 2, ZentrixFunItems.ENHANCED_FURNACE_8,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_7.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 5, 4, 2, ZentrixFunItems.ENHANCED_FURNACE_9,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_8.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 5, 5, 2, ZentrixFunItems.ENHANCED_FURNACE_10,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_9.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 5, 5, 3, ZentrixFunItems.ENHANCED_FURNACE_11,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.ENHANCED_FURNACE_10.item(), ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 10, 10, 3, ZentrixFunItems.REINFORCED_FURNACE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ENHANCED_FURNACE_11.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item()})
                .register(plugin);

        new EnhancedFurnace(itemGroups.basicMachines, 20, 10, 3, ZentrixFunItems.CARBONADO_EDGED_FURNACE,
                new ItemStack[] {ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.REINFORCED_FURNACE.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.CARBONADO.item()})
                .register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.ELECTRO_MAGNET, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.NICKEL_INGOT.item(), ZentrixFunItems.MAGNET.item(), ZentrixFunItems.COBALT_INGOT.item(), null, ZentrixFunItems.BATTERY.item(), null, null, null, null})
                .register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.ELECTRIC_MOTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item(), null, ZentrixFunItems.ELECTRO_MAGNET.item(), null, ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item()})
                .register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.HEATING_COIL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.COPPER_WIRE.item()})
                .register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.COPPER_WIRE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, ZentrixFunItems.COPPER_INGOT.item(), ZentrixFunItems.COPPER_INGOT.item(), ZentrixFunItems.COPPER_INGOT.item(), null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.COPPER_WIRE, 8).item())
                .register(plugin);

        new BlockPlacer(itemGroups.basicMachines, ZentrixFunItems.BLOCK_PLACER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GOLD_4K.item(), new ItemStack(Material.PISTON), ZentrixFunItems.GOLD_4K.item(), new ItemStack(Material.IRON_INGOT), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.IRON_INGOT), ZentrixFunItems.GOLD_4K.item(), new ItemStack(Material.PISTON), ZentrixFunItems.GOLD_4K.item()})
                .register(plugin);

        new TelepositionScroll(itemGroups.magicalGadgets, ZentrixFunItems.SCROLL_OF_DIMENSIONAL_TELEPOSITION, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.MAGIC_EYE_OF_ENDER.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.MAGICAL_BOOK_COVER.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.MAGIC_EYE_OF_ENDER.item(), ZentrixFunItems.ENDER_LUMP_3.item(), null})
                .register(plugin);

        new ExplosiveBow(itemGroups.weapons, ZentrixFunItems.EXPLOSIVE_BOW,
                new ItemStack[] {null, new ItemStack(Material.STICK), new ItemStack(Material.GUNPOWDER), ZentrixFunItems.STAFF_FIRE.item(), null, ZentrixFunItems.SULFATE.item(), null, new ItemStack(Material.STICK), new ItemStack(Material.GUNPOWDER)})
                .register(plugin);

        new IcyBow(itemGroups.weapons, ZentrixFunItems.ICY_BOW,
                new ItemStack[] {null, new ItemStack(Material.STICK), new ItemStack(Material.ICE), ZentrixFunItems.STAFF_WATER.item(), null, new ItemStack(Material.PACKED_ICE), null, new ItemStack(Material.STICK), new ItemStack(Material.ICE)})
                .register(plugin);

        new KnowledgeTome(itemGroups.magicalGadgets, ZentrixFunItems.TOME_OF_KNOWLEDGE_SHARING, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, new ItemStack(Material.FEATHER), null, new ItemStack(Material.INK_SAC), ZentrixFunItems.MAGICAL_BOOK_COVER.item(), new ItemStack(Material.GLASS_BOTTLE), null, new ItemStack(Material.WRITABLE_BOOK), null})
                .register(plugin);

        new KnowledgeFlask(itemGroups.magicalGadgets, ZentrixFunItems.FLASK_OF_KNOWLEDGE, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, null, null, ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.GLASS_PANE), ZentrixFunItems.MAGIC_LUMP_2.item(), null, ZentrixFunItems.MAGIC_LUMP_2.item(), null},
                new ZentrixFunItemStack(ZentrixFunItems.FLASK_OF_KNOWLEDGE, 8).item())
                .register(plugin);

        new HiddenItem(itemGroups.magicalGadgets, ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE, RecipeType.INTERACT,
                new ItemStack[] {ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new BirthdayCake(itemGroups.birthday, new ZentrixFunItemStack("BIRTHDAY_CAKE", Material.CAKE, "&bBirthday Cake"), RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.TORCH), null, new ItemStack(Material.SUGAR), new ItemStack(Material.CAKE), new ItemStack(Material.SUGAR), null, null, null})
                .register(plugin);

        new Juice(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_MILK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.MILK_BUCKET), new ItemStack(Material.GLASS_BOTTLE), null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_MILK, 4).item())
                .register(plugin);

        new Juice(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_CHOCOLATE_MILK, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CHRISTMAS_MILK.item(), new ItemStack(Material.COCOA_BEANS), null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_CHOCOLATE_MILK, 2).item())
                .register(plugin);

        new Juice(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_EGG_NOG, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CHRISTMAS_MILK.item(), new ItemStack(Material.EGG), null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_EGG_NOG, 2).item())
                .register(plugin);

        new Juice(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_APPLE_CIDER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.APPLE_JUICE.item(), new ItemStack(Material.SUGAR), null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_APPLE_CIDER, 2).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_COOKIE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.COOKIE), new ItemStack(Material.SUGAR), new ItemStack(Material.LIME_DYE), null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_COOKIE, 16).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_FRUIT_CAKE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.EGG), new ItemStack(Material.APPLE), new ItemStack(Material.MELON), new ItemStack(Material.SUGAR), null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_FRUIT_CAKE, 4).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_APPLE_PIE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.SUGAR), new ItemStack(Material.APPLE), new ItemStack(Material.EGG), null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_APPLE_PIE, 2).item())
                .register(plugin);

        new Juice(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_HOT_CHOCOLATE, RecipeType.SMELTERY,
                new ItemStack[] {ZentrixFunItems.CHRISTMAS_CHOCOLATE_MILK.item(), null, null, null, null, null, null, null, null}, ZentrixFunItems.CHRISTMAS_HOT_CHOCOLATE.item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_CAKE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.EGG), new ItemStack(Material.SUGAR), ZentrixFunItems.WHEAT_FLOUR.item(), new ItemStack(Material.MILK_BUCKET), null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_CAKE, 4).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_CARAMEL, RecipeType.SMELTERY,
                new ItemStack[] {new ItemStack(Material.SUGAR), new ItemStack(Material.SUGAR), null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_CARAMEL, 4).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_CARAMEL_APPLE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.CHRISTMAS_CARAMEL.item(), null, null, new ItemStack(Material.APPLE), null, null, new ItemStack(Material.STICK), null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_CARAMEL_APPLE, 2).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_CHOCOLATE_APPLE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.COCOA_BEANS), null, null, new ItemStack(Material.APPLE), null, null, new ItemStack(Material.STICK), null},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_CHOCOLATE_APPLE, 2).item())
                .register(plugin);

        new ChristmasPresent(itemGroups.christmas, ZentrixFunItems.CHRISTMAS_PRESENT, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, new ItemStack(Material.NAME_TAG), null, new ItemStack(Material.RED_WOOL), new ItemStack(Material.GREEN_WOOL), new ItemStack(Material.RED_WOOL), new ItemStack(Material.RED_WOOL), new ItemStack(Material.GREEN_WOOL), new ItemStack(Material.RED_WOOL)},
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_HOT_CHOCOLATE, 1).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_CHOCOLATE_APPLE, 4).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_CARAMEL_APPLE, 4).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_CAKE, 4).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_COOKIE, 8).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_PRESENT, 1).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_EGG_NOG, 1).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_MILK, 1).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_APPLE_CIDER, 1).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_FRUIT_CAKE, 4).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CHRISTMAS_APPLE_PIE, 4).item(),
                new ItemStack(Material.EMERALD)
        ).register(plugin);

        new ZentrixFunItem(itemGroups.easter, ZentrixFunItems.EASTER_CARROT_PIE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.SUGAR), new ItemStack(Material.CARROT), new ItemStack(Material.EGG), null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.EASTER_CARROT_PIE, 2).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.easter, ZentrixFunItems.EASTER_APPLE_PIE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.SUGAR), new ItemStack(Material.APPLE), new ItemStack(Material.EGG), null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.EASTER_APPLE_PIE, 2).item())
                .register(plugin);

        new EasterEgg(itemGroups.easter, ZentrixFunItems.EASTER_EGG, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.LIME_DYE), new ItemStack(Material.EGG), new ItemStack(Material.PURPLE_DYE), null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.EASTER_EGG, 2).item(),
                // Gifts:
                new ZentrixFunItemStack(ZentrixFunItems.EASTER_CARROT_PIE, 4).item(),
                new ZentrixFunItemStack(ZentrixFunItems.CARROT_JUICE, 1).item(),
                new ItemStack(Material.EMERALD),
                new ItemStack(Material.CAKE),
                new ItemStack(Material.RABBIT_FOOT),
                new ItemStack(Material.GOLDEN_CARROT, 4)
        ).register(plugin);

        itemGroups.rickFlexGroup.register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.REINFORCED_PLATE, RecipeType.COMPRESSOR,
                new ItemStack[] {new ZentrixFunItemStack(ZentrixFunItems.REINFORCED_ALLOY_INGOT, 8).item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new HardenedGlass(itemGroups.technicalComponents, ZentrixFunItems.HARDENED_GLASS, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.GLASS), new ItemStack(Material.GLASS), new ItemStack(Material.GLASS), new ItemStack(Material.GLASS), ZentrixFunItems.REINFORCED_PLATE.item(), new ItemStack(Material.GLASS), new ItemStack(Material.GLASS), new ItemStack(Material.GLASS), new ItemStack(Material.GLASS)},
                new ZentrixFunItemStack(ZentrixFunItems.HARDENED_GLASS, 16).item())
                .register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.COOLING_UNIT, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.ICE), new ItemStack(Material.ICE), new ItemStack(Material.ICE), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), new ItemStack(Material.ICE), new ItemStack(Material.ICE), new ItemStack(Material.ICE)})
                .register(plugin);

        new Cooler(27, itemGroups.usefulItems, ZentrixFunItems.COOLER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.CLOTH.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.COOLING_UNIT.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item()})
                .register(plugin);

        new WitherProofBlock(itemGroups.technicalComponents, ZentrixFunItems.WITHER_PROOF_OBSIDIAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.LEAD_INGOT.item(), new ItemStack(Material.OBSIDIAN), ZentrixFunItems.LEAD_INGOT.item(), new ItemStack(Material.OBSIDIAN), ZentrixFunItems.HARDENED_GLASS.item(), new ItemStack(Material.OBSIDIAN), ZentrixFunItems.LEAD_INGOT.item(), new ItemStack(Material.OBSIDIAN), ZentrixFunItems.LEAD_INGOT.item()},
                new ZentrixFunItemStack(ZentrixFunItems.WITHER_PROOF_OBSIDIAN, 4).item())
                .register(plugin);

        new AncientPedestal(itemGroups.magicalGadgets, ZentrixFunItems.ANCIENT_PEDESTAL, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {new ItemStack(Material.OBSIDIAN), ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.OBSIDIAN), null, new ItemStack(Material.STONE), null, new ItemStack(Material.OBSIDIAN), ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.OBSIDIAN)},
                new ZentrixFunItemStack(ZentrixFunItems.ANCIENT_PEDESTAL, 4).item())
                .register(plugin);

        new AncientAltar(itemGroups.magicalGadgets, ZentrixFunItems.ANCIENT_ALTAR, RecipeType.MAGIC_WORKBENCH,
                new ItemStack[] {null, new ItemStack(Material.ENCHANTING_TABLE), null, ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.GOLD_8K.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.OBSIDIAN), ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.OBSIDIAN)})
                .register(plugin);

        new EnergyRegulator(itemGroups.electricity, ZentrixFunItems.ENERGY_REGULATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.SILVER_INGOT.item()})
                .register(plugin);

        new EnergyConnector(itemGroups.electricity, ZentrixFunItems.ENERGY_CONNECTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CARBON.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.CARBON.item(), ZentrixFunItems.COPPER_WIRE.item(), new ItemStack(Material.REDSTONE_BLOCK), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.CARBON.item(), ZentrixFunItems.COPPER_WIRE.item(), ZentrixFunItems.CARBON.item()},
                new ZentrixFunItemStack(ZentrixFunItems.ENERGY_CONNECTOR, 8).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.misc, ZentrixFunItems.DUCT_TAPE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.ALUMINUM_DUST.item(), ZentrixFunItems.ALUMINUM_DUST.item(), ZentrixFunItems.ALUMINUM_DUST.item(), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.PAPER), new ItemStack(Material.PAPER), new ItemStack(Material.PAPER)},
                new ZentrixFunItemStack(ZentrixFunItems.DUCT_TAPE, 2).item())
                .register(plugin);

        new Capacitor(itemGroups.electricity, 128, ZentrixFunItems.SMALL_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.SULFATE.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.ENERGY_CONNECTOR.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.DURALUMIN_INGOT.item()})
                .register(plugin);

        new Capacitor(itemGroups.electricity, 512, ZentrixFunItems.MEDIUM_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.BILLON_INGOT.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.SMALL_CAPACITOR.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.BILLON_INGOT.item()})
                .register(plugin);

        new Capacitor(itemGroups.electricity, 1024, ZentrixFunItems.BIG_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.STEEL_INGOT.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.MEDIUM_CAPACITOR.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.STEEL_INGOT.item()})
                .register(plugin);

        new Capacitor(itemGroups.electricity, 8192, ZentrixFunItems.LARGE_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.BIG_CAPACITOR.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item()})
                .register(plugin);

        new Capacitor(itemGroups.electricity, 65536, ZentrixFunItems.CARBONADO_EDGED_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.CARBONADO.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.LARGE_CAPACITOR.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.CARBONADO.item()})
                .register(plugin);

        new Capacitor(itemGroups.electricity, 524288, ZentrixFunItems.ENERGIZED_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.CARBONADO.item(), new ItemStack(Material.NETHER_STAR), ZentrixFunItems.CARBONADO_EDGED_CAPACITOR.item(), new ItemStack(Material.NETHER_STAR), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.CARBONADO.item()})
                .register(plugin);

        new SolarGenerator(itemGroups.electricity, 2, 0, ZentrixFunItems.SOLAR_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SOLAR_PANEL.item(), ZentrixFunItems.SOLAR_PANEL.item(), ZentrixFunItems.SOLAR_PANEL.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), null, ZentrixFunItems.ALUMINUM_INGOT.item(), null})
                .register(plugin);

        new SolarGenerator(itemGroups.electricity, 8, 0, ZentrixFunItems.SOLAR_GENERATOR_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SOLAR_GENERATOR.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.SOLAR_GENERATOR.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.SOLAR_GENERATOR.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.SOLAR_GENERATOR.item()})
                .register(plugin);

        new SolarGenerator(itemGroups.electricity, 32, 0, ZentrixFunItems.SOLAR_GENERATOR_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SOLAR_GENERATOR_2.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.SOLAR_GENERATOR_2.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.SOLAR_GENERATOR_2.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.SOLAR_GENERATOR_2.item()})
                .register(plugin);

        new SolarGenerator(itemGroups.electricity, 128, 64, ZentrixFunItems.SOLAR_GENERATOR_4, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SOLAR_GENERATOR_3.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.SOLAR_GENERATOR_3.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.SOLAR_GENERATOR_3.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.SOLAR_GENERATOR_3.item()})
                .register(plugin);

        new ChargingBench(itemGroups.electricity, ZentrixFunItems.CHARGING_BENCH, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.ELECTRO_MAGNET.item(), null, ZentrixFunItems.BATTERY.item(), new ItemStack(Material.CRAFTING_TABLE), ZentrixFunItems.BATTERY.item(), null, ZentrixFunItems.SMALL_CAPACITOR.item(), null})
                .setCapacity(128)
                .setEnergyConsumption(10)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricFurnace(itemGroups.electricity, ZentrixFunItems.ELECTRIC_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.FURNACE), null, ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.GILDED_IRON.item()})
                .setCapacity(64)
                .setEnergyConsumption(2)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricFurnace(itemGroups.electricity, ZentrixFunItems.ELECTRIC_FURNACE_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null, ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.ELECTRIC_FURNACE.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.GILDED_IRON.item()})
                .setCapacity(128)
                .setEnergyConsumption(3)
                .setProcessingSpeed(2)
                .register(plugin);

        new ElectricFurnace(itemGroups.electricity, ZentrixFunItems.ELECTRIC_FURNACE_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null, ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.ELECTRIC_FURNACE_2.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.GILDED_IRON.item()})
                .setCapacity(128)
                .setEnergyConsumption(5)
                .setProcessingSpeed(4)
                .register(plugin);

        new ElectricGoldPan(itemGroups.electricity, ZentrixFunItems.ELECTRIC_GOLD_PAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.GOLD_PAN.item(), null, new ItemStack(Material.FLINT), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.FLINT), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item()})
                .setCapacity(128)
                .setEnergyConsumption(1)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricGoldPan(itemGroups.electricity, ZentrixFunItems.ELECTRIC_GOLD_PAN_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.GOLD_PAN.item(), null, new ItemStack(Material.IRON_INGOT), ZentrixFunItems.ELECTRIC_GOLD_PAN.item(), new ItemStack(Material.IRON_INGOT), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.DURALUMIN_INGOT.item()})
                .setCapacity(128)
                .setEnergyConsumption(2)
                .setProcessingSpeed(3)
                .register(plugin);

        new ElectricGoldPan(itemGroups.electricity, ZentrixFunItems.ELECTRIC_GOLD_PAN_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.GOLD_PAN.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ELECTRIC_GOLD_PAN_2.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.COBALT_INGOT.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.COBALT_INGOT.item()})
                .setCapacity(512)
                .setEnergyConsumption(7)
                .setProcessingSpeed(10)
                .register(plugin);

        new ElectricDustWasher(itemGroups.electricity, ZentrixFunItems.ELECTRIC_DUST_WASHER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.WATER_BUCKET), null, ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.ELECTRIC_GOLD_PAN.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.COPPER_INGOT.item(), ZentrixFunItems.COPPER_INGOT.item(), ZentrixFunItems.COPPER_INGOT.item()})
                .setCapacity(128)
                .setEnergyConsumption(3)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricDustWasher(itemGroups.electricity, ZentrixFunItems.ELECTRIC_DUST_WASHER_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.WATER_BUCKET), null, ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.ELECTRIC_DUST_WASHER.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item()})
                .setCapacity(128)
                .setEnergyConsumption(5)
                .setProcessingSpeed(2)
                .register(plugin);

        new ElectricDustWasher(itemGroups.electricity, ZentrixFunItems.ELECTRIC_DUST_WASHER_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.WATER_BUCKET), null, ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.ELECTRIC_DUST_WASHER_2.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item()})
                .setCapacity(512)
                .setEnergyConsumption(15)
                .setProcessingSpeed(10)
                .register(plugin);

        new ElectricIngotFactory(itemGroups.electricity, ZentrixFunItems.ELECTRIC_INGOT_FACTORY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.FLINT_AND_STEEL), null, ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ELECTRIC_DUST_WASHER.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item()})
                .setCapacity(256)
                .setEnergyConsumption(4)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricIngotFactory(itemGroups.electricity, ZentrixFunItems.ELECTRIC_INGOT_FACTORY_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GILDED_IRON.item(), new ItemStack(Material.FLINT_AND_STEEL), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ELECTRIC_INGOT_FACTORY.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.BRASS_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.BRASS_INGOT.item()})
                .setCapacity(256)
                .setEnergyConsumption(7)
                .setProcessingSpeed(2)
                .register(plugin);

        new ElectricIngotFactory(itemGroups.electricity, ZentrixFunItems.ELECTRIC_INGOT_FACTORY_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GILDED_IRON.item(), new ItemStack(Material.FLINT_AND_STEEL), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ELECTRIC_INGOT_FACTORY_2.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.BRASS_INGOT.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.BRASS_INGOT.item()})
                .setCapacity(512)
                .setEnergyConsumption(20)
                .setProcessingSpeed(8)
                .register(plugin);

        new ElectrifiedCrucible(itemGroups.electricity, ZentrixFunItems.ELECTRIFIED_CRUCIBLE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.CRUCIBLE.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.LARGE_CAPACITOR.item(), ZentrixFunItems.LEAD_INGOT.item()})
                .setCapacity(1024)
                .setEnergyConsumption(24)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectrifiedCrucible(itemGroups.electricity, ZentrixFunItems.ELECTRIFIED_CRUCIBLE_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.ELECTRIFIED_CRUCIBLE.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.LEAD_INGOT.item()})
                .setCapacity(1024)
                .setEnergyConsumption(40)
                .setProcessingSpeed(2)
                .register(plugin);

        new ElectrifiedCrucible(itemGroups.electricity, ZentrixFunItems.ELECTRIFIED_CRUCIBLE_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.ELECTRIFIED_CRUCIBLE_2.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.STEEL_PLATE.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.STEEL_PLATE.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item()})
                .setCapacity(1024)
                .setEnergyConsumption(60)
                .setProcessingSpeed(4)
                .register(plugin);

        new ElectricOreGrinder(itemGroups.electricity, ZentrixFunItems.ELECTRIC_ORE_GRINDER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.DIAMOND_PICKAXE), null, ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.GILDED_IRON.item()})
                .setCapacity(128)
                .setEnergyConsumption(6)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricOreGrinder(itemGroups.electricity, ZentrixFunItems.ELECTRIC_ORE_GRINDER_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.DIAMOND_PICKAXE), null, ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ELECTRIC_ORE_GRINDER.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.GILDED_IRON.item()})
                .setCapacity(512)
                .setEnergyConsumption(15)
                .setProcessingSpeed(4)
                .register(plugin);

        new ElectricOreGrinder(itemGroups.electricity, ZentrixFunItems.ELECTRIC_ORE_GRINDER_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.REINFORCED_PLATE.item(), null, ZentrixFunItems.ELECTRIC_ORE_GRINDER_2.item(), null, ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.REINFORCED_PLATE.item()})
                .setCapacity(1024)
                .setEnergyConsumption(45)
                .setProcessingSpeed(10)
                .register(plugin);

        new HeatedPressureChamber(itemGroups.electricity, ZentrixFunItems.HEATED_PRESSURE_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), new ItemStack(Material.GLASS), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.LEAD_INGOT.item()})
                .setCapacity(128)
                .setEnergyConsumption(5)
                .setProcessingSpeed(1)
                .register(plugin);

        new HeatedPressureChamber(itemGroups.electricity, ZentrixFunItems.HEATED_PRESSURE_CHAMBER_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.HEATED_PRESSURE_CHAMBER.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item()})
                .setCapacity(256)
                .setEnergyConsumption(22)
                .setProcessingSpeed(5)
                .register(plugin);

        new ElectricIngotPulverizer(itemGroups.electricity, ZentrixFunItems.ELECTRIC_INGOT_PULVERIZER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.ELECTRIC_ORE_GRINDER.item(), null, ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.LEAD_INGOT.item()})
                .setCapacity(512)
                .setEnergyConsumption(7)
                .setProcessingSpeed(1)
                .register(plugin);

        new CoalGenerator(itemGroups.electricity, ZentrixFunItems.COAL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.HEATING_COIL.item(), new ItemStack(Material.FURNACE), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.NICKEL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.NICKEL_INGOT.item(), null, ZentrixFunItems.NICKEL_INGOT.item(), null})
                .setCapacity(64)
                .setEnergyProduction(8)
                .register(plugin);

        new CoalGenerator(itemGroups.electricity, ZentrixFunItems.COAL_GENERATOR_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.MAGMA_BLOCK), ZentrixFunItems.HEATING_COIL.item(), new ItemStack(Material.MAGMA_BLOCK), ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.COAL_GENERATOR.item(), ZentrixFunItems.HARDENED_METAL_INGOT.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .setCapacity(256)
                .setEnergyProduction(15)
                .register(plugin);

        new BioGenerator(itemGroups.electricity, ZentrixFunItems.BIO_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.COMPOSTER.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), null, ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), null})
                .setCapacity(128)
                .setEnergyProduction(4)
                .register(plugin);

        new AutoDrier(itemGroups.electricity, ZentrixFunItems.AUTO_DRIER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[]{null, null, null, ZentrixFunItems.HEATING_COIL.item(), new ItemStack(Material.SMOKER), ZentrixFunItems.HEATING_COIL.item(), null, new ItemStack(Material.CAMPFIRE), null})
                .setCapacity(128)
                .setEnergyConsumption(5)
                .setProcessingSpeed(1)
                .register(plugin);

        new AutoBrewer(itemGroups.electricity, ZentrixFunItems.AUTO_BREWER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.HEATING_COIL.item(), null, ZentrixFunItems.REINFORCED_PLATE.item(), new ItemStack(Material.BREWING_STAND), ZentrixFunItems.REINFORCED_PLATE.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .setCapacity(128)
                .setEnergyConsumption(6)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricPress(itemGroups.electricity, ZentrixFunItems.ELECTRIC_PRESS, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.PISTON), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.PISTON), null, ZentrixFunItems.MEDIUM_CAPACITOR.item(), null, ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item()})
                .setCapacity(256)
                .setEnergyConsumption(8)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricPress(itemGroups.electricity, ZentrixFunItems.ELECTRIC_PRESS_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.STICKY_PISTON), ZentrixFunItems.ELECTRIC_PRESS.item(), new ItemStack(Material.STICKY_PISTON), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.BIG_CAPACITOR.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item()})
                .setCapacity(1024)
                .setEnergyConsumption(20)
                .setProcessingSpeed(3)
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.MAGNESIUM_SALT, RecipeType.HEATED_PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.MAGNESIUM_DUST.item(), ZentrixFunItems.SALT.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new MagnesiumGenerator(itemGroups.electricity, ZentrixFunItems.MAGNESIUM_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null, ZentrixFunItems.COMPRESSED_CARBON.item(), new ItemStack(Material.WATER_BUCKET), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.DURALUMIN_INGOT.item(), ZentrixFunItems.DURALUMIN_INGOT.item()})
                .setCapacity(128)
                .setEnergyProduction(18)
                .register(plugin);

        new AutoEnchanter(itemGroups.electricity, ZentrixFunItems.AUTO_ENCHANTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.ENCHANTING_TABLE), null, ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item()})
                .setCapacity(128)
                .setEnergyConsumption(9)
                .setProcessingSpeed(1)
                .register(plugin);

        new AutoEnchanter(itemGroups.electricity, ZentrixFunItems.AUTO_ENCHANTER_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.BIG_CAPACITOR.item(), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.AUTO_ENCHANTER.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.SYNTHETIC_DIAMOND.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item()})
                .setCapacity(1024)
                .setEnergyConsumption(24)
                .setProcessingSpeed(3)
                .register(plugin);

        new AutoDisenchanter(itemGroups.electricity, ZentrixFunItems.AUTO_DISENCHANTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.REDSTONE), new ItemStack(Material.ANVIL), new ItemStack(Material.REDSTONE), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.AUTO_ENCHANTER.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item()})
                .setCapacity(128)
                .setEnergyConsumption(9)
                .setProcessingSpeed(1)
                .register(plugin);

        new AutoDisenchanter(itemGroups.electricity, ZentrixFunItems.AUTO_DISENCHANTER_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_PLATE.item(), new ItemStack(Material.ANVIL), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.AUTO_DISENCHANTER.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.BIG_CAPACITOR.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item()})
                .setCapacity(1024)
                .setEnergyConsumption(24)
                .setProcessingSpeed(3)
                .register(plugin);

        new AutoAnvil(itemGroups.electricity, 10, ZentrixFunItems.AUTO_ANVIL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.ANVIL), null, ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), new ItemStack(Material.IRON_BLOCK), new ItemStack(Material.IRON_BLOCK), new ItemStack(Material.IRON_BLOCK)})
                .setCapacity(128)
                .setEnergyConsumption(12)
                .setProcessingSpeed(1)
                .register(plugin);

        new AutoAnvil(itemGroups.electricity, 25, ZentrixFunItems.AUTO_ANVIL_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.AUTO_ANVIL.item(), null, ZentrixFunItems.STEEL_PLATE.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.STEEL_PLATE.item(), new ItemStack(Material.IRON_BLOCK), new ItemStack(Material.IRON_BLOCK), new ItemStack(Material.IRON_BLOCK)})
                .setCapacity(256)
                .setEnergyConsumption(16)
                .setProcessingSpeed(1)
                .register(plugin);

        new BookBinder(itemGroups.electricity, ZentrixFunItems.BOOK_BINDER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.ENCHANTING_TABLE), null, new ItemStack(Material.BOOKSHELF), ZentrixFunItems.HARDENED_METAL_INGOT.item(), new ItemStack(Material.BOOKSHELF), ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.SYNTHETIC_SAPPHIRE.item()})
                .setCapacity(256)
                .setEnergyConsumption(16)
                .setProcessingSpeed(1)
                .register(plugin);

        new Multimeter(itemGroups.technicalGadgets, ZentrixFunItems.MULTIMETER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.COPPER_INGOT.item(), null, ZentrixFunItems.COPPER_INGOT.item(), null, ZentrixFunItems.REDSTONE_ALLOY.item(), null, null, ZentrixFunItems.GOLD_6K.item(), null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.technicalComponents, ZentrixFunItems.PLASTIC_SHEET, RecipeType.HEATED_PRESSURE_CHAMBER,
                new ItemStack[] {null, null, null, null, ZentrixFunItems.OIL_BUCKET.item(), null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.PLASTIC_SHEET, 8).item())
                .register(plugin);

        new UnplaceableBlock(itemGroups.technicalComponents, ZentrixFunItems.ANDROID_MEMORY_CORE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BRASS_INGOT.item(), new ItemStack(Material.ORANGE_STAINED_GLASS), ZentrixFunItems.BRASS_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.TIN_DUST.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.BRASS_INGOT.item(), new ItemStack(Material.ORANGE_STAINED_GLASS), ZentrixFunItems.BRASS_INGOT.item()})
                .register(plugin);

        new GPSTransmitter(itemGroups.gps, 1, ZentrixFunItems.GPS_TRANSMITTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.ADVANCED_CIRCUIT_BOARD.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.STEEL_INGOT.item()}) {

            @Override
            public int getMultiplier(int y) {
                return y;
            }

            @Override
            public int getEnergyConsumption() {
                return 1;
            }

        }.register(plugin);

        new GPSTransmitter(itemGroups.gps, 2, ZentrixFunItems.GPS_TRANSMITTER_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GPS_TRANSMITTER.item(), ZentrixFunItems.BRONZE_INGOT.item(), ZentrixFunItems.GPS_TRANSMITTER.item(), ZentrixFunItems.BRONZE_INGOT.item(), ZentrixFunItems.CARBON.item(), ZentrixFunItems.BRONZE_INGOT.item(), ZentrixFunItems.GPS_TRANSMITTER.item(), ZentrixFunItems.BRONZE_INGOT.item(), ZentrixFunItems.GPS_TRANSMITTER.item()}) {

            @Override
            public int getMultiplier(int y) {
                return y * 4 + 100;
            }

            @Override
            public int getEnergyConsumption() {
                return 3;
            }

        }.register(plugin);

        new GPSTransmitter(itemGroups.gps, 3, ZentrixFunItems.GPS_TRANSMITTER_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GPS_TRANSMITTER_2.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.GPS_TRANSMITTER_2.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.GPS_TRANSMITTER_2.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.GPS_TRANSMITTER_2.item()}) {

            @Override
            public int getMultiplier(int y) {
                return y * 16 + 500;
            }

            @Override
            public int getEnergyConsumption() {
                return 11;
            }

        }.register(plugin);

        new GPSTransmitter(itemGroups.gps, 4, ZentrixFunItems.GPS_TRANSMITTER_4, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GPS_TRANSMITTER_3.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.GPS_TRANSMITTER_3.item(), ZentrixFunItems.NICKEL_INGOT.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.NICKEL_INGOT.item(), ZentrixFunItems.GPS_TRANSMITTER_3.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.GPS_TRANSMITTER_3.item()}) {

            @Override
            public int getMultiplier(int y) {
                return y * 64 + 2100;
            }

            @Override
            public int getEnergyConsumption() {
                return 43;
            }

        }.register(plugin);

        new GPSControlPanel(itemGroups.gps, ZentrixFunItems.GPS_CONTROL_PANEL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.COBALT_INGOT.item(), ZentrixFunItems.ADVANCED_CIRCUIT_BOARD.item(), ZentrixFunItems.COBALT_INGOT.item(), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item()})
                .register(plugin);

        new GPSMarkerTool(itemGroups.gps, ZentrixFunItems.GPS_MARKER_TOOL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.ELECTRO_MAGNET.item(), null, new ItemStack(Material.LAPIS_LAZULI), ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), new ItemStack(Material.LAPIS_LAZULI), new ItemStack(Material.REDSTONE), ZentrixFunItems.REDSTONE_ALLOY.item(), new ItemStack(Material.REDSTONE)})
                .register(plugin);

        new ZentrixFunItem(itemGroups.gps, ZentrixFunItems.GPS_EMERGENCY_TRANSMITTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.ELECTRO_MAGNET.item(), null, null, ZentrixFunItems.GPS_TRANSMITTER.item(), null, null, ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), null})
                .register(plugin);

        new AndroidInterface(itemGroups.androids, ZentrixFunItems.ANDROID_INTERFACE_ITEMS, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), new ItemStack(Material.BLUE_STAINED_GLASS), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.PLASTIC_SHEET.item()})
                .register(plugin);

        new AndroidInterface(itemGroups.androids, ZentrixFunItems.ANDROID_INTERFACE_FUEL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.PLASTIC_SHEET.item(), new ItemStack(Material.RED_STAINED_GLASS), ZentrixFunItems.BASIC_CIRCUIT_BOARD.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.PLASTIC_SHEET.item()})
                .register(plugin);

        new ProgrammableAndroid(itemGroups.androids, 1, ZentrixFunItems.PROGRAMMABLE_ANDROID, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.ANDROID_MEMORY_CORE.item(), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.COAL_GENERATOR.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.CHEST), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.PLASTIC_SHEET.item()})
                .register(plugin);

        new MinerAndroid(itemGroups.androids, 1, ZentrixFunItems.PROGRAMMABLE_ANDROID_MINER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.DIAMOND_PICKAXE), ZentrixFunItems.PROGRAMMABLE_ANDROID.item(), new ItemStack(Material.DIAMOND_PICKAXE), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new FarmerAndroid(itemGroups.androids, 1, ZentrixFunItems.PROGRAMMABLE_ANDROID_FARMER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.DIAMOND_HOE), ZentrixFunItems.PROGRAMMABLE_ANDROID.item(), new ItemStack(Material.DIAMOND_HOE), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new WoodcutterAndroid(itemGroups.androids, 1, ZentrixFunItems.PROGRAMMABLE_ANDROID_WOODCUTTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.DIAMOND_AXE), ZentrixFunItems.PROGRAMMABLE_ANDROID.item(), new ItemStack(Material.DIAMOND_AXE), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new FishermanAndroid(itemGroups.androids, 1, ZentrixFunItems.PROGRAMMABLE_ANDROID_FISHERMAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.FISHING_ROD), ZentrixFunItems.PROGRAMMABLE_ANDROID.item(), new ItemStack(Material.FISHING_ROD), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new ButcherAndroid(itemGroups.androids, 1, ZentrixFunItems.PROGRAMMABLE_ANDROID_BUTCHER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.GPS_TRANSMITTER.item(), null, new ItemStack(Material.DIAMOND_SWORD), ZentrixFunItems.PROGRAMMABLE_ANDROID.item(), new ItemStack(Material.DIAMOND_SWORD), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new ProgrammableAndroid(itemGroups.androids, 2, ZentrixFunItems.PROGRAMMABLE_ANDROID_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.ANDROID_MEMORY_CORE.item(), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.COMBUSTION_REACTOR.item(), ZentrixFunItems.PROGRAMMABLE_ANDROID.item(), new ItemStack(Material.CHEST), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.PLASTIC_SHEET.item()})
                .register(plugin);

        new FishermanAndroid(itemGroups.androids, 2, ZentrixFunItems.PROGRAMMABLE_ANDROID_2_FISHERMAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.FISHING_ROD), ZentrixFunItems.PROGRAMMABLE_ANDROID_2.item(), new ItemStack(Material.FISHING_ROD), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new ButcherAndroid(itemGroups.androids, 2, ZentrixFunItems.PROGRAMMABLE_ANDROID_2_BUTCHER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.GPS_TRANSMITTER.item(), null, new ItemStack(Material.DIAMOND_SWORD), ZentrixFunItems.PROGRAMMABLE_ANDROID_2.item(), new ItemStack(Material.DIAMOND_SWORD), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new FarmerAndroid(itemGroups.androids, 2, ZentrixFunItems.PROGRAMMABLE_ANDROID_2_FARMER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.GPS_TRANSMITTER.item(), null, new ItemStack(Material.DIAMOND_HOE), ZentrixFunItems.PROGRAMMABLE_ANDROID_2.item(), new ItemStack(Material.DIAMOND_HOE), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new ProgrammableAndroid(itemGroups.androids, 3, ZentrixFunItems.PROGRAMMABLE_ANDROID_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.ANDROID_MEMORY_CORE.item(), ZentrixFunItems.PLASTIC_SHEET.item(), ZentrixFunItems.NUCLEAR_REACTOR.item(), ZentrixFunItems.PROGRAMMABLE_ANDROID_2.item(), new ItemStack(Material.CHEST), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.BLISTERING_INGOT_3.item()})
                .register(plugin);

        new FishermanAndroid(itemGroups.androids, 3, ZentrixFunItems.PROGRAMMABLE_ANDROID_3_FISHERMAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, null, new ItemStack(Material.FISHING_ROD), ZentrixFunItems.PROGRAMMABLE_ANDROID_3.item(), new ItemStack(Material.FISHING_ROD), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new ButcherAndroid(itemGroups.androids, 3, ZentrixFunItems.PROGRAMMABLE_ANDROID_3_BUTCHER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.GPS_TRANSMITTER_3.item(), null, new ItemStack(Material.DIAMOND_SWORD), ZentrixFunItems.PROGRAMMABLE_ANDROID_3.item(), new ItemStack(Material.DIAMOND_SWORD), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new ElementalRune(itemGroups.magicalResources, ZentrixFunItems.BLANK_RUNE,
                new ItemStack[] {new ItemStack(Material.STONE), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.STONE), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.OBSIDIAN), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.STONE), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.STONE)})
                .register(plugin);

        new ElementalRune(itemGroups.magicalResources, ZentrixFunItems.AIR_RUNE,
                new ItemStack[] {new ItemStack(Material.FEATHER), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.FEATHER), new ItemStack(Material.GHAST_TEAR), ZentrixFunItems.BLANK_RUNE.item(), new ItemStack(Material.GHAST_TEAR), new ItemStack(Material.FEATHER), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.FEATHER)},
                new ZentrixFunItemStack(ZentrixFunItems.AIR_RUNE, 4).item())
                .register(plugin);

        new ElementalRune(itemGroups.magicalResources, ZentrixFunItems.EARTH_RUNE,
                new ItemStack[] {new ItemStack(Material.DIRT), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.STONE), new ItemStack(Material.OBSIDIAN), ZentrixFunItems.BLANK_RUNE.item(), new ItemStack(Material.OBSIDIAN), new ItemStack(Material.STONE), ZentrixFunItems.MAGIC_LUMP_1.item(), new ItemStack(Material.DIRT)},
                new ZentrixFunItemStack(ZentrixFunItems.EARTH_RUNE, 4).item())
                .register(plugin);

        new ElementalRune(itemGroups.magicalResources, ZentrixFunItems.FIRE_RUNE,
                new ItemStack[] {new ItemStack(Material.FIRE_CHARGE), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.FIRE_CHARGE), new ItemStack(Material.BLAZE_POWDER), ZentrixFunItems.EARTH_RUNE.item(), new ItemStack(Material.FLINT_AND_STEEL), new ItemStack(Material.FIRE_CHARGE), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.FIRE_CHARGE)},
                new ZentrixFunItemStack(ZentrixFunItems.FIRE_RUNE, 4).item())
                .register(plugin);

        new ElementalRune(itemGroups.magicalResources, ZentrixFunItems.WATER_RUNE,
                new ItemStack[] {new ItemStack(Material.SALMON), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.WATER_BUCKET), new ItemStack(Material.SAND), ZentrixFunItems.BLANK_RUNE.item(), new ItemStack(Material.SAND), new ItemStack(Material.WATER_BUCKET), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.COD)},
                new ZentrixFunItemStack(ZentrixFunItems.WATER_RUNE, 4).item())
                .register(plugin);

        new ElementalRune(itemGroups.magicalResources, ZentrixFunItems.ENDER_RUNE,
                new ItemStack[] {new ItemStack(Material.ENDER_PEARL), ZentrixFunItems.ENDER_LUMP_3.item(), new ItemStack(Material.ENDER_PEARL), new ItemStack(Material.ENDER_EYE), ZentrixFunItems.BLANK_RUNE.item(), new ItemStack(Material.ENDER_EYE), new ItemStack(Material.ENDER_PEARL), ZentrixFunItems.ENDER_LUMP_3.item(), new ItemStack(Material.ENDER_PEARL)},
                new ZentrixFunItemStack(ZentrixFunItems.ENDER_RUNE, 6).item())
                .register(plugin);

        new ElementalRune(itemGroups.magicalResources, ZentrixFunItems.LIGHTNING_RUNE,
                new ItemStack[] {new ItemStack(Material.IRON_INGOT), ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.IRON_INGOT), ZentrixFunItems.AIR_RUNE.item(), new ItemStack(Material.PHANTOM_MEMBRANE), ZentrixFunItems.WATER_RUNE.item(), new ItemStack(Material.IRON_INGOT), ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.IRON_INGOT)},
                new ZentrixFunItemStack(ZentrixFunItems.LIGHTNING_RUNE, 4).item())
                .register(plugin);

        new ElementalRune(itemGroups.magicalResources, ZentrixFunItems.RAINBOW_RUNE,
                new ItemStack[] {new ItemStack(Material.RED_DYE), ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.CYAN_DYE), new ItemStack(Material.WHITE_WOOL), ZentrixFunItems.ENDER_RUNE.item(), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.YELLOW_DYE), ZentrixFunItems.ENDER_LUMP_3.item(), new ItemStack(Material.MAGENTA_DYE)})
                .register(plugin);

        new SoulboundRune(itemGroups.magicalResources, ZentrixFunItems.SOULBOUND_RUNE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.ENDER_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.MAGIC_LUMP_3.item()})
                .register(plugin);

        new EnchantmentRune(itemGroups.magicalResources, ZentrixFunItems.ENCHANTMENT_RUNE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.MAGICAL_GLASS.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.MAGICAL_GLASS.item(), ZentrixFunItems.LIGHTNING_RUNE.item(), ZentrixFunItems.MAGICAL_GLASS.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.MAGICAL_GLASS.item(), ZentrixFunItems.MAGIC_LUMP_3.item()})
                .register(plugin);

        new InfernalBonemeal(itemGroups.magicalGadgets, ZentrixFunItems.INFERNAL_BONEMEAL, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.NETHER_WART), ZentrixFunItems.EARTH_RUNE.item(), new ItemStack(Material.NETHER_WART), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.BONE_MEAL), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.NETHER_WART), new ItemStack(Material.BLAZE_POWDER), new ItemStack(Material.NETHER_WART)},
                new ZentrixFunItemStack(ZentrixFunItems.INFERNAL_BONEMEAL, 8).item())
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalGadgets, ZentrixFunItems.ELYTRA_SCALE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.AIR_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item(), new ItemStack(Material.PHANTOM_MEMBRANE), new ItemStack(Material.FEATHER), new ItemStack(Material.PHANTOM_MEMBRANE), ZentrixFunItems.ENDER_LUMP_3.item(), ZentrixFunItems.AIR_RUNE.item(), ZentrixFunItems.ENDER_LUMP_3.item()})
                .register(plugin);

        new VanillaItem(itemGroups.magicalGadgets, new ItemStack(Material.ELYTRA), "ELYTRA", RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.ELYTRA_SCALE.item(), ZentrixFunItems.AIR_RUNE.item(), ZentrixFunItems.ELYTRA_SCALE.item(), ZentrixFunItems.AIR_RUNE.item(), new ItemStack(Material.LEATHER_CHESTPLATE), ZentrixFunItems.AIR_RUNE.item(), ZentrixFunItems.ELYTRA_SCALE.item(), ZentrixFunItems.AIR_RUNE.item(), ZentrixFunItems.ELYTRA_SCALE.item()})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalGadgets, ZentrixFunItems.INFUSED_ELYTRA, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.ELYTRA_SCALE.item(), ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), new ItemStack(Material.ELYTRA), ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.ELYTRA_SCALE.item(), ZentrixFunItems.FLASK_OF_KNOWLEDGE.item()})
                .register(plugin);

        new SoulboundItem(itemGroups.magicalGadgets, ZentrixFunItems.SOULBOUND_ELYTRA, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.ELYTRA_SCALE.item(), new ItemStack(Material.ELYTRA), ZentrixFunItems.ELYTRA_SCALE.item(), ZentrixFunItems.FLASK_OF_KNOWLEDGE.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.FLASK_OF_KNOWLEDGE.item()})
                .register(plugin);

        new VanillaItem(itemGroups.magicalGadgets, new ItemStack(Material.TRIDENT), "TRIDENT", RecipeType.ANCIENT_ALTAR,
                new ItemStack[] { new ItemStack(Material.NAUTILUS_SHELL), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), new ItemStack(Material.NAUTILUS_SHELL), ZentrixFunItems.STAFF_WATER.item(), new ItemStack(Material.DIAMOND_SWORD), ZentrixFunItems.STAFF_WATER.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), new ItemStack(Material.NETHER_STAR), ZentrixFunItems.MAGIC_LUMP_3.item()})
                .register(plugin);

        new VanillaItem(itemGroups.magicalGadgets, new ItemStack(Material.TOTEM_OF_UNDYING), "TOTEM_OF_UNDYING", RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), new ItemStack(Material.EMERALD_BLOCK), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.COMMON_TALISMAN.item(), ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item(), new ItemStack(Material.EMERALD_BLOCK), ZentrixFunItems.ESSENCE_OF_AFTERLIFE.item()})
                .register(plugin);

        new RainbowBlock(itemGroups.magicalGadgets, ZentrixFunItems.RAINBOW_WOOL, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.WHITE_WOOL), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.WHITE_WOOL)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_WOOL, 8).item(), new RainbowTickHandler(ColoredMaterial.WOOL))
                .register(plugin);

        new RainbowBlock(itemGroups.magicalGadgets, ZentrixFunItems.RAINBOW_GLASS, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.WHITE_STAINED_GLASS), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.WHITE_STAINED_GLASS)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLASS, 8).item(), new RainbowTickHandler(ColoredMaterial.STAINED_GLASS))
                .register(plugin);

        new RainbowBlock(itemGroups.magicalGadgets, ZentrixFunItems.RAINBOW_GLASS_PANE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLASS_PANE, 8).item(), new RainbowTickHandler(ColoredMaterial.STAINED_GLASS_PANE))
                .register(plugin);

        new RainbowBlock(itemGroups.magicalGadgets, ZentrixFunItems.RAINBOW_CLAY, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.WHITE_TERRACOTTA), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.WHITE_TERRACOTTA)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_CLAY, 8).item(), new RainbowTickHandler(ColoredMaterial.TERRACOTTA))
                .register(plugin);

        new RainbowBlock(itemGroups.magicalGadgets, ZentrixFunItems.RAINBOW_CONCRETE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.WHITE_CONCRETE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.WHITE_CONCRETE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_CONCRETE, 8).item(), new RainbowTickHandler(ColoredMaterial.CONCRETE))
                .register(plugin);

        new RainbowBlock(itemGroups.magicalGadgets, ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA, 8).item(), new RainbowTickHandler(ColoredMaterial.GLAZED_TERRACOTTA))
                .register(plugin);

        // Christmas

        new RainbowBlock(itemGroups.christmas, ZentrixFunItems.RAINBOW_WOOL_XMAS, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.GREEN_DYE), new ItemStack(Material.WHITE_WOOL), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.GREEN_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_WOOL_XMAS, 2).item(), new RainbowTickHandler(Material.RED_WOOL, Material.GREEN_WOOL))
                .register(plugin);

        new RainbowBlock(itemGroups.christmas, ZentrixFunItems.RAINBOW_GLASS_XMAS, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.GREEN_DYE), new ItemStack(Material.WHITE_STAINED_GLASS), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.GREEN_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLASS_XMAS, 2).item(), new RainbowTickHandler(Material.RED_STAINED_GLASS, Material.GREEN_STAINED_GLASS))
                .register(plugin);

        new RainbowBlock(itemGroups.christmas, ZentrixFunItems.RAINBOW_GLASS_PANE_XMAS, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.GREEN_DYE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.GREEN_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLASS_PANE_XMAS, 2).item(), new RainbowTickHandler(Material.RED_STAINED_GLASS_PANE, Material.GREEN_STAINED_GLASS_PANE))
                .register(plugin);

        new RainbowBlock(itemGroups.christmas, ZentrixFunItems.RAINBOW_CLAY_XMAS, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.GREEN_DYE), new ItemStack(Material.WHITE_TERRACOTTA), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.GREEN_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_CLAY_XMAS, 2).item(), new RainbowTickHandler(Material.RED_TERRACOTTA, Material.GREEN_TERRACOTTA))
                .register(plugin);

        new RainbowBlock(itemGroups.christmas, ZentrixFunItems.RAINBOW_CONCRETE_XMAS, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.GREEN_DYE), new ItemStack(Material.WHITE_CONCRETE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.GREEN_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_CONCRETE_XMAS, 2).item(), new RainbowTickHandler(Material.RED_CONCRETE, Material.GREEN_CONCRETE))
                .register(plugin);

        new RainbowBlock(itemGroups.christmas, ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA_XMAS, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.GREEN_DYE), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.GREEN_DYE), ZentrixFunItems.CHRISTMAS_COOKIE.item(), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA_XMAS, 2).item(), new RainbowTickHandler(Material.RED_GLAZED_TERRACOTTA, Material.GREEN_GLAZED_TERRACOTTA))
                .register(plugin);

        // Valentines Day

        new RainbowBlock(itemGroups.valentinesDay, ZentrixFunItems.RAINBOW_WOOL_VALENTINE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.PINK_DYE), new ItemStack(Material.WHITE_WOOL), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.PINK_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_WOOL_VALENTINE, 2).item(), new RainbowTickHandler(Material.MAGENTA_WOOL, Material.PINK_WOOL))
                .register(plugin);

        new RainbowBlock(itemGroups.valentinesDay, ZentrixFunItems.RAINBOW_GLASS_VALENTINE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.PINK_DYE), new ItemStack(Material.WHITE_STAINED_GLASS), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.PINK_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLASS_VALENTINE, 2).item(), new RainbowTickHandler(Material.MAGENTA_STAINED_GLASS, Material.PINK_STAINED_GLASS))
                .register(plugin);

        new RainbowBlock(itemGroups.valentinesDay, ZentrixFunItems.RAINBOW_GLASS_PANE_VALENTINE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.PINK_DYE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.PINK_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLASS_PANE_VALENTINE, 2).item(), new RainbowTickHandler(Material.MAGENTA_STAINED_GLASS_PANE, Material.PINK_STAINED_GLASS_PANE))
                .register(plugin);

        new RainbowBlock(itemGroups.valentinesDay, ZentrixFunItems.RAINBOW_CLAY_VALENTINE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.PINK_DYE), new ItemStack(Material.WHITE_TERRACOTTA), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.PINK_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_CLAY_VALENTINE, 2).item(), new RainbowTickHandler(Material.MAGENTA_TERRACOTTA, Material.PINK_TERRACOTTA))
                .register(plugin);

        new RainbowBlock(itemGroups.valentinesDay, ZentrixFunItems.RAINBOW_CONCRETE_VALENTINE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.PINK_DYE), new ItemStack(Material.WHITE_CONCRETE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.PINK_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_CONCRETE_VALENTINE, 2).item(), new RainbowTickHandler(Material.MAGENTA_CONCRETE, Material.PINK_CONCRETE))
                .register(plugin);

        new RainbowBlock(itemGroups.valentinesDay, ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA_VALENTINE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.RED_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.PINK_DYE), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.PINK_DYE), new ItemStack(Material.POPPY), new ItemStack(Material.RED_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA_VALENTINE, 2).item(), new RainbowTickHandler(Material.MAGENTA_GLAZED_TERRACOTTA, Material.PINK_GLAZED_TERRACOTTA))
                .register(plugin);

        // Halloween

        new RainbowBlock(itemGroups.halloween, ZentrixFunItems.RAINBOW_WOOL_HALLOWEEN, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.ORANGE_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.WHITE_WOOL), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_WOOL), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.ORANGE_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_WOOL_HALLOWEEN, 2).item(), new RainbowTickHandler(Material.ORANGE_WOOL, Material.BLACK_WOOL))
                .register(plugin);

        new RainbowBlock(itemGroups.halloween, ZentrixFunItems.RAINBOW_GLASS_HALLOWEEN, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.ORANGE_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.WHITE_STAINED_GLASS), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_STAINED_GLASS), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.ORANGE_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLASS_HALLOWEEN, 2).item(), new RainbowTickHandler(Material.ORANGE_STAINED_GLASS, Material.BLACK_STAINED_GLASS))
                .register(plugin);

        new RainbowBlock(itemGroups.halloween, ZentrixFunItems.RAINBOW_GLASS_PANE_HALLOWEEN, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.ORANGE_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_STAINED_GLASS_PANE), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.ORANGE_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLASS_PANE_HALLOWEEN, 2).item(), new RainbowTickHandler(Material.ORANGE_STAINED_GLASS_PANE, Material.BLACK_STAINED_GLASS_PANE))
                .register(plugin);

        new RainbowBlock(itemGroups.halloween, ZentrixFunItems.RAINBOW_CLAY_HALLOWEEN, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.ORANGE_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.WHITE_TERRACOTTA), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_TERRACOTTA), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.ORANGE_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_CLAY_HALLOWEEN, 2).item(), new RainbowTickHandler(Material.ORANGE_TERRACOTTA, Material.BLACK_TERRACOTTA))
                .register(plugin);

        new RainbowBlock(itemGroups.halloween, ZentrixFunItems.RAINBOW_CONCRETE_HALLOWEEN, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.ORANGE_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.WHITE_CONCRETE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_CONCRETE), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.ORANGE_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_CONCRETE_HALLOWEEN, 2).item(), new RainbowTickHandler(Material.ORANGE_CONCRETE, Material.BLACK_CONCRETE))
                .register(plugin);

        new RainbowBlock(itemGroups.halloween, ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA_HALLOWEEN, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.ORANGE_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.WHITE_GLAZED_TERRACOTTA), new ItemStack(Material.BLACK_DYE), new ItemStack(Material.PUMPKIN), new ItemStack(Material.ORANGE_DYE)},
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA_HALLOWEEN, 2).item(), new RainbowTickHandler(Material.ORANGE_GLAZED_TERRACOTTA, Material.BLACK_GLAZED_TERRACOTTA))
                .register(plugin);

        new WitherProofBlock(itemGroups.technicalComponents, ZentrixFunItems.WITHER_PROOF_GLASS, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.HARDENED_GLASS.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.LEAD_INGOT.item()},
                new ZentrixFunItemStack(ZentrixFunItems.WITHER_PROOF_GLASS, 4).item())
                .register(plugin);

        new GEOScanner(itemGroups.gps, ZentrixFunItems.GPS_GEO_SCANNER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, null, ZentrixFunItems.ELECTRO_MAGNET.item(), null, ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ELECTRO_MAGNET.item()})
                .register(plugin);

        new PortableGEOScanner(itemGroups.gps, ZentrixFunItems.PORTABLE_GEO_SCANNER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.ELECTRO_MAGNET.item(), new ItemStack(Material.COMPASS), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.GPS_MARKER_TOOL.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.SOLDER_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.SOLDER_INGOT.item()})
                .register(plugin);

        new OilPump(itemGroups.gps, ZentrixFunItems.OIL_PUMP, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.STEEL_INGOT.item(), null, new ItemStack(Material.BUCKET), null})
                .setCapacity(256)
                .setEnergyConsumption(14)
                .setProcessingSpeed(1)
                .register(plugin);

        new GEOMiner(itemGroups.gps, ZentrixFunItems.GEO_MINER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.DIAMOND_PICKAXE), ZentrixFunItems.MEDIUM_CAPACITOR.item(), new ItemStack(Material.DIAMOND_PICKAXE), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.OIL_PUMP.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .setCapacity(512)
                .setEnergyConsumption(24)
                .setProcessingSpeed(1)
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.OIL_BUCKET, new RecipeType(new NamespacedKey(plugin, "oil_pump"), ZentrixFunItems.OIL_PUMP),
                new ItemStack[] {null, null, null, null, new ItemStack(Material.BUCKET), null, null, null, null})
                .register(plugin);

        new ZentrixFunItem(itemGroups.resources, ZentrixFunItems.FUEL_BUCKET, RecipeType.REFINERY,
                new ItemStack[] {null, null, null, null, ZentrixFunItems.OIL_BUCKET.item(), null, null, null, null})
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.MODERATE, ZentrixFunItems.NETHER_ICE, RecipeType.GEO_MINER,
                new ItemStack[] {null, null, null, null, null, null, null, null, null})
                .register(plugin);

        new Refinery(itemGroups.electricity, ZentrixFunItems.REFINERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.HARDENED_GLASS.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.HARDENED_GLASS.item(), ZentrixFunItems.HARDENED_GLASS.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.HARDENED_GLASS.item(), new ItemStack(Material.PISTON), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.PISTON)})
                .setCapacity(256)
                .setEnergyConsumption(16)
                .setProcessingSpeed(1)
                .register(plugin);

        new LavaGenerator(itemGroups.electricity, ZentrixFunItems.LAVA_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.GOLD_16K.item(), null, ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.HEATING_COIL.item()})
                .setCapacity(512)
                .setEnergyProduction(10)
                .register(plugin);

        new LavaGenerator(itemGroups.electricity, ZentrixFunItems.LAVA_GENERATOR_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.LAVA_GENERATOR.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.COMPRESSED_CARBON.item(), ZentrixFunItems.HEATING_COIL.item()})
                .setCapacity(1024)
                .setEnergyProduction(20)
                .register(plugin);

        new CombustionGenerator(itemGroups.electricity, ZentrixFunItems.COMBUSTION_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.STEEL_INGOT.item(), null, ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.STEEL_INGOT.item(), ZentrixFunItems.HEATING_COIL.item()})
                .setCapacity(256)
                .setEnergyProduction(12)
                .register(plugin);

        new TeleporterPylon(itemGroups.gps, ZentrixFunItems.GPS_TELEPORTER_PYLON, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.ZINC_INGOT.item(), new ItemStack(Material.GLASS), ZentrixFunItems.ZINC_INGOT.item(), new ItemStack(Material.GLASS), ZentrixFunItems.HEATING_COIL.item(), new ItemStack(Material.GLASS), ZentrixFunItems.ZINC_INGOT.item(), new ItemStack(Material.GLASS), ZentrixFunItems.ZINC_INGOT.item()},
                new ZentrixFunItemStack(ZentrixFunItems.GPS_TELEPORTER_PYLON, 8).item())
                .register(plugin);

        new Teleporter(itemGroups.gps, ZentrixFunItems.GPS_TELEPORTATION_MATRIX, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GPS_TELEPORTER_PYLON.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.GPS_TELEPORTER_PYLON.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.GPS_CONTROL_PANEL.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.GPS_TELEPORTER_PYLON.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.GPS_TELEPORTER_PYLON.item()})
                .register(plugin);

        new PortableTeleporter(itemGroups.gps, ZentrixFunItems.PORTABLE_TELEPORTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.GPS_TRANSMITTER_3.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.GPS_TELEPORTATION_MATRIX.item(), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.BLISTERING_INGOT_3.item()})
                .register(plugin);

        new SharedActivationPlate(itemGroups.gps, ZentrixFunItems.GPS_ACTIVATION_DEVICE_SHARED, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.STONE_PRESSURE_PLATE), null, new ItemStack(Material.REDSTONE), ZentrixFunItems.GPS_TRANSMITTER.item(), new ItemStack(Material.REDSTONE), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.BILLON_INGOT.item()})
                .register(plugin);

        new PersonalActivationPlate(itemGroups.gps, ZentrixFunItems.GPS_ACTIVATION_DEVICE_PERSONAL, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.LEAD_INGOT.item(), null, ZentrixFunItems.COBALT_INGOT.item(), ZentrixFunItems.GPS_ACTIVATION_DEVICE_SHARED.item(), ZentrixFunItems.COBALT_INGOT.item(), null, ZentrixFunItems.LEAD_INGOT.item(), null})
                .register(plugin);

        new InfusedHopper(itemGroups.magicalGadgets, ZentrixFunItems.INFUSED_HOPPER, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {new ItemStack(Material.OBSIDIAN), ZentrixFunItems.EARTH_RUNE.item(), new ItemStack(Material.HOPPER), ZentrixFunItems.ENDER_RUNE.item(), ZentrixFunItems.INFUSED_MAGNET.item(), ZentrixFunItems.ENDER_RUNE.item(), new ItemStack(Material.HOPPER), ZentrixFunItems.EARTH_RUNE.item(), new ItemStack(Material.OBSIDIAN)})
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.HIGH, ZentrixFunItems.BLISTERING_INGOT, RecipeType.HEATED_PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.GOLD_24K.item(), ZentrixFunItems.URANIUM.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.VERY_HIGH, ZentrixFunItems.BLISTERING_INGOT_2, RecipeType.HEATED_PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.BLISTERING_INGOT.item(), ZentrixFunItems.CARBONADO.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.VERY_HIGH, ZentrixFunItems.BLISTERING_INGOT_3, RecipeType.HEATED_PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.BLISTERING_INGOT_2.item(), new ItemStack(Material.NETHER_STAR), null, null, null, null, null, null, null})
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.VERY_HIGH, ZentrixFunItems.ENRICHED_NETHER_ICE, RecipeType.HEATED_PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.NETHER_ICE.item(), ZentrixFunItems.PLUTONIUM.item(), null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.ENRICHED_NETHER_ICE, 4).item())
                .register(plugin);

        new ElevatorPlate(itemGroups.gps, ZentrixFunItems.ELEVATOR_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.STONE_PRESSURE_PLATE), null, new ItemStack(Material.PISTON), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.PISTON), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item()},
                new ZentrixFunItemStack(ZentrixFunItems.ELEVATOR_PLATE, 2).item())
                .register(plugin);

        new FoodFabricator(itemGroups.electricity, ZentrixFunItems.FOOD_FABRICATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.TIN_CAN.item(), ZentrixFunItems.SMALL_CAPACITOR.item(), ZentrixFunItems.TIN_CAN.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .setCapacity(256)
                .setEnergyConsumption(7)
                .setProcessingSpeed(1)
                .register(plugin);

        new FoodFabricator(itemGroups.electricity, ZentrixFunItems.FOOD_FABRICATOR_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.FOOD_FABRICATOR.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), null, ZentrixFunItems.ELECTRO_MAGNET.item(), null})
                .setCapacity(512)
                .setEnergyConsumption(24)
                .setProcessingSpeed(6)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.WHEAT_ORGANIC_FOOD, Material.WHEAT)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.CARROT_ORGANIC_FOOD, Material.CARROT)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.POTATO_ORGANIC_FOOD, Material.POTATO)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.SEEDS_ORGANIC_FOOD, Material.WHEAT_SEEDS)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.BEETROOT_ORGANIC_FOOD, Material.BEETROOT)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.MELON_ORGANIC_FOOD, Material.MELON_SLICE)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.APPLE_ORGANIC_FOOD, Material.APPLE)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.SWEET_BERRIES_ORGANIC_FOOD, Material.SWEET_BERRIES)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.KELP_ORGANIC_FOOD, Material.DRIED_KELP)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.COCOA_ORGANIC_FOOD, Material.COCOA_BEANS)
                .register(plugin);

        new OrganicFood(itemGroups.misc, ZentrixFunItems.SEAGRASS_ORGANIC_FOOD, Material.SEAGRASS)
                .register(plugin);

        new AutoBreeder(itemGroups.electricity, ZentrixFunItems.AUTO_BREEDER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.GOLD_18K.item(), ZentrixFunItems.TIN_CAN.item(), ZentrixFunItems.GOLD_18K.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.HAY_BLOCK), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.FOOD_FABRICATOR.item(), ZentrixFunItems.LEAD_INGOT.item()})
                .register(plugin);

        new AnimalGrowthAccelerator(itemGroups.electricity, ZentrixFunItems.ANIMAL_GROWTH_ACCELERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.BLISTERING_INGOT_3.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.WHEAT_ORGANIC_FOOD.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.AUTO_BREEDER.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item()})
                .register(plugin);

        new TreeGrowthAccelerator(itemGroups.electricity, ZentrixFunItems.TREE_GROWTH_ACCELERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.CARBONADO.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.DIAMOND_AXE), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.MAGNESIUM_SALT.item(), ZentrixFunItems.BIG_CAPACITOR.item(), ZentrixFunItems.MAGNESIUM_SALT.item()})
                .register(plugin);

        new ExpCollector(itemGroups.electricity, ZentrixFunItems.EXP_COLLECTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
        new ItemStack[] {null, ZentrixFunItems.BLISTERING_INGOT_3.item(), null, ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.AUTO_ENCHANTER.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item()})
        .setEnergyConsumption(10)
        .setCapacity(1024)
        .register(plugin);

        new FoodComposter(itemGroups.electricity, ZentrixFunItems.FOOD_COMPOSTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.FOOD_FABRICATOR.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.TIN_CAN.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.TIN_CAN.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .setCapacity(256)
                .setEnergyConsumption(8)
                .setProcessingSpeed(1)
                .register(plugin);

        new FoodComposter(itemGroups.electricity, ZentrixFunItems.FOOD_COMPOSTER_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.HARDENED_METAL_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.FOOD_COMPOSTER.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), null, ZentrixFunItems.ELECTRO_MAGNET.item(), null})
                .setCapacity(512)
                .setEnergyConsumption(26)
                .setProcessingSpeed(10)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.WHEAT_FERTILIZER, ZentrixFunItems.WHEAT_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.CARROT_FERTILIZER, ZentrixFunItems.CARROT_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.POTATO_FERTILIZER, ZentrixFunItems.POTATO_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.SEEDS_FERTILIZER, ZentrixFunItems.SEEDS_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.BEETROOT_FERTILIZER, ZentrixFunItems.BEETROOT_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.MELON_FERTILIZER, ZentrixFunItems.MELON_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.APPLE_FERTILIZER, ZentrixFunItems.APPLE_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.SWEET_BERRIES_FERTILIZER, ZentrixFunItems.SWEET_BERRIES_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.KELP_FERTILIZER, ZentrixFunItems.KELP_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.COCOA_FERTILIZER, ZentrixFunItems.COCOA_ORGANIC_FOOD)
                .register(plugin);

        new OrganicFertilizer(itemGroups.misc, ZentrixFunItems.SEAGRASS_FERTILIZER, ZentrixFunItems.SEAGRASS_ORGANIC_FOOD)
                .register(plugin);

        new CropGrowthAccelerator(itemGroups.electricity, ZentrixFunItems.CROP_GROWTH_ACCELERATOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.BLISTERING_INGOT_3.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.PROGRAMMABLE_ANDROID_FARMER.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.ANIMAL_GROWTH_ACCELERATOR.item(), ZentrixFunItems.ELECTRO_MAGNET.item()}) {

            @Override
            public int getEnergyConsumption() {
                return 25;
            }

            @Override
            public int getRadius() {
                return 3;
            }

            @Override
            public int getSpeed() {
                return 3;
            }

        }.register(plugin);

        new CropGrowthAccelerator(itemGroups.electricity, ZentrixFunItems.CROP_GROWTH_ACCELERATOR_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.BLISTERING_INGOT_3.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.CROP_GROWTH_ACCELERATOR.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.ADVANCED_CIRCUIT_BOARD.item(), ZentrixFunItems.ELECTRO_MAGNET.item()}) {

            @Override
            public int getEnergyConsumption() {
                return 30;
            }

            @Override
            public int getRadius() {
                return 4;
            }

            @Override
            public int getSpeed() {
                return 4;
            }

        }.register(plugin);

        new Freezer(itemGroups.electricity, ZentrixFunItems.FREEZER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.SILVER_INGOT.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.PACKED_ICE), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.COOLING_UNIT.item(), ZentrixFunItems.MEDIUM_CAPACITOR.item(), ZentrixFunItems.COOLING_UNIT.item()})
                .setCapacity(256)
                .setEnergyConsumption(9)
                .setProcessingSpeed(1)
                .register(plugin);

        new Freezer(itemGroups.electricity, ZentrixFunItems.FREEZER_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.SILVER_INGOT.item(), null, ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.FREEZER.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.COOLING_UNIT.item(), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), ZentrixFunItems.COOLING_UNIT.item()})
                .setCapacity(256)
                .setEnergyConsumption(15)
                .setProcessingSpeed(2)
                .register(plugin);

        new Freezer(itemGroups.electricity, ZentrixFunItems.FREEZER_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.FREEZER_2.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.COOLING_UNIT.item(), ZentrixFunItems.COOLING_UNIT.item(), ZentrixFunItems.COOLING_UNIT.item()})
                .setCapacity(256)
                .setEnergyConsumption(21)
                .setProcessingSpeed(3)
                .register(plugin);

        new CoolantCell(itemGroups.technicalComponents, ZentrixFunItems.REACTOR_COOLANT_CELL, RecipeType.FREEZER,
                new ItemStack[] {new ItemStack(Material.BLUE_ICE), null, null, null, null, null, null, null, null})
                .register(plugin);

        new CoolantCell(itemGroups.technicalComponents, ZentrixFunItems.NETHER_ICE_COOLANT_CELL, RecipeType.HEATED_PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.ENRICHED_NETHER_ICE.item(), null, null, null, null, null, null, null, null},
                new ZentrixFunItemStack(ZentrixFunItems.NETHER_ICE_COOLANT_CELL, 8).item())
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.HIGH, ZentrixFunItems.NEPTUNIUM, RecipeType.NUCLEAR_REACTOR,
                new ItemStack[] {ZentrixFunItems.URANIUM.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.VERY_HIGH, ZentrixFunItems.PLUTONIUM, RecipeType.NUCLEAR_REACTOR,
                new ItemStack[] {ZentrixFunItems.NEPTUNIUM.item(), null, null, null, null, null, null, null, null})
                .register(plugin);

        new RadioactiveItem(itemGroups.resources, Radioactivity.VERY_HIGH, ZentrixFunItems.BOOSTED_URANIUM, RecipeType.HEATED_PRESSURE_CHAMBER,
                new ItemStack[] {ZentrixFunItems.PLUTONIUM.item(), ZentrixFunItems.URANIUM.item(), null, null, null, null, null, null, null})
                .register(plugin);

        new NuclearReactor(itemGroups.electricity, ZentrixFunItems.NUCLEAR_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.CARBONADO_EDGED_CAPACITOR.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.COOLING_UNIT.item(), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.LEAD_INGOT.item()}){

            @Override
            public int getEnergyProduction() {
                return 250;
            }

            @Override
            public int getCapacity() {
                return 16384;
            }

        }.register(plugin);

        new NetherStarReactor(itemGroups.electricity, ZentrixFunItems.NETHER_STAR_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BOOSTED_URANIUM.item(), ZentrixFunItems.CARBONADO_EDGED_CAPACITOR.item(), ZentrixFunItems.BOOSTED_URANIUM.item(), ZentrixFunItems.REINFORCED_PLATE.item(), new ItemStack(Material.NETHER_STAR), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item(), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.CORINTHIAN_BRONZE_INGOT.item()}){

            @Override
            public int getEnergyProduction() {
                return 512;
            }

            @Override
            public int getCapacity() {
                return 32768;
            }

        }.register(plugin);

        new UnplaceableBlock(itemGroups.cargo, ZentrixFunItems.CARGO_MOTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.HARDENED_GLASS.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.HARDENED_GLASS.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.HARDENED_GLASS.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.HARDENED_GLASS.item()},
                new ZentrixFunItemStack(ZentrixFunItems.CARGO_MOTOR, 4).item())
                .register(plugin);

        new CargoManager(itemGroups.cargo, ZentrixFunItems.CARGO_MANAGER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.HOLOGRAM_PROJECTOR.item(), null, ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.CARGO_MOTOR.item(), ZentrixFunItems.REINFORCED_PLATE.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item(), ZentrixFunItems.ANDROID_MEMORY_CORE.item(), ZentrixFunItems.ALUMINUM_BRONZE_INGOT.item()})
                .register(plugin);

        new CargoConnectorNode(itemGroups.cargo, ZentrixFunItems.CARGO_CONNECTOR_NODE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BRONZE_INGOT.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.BRONZE_INGOT.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.CARGO_MOTOR.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.BRONZE_INGOT.item(), ZentrixFunItems.SILVER_INGOT.item(), ZentrixFunItems.BRONZE_INGOT.item()},
                new ZentrixFunItemStack(ZentrixFunItems.CARGO_CONNECTOR_NODE, 4).item())
                .register(plugin);

        new CargoInputNode(itemGroups.cargo, ZentrixFunItems.CARGO_INPUT_NODE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.HOPPER), null, ZentrixFunItems.BILLON_INGOT.item(), ZentrixFunItems.CARGO_CONNECTOR_NODE.item(), ZentrixFunItems.BILLON_INGOT.item(), null, new ItemStack(Material.HOPPER), null},
                new ZentrixFunItemStack(ZentrixFunItems.CARGO_INPUT_NODE, 2).item())
                .register(plugin);

        new CargoOutputNode(itemGroups.cargo, ZentrixFunItems.CARGO_OUTPUT_NODE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.HOPPER), null, ZentrixFunItems.BRASS_INGOT.item(), ZentrixFunItems.CARGO_CONNECTOR_NODE.item(), ZentrixFunItems.BRASS_INGOT.item(), null, new ItemStack(Material.HOPPER), null},
                new ZentrixFunItemStack(ZentrixFunItems.CARGO_OUTPUT_NODE, 2).item())
                .register(plugin);

        new AdvancedCargoOutputNode(itemGroups.cargo, ZentrixFunItems.CARGO_OUTPUT_NODE_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.CARGO_MOTOR.item(), null, ZentrixFunItems.COBALT_INGOT.item(), ZentrixFunItems.CARGO_OUTPUT_NODE.item(), ZentrixFunItems.COBALT_INGOT.item(), null, ZentrixFunItems.CARGO_MOTOR.item(), null})
                .register(plugin);

        new ReactorAccessPort(itemGroups.cargo, ZentrixFunItems.REACTOR_ACCESS_PORT, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.BLISTERING_INGOT_3.item(), null, ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.CARGO_MOTOR.item(), ZentrixFunItems.LEAD_INGOT.item(), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .register(plugin);

        new FluidPump(itemGroups.electricity, ZentrixFunItems.FLUID_PUMP, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.MEDIUM_CAPACITOR.item(), null, new ItemStack(Material.BUCKET), ZentrixFunItems.CARGO_MOTOR.item(), new ItemStack(Material.BUCKET), null, ZentrixFunItems.OIL_PUMP.item(), null})
                .register(plugin);

        new TrashCan(itemGroups.cargo, ZentrixFunItems.TRASH_CAN, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.PORTABLE_DUSTBIN.item(), null, ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.CARGO_MOTOR.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item(), ZentrixFunItems.LEAD_INGOT.item(), ZentrixFunItems.ALUMINUM_INGOT.item()})
                .register(plugin);

        new CarbonPress(itemGroups.electricity, ZentrixFunItems.CARBON_PRESS, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CARBON.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.CARBON.item(), ZentrixFunItems.CARBON.item(), ZentrixFunItems.HEATED_PRESSURE_CHAMBER.item(), ZentrixFunItems.CARBON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.HEATING_COIL.item()})
                .setCapacity(256)
                .setEnergyConsumption(10)
                .setProcessingSpeed(1)
                .register(plugin);

        new CarbonPress(itemGroups.electricity, ZentrixFunItems.CARBON_PRESS_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.CARBON.item(), ZentrixFunItems.CARBON_PRESS.item(), ZentrixFunItems.CARBON.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.HEATING_COIL.item()})
                .setCapacity(512)
                .setEnergyConsumption(25)
                .setProcessingSpeed(3)
                .register(plugin);

        new CarbonPress(itemGroups.electricity, ZentrixFunItems.CARBON_PRESS_3, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.CARBONADO.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.CARBON_PRESS_2.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ELECTRO_MAGNET.item(), ZentrixFunItems.HEATING_COIL.item()})
                .setCapacity(512)
                .setEnergyConsumption(90)
                .setProcessingSpeed(15)
                .register(plugin);

        new ElectricSmeltery(itemGroups.electricity, ZentrixFunItems.ELECTRIC_SMELTERY, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.NETHER_BRICKS), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.NETHER_BRICKS), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ELECTRIC_INGOT_FACTORY.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.GILDED_IRON.item()})
                .setCapacity(512)
                .setEnergyConsumption(10)
                .setProcessingSpeed(1)
                .register(plugin);

        new ElectricSmeltery(itemGroups.electricity, ZentrixFunItems.ELECTRIC_SMELTERY_2, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.POWER_CRYSTAL.item(), ZentrixFunItems.DAMASCUS_STEEL_INGOT.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.ELECTRIC_SMELTERY.item(), ZentrixFunItems.HEATING_COIL.item(), ZentrixFunItems.GILDED_IRON.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.GILDED_IRON.item()})
                .setCapacity(1024)
                .setEnergyConsumption(20)
                .setProcessingSpeed(3)
                .register(plugin);

        new IronGolemAssembler(itemGroups.electricity, ZentrixFunItems.IRON_GOLEM_ASSEMBLER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.ADVANCED_CIRCUIT_BOARD.item(), ZentrixFunItems.BLISTERING_INGOT_3.item(), new ItemStack(Material.IRON_BLOCK), ZentrixFunItems.ANDROID_MEMORY_CORE.item(), new ItemStack(Material.IRON_BLOCK), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.CARBONADO_EDGED_CAPACITOR.item()})
                .register(plugin);

        new WitherAssembler(itemGroups.electricity, ZentrixFunItems.WITHER_ASSEMBLER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.BLISTERING_INGOT_3.item(), new ItemStack(Material.NETHER_STAR), ZentrixFunItems.BLISTERING_INGOT_3.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.ANDROID_MEMORY_CORE.item(), ZentrixFunItems.WITHER_PROOF_OBSIDIAN.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.REINFORCED_ALLOY_INGOT.item(), ZentrixFunItems.CARBONADO_EDGED_CAPACITOR.item()})
                .register(plugin);

        new TapeMeasure(itemGroups.usefulItems, ZentrixFunItems.TAPE_MEASURE, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {ZentrixFunItems.SILICON.item(), new ItemStack(Material.YELLOW_DYE), ZentrixFunItems.SILICON.item(), new ItemStack(Material.YELLOW_DYE), new ItemStack(Material.STRING), new ItemStack(Material.YELLOW_DYE), ZentrixFunItems.GILDED_IRON.item(), new ItemStack(Material.YELLOW_DYE), ZentrixFunItems.SILICON.item()})
                .register(plugin);

        MinecraftVersion minecraftVersion = ZentrixFun.getMinecraftVersion();

        new ZentrixFunItem(itemGroups.magicalArmor, ZentrixFunItems.BEE_HELMET, RecipeType.ARMOR_FORGE,
                new ItemStack[] {ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.HONEY_BLOCK), ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.HONEYCOMB_BLOCK), null, new ItemStack(Material.HONEYCOMB_BLOCK), null, null, null})
                .register(plugin);

        new BeeWings(itemGroups.magicalArmor, ZentrixFunItems.BEE_WINGS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {ZentrixFunItems.GOLD_8K.item(), null, ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.HONEYCOMB_BLOCK), new ItemStack(Material.ELYTRA), new ItemStack(Material.HONEYCOMB_BLOCK), new ItemStack(Material.HONEY_BLOCK), ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.HONEY_BLOCK)})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalArmor, ZentrixFunItems.BEE_LEGGINGS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.HONEY_BLOCK), ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.HONEYCOMB_BLOCK), null, new ItemStack(Material.HONEYCOMB_BLOCK), new ItemStack(Material.HONEYCOMB_BLOCK), null, new ItemStack(Material.HONEYCOMB_BLOCK)})
                .register(plugin);

        new LongFallBoots(itemGroups.magicalArmor, ZentrixFunItems.BEE_BOOTS, RecipeType.ARMOR_FORGE,
                new ItemStack[] {null, null, null, ZentrixFunItems.GOLD_8K.item(), null, ZentrixFunItems.GOLD_8K.item(), new ItemStack(Material.HONEY_BLOCK), null, new ItemStack(Material.HONEY_BLOCK)},
                new PotionEffect[] {new PotionEffect(VersionedPotionEffectType.JUMP_BOOST, 300, 2)},
                SoundEffect.BEE_BOOTS_FALL_SOUND)
                .register(plugin);

        new VillagerRune(itemGroups.magicalResources, ZentrixFunItems.VILLAGER_RUNE, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] {ZentrixFunItems.MAGIC_LUMP_3.item(), ZentrixFunItems.MAGICAL_GLASS.item(), new ItemStack(Material.CRYING_OBSIDIAN), ZentrixFunItems.STRANGE_NETHER_GOO.item(), ZentrixFunItems.FIRE_RUNE.item(), ZentrixFunItems.STRANGE_NETHER_GOO.item(), new ItemStack(Material.CRYING_OBSIDIAN), ZentrixFunItems.MAGICAL_GLASS.item(), ZentrixFunItems.MAGIC_LUMP_3.item()},
                new ZentrixFunItemStack(ZentrixFunItems.VILLAGER_RUNE, 3).item())
                .register(plugin);

        new StrangeNetherGoo(itemGroups.magicalResources, ZentrixFunItems.STRANGE_NETHER_GOO, RecipeType.BARTER_DROP,
                new ItemStack[] {null, null, null, null, ItemStackFactory.create(HeadTexture.PIGLIN_HEAD.getAsItemStack(), "&fPiglin"), null, null, null, null})
                .register(plugin);

        if (minecraftVersion.isAtLeast(MinecraftVersion.MINECRAFT_1_17)) {
            new Juice(itemGroups.food, ZentrixFunItems.GLOW_BERRY_JUICE, RecipeType.JUICER,
                    new ItemStack[] {new ItemStack(Material.GLOW_BERRIES), null, null, null, null, null, null, null, null})
                    .register(plugin);
        }

        new ElytraCap(itemGroups.magicalArmor, ZentrixFunItems.ELYTRA_CAP, RecipeType.ARMOR_FORGE,
                new ItemStack[] {new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.SLIME_BALL), ZentrixFunItems.ELYTRA_SCALE.item(), ZentrixFunItems.ELYTRA_SCALE.item(), ZentrixFunItems.ELYTRA_SCALE.item(), new ItemStack(Material.SLIME_BALL), new ItemStack(Material.LEATHER_HELMET), new ItemStack(Material.SLIME_BALL)})
                .register(plugin);

        new ZentrixFunItem(itemGroups.magicalResources, ZentrixFunItems.RAINBOW_LEATHER, RecipeType.ANCIENT_ALTAR,
                new ItemStack[] { new ItemStack(Material.EMERALD), new ItemStack(Material.LEATHER), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.RABBIT_HIDE), ZentrixFunItems.RAINBOW_RUNE.item(), new ItemStack(Material.RABBIT_HIDE), ZentrixFunItems.MAGIC_LUMP_2.item(), new ItemStack(Material.LEATHER), new ItemStack(Material.EMERALD) },
                new ZentrixFunItemStack(ZentrixFunItems.RAINBOW_LEATHER, 4).item())
                .register(plugin);

        new UnplaceableBlock(itemGroups.cargo, ZentrixFunItems.CRAFTING_MOTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {new ItemStack(Material.CRAFTING_TABLE), ZentrixFunItems.BLISTERING_INGOT_3.item(), new ItemStack(Material.CRAFTING_TABLE), ZentrixFunItems.REDSTONE_ALLOY.item(), ZentrixFunItems.CARGO_MOTOR.item(), ZentrixFunItems.REDSTONE_ALLOY.item(), new ItemStack(Material.CRAFTING_TABLE), ZentrixFunItems.BLISTERING_INGOT_3.item(), new ItemStack(Material.CRAFTING_TABLE)},
                new ZentrixFunItemStack(ZentrixFunItems.CRAFTING_MOTOR, 2).item())
                .register(plugin);

        new VanillaAutoCrafter(itemGroups.cargo, ZentrixFunItems.VANILLA_AUTO_CRAFTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.CARGO_MOTOR.item(), null, new ItemStack(Material.CRAFTING_TABLE), ZentrixFunItems.CRAFTING_MOTOR.item(), new ItemStack(Material.CRAFTING_TABLE), null, ZentrixFunItems.ELECTRIC_MOTOR.item(), null})
                .setCapacity(256)
                .setEnergyConsumption(16)
                .register(plugin);

        new EnhancedAutoCrafter(itemGroups.cargo, ZentrixFunItems.ENHANCED_AUTO_CRAFTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.CRAFTING_MOTOR.item(), null, new ItemStack(Material.CRAFTING_TABLE), new ItemStack(Material.DISPENSER), new ItemStack(Material.CRAFTING_TABLE), null, ZentrixFunItems.CARGO_MOTOR.item(), null})
                .setCapacity(256)
                .setEnergyConsumption(16)
                .register(plugin);

        new ArmorAutoCrafter(itemGroups.cargo, ZentrixFunItems.ARMOR_AUTO_CRAFTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, ZentrixFunItems.CRAFTING_MOTOR.item(), null, new ItemStack(Material.DISPENSER), new ItemStack(Material.ANVIL), new ItemStack(Material.DISPENSER), new ItemStack(Material.CRAFTING_TABLE), ZentrixFunItems.ELECTRIC_MOTOR.item(), new ItemStack(Material.CRAFTING_TABLE)})
                .setCapacity(256)
                .setEnergyConsumption(32)
                .register(plugin);

        new ProduceCollector(itemGroups.electricity, ZentrixFunItems.PRODUCE_COLLECTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                new ItemStack[] {null, new ItemStack(Material.HAY_BLOCK), null, new ItemStack(Material.BUCKET), ZentrixFunItems.MEDIUM_CAPACITOR.item(), new ItemStack(Material.BUCKET), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item(), ZentrixFunItems.ELECTRIC_MOTOR.item(), ZentrixFunItems.ALUMINUM_BRASS_INGOT.item()})
                .setCapacity(256)
                .setProcessingSpeed(1)
                .setEnergyConsumption(16)
                .register(plugin);

        new CrafterSmartPort(
            itemGroups.cargo,
            ZentrixFunItems.CRAFTER_SMART_PORT,
            RecipeType.ENHANCED_CRAFTING_TABLE,
            new ItemStack[] {
                null,
                ZentrixFunItems.CARGO_MOTOR,
                null,
                ItemStack.of(Material.CHEST),
                ZentrixFunItems.CRAFTING_MOTOR,
                ItemStack.of(Material.CHEST),
                null,
                ZentrixFunItems.ELECTRIC_MOTOR,
                null
            })
            .register(plugin);

        // @formatter:on
    }

    @ParametersAreNonnullByDefault
    private static void registerArmorSet(ItemGroup itemGroup, ZentrixFunItemStack baseComponent, ItemStack[] items, String idSyntax, boolean vanilla, PotionEffect[][] effects, ZentrixFunAddon addon) {
        registerArmorSet(itemGroup, baseComponent.item(), items, idSyntax, vanilla, effects, addon);
    }

    @ParametersAreNonnullByDefault
    private static void registerArmorSet(ItemGroup itemGroup, ItemStack baseComponent, ItemStack[] items, String idSyntax, boolean vanilla, PotionEffect[][] effects, ZentrixFunAddon addon) {
        String[] components = new String[] { "_HELMET", "_CHESTPLATE", "_LEGGINGS", "_BOOTS" };
        List<ItemStack[]> recipes = new ArrayList<>();

        recipes.add(new ItemStack[] { baseComponent, baseComponent, baseComponent, baseComponent, null, baseComponent, null, null, null });
        recipes.add(new ItemStack[] { baseComponent, null, baseComponent, baseComponent, baseComponent, baseComponent, baseComponent, baseComponent, baseComponent });
        recipes.add(new ItemStack[] { baseComponent, baseComponent, baseComponent, baseComponent, null, baseComponent, baseComponent, null, baseComponent });
        recipes.add(new ItemStack[] { null, null, null, baseComponent, null, baseComponent, baseComponent, null, baseComponent });

        for (int i = 0; i < 4; i++) {
            if (vanilla) {
                new VanillaItem(itemGroup, items[i], idSyntax + components[i], RecipeType.ARMOR_FORGE, recipes.get(i)).register(addon);
            } else if (i < effects.length && effects[i].length > 0) {
                new ZentrixFunArmorPiece(itemGroup, new ZentrixFunItemStack(idSyntax + components[i], items[i]), RecipeType.ARMOR_FORGE, recipes.get(i), effects[i]).register(addon);
            } else {
                new ZentrixFunItem(itemGroup, new ZentrixFunItemStack(idSyntax + components[i], items[i]), RecipeType.ARMOR_FORGE, recipes.get(i)).register(addon);
            }
        }
    }

}
