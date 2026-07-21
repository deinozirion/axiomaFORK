/*    */ package com.github.benmanes.caffeine.cache;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Objects;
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
/*    */ final class BoundedWeigher<K, V>
/*    */   implements Weigher<K, V>, Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 1L;
/*    */   final Weigher<? super K, ? super V> delegate;
/*    */   
/*    */   BoundedWeigher(Weigher<? super K, ? super V> delegate) {
/* 88 */     this.delegate = Objects.<Weigher<? super K, ? super V>>requireNonNull(delegate);
/*    */   }
/*    */ 
/*    */   
/*    */   public int weigh(K key, V value) {
/* 93 */     int weight = this.delegate.weigh(key, value);
/* 94 */     Caffeine.requireArgument((weight >= 0));
/* 95 */     return weight;
/*    */   }
/*    */   
/*    */   Object writeReplace() {
/* 99 */     return this.delegate;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\BoundedWeigher.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */