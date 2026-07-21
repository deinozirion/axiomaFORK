/*    */ package org.antlr.axiom.v4.runtime.atn;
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
/*    */ public final class RuleTransition
/*    */   extends Transition
/*    */ {
/*    */   public final int ruleIndex;
/*    */   public final int precedence;
/*    */   public ATNState followState;
/*    */   
/*    */   @Deprecated
/*    */   public RuleTransition(RuleStartState ruleStart, int ruleIndex, ATNState followState) {
/* 28 */     this(ruleStart, ruleIndex, 0, followState);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RuleTransition(RuleStartState ruleStart, int ruleIndex, int precedence, ATNState followState) {
/* 36 */     super(ruleStart);
/* 37 */     this.ruleIndex = ruleIndex;
/* 38 */     this.precedence = precedence;
/* 39 */     this.followState = followState;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSerializationType() {
/* 44 */     return 3;
/*    */   }
/*    */   
/*    */   public boolean isEpsilon() {
/* 48 */     return true;
/*    */   }
/*    */   
/*    */   public boolean matches(int symbol, int minVocabSymbol, int maxVocabSymbol) {
/* 52 */     return false;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\RuleTransition.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */