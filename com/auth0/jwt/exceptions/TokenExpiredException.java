/*    */ package com.auth0.jwt.exceptions;
/*    */ 
/*    */ import java.time.Instant;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TokenExpiredException
/*    */   extends JWTVerificationException
/*    */ {
/*    */   private static final long serialVersionUID = -7076928975713577708L;
/*    */   private final Instant expiredOn;
/*    */   
/*    */   public TokenExpiredException(String message, Instant expiredOn) {
/* 15 */     super(message);
/* 16 */     this.expiredOn = expiredOn;
/*    */   }
/*    */   
/*    */   public Instant getExpiredOn() {
/* 20 */     return this.expiredOn;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\exceptions\TokenExpiredException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */