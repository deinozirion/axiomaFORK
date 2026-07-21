/*    */ package com.moulberry.axiom.mask;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.functions.FunctionParameterDefinition;
/*    */ import com.ezylang.axiom.evalex.parser.Token;
/*    */ import java.util.List;
/*    */ 
/*    */ public final class DummyFunction extends Record implements FunctionIfc {
/*    */   private final String name;
/*    */   
/* 12 */   public DummyFunction(String name) { this.name = name; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/mask/DummyFunction;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #12	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 12 */     //   0	7	0	this	Lcom/moulberry/axiom/mask/DummyFunction; } public String name() { return this.name; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/mask/DummyFunction;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #12	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lcom/moulberry/axiom/mask/DummyFunction; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/mask/DummyFunction;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #12	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lcom/moulberry/axiom/mask/DummyFunction;
/*    */     //   0	8	1	o	Ljava/lang/Object; } public List<FunctionParameterDefinition> getFunctionParameterDefinitions() {
/* 15 */     return List.of();
/*    */   }
/*    */ 
/*    */   
/*    */   public EvaluationValue evaluate(Expression expression, Token functionToken, EvaluationValue... parameterValues) throws EvaluationException {
/* 20 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void validatePreEvaluation(Token token, EvaluationValue... parameterValues) {}
/*    */ 
/*    */   
/*    */   public boolean hasVarArgs() {
/* 29 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\DummyFunction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */