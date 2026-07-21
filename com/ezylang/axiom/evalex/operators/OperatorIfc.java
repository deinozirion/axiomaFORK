/*    */ package com.ezylang.axiom.evalex.operators;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.config.ExpressionConfiguration;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.parser.Token;
/*    */ 
/*    */ public interface OperatorIfc
/*    */ {
/*    */   public static final int OPERATOR_PRECEDENCE_OR = 2;
/*    */   public static final int OPERATOR_PRECEDENCE_AND = 4;
/*    */   public static final int OPERATOR_PRECEDENCE_EQUALITY = 7;
/*    */   public static final int OPERATOR_PRECEDENCE_COMPARISON = 10;
/*    */   public static final int OPERATOR_PRECEDENCE_ADDITIVE = 20;
/*    */   public static final int OPERATOR_PRECEDENCE_MULTIPLICATIVE = 30;
/*    */   public static final int OPERATOR_PRECEDENCE_POWER = 40;
/*    */   public static final int OPERATOR_PRECEDENCE_UNARY = 60;
/*    */   public static final int OPERATOR_PRECEDENCE_POWER_HIGHER = 80;
/*    */   
/*    */   int getPrecedence();
/*    */   
/*    */   boolean isLeftAssociative();
/*    */   
/*    */   boolean isPrefix();
/*    */   
/*    */   boolean isPostfix();
/*    */   
/*    */   boolean isInfix();
/*    */   
/*    */   int getPrecedence(ExpressionConfiguration paramExpressionConfiguration);
/*    */   
/*    */   EvaluationValue evaluate(Expression paramExpression, Token paramToken, EvaluationValue... paramVarArgs) throws EvaluationException;
/*    */   
/*    */   public enum OperatorType {
/* 36 */     PREFIX_OPERATOR,
/*    */     
/* 38 */     POSTFIX_OPERATOR,
/*    */     
/* 40 */     INFIX_OPERATOR;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\OperatorIfc.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */