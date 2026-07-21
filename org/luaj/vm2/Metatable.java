package org.luaj.vm2;

interface Metatable {
  boolean useWeakKeys();
  
  boolean useWeakValues();
  
  LuaValue toLuaValue();
  
  LuaTable.Slot entry(LuaValue paramLuaValue1, LuaValue paramLuaValue2);
  
  LuaValue wrap(LuaValue paramLuaValue);
  
  LuaValue arrayget(LuaValue[] paramArrayOfLuaValue, int paramInt);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\Metatable.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */