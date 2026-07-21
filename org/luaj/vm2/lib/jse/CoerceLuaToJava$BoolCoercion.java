/*     */ package org.luaj.vm2.lib.jse;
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
/*     */ final class BoolCoercion
/*     */   implements CoerceLuaToJava.Coercion
/*     */ {
/*     */   public String toString() {
/*  89 */     return "BoolCoercion()";
/*     */   }
/*     */ 
/*     */   
/*     */   public int score(LuaValue value) {
/*  94 */     switch (value.type()) {
/*     */       case 1:
/*  96 */         return 0;
/*     */     } 
/*  98 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object coerce(LuaValue value) {
/* 103 */     return value.toboolean() ? Boolean.TRUE : Boolean.FALSE;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\CoerceLuaToJava$BoolCoercion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */