/*    */ package org.antlr.axiom.v4.runtime.atn;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WildcardTransition
/*    */   extends Transition
/*    */ {
/*    */   public WildcardTransition(ATNState target) {
/* 10 */     super(target);
/*    */   }
/*    */   
/*    */   public int getSerializationType() {
/* 14 */     return 9;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean matches(int symbol, int minVocabSymbol, int maxVocabSymbol) {
/* 19 */     return (symbol >= minVocabSymbol && symbol <= maxVocabSymbol);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 24 */     return ".";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\WildcardTransition.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */