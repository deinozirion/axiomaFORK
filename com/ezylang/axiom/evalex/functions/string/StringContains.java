/*    */ package com.ezylang.axiom.evalex.functions.string;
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
/*    */ @FunctionParameters({@FunctionParameter(name = "string"), @FunctionParameter(name = "substring")})
/*    */ public class StringContains
/*    */   extends AbstractFunction
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) {
/* 31 */     String string = parameterValues[0].getStringValue();
/* 32 */     String substring = parameterValues[1].getStringValue();
/* 33 */     return new EvaluationValue(Boolean.valueOf(string.toUpperCase().contains(substring.toUpperCase())));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\string\StringContains.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */