/*     */ package com.github.benmanes.caffeine.cache;
/*     */ 
/*     */ import java.util.Map;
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
/*     */ class SnapshotEntry<K, V>
/*     */   implements Policy.CacheEntry<K, V>
/*     */ {
/*     */   private final long snapshot;
/*     */   private final V value;
/*     */   private final K key;
/*     */   
/*     */   SnapshotEntry(K key, V value, long snapshot) {
/*  35 */     this.snapshot = snapshot;
/*  36 */     this.key = Objects.requireNonNull(key);
/*  37 */     this.value = Objects.requireNonNull(value);
/*     */   }
/*     */   public K getKey() {
/*  40 */     return this.key;
/*     */   }
/*     */   public V getValue() {
/*  43 */     return this.value;
/*     */   }
/*     */   public V setValue(V value) {
/*  46 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   public int weight() {
/*  49 */     return 1;
/*     */   }
/*     */   public long expiresAt() {
/*  52 */     return this.snapshot + Long.MAX_VALUE;
/*     */   }
/*     */   public long refreshableAt() {
/*  55 */     return this.snapshot + Long.MAX_VALUE;
/*     */   }
/*     */   public long snapshotAt() {
/*  58 */     return this.snapshot;
/*     */   }
/*     */   public boolean equals(Object o) {
/*  61 */     if (o == this)
/*  62 */       return true; 
/*  63 */     if (!(o instanceof Map.Entry)) {
/*  64 */       return false;
/*     */     }
/*  66 */     Map.Entry<?, ?> entry = (Map.Entry<?, ?>)o;
/*  67 */     return (this.key.equals(entry.getKey()) && this.value.equals(entry.getValue()));
/*     */   }
/*     */   public int hashCode() {
/*  70 */     return this.key.hashCode() ^ this.value.hashCode();
/*     */   }
/*     */   public String toString() {
/*  73 */     return "" + this.key + "=" + this.key;
/*     */   }
/*     */ 
/*     */   
/*     */   public static <K, V> SnapshotEntry<K, V> forEntry(K key, V value) {
/*  78 */     return new SnapshotEntry<>(key, value, 0L);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <K, V> SnapshotEntry<K, V> forEntry(K key, V value, long snapshot, int weight, long expiresAt, long refreshableAt) {
/*  84 */     long unsetTicks = snapshot + Long.MAX_VALUE;
/*     */ 
/*     */ 
/*     */     
/*  88 */     int features = 0x0 | ((refreshableAt == unsetTicks) ? 0 : 4) | ((expiresAt == unsetTicks) ? 0 : 2) | ((weight < 0 || weight == 1) ? 0 : 1);
/*  89 */     switch (features) { case 0:
/*  90 */         return new SnapshotEntry<>(key, value, snapshot);
/*  91 */       case 1: return new WeightedEntry<>(key, value, snapshot, weight);
/*  92 */       case 2: return new ExpirableEntry<>(key, value, snapshot, expiresAt);
/*  93 */       case 3: return new ExpirableWeightedEntry<>(key, value, snapshot, weight, expiresAt);
/*  94 */       case 6: return new RefreshableExpirableEntry<>(key, value, snapshot, expiresAt, refreshableAt); }
/*     */     
/*  96 */     return new CompleteEntry<>(key, value, snapshot, weight, expiresAt, refreshableAt);
/*     */   }
/*     */   
/*     */   static class WeightedEntry<K, V>
/*     */     extends SnapshotEntry<K, V> {
/*     */     final int weight;
/*     */     
/*     */     WeightedEntry(K key, V value, long snapshot, int weight) {
/* 104 */       super(key, value, snapshot);
/* 105 */       this.weight = weight;
/*     */     }
/*     */     public int weight() {
/* 108 */       return this.weight;
/*     */     }
/*     */   }
/*     */   
/*     */   static class ExpirableEntry<K, V> extends SnapshotEntry<K, V> {
/*     */     final long expiresAt;
/*     */     
/*     */     ExpirableEntry(K key, V value, long snapshot, long expiresAt) {
/* 116 */       super(key, value, snapshot);
/* 117 */       this.expiresAt = expiresAt;
/*     */     }
/*     */     public long expiresAt() {
/* 120 */       return this.expiresAt;
/*     */     }
/*     */   }
/*     */   
/*     */   static class ExpirableWeightedEntry<K, V> extends WeightedEntry<K, V> {
/*     */     final long expiresAt;
/*     */     
/*     */     ExpirableWeightedEntry(K key, V value, long snapshot, int weight, long expiresAt) {
/* 128 */       super(key, value, snapshot, weight);
/* 129 */       this.expiresAt = expiresAt;
/*     */     }
/*     */     public long expiresAt() {
/* 132 */       return this.expiresAt;
/*     */     }
/*     */   }
/*     */   
/*     */   static class RefreshableExpirableEntry<K, V> extends ExpirableEntry<K, V> {
/*     */     final long refreshableAt;
/*     */     
/*     */     RefreshableExpirableEntry(K key, V value, long snapshot, long expiresAt, long refreshableAt) {
/* 140 */       super(key, value, snapshot, expiresAt);
/* 141 */       this.refreshableAt = refreshableAt;
/*     */     }
/*     */     public long refreshableAt() {
/* 144 */       return this.refreshableAt;
/*     */     }
/*     */   }
/*     */   
/*     */   static final class CompleteEntry<K, V> extends ExpirableWeightedEntry<K, V> {
/*     */     final long refreshableAt;
/*     */     
/*     */     CompleteEntry(K key, V value, long snapshot, int weight, long expiresAt, long refreshableAt) {
/* 152 */       super(key, value, snapshot, weight, expiresAt);
/* 153 */       this.refreshableAt = refreshableAt;
/*     */     }
/*     */     public long refreshableAt() {
/* 156 */       return this.refreshableAt;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\SnapshotEntry.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */