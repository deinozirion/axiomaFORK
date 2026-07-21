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
/*    */ public abstract class CodePointTransitions
/*    */ {
/*    */   public static Transition createWithCodePoint(ATNState target, int codePoint) {
/* 27 */     if (Character.isSupplementaryCodePoint(codePoint)) {
/* 28 */       return new SetTransition(target, IntervalSet.of(codePoint));
/*    */     }
/*    */     
/* 31 */     return new AtomTransition(target, codePoint);
/*    */   }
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
/*    */   public static Transition createWithCodePointRange(ATNState target, int codePointFrom, int codePointTo) {
/* 44 */     if (Character.isSupplementaryCodePoint(codePointFrom) || 
/* 45 */       Character.isSupplementaryCodePoint(codePointTo)) {
/* 46 */       return new SetTransition(target, IntervalSet.of(codePointFrom, codePointTo));
/*    */     }
/*    */     
/* 49 */     return new RangeTransition(target, codePointFrom, codePointTo);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\atn\CodePointTransitions.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */