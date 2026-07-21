/*    */ package com.moulberry.axiom.collections;
/*    */ 
/*    */ import com.moulberry.axiom.AsyncChunkProvider;
/*    */ import com.moulberry.axiom.utils.PositionUtils;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2841;
/*    */ 
/*    */ 
/*    */ public class LevelPredicateSet
/*    */ {
/* 15 */   private final Long2ObjectMap<short[]> map = (Long2ObjectMap<short[]>)new Long2ObjectOpenHashMap();
/*    */   
/*    */   private final AsyncChunkProvider asyncChunkProvider;
/*    */   private final Predicate<class_2680> predicate;
/* 19 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/* 20 */   private short[] lastChunk = null;
/*    */   
/*    */   public LevelPredicateSet(AsyncChunkProvider asyncChunkProvider, Predicate<class_2680> predicate) {
/* 23 */     this.asyncChunkProvider = asyncChunkProvider;
/* 24 */     this.predicate = predicate;
/*    */   }
/*    */   
/*    */   private short[] computeForSection(long k) {
/* 28 */     short[] array = new short[256];
/*    */     
/* 30 */     int sectionX = class_2338.method_10061(k);
/* 31 */     int sectionY = class_2338.method_10071(k);
/* 32 */     int sectionZ = class_2338.method_10083(k);
/*    */     
/* 34 */     class_2841<class_2680> blocks = this.asyncChunkProvider.getSection(sectionX, sectionY, sectionZ);
/* 35 */     if (blocks == null) {
/* 36 */       return array;
/*    */     }
/*    */     
/* 39 */     int index = 0;
/* 40 */     for (int z = 0; z < 16; z++) {
/* 41 */       for (int y = 0; y < 16; y++) {
/* 42 */         short v = 0;
/* 43 */         for (int x = 0; x < 16; x++) {
/* 44 */           if (this.predicate.test((class_2680)blocks.method_12321(x, y, z))) {
/* 45 */             v = (short)(v | 1 << x);
/*    */           }
/*    */         } 
/* 48 */         array[index++] = v;
/*    */       } 
/*    */     } 
/*    */     
/* 52 */     return array;
/*    */   }
/*    */   
/*    */   public void reset() {
/* 56 */     this.map.clear();
/* 57 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/* 58 */     this.lastChunk = null;
/*    */   }
/*    */   
/*    */   public boolean contains(int x, int y, int z) {
/* 62 */     int xC = x >> 4;
/* 63 */     int yC = y >> 4;
/* 64 */     int zC = z >> 4;
/*    */     
/* 66 */     short[] array = getOrCreateChunk(xC, yC, zC);
/* 67 */     int offset = (y & 0xF) + (z & 0xF) * 16;
/* 68 */     int bit = 1 << (x & 0xF);
/*    */     
/* 70 */     return ((array[offset] & bit) != 0);
/*    */   }
/*    */   
/*    */   public short[] getOrCreateChunk(int cx, int cy, int cz) {
/* 74 */     long pos = class_2338.method_10064(cx, cy, cz);
/*    */     
/* 76 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 77 */       short[] chunk = (short[])this.map.computeIfAbsent(pos, this::computeForSection);
/* 78 */       this.lastChunkPos = pos;
/* 79 */       this.lastChunk = chunk;
/*    */     } 
/*    */     
/* 82 */     return this.lastChunk;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\LevelPredicateSet.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */