/*    */ package org.luaj.vm2.lib.jse;
/*    */ 
/*    */ import org.luaj.vm2.LuaValue;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class BoolCoercion
/*    */   implements CoerceJavaToLua.Coercion
/*    */ {
/*    */   public LuaValue coerce(Object javaValue) {
/* 74 */     Boolean b = (Boolean)javaValue;
/* 75 */     return b.booleanValue() ? (LuaValue)LuaValue.TRUE : (LuaValue)LuaValue.FALSE;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\CoerceJavaToLua$BoolCoercion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */