/*    */ package com.ezylang.axiom.evalex.functions.basic;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.functions.AbstractFunction;
/*    */ import com.ezylang.axiom.evalex.functions.FunctionParameter;
/*    */ import com.ezylang.axiom.evalex.parser.Token;
/*    */ import java.math.BigDecimal;
/*    */ import java.math.BigInteger;
/*    */ import java.math.MathContext;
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
/*    */ @FunctionParameter(name = "value", nonNegative = true)
/*    */ public class SqrtFunction
/*    */   extends AbstractFunction
/*    */ {
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) {
/*    */     BigInteger test;
/* 39 */     BigDecimal x = parameterValues[0].getNumberValue();
/* 40 */     MathContext mathContext = expression.getConfiguration().getMathContext();
/*    */     
/* 42 */     if (x.compareTo(BigDecimal.ZERO) == 0) {
/* 43 */       return new EvaluationValue(BigDecimal.ZERO);
/*    */     }
/* 45 */     BigInteger n = x.movePointRight(mathContext.getPrecision() << 1).toBigInteger();
/*    */     
/* 47 */     int bits = n.bitLength() + 1 >> 1;
/* 48 */     BigInteger ix = n.shiftRight(bits);
/*    */ 
/*    */     
/*    */     do {
/* 52 */       BigInteger ixPrev = ix;
/* 53 */       ix = ix.add(n.divide(ix)).shiftRight(1);
/*    */       
/* 55 */       Thread.yield();
/* 56 */       test = ix.subtract(ixPrev).abs();
/* 57 */     } while (test.compareTo(BigInteger.ZERO) != 0 && test.compareTo(BigInteger.ONE) != 0);
/*    */     
/* 59 */     return new EvaluationValue(new BigDecimal(ix, mathContext.getPrecision()));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\basic\SqrtFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */