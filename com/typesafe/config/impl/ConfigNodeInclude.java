/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ 
/*    */ final class ConfigNodeInclude extends AbstractConfigNode {
/*    */   private final ArrayList<AbstractConfigNode> children;
/*    */   private final ConfigIncludeKind kind;
/*    */   private final boolean isRequired;
/*    */   
/*    */   ConfigNodeInclude(Collection<AbstractConfigNode> children, ConfigIncludeKind kind, boolean isRequired) {
/* 12 */     this.children = new ArrayList<>(children);
/* 13 */     this.kind = kind;
/* 14 */     this.isRequired = isRequired;
/*    */   }
/*    */   
/*    */   public final Collection<AbstractConfigNode> children() {
/* 18 */     return this.children;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Collection<Token> tokens() {
/* 23 */     ArrayList<Token> tokens = new ArrayList<>();
/* 24 */     for (AbstractConfigNode child : this.children) {
/* 25 */       tokens.addAll(child.tokens());
/*    */     }
/* 27 */     return tokens;
/*    */   }
/*    */   
/*    */   protected ConfigIncludeKind kind() {
/* 31 */     return this.kind;
/*    */   }
/*    */   
/*    */   protected boolean isRequired() {
/* 35 */     return this.isRequired;
/*    */   }
/*    */   
/*    */   protected String name() {
/* 39 */     for (AbstractConfigNode n : this.children) {
/* 40 */       if (n instanceof ConfigNodeSimpleValue) {
/* 41 */         return (String)Tokens.getValue(((ConfigNodeSimpleValue)n).token()).unwrapped();
/*    */       }
/*    */     } 
/* 44 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeInclude.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */