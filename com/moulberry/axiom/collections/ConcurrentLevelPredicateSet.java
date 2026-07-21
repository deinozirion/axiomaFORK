/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.util.concurrent.locks.StampedLock;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConcurrentLevelPredicateSet
/*     */ {
/*     */   private final StampedLock lock;
/*     */   private final Long2ObjectMap<short[]> map;
/*     */   private final class_1937 level;
/*     */   private final Predicate<class_2680> predicate;
/*  23 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  24 */   private short[] lastChunk = null;
/*     */   
/*     */   public ConcurrentLevelPredicateSet(class_1937 level, Predicate<class_2680> predicate) {
/*  27 */     this.lock = new StampedLock();
/*  28 */     this.map = (Long2ObjectMap<short[]>)new Long2ObjectOpenHashMap();
/*  29 */     this.level = level;
/*  30 */     this.predicate = predicate;
/*     */   }
/*     */   
/*     */   public ConcurrentLevelPredicateSet(ConcurrentLevelPredicateSet other) {
/*  34 */     this.lock = other.lock;
/*  35 */     this.map = other.map;
/*  36 */     this.level = other.level;
/*  37 */     this.predicate = other.predicate;
/*  38 */     this.lastChunkPos = other.lastChunkPos;
/*  39 */     this.lastChunk = other.lastChunk;
/*     */   }
/*     */   
/*     */   private short[] computeForSection(int cx, int cy, int cz) {
/*  43 */     short[] array = new short[256];
/*     */     
/*  45 */     class_2818 chunk = this.level.method_8497(cx, cz);
/*  46 */     int sectionIndex = chunk.method_31603(cy);
/*  47 */     if (sectionIndex < 0 || sectionIndex >= chunk.method_32890()) return array;
/*     */     
/*  49 */     class_2826 section = chunk.method_38259(sectionIndex);
/*  50 */     class_2841<class_2680> blocks = section.method_12265();
/*     */     
/*  52 */     int index = 0;
/*  53 */     for (int z = 0; z < 16; z++) {
/*  54 */       for (int y = 0; y < 16; y++) {
/*  55 */         short v = 0;
/*  56 */         for (int x = 0; x < 16; x++) {
/*  57 */           if (this.predicate.test((class_2680)blocks.method_12321(x, y, z))) {
/*  58 */             v = (short)(v | 1 << x);
/*     */           }
/*     */         } 
/*  61 */         array[index++] = v;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  66 */     return array;
/*     */   }
/*     */   
/*     */   public boolean contains(int x, int y, int z) {
/*  70 */     int xC = x >> 4;
/*  71 */     int yC = y >> 4;
/*  72 */     int zC = z >> 4;
/*     */     
/*  74 */     short[] array = getOrCreateChunk(xC, yC, zC);
/*  75 */     int offset = (y & 0xF) + (z & 0xF) * 16;
/*  76 */     int bit = 1 << (x & 0xF);
/*     */     
/*  78 */     return ((array[offset] & bit) != 0);
/*     */   }
/*     */   
/*     */   public short[] getOrCreateChunk(int cx, int cy, int cz) {
/*  82 */     long pos = class_2338.method_10064(cx, cy, cz);
/*     */     
/*  84 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/*  85 */       short[] chunk = null;
/*     */       
/*  87 */       long stamp = this.lock.tryOptimisticRead();
/*  88 */       if (stamp != 0L) chunk = (short[])this.map.get(pos); 
/*  89 */       if (!this.lock.validate(stamp)) {
/*  90 */         stamp = this.lock.readLock();
/*     */         
/*     */         try {
/*  93 */           chunk = (short[])this.map.get(pos);
/*     */         } finally {
/*  95 */           this.lock.unlockRead(stamp);
/*     */         } 
/*     */       } 
/*     */       
/*  99 */       if (chunk == null) {
/* 100 */         chunk = computeForSection(cx, cy, cz);
/* 101 */         stamp = this.lock.writeLock();
/*     */         try {
/* 103 */           this.map.put(pos, chunk);
/*     */         } finally {
/* 105 */           this.lock.unlockWrite(stamp);
/*     */         } 
/*     */       } 
/*     */       
/* 109 */       this.lastChunkPos = pos;
/* 110 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 113 */     return this.lastChunk;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\ConcurrentLevelPredicateSet.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */