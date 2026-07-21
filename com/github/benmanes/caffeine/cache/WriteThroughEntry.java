/*    */ package com.github.benmanes.caffeine.cache;
/*    */ 
/*    */ import java.util.AbstractMap;
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.ConcurrentMap;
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
/*    */ final class WriteThroughEntry<K, V>
/*    */   extends AbstractMap.SimpleEntry<K, V>
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   private final ConcurrentMap<K, V> map;
/*    */   
/*    */   WriteThroughEntry(ConcurrentMap<K, V> map, K key, V value) {
/* 35 */     super(key, value);
/* 36 */     this.map = Objects.<ConcurrentMap<K, V>>requireNonNull(map);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public V setValue(V value) {
/* 46 */     this.map.put(getKey(), value);
/* 47 */     return super.setValue(value);
/*    */   }
/*    */   
/*    */   Object writeReplace() {
/* 51 */     return new AbstractMap.SimpleEntry<>(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\WriteThroughEntry.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */