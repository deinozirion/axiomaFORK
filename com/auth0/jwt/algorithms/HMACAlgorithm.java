/*    */ package com.auth0.jwt.algorithms;
/*    */ 
/*    */ import com.auth0.jwt.exceptions.SignatureGenerationException;
/*    */ import com.auth0.jwt.exceptions.SignatureVerificationException;
/*    */ import com.auth0.jwt.interfaces.DecodedJWT;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.security.GeneralSecurityException;
/*    */ import java.security.NoSuchAlgorithmException;
/*    */ import java.util.Arrays;
/*    */ import java.util.Base64;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class HMACAlgorithm
/*    */   extends Algorithm
/*    */ {
/*    */   private final CryptoHelper crypto;
/*    */   private final byte[] secret;
/*    */   
/*    */   HMACAlgorithm(CryptoHelper crypto, String id, String algorithm, byte[] secretBytes) throws IllegalArgumentException {
/* 26 */     super(id, algorithm);
/* 27 */     if (secretBytes == null) {
/* 28 */       throw new IllegalArgumentException("The Secret cannot be null");
/*    */     }
/* 30 */     this.secret = Arrays.copyOf(secretBytes, secretBytes.length);
/* 31 */     this.crypto = crypto;
/*    */   }
/*    */   
/*    */   HMACAlgorithm(String id, String algorithm, byte[] secretBytes) throws IllegalArgumentException {
/* 35 */     this(new CryptoHelper(), id, algorithm, secretBytes);
/*    */   }
/*    */   
/*    */   HMACAlgorithm(String id, String algorithm, String secret) throws IllegalArgumentException {
/* 39 */     this(new CryptoHelper(), id, algorithm, getSecretBytes(secret));
/*    */   }
/*    */ 
/*    */   
/*    */   static byte[] getSecretBytes(String secret) throws IllegalArgumentException {
/* 44 */     if (secret == null) {
/* 45 */       throw new IllegalArgumentException("The Secret cannot be null");
/*    */     }
/* 47 */     return secret.getBytes(StandardCharsets.UTF_8);
/*    */   }
/*    */ 
/*    */   
/*    */   public void verify(DecodedJWT jwt) throws SignatureVerificationException {
/*    */     try {
/* 53 */       byte[] signatureBytes = Base64.getUrlDecoder().decode(jwt.getSignature());
/* 54 */       boolean valid = this.crypto.verifySignatureFor(
/* 55 */           getDescription(), this.secret, jwt.getHeader(), jwt.getPayload(), signatureBytes);
/* 56 */       if (!valid) {
/* 57 */         throw new SignatureVerificationException(this);
/*    */       }
/* 59 */     } catch (IllegalStateException|java.security.InvalidKeyException|NoSuchAlgorithmException|IllegalArgumentException e) {
/* 60 */       throw new SignatureVerificationException(this, e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public byte[] sign(byte[] headerBytes, byte[] payloadBytes) throws SignatureGenerationException {
/*    */     try {
/* 67 */       return this.crypto.createSignatureFor(getDescription(), this.secret, headerBytes, payloadBytes);
/* 68 */     } catch (NoSuchAlgorithmException|java.security.InvalidKeyException e) {
/* 69 */       throw new SignatureGenerationException(this, e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public byte[] sign(byte[] contentBytes) throws SignatureGenerationException {
/*    */     try {
/* 76 */       return this.crypto.createSignatureFor(getDescription(), this.secret, contentBytes);
/* 77 */     } catch (NoSuchAlgorithmException|java.security.InvalidKeyException e) {
/* 78 */       throw new SignatureGenerationException(this, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\algorithms\HMACAlgorithm.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */