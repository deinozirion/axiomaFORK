/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ final class ConfigNodeField
/*    */   extends AbstractConfigNode
/*    */ {
/*    */   private final ArrayList<AbstractConfigNode> children;
/*    */   
/*    */   public ConfigNodeField(Collection<AbstractConfigNode> children) {
/* 16 */     this.children = new ArrayList<>(children);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Collection<Token> tokens() {
/* 21 */     ArrayList<Token> tokens = new ArrayList<>();
/* 22 */     for (AbstractConfigNode child : this.children) {
/* 23 */       tokens.addAll(child.tokens());
/*    */     }
/* 25 */     return tokens;
/*    */   }
/*    */   
/*    */   public ConfigNodeField replaceValue(AbstractConfigNodeValue newValue) {
/* 29 */     ArrayList<AbstractConfigNode> childrenCopy = new ArrayList<>(this.children);
/* 30 */     for (int i = 0; i < childrenCopy.size(); i++) {
/* 31 */       if (childrenCopy.get(i) instanceof AbstractConfigNodeValue) {
/* 32 */         childrenCopy.set(i, newValue);
/* 33 */         return new ConfigNodeField(childrenCopy);
/*    */       } 
/*    */     } 
/* 36 */     throw new ConfigException.BugOrBroken("Field node doesn't have a value");
/*    */   }
/*    */   
/*    */   public AbstractConfigNodeValue value() {
/* 40 */     for (int i = 0; i < this.children.size(); i++) {
/* 41 */       if (this.children.get(i) instanceof AbstractConfigNodeValue) {
/* 42 */         return (AbstractConfigNodeValue)this.children.get(i);
/*    */       }
/*    */     } 
/* 45 */     throw new ConfigException.BugOrBroken("Field node doesn't have a value");
/*    */   }
/*    */   
/*    */   public ConfigNodePath path() {
/* 49 */     for (int i = 0; i < this.children.size(); i++) {
/* 50 */       if (this.children.get(i) instanceof ConfigNodePath) {
/* 51 */         return (ConfigNodePath)this.children.get(i);
/*    */       }
/*    */     } 
/* 54 */     throw new ConfigException.BugOrBroken("Field node doesn't have a path");
/*    */   }
/*    */   
/*    */   protected Token separator() {
/* 58 */     for (AbstractConfigNode child : this.children) {
/* 59 */       if (child instanceof ConfigNodeSingleToken) {
/* 60 */         Token t = ((ConfigNodeSingleToken)child).token();
/* 61 */         if (t == Tokens.PLUS_EQUALS || t == Tokens.COLON || t == Tokens.EQUALS) {
/* 62 */           return t;
/*    */         }
/*    */       } 
/*    */     } 
/* 66 */     return null;
/*    */   }
/*    */   
/*    */   protected List<String> comments() {
/* 70 */     List<String> comments = new ArrayList<>();
/* 71 */     for (AbstractConfigNode child : this.children) {
/* 72 */       if (child instanceof ConfigNodeComment) {
/* 73 */         comments.add(((ConfigNodeComment)child).commentText());
/*    */       }
/*    */     } 
/* 76 */     return comments;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeField.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */