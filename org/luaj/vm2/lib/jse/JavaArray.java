/*    */ package org.luaj.vm2.lib.jse;
/*    */ 
/*    */ import java.lang.reflect.Array;
/*    */ import org.luaj.vm2.LuaTable;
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
/*    */ class JavaArray
/*    */   extends LuaUserdata
/*    */ {
/*    */   private static final class LenFunction
/*    */     extends OneArgFunction
/*    */   {
/*    */     public LuaValue call(LuaValue u) {
/* 47 */       return (LuaValue)LuaValue.valueOf(Array.getLength(((LuaUserdata)u).m_instance));
/*    */     }
/*    */   }
/*    */   
/* 51 */   static final LuaValue LENGTH = (LuaValue)valueOf("length");
/*    */ 
/*    */ 
/*    */   
/* 55 */   static final LuaTable array_metatable = new LuaTable(); static {
/* 56 */     array_metatable.rawset((LuaValue)LuaValue.LEN, (LuaValue)new LenFunction());
/*    */   }
/*    */   
/*    */   JavaArray(Object instance) {
/* 60 */     super(instance);
/* 61 */     setmetatable((LuaValue)array_metatable);
/*    */   }
/*    */ 
/*    */   
/*    */   public LuaValue get(LuaValue key) {
/* 66 */     if (key.equals(LENGTH))
/* 67 */       return (LuaValue)valueOf(Array.getLength(this.m_instance)); 
/* 68 */     if (key.isint()) {
/* 69 */       int i = key.toint() - 1;
/* 70 */       return (i >= 0 && i < Array.getLength(this.m_instance)) ? 
/* 71 */         CoerceJavaToLua.coerce(Array.get(this.m_instance, key.toint() - 1)) : 
/* 72 */         NIL;
/*    */     } 
/* 74 */     return super.get(key);
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(LuaValue key, LuaValue value) {
/* 79 */     if (key.isint())
/* 80 */     { int i = key.toint() - 1;
/* 81 */       if (i >= 0 && i < Array.getLength(this.m_instance)) {
/* 82 */         Array.set(this.m_instance, i, CoerceLuaToJava.coerce(value, this.m_instance.getClass().getComponentType()));
/* 83 */       } else if (this.m_metatable == null || !settable((LuaValue)this, key, value)) {
/* 84 */         error("array index out of bounds");
/*    */       }  }
/* 86 */     else { super.set(key, value); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\JavaArray.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */