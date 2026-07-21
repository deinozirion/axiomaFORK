/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.funcinterfaces.IntIntFloatConsumer;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import java.util.function.LongFunction;
/*     */ import net.minecraft.class_1923;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Position2dToFloatMap
/*     */ {
/*     */   private final float defaultValue;
/*     */   private final LongFunction<float[]> defaultFunction;
/*     */   private final Long2ObjectMap<float[]> map;
/*  20 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  21 */   private float[] lastChunk = null;
/*     */   
/*     */   public Position2dToFloatMap() {
/*  24 */     this(0.0F);
/*     */   }
/*     */   
/*     */   public Position2dToFloatMap(float defaultValue) {
/*  28 */     this(defaultValue, (Long2ObjectMap<float[]>)new Long2ObjectOpenHashMap());
/*     */   }
/*     */   
/*     */   public Position2dToFloatMap(float defaultValue, Long2ObjectMap<float[]> map) {
/*  32 */     this.defaultValue = defaultValue;
/*  33 */     this.map = map;
/*     */     
/*  35 */     if (defaultValue == 0.0F) {
/*  36 */       this.defaultFunction = (k -> new float[256]);
/*     */     } else {
/*  38 */       this.defaultFunction = (k -> {
/*     */           float[] array = new float[256];
/*     */           Arrays.fill(array, defaultValue);
/*     */           return array;
/*     */         });
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clear() {
/*  47 */     this.map.clear();
/*  48 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  49 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public Position2dToFloatMap copy() {
/*  53 */     Position2dToFloatMap copy = new Position2dToFloatMap(this.defaultValue);
/*  54 */     for (ObjectIterator<Long2ObjectMap.Entry<float[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<float[]> entry = objectIterator.next();
/*  55 */       float[] array = (float[])entry.getValue();
/*  56 */       copy.map.put(entry.getLongKey(), Arrays.copyOf(array, array.length)); }
/*     */     
/*  58 */     return copy;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public Long2ObjectMap<float[]> unsafeGetMap() {
/*  63 */     return this.map;
/*     */   }
/*     */   
/*     */   public float get(int x, int z) {
/*  67 */     int xC = x >> 4;
/*  68 */     int zC = z >> 4;
/*     */     
/*  70 */     float[] array = getChunk(xC, zC);
/*  71 */     if (array == null) return this.defaultValue;
/*     */     
/*  73 */     return array[(x & 0xF) + (z & 0xF) * 16];
/*     */   }
/*     */   
/*     */   public void put(int x, int z, float v) {
/*  77 */     int xC = x >> 4;
/*  78 */     int zC = z >> 4;
/*     */     
/*  80 */     float[] array = getOrCreateChunk(xC, zC);
/*  81 */     array[(x & 0xF) + (z & 0xF) * 16] = v;
/*     */   }
/*     */   
/*     */   public float add(int x, int z, float v) {
/*  85 */     if (v == 0.0F) return get(x, z);
/*     */     
/*  87 */     int xC = x >> 4;
/*  88 */     int zC = z >> 4;
/*     */     
/*  90 */     float[] array = getOrCreateChunk(xC, zC);
/*  91 */     array[(x & 0xF) + (z & 0xF) * 16] = array[(x & 0xF) + (z & 0xF) * 16] + v; return array[(x & 0xF) + (z & 0xF) * 16] + v;
/*     */   }
/*     */   
/*     */   public boolean min(int x, int z, float v) {
/*  95 */     int xC = x >> 4;
/*  96 */     int zC = z >> 4;
/*     */     
/*  98 */     float[] array = getOrCreateChunk(xC, zC);
/*  99 */     int index = (x & 0xF) + (z & 0xF) * 16;
/*     */     
/* 101 */     if (v < array[index]) {
/* 102 */       array[index] = v;
/* 103 */       return true;
/*     */     } 
/* 105 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean max(int x, int z, float v) {
/* 111 */     int xC = x >> 4;
/* 112 */     int zC = z >> 4;
/*     */     
/* 114 */     float[] array = getOrCreateChunk(xC, zC);
/* 115 */     int index = (x & 0xF) + (z & 0xF) * 16;
/*     */     
/* 117 */     if (v > array[index]) {
/* 118 */       array[index] = v;
/* 119 */       return true;
/*     */     } 
/* 121 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachEntry(IntIntFloatConsumer consumer) {
/* 126 */     for (ObjectIterator<Long2ObjectMap.Entry<float[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<float[]> entry = objectIterator.next();
/* 127 */       int cx = class_1923.method_8325(entry.getLongKey()) * 16;
/* 128 */       int cz = class_1923.method_8332(entry.getLongKey()) * 16;
/*     */       
/* 130 */       int index = 0;
/* 131 */       for (int z = 0; z < 16; z++) {
/* 132 */         for (int x = 0; x < 16; x++) {
/* 133 */           float v = ((float[])entry.getValue())[index++];
/* 134 */           if (v != this.defaultValue) {
/* 135 */             consumer.accept(cx + x, cz + z, v);
/*     */           }
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public class_1923 getLastChunk() {
/* 143 */     if (this.lastChunk != null && this.lastChunkPos != PositionUtils.MIN_POSITION_LONG)
/* 144 */       return new class_1923(this.lastChunkPos); 
/* 145 */     if (!this.map.isEmpty()) {
/* 146 */       return new class_1923(this.map.keySet().iterator().nextLong());
/*     */     }
/* 148 */     return new class_1923(0, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getChunk(int xC, int zC) {
/* 153 */     return getChunk(class_1923.method_8331(xC, zC));
/*     */   }
/*     */   
/*     */   public float[] getChunk(long pos) {
/* 157 */     if (this.lastChunkPos != pos) {
/* 158 */       float[] chunk = (float[])this.map.get(pos);
/* 159 */       this.lastChunkPos = pos;
/* 160 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 163 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public float[] getOrCreateChunk(int xC, int zC) {
/* 167 */     return getOrCreateChunk(class_1923.method_8331(xC, zC));
/*     */   }
/*     */   
/*     */   public float[] getOrCreateChunk(long pos) {
/* 171 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 172 */       float[] chunk = (float[])this.map.computeIfAbsent(pos, this.defaultFunction);
/* 173 */       this.lastChunkPos = pos;
/* 174 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 177 */     return this.lastChunk;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\Position2dToFloatMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */