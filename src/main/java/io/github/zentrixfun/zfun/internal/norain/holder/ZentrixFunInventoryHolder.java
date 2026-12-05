package io.github.zentrixfun.zfun.internal.norain.holder;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

@Getter
public class ZentrixFunInventoryHolder implements InventoryHolder {
    @Setter
    protected Inventory inventory;
}
