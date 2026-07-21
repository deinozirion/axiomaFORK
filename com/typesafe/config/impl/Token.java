/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigException;
/*    */ import com.typesafe.config.ConfigOrigin;
/*    */ 
/*    */ 
/*    */ 
/*    */ class Token
/*    */ {
/*    */   private final TokenType tokenType;
/*    */   private final String debugString;
/*    */   private final ConfigOrigin origin;
/*    */   private final String tokenText;
/*    */   
/*    */   Token(TokenType tokenType, ConfigOrigin origin) {
/* 16 */     this(tokenType, origin, null);
/*    */   }
/*    */   
/*    */   Token(TokenType tokenType, ConfigOrigin origin, String tokenText) {
/* 20 */     this(tokenType, origin, tokenText, null);
/*    */   }
/*    */   
/*    */   Token(TokenType tokenType, ConfigOrigin origin, String tokenText, String debugString) {
/* 24 */     this.tokenType = tokenType;
/* 25 */     this.origin = origin;
/* 26 */     this.debugString = debugString;
/* 27 */     this.tokenText = tokenText;
/*    */   }
/*    */ 
/*    */   
/*    */   static Token newWithoutOrigin(TokenType tokenType, String debugString, String tokenText) {
/* 32 */     return new Token(tokenType, null, tokenText, debugString);
/*    */   }
/*    */   
/*    */   final TokenType tokenType() {
/* 36 */     return this.tokenType;
/*    */   }
/*    */   public String tokenText() {
/* 39 */     return this.tokenText;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final ConfigOrigin origin() {
/* 46 */     if (this.origin == null) {
/* 47 */       throw new ConfigException.BugOrBroken("tried to get origin from token that doesn't have one: " + this);
/*    */     }
/* 49 */     return this.origin;
/*    */   }
/*    */   
/*    */   final int lineNumber() {
/* 53 */     if (this.origin != null) {
/* 54 */       return this.origin.lineNumber();
/*    */     }
/* 56 */     return -1;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 61 */     if (this.debugString != null) {
/* 62 */       return this.debugString;
/*    */     }
/* 64 */     return this.tokenType.name();
/*    */   }
/*    */   
/*    */   protected boolean canEqual(Object other) {
/* 68 */     return other instanceof Token;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object other) {
/* 73 */     if (other instanceof Token)
/*    */     {
/* 75 */       return (canEqual(other) && this.tokenType == ((Token)other).tokenType);
/*    */     }
/*    */     
/* 78 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 85 */     return this.tokenType.hashCode();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\Token.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */