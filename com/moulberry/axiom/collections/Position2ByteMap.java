/*     */ package com.moulberry.axiom.collections;
/*     */ 
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import java.util.function.LongFunction;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2540;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Position2ByteMap
/*     */ {
/*     */   private final byte defaultValue;
/*     */   private final LongFunction<byte[]> defaultFunction;
/*  21 */   public final Long2ObjectMap<byte[]> map = (Long2ObjectMap<byte[]>)new Long2ObjectOpenHashMap();
/*     */   
/*  23 */   private long lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  24 */   private byte[] lastChunk = null;
/*     */   
/*     */   public Position2ByteMap() {
/*  27 */     this((byte)0);
/*     */   }
/*     */   
/*     */   public Position2ByteMap(byte defaultValue) {
/*  31 */     this.defaultValue = defaultValue;
/*     */     
/*  33 */     if (defaultValue == 0) {
/*  34 */       this.defaultFunction = (k -> new byte[4096]);
/*     */     } else {
/*  36 */       this.defaultFunction = (k -> {
/*     */           byte[] array = new byte[4096];
/*     */           Arrays.fill(array, defaultValue);
/*     */           return array;
/*     */         });
/*     */     } 
/*     */   }
/*     */   
/*     */   public Position2ByteMap(byte defaultValue, LongFunction<byte[]> defaultFunction) {
/*  45 */     this.defaultValue = defaultValue;
/*  46 */     this.defaultFunction = defaultFunction;
/*     */   }
/*     */   
/*     */   public byte getDefaultValue() {
/*  50 */     return this.defaultValue;
/*     */   }
/*     */   
/*     */   public void save(class_2540 friendlyByteBuf) {
/*  54 */     friendlyByteBuf.method_52997(this.defaultValue);
/*  55 */     for (ObjectIterator<Long2ObjectMap.Entry<byte[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<byte[]> entry = objectIterator.next();
/*  56 */       friendlyByteBuf.method_52974(entry.getLongKey());
/*  57 */       friendlyByteBuf.method_52983((byte[])entry.getValue()); }
/*     */     
/*  59 */     friendlyByteBuf.method_52974(PositionUtils.MIN_POSITION_LONG);
/*     */   }
/*     */   
/*     */   public static Position2ByteMap load(class_2540 friendlyByteBuf) {
/*  63 */     Position2ByteMap map = new Position2ByteMap(friendlyByteBuf.readByte());
/*     */     
/*     */     while (true) {
/*  66 */       long pos = friendlyByteBuf.readLong();
/*  67 */       if (pos == PositionUtils.MIN_POSITION_LONG)
/*     */         break; 
/*  69 */       byte[] bytes = new byte[4096];
/*  70 */       friendlyByteBuf.method_52979(bytes);
/*  71 */       map.map.put(pos, bytes);
/*     */     } 
/*     */     
/*  74 */     return map;
/*     */   }
/*     */   
/*     */   public void clear() {
/*  78 */     this.map.clear();
/*  79 */     this.lastChunkPos = PositionUtils.MIN_POSITION_LONG;
/*  80 */     this.lastChunk = null;
/*     */   }
/*     */   
/*     */   public byte getOrCreate(int x, int y, int z) {
/*  84 */     int xC = x >> 4;
/*  85 */     int yC = y >> 4;
/*  86 */     int zC = z >> 4;
/*     */     
/*  88 */     byte[] array = getOrCreateChunk(xC, yC, zC);
/*  89 */     return array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16];
/*     */   }
/*     */   
/*     */   public byte get(int x, int y, int z) {
/*  93 */     int xC = x >> 4;
/*  94 */     int yC = y >> 4;
/*  95 */     int zC = z >> 4;
/*     */     
/*  97 */     byte[] array = getChunk(xC, yC, zC);
/*  98 */     if (array == null) return this.defaultValue;
/*     */     
/* 100 */     return array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16];
/*     */   }
/*     */   
/*     */   public void put(int x, int y, int z, byte v) {
/* 104 */     int xC = x >> 4;
/* 105 */     int yC = y >> 4;
/* 106 */     int zC = z >> 4;
/*     */     
/* 108 */     byte[] array = getOrCreateChunk(xC, yC, zC);
/* 109 */     array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] = v;
/*     */   }
/*     */   
/*     */   public byte add(int x, int y, int z, byte v) {
/* 113 */     if (v == 0) return get(x, y, z);
/*     */     
/* 115 */     int xC = x >> 4;
/* 116 */     int yC = y >> 4;
/* 117 */     int zC = z >> 4;
/*     */     
/* 119 */     byte[] array = getOrCreateChunk(xC, yC, zC);
/* 120 */     array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] = (byte)(array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] + v); return (byte)(array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] + v);
/*     */   }
/*     */ 
/*     */   
/*     */   public byte binaryAnd(int x, int y, int z, byte v) {
/* 125 */     int xC = x >> 4;
/* 126 */     int yC = y >> 4;
/* 127 */     int zC = z >> 4;
/*     */     
/* 129 */     byte[] array = getOrCreateChunk(xC, yC, zC);
/* 130 */     array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] = (byte)(array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] & v); return (byte)(array[(x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16] & v);
/*     */   }
/*     */   
/*     */   public boolean min(int x, int y, int z, byte v) {
/* 134 */     int xC = x >> 4;
/* 135 */     int yC = y >> 4;
/* 136 */     int zC = z >> 4;
/*     */     
/* 138 */     byte[] array = getOrCreateChunk(xC, yC, zC);
/* 139 */     int index = (x & 0xF) + (y & 0xF) * 16 + (z & 0xF) * 16 * 16;
/*     */     
/* 141 */     if (v < array[index]) {
/* 142 */       array[index] = v;
/* 143 */       return true;
/*     */     } 
/* 145 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachEntry(EntryConsumer consumer) {
/* 150 */     for (ObjectIterator<Long2ObjectMap.Entry<byte[]>> objectIterator = this.map.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<byte[]> entry = objectIterator.next();
/* 151 */       int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/* 152 */       int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/* 153 */       int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/*     */       
/* 155 */       int index = 0;
/* 156 */       for (int z = 0; z < 16; z++) {
/* 157 */         for (int y = 0; y < 16; y++) {
/* 158 */           for (int x = 0; x < 16; x++) {
/* 159 */             byte v = ((byte[])entry.getValue())[index++];
/* 160 */             if (v != this.defaultValue) {
/* 161 */               consumer.consume(cx + x, cy + y, cz + z, v);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public byte[] getChunk(int xC, int yC, int zC) {
/* 170 */     return getChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public byte[] getChunk(long pos) {
/* 174 */     if (this.lastChunkPos != pos) {
/* 175 */       byte[] chunk = (byte[])this.map.get(pos);
/* 176 */       this.lastChunkPos = pos;
/* 177 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 180 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   public byte[] getOrCreateChunk(int xC, int yC, int zC) {
/* 184 */     return getOrCreateChunk(class_2338.method_10064(xC, yC, zC));
/*     */   }
/*     */   
/*     */   public byte[] getOrCreateChunk(long pos) {
/* 188 */     if (this.lastChunk == null || this.lastChunkPos != pos) {
/* 189 */       byte[] chunk = (byte[])this.map.computeIfAbsent(pos, this.defaultFunction);
/* 190 */       this.lastChunkPos = pos;
/* 191 */       this.lastChunk = chunk;
/*     */     } 
/*     */     
/* 194 */     return this.lastChunk;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface EntryConsumer {
/*     */     void consume(int param1Int1, int param1Int2, int param1Int3, byte param1Byte);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\collections\Position2ByteMap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */