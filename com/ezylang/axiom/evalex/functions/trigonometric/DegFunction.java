/*    */ package com.ezylang.axiom.evalex.functions.trigonometric;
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
/*    */ 
/*    */ 
/*    */ @FunctionParameter(name = "radians")
/*    */ public class DegFunction
/*    */   extends AbstractFunction
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) {
/* 33 */     double rad = Math.toDegrees(parameterValues[0].getNumberValue().doubleValue());
/*    */     
/* 35 */     return expression.convertDoubleValue(rad);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\trigonometric\DegFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */