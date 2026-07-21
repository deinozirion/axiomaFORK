/*    */ package com.ezylang.axiom.evalex.parser;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ import java.util.stream.Collectors;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ASTNode
/*    */ {
/*    */   private final List<ASTNode> parameters;
/*    */   private final Token token;
/*    */   
/*    */   @Generated
/*    */   public boolean equals(Object o) {
/* 37 */     if (o == this) return true;  if (!(o instanceof ASTNode)) return false;  ASTNode other = (ASTNode)o; Object<ASTNode> this$parameters = (Object<ASTNode>)getParameters(), other$parameters = (Object<ASTNode>)other.getParameters(); if ((this$parameters == null) ? (other$parameters != null) : !this$parameters.equals(other$parameters)) return false;  Object this$token = getToken(), other$token = other.getToken(); return !((this$token == null) ? (other$token != null) : !this$token.equals(other$token)); } @Generated public int hashCode() { int PRIME = 59; result = 1; Object<ASTNode> $parameters = (Object<ASTNode>)getParameters(); result = result * 59 + (($parameters == null) ? 43 : $parameters.hashCode()); Object $token = getToken(); return result * 59 + (($token == null) ? 43 : $token.hashCode()); } @Generated public String toString() { return "ASTNode(parameters=" + getParameters() + ", token=" + getToken() + ")"; }
/*    */   
/*    */   @Generated
/*    */   public List<ASTNode> getParameters() {
/* 41 */     return this.parameters;
/*    */   } @Generated
/*    */   public Token getToken() {
/* 44 */     return this.token;
/*    */   }
/*    */   public ASTNode(Token token, ASTNode... parameters) {
/* 47 */     this.token = token;
/* 48 */     this.parameters = Arrays.asList(parameters);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toJSON() {
/* 57 */     if (this.parameters.isEmpty()) {
/* 58 */       return String.format("{\"type\":\"%s\",\"value\":\"%s\"}", new Object[] { this.token
/* 59 */             .getType(), this.token.getValue() });
/*    */     }
/*    */     
/* 62 */     String childrenJson = this.parameters.stream().map(ASTNode::toJSON).collect(Collectors.joining(","));
/* 63 */     return String.format("{\"type\":\"%s\",\"value\":\"%s\",\"children\":[%s]}", new Object[] { this.token
/*    */           
/* 65 */           .getType(), this.token.getValue(), childrenJson });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\ezylang\axiom\evalex\parser\ASTNode.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */