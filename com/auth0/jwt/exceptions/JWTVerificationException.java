/*    */ package com.auth0.jwt.exceptions;
/*    */ 
/*    */ 
/*    */ public class JWTVerificationException
/*    */   extends RuntimeException
/*    */ {
/*    */   public JWTVerificationException(String message) {
/*  8 */     this(message, null);
/*    */   }
/*    */   
/*    */   public JWTVerificationException(String message, Throwable cause) {
/* 12 */     super(message, cause);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\exceptions\JWTVerificationException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */