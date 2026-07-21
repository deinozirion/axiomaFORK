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
/*    */ @FunctionParameter(name = "value", isVarArg = true)
/*    */ public class SumFunction
/*    */   extends AbstractFunction
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) {
/* 31 */     BigDecimal sum = BigDecimal.ZERO;
/* 32 */     for (EvaluationValue parameter : parameterValues) {
/* 33 */       sum = sum.add(parameter.getNumberValue(), expression.getConfiguration().getMathContext());
/*    */     }
/* 35 */     return new EvaluationValue(sum);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\basic\SumFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */