/*    */ package com.ezylang.axiom.evalex.operators.arithmetic;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.operators.AbstractOperator;
/*    */ import com.ezylang.axiom.evalex.operators.PrefixOperator;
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
/*    */ @PrefixOperator(leftAssociative = false)
/*    */ public class PrefixPlusOperator
/*    */   extends AbstractOperator
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token operatorToken, EvaluationValue... operands) throws EvaluationException {
/* 33 */     EvaluationValue operator = operands[0];
/*    */     
/* 35 */     if (operator.isNumberValue()) {
/* 36 */       return new EvaluationValue(operator
/* 37 */           .getNumberValue().plus(expression.getConfiguration().getMathContext()));
/*    */     }
/* 39 */     throw EvaluationException.ofUnsupportedDataTypeInOperation(operatorToken);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\arithmetic\PrefixPlusOperator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */