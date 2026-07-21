/*    */ package org.luaj.vm2.lib.jse;
/*    */ 
/*    */ import java.lang.reflect.Array;
/*    */ import org.luaj.vm2.LuaUserdata;
/*    */ import org.luaj.vm2.LuaValue;
/*    */ import org.luaj.vm2.lib.OneArgFunction;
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
/*    */ final class LenFunction
/*    */   extends OneArgFunction
/*    */ {
/*    */   public LuaValue call(LuaValue u) {
/* 47 */     return (LuaValue)LuaValue.valueOf(Array.getLength(((LuaUserdata)u).m_instance));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\JavaArray$LenFunction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */