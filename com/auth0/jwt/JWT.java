/*    */ package com.auth0.jwt;
/*    */ 
/*    */ import com.auth0.jwt.algorithms.Algorithm;
/*    */ import com.auth0.jwt.exceptions.JWTDecodeException;
/*    */ import com.auth0.jwt.impl.JWTParser;
/*    */ import com.auth0.jwt.interfaces.DecodedJWT;
/*    */ import com.auth0.jwt.interfaces.Verification;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JWT
/*    */ {
/* 22 */   private final JWTParser parser = new JWTParser();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DecodedJWT decodeJwt(String token) throws JWTDecodeException {
/* 37 */     return new JWTDecoder(this.parser, token);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static DecodedJWT decode(String token) throws JWTDecodeException {
/* 52 */     return new JWTDecoder(token);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Verification require(Algorithm algorithm) {
/* 63 */     return JWTVerifier.init(algorithm);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static JWTCreator.Builder create() {
/* 72 */     return JWTCreator.init();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\JWT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */