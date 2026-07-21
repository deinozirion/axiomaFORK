/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import java.util.function.LongFunction;
/*     */ import net.minecraft.class_2338;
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
/*     */ public class Position2FloatMap
/*     */ {
/*     */   private final float defaultValue;
/*     */   private final LongFunction<float[]> defaultFunction;
/*  25 */   private final Long2ObjectMap<float[]> map = (Long2ObjectMap<float[]>)new Long2ObjectOpenHashMap();
/*     */   
/*  27 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  28 */   private float[] lastChunk = null;
/*     */   
/*     */   public Position2FloatMap() {
/*  31 */     this(0.0F);
/*     */   }
/*     */   
/*     */   public Position2FloatMap(float defaultValue) {
/*  35 */     this.defaultValue = defaultValue;
/*     */     
/*  37 */     if (defaultValue == 0.0F) {
/*  38 */       this.defaultFunction = (k -> new float[4096]);
/*     */     } else {
/*  40 */       this.defaultFunction = (k -> {
/*     */           float[] array = new float[4096];
/*     */           Arrays.fill(array, defaultValue);
/*     */           return array;
/*     */         });
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clear() {
/*  49 */     this.map.clear();
/*  50 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  51 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public float get(int x, int y, int z) {
/*  55 */     int xC = x >> 4;
/*  56 */     int yC = y >> 4;
/*  57 */     int zC = z >> 4;
/*     */     
/*  59 */     float[] array = getChunk(xC, yC, zC);
/*  60 */     if (array == null) return this.defaultValue;
/*     */     
/*  62 */     return array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16];
/*     */   }
/*     */   
/*     */   public void put(int x, int y, int z, float v) {
/*  66 */     int xC = x >> 4;
/*  67 */     int yC = y >> 4;
/*  68 */     int zC = z >> 4;
/*     */     
/*  70 */     float[] array = getOrCreateChunk(xC, yC, zC);
/*  71 */     array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] = v;
/*     */   }
/*     */   
/*     */   public float add(int x, int y, int z, float v) {
/*  75 */     int xC = x >> 4;
/*  76 */     int yC = y >> 4;
/*  77 */     int zC = z >> 4;
/*     */     
/*  79 */     float[] array = getOrCreateChunk(xC, yC, zC);
/*  80 */     array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] = array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] + v; return array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] + v;
/*     */   }
/*     */   
/*     */   public boolean min(int x, int y, int z, float v) {
/*  84 */     int xC = x >> 4;
/*  85 */     int yC = y >> 4;
/*  86 */     int zC = z >> 4;
/*     */     
/*  88 */     float[] array = getOrCreateChunk(xC, yC, zC);
/*  89 */     int index = (x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16;
/*     */     
/*  91 */     if (v < array[index]) {
/*  92 */       array[index] = v;
/*  93 */       return true;
/*     */     } 
/*  95 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean max(int x, int y, int z, float v) {
/* 100 */     int xC = x >> 4;
/* 101 */     int yC = y >> 4;
/* 102 */     int zC = z >> 4;
/*     */     
/* 104 */     float[] array = getOrCreateChunk(xC, yC, zC);
/* 105 */     int index = (x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16;
/*     */     
/* 107 */     if (v > array[index]) {
/* 108 */       array[index] = v;
/* 109 */       return true;
/*     */     } 
/* 111 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void addAll(Position2FloatMap other) {
/* 117 */     for (ObjectIterator<Long2ObjectMap.Entry<float[]>> objectIterator = other.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<float[]> entry = objectIterator.next();
/* 118 */       long pos = entry.getLongKey();
/* 119 */       float[] otherArray = (float[])entry.getValue();
/* 120 */       float[] thisArray = (float[])this.map.get(pos);
/* 121 */       if (thisArray == null) {
/* 122 */         this.map.put(pos, otherArray); continue;
/*     */       } 
/* 124 */       for (int i = 0; i < 4096; i++) {
/* 125 */         thisArray[i] = thisArray[i] + otherArray[i];
/*     */       } }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachEntry(EntryConsumer consumer) {
/* 132 */     for (ObjectIterator<Long2ObjectMap.Entry<float[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<float[]> entry = objectIterator.next();
/* 133 */       int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/* 134 */       int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/* 135 */       int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/*     */       
/* 137 */       float[] array = (float[])entry.getValue();
/* 138 */       int index = 0;
/* 139 */       for (int z = 0; z < 16; z++) {
/* 140 */         for (int y = 0; y < 16; y++) {
/* 141 */           for (int x = 0; x < 16; x++) {
/* 142 */             float v = array[index++];
/* 143 */             if (v != this.defaultValue) {
/* 144 */               consumer.consume(cx + x, cy + y, cz + z, v);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public void forEachEntryUnary(EntryUnary unary) {
/* 153 */     for (ObjectIterator<Long2ObjectMap.Entry<float[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<float[]> entry = objectIterator.next();
/* 154 */       int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/* 155 */       int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/* 156 */       int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/*     */       
/* 158 */       float[] array = (float[])entry.getValue();
/* 159 */       int index = 0;
/* 160 */       for (int z = 0; z < 16; z++) {
/* 161 */         for (int y = 0; y < 16; y++) {
/* 162 */           for (int x = 0; x < 16; x++) {
/* 163 */             float v = array[index];
/* 164 */             if (v != this.defaultValue) {
/* 165 */               array[index] = unary.apply(cx + x, cy + y, cz + z, v);
/*     */             }
/* 167 */             index++;
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public Long2ObjectMap<float[]> unsafeGetRawMap() {
/* 176 */     return this.map;
/*     */   }
/*     */   
/*     */   public float[] getChunk(int xC, int yC, int zC) {
/* 180 */     return getChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public float[] getChunk(long pos) {
/* 184 */     if (this.lastChunkPos != pos) {
/* 185 */       float[] chunk = (float[])this.map.get(pos);
/* 186 */       this.lastChunkPos = pos;
/* 187 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 190 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public float[] getOrCreateChunk(int xC, int yC, int zC) {
/* 194 */     return getOrCreateChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public float[] getOrCreateChunk(long pos) {
/* 198 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 199 */       float[] chunk = (float[])this.map.computeIfAbsent(pos, this.defaultFunction);
/* 200 */       this.lastChunkPos = pos;
/* 201 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 204 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface EntryConsumer {
/*     */     void consume(int param1Int1, int param1Int2, int param1Int3, float param1Float);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface EntryUnary {
/*     */     float apply(int param1Int1, int param1Int2, int param1Int3, float param1Float);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\Position2FloatMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */