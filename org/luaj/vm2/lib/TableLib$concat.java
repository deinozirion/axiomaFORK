/*     */ package org.luaj.vm2.lib;
/*     */ 
/*     */ import org.luaj.vm2.LuaValue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class concat
/*     */   extends TableLibFunction
/*     */ {
/*     */   public LuaValue call(LuaValue list) {
/*  99 */     return list.checktable().concat(EMPTYSTRING, 1, list.length());
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaValue call(LuaValue list, LuaValue sep) {
/* 104 */     return list.checktable().concat(sep.checkstring(), 1, list.length());
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaValue call(LuaValue list, LuaValue sep, LuaValue i) {
/* 109 */     return list.checktable().concat(sep.checkstring(), i.checkint(), list.length());
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaValue call(LuaValue list, LuaValue sep, LuaValue i, LuaValue j) {
/* 114 */     return list.checktable().concat(sep.checkstring(), i.checkint(), j.checkint());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\TableLib$concat.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */