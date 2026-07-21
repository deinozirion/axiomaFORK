/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import java.util.Collections;
/*    */ 
/*    */ class ConfigNodeSingleToken
/*    */   extends AbstractConfigNode
/*    */ {
/*    */   final Token token;
/*    */   
/*    */   ConfigNodeSingleToken(Token t) {
/* 12 */     this.token = t;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Collection<Token> tokens() {
/* 17 */     return Collections.singletonList(this.token);
/*    */   }
/*    */   protected Token token() {
/* 20 */     return this.token;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeSingleToken.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */