/*    */ package com.fasterxml.jackson.axiom.databind.exc;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonLocation;
/*    */ import com.fasterxml.jackson.axiom.core.JsonParser;
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
/*    */ import com.fasterxml.jackson.axiom.databind.util.ClassUtil;
/*    */ import java.io.Closeable;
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
/*    */ public class MismatchedInputException
/*    */   extends JsonMappingException
/*    */ {
/*    */   protected Class<?> _targetType;
/*    */   
/*    */   protected MismatchedInputException(JsonParser p, String msg) {
/* 35 */     this(p, msg, (JavaType)null);
/*    */   }
/*    */   
/*    */   protected MismatchedInputException(JsonParser p, String msg, JsonLocation loc) {
/* 39 */     super((Closeable)p, msg, loc);
/*    */   }
/*    */   
/*    */   protected MismatchedInputException(JsonParser p, String msg, Class<?> targetType) {
/* 43 */     super((Closeable)p, msg);
/* 44 */     this._targetType = targetType;
/*    */   }
/*    */   
/*    */   protected MismatchedInputException(JsonParser p, String msg, JavaType targetType) {
/* 48 */     super((Closeable)p, msg);
/* 49 */     this._targetType = ClassUtil.rawClass(targetType);
/*    */   }
/*    */ 
/*    */   
/*    */   @Deprecated
/*    */   public static MismatchedInputException from(JsonParser p, String msg) {
/* 55 */     return from(p, (Class)null, msg);
/*    */   }
/*    */   
/*    */   public static MismatchedInputException from(JsonParser p, JavaType targetType, String msg) {
/* 59 */     return new MismatchedInputException(p, msg, targetType);
/*    */   }
/*    */   
/*    */   public static MismatchedInputException from(JsonParser p, Class<?> targetType, String msg) {
/* 63 */     return new MismatchedInputException(p, msg, targetType);
/*    */   }
/*    */   
/*    */   public MismatchedInputException setTargetType(JavaType t) {
/* 67 */     this._targetType = t.getRawClass();
/* 68 */     return this;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Class<?> getTargetType() {
/* 76 */     return this._targetType;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\exc\MismatchedInputException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */