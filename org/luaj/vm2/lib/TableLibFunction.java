/*   */ package org.luaj.vm2.lib;
/*   */ 
/*   */ import org.luaj.vm2.LuaValue;
/*   */ 
/*   */ class TableLibFunction
/*   */   extends LibFunction {
/*   */   public LuaValue call() {
/* 8 */     return argerror(1, "table expected, got no value");
/*   */   }
/*   */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\TableLibFunction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */