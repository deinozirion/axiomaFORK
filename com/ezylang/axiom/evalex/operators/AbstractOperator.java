/*    */ package com.ezylang.axiom.evalex.operators;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.config.ExpressionConfiguration;
/*    */ import lombok.Generated;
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
/*    */ public abstract class AbstractOperator
/*    */   implements OperatorIfc
/*    */ {
/*    */   private final int precedence;
/*    */   private final boolean leftAssociative;
/*    */   OperatorIfc.OperatorType type;
/*    */   
/*    */   @Generated
/*    */   public int getPrecedence() {
/* 29 */     return this.precedence;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected AbstractOperator() {
/* 40 */     InfixOperator infixAnnotation = getClass().<InfixOperator>getAnnotation(InfixOperator.class);
/* 41 */     PrefixOperator prefixAnnotation = getClass().<PrefixOperator>getAnnotation(PrefixOperator.class);
/* 42 */     PostfixOperator postfixAnnotation = getClass().<PostfixOperator>getAnnotation(PostfixOperator.class);
/* 43 */     if (infixAnnotation != null) {
/* 44 */       this.type = OperatorIfc.OperatorType.INFIX_OPERATOR;
/* 45 */       this.precedence = infixAnnotation.precedence();
/* 46 */       this.leftAssociative = infixAnnotation.leftAssociative();
/* 47 */     } else if (prefixAnnotation != null) {
/* 48 */       this.type = OperatorIfc.OperatorType.PREFIX_OPERATOR;
/* 49 */       this.precedence = prefixAnnotation.precedence();
/* 50 */       this.leftAssociative = prefixAnnotation.leftAssociative();
/* 51 */     } else if (postfixAnnotation != null) {
/* 52 */       this.type = OperatorIfc.OperatorType.POSTFIX_OPERATOR;
/* 53 */       this.precedence = postfixAnnotation.precedence();
/* 54 */       this.leftAssociative = postfixAnnotation.leftAssociative();
/*    */     } else {
/* 56 */       throw new OperatorAnnotationNotFoundException(getClass().getName());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getPrecedence(ExpressionConfiguration configuration) {
/* 62 */     return getPrecedence();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isLeftAssociative() {
/* 67 */     return this.leftAssociative;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isPrefix() {
/* 72 */     return (this.type == OperatorIfc.OperatorType.PREFIX_OPERATOR);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isPostfix() {
/* 77 */     return (this.type == OperatorIfc.OperatorType.POSTFIX_OPERATOR);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isInfix() {
/* 82 */     return (this.type == OperatorIfc.OperatorType.INFIX_OPERATOR);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\operators\AbstractOperator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */