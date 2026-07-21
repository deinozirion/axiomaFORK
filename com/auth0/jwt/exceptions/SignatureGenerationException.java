/*    */ package com.auth0.jwt.exceptions;
/*    */ 
/*    */ import com.auth0.jwt.algorithms.Algorithm;
/*    */ 
/*    */ 
/*    */ public class SignatureGenerationException
/*    */   extends JWTCreationException
/*    */ {
/*    */   public SignatureGenerationException(Algorithm algorithm, Throwable cause) {
/* 10 */     super("The Token's Signature couldn't be generated when signing using the Algorithm: " + algorithm, cause);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\exceptions\SignatureGenerationException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */