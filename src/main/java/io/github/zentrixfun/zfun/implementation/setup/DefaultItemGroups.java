package io.github.zentrixfun.zfun.implementation.setup;

import java.time.Month;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.groups.FlexItemGroup;
import io.github.zentrixfun.zfun.api.items.groups.LockedItemGroup;
import io.github.zentrixfun.zfun.api.items.groups.SeasonalItemGroup;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.utils.ChatUtils;
import io.github.zentrixfun.zfun.utils.HeadTexture;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;

/**
 * This class holds a reference to every {@link ItemGroup}
 * found in ZentrixFun itself.
 *
 * Addons should use their own {@link ItemGroup} hence why the visible of this class was now
 * changed to package-private. Only {@link ZentrixFunItemSetup} has access to this class.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemGroup
 * @see LockedItemGroup
 * @see SeasonalItemGroup
 *
 */
class DefaultItemGroups {

    // Standard Item Groups
    protected final ItemGroup weapons = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "weapons"), ItemStackFactory.create(ZentrixFunItems.BLADE_OF_VAMPIRES.item(), "&7Weapons"), 1);
    protected final ItemGroup tools = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "tools"), ItemStackFactory.create(ZentrixFunItems.SMELTERS_PICKAXE.item(), "&7Tools"), 1);
    protected final ItemGroup usefulItems = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "items"), ItemStackFactory.create(ZentrixFunItems.BACKPACK_MEDIUM.item(), "&7Useful Items"), 1);
    protected final ItemGroup basicMachines = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "basic_machines"), ItemStackFactory.create(ZentrixFunItems.ENHANCED_CRAFTING_TABLE.item(), "&7Basic Machines"), 1);
    protected final ItemGroup food = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "food"), ItemStackFactory.create(ZentrixFunItems.FORTUNE_COOKIE.item(), "&7Food"), 2);
    protected final ItemGroup armor = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "armor"), ItemStackFactory.create(ZentrixFunItems.DAMASCUS_STEEL_CHESTPLATE.item(), "&7Armor"), 2);

    // Magical
    protected final ItemGroup magicalResources = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "magical_items"), ItemStackFactory.create(ZentrixFunItems.ENDER_RUNE.item(), "&7Magical Items"), 2);
    protected final ItemGroup magicalGadgets = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "magical_gadgets"), ItemStackFactory.create(ZentrixFunItems.INFUSED_ELYTRA.item(), "&7Magical Gadgets"), 3);
    protected final ItemGroup magicalArmor = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "magical_armor"), ItemStackFactory.create(ZentrixFunItems.ENDER_HELMET.item(), "&7Magical Armor"), 2);

    // Resources and tech stuff
    protected final ItemGroup misc = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "misc"), ItemStackFactory.create(ZentrixFunItems.TIN_CAN.item(), "&7Miscellaneous"), 2);
    protected final ItemGroup technicalComponents = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "tech_misc"), ItemStackFactory.create(ZentrixFunItems.HEATING_COIL.item(), "&7Technical Components"), 2);
    protected final ItemGroup technicalGadgets = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "technical_gadgets"), ItemStackFactory.create(ZentrixFunItems.STEEL_JETPACK.item(), "&7Technical Gadgets"), 3);
    protected final ItemGroup resources = new ItemGroup(new NamespacedKey(ZentrixFun.instance(), "resources"), ItemStackFactory.create(ZentrixFunItems.SYNTHETIC_SAPPHIRE.item(), "&7Resources"), 1);

    // Locked Item Groups
    protected final LockedItemGroup electricity = new LockedItemGroup(new NamespacedKey(ZentrixFun.instance(), "electricity"), ItemStackFactory.create(ZentrixFunItems.NUCLEAR_REACTOR.item(), "&bEnergy and Electricity"), 4, basicMachines.getKey());
    protected final LockedItemGroup androids = new LockedItemGroup(new NamespacedKey(ZentrixFun.instance(), "androids"), ItemStackFactory.create(ZentrixFunItems.PROGRAMMABLE_ANDROID.item(), "&cProgrammable Androids"), 4, basicMachines.getKey());
    protected final ItemGroup cargo = new LockedItemGroup(new NamespacedKey(ZentrixFun.instance(), "cargo"), ItemStackFactory.create(ZentrixFunItems.CARGO_MANAGER.item(), "&cCargo Management"), 4, basicMachines.getKey());
    protected final LockedItemGroup gps = new LockedItemGroup(new NamespacedKey(ZentrixFun.instance(), "gps"), ItemStackFactory.create(ZentrixFunItems.GPS_TRANSMITTER.item(), "&bGPS-based Machines"), 4, basicMachines.getKey());

    // Seasonal Item Groups
    protected final SeasonalItemGroup christmas = new SeasonalItemGroup(new NamespacedKey(ZentrixFun.instance(), "christmas"), Month.DECEMBER, 1, ItemStackFactory.create(ZentrixFunUtils.getCustomHead("215ba31cde2671b8f176de6a9ffd008035f0590d63ee240be6e8921cd2037a45"), ChatUtils.christmas("Christmas") + " &7(December only)"));
    protected final SeasonalItemGroup valentinesDay = new SeasonalItemGroup(new NamespacedKey(ZentrixFun.instance(), "valentines_day"), Month.FEBRUARY, 2, ItemStackFactory.create(ZentrixFunUtils.getCustomHead("55d89431d14bfef2060461b4a3565614dc51115c001fae2508e8684bc0ae6a80"), "&dValentine's Day" + " &7(14th February)"));
    protected final SeasonalItemGroup easter = new SeasonalItemGroup(new NamespacedKey(ZentrixFun.instance(), "easter"), Month.APRIL, 2, ItemStackFactory.create(HeadTexture.EASTER_EGG.getAsItemStack(), "&6Easter" + " &7(April)"));
    protected final SeasonalItemGroup birthday = new SeasonalItemGroup(new NamespacedKey(ZentrixFun.instance(), "birthday"), Month.OCTOBER, 1, ItemStackFactory.create(Material.FIREWORK_ROCKET, "&a&lTheBusyBiscuit's Birthday &7(26th October)"));
    protected final SeasonalItemGroup halloween = new SeasonalItemGroup(new NamespacedKey(ZentrixFun.instance(), "halloween"), Month.OCTOBER, 1, ItemStackFactory.create(Material.JACK_O_LANTERN, "&6&lHalloween &7(31st October)"));

    // Flex Item Groups
    protected final FlexItemGroup rickFlexGroup = new RickFlexGroup(new NamespacedKey(ZentrixFun.instance(), "rick"));
}
