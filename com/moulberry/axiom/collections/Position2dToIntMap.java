/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.funcinterfaces.TriIntPredicate;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import java.util.function.LongFunction;
/*     */ import net.minecraft.class_1923;
/*     */ 
/*     */ 
/*     */ public class Position2dToIntMap
/*     */ {
/*     */   private final int defaultValue;
/*     */   private final LongFunction<int[]> defaultFunction;
/*     */   private final Long2ObjectMap<int[]> map;
/*  19 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  20 */   private int[] lastChunk = null;
/*     */   
/*     */   public Position2dToIntMap() {
/*  23 */     this(0);
/*     */   }
/*     */   
/*     */   public Position2dToIntMap(int defaultValue) {
/*  27 */     this(defaultValue, (Long2ObjectMap<int[]>)new Long2ObjectOpenHashMap());
/*     */   }
/*     */   
/*     */   public Position2dToIntMap(int defaultValue, Long2ObjectMap<int[]> map) {
/*  31 */     this.defaultValue = defaultValue;
/*  32 */     this.map = map;
/*     */     
/*  34 */     if (defaultValue == 0) {
/*  35 */       this.defaultFunction = (k -> new int[256]);
/*     */     } else {
/*  37 */       this.defaultFunction = (k -> {
/*     */           int[] array = new int[256];
/*     */           Arrays.fill(array, defaultValue);
/*     */           return array;
/*     */         });
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clear() {
/*  46 */     this.map.clear();
/*  47 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  48 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public Position2dToIntMap copy() {
/*  52 */     Position2dToIntMap copy = new Position2dToIntMap(this.defaultValue);
/*  53 */     for (ObjectIterator<Long2ObjectMap.Entry<int[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<int[]> entry = objectIterator.next();
/*  54 */       int[] array = (int[])entry.getValue();
/*  55 */       copy.map.put(entry.getLongKey(), Arrays.copyOf(array, array.length)); }
/*     */     
/*  57 */     return copy;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public Long2ObjectMap<int[]> unsafeGetMap() {
/*  62 */     return this.map;
/*     */   }
/*     */   
/*     */   public int get(int x, int z) {
/*  66 */     int xC = x >> 4;
/*  67 */     int zC = z >> 4;
/*     */     
/*  69 */     int[] array = getChunk(xC, zC);
/*  70 */     if (array == null) return this.defaultValue;
/*     */     
/*  72 */     return array[(x & 0xF) + (z & 0xF) * 16];
/*     */   }
/*     */   
/*     */   public void put(int x, int z, int v) {
/*  76 */     int xC = x >> 4;
/*  77 */     int zC = z >> 4;
/*     */     
/*  79 */     int[] array = getOrCreateChunk(xC, zC);
/*  80 */     array[(x & 0xF) + (z & 0xF) * 16] = v;
/*     */   }
/*     */   
/*     */   public int add(int x, int z, int v) {
/*  84 */     if (v == 0) return get(x, z);
/*     */     
/*  86 */     int xC = x >> 4;
/*  87 */     int zC = z >> 4;
/*     */     
/*  89 */     int[] array = getOrCreateChunk(xC, zC);
/*  90 */     array[(x & 0xF) + (z & 0xF) * 16] = array[(x & 0xF) + (z & 0xF) * 16] + v; return array[(x & 0xF) + (z & 0xF) * 16] + v;
/*     */   }
/*     */ 
/*     */   
/*     */   public int binaryAnd(int x, int z, int v) {
/*  95 */     int xC = x >> 4;
/*  96 */     int zC = z >> 4;
/*     */     
/*  98 */     int[] array = getOrCreateChunk(xC, zC);
/*  99 */     array[(x & 0xF) + (z & 0xF) * 16] = array[(x & 0xF) + (z & 0xF) * 16] & v; return array[(x & 0xF) + (z & 0xF) * 16] & v;
/*     */   }
/*     */   
/*     */   public boolean min(int x, int z, int v) {
/* 103 */     int xC = x >> 4;
/* 104 */     int zC = z >> 4;
/*     */     
/* 106 */     int[] array = getOrCreateChunk(xC, zC);
/* 107 */     int index = (x & 0xF) + (z & 0xF) * 16;
/*     */     
/* 109 */     if (v < array[index]) {
/* 110 */       array[index] = v;
/* 111 */       return true;
/*     */     } 
/* 113 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean max(int x, int z, int v) {
/* 118 */     int xC = x >> 4;
/* 119 */     int zC = z >> 4;
/*     */     
/* 121 */     int[] array = getOrCreateChunk(xC, zC);
/* 122 */     int index = (x & 0xF) + (z & 0xF) * 16;
/*     */     
/* 124 */     if (v > array[index]) {
/* 125 */       array[index] = v;
/* 126 */       return true;
/*     */     } 
/* 128 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachEntry(TriIntConsumer consumer) {
/* 133 */     for (ObjectIterator<Long2ObjectMap.Entry<int[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<int[]> entry = objectIterator.next();
/* 134 */       int cx = class_1923.method_8325(entry.getLongKey()) * 16;
/* 135 */       int cz = class_1923.method_8332(entry.getLongKey()) * 16;
/*     */       
/* 137 */       int index = 0;
/* 138 */       for (int z = 0; z < 16; z++) {
/* 139 */         for (int x = 0; x < 16; x++) {
/* 140 */           int v = ((int[])entry.getValue())[index++];
/* 141 */           if (v != this.defaultValue) {
/* 142 */             consumer.accept(cx + x, cz + z, v);
/*     */           }
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean removeIf(TriIntPredicate predicate) {
/* 150 */     boolean modified = false;
/*     */     
/* 152 */     for (ObjectIterator<Long2ObjectMap.Entry<int[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<int[]> entry = objectIterator.next();
/* 153 */       int cx = class_1923.method_8325(entry.getLongKey()) * 16;
/* 154 */       int cz = class_1923.method_8332(entry.getLongKey()) * 16;
/*     */       
/* 156 */       int index = 0;
/* 157 */       for (int z = 0; z < 16; z++) {
/* 158 */         for (int x = 0; x < 16; x++) {
/* 159 */           int[] array = (int[])entry.getValue();
/* 160 */           int v = array[index];
/* 161 */           if (v != this.defaultValue && 
/* 162 */             predicate.test(cx + x, cz + z, v)) {
/* 163 */             array[index] = this.defaultValue;
/* 164 */             modified = true;
/*     */           } 
/*     */           
/* 167 */           index++;
/*     */         } 
/*     */       }  }
/*     */ 
/*     */     
/* 172 */     return modified;
/*     */   }
/*     */   
/*     */   public class_1923 getLastChunk() {
/* 176 */     if (this.lastChunk != null && this.lastChunkPos != PositionUtils.MIN_POSITION_LONG)
/* 177 */       return new class_1923(this.lastChunkPos); 
/* 178 */     if (!this.map.isEmpty()) {
/* 179 */       return new class_1923(this.map.keySet().iterator().nextLong());
/*     */     }
/* 181 */     return new class_1923(0, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int[] getChunk(int xC, int zC) {
/* 186 */     return getChunk(class_1923.method_8331(xC, zC));
/*     */   }
/*     */   
/*     */   public int[] getChunk(long pos) {
/* 190 */     if (this.lastChunkPos != pos) {
/* 191 */       int[] chunk = (int[])this.map.get(pos);
/* 192 */       this.lastChunkPos = pos;
/* 193 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 196 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public int[] getOrCreateChunk(int xC, int zC) {
/* 200 */     return getOrCreateChunk(class_1923.method_8331(xC, zC));
/*     */   }
/*     */   
/*     */   public int[] getOrCreateChunk(long pos) {
/* 204 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 205 */       int[] chunk = (int[])this.map.computeIfAbsent(pos, this.defaultFunction);
/* 206 */       this.lastChunkPos = pos;
/* 207 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 210 */     return this.lastChunk;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\Position2dToIntMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */