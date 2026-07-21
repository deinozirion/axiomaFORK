/*    */ package com.fasterxml.jackson.axiom.databind.ext;
/*    */ 
/*    */ import com.fasterxml.jackson.axiom.databind.PropertyName;
/*    */ import com.fasterxml.jackson.axiom.databind.introspect.Annotated;
/*    */ import com.fasterxml.jackson.axiom.databind.introspect.AnnotatedParameter;
/*    */ import com.fasterxml.jackson.axiom.databind.util.ClassUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class Java7Support
/*    */ {
/*    */   private static final Java7Support IMPL;
/*    */   
/*    */   static {
/* 20 */     Java7Support impl = null;
/*    */     try {
/* 22 */       Class<?> cls = Class.forName("com.fasterxml.jackson.axiom.databind.ext.Java7SupportImpl");
/* 23 */       impl = (Java7Support)ClassUtil.createInstance(cls, false);
/* 24 */     } catch (Throwable throwable) {}
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 29 */     IMPL = impl;
/*    */   }
/*    */   
/*    */   public static Java7Support instance() {
/* 33 */     return IMPL;
/*    */   }
/*    */   
/*    */   public abstract PropertyName findConstructorName(AnnotatedParameter paramAnnotatedParameter);
/*    */   
/*    */   public abstract Boolean hasCreatorAnnotation(Annotated paramAnnotated);
/*    */   
/*    */   public abstract Boolean findTransient(Annotated paramAnnotated);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databind\ext\Java7Support.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */