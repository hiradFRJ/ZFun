package io.github.zentrixfun.zfun.api.items;

import java.text.MessageFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.apache.commons.lang.Validate;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.permissions.Permission;

import io.github.bakedlibs.dough.collections.OptionalMap;
import io.github.bakedlibs.dough.items.ItemUtils;
import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.api.ZentrixFunBranch;
import io.github.zentrixfun.zfun.api.exceptions.IdConflictException;
import io.github.zentrixfun.zfun.api.exceptions.IncompatibleItemHandlerException;
import io.github.zentrixfun.zfun.api.exceptions.MissingDependencyException;
import io.github.zentrixfun.zfun.api.exceptions.UnregisteredItemException;
import io.github.zentrixfun.zfun.api.exceptions.WrongItemStackException;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.api.researches.Research;
import io.github.zentrixfun.zfun.core.ZentrixFunRegistry;
import io.github.zentrixfun.zfun.core.attributes.NotConfigurable;
import io.github.zentrixfun.zfun.core.attributes.Placeable;
import io.github.zentrixfun.zfun.core.attributes.Radioactive;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.core.handlers.GlobalItemHandler;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.VanillaItem;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.enchanting.AutoDisenchanter;
import io.github.zentrixfun.zfun.implementation.items.electric.machines.enchanting.AutoEnchanter;

import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.handlers.BlockTicker;

/**
 * A {@link ZentrixFunItem} is a custom item registered by a {@link ZentrixFunAddon}.
 * This class defines the behaviours of the item, you can assign an {@link ItemHandler}
 * to give the item functionality.
 * In contrast to that the {@link ZentrixFunItemStack} defines the look and feel of the item.
 *
 * Remember to call {@link #register(ZentrixFunAddon)} on your {@link ZentrixFunItem} for it
 * to appear in the {@link ZentrixFunGuide}.
 *
 * @author TheBusyBiscuit
 * @author Poslovitch
 *
 * @see ZentrixFunItemStack
 * @see ZentrixFunAddon
 *
 */
public class ZentrixFunItem implements Placeable {

    /**
     * This is our item id.
     */
    private final String id;

    /**
     * This is the original {@link ItemStack} that represents this item.
     * It is immutable and should always be cloned, never used directly.
     */
    private final ItemStack itemStackTemplate;

    /**
     * This is a reference to the {@link ZentrixFunAddon} that registered this
     * {@link ZentrixFunItem}, if the item has not been registered yet, it will be null.
     */
    protected ZentrixFunAddon addon;

    /**
     * This is the state of this {@link ZentrixFunItem}.
     */
    private ItemState state = ItemState.UNREGISTERED;

    /**
     * This is the {@link ItemGroup} in which this {@link ZentrixFunItem} can be found.
     */
    private ItemGroup itemGroup;

    /**
     * This is a reference to the associated {@link Research}, can be null.
     */
    private Research research;

    private ItemStack[] recipe;
    private RecipeType recipeType;
    protected ItemStack recipeOutput;

    protected boolean enchantable = true;
    protected boolean disenchantable = true;
    protected boolean hidden = false;
    protected boolean useableInWorkbench = false;

    private Optional<String> wikiURL = Optional.empty();

    private final OptionalMap<Class<? extends ItemHandler>, ItemHandler> itemHandlers = new OptionalMap<>(HashMap::new);
    private final Set<ItemSetting<?>> itemSettings = new HashSet<>();

    private boolean ticking = false;
    private BlockTicker blockTicker;

    /**
     * This creates a new {@link ZentrixFunItem} from the given arguments.
     *
     * @param itemGroup
     *            The {@link ItemGroup} this {@link ZentrixFunItem} belongs to
     * @param item
     *            The {@link ZentrixFunItemStack} that describes the visual features of our {@link ZentrixFunItem}
     * @param recipeType
     *            the {@link RecipeType} that determines how this {@link ZentrixFunItem} is crafted
     * @param recipe
     *            An Array representing the recipe of this {@link ZentrixFunItem}
     */
    @ParametersAreNonnullByDefault
    public ZentrixFunItem(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        this(itemGroup, item, recipeType, recipe, null);
    }

    /**
     * This creates a new {@link ZentrixFunItem} from the given arguments.
     *
     * @param itemGroup
     *            The {@link ItemGroup} this {@link ZentrixFunItem} belongs to
     * @param item
     *            The {@link ZentrixFunItemStack} that describes the visual features of our {@link ZentrixFunItem}
     * @param recipeType
     *            the {@link RecipeType} that determines how this {@link ZentrixFunItem} is crafted
     * @param recipe
     *            An Array representing the recipe of this {@link ZentrixFunItem}
     * @param recipeOutput
     *            The result of crafting this item
     */
    @ParametersAreNonnullByDefault
    public ZentrixFunItem(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            @Nullable ItemStack recipeOutput) {
        Validate.notNull(itemGroup, "'itemGroup' is not allowed to be null!");
        Validate.notNull(item, "'item' is not allowed to be null!");
        Validate.notNull(recipeType, "'recipeType' is not allowed to be null!");

        this.itemGroup = itemGroup;
        this.itemStackTemplate = item.item();
        this.id = item.getItemId();
        this.recipeType = recipeType;
        this.recipe = recipe;
        this.recipeOutput = recipeOutput;
    }

    /**
     * This creates a new {@link ZentrixFunItem} from the given arguments.
     *
     * @param itemGroup
     *                  The {@link ItemGroup} this {@link ZentrixFunItem} belongs
     *                  to
     * @param item
     *                  The {@link ZentrixFunItemStack} that describes the visual
     *                  features of our {@link ZentrixFunItem}
     */
    @ParametersAreNonnullByDefault
    public ZentrixFunItem(ItemGroup itemGroup, ZentrixFunItemStack item) {
        this(itemGroup, item, RecipeType.NULL, new ItemStack[] {});
    }

    // Previously deprecated constructor, now only for internal purposes
    @ParametersAreNonnullByDefault
    protected ZentrixFunItem(ItemGroup itemGroup, ItemStack item, String id, RecipeType recipeType, ItemStack[] recipe) {
        Validate.notNull(itemGroup, "'itemGroup' is not allowed to be null!");
        Validate.notNull(item, "'item' is not allowed to be null!");
        Validate.notNull(id, "'id' is not allowed to be null!");
        Validate.notNull(recipeType, "'recipeType' is not allowed to be null!");

        this.itemGroup = itemGroup;
        this.itemStackTemplate = item;
        this.id = id;
        this.recipeType = recipeType;
        this.recipe = recipe;
    }

    /**
     * Returns the identifier of this {@link ZentrixFunItem}.
     *
     * @return the identifier of this {@link ZentrixFunItem}
     */
    public final @Nonnull String getId() {
        return id;
    }

    /**
     * This method returns the {@link ItemState} this {@link ZentrixFunItem}
     * is currently in. This can be used to determine whether a {@link ZentrixFunItem}
     * is enabled or disabled.
     *
     * {@link VanillaItem} represents a special case here.
     *
     * @return The {@link ItemState} of this {@link ZentrixFunItem}
     */
    public @Nonnull ItemState getState() {
        return state;
    }

    /**
     * This returns the {@link ItemStack} of this {@link ZentrixFunItem}.
     * The {@link ItemStack} describes the look and feel of this {@link ZentrixFunItem}.
     *
     * @return The {@link ItemStack} that this {@link ZentrixFunItem} represents
     */
    public @Nonnull ItemStack getItem() {
        return itemStackTemplate.clone();
    }

    /**
     * This returns the {@link ItemGroup} of our {@link ZentrixFunItem}, every {@link ZentrixFunItem}
     * is associated with exactly one {@link ItemGroup}.
     *
     * @return The {@link ItemGroup} that this {@link ZentrixFunItem} belongs to
     */
    public @Nonnull ItemGroup getItemGroup() {
        return itemGroup;
    }

    /**
     * Retrieve the recipe for this {@link ZentrixFunItem}.
     *
     * @return An {@link ItemStack} array of 9 which represents the recipe for this {@link ZentrixFunItem}
     */
    public @Nonnull ItemStack[] getRecipe() {
        return recipe;
    }

    /**
     * This method returns the {@link RecipeType}.
     * The {@link RecipeType} determines how this {@link ZentrixFunItem} is crafted.
     *
     * @return The {@link RecipeType} of this {@link ZentrixFunItem}
     */
    public @Nonnull RecipeType getRecipeType() {
        return recipeType;
    }

    /**
     * This method returns the result of crafting this {@link ZentrixFunItem}
     *
     * @return The recipe output of this {@link ZentrixFunItem}
     */
    public @Nonnull ItemStack getRecipeOutput() {
        return recipeOutput != null ? recipeOutput.clone() : itemStackTemplate.clone();
    }

    /**
     * This method returns the {@link Research} this {@link ZentrixFunItem} is linked to.
     * This will be null if the item is not linked to any {@link Research}
     *
     * @return The linked {@link Research} or null
     */
    public final @Nullable Research getResearch() {
        return research;
    }

    /**
     * This returns whether this {@link ZentrixFunItem} has a {@link Research}
     * assigned to it.
     * It is equivalent to a null check performed on {@link #getResearch()}.
     *
     * @return Whether this {@link ZentrixFunItem} has a {@link Research}
     */
    public final boolean hasResearch() {
        return research != null;
    }

    /**
     * This returns a {@link Set} containing all instances of {@link ItemSetting} for this {@link ZentrixFunItem}.
     *
     * @return A {@link Set} of every {@link ItemSetting} for this {@link ZentrixFunItem}
     */
    public @Nonnull Set<ItemSetting<?>> getItemSettings() {
        return itemSettings;
    }

    /**
     * This method returns an {@link Optional} holding an {@link ItemSetting} with the given
     * key and data type. Or an empty {@link Optional} if this {@link ZentrixFunItem} has no such {@link ItemSetting}.
     *
     * @param <T>
     *            The Type of value stored in this {@link ItemSetting}
     * @param key
     *            The key of this {@link ItemSetting}
     * @param c
     *            The {@link Class} of the type of value stored by this setting
     *
     * @return An {@link Optional} describing the result
     */
    @SuppressWarnings("unchecked")
    public @Nonnull <T> Optional<ItemSetting<T>> getItemSetting(@Nonnull String key, @Nonnull Class<T> c) {
        for (ItemSetting<?> setting : itemSettings) {
            if (setting.getKey().equals(key) && setting.isType(c)) {
                return Optional.of((ItemSetting<T>) setting);
            }
        }

        return Optional.empty();
    }

    /**
     * This returns whether or not this {@link ZentrixFunItem} is allowed to be used in
     * an {@link AutoEnchanter}.
     *
     * @return Whether this {@link ZentrixFunItem} can be enchanted.
     */
    public boolean isEnchantable() {
        return enchantable;
    }

    /**
     * This returns whether or not this {@link ZentrixFunItem} is allowed to be used in
     * an {@link AutoDisenchanter}.
     *
     * @return Whether this {@link ZentrixFunItem} can be disenchanted.
     */
    public boolean isDisenchantable() {
        return disenchantable;
    }

    /**
     * This method returns whether this {@link ZentrixFunItem} was hidden from the
     * {@link ZentrixFunGuide}.
     *
     * @return Whether this {@link ZentrixFunItem} is hidden.
     */
    public final boolean isHidden() {
        return hidden;
    }

    /**
     * This method will forcefully hide this {@link ZentrixFunItem} from the {@link ZentrixFunGuide}.
     *
     * @param hidden Whether to hide this {@link ZentrixFunItem} or not
     */
    public void setHidden(boolean hidden) {
        if (this.hidden != hidden) {
            this.hidden = hidden;

            if (state == ItemState.ENABLED) {
                if (hidden) {
                    itemGroup.remove(this);
                } else {
                    itemGroup.add(this);
                }
            }
        }
    }

    /**
     * This method returns whether this {@link ZentrixFunItem} is disabled.
     *
     * @return Whether this {@link ZentrixFunItem} is disabled.
     */
    public boolean isDisabled() {
        if (state == ItemState.UNREGISTERED) {
            error("isDisabled() cannot be called before registering the item", new UnregisteredItemException(this));
            return false;
        }

        return state != ItemState.ENABLED;
    }

    /**
     * This method returns whether this {@link ZentrixFunItem} is disabled
     * for that specific {@link World}.
     * Note that if the item is disabled globally, this method will still return false.
     *
     * @param world
     *            The {@link World} to check
     *
     * @return Whether this {@link ZentrixFunItem} is disabled in that world (or in general).
     */
    public boolean isDisabledIn(@Nonnull World world) {
        if (state == ItemState.UNREGISTERED) {
            error(
                    "isDisabled(World) cannot be called before registering the item",
                    new UnregisteredItemException(this));
            return false;
        }

        // Check if the Item is disabled globally or in this specific world
        return isDisabled() || !ZentrixFun.getWorldSettingsService().isEnabled(world, this);
    }

    /**
     * This method returns the {@link ZentrixFunAddon} that registered this
     * {@link ZentrixFunItem}. If this Item is from ZentrixFun itself, the current
     * instance of {@link ZentrixFun} will be returned.
     * Use an instanceof check to account for that.
     *
     * @return The {@link ZentrixFunAddon} that registered this {@link ZentrixFunItem}
     */
    public final @Nonnull ZentrixFunAddon getAddon() {
        if (addon == null) {
            throw new UnregisteredItemException(this);
        }

        return addon;
    }

    public BlockTicker getBlockTicker() {
        return blockTicker;
    }

    /**
     * This method registers this {@link ZentrixFunItem}.
     * Always call this method after your {@link ZentrixFunItem} has been initialized.
     * Never call it more than once!
     *
     * @param addon
     *            The {@link ZentrixFunAddon} that this {@link ZentrixFunItem} belongs to.
     */
    public void register(@Nonnull ZentrixFunAddon addon) {
        Validate.notNull(addon, "A ZentrixFunAddon cannot be null!");
        Validate.notNull(addon.getJavaPlugin(), "ZentrixFunAddon#getJavaPlugin() is not allowed to return null!");

        this.addon = addon;

        try {
            checkDependencies(addon);
            checkForConflicts();

            preRegister();

            if (recipe == null) {
                recipe = new ItemStack[9];
            } else if (recipe.length < 9) {
                recipe = Arrays.copyOf(recipe, 9);
            }

            ZentrixFun.getRegistry().getAllZentrixFunItems().add(this);
            ZentrixFun.getRegistry().getZentrixFunItemIds().put(id, this);

            // Items that are "not-configurable" cannot be configured.
            if (!(this instanceof NotConfigurable)) {
                ZentrixFun.getItemCfg().setDefaultValue(id + ".enabled", true);
                ZentrixFun.getItemCfg().setDefaultValue(id + ".can-be-used-in-workbenches", useableInWorkbench);
                ZentrixFun.getItemCfg().setDefaultValue(id + ".hide-in-guide", hidden);
                ZentrixFun.getItemCfg().setDefaultValue(id + ".allow-enchanting", enchantable);
                ZentrixFun.getItemCfg().setDefaultValue(id + ".allow-disenchanting", disenchantable);

                // Load all item settings
                for (ItemSetting<?> setting : itemSettings) {
                    setting.reload();
                }
            }

            if (ticking && !ZentrixFun.getCfg().getBoolean("URID.enable-tickers")) {
                state = ItemState.DISABLED;
                return;
            }

            if (this instanceof NotConfigurable) {
                /*
                 * Not-configurable items will be enabled.
                 * Any other settings will remain as default.
                 */
                state = ItemState.ENABLED;
            } else if (ZentrixFun.getItemCfg().getBoolean(id + ".enabled")) {
                // The item has been enabled.
                state = ItemState.ENABLED;
                useableInWorkbench = ZentrixFun.getItemCfg().getBoolean(id + ".can-be-used-in-workbenches");
                hidden = ZentrixFun.getItemCfg().getBoolean(id + ".hide-in-guide");
                enchantable = ZentrixFun.getItemCfg().getBoolean(id + ".allow-enchanting");
                disenchantable = ZentrixFun.getItemCfg().getBoolean(id + ".allow-disenchanting");
            } else if (this instanceof VanillaItem) {
                // This item is a vanilla "mock" but was disabled.
                state = ItemState.VANILLA_FALLBACK;
            } else {
                // The item has been disabled.
                state = ItemState.DISABLED;
            }

            // Now we can be certain this item should be enabled
            if (state == ItemState.ENABLED) {
                onEnable();
            } else {
                // Clear item handlers if we are disabled so that calling them isn't possible later on
                for (ItemHandler handler : this.itemHandlers.values()) {
                    if (handler instanceof BlockTicker) {
                        ZentrixFun.getRegistry().getTickerBlocks().remove(getId());
                    }
                }
                this.itemHandlers.clear();
            }

            // Lock the ZentrixFunItemStack from any accidental manipulations
            if (itemStackTemplate instanceof ZentrixFunItemStack stack && isItemStackImmutable()) {
                stack.lock();
            }

            postRegister();

            // handle runtime-registrations / auto-loading
            if (ZentrixFun.getConfigManager().isAutoLoadingEnabled() && state == ItemState.ENABLED) {
                info("Item was registered during runtime.");
                load();
            }
        } catch (Exception x) {
            error("Registering " + toString() + " has failed!", x);
        }
    }

    /**
     * Enables this ZentrixFunItem.
     * This method is called when the item is enabled after being disabled.
     */
    public void enable() {
        if (state != ItemState.DISABLED) {
            return;
        }

        if (this instanceof Radioactive) {
            ZentrixFun.getRegistry().getRadioactiveItems().add(this);
        }

        state = ItemState.ENABLED;

        ZentrixFun.getRegistry().getEnabledZentrixFunItems().add(this);
    }

    /**
     * This method is called when this {@link ZentrixFunItem} is disabled after reloaded.
     */
    public void disable() {
        if (this instanceof Radioactive) {
            ZentrixFun.getRegistry().getRadioactiveItems().remove(this);
        }

        // Disable ticking block
        ZentrixFun.getRegistry().getTickerBlocks().remove(getId());

        state = ItemState.DISABLED;

        ZentrixFun.getRegistry().getEnabledZentrixFunItems().remove(this);
    }

    /**
     * This method is called when this {@link ZentrixFunItem} is currently being registered
     * and we are certain that it will be enabled.
     *
     * <strong>This method is for internal purposes, like {@link ItemGroup} registration only</strong>
     */
    private final void onEnable() {
        // Register the ItemGroup too if it hasn't been registered yet
        if (!itemGroup.isRegistered()) {
            itemGroup.register(addon);
        }

        // Send out deprecation warnings for any classes or interfaces
        checkForDeprecations(getClass());

        // Check for an illegal stack size
        if (itemStackTemplate.getAmount() != 1) {
            // @formatter:off
            warn("This item has an illegal stack size: " + itemStackTemplate.getAmount()
                + ". An Item size of 1 is recommended. Please inform the author(s) of " + addon.getName()
                + " to fix this. Crafting Results with amounts of higher should be handled"
                + " via the recipeOutput parameter!");
            // @formatter:on
        }

        // Add it to the list of enabled items
        ZentrixFun.getRegistry().getEnabledZentrixFunItems().add(this);

        // Load our Item Handlers
        loadItemHandlers();

        // Properly mark this Item as radioactive
        if (this instanceof Radioactive) {
            ZentrixFun.getRegistry().getRadioactiveItems().add(this);
        }
    }

    private void loadItemHandlers() {
        for (ItemHandler handler : itemHandlers.values()) {
            Optional<IncompatibleItemHandlerException> exception = handler.validate(this);

            // Check if the validation caused an exception.
            if (exception.isPresent()) {
                throw exception.get();
            } else {
                /*
                 * Make developers or at least Server admins aware that an Item
                 * is using a deprecated ItemHandler
                 */
                checkForDeprecations(handler.getClass());
            }

            /*
             * If this ItemHandler is "global" (not bound to this ZentrixFunItem),
             * we add it to the list of global Item handlers
             */
            if (handler instanceof GlobalItemHandler) {
                ZentrixFunRegistry registry = ZentrixFun.getRegistry();
                registry.getGlobalItemHandlers(handler.getIdentifier()).add(handler);
            }
        }
    }

    /**
     * This method returns whether the original {@link ZentrixFunItemStack} of this
     * {@link ZentrixFunItem} is immutable.
     *
     * If <code>true</code> is returned, then any changes to the original {@link ZentrixFunItemStack}
     * will be rejected with a {@link WrongItemStackException}.
     * This ensures integrity so developers don't accidentally damage the wrong {@link ItemStack}.
     *
     * @return Whether the original {@link ZentrixFunItemStack} is immutable.
     */
    protected boolean isItemStackImmutable() {
        return true;
    }

    /**
     * This method checks if the dependencies have been set up correctly.
     *
     * @param addon
     *            The {@link ZentrixFunAddon} trying to register this {@link ZentrixFunItem}
     */
    private void checkDependencies(@Nonnull ZentrixFunAddon addon) {
        if (!addon.hasDependency("ZentrixFun")) {
            throw new MissingDependencyException(addon, "ZentrixFun");
        }
    }

    /**
     * This method checks for id conflicts.
     */
    private void checkForConflicts() {
        ZentrixFunItem conflictingItem = getById(id);

        if (conflictingItem != null) {
            throw new IdConflictException(this, conflictingItem);
        }
    }

    /**
     * This method checks recursively for all {@link Class} parents to look for any {@link Deprecated}
     * elements.
     *
     * If a {@link Deprecated} element was found, a warning message will be printed.
     *
     * @param c
     *            The {@link Class} from which to start this operation.
     */
    private void checkForDeprecations(@Nullable Class<?> c) {
        if (ZentrixFun.getUpdater().getBranch() == ZentrixFunBranch.DEVELOPMENT) {
            /*
             * This method is currently way too spammy with all the restructuring going on...
             * Since DEV builds are anyway under "development", things may be relocated.
             * So we fire these only for stable versions, since devs should update then, so
             * it's the perfect moment to tell them to act.
             */
            return;
        }

        /*
         * We do not wanna throw an Exception here since this could also mean that.
         * We have reached the end of the Class hierarchy
         */
        if (c != null) {
            // Check if this Class is deprecated
            if (c.isAnnotationPresent(Deprecated.class)) {
                warn("The inherited Class \""
                        + c.getName()
                        + "\" has been deprecated. Check the documentation for more details!");
            }

            for (Class<?> parent : c.getInterfaces()) {
                // Check if this Interface is deprecated
                if (parent.isAnnotationPresent(Deprecated.class)) {
                    warn("The implemented Interface \""
                            + parent.getName()
                            + "\" has been deprecated. Check the documentation for more details!");
                }
            }

            // Recursively lookup the super class
            checkForDeprecations(c.getSuperclass());
        }
    }

    /**
     * This method will set the {@link Research} of this {@link ZentrixFunItem}.
     * You don't have to call this method if your {@link ZentrixFunItem} was linked to your {@link Research}
     * using {@link Research#addItems(ZentrixFunItem...)}
     *
     * @param research
     *            The new {@link Research} for this {@link ZentrixFunItem}, or null
     */
    public void setResearch(@Nullable Research research) {
        if (this.research != null) {
            this.research.getAffectedItems().remove(this);
        }

        if (research != null) {
            research.getAffectedItems().add(this);
        }

        this.research = research;
    }

    /**
     * Sets the recipe for this {@link ZentrixFunItem}.
     *
     * @param recipe
     *            The recipe for this {@link ItemStack}
     */
    public void setRecipe(@Nonnull ItemStack[] recipe) {
        if (recipe == null || recipe.length != 9) {
            throw new IllegalArgumentException("Recipes must be of length 9");
        }

        this.recipe = recipe;
    }

    /**
     * Sets the {@link RecipeType} for this {@link ZentrixFunItem}.
     *
     * @param type
     *            The {@link RecipeType} for this {@link ZentrixFunItem}
     */
    public void setRecipeType(@Nonnull RecipeType type) {
        Validate.notNull(type, "The RecipeType is not allowed to be null!");
        this.recipeType = type;
    }

    /**
     * This sets the {@link ItemGroup} in which this {@link ZentrixFunItem} will be displayed.
     *
     * @param itemGroup
     *            The new {@link ItemGroup}
     */
    public void setItemGroup(@Nonnull ItemGroup itemGroup) {
        Validate.notNull(itemGroup, "The ItemGroup is not allowed to be null!");

        this.itemGroup.remove(this);
        itemGroup.add(this);

        this.itemGroup = itemGroup;
    }

    /**
     * This method will set the result of crafting this {@link ZentrixFunItem}.
     * If null is passed, then it will use the default item as the recipe result.
     *
     * @param output
     *            The {@link ItemStack} that will be the result of crafting this {@link ZentrixFunItem}
     */
    public void setRecipeOutput(@Nullable ItemStack output) {
        this.recipeOutput = output;
    }

    /**
     * This method returns whether or not this {@link ZentrixFunItem} is allowed to
     * be used in a Crafting Table.
     *
     * Items of type {@link VanillaItem} may be used in workbenches for example.
     *
     * @see #setUseableInWorkbench(boolean)
     *
     * @return Whether this {@link ZentrixFunItem} may be used in a Workbench.
     */
    public boolean isUseableInWorkbench() {
        return useableInWorkbench;
    }

    /**
     * This sets whether or not this {@link ZentrixFunItem} is allowed to be
     * used in a normal Crafting Table.
     *
     * @param useable
     *            Whether this {@link ZentrixFunItem} should be useable in a workbench
     *
     * @return This instance of {@link ZentrixFunItem}
     */
    public @Nonnull ZentrixFunItem setUseableInWorkbench(boolean useable) {
        this.useableInWorkbench = useable;

        return this;
    }

    /**
     * This method checks whether the provided {@link ItemStack} represents
     * this {@link ZentrixFunItem}.
     *
     * @param item
     *            The {@link ItemStack} to compare
     *
     * @return Whether the given {@link ItemStack} represents this {@link ZentrixFunItem}
     */
    public boolean isItem(@Nullable ItemStack item) {
        if (item == null) {
            return false;
        }

        // If the given item is a ZentrixFunitemStack, simply compare the id
        if (item instanceof ZentrixFunItemStack stack) {
            return getId().equals(stack.getItemId());
        }

        if (item.hasItemMeta()) {
            Optional<String> itemId = ZentrixFun.getItemDataService().getItemData(item);

            if (itemId.isPresent()) {
                return getId().equals(itemId.get());
            }
        }

        return false;
    }

    /**
     * This method is used for internal purposes only.
     */
    public void load() {
        if (!hidden) {
            itemGroup.add(this);
        }

        recipeType.register(recipe, getRecipeOutput());
    }

    /**
     * This method will add any given {@link ItemHandler} to this {@link ZentrixFunItem}.
     * Note that this will not work after the {@link ZentrixFunItem} was registered.
     *
     * @param handlers
     *            Any {@link ItemHandler} that should be added to this {@link ZentrixFunItem}
     */
    public final void addItemHandler(ItemHandler... handlers) {
        Validate.notEmpty(handlers, "You cannot add zero handlers...");
        Validate.noNullElements(handlers, "You cannot add any 'null' ItemHandler!");

        // Make sure they are added before the item was registered.
        if (state != ItemState.UNREGISTERED) {
            throw new UnsupportedOperationException(
                    "You cannot add an ItemHandler after the ZentrixFunItem was registered.");
        }

        for (ItemHandler handler : handlers) {
            itemHandlers.put(handler.getIdentifier(), handler);

            // Tickers are a special case (at the moment at least)
            if (handler instanceof BlockTicker ticker) {
                ticking = true;
                ZentrixFun.getRegistry().getTickerBlocks().add(getId());
                blockTicker = ticker;
            }
        }
    }

    /**
     * This method will add any given {@link ItemSetting} to this {@link ZentrixFunItem}.
     * Note that this will not work after the {@link ZentrixFunItem} was registered.
     *
     * @param settings
     *            Any {@link ItemSetting} that should be added to this {@link ZentrixFunItem}
     */
    public final void addItemSetting(ItemSetting<?>... settings) {
        Validate.notEmpty(settings, "You cannot add zero settings...");
        Validate.noNullElements(settings, "You cannot add any 'null' ItemSettings!");

        if (state != ItemState.UNREGISTERED) {
            throw new UnsupportedOperationException(
                    "You cannot add an ItemSetting after the ZentrixFunItem was registered.");
        }

        if (this instanceof NotConfigurable) {
            throw new UnsupportedOperationException(
                    "This Item has been marked as NotConfigurable and cannot accept Item Settings!");
        }

        for (ItemSetting<?> setting : settings) {
            if (setting != null) {
                // Prevent two Item Settings with the same key
                for (ItemSetting<?> existingSetting : itemSettings) {
                    if (existingSetting.getKey().equals(setting.getKey())) {
                        throw new IllegalArgumentException(
                                "This Item has already an ItemSetting with this key: " + setting.getKey());
                    }
                }

                itemSettings.add(setting);
            }
        }
    }

    /**
     * This method is called before {@link #register(ZentrixFunAddon)}.
     * Override this method to add any additional setup, adding an {@link ItemHandler} for example.
     */
    public void preRegister() {
        // Override this method to execute code before the Item has been registered
        // Useful for calls to addItemHandler(...)
    }

    /**
     * This method is called after {@link #register(ZentrixFunAddon)}.
     * Override this method to add any additional setup that needs to happen after
     * the original registration of this {@link ZentrixFunItem}.
     */
    public void postRegister() {
        // Override this method to execute code after the Item has been registered
        // Useful for calls to ZentrixFun.getItemValue(...)
    }

    /**
     * This method will assign the given wiki page to this Item.
     * Note that you only need to provide the page name itself,
     * the URL to our wiki is prepended automatically.
     *
    * Do not return the official Chinese wiki address directly.
    * Downstream projects should call {@link ZentrixFunItem#addWikiPage(String)} instead.
     *
     * @param page
     *            The associated wiki page
     */
    @Deprecated
    public final void addOfficialWikipage(@Nonnull String page) {
        Validate.notNull(page, "Wiki page cannot be null.");
        // Convert anchor-style links to query parameters for the wiki
        page = page.replace("#", "?id=");
        wikiURL = Optional.of("https://slimefun-wiki.guizhanss.cn/" + page);
    }

    /**
     * Assigns the wiki page for this item.
     *
     * @param page the wiki page for this item
     */
    public final void addWikiPage(@Nonnull String page) {
        Validate.notNull(page, "Wiki page cannot be null.");

        if (addon == null) {
            ZentrixFun.logger()
                    .warning("The item \"" + getId() + "\" is not registered yet. Add wiki pages only after registration.");
            return;
        }
        if (addon.getWikiURL() != null) {
            wikiURL = Optional.of(MessageFormat.format(addon.getWikiURL(), page));
        }
    }

    /**
     * This method returns the wiki page that has been assigned to this item.
     * It will return null, if no wiki page was found.
     *
     * @see ZentrixFunItem#addWikiPage(String)
     *
     * @return This item's wiki page
     */
    public @Nonnull Optional<String> getWikipage() {
        return wikiURL;
    }

    /**
     * This method will return this Item's Name (The name that is displayed when
     * hovering over this {@link ItemStack} in an {@link Inventory}).
     *
     * @return This item's name in {@link ItemStack} form
     */
    public final @Nonnull String getItemName() {
        if (itemStackTemplate instanceof ZentrixFunItemStack) {
            Optional<String> name = ((ZentrixFunItemStack) itemStackTemplate)
                    .getItemMetaSnapshot()
                    .getDisplayName();

            if (name.isPresent()) {
                return name.get();
            }
        }

        return ItemUtils.getItemName(itemStackTemplate);
    }

    /**
     * This method returns a Set of item handlers associated with this Item.
     *
     * @return The Set of item handlers
     */
    public @Nonnull Collection<ItemHandler> getHandlers() {
        return itemHandlers.values();
    }

    /**
     * This method calls every {@link ItemHandler} of the given {@link Class}
     * and performs the action as specified via the {@link Consumer}.
     *
     * @param c
     *            The {@link Class} of the {@link ItemHandler} to call.
     * @param callable
     *            A {@link Consumer} that is called for any found {@link ItemHandler}.
     * @param <T>
     *            The type of {@link ItemHandler} to call.
     *
     * @return Whether or not an {@link ItemHandler} was found.
     */
    @ParametersAreNonnullByDefault
    public <T extends ItemHandler> boolean callItemHandler(Class<T> c, Consumer<T> callable) {
        Optional<ItemHandler> handler = itemHandlers.get(c);

        if (handler.isPresent()) {
            try {
                callable.accept(c.cast(handler.get()));
            } catch (Exception | LinkageError x) {
                error("Could not pass \"" + c.getSimpleName() + "\" for " + toString(), x);
            }

            return true;
        }

        return false;
    }

    /**
     * This returns whether or not we are scheduling a ticking task for this block.
     *
     * @return Whether this {@link ZentrixFunItem} is a ticking block
     */
    public boolean isTicking() {
        return ticking;
    }

    @Override
    public String toString() {
        if (addon == null) {
            return getClass().getSimpleName() + " - '" + id + "'";
        } else {
            return getClass().getSimpleName()
                    + " - '"
                    + id
                    + "' ("
                    + addon.getName()
                    + " v"
                    + addon.getPluginVersion()
                    + ')';
        }
    }

    @Override
    public @Nonnull Collection<ItemStack> getDrops() {
        return List.of(itemStackTemplate.clone());
    }

    @Override
    public @Nonnull Collection<ItemStack> getDrops(Player p) {
        return getDrops();
    }

    /**
     * This will send an info message to the console and signal that this message came
     * from this {@link ZentrixFunItem}, the message will be sent using the {@link Logger}
     * of the {@link ZentrixFunAddon} which registered this {@link ZentrixFunItem}.
     *
     * @param message
     *            The message to send
     */
    @ParametersAreNonnullByDefault
    public void info(String message) {
        Validate.notNull(addon, "Cannot log a message for an unregistered item!");

        String msg = toString() + ": " + message;
        addon.getLogger().log(Level.INFO, msg);
    }

    /**
     * This will send a warning to the console and signal that this warning came from
     * this {@link ZentrixFunItem}, the warning will be sent using the {@link Logger}
     * of the {@link ZentrixFunAddon} which registered this {@link ZentrixFunItem}.
     *
     * @param message
     *            The message to send
     */
    @ParametersAreNonnullByDefault
    public void warn(String message) {
        Validate.notNull(addon, "Cannot send a warning for an unregistered item!");

        String msg = toString() + ": " + message;
        addon.getLogger().log(Level.WARNING, msg);

        if (addon.getBugTrackerURL() != null) {
            // We can prompt the server operator to report it to the addon's bug tracker
            addon.getLogger().log(Level.WARNING, "You can report this warning here: {0}", addon.getBugTrackerURL());
        }
    }

    /**
     * This will throw a {@link Throwable} to the console and signal that
     * this was caused by this {@link ZentrixFunItem}.
     *
     * @param message
     *            The message to display alongside this Stacktrace
     * @param throwable
     *            The {@link Throwable} to throw as a stacktrace.
     */
    @ParametersAreNonnullByDefault
    public void error(String message, Throwable throwable) {
        Validate.notNull(addon, "Cannot send an error for an unregistered item!");
        addon.getLogger().log(Level.SEVERE, "Item \"{0}\" from {1} v{2} has caused an Error!", new Object[] {
            id, addon.getName(), addon.getPluginVersion()
        });

        if (addon.getBugTrackerURL() != null) {
            // We can prompt the server operator to report it to the addon's bug tracker
            addon.getLogger().log(Level.SEVERE, "You can report it here: {0}", addon.getBugTrackerURL());
        }

        addon.getLogger().log(Level.SEVERE, message, throwable);

        // We definitely want to re-throw them during Unit Tests
        if (throwable instanceof RuntimeException e && ZentrixFun.getMinecraftVersion() == MinecraftVersion.UNIT_TEST) {
            throw e;
        }
    }

    /**
     * This method informs the given {@link Player} that this {@link ZentrixFunItem}
     * will be removed soon.
     *
     * @param player
     *            The {@link Player} to inform.
     */
    @ParametersAreNonnullByDefault
    public void sendDeprecationWarning(Player player) {
        Validate.notNull(player, "The Player must not be null.");
        ZentrixFun.getLocalization().sendMessage(player, "messages.deprecated-item");
    }

    /**
     * This method checks if the given {@link Player} is able to use this {@link ZentrixFunItem}.
     * A {@link Player} can use it if the following conditions apply:
     *
     * <ul>
     * <li>The {@link ZentrixFunItem} is not disabled
     * <li>The {@link ZentrixFunItem} was not disabled for that {@link Player}'s {@link World}.
     * <li>The {@link Player} has the required {@link Permission} (if present)
     * <li>The {@link Player} has unlocked the required {@link Research} (if present)
     * </ul>
     *
     * If any of these conditions evaluate to <code>false</code>, then an optional message will be
     * sent to the {@link Player}.
     *
     * @param p
     *            The {@link Player} to check
     * @param sendMessage
     *            Whether to send that {@link Player} a message response.
     *
     * @return Whether this {@link Player} is able to use this {@link ZentrixFunItem}.
     */
    public boolean canUse(@Nonnull Player p, boolean sendMessage) {
        Validate.notNull(p, "The Player cannot be null!");

        if (getState() == ItemState.VANILLA_FALLBACK) {
            // Vanilla items (which fell back) can always be used.
            return true;
        } else if (isDisabled()) {
            // The Item has been disabled in the config
            if (sendMessage) {
                ZentrixFun.getLocalization()
                        .sendMessage(
                                p,
                                "messages.disabled-item",
                                true,
                                msg -> msg.replace("%item_name%", ChatColor.stripColor(getItemName())));
            }

            return false;
        } else if (!ZentrixFun.getWorldSettingsService().isEnabled(p.getWorld(), this)) {
            // The Item was disabled in the current World
            if (sendMessage) {
                ZentrixFun.getLocalization()
                        .sendMessage(
                                p,
                                "messages.disabled-in-world",
                                true,
                                msg -> msg.replace("%item_name%", ChatColor.stripColor(getItemName())));
            }

            return false;
        } else if (!ZentrixFun.getPermissionsService().hasPermission(p, this)) {
            // The Player does not have the required permission node
            if (sendMessage) {
                ZentrixFun.getLocalization().sendMessage(p, "messages.no-permission", true);
            }

            return false;
        } else if (hasResearch()) {
            Optional<PlayerProfile> profile = PlayerProfile.find(p);

            if (!profile.isPresent()) {
                /*
                 * We will return false since we cannot know the answer yet.
                 * But we will schedule the Profile for loading and not send
                 * any message.
                 */
                PlayerProfile.request(p);
                return false;
            } else if (!profile.get().hasUnlocked(getResearch())) {
                /*
                 * The Profile is loaded but Player has not unlocked the
                 * required Research to use this ZentrixFunItem.
                 */
                if (sendMessage && !(this instanceof VanillaItem)) {
                    ZentrixFun.getLocalization()
                            .sendMessage(p, "messages.not-researched", true, s -> s.replace("%item%", getItemName()));
                }

                return false;
            } else {
                /*
                 * The PlayerProfile is loaded and the Player has unlocked
                 * the required Research.
                 */
                return true;
            }
        } else {
            // All checks have passed, the Player can use this item.
            return true;
        }
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj instanceof ZentrixFunItem item) {
            return item.getId().equals(this.getId());
        } else {
            return false;
        }
    }

    @Override
    public final int hashCode() {
        return getId().hashCode();
    }

    /**
     * Retrieve a {@link ZentrixFunItem} by its id.
     *
     * @param id
     *            The id of the {@link ZentrixFunItem}
     * @return The {@link ZentrixFunItem} associated with that id. Null if non-existent
     */
    public static @Nullable ZentrixFunItem getById(@Nonnull String id) {
        return ZentrixFun.getRegistry().getZentrixFunItemIds().get(id);
    }

    /**
     * Retrieve a {@link Optional} {@link ZentrixFunItem} by its id.
     *
     * @param id
     *            The id of the {@link ZentrixFunItem}
     * @return The {@link Optional} {@link ZentrixFunItem} associated with that id. Empty if non-existent
     */
    public static @Nonnull Optional<ZentrixFunItem> getOptionalById(@Nonnull String id) {
        return Optional.ofNullable(getById(id));
    }

    public static @Nullable ZentrixFunItem getByItem(@Nullable ZentrixFunItemStack zentrixfunItemStack) {
        if (zentrixfunItemStack == null) {
            return null;
        }

        var delegate = zentrixfunItemStack.item();
        if (delegate.getType() == Material.AIR) {
            return null;
        }

        return getById(zentrixfunItemStack.getItemId());
    }

    /**
     * Retrieve a {@link ZentrixFunItem} from an {@link ItemStack}.
     *
     * @param item
     *            The {@link ItemStack} to check
     * @return The {@link ZentrixFunItem} associated with this {@link ItemStack} if present, otherwise null
     */
    public static @Nullable ZentrixFunItem getByItem(@Nullable ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            return null;
        }

        Optional<String> itemID = ZentrixFun.getItemDataService().getItemData(item);

        return itemID.map(ZentrixFunItem::getById).orElse(null);
    }

    /**
     * Retrieve a {@link Optional} {@link ZentrixFunItem} from an {@link ItemStack}.
     *
     * @param item
     *            The {@link ItemStack} to check
     * @return The {@link Optional} {@link ZentrixFunItem} associated with this {@link ItemStack} if present, otherwise empty
     */
    public static @Nonnull Optional<ZentrixFunItem> getOptionalByItem(@Nullable ItemStack item) {
        return Optional.ofNullable(getByItem(item));
    }

    /**
     * Should load the {@link ZentrixFunBlockData} by default.
     * If return false, only the item with {@link BlockTicker} will be loaded with {@link ChunkLoadEvent}.
     *
     * @return true if the data should be loaded by default, false otherwise
     */
    public boolean loadDataByDefault() {
        return ticking;
    }
}
