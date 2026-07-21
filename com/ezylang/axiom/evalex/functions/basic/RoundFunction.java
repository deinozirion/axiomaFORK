/*    */ package com.ezylang.axiom.evalex.functions.basic;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.functions.AbstractFunction;
/*    */ import com.ezylang.axiom.evalex.functions.FunctionParameter;
/*    */ import com.ezylang.axiom.evalex.functions.FunctionParameters;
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
/*    */ 
/*    */ @FunctionParameters({@FunctionParameter(name = "value"), @FunctionParameter(name = "scale")})
/*    */ public class RoundFunction
/*    */   extends AbstractFunction
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) {
/* 35 */     EvaluationValue value = parameterValues[0];
/* 36 */     EvaluationValue precision = parameterValues[1];
/*    */     
/* 38 */     return new EvaluationValue(value
/*    */         
/* 40 */         .getNumberValue()
/* 41 */         .setScale(precision
/* 42 */           .getNumberValue().intValue(), expression
/* 43 */           .getConfiguration().getMathContext().getRoundingMode()));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\basic\RoundFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */