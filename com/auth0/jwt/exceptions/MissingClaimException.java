/*    */ package com.auth0.jwt.exceptions;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MissingClaimException
/*    */   extends InvalidClaimException
/*    */ {
/*    */   private final String claimName;
/*    */   
/*    */   public MissingClaimException(String claimName) {
/* 11 */     super(String.format("The Claim '%s' is not present in the JWT.", new Object[] { claimName }));
/* 12 */     this.claimName = claimName;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getClaimName() {
/* 21 */     return this.claimName;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\exceptions\MissingClaimException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */