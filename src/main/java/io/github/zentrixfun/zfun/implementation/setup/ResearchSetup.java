package io.github.zentrixfun.zfun.implementation.setup;

import javax.annotation.ParametersAreNonnullByDefault;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.researches.Research;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;

import java.util.Arrays;

/**
 * This static setup class is used to register all default implementations of
 * {@link Research} on startup.
 *
 * @see Research
 * @see ZentrixFunItems
 *
 */
public final class ResearchSetup {

    private static boolean alreadyRan = false;

    private ResearchSetup() {}

    public static void setupResearches() {
        if (alreadyRan) {
            throw new UnsupportedOperationException("Researches can only be registered once!");
        }

        alreadyRan = true;

        register("walking_sticks", 0, "Walking Sticks", 1, ZentrixFunItems.GRANDMAS_WALKING_STICK, ZentrixFunItems.GRANDPAS_WALKING_STICK);
        register("portable_crafter", 1, "Portable Crafter", 1, ZentrixFunItems.PORTABLE_CRAFTER);
        register("fortune_cookie", 2, "Fortune Cookie", 1, ZentrixFunItems.FORTUNE_COOKIE);
        register("portable_dustbin", 4, "Portable Dustbin", 2, ZentrixFunItems.PORTABLE_DUSTBIN);
        register("meat_jerky", 5, "Jerkys", 2, ZentrixFunItems.BEEF_JERKY, ZentrixFunItems.FISH_JERKY, ZentrixFunItems.RABBIT_JERKY, ZentrixFunItems.MUTTON_JERKY, ZentrixFunItems.CHICKEN_JERKY, ZentrixFunItems.PORK_JERKY);
        register("armor_forge", 6, "Armor Crafting", 2, ZentrixFunItems.ARMOR_FORGE);
        register("glowstone_armor", 7, "Glowstone Armor", 3, ZentrixFunItems.GLOWSTONE_HELMET, ZentrixFunItems.GLOWSTONE_CHESTPLATE, ZentrixFunItems.GLOWSTONE_LEGGINGS, ZentrixFunItems.GLOWSTONE_BOOTS);
        register("lumps", 8, "Lumps and Magic", 3, ZentrixFunItems.MAGIC_LUMP_1, ZentrixFunItems.MAGIC_LUMP_2, ZentrixFunItems.MAGIC_LUMP_3, ZentrixFunItems.ENDER_LUMP_1, ZentrixFunItems.ENDER_LUMP_2, ZentrixFunItems.ENDER_LUMP_3);
        register("ender_backpack", 9, "Ender Backpack", 4, ZentrixFunItems.ENDER_BACKPACK);
        register("ender_armor", 10, "Ender Armor", 4, ZentrixFunItems.ENDER_HELMET, ZentrixFunItems.ENDER_CHESTPLATE, ZentrixFunItems.ENDER_LEGGINGS, ZentrixFunItems.ENDER_BOOTS);
        register("magic_eye_of_ender", 11, "Magic Eye of Ender", 4, ZentrixFunItems.MAGIC_EYE_OF_ENDER);
        register("magic_sugar", 12, "Magic Sugar", 4, ZentrixFunItems.MAGIC_SUGAR);
        register("monster_jerky", 13, "Monster Jerky", 5, ZentrixFunItems.MONSTER_JERKY);
        register("slime_armor", 14, "Slime Armor", 5, ZentrixFunItems.SLIME_HELMET, ZentrixFunItems.SLIME_CHESTPLATE, ZentrixFunItems.SLIME_LEGGINGS, ZentrixFunItems.SLIME_BOOTS);
        register("sword_of_beheading", 15, "Sword of Beheading", 6, ZentrixFunItems.SWORD_OF_BEHEADING);
        register("basic_circuit_board", 16, "Electric Work", 8, ZentrixFunItems.BASIC_CIRCUIT_BOARD);
        register("advanced_circuit_board", 17, "Advanced Electricity", 9, ZentrixFunItems.ADVANCED_CIRCUIT_BOARD);
        register("smeltery", 18, "Hot Smelting", 10, ZentrixFunItems.SMELTERY);
        register("steel", 19, "Steel Age", 11, ZentrixFunItems.STEEL_INGOT);
        register("misc_power_items", 20, "Important Power-Related Items", 12, ZentrixFunItems.SULFATE, ZentrixFunItems.POWER_CRYSTAL);
        register("battery", 21, "Your first Battery", 10, ZentrixFunItems.BATTERY);
        register("steel_plate", 22, "Steel Plating", 14, ZentrixFunItems.STEEL_PLATE);
        register("steel_thruster", 23, "Steel Thruster", 14, ZentrixFunItems.STEEL_THRUSTER);
        register("parachute", 24, "Parachute", 15, ZentrixFunItems.PARACHUTE);
        register("grappling_hook", 25, "Grappling Hook", 15, ZentrixFunItems.GRAPPLING_HOOK, ZentrixFunItems.HOOK, ZentrixFunItems.CHAIN);
        register("jetpacks", 26, "Jetpacks", 22, ZentrixFunItems.DURALUMIN_JETPACK, ZentrixFunItems.BILLON_JETPACK, ZentrixFunItems.SOLDER_JETPACK, ZentrixFunItems.STEEL_JETPACK, ZentrixFunItems.DAMASCUS_STEEL_JETPACK, ZentrixFunItems.REINFORCED_ALLOY_JETPACK);
        register("multitools", 27, "Multi Tools", 18, ZentrixFunItems.DURALUMIN_MULTI_TOOL, ZentrixFunItems.SOLDER_MULTI_TOOL, ZentrixFunItems.BILLON_MULTI_TOOL, ZentrixFunItems.STEEL_MULTI_TOOL, ZentrixFunItems.DAMASCUS_STEEL_MULTI_TOOL, ZentrixFunItems.REINFORCED_ALLOY_MULTI_TOOL);
        register("solar_panel_and_helmet", 28, "Solar Power", 17, ZentrixFunItems.SOLAR_PANEL, ZentrixFunItems.SOLAR_HELMET);
        register("elemental_staff", 29, "Elemental Staves", 17, ZentrixFunItems.STAFF_ELEMENTAL);
        register("grind_stone", 30, "Grind Stone", 4, ZentrixFunItems.GRIND_STONE);
        register("cactus_armor", 31, "Cactus Suit", 5, ZentrixFunItems.CACTUS_BOOTS, ZentrixFunItems.CACTUS_CHESTPLATE, ZentrixFunItems.CACTUS_HELMET, ZentrixFunItems.CACTUS_LEGGINGS);
        register("gold_pan", 32, "Gold Pan", 5, ZentrixFunItems.GOLD_PAN);
        register("magical_book_cover", 33, "Magical Book Binding", 5, ZentrixFunItems.MAGICAL_BOOK_COVER);
        register("zentrixfun_metals", 34, "New Metals", 6, ZentrixFunItems.COPPER_INGOT, ZentrixFunItems.TIN_INGOT, ZentrixFunItems.SILVER_INGOT, ZentrixFunItems.LEAD_INGOT, ZentrixFunItems.ALUMINUM_INGOT, ZentrixFunItems.ZINC_INGOT, ZentrixFunItems.MAGNESIUM_INGOT);
        register("ore_crusher", 35, "Ore Doubling", 6, ZentrixFunItems.ORE_CRUSHER);
        register("bronze", 36, "Bronze Creation", 8, ZentrixFunItems.BRONZE_INGOT);
        register("alloys", 37, "Advanced Alloys", 12, ZentrixFunItems.BILLON_INGOT, ZentrixFunItems.DURALUMIN_INGOT, ZentrixFunItems.ALUMINUM_BRASS_INGOT, ZentrixFunItems.ALUMINUM_BRONZE_INGOT, ZentrixFunItems.SOLDER_INGOT, ZentrixFunItems.CORINTHIAN_BRONZE_INGOT, ZentrixFunItems.BRASS_INGOT);
        register("compressor_and_carbon", 38, "Carbon Creation", 9, ZentrixFunItems.COMPRESSOR, ZentrixFunItems.CARBON);
        register("gilded_iron_armor", 40, "Gilded Iron Armor", 16, ZentrixFunItems.GILDED_IRON_HELMET, ZentrixFunItems.GILDED_IRON_CHESTPLATE, ZentrixFunItems.GILDED_IRON_LEGGINGS, ZentrixFunItems.GILDED_IRON_BOOTS);
        register("synthetic_diamond", 41, "Synthetic Diamonds", 10, ZentrixFunItems.COMPRESSED_CARBON, ZentrixFunItems.CARBON_CHUNK, ZentrixFunItems.SYNTHETIC_DIAMOND);
        register("pressure_chamber", 42, "Pressure Chamber", 14, ZentrixFunItems.PRESSURE_CHAMBER);
        register("synthetic_sapphire", 43, "Synthetic Sapphires", 16, ZentrixFunItems.SYNTHETIC_SAPPHIRE);
        register("damascus_steel", 45, "Damascus Steel", 17, ZentrixFunItems.DAMASCUS_STEEL_INGOT);
        register("damascus_steel_armor", 46, "Damascus Steel Armor", 18, ZentrixFunItems.DAMASCUS_STEEL_HELMET, ZentrixFunItems.DAMASCUS_STEEL_CHESTPLATE, ZentrixFunItems.DAMASCUS_STEEL_LEGGINGS, ZentrixFunItems.DAMASCUS_STEEL_BOOTS);
        register("reinforced_alloy", 47, "Reinforced Alloy", 22, ZentrixFunItems.HARDENED_METAL_INGOT, ZentrixFunItems.REINFORCED_ALLOY_INGOT);
        register("carbonado", 48, "Black Diamonds", 26, ZentrixFunItems.RAW_CARBONADO, ZentrixFunItems.CARBONADO);
        register("magic_workbench", 50, "Magic Workbench", 12, ZentrixFunItems.MAGIC_WORKBENCH);
        register("wind_staff", 51, "Wind Staff", 17, ZentrixFunItems.STAFF_WIND);
        register("reinforced_armor", 52, "Reinforced Armor", 26, ZentrixFunItems.REINFORCED_ALLOY_HELMET, ZentrixFunItems.REINFORCED_ALLOY_CHESTPLATE, ZentrixFunItems.REINFORCED_ALLOY_LEGGINGS, ZentrixFunItems.REINFORCED_ALLOY_BOOTS);
        register("ore_washer", 53, "Ore Washer", 5, ZentrixFunItems.ORE_WASHER, ZentrixFunItems.STONE_CHUNK, ZentrixFunItems.SIFTED_ORE);
        register("gold_carats", 54, "Pure Gold", 7, ZentrixFunItems.GOLD_4K, ZentrixFunItems.GOLD_6K, ZentrixFunItems.GOLD_8K, ZentrixFunItems.GOLD_10K, ZentrixFunItems.GOLD_12K, ZentrixFunItems.GOLD_14K, ZentrixFunItems.GOLD_16K, ZentrixFunItems.GOLD_18K, ZentrixFunItems.GOLD_20K, ZentrixFunItems.GOLD_22K, ZentrixFunItems.GOLD_24K);
        register("silicon", 55, "Silicon Valley", 12, ZentrixFunItems.SILICON, ZentrixFunItems.FERROSILICON);
        register("fire_staff", 56, "Fire Staff", 2, ZentrixFunItems.STAFF_FIRE);
        register("smelters_pickaxe", 57, "Smelters Pickaxe", 17, ZentrixFunItems.SMELTERS_PICKAXE);
        register("common_talisman", 58, "Common Talisman", 14, ZentrixFunItems.COMMON_TALISMAN);
        register("anvil_talisman", 59, "Talisman of the Anvil", 18, ZentrixFunItems.TALISMAN_ANVIL);
        register("miner_talisman", 60, "Talisman of the Miner", 18, ZentrixFunItems.TALISMAN_MINER);
        register("hunter_talisman", 61, "Talisman of the Hunter", 18, ZentrixFunItems.TALISMAN_HUNTER);
        register("lava_talisman", 62, "Talisman of the Lava Walker", 18, ZentrixFunItems.TALISMAN_LAVA);
        register("water_talisman", 63, "Talisman of the Water Breather", 18, ZentrixFunItems.TALISMAN_WATER);
        register("angel_talisman", 64, "Talisman of the Angel", 18, ZentrixFunItems.TALISMAN_ANGEL);
        register("fire_talisman", 65, "Talisman of the Firefighter", 18, ZentrixFunItems.TALISMAN_FIRE);
        register("lava_crystal", 67, "Firey Situation", 14, ZentrixFunItems.LAVA_CRYSTAL);
        register("magician_talisman", 68, "Talisman of the Magician", 20, ZentrixFunItems.TALISMAN_MAGICIAN);
        register("traveller_talisman", 69, "Talisman of the Traveller", 20, ZentrixFunItems.TALISMAN_TRAVELLER);
        register("warrior_talisman", 70, "Talisman of the Warrior", 20, ZentrixFunItems.TALISMAN_WARRIOR);
        register("knight_talisman", 71, "Talisman of the Knight", 20, ZentrixFunItems.TALISMAN_KNIGHT);
        register("gilded_iron", 72, "Shiny Iron", 11, ZentrixFunItems.GILDED_IRON);
        register("synthetic_emerald", 73, "Fake Gem", 17, ZentrixFunItems.SYNTHETIC_EMERALD);
        register("chainmail_armor", 74, "Chainmail Armor", 8, "CHAIN_HELMET", "CHAIN_CHESTPLATE", "CHAIN_LEGGINGS", "CHAIN_BOOTS");
        register("whirlwind_talisman", 75, "Talisman of the Whirlwind", 19, ZentrixFunItems.TALISMAN_WHIRLWIND);
        register("wizard_talisman", 76, "Talisman of the Wizard", 22, ZentrixFunItems.TALISMAN_WIZARD);
        register("lumber_axe", 77, "Lumber Axe", 21, ZentrixFunItems.LUMBER_AXE);
        register("hazmat_suit", 79, "Hazmat Suit", 21, ZentrixFunItems.SCUBA_HELMET, ZentrixFunItems.HAZMAT_CHESTPLATE, ZentrixFunItems.HAZMAT_LEGGINGS, ZentrixFunItems.HAZMAT_BOOTS);
        register("uranium", 80, "Radioactive", 30, ZentrixFunItems.TINY_URANIUM, ZentrixFunItems.SMALL_URANIUM, ZentrixFunItems.URANIUM);
        register("crushed_ore", 81, "Ore Purification", 25, ZentrixFunItems.CRUSHED_ORE, ZentrixFunItems.PULVERIZED_ORE, ZentrixFunItems.PURE_ORE_CLUSTER);
        register("redstone_alloy", 84, "Redstone Alloy", 16, ZentrixFunItems.REDSTONE_ALLOY);
        register("carbonado_tools", 85, "Top Tier Machines", 24, ZentrixFunItems.CARBONADO_MULTI_TOOL, ZentrixFunItems.CARBONADO_JETPACK, ZentrixFunItems.CARBONADO_JETBOOTS);
        register("first_aid", 86, "First Aid", 2, ZentrixFunItems.CLOTH, ZentrixFunItems.RAG, ZentrixFunItems.BANDAGE, ZentrixFunItems.SPLINT, ZentrixFunItems.TIN_CAN, ZentrixFunItems.VITAMINS, ZentrixFunItems.MEDICINE);
        register("gold_armor", 87, "Shiny Armor", 13, ZentrixFunItems.GOLDEN_HELMET_12K, ZentrixFunItems.GOLDEN_CHESTPLATE_12K, ZentrixFunItems.GOLDEN_LEGGINGS_12K, ZentrixFunItems.GOLDEN_BOOTS_12K);
        register("night_vision_googles", 89, "Night Vision Goggles", 10, ZentrixFunItems.NIGHT_VISION_GOGGLES);
        register("pickaxe_of_containment", 90, "Pickaxe of Containment", 14, ZentrixFunItems.PICKAXE_OF_CONTAINMENT, ZentrixFunItems.BROKEN_SPAWNER);
        register("table_saw", 92, "Table Saw", 4, ZentrixFunItems.TABLE_SAW);
        register("slime_steel_armor", 93, "Slimy Steel Armor", 27, ZentrixFunItems.SLIME_HELMET_STEEL, ZentrixFunItems.SLIME_CHESTPLATE_STEEL, ZentrixFunItems.SLIME_LEGGINGS_STEEL, ZentrixFunItems.SLIME_BOOTS_STEEL);
        register("blade_of_vampires", 94, "Blade of Vampires", 26, ZentrixFunItems.BLADE_OF_VAMPIRES);
        register("water_staff", 96, "Water Staff", 8, ZentrixFunItems.STAFF_WATER);
        register("24k_gold_block", 97, "Golden City", 19, ZentrixFunItems.GOLD_24K_BLOCK);
        register("composter", 99, "Composting Dirt", 3, ZentrixFunItems.COMPOSTER);
        register("farmer_shoes", 100, "Farmer Shoes", 4, ZentrixFunItems.FARMER_SHOES);
        register("explosive_tools", 101, "Explosive Tools", 30, ZentrixFunItems.EXPLOSIVE_PICKAXE, ZentrixFunItems.EXPLOSIVE_SHOVEL);
        register("automated_panning_machine", 102, "Automated Gold Pan", 17, ZentrixFunItems.AUTOMATED_PANNING_MACHINE);
        register("boots_of_the_stomper", 103, "Boots of the Stomper", 19, ZentrixFunItems.BOOTS_OF_THE_STOMPER);
        register("pickaxe_of_the_seeker", 104, "Pickaxe of the Seeker", 19, ZentrixFunItems.PICKAXE_OF_THE_SEEKER);
        register("backpacks", 105, "Backpacks", 15, ZentrixFunItems.BACKPACK_LARGE, ZentrixFunItems.BACKPACK_MEDIUM, ZentrixFunItems.BACKPACK_SMALL);
        register("woven_backpack", 106, "Woven Backpack", 19, ZentrixFunItems.WOVEN_BACKPACK);
        register("crucible", 107, "Crucible", 13, ZentrixFunItems.CRUCIBLE);
        register("gilded_backpack", 108, "Gilded Backpack", 22, ZentrixFunItems.GILDED_BACKPACK);
        register("armored_jetpack", 111, "Armored Jetpack", 27, ZentrixFunItems.ARMORED_JETPACK);
        register("ender_talismans", 112, "Ender Talismans", 28, new String[0]);
        register("nickel_and_cobalt", 115, "Even more Ores", 10, ZentrixFunItems.NICKEL_INGOT, ZentrixFunItems.COBALT_INGOT);
        register("magnet", 116, "Magnetic Metals", 16, ZentrixFunItems.MAGNET);
        register("infused_magnet", 117, "Infused Magnets", 18, ZentrixFunItems.INFUSED_MAGNET);
        register("cobalt_pickaxe", 118, "Speedy Pickaxe", 14, ZentrixFunItems.COBALT_PICKAXE);
        register("essence_of_afterlife", 119, "Necromancy", 19, ZentrixFunItems.NECROTIC_SKULL, ZentrixFunItems.ESSENCE_OF_AFTERLIFE);
        register("bound_backpack", 120, "Soulbound Storage", 22, ZentrixFunItems.BOUND_BACKPACK);
        register("jetboots", 121, "Jet Boots", 25, ZentrixFunItems.DURALUMIN_JETBOOTS, ZentrixFunItems.BILLON_JETBOOTS, ZentrixFunItems.SOLDER_JETBOOTS, ZentrixFunItems.STEEL_JETBOOTS, ZentrixFunItems.DAMASCUS_STEEL_JETBOOTS, ZentrixFunItems.REINFORCED_ALLOY_JETBOOTS);
        register("armored_jetboots", 122, "Armored Jet Boots", 27, ZentrixFunItems.ARMORED_JETBOOTS);
        register("seismic_axe", 123, "Seismic Axe", 29, ZentrixFunItems.SEISMIC_AXE);
        register("pickaxe_of_vein_mining", 124, "Pickaxe of Vein Mining", 29, ZentrixFunItems.PICKAXE_OF_VEIN_MINING);
        register("bound_weapons", 125, "Soulbound Weapons", 29, ZentrixFunItems.SOULBOUND_SWORD, ZentrixFunItems.SOULBOUND_BOW, ZentrixFunItems.SOULBOUND_TRIDENT);
        register("bound_tools", 126, "Soulbound Tools", 29, ZentrixFunItems.SOULBOUND_PICKAXE, ZentrixFunItems.SOULBOUND_AXE, ZentrixFunItems.SOULBOUND_SHOVEL, ZentrixFunItems.SOULBOUND_HOE);
        register("bound_armor", 127, "Soulbound Armor", 29, ZentrixFunItems.SOULBOUND_HELMET, ZentrixFunItems.SOULBOUND_CHESTPLATE, ZentrixFunItems.SOULBOUND_LEGGINGS, ZentrixFunItems.SOULBOUND_BOOTS);
        register("juicer", 129, "Delicious Drinks", 29, ZentrixFunItems.JUICER, ZentrixFunItems.APPLE_JUICE, ZentrixFunItems.MELON_JUICE, ZentrixFunItems.CARROT_JUICE, ZentrixFunItems.PUMPKIN_JUICE, ZentrixFunItems.SWEET_BERRY_JUICE, ZentrixFunItems.GLOW_BERRY_JUICE);
        register("repaired_spawner", 130, "Repairing Spawners", 15, ZentrixFunItems.REPAIRED_SPAWNER);
        register("enhanced_furnace", 132, "Enhanced Furnace", 7, ZentrixFunItems.ENHANCED_FURNACE, ZentrixFunItems.ENHANCED_FURNACE_2);
        register("more_enhanced_furnaces", 133, "Better Furnaces", 18, ZentrixFunItems.ENHANCED_FURNACE_3, ZentrixFunItems.ENHANCED_FURNACE_4, ZentrixFunItems.ENHANCED_FURNACE_5, ZentrixFunItems.ENHANCED_FURNACE_6, ZentrixFunItems.ENHANCED_FURNACE_7);
        register("high_tier_enhanced_furnaces", 134, "High Tier Furnace", 29, ZentrixFunItems.ENHANCED_FURNACE_8, ZentrixFunItems.ENHANCED_FURNACE_9, ZentrixFunItems.ENHANCED_FURNACE_10, ZentrixFunItems.ENHANCED_FURNACE_11);
        register("reinforced_furnace", 135, "Reinforced Furnace", 32, ZentrixFunItems.REINFORCED_FURNACE);
        register("carbonado_furnace", 136, "Carbonado Edged Furnace", 35, ZentrixFunItems.CARBONADO_EDGED_FURNACE);
        register("electric_motor", 137, "Heating up", 32, ZentrixFunItems.ELECTRO_MAGNET, ZentrixFunItems.ELECTRIC_MOTOR, ZentrixFunItems.HEATING_COIL);
        register("block_placer", 138, "Block Placer", 17, ZentrixFunItems.BLOCK_PLACER);
        register("scroll_of_dimensional_teleposition", 142, "Turning things around", 38, ZentrixFunItems.SCROLL_OF_DIMENSIONAL_TELEPOSITION);
        register("special_bows", 143, "Robin Hood", 22, ZentrixFunItems.EXPLOSIVE_BOW, ZentrixFunItems.ICY_BOW);
        register("tome_of_knowledge_sharing", 144, "Sharing with friends", 30, ZentrixFunItems.TOME_OF_KNOWLEDGE_SHARING);
        register("flask_of_knowledge", 145, "XP Storage", 13, ZentrixFunItems.FLASK_OF_KNOWLEDGE);
        register("hardened_glass", 146, "Withstanding Explosions", 15, ZentrixFunItems.REINFORCED_PLATE, ZentrixFunItems.HARDENED_GLASS);
        register("golden_apple_juice", 149, "Golden potion", 24, ZentrixFunItems.GOLDEN_APPLE_JUICE);
        register("cooler", 150, "Portable Beverages", 24, ZentrixFunItems.COOLING_UNIT, ZentrixFunItems.COOLER);
        register("ancient_altar", 151, "Ancient Altar", 15, ZentrixFunItems.ANCIENT_PEDESTAL, ZentrixFunItems.ANCIENT_ALTAR);
        register("wither_proof_obsidian", 152, "Wither-Proof Obsidian", 21, ZentrixFunItems.WITHER_PROOF_OBSIDIAN);
        register("ancient_runes", 155, "Elemental Runes", 15, ZentrixFunItems.BLANK_RUNE, ZentrixFunItems.EARTH_RUNE, ZentrixFunItems.WATER_RUNE, ZentrixFunItems.AIR_RUNE, ZentrixFunItems.FIRE_RUNE);
        register("special_runes", 156, "Purple Runes", 18, ZentrixFunItems.ENDER_RUNE, ZentrixFunItems.RAINBOW_RUNE);
        register("infernal_bonemeal", 157, "Infernal Bonemeal", 12, ZentrixFunItems.INFERNAL_BONEMEAL);
        register("rainbow_blocks", 158, "Rainbow Blocks", 24, ZentrixFunItems.RAINBOW_CLAY, ZentrixFunItems.RAINBOW_GLASS, ZentrixFunItems.RAINBOW_GLASS_PANE, ZentrixFunItems.RAINBOW_WOOL, ZentrixFunItems.RAINBOW_CONCRETE, ZentrixFunItems.RAINBOW_GLAZED_TERRACOTTA);
        register("infused_hopper", 159, "Infused Hopper", 22, ZentrixFunItems.INFUSED_HOPPER);
        register("wither_proof_glass", 160, "Wither-Proof Glass", 20, ZentrixFunItems.WITHER_PROOF_GLASS);
        register("duct_tape", 161, "Duct Tape", 14, ZentrixFunItems.DUCT_TAPE);
        register("plastic_sheet", 162, "Plastic", 25, ZentrixFunItems.PLASTIC_SHEET);
        register("android_memory_core", 163, "Memory Core", 28, ZentrixFunItems.ANDROID_MEMORY_CORE);
        register("oil", 164, "Oil", 30, ZentrixFunItems.OIL_BUCKET, ZentrixFunItems.OIL_PUMP);
        register("fuel", 165, "Fuel", 30, ZentrixFunItems.FUEL_BUCKET, ZentrixFunItems.REFINERY);
        register("hologram_projector", 166, "Holograms", 36, ZentrixFunItems.HOLOGRAM_PROJECTOR);
        register("capacitors", 167, "Tier 1 Capacitors", 25, ZentrixFunItems.SMALL_CAPACITOR, ZentrixFunItems.MEDIUM_CAPACITOR, ZentrixFunItems.BIG_CAPACITOR);
        register("high_tier_capacitors", 168, "Tier 2 Capacitors", 32, ZentrixFunItems.LARGE_CAPACITOR, ZentrixFunItems.CARBONADO_EDGED_CAPACITOR);
        register("solar_generators", 169, "Solar Power Plant", 14, ZentrixFunItems.SOLAR_GENERATOR);
        register("electric_furnaces", 170, "Powered Furnace", 15, ZentrixFunItems.ELECTRIC_FURNACE);
        register("electric_ore_grinding", 171, "Crushing and Grinding", 20, ZentrixFunItems.ELECTRIC_ORE_GRINDER, ZentrixFunItems.ELECTRIC_INGOT_PULVERIZER);
        register("heated_pressure_chamber", 172, "Heated Pressure Chamber", 22, ZentrixFunItems.HEATED_PRESSURE_CHAMBER);
        register("coal_generator", 173, "Coal Generator", 14, ZentrixFunItems.COAL_GENERATOR);
        register("bio_reactor", 173, "Bio-Reactor", 18, ZentrixFunItems.BIO_REACTOR);
        register("auto_enchanting", 174, "Automatic Enchanting and Disenchanting", 24, ZentrixFunItems.AUTO_ENCHANTER, ZentrixFunItems.AUTO_DISENCHANTER);
        register("auto_anvil", 175, "Automatic Anvil", 34, ZentrixFunItems.AUTO_ANVIL, ZentrixFunItems.AUTO_ANVIL_2);
        register("multimeter", 176, "Power Measurement", 10, ZentrixFunItems.MULTIMETER);
        register("gps_setup", 177, "Basic GPS Setup", 28, ZentrixFunItems.GPS_TRANSMITTER, ZentrixFunItems.GPS_CONTROL_PANEL, ZentrixFunItems.GPS_MARKER_TOOL);
        register("gps_emergency_transmitter", 178, "GPS Emergency Waypoint", 30, ZentrixFunItems.GPS_EMERGENCY_TRANSMITTER);
        register("programmable_androids", 179, "Programmable Androids", 50, ZentrixFunItems.PROGRAMMABLE_ANDROID, ZentrixFunItems.PROGRAMMABLE_ANDROID_FARMER, ZentrixFunItems.PROGRAMMABLE_ANDROID_BUTCHER, ZentrixFunItems.PROGRAMMABLE_ANDROID_FISHERMAN, ZentrixFunItems.PROGRAMMABLE_ANDROID_MINER, ZentrixFunItems.PROGRAMMABLE_ANDROID_WOODCUTTER);
        register("android_interfaces", 180, "Android Interfaces", 26, ZentrixFunItems.ANDROID_INTERFACE_FUEL, ZentrixFunItems.ANDROID_INTERFACE_ITEMS);
        register("geo_scanner", 181, "GEO-Scans", 30, ZentrixFunItems.GPS_GEO_SCANNER, ZentrixFunItems.PORTABLE_GEO_SCANNER);
        register("combustion_reactor", 182, "Combustion Reactor", 38, ZentrixFunItems.COMBUSTION_REACTOR);
        register("teleporter", 183, "Teleporter Base Components", 42, ZentrixFunItems.GPS_TELEPORTATION_MATRIX, ZentrixFunItems.GPS_TELEPORTER_PYLON);
        register("teleporter_activation_plates", 184, "Teleporter Activation", 36, ZentrixFunItems.GPS_ACTIVATION_DEVICE_PERSONAL, ZentrixFunItems.GPS_ACTIVATION_DEVICE_SHARED);
        register("better_solar_generators", 185, "Upgraded Solar Generators", 28, ZentrixFunItems.SOLAR_GENERATOR_2, ZentrixFunItems.SOLAR_GENERATOR_3);
        register("better_gps_transmitters", 186, "Upgraded Transmitters", 36, ZentrixFunItems.GPS_TRANSMITTER_2, ZentrixFunItems.GPS_TRANSMITTER_3);
        register("elevator", 187, "Elevators", 28, ZentrixFunItems.ELEVATOR_PLATE);
        register("energized_solar_generator", 188, "Full-Time Solar Power", 44, ZentrixFunItems.SOLAR_GENERATOR_4);
        register("energized_gps_transmitter", 189, "Top Tier Transmitter", 44, ZentrixFunItems.GPS_TRANSMITTER_4);
        register("energy_regulator", 190, "Energy Networks 101", 6, ZentrixFunItems.ENERGY_REGULATOR);
        register("butcher_androids", 191, "Butcher Androids", 32, ZentrixFunItems.PROGRAMMABLE_ANDROID_BUTCHER);
        register("organic_food", 192, "Organic Food", 25, ZentrixFunItems.FOOD_FABRICATOR, ZentrixFunItems.WHEAT_ORGANIC_FOOD, ZentrixFunItems.CARROT_ORGANIC_FOOD, ZentrixFunItems.POTATO_ORGANIC_FOOD, ZentrixFunItems.SEEDS_ORGANIC_FOOD, ZentrixFunItems.BEETROOT_ORGANIC_FOOD, ZentrixFunItems.MELON_ORGANIC_FOOD, ZentrixFunItems.APPLE_ORGANIC_FOOD, ZentrixFunItems.SWEET_BERRIES_ORGANIC_FOOD, ZentrixFunItems.KELP_ORGANIC_FOOD, ZentrixFunItems.COCOA_ORGANIC_FOOD, ZentrixFunItems.SEAGRASS_ORGANIC_FOOD);
        register("auto_breeder", 193, "Automated Feeding", 25, ZentrixFunItems.AUTO_BREEDER);
        register("advanced_android", 194, "Advanced Androids", 60, ZentrixFunItems.PROGRAMMABLE_ANDROID_2);
        register("advanced_butcher_android", 195, "Advanced Androids - Butcher", 30, ZentrixFunItems.PROGRAMMABLE_ANDROID_2_BUTCHER);
        register("advanced_fisherman_android", 196, "Advanced Androids - Fisherman", 30, ZentrixFunItems.PROGRAMMABLE_ANDROID_2_FISHERMAN);
        register("animal_growth_accelerator", 197, "Animal Growth Manipulation", 32, ZentrixFunItems.ANIMAL_GROWTH_ACCELERATOR);
        register("xp_collector", 198, "XP Collector", 36, ZentrixFunItems.EXP_COLLECTOR);
        register("organic_fertilizer", 199, "Organic Fertilizer", 36, ZentrixFunItems.FOOD_COMPOSTER, ZentrixFunItems.WHEAT_FERTILIZER, ZentrixFunItems.CARROT_FERTILIZER, ZentrixFunItems.POTATO_FERTILIZER, ZentrixFunItems.SEEDS_FERTILIZER, ZentrixFunItems.BEETROOT_FERTILIZER, ZentrixFunItems.MELON_FERTILIZER, ZentrixFunItems.APPLE_FERTILIZER, ZentrixFunItems.SWEET_BERRIES_FERTILIZER, ZentrixFunItems.KELP_FERTILIZER, ZentrixFunItems.COCOA_FERTILIZER, ZentrixFunItems.SEAGRASS_FERTILIZER);
        register("crop_growth_accelerator", 200, "Crop Growth Acceleration", 40, ZentrixFunItems.CROP_GROWTH_ACCELERATOR);
        register("better_crop_growth_accelerator", 201, "Upgraded Crop Growth Accelerator", 44, ZentrixFunItems.CROP_GROWTH_ACCELERATOR_2);
        register("reactor_essentials", 202, "Reactor Essentials", 36, ZentrixFunItems.REACTOR_COOLANT_CELL, ZentrixFunItems.NEPTUNIUM, ZentrixFunItems.PLUTONIUM);
        register("nuclear_reactor", 203, "Nuclear Power Plant", 48, ZentrixFunItems.NUCLEAR_REACTOR);
        register("freezer", 204, "Mr Freeze", 20, ZentrixFunItems.FREEZER);
        register("cargo_basics", 205, "Cargo Basics", 30, ZentrixFunItems.CARGO_MOTOR, ZentrixFunItems.CARGO_MANAGER, ZentrixFunItems.CARGO_CONNECTOR_NODE);
        register("cargo_nodes", 206, "Cargo Setup", 30, ZentrixFunItems.CARGO_INPUT_NODE, ZentrixFunItems.CARGO_OUTPUT_NODE);
        register("electric_ingot_machines", 207, "Electric Ingot Fabrication", 18, ZentrixFunItems.ELECTRIC_GOLD_PAN, ZentrixFunItems.ELECTRIC_DUST_WASHER, ZentrixFunItems.ELECTRIC_INGOT_FACTORY);
        register("medium_tier_electric_ingot_machines", 208, "Fast Ingot Fabrication", 25, ZentrixFunItems.ELECTRIC_GOLD_PAN_2, ZentrixFunItems.ELECTRIC_DUST_WASHER_2, ZentrixFunItems.ELECTRIC_INGOT_FACTORY_2, ZentrixFunItems.ELECTRIC_ORE_GRINDER_2);
        register("high_tier_electric_ingot_machines", 209, "Super Fast Ingot Fabrication", 32, ZentrixFunItems.ELECTRIC_GOLD_PAN_3, ZentrixFunItems.ELECTRIC_DUST_WASHER_3, ZentrixFunItems.ELECTRIC_INGOT_FACTORY_3, ZentrixFunItems.ELECTRIC_ORE_GRINDER_3);
        register("better_food_fabricator", 211, "Upgraded Food Fabrication", 28, ZentrixFunItems.FOOD_FABRICATOR_2, ZentrixFunItems.FOOD_COMPOSTER_2);
        register("reactor_access_port", 212, "Reactor Interaction", 18, ZentrixFunItems.REACTOR_ACCESS_PORT);
        register("fluid_pump", 213, "Fluid Pump", 28, ZentrixFunItems.FLUID_PUMP);
        register("better_freezer", 214, "Upgraded Freezer", 29, ZentrixFunItems.FREEZER_2, ZentrixFunItems.FREEZER_3);
        register("boosted_uranium", 215, "Never-Ending Circle", 30, ZentrixFunItems.BOOSTED_URANIUM);
        register("trash_can", 216, "Trash", 8, ZentrixFunItems.TRASH_CAN);
        register("advanced_output_node", 217, "Advanced Output Node", 24, ZentrixFunItems.CARGO_OUTPUT_NODE_2);
        register("carbon_press", 218, "Carbon Press", 28, ZentrixFunItems.CARBON_PRESS);
        register("electric_smeltery", 219, "Electric Smeltery", 28, ZentrixFunItems.ELECTRIC_SMELTERY);
        register("better_electric_furnace", 220, "Upgraded Electric Furnace", 20, ZentrixFunItems.ELECTRIC_FURNACE_2, ZentrixFunItems.ELECTRIC_FURNACE_3);
        register("better_carbon_press", 221, "Upgraded Carbon Press", 26, ZentrixFunItems.CARBON_PRESS_2);
        register("empowered_android", 222, "Empowered Androids", 60, ZentrixFunItems.PROGRAMMABLE_ANDROID_3);
        register("empowered_butcher_android", 223, "Empowered Androids - Butcher", 30, ZentrixFunItems.PROGRAMMABLE_ANDROID_3_BUTCHER);
        register("empowered_fisherman_android", 224, "Empowered Androids - Fisherman", 30, ZentrixFunItems.PROGRAMMABLE_ANDROID_3_FISHERMAN);
        register("high_tier_carbon_press", 225, "Ultimate Carbon Press", 32, ZentrixFunItems.CARBON_PRESS_3);
        register("wither_assembler", 226, "Automated Wither Killer", 35, ZentrixFunItems.WITHER_ASSEMBLER);
        register("better_heated_pressure_chamber", 227, "Upgraded Heated Pressure Chamber", 20, ZentrixFunItems.HEATED_PRESSURE_CHAMBER_2);
        register("elytra", 228, "Elytras", 20, "ELYTRA_SCALE", "ELYTRA");
        register("special_elytras", 229, "Special Elytras", 30, ZentrixFunItems.INFUSED_ELYTRA, ZentrixFunItems.SOULBOUND_ELYTRA);
        register("electric_crucible", 230, "Electrified Crucible", 26, ZentrixFunItems.ELECTRIFIED_CRUCIBLE);
        register("better_electric_crucibles", 231, "Hot Crucibles", 30, ZentrixFunItems.ELECTRIFIED_CRUCIBLE_2, ZentrixFunItems.ELECTRIFIED_CRUCIBLE_3);
        register("advanced_electric_smeltery", 232, "Advanced Electric Smeltery", 28, ZentrixFunItems.ELECTRIC_SMELTERY_2);
        register("advanced_farmer_android", 233, "Advanced Androids - Farmer", 30, ZentrixFunItems.PROGRAMMABLE_ANDROID_2_FARMER);
        register("lava_generator", 234, "Lava Generator", 16, ZentrixFunItems.LAVA_GENERATOR);
        register("nether_ice", 235, "Nether Ice Coolant", 45, ZentrixFunItems.NETHER_ICE, ZentrixFunItems.ENRICHED_NETHER_ICE, ZentrixFunItems.NETHER_ICE_COOLANT_CELL);
        register("nether_star_reactor", 236, "Nether Star Reactor", 60, ZentrixFunItems.NETHER_STAR_REACTOR);
        register("blistering_ingots", 237, "Blistering Radioactivity", 38, ZentrixFunItems.BLISTERING_INGOT, ZentrixFunItems.BLISTERING_INGOT_2, ZentrixFunItems.BLISTERING_INGOT_3);
        register("automatic_ignition_chamber", 239, "Automatic Ignition Chamber", 12, ZentrixFunItems.IGNITION_CHAMBER);
        register("output_chest", 240, "Basic machinery output chest", 20, ZentrixFunItems.OUTPUT_CHEST);
        register("copper_wire", 241, "Thinned-down Conductivity", 15, ZentrixFunItems.COPPER_WIRE);
        register("radiant_backpack", 242, "Radiant Backpack", 25, ZentrixFunItems.RADIANT_BACKPACK);
        register("auto_drier", 243, "A Dry Day", 15, ZentrixFunItems.AUTO_DRIER);
        register("diet_cookie", 244, "Diet Cookie", 3, ZentrixFunItems.DIET_COOKIE);
        register("storm_staff", 245, "Storm Staff", 30, ZentrixFunItems.STAFF_STORM);
        register("soulbound_rune", 246, "Soulbound Rune", 60, ZentrixFunItems.SOULBOUND_RUNE);
        register("geo_miner", 247, "GEO-Miner", 24, ZentrixFunItems.GEO_MINER);
        register("lightning_rune", 248, "Lightning Rune", 24, ZentrixFunItems.LIGHTNING_RUNE);
        register("totem_of_undying", 249, "Totem of Undying", 36, "TOTEM_OF_UNDYING");
        register("charging_bench", 250, "Charging Bench", 8, ZentrixFunItems.CHARGING_BENCH);
        register("nether_gold_pan", 251, "Nether Gold Pan", 8, ZentrixFunItems.NETHER_GOLD_PAN);
        register("electric_press", 252, "Electric Press", 16, ZentrixFunItems.ELECTRIC_PRESS, ZentrixFunItems.ELECTRIC_PRESS_2);
        register("magnesium_generator", 253, "Power from Magnesium", 20, ZentrixFunItems.MAGNESIUM_SALT, ZentrixFunItems.MAGNESIUM_GENERATOR);
        register("kelp_cookie", 254, "Tasty Kelp", 4, ZentrixFunItems.KELP_COOKIE);
        register("makeshift_smeltery", 255, "Improvised Smeltery", 6, ZentrixFunItems.MAKESHIFT_SMELTERY);
        register("tree_growth_accelerator", 256, "Faster Trees", 18, ZentrixFunItems.TREE_GROWTH_ACCELERATOR);
        register("industrial_miner", 95, "Industrial Mining", 28, ZentrixFunItems.INDUSTRIAL_MINER);
        register("advanced_industrial_miner", 98, "Better Mining", 36, ZentrixFunItems.ADVANCED_INDUSTRIAL_MINER);
        register("magical_zombie_pills", 257, "De-Zombification", 22, ZentrixFunItems.MAGICAL_ZOMBIE_PILLS);
        register("auto_brewer", 258, "Industrial Brewery", 30, ZentrixFunItems.AUTO_BREWER);
        register("enchantment_rune", 259, "Ancient Enchanting", 24, ZentrixFunItems.MAGICAL_GLASS, ZentrixFunItems.ENCHANTMENT_RUNE);
        register("lead_clothing", 260, "Lead Clothing", 14, ZentrixFunItems.REINFORCED_CLOTH);
        register("tape_measure", 261, "Tape Measure", 7, ZentrixFunItems.TAPE_MEASURE);
        register("iron_golem_assembler", 262, "Automated Iron Golems", 30, ZentrixFunItems.IRON_GOLEM_ASSEMBLER);
        register("shulker_shell", 263, "Synthetic Shulkers", 30, ZentrixFunItems.SYNTHETIC_SHULKER_SHELL);
        register("villager_rune", 264, "Reset Villager Trades", 26, ZentrixFunItems.VILLAGER_RUNE, ZentrixFunItems.STRANGE_NETHER_GOO);
        register("climbing_pick", 265, "Block Raider", 20, ZentrixFunItems.CLIMBING_PICK);
        register("even_higher_tier_capacitors", 266, "Tier 3 Capacitors", 40, ZentrixFunItems.ENERGIZED_CAPACITOR);
        register("caveman_talisman", 267, "Talisman of the Caveman", 20, ZentrixFunItems.TALISMAN_CAVEMAN);
        register("elytra_cap", 268, "Crash Gear", 20, ZentrixFunItems.ELYTRA_CAP);
        register("energy_connectors", 269, "Wired Connections", 12, ZentrixFunItems.ENERGY_CONNECTOR);
        register("bee_armor", 270, "Bee Armor", 24, ZentrixFunItems.BEE_HELMET, ZentrixFunItems.BEE_WINGS, ZentrixFunItems.BEE_LEGGINGS, ZentrixFunItems.BEE_BOOTS);
        register("wise_talisman", 271, "Talisman of the Wise", 20, ZentrixFunItems.TALISMAN_WISE);
        register("book_binder", 272, "Enchantment Book Binding", 26, ZentrixFunItems.BOOK_BINDER);
        register("auto_crafting", 273, "Automatic Crafting", 30, ZentrixFunItems.CRAFTING_MOTOR, ZentrixFunItems.VANILLA_AUTO_CRAFTER, ZentrixFunItems.ENHANCED_AUTO_CRAFTER, ZentrixFunItems.ARMOR_AUTO_CRAFTER);
        register("produce_collector", 274, "Automatic Milking", 20, ZentrixFunItems.PRODUCE_COLLECTOR);
        register("improved_generators", 275, "Improved Generators", 24, ZentrixFunItems.COAL_GENERATOR_2, ZentrixFunItems.LAVA_GENERATOR_2);
        register("ingredients_and_cheese", 276, "ZentrixFun Cuisine", 5, ZentrixFunItems.SALT, ZentrixFunItems.WHEAT_FLOUR, ZentrixFunItems.HEAVY_CREAM, ZentrixFunItems.CHEESE, ZentrixFunItems.BUTTER);
        register("medium_tier_auto_enchanting", 277, "Fast Automatic Enchanting and Disenchanting", 48, ZentrixFunItems.AUTO_ENCHANTER_2, ZentrixFunItems.AUTO_DISENCHANTER_2);
        register("portable_teleporter", 278, "Teleportation from Anywhere", 42, ZentrixFunItems.PORTABLE_TELEPORTER);
        register("trident", 279, "Trident", 20, "TRIDENT");
        register("farmer_talisman", 280, "Talisman of the Farmer", 18, ZentrixFunItems.TALISMAN_FARMER);
        register("rainbow_armor", 281, "I wanna see the rainbow high in the sky", 22, ZentrixFunItems.RAINBOW_HELMET, ZentrixFunItems.RAINBOW_CHESTPLATE, ZentrixFunItems.RAINBOW_LEGGINGS, ZentrixFunItems.RAINBOW_BOOTS);
    }

    private static void register(String key, int id, String name, int defaultCost, ZentrixFunItemStack... items) {
        ItemStack[] array = Arrays.stream(items).map(ZentrixFunItemStack::item).toArray(ItemStack[]::new);
        register(key, id, name, defaultCost, array);
    }

    @ParametersAreNonnullByDefault
    private static void register(String key, int id, String name, int defaultCost, ItemStack... items) {
        Research research = new Research(new NamespacedKey(ZentrixFun.instance(), key), id, name, defaultCost);

        for (ItemStack item : items) {
            ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);

            if (sfItem != null) {
                research.addItems(sfItem);
            }
        }

        research.register();
    }

    @ParametersAreNonnullByDefault
    private static void register(String key, int id, String name, int defaultCost, String... items) {
        Research research = new Research(new NamespacedKey(ZentrixFun.instance(), key), id, name, defaultCost);

        for (String itemId : items) {
            ZentrixFunItem sfItem = ZentrixFunItem.getById(itemId);

            if (sfItem != null) {
                research.addItems(sfItem);
            }
        }

        research.register();
    }
}
