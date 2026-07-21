/*     */ package org.luaj.vm2.lib.jse;
/*     */ 
/*     */ import java.lang.reflect.Array;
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
/*     */ final class ArrayCoercion
/*     */   implements CoerceLuaToJava.Coercion
/*     */ {
/*     */   final Class componentType;
/*     */   final CoerceLuaToJava.Coercion componentCoercion;
/*     */   
/*     */   public ArrayCoercion(Class componentType) {
/* 262 */     this.componentType = componentType;
/* 263 */     this.componentCoercion = CoerceLuaToJava.getCoercion(componentType);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 268 */     return "ArrayCoercion(" + this.componentType.getName() + ")";
/*     */   }
/*     */ 
/*     */   
/*     */   public int score(LuaValue value) {
/* 273 */     switch (value.type()) {
/*     */       case 5:
/* 275 */         return (value.length() == 0) ? 0 : this.componentCoercion.score(value.get(1));
/*     */       case 7:
/* 277 */         return CoerceLuaToJava.inheritanceLevels(this.componentType, value.touserdata().getClass().getComponentType());
/*     */       case 0:
/* 279 */         return CoerceLuaToJava.SCORE_NULL_VALUE;
/*     */     } 
/* 281 */     return CoerceLuaToJava.SCORE_UNCOERCIBLE;
/*     */   }
/*     */   public Object coerce(LuaValue value) {
/*     */     int n;
/*     */     Object a;
/*     */     int i;
/* 287 */     switch (value.type()) {
/*     */       case 5:
/* 289 */         n = value.length();
/* 290 */         a = Array.newInstance(this.componentType, n);
/* 291 */         for (i = 0; i < n; i++)
/* 292 */           Array.set(a, i, this.componentCoercion.coerce(value.get(i + 1))); 
/* 293 */         return a;
/*     */       
/*     */       case 7:
/* 296 */         return value.touserdata();
/*     */       case 0:
/* 298 */         return null;
/*     */     } 
/* 300 */     return null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\CoerceLuaToJava$ArrayCoercion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */