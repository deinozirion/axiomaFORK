package org.luaj.vm2;

interface Slot {
  int keyindex(int paramInt);
  
  LuaTable.StrongSlot first();
  
  LuaTable.StrongSlot find(LuaValue paramLuaValue);
  
  boolean keyeq(LuaValue paramLuaValue);
  
  Slot rest();
  
  int arraykey(int paramInt);
  
  Slot set(LuaTable.StrongSlot paramStrongSlot, LuaValue paramLuaValue);
  
  Slot add(Slot paramSlot);
  
  Slot remove(LuaTable.StrongSlot paramStrongSlot);
  
  Slot relink(Slot paramSlot);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\LuaTable$Slot.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */