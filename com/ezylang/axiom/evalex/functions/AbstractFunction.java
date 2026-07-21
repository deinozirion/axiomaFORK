/*    */ package com.ezylang.axiom.evalex.functions;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.parser.Token;
/*    */ import java.math.BigDecimal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ public abstract class AbstractFunction
/*    */   implements FunctionIfc
/*    */ {
/* 31 */   private final List<FunctionParameterDefinition> functionParameterDefinitions = new ArrayList<>();
/*    */ 
/*    */ 
/*    */   
/*    */   private final boolean hasVarArgs;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected AbstractFunction() {
/* 41 */     FunctionParameter[] parameterAnnotations = getClass().<FunctionParameter>getAnnotationsByType(FunctionParameter.class);
/*    */     
/* 43 */     boolean varArgParameterFound = false;
/*    */     
/* 45 */     for (FunctionParameter parameter : parameterAnnotations) {
/* 46 */       if (varArgParameterFound) {
/* 47 */         throw new IllegalArgumentException("Only last parameter may be defined as variable argument");
/*    */       }
/*    */       
/* 50 */       if (parameter.isVarArg()) {
/* 51 */         varArgParameterFound = true;
/*    */       }
/* 53 */       this.functionParameterDefinitions.add(
/* 54 */           FunctionParameterDefinition.builder()
/* 55 */           .name(parameter.name())
/* 56 */           .isVarArg(parameter.isVarArg())
/* 57 */           .isLazy(parameter.isLazy())
/* 58 */           .nonZero(parameter.nonZero())
/* 59 */           .nonNegative(parameter.nonNegative())
/* 60 */           .build());
/*    */     } 
/*    */     
/* 63 */     this.hasVarArgs = varArgParameterFound;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void validatePreEvaluation(Token token, EvaluationValue... parameterValues) throws EvaluationException {
/* 70 */     for (int i = 0; i < parameterValues.length; i++) {
/* 71 */       FunctionParameterDefinition definition = getParameterDefinitionForParameter(i);
/* 72 */       if (definition.isNonZero() && parameterValues[i].getNumberValue().equals(BigDecimal.ZERO)) {
/* 73 */         throw new EvaluationException(token, "Parameter must not be zero");
/*    */       }
/* 75 */       if (definition.isNonNegative() && parameterValues[i].getNumberValue().signum() < 0) {
/* 76 */         throw new EvaluationException(token, "Parameter must not be negative");
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public List<FunctionParameterDefinition> getFunctionParameterDefinitions() {
/* 83 */     return this.functionParameterDefinitions;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hasVarArgs() {
/* 88 */     return this.hasVarArgs;
/*    */   }
/*    */ 
/*    */   
/*    */   private FunctionParameterDefinition getParameterDefinitionForParameter(int index) {
/* 93 */     if (this.hasVarArgs && index >= this.functionParameterDefinitions.size()) {
/* 94 */       index = this.functionParameterDefinitions.size() - 1;
/*    */     }
/*    */     
/* 97 */     return this.functionParameterDefinitions.get(index);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\AbstractFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */