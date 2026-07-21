/*    */ package com.ezylang.axiom.evalex.operators.arithmetic;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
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
/*    */ @InfixOperator(precedence = 30)
/*    */ public class InfixMultiplicationOperator
/*    */   extends AbstractOperator
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token operatorToken, EvaluationValue... operands) throws EvaluationException {
/* 35 */     EvaluationValue leftOperand = operands[0];
/* 36 */     EvaluationValue rightOperand = operands[1];
/*    */     
/* 38 */     if (leftOperand.isNumberValue() && rightOperand.isNumberValue()) {
/* 39 */       return new EvaluationValue(leftOperand
/*    */           
/* 41 */           .getNumberValue()
/* 42 */           .multiply(rightOperand
/* 43 */             .getNumberValue(), expression.getConfiguration().getMathContext()));
/*    */     }
/* 45 */     throw EvaluationException.ofUnsupportedDataTypeInOperation(operatorToken);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\arithmetic\InfixMultiplicationOperator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */