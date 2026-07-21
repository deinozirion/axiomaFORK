/*    */ package com.moulberry.axiom.mask;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.config.FunctionDictionaryIfc;
/*    */ import com.ezylang.axiom.evalex.functions.FunctionIfc;
/*    */ 
/*    */ public class DummyFunctionDictionary
/*    */   implements FunctionDictionaryIfc
/*    */ {
/*    */   public void addFunction(String functionName, FunctionIfc function) {
/* 10 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasFunction(String functionName) {
/* 15 */     return super.hasFunction(functionName);
/*    */   }
/*    */ 
/*    */   
/*    */   public FunctionIfc getFunction(String functionName) {
/* 20 */     return new DummyFunction(functionName);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\DummyFunctionDictionary.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */