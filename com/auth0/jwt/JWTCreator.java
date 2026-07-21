/*     */ package com.auth0.jwt;
/*     */ 
/*     */ import com.auth0.jwt.algorithms.Algorithm;
/*     */ import com.auth0.jwt.exceptions.JWTCreationException;
/*     */ import com.auth0.jwt.exceptions.SignatureGenerationException;
/*     */ import com.auth0.jwt.impl.HeaderClaimsHolder;
/*     */ import com.auth0.jwt.impl.HeaderSerializer;
/*     */ import com.auth0.jwt.impl.PayloadClaimsHolder;
/*     */ import com.auth0.jwt.impl.PayloadSerializer;
/*     */ import com.fasterxml.jackson.axiom.core.JsonProcessingException;
/*     */ import com.fasterxml.jackson.axiom.databind.JsonSerializer;
/*     */ import com.fasterxml.jackson.axiom.databind.MapperFeature;
/*     */ import com.fasterxml.jackson.axiom.databind.Module;
/*     */ import com.fasterxml.jackson.axiom.databind.ObjectMapper;
/*     */ import com.fasterxml.jackson.axiom.databind.json.JsonMapper;
/*     */ import com.fasterxml.jackson.axiom.databind.module.SimpleModule;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.time.Instant;
/*     */ import java.util.Base64;
/*     */ import java.util.Date;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class JWTCreator
/*     */ {
/*     */   private final Algorithm algorithm;
/*     */   private final String headerJson;
/*     */   private final String payloadJson;
/*     */   private static final ObjectMapper mapper;
/*  35 */   private static final SimpleModule module = new SimpleModule(); static {
/*  36 */     module.addSerializer(PayloadClaimsHolder.class, (JsonSerializer)new PayloadSerializer());
/*  37 */     module.addSerializer(HeaderClaimsHolder.class, (JsonSerializer)new HeaderSerializer());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  42 */     mapper = ((JsonMapper)((JsonMapper.Builder)JsonMapper.builder().configure(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY, true)).build()).registerModule((Module)module);
/*     */   }
/*     */ 
/*     */   
/*     */   private JWTCreator(Algorithm algorithm, Map<String, Object> headerClaims, Map<String, Object> payloadClaims) throws JWTCreationException {
/*  47 */     this.algorithm = algorithm;
/*     */     try {
/*  49 */       this.headerJson = mapper.writeValueAsString(new HeaderClaimsHolder(headerClaims));
/*  50 */       this.payloadJson = mapper.writeValueAsString(new PayloadClaimsHolder(payloadClaims));
/*  51 */     } catch (JsonProcessingException e) {
/*  52 */       throw new JWTCreationException("Some of the Claims couldn't be converted to a valid JSON format.", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Builder init() {
/*  63 */     return new Builder();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*  74 */     private final Map<String, Object> payloadClaims = new LinkedHashMap<>();
/*  75 */     private final Map<String, Object> headerClaims = new LinkedHashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withHeader(Map<String, Object> headerClaims) {
/*  86 */       if (headerClaims == null) {
/*  87 */         return this;
/*     */       }
/*     */       
/*  90 */       for (Map.Entry<String, Object> entry : headerClaims.entrySet()) {
/*  91 */         if (entry.getValue() == null) {
/*  92 */           this.headerClaims.remove(entry.getKey()); continue;
/*     */         } 
/*  94 */         this.headerClaims.put(entry.getKey(), entry.getValue());
/*     */       } 
/*     */ 
/*     */       
/*  98 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withHeader(String headerClaimsJson) throws IllegalArgumentException {
/* 110 */       if (headerClaimsJson == null) {
/* 111 */         return this;
/*     */       }
/*     */       
/*     */       try {
/* 115 */         Map<String, Object> headerClaims = (Map<String, Object>)JWTCreator.mapper.readValue(headerClaimsJson, LinkedHashMap.class);
/* 116 */         return withHeader(headerClaims);
/* 117 */       } catch (JsonProcessingException e) {
/* 118 */         throw new IllegalArgumentException("Invalid header JSON", e);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withKeyId(String keyId) {
/* 131 */       this.headerClaims.put("kid", keyId);
/* 132 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withIssuer(String issuer) {
/* 142 */       addClaim("iss", issuer);
/* 143 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withSubject(String subject) {
/* 153 */       addClaim("sub", subject);
/* 154 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withAudience(String... audience) {
/* 164 */       addClaim("aud", audience);
/* 165 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withExpiresAt(Date expiresAt) {
/* 176 */       addClaim("exp", expiresAt);
/* 177 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withExpiresAt(Instant expiresAt) {
/* 188 */       addClaim("exp", expiresAt);
/* 189 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withNotBefore(Date notBefore) {
/* 200 */       addClaim("nbf", notBefore);
/* 201 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withNotBefore(Instant notBefore) {
/* 212 */       addClaim("nbf", notBefore);
/* 213 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withIssuedAt(Date issuedAt) {
/* 224 */       addClaim("iat", issuedAt);
/* 225 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withIssuedAt(Instant issuedAt) {
/* 236 */       addClaim("iat", issuedAt);
/* 237 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withJWTId(String jwtId) {
/* 247 */       addClaim("jti", jwtId);
/* 248 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withClaim(String name, Boolean value) throws IllegalArgumentException {
/* 260 */       assertNonNull(name);
/* 261 */       addClaim(name, value);
/* 262 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withClaim(String name, Integer value) throws IllegalArgumentException {
/* 274 */       assertNonNull(name);
/* 275 */       addClaim(name, value);
/* 276 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withClaim(String name, Long value) throws IllegalArgumentException {
/* 288 */       assertNonNull(name);
/* 289 */       addClaim(name, value);
/* 290 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withClaim(String name, Double value) throws IllegalArgumentException {
/* 302 */       assertNonNull(name);
/* 303 */       addClaim(name, value);
/* 304 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withClaim(String name, String value) throws IllegalArgumentException {
/* 316 */       assertNonNull(name);
/* 317 */       addClaim(name, value);
/* 318 */       return this;
/*     */     }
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
/*     */     public Builder withClaim(String name, Date value) throws IllegalArgumentException {
/* 331 */       assertNonNull(name);
/* 332 */       addClaim(name, value);
/* 333 */       return this;
/*     */     }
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
/*     */     public Builder withClaim(String name, Instant value) throws IllegalArgumentException {
/* 346 */       assertNonNull(name);
/* 347 */       addClaim(name, value);
/* 348 */       return this;
/*     */     }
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
/*     */     public Builder withClaim(String name, Map<String, ?> map) throws IllegalArgumentException {
/* 365 */       assertNonNull(name);
/*     */       
/* 367 */       if (map != null && !validateClaim(map)) {
/* 368 */         throw new IllegalArgumentException("Expected map containing Map, List, Boolean, Integer, Long, Double, String and Date");
/*     */       }
/*     */       
/* 371 */       addClaim(name, map);
/* 372 */       return this;
/*     */     }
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
/*     */     public Builder withClaim(String name, List<?> list) throws IllegalArgumentException {
/* 389 */       assertNonNull(name);
/*     */       
/* 391 */       if (list != null && !validateClaim(list)) {
/* 392 */         throw new IllegalArgumentException("Expected list containing Map, List, Boolean, Integer, Long, Double, String and Date");
/*     */       }
/*     */       
/* 395 */       addClaim(name, list);
/* 396 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withNullClaim(String name) throws IllegalArgumentException {
/* 407 */       assertNonNull(name);
/* 408 */       addClaim(name, null);
/* 409 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withArrayClaim(String name, String[] items) throws IllegalArgumentException {
/* 421 */       assertNonNull(name);
/* 422 */       addClaim(name, items);
/* 423 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withArrayClaim(String name, Integer[] items) throws IllegalArgumentException {
/* 435 */       assertNonNull(name);
/* 436 */       addClaim(name, items);
/* 437 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder withArrayClaim(String name, Long[] items) throws IllegalArgumentException {
/* 449 */       assertNonNull(name);
/* 450 */       addClaim(name, items);
/* 451 */       return this;
/*     */     }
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
/*     */     public Builder withPayload(Map<String, ?> payloadClaims) throws IllegalArgumentException {
/* 474 */       if (payloadClaims == null) {
/* 475 */         return this;
/*     */       }
/*     */       
/* 478 */       if (!validatePayload(payloadClaims)) {
/* 479 */         throw new IllegalArgumentException("Claim values must only be of types Map, List, Boolean, Integer, Long, Double, String, Date, Instant, and Null");
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 484 */       for (Map.Entry<String, ?> entry : payloadClaims.entrySet()) {
/* 485 */         addClaim(entry.getKey(), entry.getValue());
/*     */       }
/*     */       
/* 488 */       return this;
/*     */     }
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
/*     */     public Builder withPayload(String payloadClaimsJson) throws IllegalArgumentException {
/* 506 */       if (payloadClaimsJson == null) {
/* 507 */         return this;
/*     */       }
/*     */       
/*     */       try {
/* 511 */         Map<String, Object> payloadClaims = (Map<String, Object>)JWTCreator.mapper.readValue(payloadClaimsJson, LinkedHashMap.class);
/* 512 */         return withPayload(payloadClaims);
/* 513 */       } catch (JsonProcessingException e) {
/* 514 */         throw new IllegalArgumentException("Invalid payload JSON", e);
/*     */       } 
/*     */     }
/*     */     
/*     */     private boolean validatePayload(Map<String, ?> payload) {
/* 519 */       for (Map.Entry<String, ?> entry : payload.entrySet()) {
/* 520 */         String key = entry.getKey();
/* 521 */         assertNonNull(key);
/*     */         
/* 523 */         Object value = entry.getValue();
/* 524 */         if (value instanceof List && !validateClaim((List)value))
/* 525 */           return false; 
/* 526 */         if (value instanceof Map && !validateClaim((Map<?, ?>)value))
/* 527 */           return false; 
/* 528 */         if (!isSupportedType(value)) {
/* 529 */           return false;
/*     */         }
/*     */       } 
/* 532 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     private static boolean validateClaim(Map<?, ?> map) {
/* 537 */       for (Map.Entry<?, ?> entry : map.entrySet()) {
/* 538 */         Object value = entry.getValue();
/* 539 */         if (!isSupportedType(value)) {
/* 540 */           return false;
/*     */         }
/*     */         
/* 543 */         if (!(entry.getKey() instanceof String)) {
/* 544 */           return false;
/*     */         }
/*     */       } 
/* 547 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     private static boolean validateClaim(List<?> list) {
/* 552 */       for (Object object : list) {
/* 553 */         if (!isSupportedType(object)) {
/* 554 */           return false;
/*     */         }
/*     */       } 
/* 557 */       return true;
/*     */     }
/*     */     
/*     */     private static boolean isSupportedType(Object value) {
/* 561 */       if (value instanceof List)
/* 562 */         return validateClaim((List)value); 
/* 563 */       if (value instanceof Map) {
/* 564 */         return validateClaim((Map<?, ?>)value);
/*     */       }
/* 566 */       return isBasicType(value);
/*     */     }
/*     */ 
/*     */     
/*     */     private static boolean isBasicType(Object value) {
/* 571 */       if (value == null) {
/* 572 */         return true;
/*     */       }
/* 574 */       Class<?> c = value.getClass();
/*     */       
/* 576 */       if (c.isArray()) {
/* 577 */         return (c == Integer[].class || c == Long[].class || c == String[].class);
/*     */       }
/* 579 */       return (c == String.class || c == Integer.class || c == Long.class || c == Double.class || c == Date.class || c == Instant.class || c == Boolean.class);
/*     */     }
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
/*     */     public String sign(Algorithm algorithm) throws IllegalArgumentException, JWTCreationException {
/* 594 */       if (algorithm == null) {
/* 595 */         throw new IllegalArgumentException("The Algorithm cannot be null.");
/*     */       }
/* 597 */       this.headerClaims.put("alg", algorithm.getName());
/* 598 */       if (!this.headerClaims.containsKey("typ")) {
/* 599 */         this.headerClaims.put("typ", "JWT");
/*     */       }
/* 601 */       String signingKeyId = algorithm.getSigningKeyId();
/* 602 */       if (signingKeyId != null) {
/* 603 */         withKeyId(signingKeyId);
/*     */       }
/* 605 */       return (new JWTCreator(algorithm, this.headerClaims, this.payloadClaims)).sign();
/*     */     }
/*     */     
/*     */     private void assertNonNull(String name) {
/* 609 */       if (name == null) {
/* 610 */         throw new IllegalArgumentException("The Custom Claim's name can't be null.");
/*     */       }
/*     */     }
/*     */     
/*     */     private void addClaim(String name, Object value) {
/* 615 */       this.payloadClaims.put(name, value);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private String sign() throws SignatureGenerationException {
/* 621 */     String header = Base64.getUrlEncoder().withoutPadding().encodeToString(this.headerJson.getBytes(StandardCharsets.UTF_8));
/*     */     
/* 623 */     String payload = Base64.getUrlEncoder().withoutPadding().encodeToString(this.payloadJson.getBytes(StandardCharsets.UTF_8));
/*     */     
/* 625 */     byte[] signatureBytes = this.algorithm.sign(header.getBytes(StandardCharsets.UTF_8), payload
/* 626 */         .getBytes(StandardCharsets.UTF_8));
/* 627 */     String signature = Base64.getUrlEncoder().withoutPadding().encodeToString(signatureBytes);
/*     */     
/* 629 */     return String.format("%s.%s.%s", new Object[] { header, payload, signature });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\JWTCreator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */