/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.funcinterfaces.BiIntConsumer;
/*     */ import com.moulberry.axiom.funcinterfaces.BiIntPredicate;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.class_1923;
/*     */ 
/*     */ public class Position2dSet
/*     */ {
/*  14 */   private final Long2ObjectMap<short[]> map = (Long2ObjectMap<short[]>)new Long2ObjectOpenHashMap();
/*     */   
/*  16 */   private int count = 0;
/*  17 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  18 */   private short[] lastChunk = null;
/*     */   
/*     */   public int count() {
/*  21 */     return this.count;
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  25 */     return (this.count == 0);
/*     */   }
/*     */   
/*     */   public void clear() {
/*  29 */     this.map.clear();
/*  30 */     this.count = 0;
/*  31 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  32 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public Position2dSet copy() {
/*  36 */     Position2dSet copy = new Position2dSet();
/*  37 */     copy.count = this.count;
/*  38 */     for (ObjectIterator<Long2ObjectMap.Entry<short[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<short[]> entry = objectIterator.next();
/*  39 */       short[] array = (short[])entry.getValue();
/*  40 */       copy.map.put(entry.getLongKey(), Arrays.copyOf(array, array.length)); }
/*     */     
/*  42 */     return copy;
/*     */   }
/*     */   
/*     */   public boolean contains(int x, int z) {
/*  46 */     if (this.count == 0) return false;
/*     */     
/*  48 */     int xC = x >> 4;
/*  49 */     int zC = z >> 4;
/*     */     
/*  51 */     short[] array = getChunk(xC, zC);
/*  52 */     if (array == null) return false;
/*     */     
/*  54 */     int offset = z & 0xF;
/*  55 */     int bit = 1 << (x & 0xF);
/*     */     
/*  57 */     return ((array[offset] & bit) != 0);
/*     */   }
/*     */   
/*     */   public boolean add(int x, int z) {
/*  61 */     int xC = x >> 4;
/*  62 */     int zC = z >> 4;
/*     */     
/*  64 */     short[] array = getOrCreateChunk(xC, zC);
/*  65 */     int offset = z & 0xF;
/*  66 */     int bit = 1 << (x & 0xF);
/*     */     
/*  68 */     if ((array[offset] & bit) == 0) {
/*  69 */       array[offset] = (short)(array[offset] | bit);
/*  70 */       this.count++;
/*  71 */       return true;
/*     */     } 
/*  73 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(int x, int z) {
/*  78 */     int xC = x >> 4;
/*  79 */     int zC = z >> 4;
/*     */     
/*  81 */     short[] array = getChunk(xC, zC);
/*  82 */     if (array == null) return false;
/*     */     
/*  84 */     int offset = z & 0xF;
/*  85 */     int bit = 1 << (x & 0xF);
/*     */     
/*  87 */     if ((array[offset] & bit) != 0) {
/*  88 */       array[offset] = (short)(array[offset] & (bit ^ 0xFFFFFFFF));
/*  89 */       this.count--;
/*  90 */       return true;
/*     */     } 
/*  92 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEach(BiIntConsumer consumer) {
/*  97 */     for (ObjectIterator<Long2ObjectMap.Entry<short[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<short[]> entry = objectIterator.next();
/*  98 */       int cx = class_1923.method_8325(entry.getLongKey()) * 16;
/*  99 */       int cz = class_1923.method_8332(entry.getLongKey()) * 16;
/*     */       
/* 101 */       int index = 0;
/* 102 */       for (int z = 0; z < 16; z++) {
/* 103 */         short v = ((short[])entry.getValue())[index++];
/* 104 */         for (int x = 0; x < 16; x++) {
/* 105 */           if ((v & 1 << x) != 0) {
/* 106 */             consumer.accept(cx + x, cz + z);
/*     */           }
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean removeIf(BiIntPredicate predicate) {
/* 114 */     int oldCount = this.count;
/*     */     
/* 116 */     for (ObjectIterator<Long2ObjectMap.Entry<short[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<short[]> entry = objectIterator.next();
/* 117 */       int cx = class_1923.method_8325(entry.getLongKey()) * 16;
/* 118 */       int cz = class_1923.method_8332(entry.getLongKey()) * 16;
/*     */       
/* 120 */       int index = 0;
/* 121 */       for (int z = 0; z < 16; z++) {
/* 122 */         short[] array = (short[])entry.getValue();
/* 123 */         short v = array[index];
/* 124 */         for (int x = 0; x < 16; x++) {
/* 125 */           int bit = 1 << x;
/* 126 */           if ((v & bit) != 0 && 
/* 127 */             predicate.apply(cx + x, cz + z)) {
/* 128 */             v = (short)(v & (bit ^ 0xFFFFFFFF));
/* 129 */             this.count--;
/*     */           } 
/*     */         } 
/*     */         
/* 133 */         array[index] = v;
/* 134 */         index++;
/*     */       }  }
/*     */ 
/*     */     
/* 138 */     return (oldCount != this.count);
/*     */   }
/*     */   
/*     */   public short[] getChunk(int xC, int zC) {
/* 142 */     return getChunk(class_1923.method_8331(xC, zC));
/*     */   }
/*     */   
/*     */   public short[] getChunk(long pos) {
/* 146 */     if (this.lastChunkPos != pos) {
/* 147 */       short[] chunk = (short[])this.map.get(pos);
/* 148 */       this.lastChunkPos = pos;
/* 149 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 152 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public short[] getOrCreateChunk(int xC, int zC) {
/* 156 */     return getOrCreateChunk(class_1923.method_8331(xC, zC));
/*     */   }
/*     */   
/*     */   public short[] getOrCreateChunk(long pos) {
/* 160 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 161 */       short[] chunk = (short[])this.map.computeIfAbsent(pos, k -> new short[16]);
/* 162 */       this.lastChunkPos = pos;
/* 163 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 166 */     return this.lastChunk;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\Position2dSet.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */