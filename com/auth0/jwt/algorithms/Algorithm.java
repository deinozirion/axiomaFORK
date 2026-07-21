/*     */ package com.auth0.jwt.algorithms;
/*     */ 
/*     */ import com.auth0.jwt.exceptions.SignatureGenerationException;
/*     */ import com.auth0.jwt.exceptions.SignatureVerificationException;
/*     */ import com.auth0.jwt.interfaces.DecodedJWT;
/*     */ import com.auth0.jwt.interfaces.ECDSAKeyProvider;
/*     */ import com.auth0.jwt.interfaces.RSAKeyProvider;
/*     */ import java.security.interfaces.ECKey;
/*     */ import java.security.interfaces.ECPrivateKey;
/*     */ import java.security.interfaces.ECPublicKey;
/*     */ import java.security.interfaces.RSAKey;
/*     */ import java.security.interfaces.RSAPrivateKey;
/*     */ import java.security.interfaces.RSAPublicKey;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Algorithm
/*     */ {
/*     */   private final String name;
/*     */   private final String description;
/*     */   
/*     */   public static Algorithm RSA256(RSAKeyProvider keyProvider) throws IllegalArgumentException {
/*  30 */     return new RSAAlgorithm("RS256", "SHA256withRSA", keyProvider);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm RSA256(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
/*  42 */     return RSA256(RSAAlgorithm.providerForKeys(publicKey, privateKey));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm RSA256(RSAKey key) throws IllegalArgumentException {
/*  53 */     RSAPublicKey publicKey = (key instanceof RSAPublicKey) ? (RSAPublicKey)key : null;
/*  54 */     RSAPrivateKey privateKey = (key instanceof RSAPrivateKey) ? (RSAPrivateKey)key : null;
/*  55 */     return RSA256(publicKey, privateKey);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm RSA384(RSAKeyProvider keyProvider) throws IllegalArgumentException {
/*  66 */     return new RSAAlgorithm("RS384", "SHA384withRSA", keyProvider);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm RSA384(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
/*  78 */     return RSA384(RSAAlgorithm.providerForKeys(publicKey, privateKey));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm RSA384(RSAKey key) throws IllegalArgumentException {
/*  89 */     RSAPublicKey publicKey = (key instanceof RSAPublicKey) ? (RSAPublicKey)key : null;
/*  90 */     RSAPrivateKey privateKey = (key instanceof RSAPrivateKey) ? (RSAPrivateKey)key : null;
/*  91 */     return RSA384(publicKey, privateKey);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm RSA512(RSAKeyProvider keyProvider) throws IllegalArgumentException {
/* 102 */     return new RSAAlgorithm("RS512", "SHA512withRSA", keyProvider);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm RSA512(RSAPublicKey publicKey, RSAPrivateKey privateKey) throws IllegalArgumentException {
/* 114 */     return RSA512(RSAAlgorithm.providerForKeys(publicKey, privateKey));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm RSA512(RSAKey key) throws IllegalArgumentException {
/* 125 */     RSAPublicKey publicKey = (key instanceof RSAPublicKey) ? (RSAPublicKey)key : null;
/* 126 */     RSAPrivateKey privateKey = (key instanceof RSAPrivateKey) ? (RSAPrivateKey)key : null;
/* 127 */     return RSA512(publicKey, privateKey);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm HMAC256(String secret) throws IllegalArgumentException {
/* 140 */     return new HMACAlgorithm("HS256", "HmacSHA256", secret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm HMAC256(byte[] secret) throws IllegalArgumentException {
/* 153 */     return new HMACAlgorithm("HS256", "HmacSHA256", secret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm HMAC384(String secret) throws IllegalArgumentException {
/* 166 */     return new HMACAlgorithm("HS384", "HmacSHA384", secret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm HMAC384(byte[] secret) throws IllegalArgumentException {
/* 179 */     return new HMACAlgorithm("HS384", "HmacSHA384", secret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm HMAC512(String secret) throws IllegalArgumentException {
/* 192 */     return new HMACAlgorithm("HS512", "HmacSHA512", secret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm HMAC512(byte[] secret) throws IllegalArgumentException {
/* 205 */     return new HMACAlgorithm("HS512", "HmacSHA512", secret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA256(ECDSAKeyProvider keyProvider) throws IllegalArgumentException {
/* 217 */     return new ECDSAAlgorithm("ES256", "SHA256withECDSA", 32, keyProvider);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA256(ECPublicKey publicKey, ECPrivateKey privateKey) throws IllegalArgumentException {
/* 229 */     return ECDSA256(ECDSAAlgorithm.providerForKeys(publicKey, privateKey));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA256(ECKey key) throws IllegalArgumentException {
/* 240 */     ECPublicKey publicKey = (key instanceof ECPublicKey) ? (ECPublicKey)key : null;
/* 241 */     ECPrivateKey privateKey = (key instanceof ECPrivateKey) ? (ECPrivateKey)key : null;
/* 242 */     return ECDSA256(publicKey, privateKey);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA384(ECDSAKeyProvider keyProvider) throws IllegalArgumentException {
/* 253 */     return new ECDSAAlgorithm("ES384", "SHA384withECDSA", 48, keyProvider);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA384(ECPublicKey publicKey, ECPrivateKey privateKey) throws IllegalArgumentException {
/* 265 */     return ECDSA384(ECDSAAlgorithm.providerForKeys(publicKey, privateKey));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA384(ECKey key) throws IllegalArgumentException {
/* 276 */     ECPublicKey publicKey = (key instanceof ECPublicKey) ? (ECPublicKey)key : null;
/* 277 */     ECPrivateKey privateKey = (key instanceof ECPrivateKey) ? (ECPrivateKey)key : null;
/* 278 */     return ECDSA384(publicKey, privateKey);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA512(ECDSAKeyProvider keyProvider) throws IllegalArgumentException {
/* 289 */     return new ECDSAAlgorithm("ES512", "SHA512withECDSA", 66, keyProvider);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA512(ECPublicKey publicKey, ECPrivateKey privateKey) throws IllegalArgumentException {
/* 301 */     return ECDSA512(ECDSAAlgorithm.providerForKeys(publicKey, privateKey));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Algorithm ECDSA512(ECKey key) throws IllegalArgumentException {
/* 312 */     ECPublicKey publicKey = (key instanceof ECPublicKey) ? (ECPublicKey)key : null;
/* 313 */     ECPrivateKey privateKey = (key instanceof ECPrivateKey) ? (ECPrivateKey)key : null;
/* 314 */     return ECDSA512(publicKey, privateKey);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Algorithm none() {
/* 319 */     return new NoneAlgorithm();
/*     */   }
/*     */   
/*     */   protected Algorithm(String name, String description) {
/* 323 */     this.name = name;
/* 324 */     this.description = description;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSigningKeyId() {
/* 334 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 343 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   String getDescription() {
/* 353 */     return this.description;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 358 */     return this.description;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void verify(DecodedJWT paramDecodedJWT) throws SignatureVerificationException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] sign(byte[] headerBytes, byte[] payloadBytes) throws SignatureGenerationException {
/* 383 */     byte[] contentBytes = new byte[headerBytes.length + 1 + payloadBytes.length];
/*     */     
/* 385 */     System.arraycopy(headerBytes, 0, contentBytes, 0, headerBytes.length);
/* 386 */     contentBytes[headerBytes.length] = 46;
/* 387 */     System.arraycopy(payloadBytes, 0, contentBytes, headerBytes.length + 1, payloadBytes.length);
/*     */     
/* 389 */     return sign(contentBytes);
/*     */   }
/*     */   
/*     */   public abstract byte[] sign(byte[] paramArrayOfbyte) throws SignatureGenerationException;
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\algorithms\Algorithm.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */