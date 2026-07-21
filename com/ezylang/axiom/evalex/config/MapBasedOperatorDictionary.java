/*    */ package com.ezylang.axiom.evalex.config;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.operators.OperatorIfc;
/*    */ import java.util.Arrays;
/*    */ import java.util.Map;
/*    */ import java.util.TreeMap;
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
/*    */ public class MapBasedOperatorDictionary
/*    */   implements OperatorDictionaryIfc
/*    */ {
/* 30 */   final Map<String, OperatorIfc> prefixOperators = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
/*    */   
/* 32 */   final Map<String, OperatorIfc> postfixOperators = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
/*    */   
/* 34 */   final Map<String, OperatorIfc> infixOperators = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static OperatorDictionaryIfc ofOperators(Map.Entry<String, OperatorIfc>... operators) {
/* 45 */     OperatorDictionaryIfc dictionary = new MapBasedOperatorDictionary();
/* 46 */     Arrays.<Map.Entry<String, OperatorIfc>>stream(operators).forEach(entry -> dictionary.addOperator((String)entry.getKey(), (OperatorIfc)entry.getValue()));
/* 47 */     return dictionary;
/*    */   }
/*    */ 
/*    */   
/*    */   public void addOperator(String operatorString, OperatorIfc operator) {
/* 52 */     if (operator.isPrefix()) {
/* 53 */       this.prefixOperators.put(operatorString, operator);
/* 54 */     } else if (operator.isPostfix()) {
/* 55 */       this.postfixOperators.put(operatorString, operator);
/*    */     } else {
/* 57 */       this.infixOperators.put(operatorString, operator);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public OperatorIfc getPrefixOperator(String operatorString) {
/* 63 */     return this.prefixOperators.get(operatorString);
/*    */   }
/*    */ 
/*    */   
/*    */   public OperatorIfc getPostfixOperator(String operatorString) {
/* 68 */     return this.postfixOperators.get(operatorString);
/*    */   }
/*    */ 
/*    */   
/*    */   public OperatorIfc getInfixOperator(String operatorString) {
/* 73 */     return this.infixOperators.get(operatorString);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\config\MapBasedOperatorDictionary.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */