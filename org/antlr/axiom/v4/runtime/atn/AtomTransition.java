/*    */ package org.antlr.axiom.v4.runtime.atn;
/*    */ 
/*    */ import org.antlr.axiom.v4.runtime.misc.IntervalSet;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class AtomTransition
/*    */   extends Transition
/*    */ {
/*    */   public final int label;
/*    */   
/*    */   public AtomTransition(ATNState target, int label) {
/* 17 */     super(target);
/* 18 */     this.label = label;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSerializationType() {
/* 23 */     return 5;
/*    */   }
/*    */ 
/*    */   
/*    */   public IntervalSet label() {
/* 28 */     return IntervalSet.of(this.label);
/*    */   }
/*    */   
/*    */   public boolean matches(int symbol, int minVocabSymbol, int maxVocabSymbol) {
/* 32 */     return (this.label == symbol);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 37 */     return String.valueOf(this.label);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\AtomTransition.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */