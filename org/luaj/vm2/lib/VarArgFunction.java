/*    */ package org.luaj.vm2.lib;
/*    */ 
/*    */ import org.luaj.vm2.LuaValue;
/*    */ import org.luaj.vm2.Varargs;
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
/*    */ public abstract class VarArgFunction
/*    */   extends LibFunction
/*    */ {
/*    */   public LuaValue call() {
/* 58 */     return invoke((Varargs)NONE).arg1();
/*    */   }
/*    */ 
/*    */   
/*    */   public LuaValue call(LuaValue arg) {
/* 63 */     return invoke((Varargs)arg).arg1();
/*    */   }
/*    */ 
/*    */   
/*    */   public LuaValue call(LuaValue arg1, LuaValue arg2) {
/* 68 */     return invoke(varargsOf(arg1, (Varargs)arg2)).arg1();
/*    */   }
/*    */ 
/*    */   
/*    */   public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
/* 73 */     return invoke(varargsOf(arg1, arg2, (Varargs)arg3)).arg1();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Varargs invoke(Varargs args) {
/* 85 */     return onInvoke(args).eval();
/*    */   }
/*    */ 
/*    */   
/*    */   public Varargs onInvoke(Varargs args) {
/* 90 */     return invoke(args);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\VarArgFunction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */