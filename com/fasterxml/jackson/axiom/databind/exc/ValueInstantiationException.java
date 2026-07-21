/*    */ package com.fasterxml.jackson.axiom.databind.exc;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.core.JsonParser;
/*    */ import com.fasterxml.jackson.axiom.databind.JavaType;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonMappingException;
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
/*    */ public class ValueInstantiationException
/*    */   extends JsonMappingException
/*    */ {
/*    */   protected final JavaType _type;
/*    */   
/*    */   protected ValueInstantiationException(JsonParser p, String msg, JavaType type, Throwable cause) {
/* 30 */     super((Closeable)p, msg, cause);
/* 31 */     this._type = type;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ValueInstantiationException(JsonParser p, String msg, JavaType type) {
/* 36 */     super((Closeable)p, msg);
/* 37 */     this._type = type;
/*    */   }
/*    */ 
/*    */   
/*    */   public static ValueInstantiationException from(JsonParser p, String msg, JavaType type) {
/* 42 */     return new ValueInstantiationException(p, msg, type);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ValueInstantiationException from(JsonParser p, String msg, JavaType type, Throwable cause) {
/* 47 */     return new ValueInstantiationException(p, msg, type, cause);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public JavaType getType() {
/* 55 */     return this._type;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\exc\ValueInstantiationException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */