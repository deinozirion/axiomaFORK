/*    */ package com.ezylang.axiom.evalex.operators.booleans;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.operators.AbstractOperator;
/*    */ import com.ezylang.axiom.evalex.operators.InfixOperator;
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
/*    */ @InfixOperator(precedence = 4)
/*    */ public class InfixAndOperator
/*    */   extends AbstractOperator
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token operatorToken, EvaluationValue... operands) {
/* 33 */     return new EvaluationValue(Boolean.valueOf((operands[0].getBooleanValue().booleanValue() && operands[1].getBooleanValue().booleanValue())));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\booleans\InfixAndOperator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */