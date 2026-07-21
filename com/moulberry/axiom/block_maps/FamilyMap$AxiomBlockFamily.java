package com.moulberry.axiom.block_maps;

import net.minecraft.class_2248;
import org.jetbrains.annotations.Nullable;

public interface AxiomBlockFamily {
  class_2248 getBaseBlock();
  
  @Nullable
  class_2248 getVariant(FamilyMap.AxiomBlockVariant paramAxiomBlockVariant);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\FamilyMap$AxiomBlockFamily.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */