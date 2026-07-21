/*    */ package com.ezylang.axiom.evalex.operators.arithmetic;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.config.ExpressionConfiguration;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.operators.AbstractOperator;
/*    */ import com.ezylang.axiom.evalex.operators.InfixOperator;
/*    */ import com.ezylang.axiom.evalex.parser.Token;
/*    */ import java.math.BigDecimal;
/*    */ import java.math.MathContext;
/*    */ import java.math.RoundingMode;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @InfixOperator(precedence = 40, leftAssociative = false)
/*    */ public class InfixPowerOfOperator
/*    */   extends AbstractOperator
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token operatorToken, EvaluationValue... operands) throws EvaluationException {
/* 44 */     EvaluationValue leftOperand = operands[0];
/* 45 */     EvaluationValue rightOperand = operands[1];
/*    */     
/* 47 */     if (leftOperand.isNumberValue() && rightOperand.isNumberValue()) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 53 */       MathContext mathContext = expression.getConfiguration().getMathContext();
/* 54 */       BigDecimal v1 = leftOperand.getNumberValue();
/* 55 */       BigDecimal v2 = rightOperand.getNumberValue();
/*    */       
/* 57 */       int signOf2 = v2.signum();
/* 58 */       double dn1 = v1.doubleValue();
/* 59 */       v2 = v2.multiply(new BigDecimal(signOf2));
/* 60 */       BigDecimal remainderOf2 = v2.remainder(BigDecimal.ONE);
/* 61 */       BigDecimal n2IntPart = v2.subtract(remainderOf2);
/* 62 */       BigDecimal intPow = v1.pow(n2IntPart.intValueExact(), mathContext);
/* 63 */       BigDecimal doublePow = BigDecimal.valueOf(Math.pow(dn1, remainderOf2.doubleValue()));
/*    */       
/* 65 */       BigDecimal result = intPow.multiply(doublePow, mathContext);
/* 66 */       if (signOf2 == -1) {
/* 67 */         result = BigDecimal.ONE.divide(result, mathContext.getPrecision(), RoundingMode.HALF_UP);
/*    */       }
/* 69 */       return new EvaluationValue(result);
/*    */     } 
/* 71 */     throw EvaluationException.ofUnsupportedDataTypeInOperation(operatorToken);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getPrecedence(ExpressionConfiguration configuration) {
/* 77 */     return configuration.getPowerOfPrecedence();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\arithmetic\InfixPowerOfOperator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */