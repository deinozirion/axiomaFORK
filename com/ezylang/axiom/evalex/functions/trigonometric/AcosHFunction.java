/*    */ package com.ezylang.axiom.evalex.functions.trigonometric;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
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
/*    */ 
/*    */ 
/*    */ @FunctionParameter(name = "value")
/*    */ public class AcosHFunction
/*    */   extends AbstractFunction
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) throws EvaluationException {
/* 34 */     double value = parameterValues[0].getNumberValue().doubleValue();
/* 35 */     if (Double.compare(value, 1.0D) < 0) {
/* 36 */       throw new EvaluationException(functionToken, "Value must be greater or equal to one");
/*    */     }
/* 38 */     return expression.convertDoubleValue(Math.log(value + Math.sqrt(Math.pow(value, 2.0D) - 1.0D)));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\trigonometric\AcosHFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */