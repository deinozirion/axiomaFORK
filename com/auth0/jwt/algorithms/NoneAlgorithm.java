/*    */ package com.auth0.jwt.algorithms;
/*    */ 
/*    */ import com.auth0.jwt.exceptions.SignatureGenerationException;
/*    */ import com.auth0.jwt.exceptions.SignatureVerificationException;
/*    */ import com.auth0.jwt.interfaces.DecodedJWT;
/*    */ import java.util.Base64;
/*    */ 
/*    */ class NoneAlgorithm
/*    */   extends Algorithm {
/*    */   NoneAlgorithm() {
/* 11 */     super("none", "none");
/*    */   }
/*    */ 
/*    */   
/*    */   public void verify(DecodedJWT jwt) throws SignatureVerificationException {
/*    */     try {
/* 17 */       byte[] signatureBytes = Base64.getUrlDecoder().decode(jwt.getSignature());
/*    */       
/* 19 */       if (signatureBytes.length > 0) {
/* 20 */         throw new SignatureVerificationException(this);
/*    */       }
/* 22 */     } catch (IllegalArgumentException e) {
/* 23 */       throw new SignatureVerificationException(this, e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public byte[] sign(byte[] headerBytes, byte[] payloadBytes) throws SignatureGenerationException {
/* 29 */     return new byte[0];
/*    */   }
/*    */ 
/*    */   
/*    */   public byte[] sign(byte[] contentBytes) throws SignatureGenerationException {
/* 34 */     return new byte[0];
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\algorithms\NoneAlgorithm.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */