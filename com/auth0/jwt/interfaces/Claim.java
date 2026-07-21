/*    */ package com.auth0.jwt.interfaces;
/*    */ 
/*    */ import com.auth0.jwt.exceptions.JWTDecodeException;
/*    */ import java.time.Instant;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import java.util.Map;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Claim
/*    */ {
/*    */   boolean isNull();
/*    */   
/*    */   boolean isMissing();
/*    */   
/*    */   Boolean asBoolean();
/*    */   
/*    */   Integer asInt();
/*    */   
/*    */   Long asLong();
/*    */   
/*    */   Double asDouble();
/*    */   
/*    */   String asString();
/*    */   
/*    */   Date asDate();
/*    */   
/*    */   default Instant asInstant() {
/* 87 */     Date date = asDate();
/* 88 */     return (date != null) ? date.toInstant() : null;
/*    */   }
/*    */   
/*    */   <T> T[] asArray(Class<T> paramClass) throws JWTDecodeException;
/*    */   
/*    */   <T> List<T> asList(Class<T> paramClass) throws JWTDecodeException;
/*    */   
/*    */   Map<String, Object> asMap() throws JWTDecodeException;
/*    */   
/*    */   <T> T as(Class<T> paramClass) throws JWTDecodeException;
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\auth0\jwt\interfaces\Claim.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */