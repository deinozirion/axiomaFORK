/*     */ package com.moulberry.axiom.world_modification;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.moulberry.axiom.VersionUtils;
/*     */ import com.moulberry.axiom.collections.PositionConsumer;
/*     */ import com.moulberry.axiom.utils.DFUHelper;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import it.unimi.dsi.fastutil.HashCommon;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectSet;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2359;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2509;
/*     */ import net.minecraft.class_2520;
/*     */ import net.minecraft.class_2540;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2814;
/*     */ import net.minecraft.class_2837;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_3508;
/*     */ import net.minecraft.class_6490;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockBuffer
/*     */   implements BlockOrBiomeBuffer
/*     */ {
/*  38 */   public static final class_2680 EMPTY_STATE = class_2246.field_10243.method_9564();
/*     */   
/*  40 */   private static final Map<class_2680, Codec<class_2841<class_2680>>> BLOCK_STATE_CODECS = new HashMap<>(); private final Long2ObjectMap<class_2841<class_2680>> values;
/*     */   
/*     */   public static Codec<class_2841<class_2680>> getCodecForEmptyBlockState(class_2680 empty) {
/*  43 */     return BLOCK_STATE_CODECS.computeIfAbsent(empty, emptyState -> class_2841.method_44343((class_2359)class_2248.field_10651, class_2680.field_24734, class_2841.class_6563.field_34569, emptyState));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  50 */   private class_2841<class_2680> last = null;
/*  51 */   private long lastId = PositionUtils.MIN_POSITION_LONG;
/*  52 */   private final Long2ObjectMap<Short2ObjectMap<CompressedBlockEntity>> blockEntities = (Long2ObjectMap<Short2ObjectMap<CompressedBlockEntity>>)new Long2ObjectOpenHashMap();
/*     */   
/*     */   public BlockBuffer() {
/*  55 */     this.values = (Long2ObjectMap<class_2841<class_2680>>)new Long2ObjectOpenHashMap();
/*     */   }
/*     */   
/*     */   public BlockBuffer(Long2ObjectMap<class_2841<class_2680>> values) {
/*  59 */     this.values = values;
/*     */   }
/*     */   
/*     */   public void saveRaw(class_2540 friendlyByteBuf) {
/*  63 */     for (ObjectIterator<Long2ObjectMap.Entry<class_2841<class_2680>>> objectIterator = entrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = objectIterator.next();
/*  64 */       friendlyByteBuf.method_52974(entry.getLongKey());
/*  65 */       ((class_2841)entry.getValue()).method_12325(friendlyByteBuf);
/*     */       
/*  67 */       Short2ObjectMap<CompressedBlockEntity> blockEntities = (Short2ObjectMap<CompressedBlockEntity>)this.blockEntities.get(entry.getLongKey());
/*  68 */       if (blockEntities != null) {
/*  69 */         friendlyByteBuf.method_10804(blockEntities.size());
/*  70 */         for (ObjectIterator<Short2ObjectMap.Entry<CompressedBlockEntity>> objectIterator1 = blockEntities.short2ObjectEntrySet().iterator(); objectIterator1.hasNext(); ) { Short2ObjectMap.Entry<CompressedBlockEntity> entry2 = objectIterator1.next();
/*  71 */           friendlyByteBuf.method_52998(entry2.getShortKey());
/*  72 */           ((CompressedBlockEntity)entry2.getValue()).write(friendlyByteBuf); }
/*     */          continue;
/*     */       } 
/*  75 */       friendlyByteBuf.method_10804(0); }
/*     */ 
/*     */ 
/*     */     
/*  79 */     friendlyByteBuf.method_52974(PositionUtils.MIN_POSITION_LONG);
/*     */   }
/*     */   
/*     */   public static BlockBuffer loadRaw(class_2540 friendlyByteBuf) {
/*  83 */     BlockBuffer buffer = new BlockBuffer();
/*     */     
/*     */     while (true) {
/*  86 */       long index = friendlyByteBuf.readLong();
/*  87 */       if (index == PositionUtils.MIN_POSITION_LONG)
/*     */         break; 
/*  89 */       class_2841<class_2680> palettedContainer = buffer.getOrCreateSection(index);
/*  90 */       palettedContainer.method_12326(friendlyByteBuf);
/*     */       
/*  92 */       int blockEntitySize = Math.min(4096, friendlyByteBuf.method_10816());
/*  93 */       if (blockEntitySize > 0) {
/*  94 */         Short2ObjectOpenHashMap short2ObjectOpenHashMap = new Short2ObjectOpenHashMap(blockEntitySize);
/*  95 */         for (int i = 0; i < blockEntitySize; i++) {
/*  96 */           short offset = friendlyByteBuf.readShort();
/*  97 */           CompressedBlockEntity blockEntity = CompressedBlockEntity.read(friendlyByteBuf);
/*  98 */           short2ObjectOpenHashMap.put(offset, blockEntity);
/*     */         } 
/* 100 */         buffer.blockEntities.put(index, short2ObjectOpenHashMap);
/*     */       } 
/*     */     } 
/*     */     
/* 104 */     return buffer;
/*     */   }
/*     */   
/*     */   public void saveNBT(class_2540 friendlyByteBuf, class_2680 emptyState) {
/* 108 */     for (ObjectIterator<Long2ObjectMap.Entry<class_2841<class_2680>>> objectIterator = entrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = objectIterator.next();
/* 109 */       friendlyByteBuf.method_52974(entry.getLongKey());
/*     */       
/* 111 */       Codec<class_2841<class_2680>> codec = getCodecForEmptyBlockState(emptyState);
/* 112 */       class_2487 encoded = (class_2487)VersionUtils.getOrThrow(codec.encodeStart((DynamicOps)class_2509.field_11560, entry.getValue()));
/* 113 */       encoded.method_10556("VoidAirIsEmpty", true);
/* 114 */       friendlyByteBuf.method_10794((class_2520)encoded);
/*     */       
/* 116 */       Short2ObjectMap<CompressedBlockEntity> blockEntities = (Short2ObjectMap<CompressedBlockEntity>)this.blockEntities.get(entry.getLongKey());
/* 117 */       if (blockEntities != null) {
/* 118 */         friendlyByteBuf.method_10804(blockEntities.size());
/* 119 */         for (ObjectIterator<Short2ObjectMap.Entry<CompressedBlockEntity>> objectIterator1 = blockEntities.short2ObjectEntrySet().iterator(); objectIterator1.hasNext(); ) { Short2ObjectMap.Entry<CompressedBlockEntity> entry2 = objectIterator1.next();
/* 120 */           friendlyByteBuf.method_52998(entry2.getShortKey());
/* 121 */           ((CompressedBlockEntity)entry2.getValue()).write(friendlyByteBuf); }
/*     */          continue;
/*     */       } 
/* 124 */       friendlyByteBuf.method_10804(0); }
/*     */ 
/*     */ 
/*     */     
/* 128 */     friendlyByteBuf.method_52974(PositionUtils.MIN_POSITION_LONG);
/*     */   }
/*     */   
/*     */   public static BlockBuffer loadNBT(class_2540 friendlyByteBuf, int dataVersion, class_2680 emptyState) {
/* 132 */     BlockBuffer buffer = new BlockBuffer();
/*     */     
/*     */     while (true) {
/* 135 */       long index = friendlyByteBuf.readLong();
/* 136 */       if (index == PositionUtils.MIN_POSITION_LONG)
/*     */         break; 
/* 138 */       class_2487 tag = friendlyByteBuf.method_10798();
/* 139 */       if (tag != null && !tag.method_33133()) {
/* 140 */         Codec<class_2841<class_2680>> codec = getCodecForEmptyBlockState(emptyState);
/*     */         
/* 142 */         tag = DFUHelper.updatePalettedContainer(tag, dataVersion);
/* 143 */         class_2841<class_2680> palettedContainer = (class_2841<class_2680>)VersionUtils.getOrThrow(codec.parse((DynamicOps)class_2509.field_11560, tag));
/*     */ 
/*     */         
/* 146 */         if (emptyState != EMPTY_STATE) {
/* 147 */           for (int x = 0; x < 16; x++) {
/* 148 */             for (int y = 0; y < 16; y++) {
/* 149 */               for (int z = 0; z < 16; z++) {
/* 150 */                 class_2680 old = (class_2680)palettedContainer.method_12321(x, y, z);
/* 151 */                 if (old == emptyState) {
/* 152 */                   palettedContainer.method_35321(x, y, z, EMPTY_STATE);
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */         
/* 159 */         buffer.putSection(index, palettedContainer);
/*     */       } 
/*     */       
/* 162 */       int blockEntitySize = Math.min(4096, friendlyByteBuf.method_10816());
/* 163 */       if (blockEntitySize > 0) {
/* 164 */         Short2ObjectOpenHashMap short2ObjectOpenHashMap = new Short2ObjectOpenHashMap(blockEntitySize);
/* 165 */         for (int i = 0; i < blockEntitySize; i++) {
/* 166 */           short offset = friendlyByteBuf.readShort();
/* 167 */           CompressedBlockEntity blockEntity = CompressedBlockEntity.read(friendlyByteBuf);
/* 168 */           short2ObjectOpenHashMap.put(offset, blockEntity);
/*     */         } 
/* 170 */         buffer.blockEntities.put(index, short2ObjectOpenHashMap);
/*     */       } 
/*     */     } 
/*     */     
/* 174 */     return buffer;
/*     */   }
/*     */   
/*     */   public void putBlockEntity(int x, int y, int z, CompressedBlockEntity blockEntity) {
/* 178 */     long cpos = class_2338.method_10064(x >> 4, y >> 4, z >> 4);
/* 179 */     Short2ObjectMap<CompressedBlockEntity> chunkMap = (Short2ObjectMap<CompressedBlockEntity>)this.blockEntities.computeIfAbsent(cpos, k -> new Short2ObjectOpenHashMap());
/*     */     
/* 181 */     int key = x & 0xF | (y & 0xF) << 4 | (z & 0xF) << 8;
/* 182 */     chunkMap.put((short)key, blockEntity);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CompressedBlockEntity getBlockEntity(int x, int y, int z) {
/* 187 */     long cpos = class_2338.method_10064(x >> 4, y >> 4, z >> 4);
/* 188 */     Short2ObjectMap<CompressedBlockEntity> chunkMap = (Short2ObjectMap<CompressedBlockEntity>)this.blockEntities.get(cpos);
/*     */     
/* 190 */     if (chunkMap == null) return null;
/*     */     
/* 192 */     int key = x & 0xF | (y & 0xF) << 4 | (z & 0xF) << 8;
/* 193 */     return (CompressedBlockEntity)chunkMap.get((short)key);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Short2ObjectMap<CompressedBlockEntity> getBlockEntityChunkMap(long cpos) {
/* 198 */     return (Short2ObjectMap<CompressedBlockEntity>)this.blockEntities.get(cpos);
/*     */   }
/*     */   
/*     */   public class_2680 get(int x, int y, int z) {
/* 202 */     class_2841<class_2680> container = getSectionForCoord(x, y, z);
/* 203 */     if (container == null) {
/* 204 */       return null;
/*     */     }
/*     */     
/* 207 */     class_2680 state = (class_2680)container.method_12321(x & 0xF, y & 0xF, z & 0xF);
/* 208 */     if (state == EMPTY_STATE) {
/* 209 */       return null;
/*     */     }
/* 211 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSectionCount() {
/* 216 */     return this.values.size();
/*     */   }
/*     */   
/*     */   public void set(int x, int y, int z, class_2680 state) {
/* 220 */     class_2841<class_2680> container = getOrCreateSectionForCoord(x, y, z);
/* 221 */     container.method_16678(x & 0xF, y & 0xF, z & 0xF, state);
/*     */   }
/*     */   
/*     */   public class_2680 remove(int x, int y, int z) {
/* 225 */     class_2841<class_2680> container = getSectionForCoord(x, y, z);
/* 226 */     if (container == null) {
/* 227 */       return null;
/*     */     }
/*     */     
/* 230 */     class_2680 state = (class_2680)container.method_12321(x & 0xF, y & 0xF, z & 0xF);
/* 231 */     if (state == EMPTY_STATE) {
/* 232 */       return null;
/*     */     }
/* 234 */     container.method_35321(x & 0xF, y & 0xF, z & 0xF, EMPTY_STATE);
/* 235 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEach(PositionConsumer<class_2680> consumer) {
/* 240 */     for (ObjectIterator<Long2ObjectMap.Entry<class_2841<class_2680>>> objectIterator = this.values.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<class_2841<class_2680>> entry = objectIterator.next();
/* 241 */       int cx = class_2338.method_10061(entry.getLongKey()) * 16;
/* 242 */       int cy = class_2338.method_10071(entry.getLongKey()) * 16;
/* 243 */       int cz = class_2338.method_10083(entry.getLongKey()) * 16;
/*     */       
/* 245 */       class_2841<class_2680> container = (class_2841<class_2680>)entry.getValue();
/*     */       
/* 247 */       for (int x = 0; x < 16; x++) {
/* 248 */         for (int y = 0; y < 16; y++) {
/* 249 */           for (int z = 0; z < 16; z++) {
/* 250 */             class_2680 block = (class_2680)container.method_12321(x, y, z);
/* 251 */             if (block != EMPTY_STATE) {
/* 252 */               consumer.accept(cx + x, cy + y, cz + z, block);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   public LongSet keySet() {
/* 261 */     return this.values.keySet();
/*     */   }
/*     */   
/*     */   public ObjectSet<Long2ObjectMap.Entry<class_2841<class_2680>>> entrySet() {
/* 265 */     return this.values.long2ObjectEntrySet();
/*     */   }
/*     */   
/*     */   public void resetCachedLast() {
/* 269 */     this.lastId = PositionUtils.MIN_POSITION_LONG;
/* 270 */     this.last = null;
/*     */   }
/*     */   
/*     */   public class_2841<class_2680> getSection(int cx, int cy, int cz) {
/* 274 */     long id = class_2338.method_10064(cx, cy, cz);
/*     */     
/* 276 */     if (id != this.lastId) {
/* 277 */       this.lastId = id;
/* 278 */       this.last = (class_2841<class_2680>)this.values.get(id);
/*     */     } 
/*     */     
/* 281 */     return this.last;
/*     */   }
/*     */   
/*     */   public class_2841<class_2680> getSectionForCoord(int x, int y, int z) {
/* 285 */     return getSection(x >> 4, y >> 4, z >> 4);
/*     */   }
/*     */   
/*     */   public class_2841<class_2680> getOrCreateSectionForCoord(int x, int y, int z) {
/* 289 */     long id = class_2338.method_10064(x >> 4, y >> 4, z >> 4);
/* 290 */     return getOrCreateSection(id);
/*     */   }
/*     */   
/*     */   public class_2841<class_2680> getOrCreateSection(long id) {
/* 294 */     if (this.last == null || id != this.lastId) {
/* 295 */       this.lastId = id;
/* 296 */       this.last = (class_2841<class_2680>)this.values.computeIfAbsent(id, k -> new class_2841((class_2359)class_2248.field_10651, EMPTY_STATE, class_2841.class_6563.field_34569));
/*     */     } 
/*     */ 
/*     */     
/* 300 */     return this.last;
/*     */   }
/*     */   
/*     */   public void putSection(long id, class_2841<class_2680> palettedContainer) {
/* 304 */     if (this.last != null && id == this.lastId) {
/* 305 */       this.last = palettedContainer;
/*     */     }
/* 307 */     this.values.put(id, palettedContainer);
/*     */   }
/*     */   
/*     */   private static int pad8(int in) {
/* 311 */     return in + 7 & 0xFFFFFFF8;
/*     */   }
/*     */   
/*     */   public int estimateSizeInRAM() {
/* 315 */     int size = 32;
/*     */ 
/*     */     
/* 318 */     size += 64;
/* 319 */     int mapArrayLength = HashCommon.arraySize(this.values.size(), 0.75F);
/* 320 */     size += 16 + 8 * mapArrayLength;
/* 321 */     size += pad8(16 + 4 * mapArrayLength);
/* 322 */     size += 16;
/* 323 */     size += 16;
/*     */     ObjectIterator<class_2841<class_2680>> objectIterator;
/* 325 */     for (objectIterator = this.values.values().iterator(); objectIterator.hasNext(); ) { class_2841<class_2680> palettedContainer = objectIterator.next();
/* 326 */       size += 32;
/* 327 */       size += 128;
/* 328 */       size += 24;
/* 329 */       size += 24;
/*     */       
/* 331 */       class_2841.class_6561<class_2680> data = palettedContainer.field_34560;
/*     */ 
/*     */       
/* 334 */       class_6490 bitStorage = data.comp_118();
/* 335 */       if (bitStorage instanceof net.minecraft.class_6502)
/* 336 */       { size += 16; }
/* 337 */       else if (bitStorage instanceof class_3508) { class_3508 simpleBitStorage = (class_3508)bitStorage;
/* 338 */         size += 48;
/* 339 */         size += 16 + 8 * (simpleBitStorage.method_15212()).length; }
/*     */ 
/*     */ 
/*     */       
/* 343 */       class_2837<class_2680> palette = data.comp_119();
/* 344 */       if (palette instanceof net.minecraft.class_6564) {
/* 345 */         size += 32; continue;
/* 346 */       }  if (palette instanceof net.minecraft.class_2834) {
/* 347 */         size += 32;
/* 348 */         size += 80; continue;
/* 349 */       }  if (palette instanceof net.minecraft.class_2816) {
/* 350 */         size += 16; continue;
/* 351 */       }  if (palette instanceof class_2814) { class_2814<class_2680> hashMapPalette = (class_2814<class_2680>)palette;
/* 352 */         size += 32;
/* 353 */         size += 32;
/* 354 */         size += 3 * pad8(16 + 4 * (int)((1 << hashMapPalette.field_12822) / 0.8F)); }
/*     */        }
/*     */ 
/*     */ 
/*     */     
/* 359 */     size += 64;
/* 360 */     mapArrayLength = HashCommon.arraySize(this.blockEntities.size(), 0.75F);
/* 361 */     size += 16 + 8 * mapArrayLength;
/* 362 */     size += pad8(16 + 4 * mapArrayLength);
/* 363 */     size += 16;
/* 364 */     size += 16;
/*     */     
/* 366 */     for (objectIterator = this.blockEntities.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<Short2ObjectMap<CompressedBlockEntity>> entry = (Long2ObjectMap.Entry<Short2ObjectMap<CompressedBlockEntity>>)objectIterator.next();
/* 367 */       size += 64;
/* 368 */       mapArrayLength = HashCommon.arraySize(((Short2ObjectMap)entry.getValue()).size(), 0.75F);
/* 369 */       size += 16 + 2 * mapArrayLength;
/* 370 */       size += pad8(16 + 4 * mapArrayLength);
/* 371 */       size += 16;
/* 372 */       size += 16;
/*     */       
/* 374 */       for (ObjectIterator<Short2ObjectMap.Entry<CompressedBlockEntity>> objectIterator1 = ((Short2ObjectMap)entry.getValue()).short2ObjectEntrySet().iterator(); objectIterator1.hasNext(); ) { Short2ObjectMap.Entry<CompressedBlockEntity> entry2 = objectIterator1.next();
/*     */         
/* 376 */         size += 4;
/* 377 */         size++;
/* 378 */         size += (((CompressedBlockEntity)entry2.getValue()).compressed()).length; }
/*     */        }
/*     */ 
/*     */     
/* 382 */     return size;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\world_modification\BlockBuffer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */