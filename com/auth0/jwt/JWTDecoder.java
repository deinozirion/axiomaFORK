/*     */ package com.auth0.jwt;
/*     */ 
/*     */ import com.auth0.jwt.exceptions.JWTDecodeException;
/*     */ import com.auth0.jwt.impl.JWTParser;
/*     */ import com.auth0.jwt.interfaces.Claim;
/*     */ import com.auth0.jwt.interfaces.DecodedJWT;
/*     */ import com.auth0.jwt.interfaces.Header;
/*     */ import com.auth0.jwt.interfaces.Payload;
/*     */ import java.io.Serializable;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.time.Instant;
/*     */ import java.util.Base64;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class JWTDecoder
/*     */   implements DecodedJWT, Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1873362438023312895L;
/*     */   private final String[] parts;
/*     */   private final Header header;
/*     */   private final Payload payload;
/*     */   
/*     */   JWTDecoder(String jwt) throws JWTDecodeException {
/*  33 */     this(new JWTParser(), jwt);
/*     */   }
/*     */   JWTDecoder(JWTParser converter, String jwt) throws JWTDecodeException {
/*     */     String headerJson, payloadJson;
/*  37 */     this.parts = TokenUtils.splitToken(jwt);
/*     */ 
/*     */     
/*     */     try {
/*  41 */       headerJson = new String(Base64.getUrlDecoder().decode(this.parts[0]), StandardCharsets.UTF_8);
/*  42 */       payloadJson = new String(Base64.getUrlDecoder().decode(this.parts[1]), StandardCharsets.UTF_8);
/*  43 */     } catch (NullPointerException e) {
/*  44 */       throw new JWTDecodeException("The UTF-8 Charset isn't initialized.", e);
/*  45 */     } catch (IllegalArgumentException e) {
/*  46 */       throw new JWTDecodeException("The input is not a valid base 64 encoded string.", e);
/*     */     } 
/*  48 */     this.header = converter.parseHeader(headerJson);
/*  49 */     this.payload = converter.parsePayload(payloadJson);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getAlgorithm() {
/*  54 */     return this.header.getAlgorithm();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getType() {
/*  59 */     return this.header.getType();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getContentType() {
/*  64 */     return this.header.getContentType();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getKeyId() {
/*  69 */     return this.header.getKeyId();
/*     */   }
/*     */ 
/*     */   
/*     */   public Claim getHeaderClaim(String name) {
/*  74 */     return this.header.getHeaderClaim(name);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getIssuer() {
/*  79 */     return this.payload.getIssuer();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSubject() {
/*  84 */     return this.payload.getSubject();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String> getAudience() {
/*  89 */     return this.payload.getAudience();
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getExpiresAt() {
/*  94 */     return this.payload.getExpiresAt();
/*     */   }
/*     */ 
/*     */   
/*     */   public Instant getExpiresAtAsInstant() {
/*  99 */     return this.payload.getExpiresAtAsInstant();
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getNotBefore() {
/* 104 */     return this.payload.getNotBefore();
/*     */   }
/*     */ 
/*     */   
/*     */   public Instant getNotBeforeAsInstant() {
/* 109 */     return this.payload.getNotBeforeAsInstant();
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getIssuedAt() {
/* 114 */     return this.payload.getIssuedAt();
/*     */   }
/*     */ 
/*     */   
/*     */   public Instant getIssuedAtAsInstant() {
/* 119 */     return this.payload.getIssuedAtAsInstant();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getId() {
/* 124 */     return this.payload.getId();
/*     */   }
/*     */ 
/*     */   
/*     */   public Claim getClaim(String name) {
/* 129 */     return this.payload.getClaim(name);
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Claim> getClaims() {
/* 134 */     return this.payload.getClaims();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHeader() {
/* 139 */     return this.parts[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public String getPayload() {
/* 144 */     return this.parts[1];
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSignature() {
/* 149 */     return this.parts[2];
/*     */   }
/*     */ 
/*     */   
/*     */   public String getToken() {
/* 154 */     return String.format("%s.%s.%s", new Object[] { this.parts[0], this.parts[1], this.parts[2] });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\JWTDecoder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */