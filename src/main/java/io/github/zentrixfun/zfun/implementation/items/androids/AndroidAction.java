package io.github.zentrixfun.zfun.implementation.items.androids;

import io.github.zentrixfun.zfun.internal.norain.api.menu.UniversalMenu;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

@FunctionalInterface
interface AndroidAction {

    void perform(ProgrammableAndroid android, Block b, UniversalMenu inventory, BlockFace face);
}
