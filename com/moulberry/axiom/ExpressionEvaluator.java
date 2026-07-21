/*    */ package com.moulberry.axiom;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.BaseException;
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ 
/*    */ public class ExpressionEvaluator
/*    */ {
/*    */   public static double evaluateFallible(String input) {
/*    */     try {
/* 11 */       return Double.parseDouble(input);
/* 12 */     } catch (NumberFormatException ignored) {
/*    */ 
/*    */ 
/*    */       
/* 16 */       input = input.replace("^", "**").replace("−", "-").replace("×", "*").replace("÷", "/");
/*    */       
/* 18 */       Expression expression = new Expression(input);
/*    */       
/*    */       try {
/* 21 */         return expression.evaluate().getNumberValue().doubleValue();
/* 22 */       } catch (EvaluationException|com.ezylang.axiom.evalex.parser.ParseException e) {
/* 23 */         throw new RuntimeException(e);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public static double evaluate(String input) {
/*    */     try {
/* 30 */       return evaluateFallible(input);
/* 31 */     } catch (Exception e) {
/* 32 */       e.printStackTrace();
/*    */       
/* 34 */       return 0.0D;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\ExpressionEvaluator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */