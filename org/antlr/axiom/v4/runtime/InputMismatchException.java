/*    */ package org.antlr.axiom.v4.runtime;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InputMismatchException
/*    */   extends RecognitionException
/*    */ {
/*    */   public InputMismatchException(Parser recognizer) {
/* 13 */     super(recognizer, recognizer.getInputStream(), recognizer._ctx);
/* 14 */     setOffendingToken(recognizer.getCurrentToken());
/*    */   }
/*    */   
/*    */   public InputMismatchException(Parser recognizer, int state, ParserRuleContext ctx) {
/* 18 */     super(recognizer, recognizer.getInputStream(), ctx);
/* 19 */     setOffendingState(state);
/* 20 */     setOffendingToken(recognizer.getCurrentToken());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\antlr\axiom\v4\runtime\InputMismatchException.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */