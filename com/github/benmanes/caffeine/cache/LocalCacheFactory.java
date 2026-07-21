/*    */ package com.github.benmanes.caffeine.cache;
/*    */ 
/*    */ import java.lang.invoke.MethodHandle;
/*    */ import java.lang.invoke.MethodHandles;
/*    */ import java.lang.invoke.MethodType;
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
/*    */ final class LocalCacheFactory
/*    */ {
/* 30 */   private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
/* 31 */   private static final MethodType FACTORY = MethodType.methodType(void.class, Caffeine.class, new Class[] { AsyncCacheLoader.class, boolean.class });
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static <K, V> BoundedLocalCache<K, V> newBoundedLocalCache(Caffeine<K, V> builder, AsyncCacheLoader<? super K, V> cacheLoader, boolean async) {
/* 39 */     String className = getClassName(builder);
/* 40 */     return loadFactory(builder, cacheLoader, async, className);
/*    */   }
/*    */   
/*    */   static String getClassName(Caffeine<?, ?> builder) {
/* 44 */     StringBuilder className = (new StringBuilder(LocalCacheFactory.class.getPackageName())).append('.');
/* 45 */     if (builder.isStrongKeys()) {
/* 46 */       className.append('S');
/*    */     } else {
/* 48 */       className.append('W');
/*    */     } 
/* 50 */     if (builder.isStrongValues()) {
/* 51 */       className.append('S');
/*    */     } else {
/* 53 */       className.append('I');
/*    */     } 
/* 55 */     if (builder.removalListener != null) {
/* 56 */       className.append('L');
/*    */     }
/* 58 */     if (builder.isRecordingStats()) {
/* 59 */       className.append('S');
/*    */     }
/* 61 */     if (builder.evicts()) {
/* 62 */       className.append('M');
/* 63 */       if (builder.isWeighted()) {
/* 64 */         className.append('W');
/*    */       } else {
/* 66 */         className.append('S');
/*    */       } 
/*    */     } 
/* 69 */     if (builder.expiresAfterAccess() || builder.expiresVariable()) {
/* 70 */       className.append('A');
/*    */     }
/* 72 */     if (builder.expiresAfterWrite()) {
/* 73 */       className.append('W');
/*    */     }
/* 75 */     if (builder.refreshAfterWrite()) {
/* 76 */       className.append('R');
/*    */     }
/* 78 */     return className.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   static <K, V> BoundedLocalCache<K, V> loadFactory(Caffeine<K, V> builder, AsyncCacheLoader<? super K, V> cacheLoader, boolean async, String className) {
/*    */     try {
/* 84 */       Class<?> clazz = Class.forName(className);
/* 85 */       MethodHandle handle = LOOKUP.findConstructor(clazz, FACTORY);
/* 86 */       return handle.invoke(builder, cacheLoader, async);
/* 87 */     } catch (RuntimeException|Error e) {
/* 88 */       throw e;
/* 89 */     } catch (Throwable t) {
/* 90 */       throw new IllegalStateException(className, t);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\LocalCacheFactory.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */