/*    */ package com.fasterxml.jackson.axiom.databind.util;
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
/*    */ public class NativeImageUtil
/*    */ {
/* 15 */   private static final boolean RUNNING_IN_SVM = (System.getProperty("org.graalvm.nativeimage.imagecode") != null);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean isRunningInNativeImage() {
/* 26 */     return (RUNNING_IN_SVM && "runtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode")));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isUnsupportedFeatureError(Throwable e) {
/* 33 */     if (!isRunningInNativeImage()) {
/* 34 */       return false;
/*    */     }
/* 36 */     if (e instanceof java.lang.reflect.InvocationTargetException) {
/* 37 */       e = e.getCause();
/*    */     }
/* 39 */     return e.getClass().getName().equals("com.oracle.svm.core.jdk.UnsupportedFeatureError");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean needsReflectionConfiguration(Class<?> cl) {
/* 47 */     if (!isRunningInNativeImage()) {
/* 48 */       return false;
/*    */     }
/*    */     
/* 51 */     return (((cl.getDeclaredFields()).length == 0 || ClassUtil.isRecordType(cl)) && (cl
/* 52 */       .getDeclaredMethods()).length == 0 && (cl
/* 53 */       .getDeclaredConstructors()).length == 0);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\fasterxml\jackson\axiom\databin\\util\NativeImageUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */