package com.moulberry.axiom.hooks;

import com.moulberry.axiom.world_properties.server.ServerWorldPropertiesRegistry;

public interface ServerLevelExt {
  ServerWorldPropertiesRegistry axiom$getWorldProperties();
  
  void axiom$markChunkDirty(int paramInt1, int paramInt2);
  
  short[] axiom$getPendingLightUpdates(int paramInt1, int paramInt2, int paramInt3);
  
  void axiom$relightChunkStarlight(int paramInt1, int paramInt2);
  
  void axiom$processTasks();
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\hooks\ServerLevelExt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */