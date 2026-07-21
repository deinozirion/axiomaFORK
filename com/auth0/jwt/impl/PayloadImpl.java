/*     */ package com.auth0.jwt.impl;
/*     */ 
/*     */ import com.auth0.jwt.interfaces.Claim;
/*     */ import com.auth0.jwt.interfaces.Payload;
/*     */ import com.fasterxml.jackson.axiom.core.ObjectCodec;
/*     */ import com.fasterxml.jackson.axiom.databind.JsonNode;
/*     */ import java.io.Serializable;
/*     */ import java.time.Instant;
/*     */ import java.util.Collections;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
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
/*     */ 
/*     */ 
/*     */ class PayloadImpl
/*     */   implements Payload, Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1659021498824562311L;
/*     */   private final String issuer;
/*     */   private final String subject;
/*     */   private final List<String> audience;
/*     */   private final Instant expiresAt;
/*     */   private final Instant notBefore;
/*     */   private final Instant issuedAt;
/*     */   private final String jwtId;
/*     */   private final Map<String, JsonNode> tree;
/*     */   private final ObjectCodec objectCodec;
/*     */   
/*     */   PayloadImpl(String issuer, String subject, List<String> audience, Instant expiresAt, Instant notBefore, Instant issuedAt, String jwtId, Map<String, JsonNode> tree, ObjectCodec objectCodec) {
/*  50 */     this.issuer = issuer;
/*  51 */     this.subject = subject;
/*  52 */     this.audience = (audience != null) ? Collections.<String>unmodifiableList(audience) : null;
/*  53 */     this.expiresAt = expiresAt;
/*  54 */     this.notBefore = notBefore;
/*  55 */     this.issuedAt = issuedAt;
/*  56 */     this.jwtId = jwtId;
/*  57 */     this.tree = (tree != null) ? Collections.<String, JsonNode>unmodifiableMap(tree) : Collections.<String, JsonNode>emptyMap();
/*  58 */     this.objectCodec = objectCodec;
/*     */   }
/*     */   
/*     */   Map<String, JsonNode> getTree() {
/*  62 */     return this.tree;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getIssuer() {
/*  67 */     return this.issuer;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSubject() {
/*  72 */     return this.subject;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String> getAudience() {
/*  77 */     return this.audience;
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getExpiresAt() {
/*  82 */     return (this.expiresAt != null) ? Date.from(this.expiresAt) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Instant getExpiresAtAsInstant() {
/*  88 */     return this.expiresAt;
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getIssuedAt() {
/*  93 */     return (this.issuedAt != null) ? Date.from(this.issuedAt) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Instant getIssuedAtAsInstant() {
/*  98 */     return this.issuedAt;
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getNotBefore() {
/* 103 */     return (this.notBefore != null) ? Date.from(this.notBefore) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Instant getNotBeforeAsInstant() {
/* 108 */     return this.notBefore;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getId() {
/* 113 */     return this.jwtId;
/*     */   }
/*     */ 
/*     */   
/*     */   public Claim getClaim(String name) {
/* 118 */     return JsonNodeClaim.extractClaim(name, this.tree, this.objectCodec);
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Claim> getClaims() {
/* 123 */     Map<String, Claim> claims = new HashMap<>(this.tree.size() * 2);
/* 124 */     for (String name : this.tree.keySet()) {
/* 125 */       claims.put(name, JsonNodeClaim.extractClaim(name, this.tree, this.objectCodec));
/*     */     }
/* 127 */     return Collections.unmodifiableMap(claims);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\impl\PayloadImpl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */