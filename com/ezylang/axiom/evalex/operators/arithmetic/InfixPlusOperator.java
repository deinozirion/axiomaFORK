/*    */ package com.ezylang.axiom.evalex.operators.arithmetic;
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
/*    */ 
/*    */ 
/*    */ @InfixOperator(precedence = 20)
/*    */ public class InfixPlusOperator
/*    */   extends AbstractOperator
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token operatorToken, EvaluationValue... operands) {
/* 35 */     EvaluationValue leftOperand = operands[0];
/* 36 */     EvaluationValue rightOperand = operands[1];
/*    */     
/* 38 */     if (leftOperand.isNumberValue() && rightOperand.isNumberValue()) {
/* 39 */       return new EvaluationValue(leftOperand
/*    */           
/* 41 */           .getNumberValue()
/* 42 */           .add(rightOperand.getNumberValue(), expression.getConfiguration().getMathContext()));
/*    */     }
/* 44 */     return new EvaluationValue(leftOperand.getStringValue() + leftOperand.getStringValue());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\arithmetic\InfixPlusOperator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */