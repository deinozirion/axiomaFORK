/*    */ package com.ezylang.axiom.evalex.config;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.functions.FunctionIfc;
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
/*    */ public class MapBasedFunctionDictionary
/*    */   implements FunctionDictionaryIfc
/*    */ {
/* 30 */   private final Map<String, FunctionIfc> functions = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static FunctionDictionaryIfc ofFunctions(Map.Entry<String, FunctionIfc>... functions) {
/* 41 */     FunctionDictionaryIfc dictionary = new MapBasedFunctionDictionary();
/* 42 */     Arrays.<Map.Entry<String, FunctionIfc>>stream(functions).forEach(entry -> dictionary.addFunction((String)entry.getKey(), (FunctionIfc)entry.getValue()));
/* 43 */     return dictionary;
/*    */   }
/*    */ 
/*    */   
/*    */   public FunctionIfc getFunction(String functionName) {
/* 48 */     return this.functions.get(functionName);
/*    */   }
/*    */ 
/*    */   
/*    */   public void addFunction(String functionName, FunctionIfc function) {
/* 53 */     this.functions.put(functionName, function);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\config\MapBasedFunctionDictionary.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */