/*    */ package com.ezylang.axiom.evalex.config;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.operators.OperatorIfc;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface OperatorDictionaryIfc
/*    */ {
/*    */   void addOperator(String paramString, OperatorIfc paramOperatorIfc);
/*    */   
/*    */   default boolean hasPrefixOperator(String operatorString) {
/* 42 */     return (getPrefixOperator(operatorString) != null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default boolean hasPostfixOperator(String operatorString) {
/* 52 */     return (getPostfixOperator(operatorString) != null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default boolean hasInfixOperator(String operatorString) {
/* 62 */     return (getInfixOperator(operatorString) != null);
/*    */   }
/*    */   
/*    */   OperatorIfc getPrefixOperator(String paramString);
/*    */   
/*    */   OperatorIfc getPostfixOperator(String paramString);
/*    */   
/*    */   OperatorIfc getInfixOperator(String paramString);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\config\OperatorDictionaryIfc.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */