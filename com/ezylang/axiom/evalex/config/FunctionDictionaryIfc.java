/*    */ package com.ezylang.axiom.evalex.config;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.functions.FunctionIfc;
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
/*    */ public interface FunctionDictionaryIfc
/*    */ {
/*    */   void addFunction(String paramString, FunctionIfc paramFunctionIfc);
/*    */   
/*    */   default boolean hasFunction(String functionName) {
/* 42 */     return (getFunction(functionName) != null);
/*    */   }
/*    */   
/*    */   FunctionIfc getFunction(String paramString);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\config\FunctionDictionaryIfc.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */