/*     */ package com.auth0.jwt.algorithms;
/*     */ 
/*     */ import com.auth0.jwt.exceptions.SignatureGenerationException;
/*     */ import com.auth0.jwt.exceptions.SignatureVerificationException;
/*     */ import com.auth0.jwt.interfaces.DecodedJWT;
/*     */ import com.auth0.jwt.interfaces.ECDSAKeyProvider;
/*     */ import java.math.BigInteger;
/*     */ import java.security.NoSuchAlgorithmException;
/*     */ import java.security.PrivateKey;
/*     */ import java.security.PublicKey;
/*     */ import java.security.SignatureException;
/*     */ import java.security.interfaces.ECPrivateKey;
/*     */ import java.security.interfaces.ECPublicKey;
/*     */ import java.util.Base64;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ECDSAAlgorithm
/*     */   extends Algorithm
/*     */ {
/*     */   private final ECDSAKeyProvider keyProvider;
/*     */   private final CryptoHelper crypto;
/*     */   private final int ecNumberSize;
/*     */   
/*     */   ECDSAAlgorithm(CryptoHelper crypto, String id, String algorithm, int ecNumberSize, ECDSAKeyProvider keyProvider) throws IllegalArgumentException {
/*  30 */     super(id, algorithm);
/*  31 */     if (keyProvider == null) {
/*  32 */       throw new IllegalArgumentException("The Key Provider cannot be null.");
/*     */     }
/*  34 */     this.keyProvider = keyProvider;
/*  35 */     this.crypto = crypto;
/*  36 */     this.ecNumberSize = ecNumberSize;
/*     */   }
/*     */ 
/*     */   
/*     */   ECDSAAlgorithm(String id, String algorithm, int ecNumberSize, ECDSAKeyProvider keyProvider) throws IllegalArgumentException {
/*  41 */     this(new CryptoHelper(), id, algorithm, ecNumberSize, keyProvider);
/*     */   }
/*     */ 
/*     */   
/*     */   public void verify(DecodedJWT jwt) throws SignatureVerificationException {
/*     */     try {
/*  47 */       byte[] signatureBytes = Base64.getUrlDecoder().decode(jwt.getSignature());
/*  48 */       ECPublicKey publicKey = (ECPublicKey)this.keyProvider.getPublicKeyById(jwt.getKeyId());
/*  49 */       if (publicKey == null) {
/*  50 */         throw new IllegalStateException("The given Public Key is null.");
/*     */       }
/*  52 */       validateSignatureStructure(signatureBytes, publicKey);
/*  53 */       boolean valid = this.crypto.verifySignatureFor(
/*  54 */           getDescription(), publicKey, jwt.getHeader(), jwt.getPayload(), JOSEToDER(signatureBytes));
/*     */       
/*  56 */       if (!valid) {
/*  57 */         throw new SignatureVerificationException(this);
/*     */       }
/*  59 */     } catch (NoSuchAlgorithmException|SignatureException|java.security.InvalidKeyException|IllegalStateException|IllegalArgumentException e) {
/*     */       
/*  61 */       throw new SignatureVerificationException(this, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] sign(byte[] headerBytes, byte[] payloadBytes) throws SignatureGenerationException {
/*     */     try {
/*  68 */       ECPrivateKey privateKey = (ECPrivateKey)this.keyProvider.getPrivateKey();
/*  69 */       if (privateKey == null) {
/*  70 */         throw new IllegalStateException("The given Private Key is null.");
/*     */       }
/*  72 */       byte[] signature = this.crypto.createSignatureFor(getDescription(), privateKey, headerBytes, payloadBytes);
/*  73 */       return DERToJOSE(signature);
/*  74 */     } catch (NoSuchAlgorithmException|SignatureException|java.security.InvalidKeyException|IllegalStateException e) {
/*  75 */       throw new SignatureGenerationException(this, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public byte[] sign(byte[] contentBytes) throws SignatureGenerationException {
/*     */     try {
/*  82 */       ECPrivateKey privateKey = (ECPrivateKey)this.keyProvider.getPrivateKey();
/*  83 */       if (privateKey == null) {
/*  84 */         throw new IllegalStateException("The given Private Key is null.");
/*     */       }
/*  86 */       byte[] signature = this.crypto.createSignatureFor(getDescription(), privateKey, contentBytes);
/*  87 */       return DERToJOSE(signature);
/*  88 */     } catch (NoSuchAlgorithmException|SignatureException|java.security.InvalidKeyException|IllegalStateException e) {
/*  89 */       throw new SignatureGenerationException(this, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSigningKeyId() {
/*  95 */     return this.keyProvider.getPrivateKeyId();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   byte[] DERToJOSE(byte[] derSignature) throws SignatureException {
/* 101 */     boolean derEncoded = (derSignature[0] == 48 && derSignature.length != this.ecNumberSize * 2);
/* 102 */     if (!derEncoded) {
/* 103 */       throw new SignatureException("Invalid DER signature format.");
/*     */     }
/*     */     
/* 106 */     byte[] joseSignature = new byte[this.ecNumberSize * 2];
/*     */ 
/*     */     
/* 109 */     int offset = 1;
/* 110 */     if (derSignature[1] == -127)
/*     */     {
/* 112 */       offset++;
/*     */     }
/*     */ 
/*     */     
/* 116 */     int encodedLength = derSignature[offset++] & 0xFF;
/* 117 */     if (encodedLength != derSignature.length - offset) {
/* 118 */       throw new SignatureException("Invalid DER signature format.");
/*     */     }
/*     */ 
/*     */     
/* 122 */     offset++;
/*     */ 
/*     */     
/* 125 */     int rlength = derSignature[offset++];
/* 126 */     if (rlength > this.ecNumberSize + 1) {
/* 127 */       throw new SignatureException("Invalid DER signature format.");
/*     */     }
/* 129 */     int rpadding = this.ecNumberSize - rlength;
/*     */     
/* 131 */     System.arraycopy(derSignature, offset + Math.max(-rpadding, 0), joseSignature, 
/* 132 */         Math.max(rpadding, 0), rlength + Math.min(rpadding, 0));
/*     */ 
/*     */     
/* 135 */     offset += rlength + 1;
/*     */ 
/*     */     
/* 138 */     int slength = derSignature[offset++];
/* 139 */     if (slength > this.ecNumberSize + 1) {
/* 140 */       throw new SignatureException("Invalid DER signature format.");
/*     */     }
/* 142 */     int spadding = this.ecNumberSize - slength;
/*     */     
/* 144 */     System.arraycopy(derSignature, offset + Math.max(-spadding, 0), joseSignature, this.ecNumberSize + 
/* 145 */         Math.max(spadding, 0), slength + Math.min(spadding, 0));
/*     */     
/* 147 */     return joseSignature;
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
/*     */   void validateSignatureStructure(byte[] joseSignature, ECPublicKey publicKey) throws SignatureException {
/* 161 */     if (joseSignature.length != this.ecNumberSize * 2) {
/* 162 */       throw new SignatureException("Invalid JOSE signature format.");
/*     */     }
/*     */     
/* 165 */     if (isAllZeros(joseSignature)) {
/* 166 */       throw new SignatureException("Invalid signature format.");
/*     */     }
/*     */ 
/*     */     
/* 170 */     byte[] rBytes = new byte[this.ecNumberSize];
/* 171 */     System.arraycopy(joseSignature, 0, rBytes, 0, this.ecNumberSize);
/* 172 */     if (isAllZeros(rBytes)) {
/* 173 */       throw new SignatureException("Invalid signature format.");
/*     */     }
/*     */ 
/*     */     
/* 177 */     byte[] sBytes = new byte[this.ecNumberSize];
/* 178 */     System.arraycopy(joseSignature, this.ecNumberSize, sBytes, 0, this.ecNumberSize);
/* 179 */     if (isAllZeros(sBytes)) {
/* 180 */       throw new SignatureException("Invalid signature format.");
/*     */     }
/*     */ 
/*     */     
/* 184 */     int rPadding = countPadding(joseSignature, 0, this.ecNumberSize);
/* 185 */     int sPadding = countPadding(joseSignature, this.ecNumberSize, joseSignature.length);
/* 186 */     int rLength = this.ecNumberSize - rPadding;
/* 187 */     int sLength = this.ecNumberSize - sPadding;
/*     */     
/* 189 */     int length = 2 + rLength + 2 + sLength;
/* 190 */     if (length > 255) {
/* 191 */       throw new SignatureException("Invalid JOSE signature format.");
/*     */     }
/*     */     
/* 194 */     BigInteger order = publicKey.getParams().getOrder();
/* 195 */     BigInteger r = new BigInteger(1, rBytes);
/* 196 */     BigInteger s = new BigInteger(1, sBytes);
/*     */ 
/*     */     
/* 199 */     if (order.compareTo(r) < 1) {
/* 200 */       throw new SignatureException("Invalid signature format.");
/*     */     }
/*     */     
/* 203 */     if (order.compareTo(s) < 1) {
/* 204 */       throw new SignatureException("Invalid signature format.");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   byte[] JOSEToDER(byte[] joseSignature) throws SignatureException {
/*     */     byte[] derSignature;
/* 211 */     int offset, rPadding = countPadding(joseSignature, 0, this.ecNumberSize);
/* 212 */     int sPadding = countPadding(joseSignature, this.ecNumberSize, joseSignature.length);
/* 213 */     int rLength = this.ecNumberSize - rPadding;
/* 214 */     int sLength = this.ecNumberSize - sPadding;
/*     */     
/* 216 */     int length = 2 + rLength + 2 + sLength;
/*     */ 
/*     */ 
/*     */     
/* 220 */     if (length > 127) {
/* 221 */       derSignature = new byte[3 + length];
/* 222 */       derSignature[1] = -127;
/* 223 */       offset = 2;
/*     */     } else {
/* 225 */       derSignature = new byte[2 + length];
/* 226 */       offset = 1;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 231 */     derSignature[0] = 48;
/* 232 */     derSignature[offset++] = (byte)(length & 0xFF);
/*     */ 
/*     */     
/* 235 */     derSignature[offset++] = 2;
/* 236 */     derSignature[offset++] = (byte)rLength;
/*     */ 
/*     */     
/* 239 */     if (rPadding < 0) {
/*     */       
/* 241 */       derSignature[offset++] = 0;
/* 242 */       System.arraycopy(joseSignature, 0, derSignature, offset, this.ecNumberSize);
/* 243 */       offset += this.ecNumberSize;
/*     */     } else {
/* 245 */       int copyLength = Math.min(this.ecNumberSize, rLength);
/* 246 */       System.arraycopy(joseSignature, rPadding, derSignature, offset, copyLength);
/* 247 */       offset += copyLength;
/*     */     } 
/*     */ 
/*     */     
/* 251 */     derSignature[offset++] = 2;
/* 252 */     derSignature[offset++] = (byte)sLength;
/*     */ 
/*     */     
/* 255 */     if (sPadding < 0) {
/*     */       
/* 257 */       derSignature[offset++] = 0;
/* 258 */       System.arraycopy(joseSignature, this.ecNumberSize, derSignature, offset, this.ecNumberSize);
/*     */     } else {
/* 260 */       System.arraycopy(joseSignature, this.ecNumberSize + sPadding, derSignature, offset, 
/* 261 */           Math.min(this.ecNumberSize, sLength));
/*     */     } 
/*     */     
/* 264 */     return derSignature;
/*     */   }
/*     */   
/*     */   private boolean isAllZeros(byte[] bytes) {
/* 268 */     for (byte b : bytes) {
/* 269 */       if (b != 0) {
/* 270 */         return false;
/*     */       }
/*     */     } 
/* 273 */     return true;
/*     */   }
/*     */   
/*     */   private int countPadding(byte[] bytes, int fromIndex, int toIndex) {
/* 277 */     int padding = 0;
/* 278 */     while (fromIndex + padding < toIndex && bytes[fromIndex + padding] == 0) {
/* 279 */       padding++;
/*     */     }
/* 281 */     return ((bytes[fromIndex + padding] & 0xFF) > 127) ? (padding - 1) : padding;
/*     */   }
/*     */ 
/*     */   
/*     */   static ECDSAKeyProvider providerForKeys(final ECPublicKey publicKey, final ECPrivateKey privateKey) {
/* 286 */     if (publicKey == null && privateKey == null) {
/* 287 */       throw new IllegalArgumentException("Both provided Keys cannot be null.");
/*     */     }
/* 289 */     return new ECDSAKeyProvider()
/*     */       {
/*     */         public ECPublicKey getPublicKeyById(String keyId) {
/* 292 */           return publicKey;
/*     */         }
/*     */ 
/*     */         
/*     */         public ECPrivateKey getPrivateKey() {
/* 297 */           return privateKey;
/*     */         }
/*     */ 
/*     */         
/*     */         public String getPrivateKeyId() {
/* 302 */           return null;
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\algorithms\ECDSAAlgorithm.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */