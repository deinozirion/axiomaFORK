/*    */ package com.ezylang.axiom.evalex.operators.arithmetic;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.operators.AbstractOperator;
/*    */ import com.ezylang.axiom.evalex.operators.InfixOperator;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @InfixOperator(precedence = 30)
/*    */ public class InfixDivisionOperator
/*    */   extends AbstractOperator
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token operatorToken, EvaluationValue... operands) throws EvaluationException {
/* 36 */     EvaluationValue leftOperand = operands[0];
/* 37 */     EvaluationValue rightOperand = operands[1];
/*    */     
/* 39 */     if (leftOperand.isNumberValue() && rightOperand.isNumberValue()) {
/*    */       
/* 41 */       if (rightOperand.getNumberValue().equals(BigDecimal.ZERO)) {
/* 42 */         throw new EvaluationException(operatorToken, "Division by zero");
/*    */       }
/*    */       
/* 45 */       return new EvaluationValue(leftOperand
/*    */           
/* 47 */           .getNumberValue()
/* 48 */           .divide(rightOperand
/* 49 */             .getNumberValue(), expression.getConfiguration().getMathContext()));
/*    */     } 
/* 51 */     throw EvaluationException.ofUnsupportedDataTypeInOperation(operatorToken);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\arithmetic\InfixDivisionOperator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */