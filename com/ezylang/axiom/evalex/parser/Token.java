/*    */ package com.ezylang.axiom.evalex.parser;
/*    */ 
/*    */ import com.ezylang.axiom.evalex.functions.FunctionIfc;
/*    */ import com.ezylang.axiom.evalex.operators.OperatorIfc;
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
/*    */ 
/*    */ public final class Token
/*    */ {
/*    */   private final int startPosition;
/*    */   private final String value;
/*    */   private final TokenType type;
/*    */   private final FunctionIfc functionDefinition;
/*    */   private final OperatorIfc operatorDefinition;
/*    */   
/*    */   @Generated
/*    */   public String toString() {
/* 32 */     return "Token(startPosition=" + getStartPosition() + ", value=" + getValue() + ", type=" + getType() + ")"; } @Generated
/* 33 */   public Token(int startPosition, String value, TokenType type, FunctionIfc functionDefinition, OperatorIfc operatorDefinition) { this.startPosition = startPosition; this.value = value; this.type = type; this.functionDefinition = functionDefinition; this.operatorDefinition = operatorDefinition; } @Generated
/* 34 */   public boolean equals(Object o) { if (o == this) return true;  if (!(o instanceof Token)) return false;  Token other = (Token)o; if (this.startPosition != other.startPosition) return false;  Object this$value = this.value, other$value = other.value; if ((this$value == null) ? (other$value != null) : !this$value.equals(other$value)) return false;  Object this$type = this.type, other$type = other.type; return !((this$type == null) ? (other$type != null) : !this$type.equals(other$type)); } @Generated public int hashCode() { int PRIME = 59; result = 1; result = result * 59 + this.startPosition; Object $value = this.value; result = result * 59 + (($value == null) ? 43 : $value.hashCode()); Object $type = this.type; return result * 59 + (($type == null) ? 43 : $type.hashCode()); }
/*    */ 
/*    */   
/*    */   public enum TokenType {
/* 38 */     BRACE_OPEN,
/* 39 */     BRACE_CLOSE,
/* 40 */     COMMA,
/* 41 */     STRING_LITERAL,
/* 42 */     NUMBER_LITERAL,
/* 43 */     VARIABLE_OR_CONSTANT,
/* 44 */     INFIX_OPERATOR,
/* 45 */     PREFIX_OPERATOR,
/* 46 */     POSTFIX_OPERATOR,
/* 47 */     FUNCTION,
/* 48 */     FUNCTION_PARAM_START,
/* 49 */     ARRAY_OPEN,
/* 50 */     ARRAY_CLOSE,
/* 51 */     ARRAY_INDEX,
/* 52 */     STRUCTURE_SEPARATOR;
/*    */   }
/*    */   @Generated
/* 55 */   public int getStartPosition() { return this.startPosition; }
/*    */   @Generated
/* 57 */   public String getValue() { return this.value; }
/*    */   @Generated
/* 59 */   public TokenType getType() { return this.type; }
/*    */   @Generated
/* 61 */   public FunctionIfc getFunctionDefinition() { return this.functionDefinition; } @Generated
/*    */   public OperatorIfc getOperatorDefinition() {
/* 63 */     return this.operatorDefinition;
/*    */   }
/*    */   public Token(int startPosition, String value, TokenType type) {
/* 66 */     this(startPosition, value, type, null, null);
/*    */   }
/*    */   
/*    */   public Token(int startPosition, String value, TokenType type, FunctionIfc functionDefinition) {
/* 70 */     this(startPosition, value, type, functionDefinition, null);
/*    */   }
/*    */   
/*    */   public Token(int startPosition, String value, TokenType type, OperatorIfc operatorDefinition) {
/* 74 */     this(startPosition, value, type, null, operatorDefinition);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\parser\Token.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */