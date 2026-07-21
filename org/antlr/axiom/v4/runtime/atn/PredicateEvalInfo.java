/*    */ package org.antlr.axiom.v4.runtime.atn;
/*    */ 
/*    */ import org.antlr.axiom.v4.runtime.TokenStream;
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
/*    */ public class PredicateEvalInfo
/*    */   extends DecisionEventInfo
/*    */ {
/*    */   public final SemanticContext semctx;
/*    */   public final int predictedAlt;
/*    */   public final boolean evalResult;
/*    */   
/*    */   public PredicateEvalInfo(int decision, TokenStream input, int startIndex, int stopIndex, SemanticContext semctx, boolean evalResult, int predictedAlt, boolean fullCtx) {
/* 68 */     super(decision, new ATNConfigSet(), input, startIndex, stopIndex, fullCtx);
/* 69 */     this.semctx = semctx;
/* 70 */     this.evalResult = evalResult;
/* 71 */     this.predictedAlt = predictedAlt;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\PredicateEvalInfo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */