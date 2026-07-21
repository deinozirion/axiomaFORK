/*     */ package com.auth0.jwt.algorithms;
/*     */ 
/*     */ import com.auth0.jwt.exceptions.SignatureGenerationException;
/*     */ import com.auth0.jwt.exceptions.SignatureVerificationException;
/*     */ import com.auth0.jwt.interfaces.DecodedJWT;
/*     */ import com.auth0.jwt.interfaces.RSAKeyProvider;
/*     */ import java.security.NoSuchAlgorithmException;
/*     */ import java.security.PrivateKey;
/*     */ import java.security.PublicKey;
/*     */ import java.security.interfaces.RSAPrivateKey;
/*     */ import java.security.interfaces.RSAPublicKey;
/*     */ import java.util.Base64;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class RSAAlgorithm
/*     */   extends Algorithm
/*     */ {
/*     */   private final RSAKeyProvider keyProvider;
/*     */   private final CryptoHelper crypto;
/*     */   
/*     */   RSAAlgorithm(CryptoHelper crypto, String id, String algorithm, RSAKeyProvider keyProvider) throws IllegalArgumentException {
/*  28 */     super(id, algorithm);
/*  29 */     if (keyProvider == null) {
/*  30 */       throw new IllegalArgumentException("The Key Provider cannot be null.");
/*     */     }
/*  32 */     this.keyProvider = keyProvider;
/*  33 */     this.crypto = crypto;
/*     */   }
/*     */   
/*     */   RSAAlgorithm(String id, String algorithm, RSAKeyProvider keyProvider) throws IllegalArgumentException {
/*  37 */     this(new CryptoHelper(), id, algorithm, keyProvider);
/*     */   }
/*     */ 
/*     */   
/*     */   public void verify(DecodedJWT jwt) throws SignatureVerificationException {
/*     */     try {
/*  43 */       byte[] signatureBytes = Base64.getUrlDecoder().decode(jwt.getSignature());
/*  44 */       RSAPublicKey publicKey = (RSAPublicKey)this.keyProvider.getPublicKeyById(jwt.getKeyId());
/*  45 */       if (publicKey == null) {
/*  46 */         throw new IllegalStateException("The given Public Key is null.");
/*     */       }
/*  48 */       boolean valid = this.crypto.verifySignatureFor(
/*  49 */           getDescription(), publicKey, jwt.getHeader(), jwt.getPayload(), signatureBytes);
/*  50 */       if (!valid) {
/*  51 */         throw new SignatureVerificationException(this);
/*     */       }
/*  53 */     } catch (NoSuchAlgorithmException|java.security.SignatureException|java.security.InvalidKeyException|IllegalArgumentException|IllegalStateException e) {
/*     */       
/*  55 */       throw new SignatureVerificationException(this, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] sign(byte[] headerBytes, byte[] payloadBytes) throws SignatureGenerationException {
/*     */     try {
/*  62 */       RSAPrivateKey privateKey = (RSAPrivateKey)this.keyProvider.getPrivateKey();
/*  63 */       if (privateKey == null) {
/*  64 */         throw new IllegalStateException("The given Private Key is null.");
/*     */       }
/*  66 */       return this.crypto.createSignatureFor(getDescription(), privateKey, headerBytes, payloadBytes);
/*  67 */     } catch (NoSuchAlgorithmException|java.security.SignatureException|java.security.InvalidKeyException|IllegalStateException e) {
/*  68 */       throw new SignatureGenerationException(this, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] sign(byte[] contentBytes) throws SignatureGenerationException {
/*     */     try {
/*  75 */       RSAPrivateKey privateKey = (RSAPrivateKey)this.keyProvider.getPrivateKey();
/*  76 */       if (privateKey == null) {
/*  77 */         throw new IllegalStateException("The given Private Key is null.");
/*     */       }
/*  79 */       return this.crypto.createSignatureFor(getDescription(), privateKey, contentBytes);
/*  80 */     } catch (NoSuchAlgorithmException|java.security.SignatureException|java.security.InvalidKeyException|IllegalStateException e) {
/*  81 */       throw new SignatureGenerationException(this, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSigningKeyId() {
/*  87 */     return this.keyProvider.getPrivateKeyId();
/*     */   }
/*     */ 
/*     */   
/*     */   static RSAKeyProvider providerForKeys(final RSAPublicKey publicKey, final RSAPrivateKey privateKey) {
/*  92 */     if (publicKey == null && privateKey == null) {
/*  93 */       throw new IllegalArgumentException("Both provided Keys cannot be null.");
/*     */     }
/*  95 */     return new RSAKeyProvider()
/*     */       {
/*     */         public RSAPublicKey getPublicKeyById(String keyId) {
/*  98 */           return publicKey;
/*     */         }
/*     */ 
/*     */         
/*     */         public RSAPrivateKey getPrivateKey() {
/* 103 */           return privateKey;
/*     */         }
/*     */ 
/*     */         
/*     */         public String getPrivateKeyId() {
/* 108 */           return null;
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\algorithms\RSAAlgorithm.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */