/*    */ package com.ezylang.axiom.evalex.functions.basic;
/*    */ 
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
/*    */ @FunctionParameter(name = "base")
/*    */ public class FactFunction
/*    */   extends AbstractFunction
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) {
/* 32 */     int number = parameterValues[0].getNumberValue().intValue();
/* 33 */     BigDecimal factorial = BigDecimal.ONE;
/* 34 */     for (int i = 1; i <= number; i++)
/*    */     {
/* 36 */       factorial = factorial.multiply(new BigDecimal(i, expression
/* 37 */             .getConfiguration().getMathContext()), expression
/* 38 */           .getConfiguration().getMathContext());
/*    */     }
/* 40 */     return new EvaluationValue(factorial);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\basic\FactFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */