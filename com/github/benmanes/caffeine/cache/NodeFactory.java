/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.invoke.MethodHandle;
/*     */ import java.lang.invoke.MethodHandles;
/*     */ import java.lang.invoke.MethodType;
/*     */ import java.lang.ref.ReferenceQueue;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ interface NodeFactory<K, V>
/*     */ {
/*  32 */   public static final MethodType FACTORY = MethodType.methodType(void.class);
/*  33 */   public static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
/*     */   
/*  35 */   public static final RetiredStrongKey RETIRED_STRONG_KEY = new RetiredStrongKey();
/*  36 */   public static final RetiredWeakKey RETIRED_WEAK_KEY = new RetiredWeakKey();
/*  37 */   public static final DeadStrongKey DEAD_STRONG_KEY = new DeadStrongKey();
/*  38 */   public static final DeadWeakKey DEAD_WEAK_KEY = new DeadWeakKey();
/*     */   
/*     */   public static final String ACCESS_TIME = "accessTime";
/*     */   public static final String WRITE_TIME = "writeTime";
/*     */   public static final String VALUE = "value";
/*     */   public static final String KEY = "key";
/*     */   
/*     */   default boolean weakValues() {
/*  46 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   default boolean softValues() {
/*  51 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Node<K, V> newNode(K paramK, ReferenceQueue<K> paramReferenceQueue, V paramV, ReferenceQueue<V> paramReferenceQueue1, int paramInt, long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Node<K, V> newNode(Object paramObject, V paramV, ReferenceQueue<V> paramReferenceQueue, int paramInt, long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Object newReferenceKey(K key, ReferenceQueue<K> referenceQueue) {
/*  68 */     return key;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Object newLookupKey(Object key) {
/*  77 */     return key;
/*     */   }
/*     */ 
/*     */   
/*     */   static <K, V> NodeFactory<K, V> newFactory(Caffeine<K, V> builder, boolean isAsync) {
/*  82 */     if (builder.interner) {
/*  83 */       return new Interned<>();
/*     */     }
/*  85 */     String className = getClassName(builder, isAsync);
/*  86 */     return loadFactory(className);
/*     */   }
/*     */   
/*     */   static String getClassName(Caffeine<?, ?> builder, boolean isAsync) {
/*  90 */     StringBuilder className = (new StringBuilder(Node.class.getPackageName())).append('.');
/*  91 */     if (builder.isStrongKeys()) {
/*  92 */       className.append('P');
/*     */     } else {
/*  94 */       className.append('F');
/*     */     } 
/*  96 */     if (builder.isStrongValues()) {
/*  97 */       className.append('S');
/*  98 */     } else if (builder.isWeakValues()) {
/*  99 */       className.append('W');
/*     */     } else {
/* 101 */       className.append('D');
/*     */     } 
/* 103 */     if (builder.expiresVariable()) {
/* 104 */       if (builder.refreshAfterWrite()) {
/* 105 */         className.append('A');
/* 106 */         if (builder.evicts()) {
/* 107 */           className.append('W');
/*     */         }
/*     */       } else {
/* 110 */         className.append('W');
/*     */       } 
/*     */     } else {
/* 113 */       if (builder.expiresAfterAccess()) {
/* 114 */         className.append('A');
/*     */       }
/* 116 */       if (builder.expiresAfterWrite()) {
/* 117 */         className.append('W');
/*     */       }
/*     */     } 
/* 120 */     if (builder.refreshAfterWrite()) {
/* 121 */       className.append('R');
/*     */     }
/* 123 */     if (builder.evicts()) {
/* 124 */       className.append('M');
/* 125 */       if (isAsync || (builder.isWeighted() && builder.weigher != Weigher.singletonWeigher())) {
/* 126 */         className.append('W');
/*     */       } else {
/* 128 */         className.append('S');
/*     */       } 
/*     */     } 
/* 131 */     return className.toString();
/*     */   }
/*     */   
/*     */   static <K, V> NodeFactory<K, V> loadFactory(String className) {
/*     */     try {
/* 136 */       Class<?> clazz = Class.forName(className);
/* 137 */       MethodHandle handle = LOOKUP.findConstructor(clazz, FACTORY);
/* 138 */       return handle.invoke();
/* 139 */     } catch (RuntimeException|Error e) {
/* 140 */       throw e;
/* 141 */     } catch (Throwable t) {
/* 142 */       throw new IllegalStateException(className, t);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final class RetiredWeakKey extends References.WeakKeyReference<Object> { RetiredWeakKey() {
/* 147 */       super(null, null);
/*     */     } }
/*     */   public static final class DeadWeakKey extends References.WeakKeyReference<Object> { DeadWeakKey() {
/* 150 */       super(null, null);
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class RetiredStrongKey {}
/*     */   
/*     */   public static final class DeadStrongKey {}
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\NodeFactory.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */