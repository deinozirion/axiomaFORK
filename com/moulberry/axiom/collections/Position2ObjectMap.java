/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import java.util.function.LongFunction;
/*     */ import net.minecraft.class_2338;
/*     */ 
/*     */ 
/*     */ public class Position2ObjectMap<T>
/*     */ {
/*     */   private final LongFunction<T[]> defaultChunkSupplier;
/*  17 */   private final Long2ObjectMap<T[]> map = (Long2ObjectMap<T[]>)new Long2ObjectOpenHashMap();
/*     */   
/*  19 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  20 */   private T[] lastChunk = null;
/*     */   
/*     */   public Position2ObjectMap(LongFunction<T[]> defaultChunkSupplier) {
/*  23 */     this.defaultChunkSupplier = defaultChunkSupplier;
/*     */   }
/*     */   
/*     */   public void clear() {
/*  27 */     this.map.clear();
/*  28 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  29 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public T get(int x, int y, int z) {
/*  33 */     int xC = x >> 4;
/*  34 */     int yC = y >> 4;
/*  35 */     int zC = z >> 4;
/*     */     
/*  37 */     T[] array = getChunk(xC, yC, zC);
/*  38 */     if (array == null) return null;
/*     */     
/*  40 */     return array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16];
/*     */   }
/*     */   
/*     */   public T getOrCreate(int x, int y, int z) {
/*  44 */     int xC = x >> 4;
/*  45 */     int yC = y >> 4;
/*  46 */     int zC = z >> 4;
/*     */     
/*  48 */     T[] array = getOrCreateChunk(xC, yC, zC);
/*  49 */     return array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16];
/*     */   }
/*     */   
/*     */   public void put(int x, int y, int z, T v) {
/*  53 */     int xC = x >> 4;
/*  54 */     int yC = y >> 4;
/*  55 */     int zC = z >> 4;
/*     */     
/*  57 */     T[] array = getOrCreateChunk(xC, yC, zC);
/*  58 */     array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] = v;
/*     */   }
/*     */   
/*     */   public T getAndPut(int x, int y, int z, T v) {
/*  62 */     int xC = x >> 4;
/*  63 */     int yC = y >> 4;
/*  64 */     int zC = z >> 4;
/*     */     
/*  66 */     T[] array = getOrCreateChunk(xC, yC, zC);
/*  67 */     int index = (x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16;
/*     */     
/*  69 */     T old = array[index];
/*  70 */     array[index] = v;
/*  71 */     return old;
/*     */   }
/*     */   
/*     */   public void forEachChunk(PositionConsumer<T[]> consumer) {
/*  75 */     for (ObjectIterator<Long2ObjectMap.Entry<T[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<T[]> entry = objectIterator.next();
/*  76 */       int cx = class_2338.method_10061(entry.getLongKey());
/*  77 */       int cy = class_2338.method_10071(entry.getLongKey());
/*  78 */       int cz = class_2338.method_10083(entry.getLongKey());
/*  79 */       consumer.accept(cx, cy, cz, (T[])entry.getValue()); }
/*     */   
/*     */   }
/*     */   
/*     */   public void forEachEntry(PositionConsumer<T> consumer) {
/*  84 */     for (ObjectIterator<Long2ObjectMap.Entry<T[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<T[]> entry = objectIterator.next();
/*  85 */       int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/*  86 */       int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/*  87 */       int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/*     */       
/*  89 */       int index = 0;
/*  90 */       for (int z = 0; z < 16; z++) {
/*  91 */         for (int y = 0; y < 16; y++) {
/*  92 */           for (int x = 0; x < 16; x++) {
/*  93 */             T t = (T)((Object[])entry.getValue())[index++];
/*  94 */             if (t != null) {
/*  95 */               consumer.accept(cx + x, cy + y, cz + z, t);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public void mergeAllFrom(Position2ObjectMap<T> other, LongSet keys) {
/* 104 */     keys.forEach(value -> {
/*     */           T[] currentChunk = (T[])this.map.computeIfAbsent(value, this.defaultChunkSupplier);
/*     */           T[] otherChunk = other.getChunk(value);
/*     */           if (otherChunk != null)
/*     */             for (int i = 0; i < otherChunk.length; i++) {
/*     */               T t = otherChunk[i];
/*     */               if (t != null) {
/*     */                 currentChunk[i] = t;
/*     */               }
/*     */             }  
/*     */         });
/*     */   }
/*     */   
/*     */   public Position2ObjectMap<T> copy() {
/* 118 */     Position2ObjectMap<T> newMap = new Position2ObjectMap(this.defaultChunkSupplier);
/* 119 */     for (ObjectIterator<Long2ObjectMap.Entry<T[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<T[]> entry = objectIterator.next();
/* 120 */       newMap.putChunk(entry.getLongKey(), Arrays.copyOf((T[])entry.getValue(), ((Object[])entry.getValue()).length)); }
/*     */     
/* 122 */     return newMap;
/*     */   }
/*     */   
/*     */   public LongSet calculateChunksChanged(Position2ObjectMap<T> other) {
/* 126 */     LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/*     */     
/* 128 */     for (ObjectIterator<Long2ObjectMap.Entry<T[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<T[]> entry = objectIterator.next();
/* 129 */       T[] otherArray = other.getChunk(entry.getLongKey());
/* 130 */       T[] thisArray = (T[])entry.getValue();
/*     */       
/* 132 */       if (!Arrays.equals((Object[])otherArray, (Object[])thisArray)) {
/* 133 */         longOpenHashSet.add(entry.getLongKey());
/*     */       } }
/*     */ 
/*     */     
/* 137 */     return (LongSet)longOpenHashSet;
/*     */   }
/*     */   
/*     */   public LongSet chunkKeySet() {
/* 141 */     return this.map.keySet();
/*     */   }
/*     */   
/*     */   public void putChunk(int xC, int yC, int zC, T[] array) {
/* 145 */     putChunk(class_2338.method_10064(xC, yC, zC), array);
/*     */   }
/*     */   
/*     */   public void putChunk(long pos, T[] array) {
/* 149 */     this.map.put(pos, array);
/* 150 */     if (this.lastChunkPos == pos) {
/* 151 */       this.lastChunk = array;
/*     */     }
/*     */   }
/*     */   
/*     */   public T[] getChunk(int xC, int yC, int zC) {
/* 156 */     return getChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public T[] getChunk(long pos) {
/* 160 */     if (this.lastChunkPos != pos) {
/* 161 */       T[] chunk = (T[])this.map.get(pos);
/* 162 */       this.lastChunkPos = pos;
/* 163 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 166 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public T[] getOrCreateChunk(int xC, int yC, int zC) {
/* 170 */     return getOrCreateChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public T[] getOrCreateChunk(long pos) {
/* 174 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 175 */       T[] chunk = (T[])this.map.computeIfAbsent(pos, this.defaultChunkSupplier);
/* 176 */       this.lastChunkPos = pos;
/* 177 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 180 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public T[] removeChunk(int xC, int yC, int zC) {
/* 184 */     return removeChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public T[] removeChunk(long pos) {
/* 188 */     T[] values = (T[])this.map.remove(pos);
/*     */     
/* 190 */     if (this.lastChunkPos == pos) {
/* 191 */       this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/* 192 */       this.lastChunk = null;
/*     */     } 
/*     */     
/* 195 */     return values;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\Position2ObjectMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */