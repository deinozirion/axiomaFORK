package org.luaj.vm2.lib.jse;

import org.luaj.vm2.LuaValue;

interface Coercion {
  int score(LuaValue paramLuaValue);
  
  Object coerce(LuaValue paramLuaValue);
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\CoerceLuaToJava$Coercion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */