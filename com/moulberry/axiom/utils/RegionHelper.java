/*     */ package com.moulberry.axiom.utils;
/*     */ import com.moulberry.axiom.ServerConfig;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.ClientBlockEntitySerializer;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import com.moulberry.axiom.world_modification.undo.AdditionalUndoOperation;
/*     */ import it.unimi.dsi.fastutil.longs.Long2LongFunction;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_7225;
/*     */ 
/*     */ public class RegionHelper {
/*     */   public static void pushBlockRegionChange(ChunkedBlockRegion blockRegion, String historyDescription) {
/*  31 */     pushBlockRegionChange(blockRegion, historyDescription, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void pushBlockRegionChange(ChunkedBlockRegion blockRegion, String historyDescription, int modifiers) {
/*  36 */     pushBlockRegionChange(blockRegion, null, historyDescription, modifiers);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void pushBlockRegionChange(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, String historyDescription, int modifiers) {
/*  41 */     pushBlockRegionChange(blockRegion, blockEntities, historyDescription, modifiers, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void pushBlockRegionChange(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, String historyDescription, int modifiers, AdditionalUndoOperation additionalUndoOperation) {
/*  46 */     if (blockRegion.isEmpty())
/*     */       return; 
/*  48 */     class_638 world = (class_310.method_1551()).field_1687;
/*  49 */     if (world == null)
/*     */       return; 
/*  51 */     class_2338 center = blockRegion.getCenter();
/*     */     
/*  53 */     LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/*  54 */     LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
/*  55 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*  56 */     class_2338.class_2339 mutable = new class_2338.class_2339();
/*     */     
/*  58 */     BlockBuffer forwards = new BlockBuffer();
/*  59 */     BlockBuffer backwards = new BlockBuffer();
/*     */     
/*  61 */     boolean keepExisting = ((modifiers & HistoryEntry.MODIFIER_KEEP_EXISTING) != 0);
/*  62 */     if (keepExisting) {
/*  63 */       modifiers &= HistoryEntry.MODIFIER_KEEP_EXISTING ^ 0xFFFFFFFF;
/*     */     }
/*  65 */     int modifiersFinal = modifiers;
/*     */     
/*  67 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/*  69 */     LongIterator longIterator = blockRegion.chunkKeySet().longIterator();
/*  70 */     while (longIterator.hasNext()) {
/*  71 */       long pos = longIterator.nextLong();
/*  72 */       int cx = class_2338.method_10061(pos);
/*  73 */       int cy = class_2338.method_10071(pos);
/*  74 */       int cz = class_2338.method_10083(pos);
/*     */       
/*  76 */       int sectionIndex = world.method_31603(cy);
/*  77 */       if (sectionIndex < 0 || sectionIndex >= world.method_32890())
/*     */         continue; 
/*  79 */       class_2818 chunk = (class_2818)world.method_8402(cx, cz, class_2806.field_12803, false);
/*  80 */       if (chunk == null) {
/*  81 */         longOpenHashSet2.add(pos); continue;
/*     */       } 
/*  83 */       class_2826 section = chunk.method_38259(sectionIndex);
/*  84 */       long2ObjectOpenHashMap.put(pos, section.method_12265());
/*     */     } 
/*     */ 
/*     */     
/*  88 */     ServerConfig serverConfig = (Axiom.getInstance()).serverConfig;
/*     */     
/*  90 */     long2ObjectOpenHashMap.forEach((cpos, container) -> {
/*     */           int cx = class_2338.method_10061(cpos.longValue());
/*     */           
/*     */           int cy = class_2338.method_10071(cpos.longValue());
/*     */           
/*     */           int cz = class_2338.method_10083(cpos.longValue());
/*     */           
/*     */           class_2680[] blocks = blockRegion.getChunk(cx, cy, cz);
/*     */           
/*     */           if (blocks == null) {
/*     */             return;
/*     */           }
/*     */           class_2841<class_2680> forwardsContainer = forwards.getOrCreateSection(cpos.longValue());
/*     */           class_2841<class_2680> backwardsContainer = backwards.getOrCreateSection(cpos.longValue());
/*     */           int index = 0;
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               for (int x = 0; x < 16; x++) {
/*     */                 class_2680 pasteState = blocks[index++];
/*     */                 if (pasteState != null) {
/*     */                   class_2680 existingState = (class_2680)container.method_12321(x, y, z);
/*     */                   if (!keepExisting || existingState.method_26215()) {
/*     */                     int toX = x + cx * 16;
/*     */                     int toY = y + cy * 16;
/*     */                     int toZ = z + cz * 16;
/*     */                     forwardsContainer.method_16678(x, y, z, pasteState);
/*     */                     backwardsContainer.method_16678(x, y, z, existingState);
/*     */                     if (serverConfig.blocksWithCustomData().contains(existingState.method_26204())) {
/*     */                       needNbt.add(class_2338.method_10064(toX, toY, toZ));
/*     */                     } else if (existingState.method_31709()) {
/*     */                       class_2586 blockEntity = world.method_8321((class_2338)mutable.method_10103(toX, toY, toZ));
/*     */                       if (blockEntity != null) {
/*     */                         class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/*     */                         if (nbt != null) {
/*     */                           if (!nbt.method_33133()) {
/*     */                             CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/*     */                             backwards.putBlockEntity(toX, toY, toZ, compressedBlockEntity);
/*     */                           } 
/*     */                         } else {
/*     */                           needNbt.add(mutable.method_10063());
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/* 139 */     if (longOpenHashSet1.isEmpty() && longOpenHashSet2.isEmpty()) {
/* 140 */       if (blockEntities != null) {
/* 141 */         for (ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = blockEntities.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/* 142 */           long pos = entry.getLongKey();
/* 143 */           int x = class_2338.method_10061(pos);
/* 144 */           int y = class_2338.method_10071(pos);
/* 145 */           int z = class_2338.method_10083(pos);
/* 146 */           if (forwards.get(x, y, z) != BlockBuffer.EMPTY_STATE) {
/* 147 */             forwards.putBlockEntity(x, y, z, (CompressedBlockEntity)entry.getValue());
/*     */           } }
/*     */       
/*     */       }
/* 151 */       Dispatcher.push(new HistoryEntry(forwards, backwards, center, historyDescription, modifiers, additionalUndoOperation));
/*     */     } else {
/* 153 */       Position2ObjectMap<class_2680> copiedBlocks = blockRegion.copyBlockData();
/*     */       
/* 155 */       Dispatcher.requestChunkData((LongSet)longOpenHashSet1, (LongSet)longOpenHashSet2, true, (compressedBlockEntities, chunkSections) -> {
/*     */             class_2680 air = class_2246.field_10124.method_9564();
/*     */             Long2ObjectOpenHashMap long2ObjectOpenHashMap = (blockEntities == null) ? null : new Long2ObjectOpenHashMap(blockEntities);
/*     */             chunkSections.forEach(());
/*     */             compressedBlockEntities.forEach(());
/*     */             if (long2ObjectOpenHashMap != null) {
/*     */               ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = long2ObjectOpenHashMap.long2ObjectEntrySet().iterator();
/*     */               while (objectIterator.hasNext()) {
/*     */                 Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/*     */                 long pos = entry.getLongKey();
/*     */                 int x = class_2338.method_10061(pos);
/*     */                 int y = class_2338.method_10071(pos);
/*     */                 int z = class_2338.method_10083(pos);
/*     */                 if (forwards.get(x, y, z) != BlockBuffer.EMPTY_STATE) {
/*     */                   forwards.putBlockEntity(x, y, z, (CompressedBlockEntity)entry.getValue());
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             Dispatcher.push(new HistoryEntry(forwards, backwards, center, historyDescription, modifiersFinal, additionalUndoOperation));
/*     */           });
/*     */     } 
/*     */   }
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
/*     */ 
/*     */   
/*     */   public static void pushBlockBufferChange(BlockBuffer forwards, class_2338 center, String historyDescription, AdditionalUndoOperation additionalUndoOperation) {
/* 213 */     class_638 world = (class_310.method_1551()).field_1687;
/* 214 */     if (world == null)
/*     */       return; 
/* 216 */     LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/* 217 */     LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
/* 218 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 219 */     class_2338.class_2339 mutable = new class_2338.class_2339();
/*     */     
/* 221 */     BlockBuffer backwards = new BlockBuffer();
/*     */     
/* 223 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 225 */     LongIterator longIterator = forwards.keySet().longIterator();
/* 226 */     while (longIterator.hasNext()) {
/* 227 */       long pos = longIterator.nextLong();
/* 228 */       int cx = class_2338.method_10061(pos);
/* 229 */       int cy = class_2338.method_10071(pos);
/* 230 */       int cz = class_2338.method_10083(pos);
/*     */       
/* 232 */       int sectionIndex = world.method_31603(cy);
/* 233 */       if (sectionIndex < 0 || sectionIndex >= world.method_32890())
/*     */         continue; 
/* 235 */       class_2818 chunk = (class_2818)world.method_8402(cx, cz, class_2806.field_12803, false);
/* 236 */       if (chunk == null) {
/* 237 */         longOpenHashSet2.add(pos); continue;
/*     */       } 
/* 239 */       class_2826 section = chunk.method_38259(sectionIndex);
/* 240 */       long2ObjectOpenHashMap.put(pos, section.method_12265());
/*     */     } 
/*     */ 
/*     */     
/* 244 */     ServerConfig serverConfig = (Axiom.getInstance()).serverConfig;
/*     */     
/* 246 */     long2ObjectOpenHashMap.forEach((cpos, container) -> {
/*     */           int cx = class_2338.method_10061(cpos.longValue());
/*     */           
/*     */           int cy = class_2338.method_10071(cpos.longValue());
/*     */           
/*     */           int cz = class_2338.method_10083(cpos.longValue());
/*     */           
/*     */           class_2841<class_2680> blocks = forwards.getSection(cx, cy, cz);
/*     */           
/*     */           if (blocks == null) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2841<class_2680> backwardsContainer = backwards.getOrCreateSection(cpos.longValue());
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               for (int x = 0; x < 16; x++) {
/*     */                 class_2680 pasteState = (class_2680)blocks.method_12321(x, y, z);
/*     */                 if (pasteState != BlockBuffer.EMPTY_STATE) {
/*     */                   class_2680 existingState = (class_2680)container.method_12321(x, y, z);
/*     */                   int toX = x + cx * 16;
/*     */                   int toY = y + cy * 16;
/*     */                   int toZ = z + cz * 16;
/*     */                   backwardsContainer.method_16678(x, y, z, existingState);
/*     */                   if (serverConfig.blocksWithCustomData().contains(existingState.method_26204())) {
/*     */                     needNbt.add(class_2338.method_10064(toX, toY, toZ));
/*     */                   } else if (existingState.method_31709()) {
/*     */                     class_2586 blockEntity = world.method_8321((class_2338)mutable.method_10103(toX, toY, toZ));
/*     */                     if (blockEntity != null) {
/*     */                       class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/*     */                       if (nbt != null) {
/*     */                         if (!nbt.method_33133()) {
/*     */                           CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/*     */                           backwards.putBlockEntity(toX, toY, toZ, compressedBlockEntity);
/*     */                         } 
/*     */                       } else {
/*     */                         needNbt.add(mutable.method_10063());
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/* 291 */     if (longOpenHashSet1.isEmpty() && longOpenHashSet2.isEmpty()) {
/* 292 */       Dispatcher.push(new HistoryEntry(forwards, backwards, center, historyDescription, 0, additionalUndoOperation));
/*     */     } else {
/* 294 */       Dispatcher.requestChunkData((LongSet)longOpenHashSet1, (LongSet)longOpenHashSet2, true, (compressedBlockEntities, chunkSections) -> {
/*     */             class_2680 air = class_2246.field_10124.method_9564();
/*     */             chunkSections.forEach(());
/*     */             compressedBlockEntities.forEach(());
/*     */             Dispatcher.push(new HistoryEntry(forwards, backwards, center, historyDescription, 0, additionalUndoOperation));
/*     */           });
/*     */     } 
/*     */   }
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
/*     */   public static void pushBlockRegionChangeOffset(ChunkedBlockRegion blockRegion, class_2338 offset, String historyDescription, int modifiers) {
/* 336 */     pushBlockRegionChangeOffset(blockRegion, null, offset, historyDescription, modifiers);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void pushBlockRegionChangeOffset(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, class_2338 offset, String historyDescription, int modifiers) {
/* 341 */     pushBlockRegionChangeOffset(blockRegion, blockEntities, offset, historyDescription, modifiers, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pushBlockRegionChangeOffset(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, class_2338 offset, String historyDescription, int modifiers, AdditionalUndoOperation additionalUndoOperation) {
/* 347 */     if (blockRegion.isEmpty())
/* 348 */       return;  if (offset.method_10263() == 0 && offset.method_10264() == 0 && offset.method_10260() == 0) {
/* 349 */       pushBlockRegionChange(blockRegion, blockEntities, historyDescription, modifiers, additionalUndoOperation);
/*     */       
/*     */       return;
/*     */     } 
/* 353 */     class_638 world = (class_310.method_1551()).field_1687;
/* 354 */     if (world == null)
/*     */       return; 
/* 356 */     class_2338 center = blockRegion.getCenter();
/*     */     
/* 358 */     int minX = blockRegion.min().method_10263();
/* 359 */     int minY = blockRegion.min().method_10264();
/* 360 */     int minZ = blockRegion.min().method_10260();
/* 361 */     int maxX = blockRegion.max().method_10263();
/* 362 */     int maxY = blockRegion.max().method_10264();
/* 363 */     int maxZ = blockRegion.max().method_10260();
/*     */     
/* 365 */     int worldMinX = minX + offset.method_10263();
/* 366 */     int worldMinY = minY + offset.method_10264();
/* 367 */     int worldMinZ = minZ + offset.method_10260();
/* 368 */     int worldMaxX = maxX + offset.method_10263();
/* 369 */     int worldMaxY = maxY + offset.method_10264();
/* 370 */     int worldMaxZ = maxZ + offset.method_10260();
/*     */     
/* 372 */     LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/* 373 */     LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
/* 374 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 375 */     class_2338.class_2339 mutable = new class_2338.class_2339();
/*     */     
/* 377 */     BlockBuffer forwards = new BlockBuffer();
/* 378 */     BlockBuffer backwards = new BlockBuffer();
/*     */     
/* 380 */     boolean keepExisting = ((modifiers & HistoryEntry.MODIFIER_KEEP_EXISTING) != 0);
/* 381 */     if (keepExisting) {
/* 382 */       modifiers &= HistoryEntry.MODIFIER_KEEP_EXISTING ^ 0xFFFFFFFF;
/*     */     }
/* 384 */     int modifiersFinal = modifiers;
/*     */     
/* 386 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 388 */     int chunkOffsetX = offset.method_10263() >> 4;
/* 389 */     int chunkOffsetY = offset.method_10264() >> 4;
/* 390 */     int chunkOffsetZ = offset.method_10260() >> 4;
/*     */     
/* 392 */     LongIterator longIterator = blockRegion.chunkKeySet().longIterator();
/* 393 */     while (longIterator.hasNext()) {
/* 394 */       long regionPos = longIterator.nextLong();
/* 395 */       int cx = class_2338.method_10061(regionPos) + chunkOffsetX;
/* 396 */       int cy = class_2338.method_10071(regionPos) + chunkOffsetY;
/* 397 */       int cz = class_2338.method_10083(regionPos) + chunkOffsetZ;
/*     */       
/* 399 */       for (int cxo = 0; cxo <= 1; cxo++) {
/* 400 */         for (int cyo = 0; cyo <= 1; cyo++) {
/* 401 */           for (int czo = 0; czo <= 1; czo++) {
/* 402 */             int ncx = cx + cxo;
/* 403 */             int ncy = cy + cyo;
/* 404 */             int ncz = cz + czo;
/*     */             
/* 406 */             long chunkPos = class_2338.method_10064(ncx, ncy, ncz);
/* 407 */             if (!long2ObjectOpenHashMap.containsKey(chunkPos) && !longOpenHashSet2.contains(chunkPos))
/*     */             {
/* 409 */               if (ncx * 16 + 15 >= worldMinX && 
/* 410 */                 ncy * 16 + 15 >= worldMinY && 
/* 411 */                 ncz * 16 + 15 >= worldMinZ && 
/* 412 */                 ncx * 16 <= worldMaxX && 
/* 413 */                 ncy * 16 <= worldMaxY && 
/* 414 */                 ncz * 16 <= worldMaxZ) {
/*     */                 
/* 416 */                 int sectionIndex = world.method_31603(ncy);
/* 417 */                 if (sectionIndex >= 0 && sectionIndex < world.method_32890()) {
/*     */                   
/* 419 */                   class_2818 chunk = (class_2818)world.method_8402(ncx, ncz, class_2806.field_12803, false);
/* 420 */                   if (chunk == null) {
/* 421 */                     longOpenHashSet2.add(chunkPos);
/*     */                   } else {
/* 423 */                     class_2826 section = chunk.method_38259(sectionIndex);
/* 424 */                     long2ObjectOpenHashMap.put(chunkPos, section.method_12265());
/*     */                   } 
/*     */                 } 
/*     */               }  } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 431 */     }  ServerConfig serverConfig = (Axiom.getInstance()).serverConfig;
/*     */     
/* 433 */     long2ObjectOpenHashMap.forEach((cpos, container) -> {
/*     */           int cx = class_2338.method_10061(cpos.longValue());
/*     */           
/*     */           int cy = class_2338.method_10071(cpos.longValue());
/*     */           
/*     */           int cz = class_2338.method_10083(cpos.longValue());
/*     */           
/*     */           int xo = cx * 16 - offset.method_10263();
/*     */           
/*     */           int yo = cy * 16 - offset.method_10264();
/*     */           
/*     */           int zo = cz * 16 - offset.method_10260();
/*     */           
/*     */           class_2841<class_2680> forwardsContainer = forwards.getOrCreateSection(cpos.longValue());
/*     */           class_2841<class_2680> backwardsContainer = backwards.getOrCreateSection(cpos.longValue());
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               for (int x = 0; x < 16; x++) {
/*     */                 class_2680 pasteState = blockRegion.getBlockStateOrNull(x + xo, y + yo, z + zo);
/*     */                 if (pasteState != null) {
/*     */                   class_2680 existingState = (class_2680)container.method_12321(x, y, z);
/*     */                   if (!keepExisting || existingState.method_26215()) {
/*     */                     int toX = x + cx * 16;
/*     */                     int toY = y + cy * 16;
/*     */                     int toZ = z + cz * 16;
/*     */                     forwardsContainer.method_16678(x, y, z, pasteState);
/*     */                     backwardsContainer.method_16678(x, y, z, existingState);
/*     */                     if (serverConfig.blocksWithCustomData().contains(existingState.method_26204())) {
/*     */                       needNbt.add(class_2338.method_10064(toX, toY, toZ));
/*     */                     } else if (existingState.method_31709()) {
/*     */                       class_2586 blockEntity = world.method_8321((class_2338)mutable.method_10103(toX, toY, toZ));
/*     */                       if (blockEntity != null) {
/*     */                         class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/*     */                         if (nbt != null) {
/*     */                           if (!nbt.method_33133()) {
/*     */                             CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/*     */                             backwards.putBlockEntity(toX, toY, toZ, compressedBlockEntity);
/*     */                           } 
/*     */                         } else {
/*     */                           needNbt.add(mutable.method_10063());
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/* 482 */     if (longOpenHashSet1.isEmpty() && longOpenHashSet2.isEmpty()) {
/* 483 */       if (blockEntities != null) {
/* 484 */         for (ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = blockEntities.long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/* 485 */           long pos = entry.getLongKey();
/* 486 */           int x = class_2338.method_10061(pos);
/* 487 */           int y = class_2338.method_10071(pos);
/* 488 */           int z = class_2338.method_10083(pos);
/* 489 */           if (forwards.get(x + offset.method_10263(), y + offset.method_10264(), z + offset.method_10260()) != BlockBuffer.EMPTY_STATE) {
/* 490 */             forwards.putBlockEntity(x + offset.method_10263(), y + offset.method_10264(), z + offset.method_10260(), (CompressedBlockEntity)entry.getValue());
/*     */           } }
/*     */       
/*     */       }
/* 494 */       Dispatcher.push(new HistoryEntry(forwards, backwards, center.method_10081((class_2382)offset), historyDescription, modifiers, additionalUndoOperation));
/*     */     } else {
/* 496 */       Position2ObjectMap<class_2680> copiedBlocks = blockRegion.copyBlockData();
/* 497 */       Long2ObjectOpenHashMap long2ObjectOpenHashMap1 = (blockEntities == null) ? null : new Long2ObjectOpenHashMap(blockEntities);
/*     */       
/* 499 */       Dispatcher.requestChunkData((LongSet)longOpenHashSet1, (LongSet)longOpenHashSet2, true, (compressedBlockEntities, chunkSections) -> {
/*     */             class_2680 air = class_2246.field_10124.method_9564();
/*     */             chunkSections.forEach(());
/*     */             compressedBlockEntities.forEach(());
/*     */             if (copiedBlockEntities != null) {
/*     */               ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = copiedBlockEntities.long2ObjectEntrySet().iterator();
/*     */               while (objectIterator.hasNext()) {
/*     */                 Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/*     */                 long pos = entry.getLongKey();
/*     */                 int x = class_2338.method_10061(pos);
/*     */                 int y = class_2338.method_10071(pos);
/*     */                 int z = class_2338.method_10083(pos);
/*     */                 if (forwards.get(x + offset.method_10263(), y + offset.method_10264(), z + offset.method_10260()) != BlockBuffer.EMPTY_STATE) {
/*     */                   forwards.putBlockEntity(x + offset.method_10263(), y + offset.method_10264(), z + offset.method_10260(), (CompressedBlockEntity)entry.getValue());
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             Dispatcher.push(new HistoryEntry(forwards, backwards, center.method_10081((class_2382)offset), historyDescription, modifiersFinal, additionalUndoOperation));
/*     */           });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class NbtTarget
/*     */     extends Record
/*     */   {
/*     */     private final boolean forwards;
/*     */ 
/*     */ 
/*     */     
/*     */     private final int x;
/*     */ 
/*     */ 
/*     */     
/*     */     private final int y;
/*     */ 
/*     */     
/*     */     private final int z;
/*     */ 
/*     */ 
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/utils/RegionHelper$NbtTarget;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #555	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/RegionHelper$NbtTarget;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/utils/RegionHelper$NbtTarget;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #555	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/utils/RegionHelper$NbtTarget;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public NbtTarget(boolean forwards, int x, int y, int z) {
/* 555 */       this.forwards = forwards; this.x = x; this.y = y; this.z = z; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/utils/RegionHelper$NbtTarget;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #555	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/utils/RegionHelper$NbtTarget;
/* 555 */       //   0	8	1	o	Ljava/lang/Object; } public boolean forwards() { return this.forwards; } public int x() { return this.x; } public int y() { return this.y; } public int z() { return this.z; }
/*     */      }
/*     */   
/*     */   public static void pushBlockRegionChangeWithNBT(ChunkedBlockRegion blockRegion, String historyDescription, int modifiers, Long2LongFunction nbtLocationFunction) {
/* 559 */     pushBlockRegionChangeWithNBT(blockRegion, historyDescription, modifiers, nbtLocationFunction, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pushBlockRegionChangeWithNBT(ChunkedBlockRegion blockRegion, String historyDescription, int modifiers, Long2LongFunction nbtLocationFunction, AdditionalUndoOperation additionalUndoOperation) {
/* 565 */     if (blockRegion.isEmpty())
/*     */       return; 
/* 567 */     class_638 world = (class_310.method_1551()).field_1687;
/* 568 */     if (world == null)
/*     */       return; 
/* 570 */     class_2338 center = blockRegion.getCenter();
/*     */     
/* 572 */     BlockBuffer setOperation = new BlockBuffer();
/* 573 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 575 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 577 */     boolean keepExisting = ((modifiers & HistoryEntry.MODIFIER_KEEP_EXISTING) != 0);
/* 578 */     if (keepExisting) {
/* 579 */       modifiers &= HistoryEntry.MODIFIER_KEEP_EXISTING ^ 0xFFFFFFFF;
/*     */     }
/*     */     
/* 582 */     blockRegion.forEachChunk((cx, cy, cz, data) -> {
/*     */           if (cy < world.method_32891() || cy > world.method_31597()) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2818 chunk = (class_2818)world.method_8402(cx, cz, class_2806.field_12803, false);
/*     */           
/*     */           if (chunk == null) {
/*     */             return;
/*     */           }
/*     */           class_2826 section = chunk.method_38259(chunk.method_31603(cy));
/*     */           class_2841<class_2680> container = section.method_12265();
/*     */           int wcx = cx * 16;
/*     */           int wcy = cy * 16;
/*     */           int wcz = cz * 16;
/*     */           int index = 0;
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               for (int x = 0; x < 16; x++) {
/*     */                 class_2680 state = data[index++];
/*     */                 if (state != null) {
/*     */                   class_2680 oldState = (class_2680)container.method_12321(x, y, z);
/*     */                   if (!keepExisting || oldState.method_26215()) {
/*     */                     setOperation.set(wcx + x, wcy + y, wcz + z, state);
/*     */                     previousBlocksForUndo.set(wcx + x, wcy + y, wcz + z, oldState);
/*     */                     long pos = class_2338.method_10064(wcx + x, wcy + y, wcz + z);
/*     */                     if (oldState.method_31709()) {
/*     */                       ((List<NbtTarget>)nbtMap.computeIfAbsent(pos, ())).add(new NbtTarget(false, wcx + x, wcy + y, wcz + z));
/*     */                     }
/*     */                     if (state.method_31709() && nbtLocationFunction != null) {
/*     */                       long fromPos = nbtLocationFunction.applyAsLong(pos);
/*     */                       ((List<NbtTarget>)nbtMap.computeIfAbsent(fromPos, ())).add(new NbtTarget(true, wcx + x, wcy + y, wcz + z));
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/* 621 */     pushBlockBufferChangeWithNBT((class_1937)world, setOperation, previousBlocksForUndo, center, historyDescription, modifiers, (Long2ObjectMap<List<NbtTarget>>)long2ObjectOpenHashMap, true, additionalUndoOperation);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pushBlockBufferChangeWithNBT(class_1937 world, BlockBuffer forwards, BlockBuffer backwards, class_2338 center, String historyDescription, int modifiers, Long2ObjectMap<List<NbtTarget>> nbtMap, boolean tryResolve) {
/* 627 */     pushBlockBufferChangeWithNBT(world, forwards, backwards, center, historyDescription, modifiers, nbtMap, tryResolve, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void pushBlockBufferChangeWithNBT(class_1937 world, BlockBuffer forwards, BlockBuffer backwards, class_2338 center, String historyDescription, int modifiers, Long2ObjectMap<List<NbtTarget>> nbtMap, boolean tryResolve, AdditionalUndoOperation additionalUndoOperation) {
/* 632 */     if (tryResolve) {
/* 633 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 634 */       ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*     */       
/* 636 */       ObjectIterator<Long2ObjectMap.Entry<List<NbtTarget>>> iterator = nbtMap.long2ObjectEntrySet().iterator();
/* 637 */       while (iterator.hasNext()) {
/* 638 */         Long2ObjectMap.Entry<List<NbtTarget>> element = (Long2ObjectMap.Entry<List<NbtTarget>>)iterator.next();
/*     */         
/* 640 */         long pos = element.getLongKey();
/* 641 */         mutableBlockPos.method_16363(pos);
/* 642 */         class_2586 blockEntity = world.method_8500((class_2338)mutableBlockPos).method_12201((class_2338)mutableBlockPos, class_2818.class_2819.field_12859);
/*     */         
/* 644 */         if (blockEntity != null) {
/* 645 */           class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/* 646 */           if (nbt != null) {
/* 647 */             if (!nbt.method_33133()) {
/* 648 */               CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/* 649 */               for (NbtTarget target : element.getValue()) {
/* 650 */                 if (target.forwards) {
/* 651 */                   if (forwards.get(target.x, target.y, target.z) != BlockBuffer.EMPTY_STATE)
/* 652 */                     forwards.putBlockEntity(target.x, target.y, target.z, compressedBlockEntity); 
/*     */                   continue;
/*     */                 } 
/* 655 */                 if (backwards.get(target.x, target.y, target.z) != BlockBuffer.EMPTY_STATE) {
/* 656 */                   backwards.putBlockEntity(target.x, target.y, target.z, compressedBlockEntity);
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             
/* 661 */             iterator.remove();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 667 */     if (nbtMap.isEmpty()) {
/* 668 */       Dispatcher.push(new HistoryEntry(forwards, backwards, center, historyDescription, modifiers, additionalUndoOperation));
/*     */     } else {
/* 670 */       Dispatcher.requestChunkData(nbtMap.keySet(), null, false, (compressedBlockEntities, chunkSections) -> {
/*     */             try {
/*     */               ObjectIterator<Long2ObjectMap.Entry<CompressedBlockEntity>> objectIterator = compressedBlockEntities.long2ObjectEntrySet().iterator();
/*     */               while (objectIterator.hasNext()) {
/*     */                 Long2ObjectMap.Entry<CompressedBlockEntity> entry = objectIterator.next();
/*     */                 List<NbtTarget> targets = (List<NbtTarget>)nbtMap.get(entry.getLongKey());
/*     */                 if (targets != null)
/*     */                   for (NbtTarget target : targets) {
/*     */                     if (target.forwards) {
/*     */                       if (forwards.get(target.x, target.y, target.z) != BlockBuffer.EMPTY_STATE) {
/*     */                         forwards.putBlockEntity(target.x, target.y, target.z, (CompressedBlockEntity)entry.getValue());
/*     */                       }
/*     */                       continue;
/*     */                     } 
/*     */                     if (backwards.get(target.x, target.y, target.z) != BlockBuffer.EMPTY_STATE) {
/*     */                       backwards.putBlockEntity(target.x, target.y, target.z, (CompressedBlockEntity)entry.getValue());
/*     */                     }
/*     */                   }  
/*     */               } 
/*     */               Dispatcher.push(new HistoryEntry(forwards, backwards, center, historyDescription, modifiers, additionalUndoOperation));
/* 690 */             } catch (Exception e) {
/*     */               e.printStackTrace();
/*     */             } 
/*     */           });
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void pushBooleanRegionChange(ChunkedBooleanRegion booleanRegion, class_2680 fillState, String historyDescription) {
/* 699 */     pushPositionSetRegionChange(booleanRegion.unsafeGetPositionSet(), fillState, booleanRegion.getCenter(), historyDescription, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pushPositionSetRegionChange(PositionSet positionSet, class_2680 fillState, class_2338 center, String historyDescription, int modifiers) {
/* 705 */     if (positionSet.count() <= 0)
/*     */       return; 
/* 707 */     class_638 world = (class_310.method_1551()).field_1687;
/* 708 */     if (world == null)
/*     */       return; 
/* 710 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 711 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 712 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 714 */     BlockBuffer forwards = new BlockBuffer();
/* 715 */     BlockBuffer backwards = new BlockBuffer();
/*     */     
/* 717 */     boolean keepExisting = ((modifiers & HistoryEntry.MODIFIER_KEEP_EXISTING) != 0);
/* 718 */     if (keepExisting) {
/* 719 */       modifiers &= HistoryEntry.MODIFIER_KEEP_EXISTING ^ 0xFFFFFFFF;
/*     */     }
/*     */     
/* 722 */     positionSet.forEachChunk((cx, cy, cz, data) -> {
/*     */           if (cy < world.method_32891() || cy > world.method_31597()) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2818 chunk = (class_2818)world.method_8402(cx, cz, class_2806.field_12803, false);
/*     */           
/*     */           if (chunk == null) {
/*     */             return;
/*     */           }
/*     */           class_2826 section = chunk.method_38259(world.method_31603(cy));
/*     */           class_2841<class_2680> container = section.method_12265();
/*     */           int wcx = cx * 16;
/*     */           int wcy = cy * 16;
/*     */           int wcz = cz * 16;
/*     */           int index = 0;
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               short line = data[index++];
/*     */               if (line != 0) {
/*     */                 for (int x = 0; x < 16; x++) {
/*     */                   if ((line & 1 << x) != 0) {
/*     */                     class_2680 oldState = (class_2680)container.method_12321(x, y, z);
/*     */                     if (!keepExisting || oldState.method_26215()) {
/*     */                       forwards.set(wcx + x, wcy + y, wcz + z, fillState);
/*     */                       backwards.set(wcx + x, wcy + y, wcz + z, oldState);
/*     */                       if (oldState.method_31709()) {
/*     */                         mutableBlockPos.method_10103(wcx + x, wcy + y, wcz + z);
/*     */                         class_2586 blockEntity = chunk.method_12201((class_2338)mutableBlockPos, class_2818.class_2819.field_12859);
/*     */                         if (blockEntity != null) {
/*     */                           class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/*     */                           if (nbt != null) {
/*     */                             if (!nbt.method_33133()) {
/*     */                               CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/*     */                               backwards.putBlockEntity(wcx + x, wcy + y, wcz + z, compressedBlockEntity);
/*     */                             } 
/*     */                           } else {
/*     */                             ((List<NbtTarget>)nbtMap.computeIfAbsent(mutableBlockPos.method_10063(), ())).add(new NbtTarget(false, wcx + x, wcy + y, wcz + z));
/*     */                           } 
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           } 
/*     */         });
/* 770 */     pushBlockBufferChangeWithNBT((class_1937)world, forwards, backwards, center, historyDescription, modifiers, (Long2ObjectMap<List<NbtTarget>>)long2ObjectOpenHashMap, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pushPositionSetRegionChangeWithNBT(PositionSet positionSet, class_2680 fillState, class_2338 center, String historyDescription, int modifiers, Long2LongFunction nbtLocationFunction) {
/* 776 */     if (positionSet.count() <= 0)
/*     */       return; 
/* 778 */     class_638 world = (class_310.method_1551()).field_1687;
/* 779 */     if (world == null)
/*     */       return; 
/* 781 */     BlockBuffer setOperation = new BlockBuffer();
/* 782 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 784 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/* 786 */     positionSet.forEachChunk((cx, cy, cz, data) -> {
/*     */           if (cy < world.method_32891() || cy > world.method_31597()) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2818 chunk = (class_2818)world.method_8402(cx, cz, class_2806.field_12803, false);
/*     */           
/*     */           if (chunk == null) {
/*     */             return;
/*     */           }
/*     */           class_2826 section = chunk.method_38259(world.method_31603(cy));
/*     */           class_2841<class_2680> container = section.method_12265();
/*     */           int wcx = cx * 16;
/*     */           int wcy = cy * 16;
/*     */           int wcz = cz * 16;
/*     */           int index = 0;
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               short line = data[index++];
/*     */               if (line != 0) {
/*     */                 for (int x = 0; x < 16; x++) {
/*     */                   if ((line & 1 << x) != 0) {
/*     */                     class_2680 oldState = (class_2680)container.method_12321(x, y, z);
/*     */                     setOperation.set(wcx + x, wcy + y, wcz + z, fillState);
/*     */                     previousBlocksForUndo.set(wcx + x, wcy + y, wcz + z, oldState);
/*     */                     long pos = class_2338.method_10064(wcx + x, wcy + y, wcz + z);
/*     */                     if (oldState.method_31709()) {
/*     */                       ((List<NbtTarget>)nbtMap.computeIfAbsent(pos, ())).add(new NbtTarget(false, wcx + x, wcy + y, wcz + z));
/*     */                     }
/*     */                     if (fillState.method_31709() && nbtLocationFunction != null) {
/*     */                       long fromPos = nbtLocationFunction.applyAsLong(pos);
/*     */                       ((List<NbtTarget>)nbtMap.computeIfAbsent(fromPos, ())).add(new NbtTarget(true, wcx + x, wcy + y, wcz + z));
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           } 
/*     */         });
/* 825 */     pushBlockBufferChangeWithNBT((class_1937)world, setOperation, previousBlocksForUndo, center, historyDescription, modifiers, (Long2ObjectMap<List<NbtTarget>>)long2ObjectOpenHashMap, true);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\RegionHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */