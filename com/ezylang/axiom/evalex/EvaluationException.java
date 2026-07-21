/*    */ package com.ezylang.axiom.evalex;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.parser.Token;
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
/*    */ public class EvaluationException
/*    */   extends BaseException
/*    */ {
/*    */   public EvaluationException(Token token, String message) {
/* 24 */     super(token
/* 25 */         .getStartPosition(), token
/* 26 */         .getStartPosition() + token.getValue().length(), token
/* 27 */         .getValue(), message);
/*    */   }
/*    */ 
/*    */   
/*    */   public static EvaluationException ofUnsupportedDataTypeInOperation(Token token) {
/* 32 */     return new EvaluationException(token, "Unsupported data types in operation");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\EvaluationException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */