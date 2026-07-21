/*     */ package com.typesafe.config.impl;
/*     */ 
/*     */ final class BadMap<K, V>
/*     */ {
/*     */   private final int size;
/*     */   private final Entry[] entries;
/*     */   
/*     */   static final class Entry
/*     */   {
/*     */     final int hash;
/*     */     final Object key;
/*     */     final Object value;
/*     */     final Entry next;
/*     */     
/*     */     Entry(int hash, Object k, Object v, Entry next) {
/*  16 */       this.hash = hash;
/*  17 */       this.key = k;
/*  18 */       this.value = v;
/*  19 */       this.next = next;
/*     */     }
/*     */     
/*     */     Object find(Object k) {
/*  23 */       if (this.key.equals(k))
/*  24 */         return this.value; 
/*  25 */       if (this.next != null) {
/*  26 */         return this.next.find(k);
/*     */       }
/*  28 */       return null;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  35 */   private static final Entry[] emptyEntries = new Entry[0];
/*     */   
/*     */   BadMap() {
/*  38 */     this(0, emptyEntries);
/*     */   }
/*     */   
/*     */   private BadMap(int size, Entry[] entries) {
/*  42 */     this.size = size;
/*  43 */     this.entries = entries;
/*     */   }
/*     */   BadMap<K, V> copyingPut(K k, V v) {
/*     */     Entry[] newEntries;
/*  47 */     int newSize = this.size + 1;
/*     */     
/*  49 */     if (newSize > this.entries.length) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  54 */       newEntries = new Entry[nextPrime(newSize * 2 - 1)];
/*     */     } else {
/*  56 */       newEntries = new Entry[this.entries.length];
/*     */     } 
/*     */     
/*  59 */     if (newEntries.length == this.entries.length) {
/*  60 */       System.arraycopy(this.entries, 0, newEntries, 0, this.entries.length);
/*     */     } else {
/*  62 */       rehash(this.entries, newEntries);
/*     */     } 
/*     */     
/*  65 */     int hash = Math.abs(k.hashCode());
/*  66 */     store(newEntries, hash, k, v);
/*  67 */     return new BadMap(newSize, newEntries);
/*     */   }
/*     */   
/*     */   private static <K, V> void store(Entry[] entries, int hash, K k, V v) {
/*  71 */     int i = hash % entries.length;
/*  72 */     Entry old = entries[i];
/*  73 */     entries[i] = new Entry(hash, k, v, old);
/*     */   }
/*     */   
/*     */   private static void store(Entry[] entries, Entry e) {
/*  77 */     int i = e.hash % entries.length;
/*  78 */     Entry old = entries[i];
/*  79 */     if (old == null && e.next == null) {
/*     */       
/*  81 */       entries[i] = e;
/*     */     } else {
/*     */       
/*  84 */       entries[i] = new Entry(e.hash, e.key, e.value, old);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void rehash(Entry[] src, Entry[] dest) {
/*  89 */     for (Entry entry : src) {
/*     */       
/*  91 */       while (entry != null) {
/*  92 */         store(dest, entry);
/*  93 */         entry = entry.next;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   V get(K k) {
/* 100 */     if (this.entries.length == 0) {
/* 101 */       return null;
/*     */     }
/* 103 */     int hash = Math.abs(k.hashCode());
/* 104 */     int i = hash % this.entries.length;
/* 105 */     Entry e = this.entries[i];
/* 106 */     if (e == null) {
/* 107 */       return null;
/*     */     }
/* 109 */     return (V)e.find(k);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 114 */   private static final int[] primes = new int[] { 2, 5, 11, 17, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103, 107, 109, 113, 127, 131, 137, 139, 149, 151, 157, 163, 167, 173, 179, 181, 191, 193, 197, 199, 211, 223, 227, 229, 233, 239, 241, 251, 257, 263, 269, 271, 277, 281, 283, 293, 307, 311, 313, 317, 331, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397, 401, 409, 419, 421, 431, 433, 439, 443, 449, 457, 461, 463, 467, 479, 487, 491, 499, 503, 509, 521, 523, 541, 547, 557, 563, 569, 571, 577, 587, 593, 599, 601, 607, 613, 617, 619, 631, 641, 643, 647, 653, 659, 661, 673, 677, 683, 691, 701, 709, 719, 727, 733, 739, 743, 751, 757, 761, 769, 773, 787, 797, 809, 811, 821, 823, 827, 829, 839, 853, 857, 859, 863, 877, 881, 883, 887, 907, 911, 919, 929, 937, 941, 947, 953, 967, 971, 977, 983, 991, 997, 1009, 2053, 3079, 4057, 7103, 10949, 16069, 32609, 65867, 104729 };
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
/*     */   private static int nextPrime(int i) {
/* 130 */     for (int p : primes) {
/* 131 */       if (p > i) {
/* 132 */         return p;
/*     */       }
/*     */     } 
/* 135 */     return primes[primes.length - 1];
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\typesafe\config\impl\BadMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */