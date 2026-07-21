/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigException;
/*    */ import java.util.Collection;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ final class ConfigNodeSimpleValue
/*    */   extends AbstractConfigNodeValue
/*    */ {
/*    */   final Token token;
/*    */   
/*    */   ConfigNodeSimpleValue(Token value) {
/* 15 */     this.token = value;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Collection<Token> tokens() {
/* 20 */     return Collections.singletonList(this.token);
/*    */   }
/*    */   protected Token token() {
/* 23 */     return this.token;
/*    */   }
/*    */   protected AbstractConfigValue value() {
/* 26 */     if (Tokens.isValue(this.token))
/* 27 */       return Tokens.getValue(this.token); 
/* 28 */     if (Tokens.isUnquotedText(this.token))
/* 29 */       return new ConfigString.Unquoted(this.token.origin(), Tokens.getUnquotedText(this.token)); 
/* 30 */     if (Tokens.isSubstitution(this.token)) {
/* 31 */       List<Token> expression = Tokens.getSubstitutionPathExpression(this.token);
/* 32 */       Path path = PathParser.parsePathExpression(expression.iterator(), this.token.origin());
/* 33 */       boolean optional = Tokens.getSubstitutionOptional(this.token);
/*    */       
/* 35 */       return new ConfigReference(this.token.origin(), new SubstitutionExpression(path, optional));
/*    */     } 
/* 37 */     throw new ConfigException.BugOrBroken("ConfigNodeSimpleValue did not contain a valid value token");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeSimpleValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */