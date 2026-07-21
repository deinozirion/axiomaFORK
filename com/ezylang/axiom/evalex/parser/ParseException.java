/*    */ package com.ezylang.axiom.evalex.parser;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.BaseException;
/*    */ import lombok.Generated;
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
/*    */ public class ParseException
/*    */   extends BaseException
/*    */ {
/*    */   @Generated
/*    */   public String toString() {
/* 22 */     return "ParseException(super=" + super.toString() + ")";
/*    */   }
/*    */   
/*    */   public ParseException(int startPosition, int endPosition, String tokenString, String message) {
/* 26 */     super(startPosition, endPosition, tokenString, message);
/*    */   }
/*    */   
/*    */   public ParseException(String expression, String message) {
/* 30 */     super(1, expression.length(), expression, message);
/*    */   }
/*    */   
/*    */   public ParseException(Token token, String message) {
/* 34 */     super(token
/* 35 */         .getStartPosition(), token
/* 36 */         .getStartPosition() + token.getValue().length() - 1, token
/* 37 */         .getValue(), message);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\parser\ParseException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */