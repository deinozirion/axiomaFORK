/*    */ package org.antlr.axiom.v4.runtime.atn;
/*    */ 
/*    */ import org.antlr.axiom.v4.runtime.misc.IntervalSet;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class NotSetTransition
/*    */   extends SetTransition
/*    */ {
/*    */   public NotSetTransition(ATNState target, IntervalSet set) {
/* 13 */     super(target, set);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSerializationType() {
/* 18 */     return 8;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean matches(int symbol, int minVocabSymbol, int maxVocabSymbol) {
/* 23 */     return (symbol >= minVocabSymbol && symbol <= maxVocabSymbol && 
/*    */       
/* 25 */       !super.matches(symbol, minVocabSymbol, maxVocabSymbol));
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 30 */     return '~' + super.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\NotSetTransition.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */