/*    */ package com.ezylang.axiom.evalex.functions;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.EvaluationException;
/*    */ import com.ezylang.axiom.evalex.Expression;
/*    */ import com.ezylang.axiom.evalex.data.EvaluationValue;
/*    */ import com.ezylang.axiom.evalex.parser.Token;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface FunctionIfc
/*    */ {
/*    */   List<FunctionParameterDefinition> getFunctionParameterDefinitions();
/*    */   
/*    */   EvaluationValue evaluate(Expression paramExpression, Token paramToken, EvaluationValue... paramVarArgs) throws EvaluationException;
/*    */   
/*    */   void validatePreEvaluation(Token paramToken, EvaluationValue... paramVarArgs) throws EvaluationException;
/*    */   
/*    */   boolean hasVarArgs();
/*    */   
/*    */   default boolean isParameterLazy(int parameterIndex) {
/* 77 */     if (parameterIndex >= getFunctionParameterDefinitions().size()) {
/* 78 */       parameterIndex = getFunctionParameterDefinitions().size() - 1;
/*    */     }
/* 80 */     return ((FunctionParameterDefinition)getFunctionParameterDefinitions().get(parameterIndex)).isLazy();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\functions\FunctionIfc.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */