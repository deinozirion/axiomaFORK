/*    */ package com.auth0.jwt.impl;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class ClaimsHolder
/*    */ {
/*    */   private Map<String, Object> claims;
/*    */   
/*    */   protected ClaimsHolder(Map<String, Object> claims) {
/* 13 */     this.claims = (claims == null) ? new HashMap<>() : claims;
/*    */   }
/*    */   
/*    */   Map<String, Object> getClaims() {
/* 17 */     return this.claims;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\ClaimsHolder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */