/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ 
/*    */ 
/*    */ final class ConfigNodePath
/*    */   extends AbstractConfigNode
/*    */ {
/*    */   private final Path path;
/*    */   final ArrayList<Token> tokens;
/*    */   
/*    */   ConfigNodePath(Path path, Collection<Token> tokens) {
/* 15 */     this.path = path;
/* 16 */     this.tokens = new ArrayList<>(tokens);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Collection<Token> tokens() {
/* 21 */     return this.tokens;
/*    */   }
/*    */   
/*    */   protected Path value() {
/* 25 */     return this.path;
/*    */   }
/*    */   
/*    */   protected ConfigNodePath subPath(int toRemove) {
/* 29 */     int periodCount = 0;
/* 30 */     ArrayList<Token> tokensCopy = new ArrayList<>(this.tokens);
/* 31 */     for (int i = 0; i < tokensCopy.size(); i++) {
/* 32 */       if (Tokens.isUnquotedText(tokensCopy.get(i)) && ((Token)tokensCopy
/* 33 */         .get(i)).tokenText().equals(".")) {
/* 34 */         periodCount++;
/*    */       }
/* 36 */       if (periodCount == toRemove) {
/* 37 */         return new ConfigNodePath(this.path.subPath(toRemove), tokensCopy.subList(i + 1, tokensCopy.size()));
/*    */       }
/*    */     } 
/* 40 */     throw new ConfigException.BugOrBroken("Tried to remove too many elements from a Path node");
/*    */   }
/*    */   
/*    */   protected ConfigNodePath first() {
/* 44 */     ArrayList<Token> tokensCopy = new ArrayList<>(this.tokens);
/* 45 */     for (int i = 0; i < tokensCopy.size(); i++) {
/* 46 */       if (Tokens.isUnquotedText(tokensCopy.get(i)) && ((Token)tokensCopy
/* 47 */         .get(i)).tokenText().equals("."))
/* 48 */         return new ConfigNodePath(this.path.subPath(0, 1), tokensCopy.subList(0, i)); 
/*    */     } 
/* 50 */     return this;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodePath.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */