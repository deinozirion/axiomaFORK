/*    */ package com.auth0.jwt;
/*    */ 
/*    */ import com.auth0.jwt.exceptions.JWTDecodeException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ abstract class TokenUtils
/*    */ {
/*    */   static String[] splitToken(String token) throws JWTDecodeException {
/* 15 */     if (token == null) {
/* 16 */       throw new JWTDecodeException("The token is null.");
/*    */     }
/*    */     
/* 19 */     char delimiter = '.';
/*    */     
/* 21 */     int firstPeriodIndex = token.indexOf(delimiter);
/* 22 */     if (firstPeriodIndex == -1) {
/* 23 */       throw wrongNumberOfParts(Integer.valueOf(0));
/*    */     }
/*    */     
/* 26 */     int secondPeriodIndex = token.indexOf(delimiter, firstPeriodIndex + 1);
/* 27 */     if (secondPeriodIndex == -1) {
/* 28 */       throw wrongNumberOfParts(Integer.valueOf(2));
/*    */     }
/*    */ 
/*    */     
/* 32 */     if (token.indexOf(delimiter, secondPeriodIndex + 1) != -1) {
/* 33 */       throw wrongNumberOfParts("> 3");
/*    */     }
/*    */     
/* 36 */     String[] parts = new String[3];
/* 37 */     parts[0] = token.substring(0, firstPeriodIndex);
/* 38 */     parts[1] = token.substring(firstPeriodIndex + 1, secondPeriodIndex);
/* 39 */     parts[2] = token.substring(secondPeriodIndex + 1);
/*    */     
/* 41 */     return parts;
/*    */   }
/*    */   
/*    */   private static JWTDecodeException wrongNumberOfParts(Object partCount) {
/* 45 */     return new JWTDecodeException(String.format("The token was expected to have 3 parts, but got %s.", new Object[] { partCount }));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\TokenUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */