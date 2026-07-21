/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.lang.ref.Reference;
/*     */ import java.lang.ref.ReferenceQueue;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class Interned<K, V>
/*     */   extends Node<K, V>
/*     */   implements NodeFactory<K, V>
/*     */ {
/*     */   volatile Reference<?> keyReference;
/*     */   
/*     */   Interned() {}
/*     */   
/*     */   Interned(Reference<K> keyReference) {
/* 124 */     this.keyReference = keyReference;
/*     */   }
/*     */   public K getKey() {
/* 127 */     return (K)this.keyReference.get();
/*     */   }
/*     */   public Object getKeyReference() {
/* 130 */     return this.keyReference;
/*     */   }
/*     */   public V getValue() {
/* 133 */     return (V)Boolean.TRUE;
/*     */   }
/*     */   public V getValueReference() {
/* 136 */     return (V)Boolean.TRUE;
/*     */   }
/*     */   
/*     */   public boolean containsValue(Object value) {
/* 140 */     return Objects.equals(value, getValue());
/*     */   }
/*     */   public void setValue(V value, ReferenceQueue<V> referenceQueue) {}
/*     */   public Node<K, V> newNode(K key, ReferenceQueue<K> keyReferenceQueue, V value, ReferenceQueue<V> valueReferenceQueue, int weight, long now) {
/* 144 */     return new Interned(new References.WeakKeyEqualsReference<>(key, keyReferenceQueue));
/*     */   }
/*     */   
/*     */   public Node<K, V> newNode(Object keyReference, V value, ReferenceQueue<V> valueReferenceQueue, int weight, long now) {
/* 148 */     return new Interned((Reference<K>)keyReference);
/*     */   }
/*     */   public Object newLookupKey(Object key) {
/* 151 */     return new References.LookupKeyEqualsReference(key);
/*     */   }
/*     */   public Object newReferenceKey(K key, ReferenceQueue<K> referenceQueue) {
/* 154 */     return new References.WeakKeyEqualsReference<>(key, referenceQueue);
/*     */   }
/*     */   public boolean isAlive() {
/* 157 */     Object<?> keyRef = (Object<?>)this.keyReference;
/* 158 */     return (keyRef != RETIRED_WEAK_KEY && keyRef != DEAD_WEAK_KEY);
/*     */   }
/*     */   public boolean isRetired() {
/* 161 */     return (this.keyReference == RETIRED_WEAK_KEY);
/*     */   }
/*     */   public void retire() {
/* 164 */     Reference<?> keyRef = this.keyReference;
/* 165 */     this.keyReference = RETIRED_WEAK_KEY;
/* 166 */     keyRef.clear();
/*     */   }
/*     */   public boolean isDead() {
/* 169 */     return (this.keyReference == DEAD_WEAK_KEY);
/*     */   }
/*     */   public void die() {
/* 172 */     Reference<?> keyRef = this.keyReference;
/* 173 */     this.keyReference = DEAD_WEAK_KEY;
/* 174 */     keyRef.clear();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\Interned.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */