package com.moulberry.axiom.hooks;

import java.util.concurrent.CompletableFuture;

public interface ThreadedLevelLightEngineExt {
  void axiom$checkSectionBlocks(int paramInt1, int paramInt2, int paramInt3, short[] paramArrayOfshort);
  
  CompletableFuture<?> axiom$waitForPendingTasks(int paramInt1, int paramInt2);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\hooks\ThreadedLevelLightEngineExt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */