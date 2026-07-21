/*    */ package org.antlr.axiom.v4.runtime.atn;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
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
/*    */ public class PredictionContextCache
/*    */ {
/* 17 */   protected final Map<PredictionContext, PredictionContext> cache = new HashMap<>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PredictionContext add(PredictionContext ctx) {
/* 25 */     if (ctx == PredictionContext.EMPTY) return PredictionContext.EMPTY; 
/* 26 */     PredictionContext existing = this.cache.get(ctx);
/* 27 */     if (existing != null)
/*    */     {
/* 29 */       return existing;
/*    */     }
/* 31 */     this.cache.put(ctx, ctx);
/* 32 */     return ctx;
/*    */   }
/*    */   
/*    */   public PredictionContext get(PredictionContext ctx) {
/* 36 */     return this.cache.get(ctx);
/*    */   }
/*    */   
/*    */   public int size() {
/* 40 */     return this.cache.size();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\PredictionContextCache.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */