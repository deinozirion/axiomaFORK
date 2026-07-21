/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.funcinterfaces.IntIntObjectConsumer;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.function.LongFunction;
/*     */ import net.minecraft.class_1923;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Position2dToObjectMap<T>
/*     */ {
/*     */   private final LongFunction<T[]> defaultFunction;
/*     */   private final Long2ObjectMap<T[]> map;
/*  19 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  20 */   private T[] lastChunk = null;
/*     */   
/*     */   public Position2dToObjectMap(LongFunction<T[]> defaultChunkSupplier) {
/*  23 */     this((Long2ObjectMap<T[]>)new Long2ObjectOpenHashMap(), defaultChunkSupplier);
/*     */   }
/*     */   
/*     */   public Position2dToObjectMap(Long2ObjectMap<T[]> map, LongFunction<T[]> defaultChunkSupplier) {
/*  27 */     this.map = map;
/*  28 */     this.defaultFunction = defaultChunkSupplier;
/*     */   }
/*     */   
/*     */   public void clear() {
/*  32 */     this.map.clear();
/*  33 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  34 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public T get(int x, int z) {
/*  38 */     int xC = x >> 4;
/*  39 */     int zC = z >> 4;
/*     */     
/*  41 */     T[] array = getChunk(xC, zC);
/*  42 */     if (array == null) return null;
/*     */     
/*  44 */     return array[(x & 0xF) + (z & 0xF) * 16];
/*     */   }
/*     */   
/*     */   public void put(int x, int z, T v) {
/*  48 */     int xC = x >> 4;
/*  49 */     int zC = z >> 4;
/*     */     
/*  51 */     T[] array = getOrCreateChunk(xC, zC);
/*  52 */     array[(x & 0xF) + (z & 0xF) * 16] = v;
/*     */   }
/*     */   
/*     */   public void forEachEntry(IntIntObjectConsumer<T> consumer) {
/*  56 */     for (ObjectIterator<Long2ObjectMap.Entry<T[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<T[]> entry = objectIterator.next();
/*  57 */       int cx = class_1923.method_8325(entry.getLongKey()) * 16;
/*  58 */       int cz = class_1923.method_8332(entry.getLongKey()) * 16;
/*     */       
/*  60 */       int index = 0;
/*  61 */       for (int z = 0; z < 16; z++) {
/*  62 */         for (int x = 0; x < 16; x++) {
/*  63 */           T v = (T)((Object[])entry.getValue())[index++];
/*  64 */           if (v != null) {
/*  65 */             consumer.accept(cx + x, cz + z, v);
/*     */           }
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public class_1923 getLastChunk() {
/*  73 */     if (this.lastChunk != null && this.lastChunkPos != PositionUtils.MIN_POSITION_LONG)
/*  74 */       return new class_1923(this.lastChunkPos); 
/*  75 */     if (!this.map.isEmpty()) {
/*  76 */       return new class_1923(this.map.keySet().iterator().nextLong());
/*     */     }
/*  78 */     return new class_1923(0, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public T[] getChunk(int xC, int zC) {
/*  83 */     return getChunk(class_1923.method_8331(xC, zC));
/*     */   }
/*     */   
/*     */   public T[] getChunk(long pos) {
/*  87 */     if (this.lastChunkPos != pos) {
/*  88 */       T[] chunk = (T[])this.map.get(pos);
/*  89 */       this.lastChunkPos = pos;
/*  90 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/*  93 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public T[] getOrCreateChunk(int xC, int zC) {
/*  97 */     return getOrCreateChunk(class_1923.method_8331(xC, zC));
/*     */   }
/*     */   
/*     */   public T[] getOrCreateChunk(long pos) {
/* 101 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 102 */       T[] chunk = (T[])this.map.computeIfAbsent(pos, this.defaultFunction);
/* 103 */       this.lastChunkPos = pos;
/* 104 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 107 */     return this.lastChunk;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\Position2dToObjectMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */