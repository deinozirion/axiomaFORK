package com.moulberry.axiom.hooks;

import net.minecraft.class_1799;
import net.minecraft.class_2586;
import net.minecraft.class_276;
import net.minecraft.class_5455;

public interface MinecraftExt {
  void axiom$setRightClickDelay(int paramInt);
  
  int axiom$getRightClickDelay();
  
  void axiom$addCustomNbtData(class_1799 paramclass_1799, class_2586 paramclass_2586, class_5455 paramclass_5455);
  
  void axiom$pushMainRenderTarget(class_276 paramclass_276);
  
  void axiom$popMainRenderTarget();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\hooks\MinecraftExt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */