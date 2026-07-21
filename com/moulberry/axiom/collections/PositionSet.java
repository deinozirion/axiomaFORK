/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.class_2338;
/*     */ 
/*     */ 
/*     */ public class PositionSet
/*     */ {
/*  17 */   private final Long2ObjectMap<short[]> map = (Long2ObjectMap<short[]>)new Long2ObjectOpenHashMap();
/*     */   
/*  19 */   private int count = 0;
/*  20 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  21 */   private short[] lastChunk = null;
/*     */   
/*     */   public int chunkCount() {
/*  24 */     return this.map.size();
/*     */   }
/*     */   
/*     */   public int count() {
/*  28 */     return this.count;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public void unsafeSetCount(int count) {
/*  33 */     this.count = count;
/*     */   }
/*     */   
/*     */   public void validateCount() {
/*  37 */     int actualCount = 0;
/*  38 */     for (ObjectIterator<short[]> objectIterator = this.map.values().iterator(); objectIterator.hasNext(); ) { short[] chunk = objectIterator.next();
/*  39 */       for (short value : chunk) {
/*  40 */         actualCount += Integer.bitCount(value & 0xFFFF);
/*     */       } }
/*     */     
/*  43 */     if (actualCount != this.count) {
/*  44 */       throw new FaultyImplementationError("The count of this PositionSet is incorrect");
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  49 */     return (this.count == 0);
/*     */   }
/*     */   
/*     */   public void clear() {
/*  53 */     this.map.clear();
/*  54 */     this.count = 0;
/*  55 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  56 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public PositionSet copy() {
/*  60 */     PositionSet copy = new PositionSet();
/*  61 */     copy.count = this.count;
/*  62 */     for (ObjectIterator<Long2ObjectMap.Entry<short[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<short[]> entry = objectIterator.next();
/*  63 */       short[] array = (short[])entry.getValue();
/*  64 */       copy.map.put(entry.getLongKey(), Arrays.copyOf(array, array.length)); }
/*     */     
/*  66 */     return copy;
/*     */   }
/*     */   
/*     */   public boolean contains(int x, int y, int z) {
/*  70 */     if (this.count == 0) return false;
/*     */     
/*  72 */     int xC = x >> 4;
/*  73 */     int yC = y >> 4;
/*  74 */     int zC = z >> 4;
/*     */     
/*  76 */     short[] array = getChunk(xC, yC, zC);
/*  77 */     if (array == null) return false;
/*     */     
/*  79 */     int offset = (y & 0xF) + (z & 0xF) * 16;
/*  80 */     int bit = 1 << (x & 0xF);
/*     */     
/*  82 */     return ((array[offset] & bit) != 0);
/*     */   }
/*     */   
/*     */   public boolean containsInXRow(int x, int y, int z) {
/*  86 */     if (this.count == 0) return false;
/*     */     
/*  88 */     int xC = x >> 4;
/*  89 */     int yC = y >> 4;
/*  90 */     int zC = z >> 4;
/*     */     
/*  92 */     short[] array = getChunk(xC, yC, zC);
/*  93 */     if (array == null) return false;
/*     */     
/*  95 */     int offset = (y & 0xF) + (z & 0xF) * 16;
/*  96 */     return (array[offset] != 0);
/*     */   }
/*     */   
/*     */   public boolean add(int x, int y, int z) {
/* 100 */     int xC = x >> 4;
/* 101 */     int yC = y >> 4;
/* 102 */     int zC = z >> 4;
/*     */     
/* 104 */     short[] array = getOrCreateChunk(xC, yC, zC);
/* 105 */     int offset = (y & 0xF) + (z & 0xF) * 16;
/* 106 */     int bit = 1 << (x & 0xF);
/*     */     
/* 108 */     if ((array[offset] & bit) == 0) {
/* 109 */       array[offset] = (short)(array[offset] | bit);
/* 110 */       this.count++;
/* 111 */       return true;
/*     */     } 
/* 113 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean remove(int x, int y, int z) {
/* 118 */     int xC = x >> 4;
/* 119 */     int yC = y >> 4;
/* 120 */     int zC = z >> 4;
/*     */     
/* 122 */     short[] array = getChunk(xC, yC, zC);
/* 123 */     if (array == null) return false;
/*     */     
/* 125 */     int offset = (y & 0xF) + (z & 0xF) * 16;
/* 126 */     int bit = 1 << (x & 0xF);
/*     */     
/* 128 */     if ((array[offset] & bit) != 0) {
/* 129 */       array[offset] = (short)(array[offset] & (bit ^ 0xFFFFFFFF));
/* 130 */       this.count--;
/* 131 */       return true;
/*     */     } 
/* 133 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEach(TriIntConsumer consumer) {
/* 138 */     for (ObjectIterator<Long2ObjectMap.Entry<short[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<short[]> entry = objectIterator.next();
/* 139 */       int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/* 140 */       int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/* 141 */       int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/*     */       
/* 143 */       int index = 0;
/* 144 */       for (int z = 0; z < 16; z++) {
/* 145 */         for (int y = 0; y < 16; y++) {
/* 146 */           short v = ((short[])entry.getValue())[index++];
/*     */ 
/*     */           
/* 149 */           if (v == -1) {
/* 150 */             consumer.accept(cx + 0, cy + y, cz + z);
/* 151 */             consumer.accept(cx + 1, cy + y, cz + z);
/* 152 */             consumer.accept(cx + 2, cy + y, cz + z);
/* 153 */             consumer.accept(cx + 3, cy + y, cz + z);
/* 154 */             consumer.accept(cx + 4, cy + y, cz + z);
/* 155 */             consumer.accept(cx + 5, cy + y, cz + z);
/* 156 */             consumer.accept(cx + 6, cy + y, cz + z);
/* 157 */             consumer.accept(cx + 7, cy + y, cz + z);
/* 158 */             consumer.accept(cx + 8, cy + y, cz + z);
/* 159 */             consumer.accept(cx + 9, cy + y, cz + z);
/* 160 */             consumer.accept(cx + 10, cy + y, cz + z);
/* 161 */             consumer.accept(cx + 11, cy + y, cz + z);
/* 162 */             consumer.accept(cx + 12, cy + y, cz + z);
/* 163 */             consumer.accept(cx + 13, cy + y, cz + z);
/* 164 */             consumer.accept(cx + 14, cy + y, cz + z);
/* 165 */             consumer.accept(cx + 15, cy + y, cz + z);
/* 166 */           } else if (v != 0) {
/* 167 */             if ((v & 0x1) != 0) consumer.accept(cx + 0, cy + y, cz + z); 
/* 168 */             if ((v & 0x2) != 0) consumer.accept(cx + 1, cy + y, cz + z); 
/* 169 */             if ((v & 0x4) != 0) consumer.accept(cx + 2, cy + y, cz + z); 
/* 170 */             if ((v & 0x8) != 0) consumer.accept(cx + 3, cy + y, cz + z); 
/* 171 */             if ((v & 0x10) != 0) consumer.accept(cx + 4, cy + y, cz + z); 
/* 172 */             if ((v & 0x20) != 0) consumer.accept(cx + 5, cy + y, cz + z); 
/* 173 */             if ((v & 0x40) != 0) consumer.accept(cx + 6, cy + y, cz + z); 
/* 174 */             if ((v & 0x80) != 0) consumer.accept(cx + 7, cy + y, cz + z); 
/* 175 */             if ((v & 0x100) != 0) consumer.accept(cx + 8, cy + y, cz + z); 
/* 176 */             if ((v & 0x200) != 0) consumer.accept(cx + 9, cy + y, cz + z); 
/* 177 */             if ((v & 0x400) != 0) consumer.accept(cx + 10, cy + y, cz + z); 
/* 178 */             if ((v & 0x800) != 0) consumer.accept(cx + 11, cy + y, cz + z); 
/* 179 */             if ((v & 0x1000) != 0) consumer.accept(cx + 12, cy + y, cz + z); 
/* 180 */             if ((v & 0x2000) != 0) consumer.accept(cx + 13, cy + y, cz + z); 
/* 181 */             if ((v & 0x4000) != 0) consumer.accept(cx + 14, cy + y, cz + z); 
/* 182 */             if ((v & 0x8000) != 0) consumer.accept(cx + 15, cy + y, cz + z);
/*     */           
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void forEachChunk(ChunkConsumer consumer) {
/* 194 */     for (ObjectIterator<Long2ObjectMap.Entry<short[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<short[]> entry = objectIterator.next();
/* 195 */       int cx = class_2338.method_10061(entry.getLongKey());
/* 196 */       int cy = class_2338.method_10071(entry.getLongKey());
/* 197 */       int cz = class_2338.method_10083(entry.getLongKey());
/* 198 */       consumer.accept(cx, cy, cz, (short[])entry.getValue()); }
/*     */   
/*     */   }
/*     */   
/*     */   public LongSet calculateChunksChanged(PositionSet other) {
/* 203 */     LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/*     */     
/* 205 */     for (ObjectIterator<Long2ObjectMap.Entry<short[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<short[]> entry = objectIterator.next();
/* 206 */       short[] otherArray = other.getChunk(entry.getLongKey());
/* 207 */       short[] thisArray = (short[])entry.getValue();
/*     */       
/* 209 */       if (!Arrays.equals(otherArray, thisArray)) {
/* 210 */         longOpenHashSet.add(entry.getLongKey());
/*     */       } }
/*     */ 
/*     */     
/* 214 */     return (LongSet)longOpenHashSet;
/*     */   }
/*     */   
/*     */   public LongSet chunkKeySet() {
/* 218 */     return this.map.keySet();
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public Long2ObjectMap<short[]> unsafeGetRawMap() {
/* 223 */     return this.map;
/*     */   }
/*     */   
/*     */   public void removeEmptyChunk(long pos) {
/* 227 */     if (this.lastChunkPos == pos) {
/* 228 */       this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/* 229 */       this.lastChunk = null;
/*     */     } 
/* 231 */     short[] array = (short[])this.map.remove(pos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int removeChunk(long pos) {
/* 241 */     if (this.lastChunkPos == pos) {
/* 242 */       this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/* 243 */       this.lastChunk = null;
/*     */     } 
/*     */     
/* 246 */     short[] array = (short[])this.map.remove(pos);
/* 247 */     if (array == null) return 0;
/*     */     
/* 249 */     int removedCount = 0;
/* 250 */     for (short s : array) {
/* 251 */       removedCount += Integer.bitCount(s & 0xFFFF);
/*     */     }
/*     */     
/* 254 */     this.count -= removedCount;
/* 255 */     return removedCount;
/*     */   }
/*     */   
/*     */   public short[] getChunk(int xC, int yC, int zC) {
/* 259 */     return getChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public short[] getChunk(long pos) {
/* 263 */     if (this.lastChunkPos != pos) {
/* 264 */       short[] chunk = (short[])this.map.get(pos);
/* 265 */       this.lastChunkPos = pos;
/* 266 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 269 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public short[] getOrCreateChunk(int xC, int yC, int zC) {
/* 273 */     return getOrCreateChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public short[] getOrCreateChunk(long pos) {
/* 277 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 278 */       short[] chunk = (short[])this.map.computeIfAbsent(pos, k -> new short[256]);
/* 279 */       this.lastChunkPos = pos;
/* 280 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 283 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public static interface ChunkConsumer {
/*     */     void accept(int param1Int1, int param1Int2, int param1Int3, short[] param1ArrayOfshort);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\PositionSet.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */