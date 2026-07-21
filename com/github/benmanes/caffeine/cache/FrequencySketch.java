/*     */ package com.github.benmanes.caffeine.cache;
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
/*     */ final class FrequencySketch<E>
/*     */ {
/*     */   static final long RESET_MASK = 8608480567731124087L;
/*     */   static final long ONE_MASK = 1229782938247303441L;
/*     */   int sampleSize;
/*     */   int blockMask;
/*     */   long[] table;
/*     */   int size;
/*     */   
/*     */   public void ensureCapacity(long maximumSize) {
/*  86 */     Caffeine.requireArgument((maximumSize >= 0L));
/*  87 */     int maximum = (int)Math.min(maximumSize, 1073741823L);
/*  88 */     if (this.table != null && this.table.length >= maximum) {
/*     */       return;
/*     */     }
/*     */     
/*  92 */     this.table = new long[Math.max(Caffeine.ceilingPowerOfTwo(maximum), 8)];
/*  93 */     this.sampleSize = (maximumSize == 0L) ? 10 : (10 * maximum);
/*  94 */     this.blockMask = (this.table.length >>> 3) - 1;
/*  95 */     if (this.sampleSize <= 0) {
/*  96 */       this.sampleSize = Integer.MAX_VALUE;
/*     */     }
/*  98 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isNotInitialized() {
/* 106 */     return (this.table == null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int frequency(E e) {
/* 117 */     if (isNotInitialized()) {
/* 118 */       return 0;
/*     */     }
/*     */     
/* 121 */     int[] count = new int[4];
/* 122 */     int blockHash = spread(e.hashCode());
/* 123 */     int counterHash = rehash(blockHash);
/* 124 */     int block = (blockHash & this.blockMask) << 3;
/* 125 */     for (int i = 0; i < 4; i++) {
/* 126 */       int h = counterHash >>> i << 3;
/* 127 */       int index = h >>> 1 & 0xF;
/* 128 */       int offset = h & 0x1;
/* 129 */       count[i] = (int)(this.table[block + offset + (i << 1)] >>> index << 2 & 0xFL);
/*     */     } 
/* 131 */     return Math.min(Math.min(count[0], count[1]), Math.min(count[2], count[3]));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void increment(E e) {
/* 143 */     if (isNotInitialized()) {
/*     */       return;
/*     */     }
/*     */     
/* 147 */     int[] index = new int[8];
/* 148 */     int blockHash = spread(e.hashCode());
/* 149 */     int counterHash = rehash(blockHash);
/* 150 */     int block = (blockHash & this.blockMask) << 3;
/* 151 */     for (int i = 0; i < 4; i++) {
/* 152 */       int h = counterHash >>> i << 3;
/* 153 */       index[i] = h >>> 1 & 0xF;
/* 154 */       int offset = h & 0x1;
/* 155 */       index[i + 4] = block + offset + (i << 1);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     int j = incrementAt(index[4], index[0]) | incrementAt(index[5], index[1]) | incrementAt(index[6], index[2]) | incrementAt(index[7], index[3]);
/*     */     
/* 163 */     if (j != 0 && ++this.size == this.sampleSize) {
/* 164 */       reset();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   int spread(int x) {
/* 170 */     x ^= x >>> 17;
/* 171 */     x *= -312814405;
/* 172 */     x ^= x >>> 11;
/* 173 */     x *= -1404298415;
/* 174 */     x ^= x >>> 15;
/* 175 */     return x;
/*     */   }
/*     */ 
/*     */   
/*     */   int rehash(int x) {
/* 180 */     x *= 830770091;
/* 181 */     x ^= x >>> 14;
/* 182 */     return x;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean incrementAt(int i, int j) {
/* 193 */     int offset = j << 2;
/* 194 */     long mask = 15L << offset;
/* 195 */     if ((this.table[i] & mask) != mask) {
/* 196 */       this.table[i] = this.table[i] + (1L << offset);
/* 197 */       return true;
/*     */     } 
/* 199 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   void reset() {
/* 204 */     int count = 0;
/* 205 */     for (int i = 0; i < this.table.length; i++) {
/* 206 */       count += Long.bitCount(this.table[i] & 0x1111111111111111L);
/* 207 */       this.table[i] = this.table[i] >>> 1L & 0x7777777777777777L;
/*     */     } 
/* 209 */     this.size = this.size - (count >>> 2) >>> 1;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\benmanes\caffeine\cache\FrequencySketch.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */