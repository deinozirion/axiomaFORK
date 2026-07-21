/*     */ package com.auth0.jwt;
/*     */ 
/*     */ import com.auth0.jwt.algorithms.Algorithm;
/*     */ import com.auth0.jwt.exceptions.AlgorithmMismatchException;
/*     */ import com.auth0.jwt.exceptions.IncorrectClaimException;
/*     */ import com.auth0.jwt.exceptions.InvalidClaimException;
/*     */ import com.auth0.jwt.exceptions.JWTVerificationException;
/*     */ import com.auth0.jwt.exceptions.MissingClaimException;
/*     */ import com.auth0.jwt.exceptions.TokenExpiredException;
/*     */ import com.auth0.jwt.impl.ExpectedCheckHolder;
/*     */ import com.auth0.jwt.impl.JWTParser;
/*     */ import com.auth0.jwt.interfaces.Claim;
/*     */ import com.auth0.jwt.interfaces.DecodedJWT;
/*     */ import com.auth0.jwt.interfaces.JWTVerifier;
/*     */ import com.auth0.jwt.interfaces.Verification;
/*     */ import java.time.Clock;
/*     */ import java.time.Duration;
/*     */ import java.time.Instant;
/*     */ import java.time.temporal.ChronoUnit;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiPredicate;
/*     */ 
/*     */ public final class JWTVerifier
/*     */   implements JWTVerifier {
/*     */   JWTVerifier(Algorithm algorithm, List<ExpectedCheckHolder> expectedChecks) {
/*  32 */     this.algorithm = algorithm;
/*  33 */     this.expectedChecks = Collections.unmodifiableList(expectedChecks);
/*  34 */     this.parser = new JWTParser();
/*     */   }
/*     */ 
/*     */   
/*     */   private final Algorithm algorithm;
/*     */   
/*     */   final List<ExpectedCheckHolder> expectedChecks;
/*     */   
/*     */   private final JWTParser parser;
/*     */   
/*     */   static Verification init(Algorithm algorithm) throws IllegalArgumentException {
/*  45 */     return new BaseVerification(algorithm);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class BaseVerification
/*     */     implements Verification
/*     */   {
/*     */     private final Algorithm algorithm;
/*     */     
/*     */     private final List<ExpectedCheckHolder> expectedChecks;
/*     */     
/*     */     private long defaultLeeway;
/*     */     
/*     */     private final Map<String, Long> customLeeways;
/*     */     
/*     */     private boolean ignoreIssuedAt;
/*     */     private Clock clock;
/*     */     
/*     */     BaseVerification(Algorithm algorithm) throws IllegalArgumentException {
/*  64 */       if (algorithm == null) {
/*  65 */         throw new IllegalArgumentException("The Algorithm cannot be null.");
/*     */       }
/*     */       
/*  68 */       this.algorithm = algorithm;
/*  69 */       this.expectedChecks = new ArrayList<>();
/*  70 */       this.customLeeways = new HashMap<>();
/*  71 */       this.defaultLeeway = 0L;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withIssuer(String... issuer) {
/*  76 */       List<String> value = isNullOrEmpty(issuer) ? null : Arrays.<String>asList(issuer);
/*  77 */       addCheck("iss", (claim, decodedJWT) -> {
/*     */             if (verifyNull(claim, value)) {
/*     */               return true;
/*     */             }
/*     */             
/*     */             if (value == null || !value.contains(claim.asString())) {
/*     */               throw new IncorrectClaimException("The Claim 'iss' value doesn't match the required issuer.", "iss", claim);
/*     */             }
/*     */             return true;
/*     */           });
/*  87 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withSubject(String subject) {
/*  92 */       addCheck("sub", (claim, decodedJWT) -> 
/*  93 */           (verifyNull(claim, subject) || subject.equals(claim.asString())));
/*  94 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withAudience(String... audience) {
/*  99 */       List<String> value = isNullOrEmpty(audience) ? null : Arrays.<String>asList(audience);
/* 100 */       addCheck("aud", (claim, decodedJWT) -> {
/*     */             if (verifyNull(claim, value)) {
/*     */               return true;
/*     */             }
/*     */             
/*     */             if (!assertValidAudienceClaim(decodedJWT.getAudience(), value, true)) {
/*     */               throw new IncorrectClaimException("The Claim 'aud' value doesn't contain the required audience.", "aud", claim);
/*     */             }
/*     */             return true;
/*     */           });
/* 110 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withAnyOfAudience(String... audience) {
/* 115 */       List<String> value = isNullOrEmpty(audience) ? null : Arrays.<String>asList(audience);
/* 116 */       addCheck("aud", (claim, decodedJWT) -> {
/*     */             if (verifyNull(claim, value)) {
/*     */               return true;
/*     */             }
/*     */             
/*     */             if (!assertValidAudienceClaim(decodedJWT.getAudience(), value, false)) {
/*     */               throw new IncorrectClaimException("The Claim 'aud' value doesn't contain the required audience.", "aud", claim);
/*     */             }
/*     */             return true;
/*     */           });
/* 126 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification acceptLeeway(long leeway) throws IllegalArgumentException {
/* 131 */       assertPositive(leeway);
/* 132 */       this.defaultLeeway = leeway;
/* 133 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification acceptExpiresAt(long leeway) throws IllegalArgumentException {
/* 138 */       assertPositive(leeway);
/* 139 */       this.customLeeways.put("exp", Long.valueOf(leeway));
/* 140 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification acceptNotBefore(long leeway) throws IllegalArgumentException {
/* 145 */       assertPositive(leeway);
/* 146 */       this.customLeeways.put("nbf", Long.valueOf(leeway));
/* 147 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification acceptIssuedAt(long leeway) throws IllegalArgumentException {
/* 152 */       assertPositive(leeway);
/* 153 */       this.customLeeways.put("iat", Long.valueOf(leeway));
/* 154 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification ignoreIssuedAt() {
/* 159 */       this.ignoreIssuedAt = true;
/* 160 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withJWTId(String jwtId) {
/* 165 */       addCheck("jti", (claim, decodedJWT) -> 
/* 166 */           (verifyNull(claim, jwtId) || jwtId.equals(claim.asString())));
/* 167 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withClaimPresence(String name) throws IllegalArgumentException {
/* 172 */       assertNonNull(name);
/*     */       
/* 174 */       withClaim(name, (claim, decodedJWT) -> true);
/* 175 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withNullClaim(String name) throws IllegalArgumentException {
/* 180 */       assertNonNull(name);
/* 181 */       withClaim(name, (claim, decodedJWT) -> claim.isNull());
/* 182 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withClaim(String name, Boolean value) throws IllegalArgumentException {
/* 187 */       assertNonNull(name);
/* 188 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, value) || value.equals(claim.asBoolean())));
/*     */       
/* 190 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withClaim(String name, Integer value) throws IllegalArgumentException {
/* 195 */       assertNonNull(name);
/* 196 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, value) || value.equals(claim.asInt())));
/*     */       
/* 198 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withClaim(String name, Long value) throws IllegalArgumentException {
/* 203 */       assertNonNull(name);
/* 204 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, value) || value.equals(claim.asLong())));
/*     */       
/* 206 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withClaim(String name, Double value) throws IllegalArgumentException {
/* 211 */       assertNonNull(name);
/* 212 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, value) || value.equals(claim.asDouble())));
/*     */       
/* 214 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withClaim(String name, String value) throws IllegalArgumentException {
/* 219 */       assertNonNull(name);
/* 220 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, value) || value.equals(claim.asString())));
/*     */       
/* 222 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withClaim(String name, Date value) throws IllegalArgumentException {
/* 227 */       return withClaim(name, (value != null) ? value.toInstant() : null);
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withClaim(String name, Instant value) throws IllegalArgumentException {
/* 232 */       assertNonNull(name);
/*     */ 
/*     */       
/* 235 */       addCheck(name, (claim, decodedJWT) -> 
/* 236 */           (verifyNull(claim, value) || value.truncatedTo(ChronoUnit.SECONDS).equals(claim.asInstant())));
/*     */       
/* 238 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Verification withClaim(String name, BiPredicate<Claim, DecodedJWT> predicate) throws IllegalArgumentException {
/* 244 */       assertNonNull(name);
/* 245 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, predicate) || predicate.test(claim, decodedJWT)));
/*     */       
/* 247 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withArrayClaim(String name, String... items) throws IllegalArgumentException {
/* 252 */       assertNonNull(name);
/* 253 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, items) || assertValidCollectionClaim(claim, (Object[])items)));
/*     */       
/* 255 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withArrayClaim(String name, Integer... items) throws IllegalArgumentException {
/* 260 */       assertNonNull(name);
/* 261 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, items) || assertValidCollectionClaim(claim, (Object[])items)));
/*     */       
/* 263 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Verification withArrayClaim(String name, Long... items) throws IllegalArgumentException {
/* 268 */       assertNonNull(name);
/* 269 */       addCheck(name, (claim, decodedJWT) -> (verifyNull(claim, items) || assertValidCollectionClaim(claim, (Object[])items)));
/*     */       
/* 271 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public JWTVerifier build() {
/* 276 */       return build(Clock.systemUTC());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public JWTVerifier build(Clock clock) {
/* 287 */       this.clock = clock;
/* 288 */       addMandatoryClaimChecks();
/* 289 */       return new JWTVerifier(this.algorithm, this.expectedChecks);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public long getLeewayFor(String name) {
/* 299 */       return ((Long)this.customLeeways.getOrDefault(name, Long.valueOf(this.defaultLeeway))).longValue();
/*     */     }
/*     */     
/*     */     private void addMandatoryClaimChecks() {
/* 303 */       long expiresAtLeeway = getLeewayFor("exp");
/* 304 */       long notBeforeLeeway = getLeewayFor("nbf");
/* 305 */       long issuedAtLeeway = getLeewayFor("iat");
/*     */       
/* 307 */       this.expectedChecks.add(constructExpectedCheck("exp", (claim, decodedJWT) -> assertValidInstantClaim("exp", claim, expiresAtLeeway, true)));
/*     */       
/* 309 */       this.expectedChecks.add(constructExpectedCheck("nbf", (claim, decodedJWT) -> assertValidInstantClaim("nbf", claim, notBeforeLeeway, false)));
/*     */       
/* 311 */       if (!this.ignoreIssuedAt) {
/* 312 */         this.expectedChecks.add(constructExpectedCheck("iat", (claim, decodedJWT) -> assertValidInstantClaim("iat", claim, issuedAtLeeway, false)));
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean assertValidCollectionClaim(Claim claim, Object[] expectedClaimValue) {
/*     */       List<Object> claimArr;
/* 319 */       Object[] claimAsObject = (Object[])claim.as(Object[].class);
/*     */ 
/*     */       
/* 322 */       if (expectedClaimValue instanceof Long[]) {
/*     */         
/* 324 */         claimArr = new ArrayList(claimAsObject.length);
/* 325 */         for (Object cao : claimAsObject) {
/* 326 */           if (cao instanceof Integer) {
/* 327 */             claimArr.add(Long.valueOf(((Integer)cao).longValue()));
/*     */           } else {
/* 329 */             claimArr.add(cao);
/*     */           } 
/*     */         } 
/*     */       } else {
/* 333 */         claimArr = Arrays.asList((Object[])claim.as(Object[].class));
/*     */       } 
/* 335 */       List<Object> valueArr = Arrays.asList(expectedClaimValue);
/* 336 */       return claimArr.containsAll(valueArr);
/*     */     }
/*     */     
/*     */     private boolean assertValidInstantClaim(String claimName, Claim claim, long leeway, boolean shouldBeFuture) {
/* 340 */       Instant claimVal = claim.asInstant();
/* 341 */       Instant now = this.clock.instant().truncatedTo(ChronoUnit.SECONDS);
/*     */       
/* 343 */       if (shouldBeFuture) {
/* 344 */         boolean isValid = assertInstantIsFuture(claimVal, leeway, now);
/* 345 */         if (!isValid) {
/* 346 */           throw new TokenExpiredException(String.format("The Token has expired on %s.", new Object[] { claimVal }), claimVal);
/*     */         }
/*     */       } else {
/* 349 */         boolean isValid = assertInstantIsLessThanOrEqualToNow(claimVal, leeway, now);
/* 350 */         if (!isValid) {
/* 351 */           throw new IncorrectClaimException(
/* 352 */               String.format("The Token can't be used before %s.", new Object[] { claimVal }), claimName, claim);
/*     */         }
/*     */       } 
/* 355 */       return true;
/*     */     }
/*     */     
/*     */     private boolean assertInstantIsFuture(Instant claimVal, long leeway, Instant now) {
/* 359 */       return (claimVal == null || now.minus(Duration.ofSeconds(leeway)).isBefore(claimVal));
/*     */     }
/*     */     
/*     */     private boolean assertInstantIsLessThanOrEqualToNow(Instant claimVal, long leeway, Instant now) {
/* 363 */       return (claimVal == null || !now.plus(Duration.ofSeconds(leeway)).isBefore(claimVal));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean assertValidAudienceClaim(List<String> audience, List<String> values, boolean shouldContainAll) {
/* 371 */       return (audience != null && (!shouldContainAll || audience.containsAll(values)) && (shouldContainAll || 
/* 372 */         !Collections.disjoint(audience, values)));
/*     */     }
/*     */     
/*     */     private void assertPositive(long leeway) {
/* 376 */       if (leeway < 0L) {
/* 377 */         throw new IllegalArgumentException("Leeway value can't be negative.");
/*     */       }
/*     */     }
/*     */     
/*     */     private void assertNonNull(String name) {
/* 382 */       if (name == null) {
/* 383 */         throw new IllegalArgumentException("The Custom Claim's name can't be null.");
/*     */       }
/*     */     }
/*     */     
/*     */     private void addCheck(String name, BiPredicate<Claim, DecodedJWT> predicate) {
/* 388 */       this.expectedChecks.add(constructExpectedCheck(name, (claim, decodedJWT) -> {
/*     */               if (claim.isMissing()) {
/*     */                 throw new MissingClaimException(name);
/*     */               }
/*     */               return predicate.test(claim, decodedJWT);
/*     */             }));
/*     */     }
/*     */     
/*     */     private ExpectedCheckHolder constructExpectedCheck(final String claimName, final BiPredicate<Claim, DecodedJWT> check) {
/* 397 */       return new ExpectedCheckHolder()
/*     */         {
/*     */           public String getClaimName() {
/* 400 */             return claimName;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean verify(Claim claim, DecodedJWT decodedJWT) {
/* 405 */             return check.test(claim, decodedJWT);
/*     */           }
/*     */         };
/*     */     }
/*     */     
/*     */     private boolean verifyNull(Claim claim, Object value) {
/* 411 */       return (value == null && claim.isNull());
/*     */     }
/*     */     
/*     */     private boolean isNullOrEmpty(String[] args) {
/* 415 */       if (args == null || args.length == 0) {
/* 416 */         return true;
/*     */       }
/* 418 */       boolean isAllNull = true;
/* 419 */       for (String arg : args) {
/* 420 */         if (arg != null) {
/* 421 */           isAllNull = false;
/*     */           break;
/*     */         } 
/*     */       } 
/* 425 */       return isAllNull;
/*     */     }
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DecodedJWT verify(String token) throws JWTVerificationException {
/* 444 */     DecodedJWT jwt = new JWTDecoder(this.parser, token);
/* 445 */     return verify(jwt);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public DecodedJWT verify(DecodedJWT jwt) throws JWTVerificationException {
/* 462 */     verifyAlgorithm(jwt, this.algorithm);
/* 463 */     this.algorithm.verify(jwt);
/* 464 */     verifyClaims(jwt, this.expectedChecks);
/* 465 */     return jwt;
/*     */   }
/*     */   
/*     */   private void verifyAlgorithm(DecodedJWT jwt, Algorithm expectedAlgorithm) throws AlgorithmMismatchException {
/* 469 */     if (!expectedAlgorithm.getName().equals(jwt.getAlgorithm())) {
/* 470 */       throw new AlgorithmMismatchException("The provided Algorithm doesn't match the one defined in the JWT's Header.");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void verifyClaims(DecodedJWT jwt, List<ExpectedCheckHolder> expectedChecks) throws TokenExpiredException, InvalidClaimException {
/* 477 */     for (ExpectedCheckHolder expectedCheck : expectedChecks) {
/*     */       
/* 479 */       String claimName = expectedCheck.getClaimName();
/* 480 */       Claim claim = jwt.getClaim(claimName);
/*     */       
/* 482 */       boolean isValid = expectedCheck.verify(claim, jwt);
/*     */       
/* 484 */       if (!isValid)
/* 485 */         throw new IncorrectClaimException(
/* 486 */             String.format("The Claim '%s' value doesn't match the required one.", new Object[] { claimName }), claimName, claim); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\JWTVerifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */