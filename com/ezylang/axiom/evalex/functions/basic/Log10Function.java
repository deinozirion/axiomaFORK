/*    */ package com.ezylang.axiom.evalex.functions.basic;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.functions.AbstractFunction;
/*    */ import com.ezylang.axiom.evalex.functions.FunctionParameter;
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
/*    */ 
/*    */ 
/*    */ @FunctionParameter(name = "value", nonZero = true, nonNegative = true)
/*    */ public class Log10Function
/*    */   extends AbstractFunction
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) {
/* 31 */     double d = parameterValues[0].getNumberValue().doubleValue();
/*    */     
/* 33 */     return expression.convertDoubleValue(Math.log10(d));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\basic\Log10Function.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */