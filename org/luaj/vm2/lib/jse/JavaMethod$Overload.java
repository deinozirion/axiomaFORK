/*     */ package org.luaj.vm2.lib.jse;
/*     */ 
/*     */ import org.luaj.vm2.LuaFunction;
/*     */ import org.luaj.vm2.LuaValue;
/*     */ import org.luaj.vm2.Varargs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   extends LuaFunction
/*     */ {
/*     */   final JavaMethod[] methods;
/*     */   
/*     */   Overload(JavaMethod[] methods) {
/* 123 */     this.methods = methods;
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaValue call() {
/* 128 */     return error("method cannot be called without instance");
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaValue call(LuaValue arg) {
/* 133 */     return invokeBestMethod(arg.checkuserdata(), (Varargs)LuaValue.NONE);
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaValue call(LuaValue arg1, LuaValue arg2) {
/* 138 */     return invokeBestMethod(arg1.checkuserdata(), (Varargs)arg2);
/*     */   }
/*     */ 
/*     */   
/*     */   public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
/* 143 */     return invokeBestMethod(arg1.checkuserdata(), LuaValue.varargsOf(arg2, (Varargs)arg3));
/*     */   }
/*     */ 
/*     */   
/*     */   public Varargs invoke(Varargs args) {
/* 148 */     return (Varargs)invokeBestMethod(args.checkuserdata(1), args.subargs(2));
/*     */   }
/*     */   
/*     */   private LuaValue invokeBestMethod(Object instance, Varargs args) {
/* 152 */     JavaMethod best = null;
/* 153 */     int score = CoerceLuaToJava.SCORE_UNCOERCIBLE;
/* 154 */     for (JavaMethod method : this.methods) {
/* 155 */       int s = method.score(args);
/* 156 */       if (s < score) {
/* 157 */         score = s;
/* 158 */         best = method;
/* 159 */         if (score == 0) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 165 */     if (best == null) {
/* 166 */       LuaValue.error("no coercible public method");
/*     */     }
/*     */     
/* 169 */     return best.invokeMethod(instance, args);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\luaj\vm2\lib\jse\JavaMethod$Overload.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */