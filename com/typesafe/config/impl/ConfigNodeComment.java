/*    */ package com.typesafe.config.impl;
/*    */ 
/*    */ import com.typesafe.config.ConfigException;
/*    */ 
/*    */ final class ConfigNodeComment
/*    */   extends ConfigNodeSingleToken {
/*    */   ConfigNodeComment(Token comment) {
/*  8 */     super(comment);
/*  9 */     if (!Tokens.isComment(this.token)) {
/* 10 */       throw new ConfigException.BugOrBroken("Tried to create a ConfigNodeComment from a non-comment token");
/*    */     }
/*    */   }
/*    */   
/*    */   protected String commentText() {
/* 15 */     return Tokens.getCommentText(this.token);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\ConfigNodeComment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */