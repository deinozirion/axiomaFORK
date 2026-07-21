/*    */ package com.ezylang.axiom.evalex.data;
/*    */ 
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
/*    */ public class MapBasedDataAccessor
/*    */   implements DataAccessorIfc
/*    */ {
/* 27 */   private final Map<String, EvaluationValue> variables = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
/*    */ 
/*    */ 
/*    */   
/*    */   public EvaluationValue getData(String variable) {
/* 32 */     return this.variables.get(variable);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setData(String variable, EvaluationValue value) {
/* 37 */     this.variables.put(variable, value);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\data\MapBasedDataAccessor.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */