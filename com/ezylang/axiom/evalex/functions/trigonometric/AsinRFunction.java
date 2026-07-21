/*    */ package com.ezylang.axiom.evalex.functions.trigonometric;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.functions.AbstractFunction;
/*    */ import com.ezylang.axiom.evalex.functions.FunctionParameter;
/*    */ import com.ezylang.axiom.evalex.parser.Token;
/*    */ import java.math.BigDecimal;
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
/*    */ @FunctionParameter(name = "value")
/*    */ public class AsinRFunction
/*    */   extends AbstractFunction
/*    */ {
/* 33 */   private static final BigDecimal MINUS_ONE = BigDecimal.valueOf(-1L);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) throws EvaluationException {
/* 40 */     BigDecimal parameterValue = parameterValues[0].getNumberValue();
/*    */     
/* 42 */     if (parameterValue.compareTo(BigDecimal.ONE) > 0) {
/* 43 */       throw new EvaluationException(functionToken, "Illegal asinr(x) for x > 1: x = " + parameterValue);
/*    */     }
/*    */     
/* 46 */     if (parameterValue.compareTo(MINUS_ONE) < 0) {
/* 47 */       throw new EvaluationException(functionToken, "Illegal asinr(x) for x < -1: x = " + parameterValue);
/*    */     }
/*    */     
/* 50 */     return expression.convertDoubleValue(
/* 51 */         Math.asin(parameterValues[0].getNumberValue().doubleValue()));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\trigonometric\AsinRFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */