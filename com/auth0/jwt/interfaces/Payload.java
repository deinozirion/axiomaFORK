/*    */ package com.auth0.jwt.interfaces;
/*    */ 
/*    */ import java.time.Instant;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import java.util.Map;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Payload
/*    */ {
/*    */   String getIssuer();
/*    */   
/*    */   String getSubject();
/*    */   
/*    */   List<String> getAudience();
/*    */   
/*    */   Date getExpiresAt();
/*    */   
/*    */   default Instant getExpiresAtAsInstant() {
/* 47 */     return (getExpiresAt() != null) ? getExpiresAt().toInstant() : null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   Date getNotBefore();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default Instant getNotBeforeAsInstant() {
/* 63 */     return (getNotBefore() != null) ? getNotBefore().toInstant() : null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   Date getIssuedAt();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default Instant getIssuedAtAsInstant() {
/* 79 */     return (getIssuedAt() != null) ? getIssuedAt().toInstant() : null;
/*    */   }
/*    */   
/*    */   String getId();
/*    */   
/*    */   Claim getClaim(String paramString);
/*    */   
/*    */   Map<String, Claim> getClaims();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\interfaces\Payload.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */