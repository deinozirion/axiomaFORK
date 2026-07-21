/*     */ package org.luaj.vm2.lib.jse;
/*     */ 
/*     */ import org.luaj.vm2.LuaValue;
/*     */ import org.luaj.vm2.Varargs;
/*     */ import org.luaj.vm2.lib.VarArgFunction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class Overload
/*     */   extends VarArgFunction
/*     */ {
/*     */   final JavaConstructor[] constructors;
/*     */   
/*     */   public Overload(JavaConstructor[] c) {
/*  94 */     this.constructors = c;
/*     */   }
/*     */ 
/*     */   
/*     */   public Varargs invoke(Varargs args) {
/*  99 */     JavaConstructor best = null;
/* 100 */     int score = CoerceLuaToJava.SCORE_UNCOERCIBLE;
/* 101 */     for (JavaConstructor constructor : this.constructors) {
/* 102 */       int s = constructor.score(args);
/* 103 */       if (s < score) {
/* 104 */         score = s;
/* 105 */         best = constructor;
/* 106 */         if (score == 0) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 112 */     if (best == null) {
/* 113 */       LuaValue.error("no coercible public method");
/*     */     }
/*     */     
/* 116 */     return best.invoke(args);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\JavaConstructor$Overload.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */