package io.github.zentrixfun.zfun.internal.xzavier.storage.controller;

import io.github.zentrixfun.zfun.internal.norain.api.menu.UniversalMenu;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.attributes.UniversalDataTrait;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.bukkit.inventory.ItemStack;

@Slf4j
@Getter
public class ZentrixFunUniversalData extends AZentrixFunDataContainer {
    @Setter
    private volatile UniversalMenu menu;

    private final Set<UniversalDataTrait> traits = new HashSet<>();

    @ParametersAreNonnullByDefault
    ZentrixFunUniversalData(UUID uuid, String sfId) {
        super(uuid.toString(), sfId);
    }

    @ParametersAreNonnullByDefault
    ZentrixFunUniversalData(UUID uuid, String sfId, Set<UniversalDataTrait> traits) {
        super(uuid.toString(), sfId);
        this.traits.addAll(traits);
    }

    @ParametersAreNonnullByDefault
    @SneakyThrows
    public void setData(String key, String val) {
        checkData();

        if (isPendingRemove()) {
            throw new IllegalStateException("Block data that is about to be deleted cannot be modified.");
        }

        if (UniversalDataTrait.isReservedKey(key)) {
            throw new IllegalAccessException("The current protected block data key-value pairs cannot be modified.");
        }

        setCacheInternal(key, val, true);
        ZentrixFun.getDatabaseManager().getBlockDataController().scheduleDelayedUniversalDataUpdate(this, key);
    }

    @ParametersAreNonnullByDefault
    protected void setTraitData(UniversalDataTrait trait, String val) {
        checkData();

        if (!trait.getReservedKey().isEmpty()) {
            setCacheInternal(trait.getReservedKey(), val, true);

            ZentrixFun.getDatabaseManager()
                    .getBlockDataController()
                    .scheduleDelayedUniversalDataUpdate(this, trait.getReservedKey());
        }
    }

    @ParametersAreNonnullByDefault
    public void removeData(String key) {
        if (removeCacheInternal(key) != null || !isDataLoaded()) {
            ZentrixFun.getDatabaseManager().getBlockDataController().scheduleDelayedUniversalDataUpdate(this, key);
        }
    }

    @Nullable public ItemStack[] getMenuContents() {
        if (menu == null) {
            return null;
        }
        var re = new ItemStack[54];
        var presetSlots = menu.getPreset().getPresetSlots();
        var inv = menu.toInventory().getContents();
        for (var i = 0; i < inv.length; i++) {
            if (presetSlots.contains(i)) {
                continue;
            }
            re[i] = inv[i];
        }

        return re;
    }

    public UUID getUUID() {
        return UUID.fromString(getKey());
    }

    public void addTrait(UniversalDataTrait... trait) {
        traits.addAll(List.of(trait));
    }

    public boolean hasTrait(UniversalDataTrait trait) {
        return traits.contains(trait);
    }

    @Override
    public String toString() {
        return "ZentrixFunUniversalData [uuid= " + getUUID() + ", sfId=" + getSfId() + ", isPendingRemove="
                + isPendingRemove() + "]";
    }
}
