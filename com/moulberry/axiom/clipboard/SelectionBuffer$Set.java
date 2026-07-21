/*     */ package com.moulberry.axiom.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.ServerConfig;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.ClientBlockEntitySerializer;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2586;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_2841;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_7225;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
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
/*     */ 
/*     */ 
/*     */ public final class Set
/*     */   implements SelectionBuffer
/*     */ {
/*     */   public ChunkedBooleanRegion selectionRegion;
/* 191 */   private SelectionHistoryElement cachedHistoryElement = null;
/*     */   
/*     */   public Set(ChunkedBooleanRegion selectionRegion) {
/* 194 */     this.selectionRegion = selectionRegion;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 199 */     if (this.selectionRegion != null) {
/* 200 */       this.selectionRegion.close();
/* 201 */       this.selectionRegion = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 207 */     return this.selectionRegion.count();
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public class_2338 center() {
/* 212 */     return this.selectionRegion.getCenter();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public class_2338 min() {
/* 217 */     return this.selectionRegion.min();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public class_2338 max() {
/* 222 */     return this.selectionRegion.max();
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionHistoryElement createHistoryElement() {
/* 227 */     if (this.cachedHistoryElement == null) {
/* 228 */       this.cachedHistoryElement = new SelectionHistoryElement.Set(this.selectionRegion.copyPositionSet());
/*     */     }
/* 230 */     return this.cachedHistoryElement;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(int x, int y, int z) {
/* 235 */     return this.selectionRegion.contains(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 240 */     assert this.selectionRegion.count() > 0;
/* 241 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer modify(UnaryOperator<ChunkedBooleanRegion> consumer, boolean history) {
/* 246 */     class_2338 oldCenter = center();
/* 247 */     int oldCount = size();
/* 248 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/* 249 */     this.cachedHistoryElement = null;
/*     */     
/* 251 */     ChunkedBooleanRegion chunkedBooleanRegion = consumer.apply(this.selectionRegion);
/* 252 */     if (chunkedBooleanRegion != this.selectionRegion) {
/* 253 */       this.selectionRegion.close();
/* 254 */       this.selectionRegion = chunkedBooleanRegion;
/*     */     } 
/*     */     
/* 257 */     if (this.selectionRegion.count() == 0) {
/* 258 */       if (history) Dispatcher.clearActiveSelectionHistory(); 
/* 259 */       close();
/* 260 */       return EMPTY;
/*     */     } 
/*     */     
/* 263 */     SelectionBuffer buffer = optimize();
/* 264 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/* 265 */     return buffer;
/*     */   }
/*     */   
/*     */   public SelectionBuffer addAABB(class_2338 min, class_2338 max, boolean history) {
/*     */     SelectionBuffer buffer;
/* 270 */     class_2338 oldCenter = center();
/* 271 */     int oldCount = size();
/* 272 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*     */ 
/*     */     
/* 275 */     if (min.method_10263() <= this.selectionRegion.min().method_10263() && min
/* 276 */       .method_10264() <= this.selectionRegion.min().method_10264() && min
/* 277 */       .method_10260() <= this.selectionRegion.min().method_10260() && max
/* 278 */       .method_10263() >= this.selectionRegion.max().method_10263() && max
/* 279 */       .method_10264() >= this.selectionRegion.max().method_10264() && max
/* 280 */       .method_10260() >= this.selectionRegion.max().method_10260()) {
/* 281 */       close();
/* 282 */       buffer = new SelectionBuffer.AABB(min, max);
/*     */     } else {
/* 284 */       if (!SelectionBuffer.addAABBToBooleanRegion(this.selectionRegion, min, max)) {
/* 285 */         return this;
/*     */       }
/* 287 */       this.cachedHistoryElement = null;
/* 288 */       buffer = optimize();
/*     */     } 
/*     */     
/* 291 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/* 292 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer subtractAABB(class_2338 min, class_2338 max, boolean history) {
/* 297 */     class_2338 oldCenter = center();
/* 298 */     int oldCount = size();
/* 299 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*     */     
/* 301 */     if (!this.selectionRegion.subtractAABB(min, max)) {
/* 302 */       return this;
/*     */     }
/* 304 */     this.cachedHistoryElement = null;
/*     */     
/* 306 */     if (this.selectionRegion.count() == 0) {
/* 307 */       if (history) Dispatcher.clearActiveSelectionHistory(); 
/* 308 */       close();
/* 309 */       return EMPTY;
/*     */     } 
/*     */     
/* 312 */     SelectionBuffer buffer = optimize();
/* 313 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/* 314 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer intersectAABB(class_2338 min, class_2338 max, boolean history) {
/* 319 */     class_2338 oldCenter = center();
/* 320 */     int oldCount = size();
/* 321 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*     */     
/* 323 */     if (!this.selectionRegion.intersectAABB(min, max)) {
/* 324 */       return this;
/*     */     }
/* 326 */     this.cachedHistoryElement = null;
/*     */     
/* 328 */     if (this.selectionRegion.count() == 0) {
/* 329 */       if (history) Dispatcher.clearActiveSelectionHistory(); 
/* 330 */       close();
/* 331 */       return EMPTY;
/*     */     } 
/*     */     
/* 334 */     SelectionBuffer buffer = optimize();
/* 335 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/* 336 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer addSet(PositionSet set, boolean history) {
/* 341 */     class_2338 oldCenter = center();
/* 342 */     int oldCount = size();
/* 343 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/* 344 */     this.cachedHistoryElement = null;
/*     */     
/* 346 */     Objects.requireNonNull(this.selectionRegion); set.forEach(this.selectionRegion::add);
/*     */     
/* 348 */     SelectionBuffer buffer = optimize();
/* 349 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/* 350 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer subtractSet(PositionSet set, boolean history) {
/* 355 */     class_2338 oldCenter = center();
/* 356 */     int oldCount = size();
/* 357 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*     */     
/* 359 */     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/* 360 */     this.selectionRegion.forEach((x, y, z) -> {
/*     */           if (!set.contains(x, y, z))
/*     */             region.add(x, y, z); 
/*     */         });
/* 364 */     SelectionBuffer buffer = (new Set(region)).optimize();
/* 365 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/* 366 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer intersectSet(PositionSet set, boolean history) {
/* 371 */     class_2338 oldCenter = center();
/* 372 */     int oldCount = size();
/* 373 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*     */     
/* 375 */     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/* 376 */     if (set.count() < this.selectionRegion.count()) {
/* 377 */       set.forEach((x, y, z) -> {
/*     */             if (this.selectionRegion.contains(x, y, z)) {
/*     */               region.add(x, y, z);
/*     */             }
/*     */           });
/*     */     } else {
/* 383 */       this.selectionRegion.forEach((x, y, z) -> {
/*     */             if (set.contains(x, y, z)) {
/*     */               region.add(x, y, z);
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 390 */     SelectionBuffer buffer = (new Set(region)).optimize();
/* 391 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/* 392 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectionBuffer move(int x, int y, int z, boolean history) {
/* 397 */     class_2338 oldCenter = center();
/* 398 */     int oldCount = size();
/* 399 */     SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*     */     
/* 401 */     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/* 402 */     forEach((x1, y1, z1) -> region.add(x + x1, y + y1, z + z1));
/*     */     
/* 404 */     SelectionBuffer buffer = (new Set(region)).optimize();
/* 405 */     if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/* 406 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public void callDelete() {
/* 411 */     class_638 world = (class_310.method_1551()).field_1687;
/* 412 */     if (world == null)
/*     */       return; 
/* 414 */     BlockBuffer setOperation = new BlockBuffer();
/* 415 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 417 */     AtomicInteger changeCount = new AtomicInteger();
/*     */     
/* 419 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 420 */     this.selectionRegion.forEach((x, y, z) -> {
/*     */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           
/*     */           if (!block.method_26215()) {
/*     */             setOperation.set(x, y, z, class_2246.field_10124.method_9564());
/*     */             previousBlocksForUndo.set(x, y, z, block);
/*     */             changeCount.incrementAndGet();
/*     */           } 
/*     */         });
/* 429 */     String countString = NumberFormat.getInstance().format(changeCount.get());
/* 430 */     String historyDescription = AxiomI18n.get("axiom.history_description.deleted", new Object[] { countString });
/* 431 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, this.selectionRegion.getCenter(), historyDescription, HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<SelectionBuffer.CopyResult> callCopy(boolean cut, boolean copyAir) {
/* 436 */     class_638 world = (class_310.method_1551()).field_1687;
/* 437 */     if (world == null) return CompletableFuture.completedFuture(null);
/*     */     
/* 439 */     class_2338 offset = center();
/*     */     
/* 441 */     BlockBuffer forwards = cut ? new BlockBuffer() : null;
/* 442 */     BlockBuffer backwards = cut ? new BlockBuffer() : null;
/* 443 */     IntWrapper changeCount = cut ? new IntWrapper() : null;
/* 444 */     class_2680 air = class_2246.field_10124.method_9564();
/*     */     
/* 446 */     LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/* 447 */     LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
/* 448 */     ChunkedBlockRegion blockBuffer = new ChunkedBlockRegion();
/* 449 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 450 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap1 = new Long2ObjectOpenHashMap();
/*     */     
/* 452 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 454 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap();
/* 455 */     PositionSet positionSet = this.selectionRegion.unsafeGetPositionSet();
/*     */     
/* 457 */     ServerConfig serverConfig = (Axiom.getInstance()).serverConfig;
/*     */     
/* 459 */     LongIterator longIterator = positionSet.chunkKeySet().longIterator();
/* 460 */     while (longIterator.hasNext()) {
/* 461 */       long pos = longIterator.nextLong();
/* 462 */       int cx = class_2338.method_10061(pos);
/* 463 */       int cy = class_2338.method_10071(pos);
/* 464 */       int cz = class_2338.method_10083(pos);
/*     */       
/* 466 */       int sectionIndex = world.method_31603(cy);
/* 467 */       if (sectionIndex < 0 || sectionIndex >= world.method_32890())
/*     */         continue; 
/* 469 */       class_2818 chunk = (class_2818)world.method_8402(cx, cz, class_2806.field_12803, false);
/* 470 */       if (chunk == null) {
/* 471 */         longOpenHashSet2.add(pos); continue;
/*     */       } 
/* 473 */       class_2826 section = chunk.method_38259(sectionIndex);
/* 474 */       if (section.method_38292())
/* 475 */         continue;  long2ObjectOpenHashMap2.put(pos, section.method_12265());
/*     */     } 
/*     */ 
/*     */     
/* 479 */     long2ObjectOpenHashMap2.forEach((pos, container) -> {
/*     */           short[] array = positionSet.getChunk(pos.longValue());
/*     */           
/*     */           if (array == null) {
/*     */             return;
/*     */           }
/*     */           
/*     */           int wcx = class_2338.method_10061(pos.longValue()) * 16;
/*     */           
/*     */           int wcy = class_2338.method_10071(pos.longValue()) * 16;
/*     */           
/*     */           int wcz = class_2338.method_10083(pos.longValue()) * 16;
/*     */           
/*     */           int offsetX = wcx - offset.method_10263();
/*     */           int offsetY = wcy - offset.method_10264();
/*     */           int offsetZ = wcz - offset.method_10260();
/*     */           int index = 0;
/*     */           for (int z = 0; z < 16; z++) {
/*     */             for (int y = 0; y < 16; y++) {
/*     */               short v = array[index++];
/*     */               if (v != 0) {
/*     */                 for (int x = 0; x < 16; x++) {
/*     */                   if ((v & 1 << x) != 0) {
/*     */                     class_2680 blockState = (class_2680)container.method_12321(x, y, z);
/*     */                     if (copyAir || !blockState.method_26215()) {
/*     */                       if (cut) {
/*     */                         forwards.set(x + wcx, y + wcy, z + wcz, air);
/*     */                         backwards.set(x + wcx, y + wcy, z + wcz, blockState);
/*     */                         changeCount.value++;
/*     */                       } 
/*     */                       blockBuffer.addBlock(x + offsetX, y + offsetY, z + offsetZ, blockState);
/*     */                       if (serverConfig.blocksWithCustomData().contains(blockState.method_26204())) {
/*     */                         needNbt.add(class_2338.method_10064(x + wcx, y + wcy, z + wcz));
/*     */                       } else if (blockState.method_31709()) {
/*     */                         class_2586 blockEntity = world.method_8321((class_2338)mutableBlockPos.method_10103(x + wcx, y + wcy, z + wcz));
/*     */                         if (blockEntity != null) {
/*     */                           class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/*     */                           if (nbt != null) {
/*     */                             if (!nbt.method_33133()) {
/*     */                               CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/*     */                               long blockEntityPos = class_2338.method_10064(x + offsetX, y + offsetY, z + offsetZ);
/*     */                               if (cut) {
/*     */                                 backwards.putBlockEntity(x + wcx, y + wcy, z + wcz, compressedBlockEntity);
/*     */                               }
/*     */                               loadedNbt.put(blockEntityPos, compressedBlockEntity);
/*     */                             } 
/*     */                           } else {
/*     */                             needNbt.add(mutableBlockPos.method_10063());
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
/* 537 */     if (longOpenHashSet1.isEmpty() && longOpenHashSet2.isEmpty()) {
/* 538 */       if (cut && !blockBuffer.isEmpty()) {
/* 539 */         class_2338 newOffset = offset.method_10069((blockBuffer
/* 540 */             .max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer
/* 541 */             .max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer
/* 542 */             .max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*     */ 
/*     */         
/* 545 */         String countString = NumberFormat.getInstance().format(changeCount.value);
/* 546 */         String historyDescription = AxiomI18n.get("axiom.history_description.cut", new Object[] { countString });
/* 547 */         Dispatcher.push(new HistoryEntry(forwards, backwards, newOffset, historyDescription, HistoryEntry.MODIFIER_CUT | HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*     */       } 
/*     */       
/* 550 */       return CompletableFuture.completedFuture(new SelectionBuffer.CopyResult(blockBuffer, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap1, offset.method_35830(-1)));
/*     */     } 
/* 552 */     PositionSet positionSetCopied = positionSet.copy();
/* 553 */     CompletableFuture<SelectionBuffer.CopyResult> future = new CompletableFuture<>();
/* 554 */     Dispatcher.requestChunkData((LongSet)longOpenHashSet1, (LongSet)longOpenHashSet2, true, (compressedBlockEntities, chunkSections) -> {
/*     */           chunkSections.forEach(());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           compressedBlockEntities.forEach(());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           if (cut && !blockBuffer.isEmpty()) {
/*     */             class_2338 newOffset = offset.method_10069((blockBuffer.max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer.max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer.max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             String countString = NumberFormat.getInstance().format(changeCount.value);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             String historyDescription = AxiomI18n.get("axiom.history_description.cut", new Object[] { countString });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             Dispatcher.push(new HistoryEntry(forwards, backwards, newOffset, historyDescription, HistoryEntry.MODIFIER_CUT | HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           future.complete(new SelectionBuffer.CopyResult(blockBuffer, loadedNbt, offset.method_35830(-1)));
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 621 */     return future;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void forEach(TriIntConsumer consumer) {
/* 627 */     this.selectionRegion.forEach(consumer);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int effects) {
/* 632 */     this.selectionRegion.render(camera, class_243.field_1353, matrices, projection, time, effects);
/*     */   }
/*     */   
/*     */   public SelectionBuffer optimize() {
/* 636 */     if (this.selectionRegion.count() <= 0) {
/* 637 */       close();
/* 638 */       return EMPTY;
/* 639 */     }  if (this.selectionRegion.count() > 0) {
/* 640 */       class_2338 max = this.selectionRegion.max();
/* 641 */       class_2338 min = this.selectionRegion.min();
/*     */ 
/*     */ 
/*     */       
/* 645 */       int volume = (max.method_10263() - min.method_10263() + 1) * (max.method_10264() - min.method_10264() + 1) * (max.method_10260() - min.method_10260() + 1);
/*     */       
/* 647 */       if (volume <= this.selectionRegion.count()) {
/* 648 */         SelectionBuffer aabb = new SelectionBuffer.AABB(this.selectionRegion.min(), this.selectionRegion.max());
/* 649 */         close();
/* 650 */         return aabb;
/*     */       } 
/*     */     } 
/* 653 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 658 */     if (obj == this) return true; 
/* 659 */     if (obj == null || obj.getClass() != getClass()) return false; 
/* 660 */     Set that = (Set)obj;
/* 661 */     return Objects.equals(this.selectionRegion, that.selectionRegion);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 666 */     return Objects.hash(new Object[] { this.selectionRegion });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\SelectionBuffer$Set.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */