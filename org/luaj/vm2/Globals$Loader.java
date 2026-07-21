package org.luaj.vm2;

import java.io.IOException;

public interface Loader {
  LuaFunction load(Prototype paramPrototype, String paramString, LuaValue paramLuaValue) throws IOException;
}


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\Globals$Loader.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */