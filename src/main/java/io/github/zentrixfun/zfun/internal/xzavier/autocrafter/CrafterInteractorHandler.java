package io.github.zentrixfun.zfun.internal.xzavier.autocrafter;

import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenu;

/**
 *
 * This interface define how to get the implementation of {@link CrafterInteractable} from {@link BlockMenu}.
 *
 * @author Xzavier0722
 *
 */
public interface CrafterInteractorHandler {

    CrafterInteractable getInteractor(BlockMenu menu);
}
