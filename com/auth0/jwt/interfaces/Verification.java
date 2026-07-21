/*     */ package com.auth0.jwt.interfaces;
/*     */ 
/*     */ import com.auth0.jwt.JWTVerifier;
/*     */ import java.time.Instant;
/*     */ import java.util.Date;
/*     */ import java.util.function.BiPredicate;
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
/*     */ public interface Verification
/*     */ {
/*     */   default Verification withIssuer(String issuer) {
/*  24 */     return withIssuer(new String[] { issuer });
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
/*     */   Verification withIssuer(String... paramVarArgs);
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
/*     */   Verification withSubject(String paramString);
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
/*     */   Verification withAudience(String... paramVarArgs);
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
/*     */   Verification withAnyOfAudience(String... paramVarArgs);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification acceptLeeway(long paramLong) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification acceptExpiresAt(long paramLong) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification acceptNotBefore(long paramLong) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification acceptIssuedAt(long paramLong) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withJWTId(String paramString);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withClaimPresence(String paramString) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withNullClaim(String paramString) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withClaim(String paramString, Boolean paramBoolean) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withClaim(String paramString, Integer paramInteger) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withClaim(String paramString, Long paramLong) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withClaim(String paramString, Double paramDouble) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withClaim(String paramString1, String paramString2) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Verification withClaim(String paramString, Date paramDate) throws IllegalArgumentException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Verification withClaim(String name, Instant value) throws IllegalArgumentException {
/* 210 */     return withClaim(name, (value != null) ? Date.from(value) : null);
/*     */   }
/*     */   
/*     */   Verification withClaim(String paramString, BiPredicate<Claim, DecodedJWT> paramBiPredicate) throws IllegalArgumentException;
/*     */   
/*     */   Verification withArrayClaim(String paramString, String... paramVarArgs) throws IllegalArgumentException;
/*     */   
/*     */   Verification withArrayClaim(String paramString, Integer... paramVarArgs) throws IllegalArgumentException;
/*     */   
/*     */   Verification withArrayClaim(String paramString, Long... paramVarArgs) throws IllegalArgumentException;
/*     */   
/*     */   Verification ignoreIssuedAt();
/*     */   
/*     */   JWTVerifier build();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\interfaces\Verification.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */