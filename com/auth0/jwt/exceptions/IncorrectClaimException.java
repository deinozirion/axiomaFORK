/*    */ package com.auth0.jwt.exceptions;
/*    */ 
/*    */ import com.auth0.jwt.interfaces.Claim;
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
/*    */ public class IncorrectClaimException
/*    */   extends InvalidClaimException
/*    */ {
/*    */   private final String claimName;
/*    */   private final Claim claimValue;
/*    */   
/*    */   public IncorrectClaimException(String message, String claimName, Claim claim) {
/* 22 */     super(message);
/* 23 */     this.claimName = claimName;
/* 24 */     this.claimValue = claim;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getClaimName() {
/* 33 */     return this.claimName;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Claim getClaimValue() {
/* 42 */     return this.claimValue;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\exceptions\IncorrectClaimException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */