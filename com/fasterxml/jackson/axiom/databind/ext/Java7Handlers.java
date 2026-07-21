/*    */ package com.fasterxml.jackson.axiom.databind.ext;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.JsonDeserializer;
/*    */ import com.fasterxml.jackson.axiom.databind.JsonSerializer;
/*    */ import com.fasterxml.jackson.axiom.databind.util.ClassUtil;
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
/*    */ public abstract class Java7Handlers
/*    */ {
/*    */   private static final Java7Handlers IMPL;
/*    */   
/*    */   static {
/* 21 */     Java7Handlers impl = null;
/*    */     try {
/* 23 */       Class<?> cls = Class.forName("com.fasterxml.jackson.axiom.databind.ext.Java7HandlersImpl");
/* 24 */       impl = (Java7Handlers)ClassUtil.createInstance(cls, false);
/* 25 */     } catch (Throwable throwable) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 32 */     IMPL = impl;
/*    */   }
/*    */   
/*    */   public static Java7Handlers instance() {
/* 36 */     return IMPL;
/*    */   }
/*    */   
/*    */   public abstract JsonSerializer<?> getSerializerForJavaNioFilePath(Class<?> paramClass);
/*    */   
/*    */   public abstract JsonDeserializer<?> getDeserializerForJavaNioFilePath(Class<?> paramClass);
/*    */   
/*    */   public abstract Class<?> getClassJavaNioFilePath();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ext\Java7Handlers.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */