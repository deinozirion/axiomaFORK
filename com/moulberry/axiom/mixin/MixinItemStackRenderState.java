package com.moulberry.axiom.mixin;

import com.moulberry.axiom.Dummy;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({Dummy.class})
public class MixinItemStackRenderState {
  @Mixin({Dummy.class})
  private static class MixinLayerRenderState {}
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinItemStackRenderState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */