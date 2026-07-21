/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.ref.ReferenceQueue;
/*     */ import java.lang.ref.SoftReference;
/*     */ import java.lang.ref.WeakReference;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class References
/*     */ {
/*     */   static interface InternalReference<E>
/*     */   {
/*     */     E get();
/*     */     
/*     */     Object getKeyReference();
/*     */     
/*     */     default boolean referenceEquals(Object object) {
/*  68 */       if (object == this)
/*  69 */         return true; 
/*  70 */       if (object instanceof InternalReference) {
/*  71 */         InternalReference<?> referent = (InternalReference)object;
/*  72 */         return (get() == referent.get());
/*     */       } 
/*  74 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default boolean objectEquals(Object object) {
/*  86 */       if (object == this)
/*  87 */         return true; 
/*  88 */       if (object instanceof InternalReference) {
/*  89 */         InternalReference<?> referent = (InternalReference)object;
/*  90 */         return Objects.equals(get(), referent.get());
/*     */       } 
/*  92 */       return false;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static final class LookupKeyReference<K>
/*     */     implements InternalReference<K>
/*     */   {
/*     */     private final int hashCode;
/*     */     
/*     */     private final K key;
/*     */ 
/*     */     
/*     */     public LookupKeyReference(K key) {
/* 106 */       this.hashCode = System.identityHashCode(key);
/* 107 */       this.key = Objects.requireNonNull(key);
/*     */     }
/*     */ 
/*     */     
/*     */     public K get() {
/* 112 */       return this.key;
/*     */     }
/*     */ 
/*     */     
/*     */     public Object getKeyReference() {
/* 117 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object object) {
/* 122 */       return referenceEquals(object);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 127 */       return this.hashCode;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 132 */       return String.format(Locale.US, "%s{key=%s, hashCode=%d}", new Object[] {
/* 133 */             getClass().getSimpleName(), get(), Integer.valueOf(this.hashCode)
/*     */           });
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static final class LookupKeyEqualsReference<K>
/*     */     implements InternalReference<K>
/*     */   {
/*     */     private final int hashCode;
/*     */     
/*     */     private final K key;
/*     */     
/*     */     public LookupKeyEqualsReference(K key) {
/* 147 */       this.hashCode = key.hashCode();
/* 148 */       this.key = Objects.requireNonNull(key);
/*     */     }
/*     */ 
/*     */     
/*     */     public K get() {
/* 153 */       return this.key;
/*     */     }
/*     */ 
/*     */     
/*     */     public Object getKeyReference() {
/* 158 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object object) {
/* 163 */       return objectEquals(object);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 168 */       return this.hashCode;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 173 */       return String.format(Locale.US, "%s{key=%s, hashCode=%d}", new Object[] {
/* 174 */             getClass().getSimpleName(), get(), Integer.valueOf(this.hashCode)
/*     */           });
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static class WeakKeyReference<K>
/*     */     extends WeakReference<K>
/*     */     implements InternalReference<K>
/*     */   {
/*     */     private final int hashCode;
/*     */     
/*     */     public WeakKeyReference(K key, ReferenceQueue<K> queue) {
/* 187 */       super(key, queue);
/* 188 */       this.hashCode = System.identityHashCode(key);
/*     */     }
/*     */ 
/*     */     
/*     */     public Object getKeyReference() {
/* 193 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object object) {
/* 198 */       return referenceEquals(object);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 203 */       return this.hashCode;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 208 */       return String.format(Locale.US, "%s{key=%s, hashCode=%d}", new Object[] {
/* 209 */             getClass().getSimpleName(), get(), Integer.valueOf(this.hashCode)
/*     */           });
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static final class WeakKeyEqualsReference<K>
/*     */     extends WeakReference<K>
/*     */     implements InternalReference<K>
/*     */   {
/*     */     private final int hashCode;
/*     */ 
/*     */     
/*     */     public WeakKeyEqualsReference(K key, ReferenceQueue<K> queue) {
/* 223 */       super(key, queue);
/* 224 */       this.hashCode = key.hashCode();
/*     */     }
/*     */ 
/*     */     
/*     */     public Object getKeyReference() {
/* 229 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object object) {
/* 234 */       return objectEquals(object);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 239 */       return this.hashCode;
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 244 */       return String.format(Locale.US, "%s{key=%s, hashCode=%d}", new Object[] {
/* 245 */             getClass().getSimpleName(), get(), Integer.valueOf(this.hashCode)
/*     */           });
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static final class WeakValueReference<V>
/*     */     extends WeakReference<V>
/*     */     implements InternalReference<V>
/*     */   {
/*     */     private Object keyReference;
/*     */ 
/*     */     
/*     */     public WeakValueReference(Object keyReference, V value, ReferenceQueue<V> queue) {
/* 260 */       super(value, queue);
/* 261 */       this.keyReference = keyReference;
/*     */     }
/*     */ 
/*     */     
/*     */     public Object getKeyReference() {
/* 266 */       return this.keyReference;
/*     */     }
/*     */     
/*     */     public void setKeyReference(Object keyReference) {
/* 270 */       this.keyReference = keyReference;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object object) {
/* 275 */       return referenceEquals(object);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 280 */       V value = get();
/* 281 */       return (value == null) ? 0 : value.hashCode();
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 286 */       return String.format(Locale.US, "%s{value=%s}", new Object[] { getClass().getSimpleName(), get() });
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static final class SoftValueReference<V>
/*     */     extends SoftReference<V>
/*     */     implements InternalReference<V>
/*     */   {
/*     */     private Object keyReference;
/*     */ 
/*     */ 
/*     */     
/*     */     public SoftValueReference(Object keyReference, V value, ReferenceQueue<V> queue) {
/* 301 */       super(value, queue);
/* 302 */       this.keyReference = keyReference;
/*     */     }
/*     */ 
/*     */     
/*     */     public Object getKeyReference() {
/* 307 */       return this.keyReference;
/*     */     }
/*     */     
/*     */     public void setKeyReference(Object keyReference) {
/* 311 */       this.keyReference = keyReference;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object object) {
/* 316 */       return referenceEquals(object);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 321 */       V value = get();
/* 322 */       return (value == null) ? 0 : value.hashCode();
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 327 */       return String.format(Locale.US, "%s{value=%s}", new Object[] { getClass().getSimpleName(), get() });
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\References.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */