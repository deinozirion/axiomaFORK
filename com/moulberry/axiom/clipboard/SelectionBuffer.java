/*      */ package com.moulberry.axiom.clipboard;
/*      */ import com.moulberry.axiom.collections.PositionSet;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*      */ import com.moulberry.axiom.utils.IntWrapper;
/*      */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*      */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*      */ import com.moulberry.axiom.world_modification.Dispatcher;
/*      */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*      */ import java.text.NumberFormat;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_2841;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_638;
/*      */ 
/*      */ public interface SelectionBuffer {
/*      */   int size();
/*      */   
/*      */   @Nullable
/*      */   class_2338 center();
/*      */   
/*      */   @Nullable
/*      */   class_2338 min();
/*      */   
/*      */   @Nullable
/*      */   class_2338 max();
/*      */   
/*      */   SelectionHistoryElement createHistoryElement();
/*      */   
/*      */   SelectionBuffer optimize();
/*      */   
/*      */   boolean contains(int paramInt1, int paramInt2, int paramInt3);
/*      */   
/*      */   boolean isEmpty();
/*      */   
/*      */   SelectionBuffer modify(UnaryOperator<ChunkedBooleanRegion> paramUnaryOperator, boolean paramBoolean);
/*      */   
/*      */   SelectionBuffer addAABB(class_2338 paramclass_23381, class_2338 paramclass_23382, boolean paramBoolean);
/*      */   
/*   48 */   public static final Empty EMPTY = new Empty(); SelectionBuffer subtractAABB(class_2338 paramclass_23381, class_2338 paramclass_23382, boolean paramBoolean); SelectionBuffer intersectAABB(class_2338 paramclass_23381, class_2338 paramclass_23382, boolean paramBoolean); SelectionBuffer addSet(PositionSet paramPositionSet, boolean paramBoolean); SelectionBuffer subtractSet(PositionSet paramPositionSet, boolean paramBoolean); SelectionBuffer intersectSet(PositionSet paramPositionSet, boolean paramBoolean); SelectionBuffer move(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean); void callDelete(); CompletableFuture<CopyResult> callCopy(boolean paramBoolean1, boolean paramBoolean2); void forEach(TriIntConsumer paramTriIntConsumer); void render(class_4184 paramclass_4184, long paramLong, class_4587 paramclass_4587, Matrix4f paramMatrix4f, int paramInt); public static final class CopyResult extends Record { private final ChunkedBlockRegion chunkedBlockRegion; private final Long2ObjectMap<CompressedBlockEntity> blockEntities; private final class_2338 realOffset; public CopyResult(ChunkedBlockRegion chunkedBlockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, class_2338 realOffset) {
/*   49 */       this.chunkedBlockRegion = chunkedBlockRegion; this.blockEntities = blockEntities; this.realOffset = realOffset; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #49	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #49	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult; } public final boolean equals(Object o) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #49	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$CopyResult;
/*   49 */       //   0	8	1	o	Ljava/lang/Object; } public ChunkedBlockRegion chunkedBlockRegion() { return this.chunkedBlockRegion; } public Long2ObjectMap<CompressedBlockEntity> blockEntities() { return this.blockEntities; } public class_2338 realOffset() { return this.realOffset; }
/*      */      }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   default void close() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Empty
/*      */     implements SelectionBuffer
/*      */   {
/*      */     public int size() {
/*   86 */       return 0;
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public class_2338 center() {
/*   91 */       return null;
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public class_2338 min() {
/*   96 */       return null;
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public class_2338 max() {
/*  101 */       return null;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionHistoryElement createHistoryElement() {
/*  106 */       return SelectionHistoryElement.EMPTY;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(int x, int y, int z) {
/*  111 */       return true;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isEmpty() {
/*  116 */       return true;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer modify(UnaryOperator<ChunkedBooleanRegion> consumer, boolean history) {
/*  121 */       return (new SelectionBuffer.Set(new ChunkedBooleanRegion())).modify(consumer, history);
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer addAABB(class_2338 min, class_2338 max, boolean history) {
/*  126 */       SelectionBuffer buffer = new SelectionBuffer.AABB(min, max);
/*  127 */       if (history) buffer.pushActiveSelectionHistory(null, 0, SelectionHistoryElement.EMPTY); 
/*  128 */       return buffer;
/*      */     }
/*      */     
/*      */     public SelectionBuffer subtractAABB(class_2338 min, class_2338 max, boolean history) {
/*  132 */       return this;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer intersectAABB(class_2338 min, class_2338 max, boolean history) {
/*  137 */       return this;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer addSet(PositionSet set, boolean history) {
/*  142 */       SelectionBuffer buffer = new SelectionBuffer.Set(new ChunkedBooleanRegion(set));
/*  143 */       if (history) buffer.pushActiveSelectionHistory(null, 0, SelectionHistoryElement.EMPTY); 
/*  144 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer subtractSet(PositionSet set, boolean history) {
/*  149 */       return this;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer intersectSet(PositionSet set, boolean history) {
/*  154 */       return this;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer move(int x, int y, int z, boolean history) {
/*  159 */       return this;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void callDelete() {}
/*      */ 
/*      */     
/*      */     public CompletableFuture<SelectionBuffer.CopyResult> callCopy(boolean cut, boolean copyAir) {
/*  168 */       return CompletableFuture.completedFuture(null);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void forEach(TriIntConsumer consumer) {}
/*      */ 
/*      */ 
/*      */     
/*      */     public void render(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int effects) {}
/*      */ 
/*      */     
/*      */     public SelectionBuffer optimize() {
/*  181 */       return this;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static final class Set
/*      */     implements SelectionBuffer
/*      */   {
/*      */     public ChunkedBooleanRegion selectionRegion;
/*      */     
/*  191 */     private SelectionHistoryElement cachedHistoryElement = null;
/*      */     
/*      */     public Set(ChunkedBooleanRegion selectionRegion) {
/*  194 */       this.selectionRegion = selectionRegion;
/*      */     }
/*      */ 
/*      */     
/*      */     public void close() {
/*  199 */       if (this.selectionRegion != null) {
/*  200 */         this.selectionRegion.close();
/*  201 */         this.selectionRegion = null;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public int size() {
/*  207 */       return this.selectionRegion.count();
/*      */     }
/*      */     
/*      */     @NotNull
/*      */     public class_2338 center() {
/*  212 */       return this.selectionRegion.getCenter();
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public class_2338 min() {
/*  217 */       return this.selectionRegion.min();
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public class_2338 max() {
/*  222 */       return this.selectionRegion.max();
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionHistoryElement createHistoryElement() {
/*  227 */       if (this.cachedHistoryElement == null) {
/*  228 */         this.cachedHistoryElement = new SelectionHistoryElement.Set(this.selectionRegion.copyPositionSet());
/*      */       }
/*  230 */       return this.cachedHistoryElement;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(int x, int y, int z) {
/*  235 */       return this.selectionRegion.contains(x, y, z);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isEmpty() {
/*  240 */       assert this.selectionRegion.count() > 0;
/*  241 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer modify(UnaryOperator<ChunkedBooleanRegion> consumer, boolean history) {
/*  246 */       class_2338 oldCenter = center();
/*  247 */       int oldCount = size();
/*  248 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*  249 */       this.cachedHistoryElement = null;
/*      */       
/*  251 */       ChunkedBooleanRegion chunkedBooleanRegion = consumer.apply(this.selectionRegion);
/*  252 */       if (chunkedBooleanRegion != this.selectionRegion) {
/*  253 */         this.selectionRegion.close();
/*  254 */         this.selectionRegion = chunkedBooleanRegion;
/*      */       } 
/*      */       
/*  257 */       if (this.selectionRegion.count() == 0) {
/*  258 */         if (history) Dispatcher.clearActiveSelectionHistory(); 
/*  259 */         close();
/*  260 */         return EMPTY;
/*      */       } 
/*      */       
/*  263 */       SelectionBuffer buffer = optimize();
/*  264 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  265 */       return buffer;
/*      */     }
/*      */     
/*      */     public SelectionBuffer addAABB(class_2338 min, class_2338 max, boolean history) {
/*      */       SelectionBuffer buffer;
/*  270 */       class_2338 oldCenter = center();
/*  271 */       int oldCount = size();
/*  272 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */ 
/*      */       
/*  275 */       if (min.method_10263() <= this.selectionRegion.min().method_10263() && min
/*  276 */         .method_10264() <= this.selectionRegion.min().method_10264() && min
/*  277 */         .method_10260() <= this.selectionRegion.min().method_10260() && max
/*  278 */         .method_10263() >= this.selectionRegion.max().method_10263() && max
/*  279 */         .method_10264() >= this.selectionRegion.max().method_10264() && max
/*  280 */         .method_10260() >= this.selectionRegion.max().method_10260()) {
/*  281 */         close();
/*  282 */         buffer = new SelectionBuffer.AABB(min, max);
/*      */       } else {
/*  284 */         if (!SelectionBuffer.addAABBToBooleanRegion(this.selectionRegion, min, max)) {
/*  285 */           return this;
/*      */         }
/*  287 */         this.cachedHistoryElement = null;
/*  288 */         buffer = optimize();
/*      */       } 
/*      */       
/*  291 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  292 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer subtractAABB(class_2338 min, class_2338 max, boolean history) {
/*  297 */       class_2338 oldCenter = center();
/*  298 */       int oldCount = size();
/*  299 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  301 */       if (!this.selectionRegion.subtractAABB(min, max)) {
/*  302 */         return this;
/*      */       }
/*  304 */       this.cachedHistoryElement = null;
/*      */       
/*  306 */       if (this.selectionRegion.count() == 0) {
/*  307 */         if (history) Dispatcher.clearActiveSelectionHistory(); 
/*  308 */         close();
/*  309 */         return EMPTY;
/*      */       } 
/*      */       
/*  312 */       SelectionBuffer buffer = optimize();
/*  313 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  314 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer intersectAABB(class_2338 min, class_2338 max, boolean history) {
/*  319 */       class_2338 oldCenter = center();
/*  320 */       int oldCount = size();
/*  321 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  323 */       if (!this.selectionRegion.intersectAABB(min, max)) {
/*  324 */         return this;
/*      */       }
/*  326 */       this.cachedHistoryElement = null;
/*      */       
/*  328 */       if (this.selectionRegion.count() == 0) {
/*  329 */         if (history) Dispatcher.clearActiveSelectionHistory(); 
/*  330 */         close();
/*  331 */         return EMPTY;
/*      */       } 
/*      */       
/*  334 */       SelectionBuffer buffer = optimize();
/*  335 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  336 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer addSet(PositionSet set, boolean history) {
/*  341 */       class_2338 oldCenter = center();
/*  342 */       int oldCount = size();
/*  343 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*  344 */       this.cachedHistoryElement = null;
/*      */       
/*  346 */       Objects.requireNonNull(this.selectionRegion); set.forEach(this.selectionRegion::add);
/*      */       
/*  348 */       SelectionBuffer buffer = optimize();
/*  349 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  350 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer subtractSet(PositionSet set, boolean history) {
/*  355 */       class_2338 oldCenter = center();
/*  356 */       int oldCount = size();
/*  357 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  359 */       ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*  360 */       this.selectionRegion.forEach((x, y, z) -> {
/*      */             if (!set.contains(x, y, z))
/*      */               region.add(x, y, z); 
/*      */           });
/*  364 */       SelectionBuffer buffer = (new Set(region)).optimize();
/*  365 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  366 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer intersectSet(PositionSet set, boolean history) {
/*  371 */       class_2338 oldCenter = center();
/*  372 */       int oldCount = size();
/*  373 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  375 */       ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*  376 */       if (set.count() < this.selectionRegion.count()) {
/*  377 */         set.forEach((x, y, z) -> {
/*      */               if (this.selectionRegion.contains(x, y, z)) {
/*      */                 region.add(x, y, z);
/*      */               }
/*      */             });
/*      */       } else {
/*  383 */         this.selectionRegion.forEach((x, y, z) -> {
/*      */               if (set.contains(x, y, z)) {
/*      */                 region.add(x, y, z);
/*      */               }
/*      */             });
/*      */       } 
/*      */       
/*  390 */       SelectionBuffer buffer = (new Set(region)).optimize();
/*  391 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  392 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer move(int x, int y, int z, boolean history) {
/*  397 */       class_2338 oldCenter = center();
/*  398 */       int oldCount = size();
/*  399 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  401 */       ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*  402 */       forEach((x1, y1, z1) -> region.add(x + x1, y + y1, z + z1));
/*      */       
/*  404 */       SelectionBuffer buffer = (new Set(region)).optimize();
/*  405 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  406 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public void callDelete() {
/*  411 */       class_638 world = (class_310.method_1551()).field_1687;
/*  412 */       if (world == null)
/*      */         return; 
/*  414 */       BlockBuffer setOperation = new BlockBuffer();
/*  415 */       BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*      */       
/*  417 */       AtomicInteger changeCount = new AtomicInteger();
/*      */       
/*  419 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  420 */       this.selectionRegion.forEach((x, y, z) -> {
/*      */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*      */             
/*      */             if (!block.method_26215()) {
/*      */               setOperation.set(x, y, z, class_2246.field_10124.method_9564());
/*      */               previousBlocksForUndo.set(x, y, z, block);
/*      */               changeCount.incrementAndGet();
/*      */             } 
/*      */           });
/*  429 */       String countString = NumberFormat.getInstance().format(changeCount.get());
/*  430 */       String historyDescription = AxiomI18n.get("axiom.history_description.deleted", new Object[] { countString });
/*  431 */       Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, this.selectionRegion.getCenter(), historyDescription, HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */     }
/*      */ 
/*      */     
/*      */     public CompletableFuture<SelectionBuffer.CopyResult> callCopy(boolean cut, boolean copyAir) {
/*  436 */       class_638 world = (class_310.method_1551()).field_1687;
/*  437 */       if (world == null) return CompletableFuture.completedFuture(null);
/*      */       
/*  439 */       class_2338 offset = center();
/*      */       
/*  441 */       BlockBuffer forwards = cut ? new BlockBuffer() : null;
/*  442 */       BlockBuffer backwards = cut ? new BlockBuffer() : null;
/*  443 */       IntWrapper changeCount = cut ? new IntWrapper() : null;
/*  444 */       class_2680 air = class_2246.field_10124.method_9564();
/*      */       
/*  446 */       LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/*  447 */       LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
/*  448 */       ChunkedBlockRegion blockBuffer = new ChunkedBlockRegion();
/*  449 */       ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*  450 */       Long2ObjectOpenHashMap long2ObjectOpenHashMap1 = new Long2ObjectOpenHashMap();
/*      */       
/*  452 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*      */       
/*  454 */       Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap();
/*  455 */       PositionSet positionSet = this.selectionRegion.unsafeGetPositionSet();
/*      */       
/*  457 */       ServerConfig serverConfig = (Axiom.getInstance()).serverConfig;
/*      */       
/*  459 */       LongIterator longIterator = positionSet.chunkKeySet().longIterator();
/*  460 */       while (longIterator.hasNext()) {
/*  461 */         long pos = longIterator.nextLong();
/*  462 */         int cx = class_2338.method_10061(pos);
/*  463 */         int cy = class_2338.method_10071(pos);
/*  464 */         int cz = class_2338.method_10083(pos);
/*      */         
/*  466 */         int sectionIndex = world.method_31603(cy);
/*  467 */         if (sectionIndex < 0 || sectionIndex >= world.method_32890())
/*      */           continue; 
/*  469 */         class_2818 chunk = (class_2818)world.method_8402(cx, cz, class_2806.field_12803, false);
/*  470 */         if (chunk == null) {
/*  471 */           longOpenHashSet2.add(pos); continue;
/*      */         } 
/*  473 */         class_2826 section = chunk.method_38259(sectionIndex);
/*  474 */         if (section.method_38292())
/*  475 */           continue;  long2ObjectOpenHashMap2.put(pos, section.method_12265());
/*      */       } 
/*      */ 
/*      */       
/*  479 */       long2ObjectOpenHashMap2.forEach((pos, container) -> {
/*      */             short[] array = positionSet.getChunk(pos.longValue());
/*      */             
/*      */             if (array == null) {
/*      */               return;
/*      */             }
/*      */             
/*      */             int wcx = class_2338.method_10061(pos.longValue()) * 16;
/*      */             
/*      */             int wcy = class_2338.method_10071(pos.longValue()) * 16;
/*      */             
/*      */             int wcz = class_2338.method_10083(pos.longValue()) * 16;
/*      */             
/*      */             int offsetX = wcx - offset.method_10263();
/*      */             int offsetY = wcy - offset.method_10264();
/*      */             int offsetZ = wcz - offset.method_10260();
/*      */             int index = 0;
/*      */             for (int z = 0; z < 16; z++) {
/*      */               for (int y = 0; y < 16; y++) {
/*      */                 short v = array[index++];
/*      */                 if (v != 0) {
/*      */                   for (int x = 0; x < 16; x++) {
/*      */                     if ((v & 1 << x) != 0) {
/*      */                       class_2680 blockState = (class_2680)container.method_12321(x, y, z);
/*      */                       if (copyAir || !blockState.method_26215()) {
/*      */                         if (cut) {
/*      */                           forwards.set(x + wcx, y + wcy, z + wcz, air);
/*      */                           backwards.set(x + wcx, y + wcy, z + wcz, blockState);
/*      */                           changeCount.value++;
/*      */                         } 
/*      */                         blockBuffer.addBlock(x + offsetX, y + offsetY, z + offsetZ, blockState);
/*      */                         if (serverConfig.blocksWithCustomData().contains(blockState.method_26204())) {
/*      */                           needNbt.add(class_2338.method_10064(x + wcx, y + wcy, z + wcz));
/*      */                         } else if (blockState.method_31709()) {
/*      */                           class_2586 blockEntity = world.method_8321((class_2338)mutableBlockPos.method_10103(x + wcx, y + wcy, z + wcz));
/*      */                           if (blockEntity != null) {
/*      */                             class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/*      */                             if (nbt != null) {
/*      */                               if (!nbt.method_33133()) {
/*      */                                 CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/*      */                                 long blockEntityPos = class_2338.method_10064(x + offsetX, y + offsetY, z + offsetZ);
/*      */                                 if (cut) {
/*      */                                   backwards.putBlockEntity(x + wcx, y + wcy, z + wcz, compressedBlockEntity);
/*      */                                 }
/*      */                                 loadedNbt.put(blockEntityPos, compressedBlockEntity);
/*      */                               } 
/*      */                             } else {
/*      */                               needNbt.add(mutableBlockPos.method_10063());
/*      */                             } 
/*      */                           } 
/*      */                         } 
/*      */                       } 
/*      */                     } 
/*      */                   } 
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           });
/*  537 */       if (longOpenHashSet1.isEmpty() && longOpenHashSet2.isEmpty()) {
/*  538 */         if (cut && !blockBuffer.isEmpty()) {
/*  539 */           class_2338 newOffset = offset.method_10069((blockBuffer
/*  540 */               .max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer
/*  541 */               .max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer
/*  542 */               .max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*      */ 
/*      */           
/*  545 */           String countString = NumberFormat.getInstance().format(changeCount.value);
/*  546 */           String historyDescription = AxiomI18n.get("axiom.history_description.cut", new Object[] { countString });
/*  547 */           Dispatcher.push(new HistoryEntry(forwards, backwards, newOffset, historyDescription, HistoryEntry.MODIFIER_CUT | HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */         } 
/*      */         
/*  550 */         return CompletableFuture.completedFuture(new SelectionBuffer.CopyResult(blockBuffer, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap1, offset.method_35830(-1)));
/*      */       } 
/*  552 */       PositionSet positionSetCopied = positionSet.copy();
/*  553 */       CompletableFuture<SelectionBuffer.CopyResult> future = new CompletableFuture<>();
/*  554 */       Dispatcher.requestChunkData((LongSet)longOpenHashSet1, (LongSet)longOpenHashSet2, true, (compressedBlockEntities, chunkSections) -> {
/*      */             chunkSections.forEach(());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             compressedBlockEntities.forEach(());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             if (cut && !blockBuffer.isEmpty()) {
/*      */               class_2338 newOffset = offset.method_10069((blockBuffer.max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer.max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer.max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               String countString = NumberFormat.getInstance().format(changeCount.value);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               String historyDescription = AxiomI18n.get("axiom.history_description.cut", new Object[] { countString });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               Dispatcher.push(new HistoryEntry(forwards, backwards, newOffset, historyDescription, HistoryEntry.MODIFIER_CUT | HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             future.complete(new SelectionBuffer.CopyResult(blockBuffer, loadedNbt, offset.method_35830(-1)));
/*      */           });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  621 */       return future;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void forEach(TriIntConsumer consumer) {
/*  627 */       this.selectionRegion.forEach(consumer);
/*      */     }
/*      */ 
/*      */     
/*      */     public void render(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int effects) {
/*  632 */       this.selectionRegion.render(camera, class_243.field_1353, matrices, projection, time, effects);
/*      */     }
/*      */     
/*      */     public SelectionBuffer optimize() {
/*  636 */       if (this.selectionRegion.count() <= 0) {
/*  637 */         close();
/*  638 */         return EMPTY;
/*  639 */       }  if (this.selectionRegion.count() > 0) {
/*  640 */         class_2338 max = this.selectionRegion.max();
/*  641 */         class_2338 min = this.selectionRegion.min();
/*      */ 
/*      */ 
/*      */         
/*  645 */         int volume = (max.method_10263() - min.method_10263() + 1) * (max.method_10264() - min.method_10264() + 1) * (max.method_10260() - min.method_10260() + 1);
/*      */         
/*  647 */         if (volume <= this.selectionRegion.count()) {
/*  648 */           SelectionBuffer aabb = new SelectionBuffer.AABB(this.selectionRegion.min(), this.selectionRegion.max());
/*  649 */           close();
/*  650 */           return aabb;
/*      */         } 
/*      */       } 
/*  653 */       return this;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean equals(Object obj) {
/*  658 */       if (obj == this) return true; 
/*  659 */       if (obj == null || obj.getClass() != getClass()) return false; 
/*  660 */       Set that = (Set)obj;
/*  661 */       return Objects.equals(this.selectionRegion, that.selectionRegion);
/*      */     }
/*      */ 
/*      */     
/*      */     public int hashCode() {
/*  666 */       return Objects.hash(new Object[] { this.selectionRegion });
/*      */     } } public static final class AABB extends Record implements SelectionBuffer { private final class_2338 min; private final class_2338 max; public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #674	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;
/*      */     } public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #674	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;
/*      */     }
/*      */     public final boolean equals(Object o) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #674	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/clipboard/SelectionBuffer$AABB;
/*      */       //   0	8	1	o	Ljava/lang/Object;
/*      */     }
/*      */     public AABB(class_2338 min, class_2338 max) {
/*  676 */       if (min.method_10263() > max.method_10263() || min.method_10264() > max.method_10264() || min.method_10260() > max.method_10260()) {
/*  677 */         int minX = Math.min(min.method_10263(), max.method_10263());
/*  678 */         int minY = Math.min(min.method_10264(), max.method_10264());
/*  679 */         int minZ = Math.min(min.method_10260(), max.method_10260());
/*  680 */         int maxX = Math.max(min.method_10263(), max.method_10263());
/*  681 */         int maxY = Math.max(min.method_10264(), max.method_10264());
/*  682 */         int maxZ = Math.max(min.method_10260(), max.method_10260());
/*  683 */         min = new class_2338(minX, minY, minZ);
/*  684 */         max = new class_2338(maxX, maxY, maxZ);
/*      */       } else {
/*  686 */         min = min.method_10062();
/*  687 */         max = max.method_10062();
/*      */       } 
/*      */       this.min = min;
/*      */       this.max = max;
/*      */     }
/*      */     public int size() {
/*  693 */       return (this.max.method_10263() - this.min.method_10263() + 1) * (this.max
/*  694 */         .method_10264() - this.min.method_10264() + 1) * (this.max
/*  695 */         .method_10260() - this.min.method_10260() + 1);
/*      */     }
/*      */ 
/*      */     
/*      */     public class_2338 center() {
/*  700 */       return new class_2338(
/*  701 */           Math.floorDiv(this.max.method_10263() + this.min.method_10263(), 2), 
/*  702 */           Math.floorDiv(this.max.method_10264() + this.min.method_10264(), 2), 
/*  703 */           Math.floorDiv(this.max.method_10260() + this.min.method_10260(), 2));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public class_2338 min() {
/*  709 */       return this.min;
/*      */     }
/*      */ 
/*      */     
/*      */     public class_2338 max() {
/*  714 */       return this.max;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionHistoryElement createHistoryElement() {
/*  719 */       return new SelectionHistoryElement.AABB(this.min, this.max);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean contains(int x, int y, int z) {
/*  724 */       return (x >= this.min.method_10263() && x <= this.max.method_10263() && y >= this.min
/*  725 */         .method_10264() && y <= this.max.method_10264() && z >= this.min
/*  726 */         .method_10260() && z <= this.max.method_10260());
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isEmpty() {
/*  731 */       return false;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer modify(UnaryOperator<ChunkedBooleanRegion> consumer, boolean history) {
/*  736 */       ChunkedBooleanRegion selectionRegion = new ChunkedBooleanRegion();
/*  737 */       SelectionBuffer.addAABBToBooleanRegion(selectionRegion, this.min, this.max);
/*  738 */       return (new SelectionBuffer.Set(selectionRegion)).modify(consumer, history);
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer addAABB(class_2338 min, class_2338 max, boolean history) {
/*  743 */       if (aabbCompletelyOverlapsAabb(this.min, this.max, min, max)) {
/*  744 */         return this;
/*      */       }
/*      */       
/*  747 */       if (aabbCompletelyOverlapsAabb(min, max, this.min, this.max)) {
/*  748 */         SelectionBuffer buffer = new AABB(min, max);
/*  749 */         if (history) buffer.pushActiveSelectionHistory(center(), size(), createHistoryElement()); 
/*  750 */         return buffer;
/*      */       } 
/*      */       
/*  753 */       if (min.method_10263() == this.min.method_10263() && max.method_10263() == this.max.method_10263()) {
/*  754 */         if (min.method_10264() == this.min.method_10264() && max.method_10264() == this.max.method_10264()) {
/*  755 */           if (areLineSegmentsContinuous(min.method_10260(), max.method_10260(), this.min.method_10260(), this.max.method_10260())) {
/*      */ 
/*      */             
/*  758 */             SelectionBuffer buffer = new AABB(new class_2338(min.method_10263(), min.method_10264(), Math.min(min.method_10260(), this.min.method_10260())), new class_2338(max.method_10263(), max.method_10264(), Math.max(max.method_10260(), this.max.method_10260())));
/*      */             
/*  760 */             if (history) buffer.pushActiveSelectionHistory(center(), size(), createHistoryElement()); 
/*  761 */             return buffer;
/*      */           } 
/*  763 */         } else if (min.method_10260() == this.min.method_10260() && max.method_10260() == this.max.method_10260() && 
/*  764 */           areLineSegmentsContinuous(min.method_10264(), max.method_10264(), this.min.method_10264(), this.max.method_10264())) {
/*      */ 
/*      */           
/*  767 */           SelectionBuffer buffer = new AABB(new class_2338(min.method_10263(), Math.min(min.method_10264(), this.min.method_10264()), min.method_10260()), new class_2338(max.method_10263(), Math.max(max.method_10264(), this.max.method_10264()), max.method_10260()));
/*      */           
/*  769 */           if (history) buffer.pushActiveSelectionHistory(center(), size(), createHistoryElement()); 
/*  770 */           return buffer;
/*      */         }
/*      */       
/*  773 */       } else if (min.method_10264() == this.min.method_10264() && max.method_10264() == this.max.method_10264() && min
/*  774 */         .method_10260() == this.min.method_10260() && max.method_10260() == this.max.method_10260() && 
/*  775 */         areLineSegmentsContinuous(min.method_10263(), max.method_10263(), this.min.method_10263(), this.max.method_10263())) {
/*      */ 
/*      */         
/*  778 */         SelectionBuffer buffer = new AABB(new class_2338(Math.min(min.method_10263(), this.min.method_10263()), min.method_10264(), min.method_10260()), new class_2338(Math.max(max.method_10263(), this.max.method_10263()), max.method_10264(), max.method_10260()));
/*      */         
/*  780 */         if (history) buffer.pushActiveSelectionHistory(center(), size(), createHistoryElement()); 
/*  781 */         return buffer;
/*      */       } 
/*      */ 
/*      */       
/*  785 */       ChunkedBooleanRegion selectionRegion = new ChunkedBooleanRegion();
/*  786 */       SelectionBuffer.addAABBToBooleanRegion(selectionRegion, this.min, this.max);
/*  787 */       return (new SelectionBuffer.Set(selectionRegion)).addAABB(min, max, history);
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer subtractAABB(class_2338 min, class_2338 max, boolean history) {
/*  792 */       if (!lineSegmentsIntersect(min.method_10263(), max.method_10263(), this.min.method_10263(), this.max.method_10263())) return this; 
/*  793 */       if (!lineSegmentsIntersect(min.method_10264(), max.method_10264(), this.min.method_10264(), this.max.method_10264())) return this; 
/*  794 */       if (!lineSegmentsIntersect(min.method_10260(), max.method_10260(), this.min.method_10260(), this.max.method_10260())) return this;
/*      */       
/*  796 */       boolean overlapsMinX = (min.method_10263() <= this.min.method_10263());
/*  797 */       boolean overlapsMaxX = (max.method_10263() >= this.max.method_10263());
/*  798 */       boolean completelyOverlapX = (overlapsMinX && overlapsMaxX);
/*  799 */       boolean overlapsMinY = (min.method_10264() <= this.min.method_10264());
/*  800 */       boolean overlapsMaxY = (max.method_10264() >= this.max.method_10264());
/*  801 */       boolean completelyOverlapY = (overlapsMinY && overlapsMaxY);
/*  802 */       boolean overlapsMinZ = (min.method_10260() <= this.min.method_10260());
/*  803 */       boolean overlapsMaxZ = (max.method_10260() >= this.max.method_10260());
/*  804 */       boolean completelyOverlapZ = (overlapsMinZ && overlapsMaxZ);
/*      */       
/*  806 */       if (completelyOverlapX && completelyOverlapY && completelyOverlapZ) {
/*  807 */         if (history) Dispatcher.clearActiveSelectionHistory(); 
/*  808 */         return EMPTY;
/*      */       } 
/*      */       
/*  811 */       class_2338 oldCenter = center();
/*  812 */       int oldCount = size();
/*  813 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  815 */       if ((overlapsMinX || overlapsMaxX) && completelyOverlapY && completelyOverlapZ) {
/*  816 */         int minX = this.min.method_10263();
/*  817 */         int maxX = this.max.method_10263();
/*      */         
/*  819 */         if (overlapsMinX) {
/*  820 */           minX = max.method_10263() + 1;
/*      */         } else {
/*  822 */           maxX = min.method_10263() - 1;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  827 */         SelectionBuffer buffer = new AABB(new class_2338(minX, this.min.method_10264(), this.min.method_10260()), new class_2338(maxX, this.max.method_10264(), this.max.method_10260()));
/*      */         
/*  829 */         if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  830 */         return buffer;
/*      */       } 
/*  832 */       if (completelyOverlapX && (overlapsMinY || overlapsMaxY) && completelyOverlapZ) {
/*  833 */         int minY = this.min.method_10264();
/*  834 */         int maxY = this.max.method_10264();
/*      */         
/*  836 */         if (overlapsMinY) {
/*  837 */           minY = max.method_10264() + 1;
/*      */         } else {
/*  839 */           maxY = min.method_10264() - 1;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  844 */         SelectionBuffer buffer = new AABB(new class_2338(this.min.method_10263(), minY, this.min.method_10260()), new class_2338(this.max.method_10263(), maxY, this.max.method_10260()));
/*      */         
/*  846 */         if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  847 */         return buffer;
/*      */       } 
/*  849 */       if (completelyOverlapX && completelyOverlapY && (overlapsMinZ || overlapsMaxZ)) {
/*  850 */         int minZ = this.min.method_10260();
/*  851 */         int maxZ = this.max.method_10260();
/*      */         
/*  853 */         if (overlapsMinZ) {
/*  854 */           minZ = max.method_10260() + 1;
/*      */         } else {
/*  856 */           maxZ = min.method_10260() - 1;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  861 */         SelectionBuffer buffer = new AABB(new class_2338(this.min.method_10263(), this.min.method_10264(), minZ), new class_2338(this.max.method_10263(), this.max.method_10264(), maxZ));
/*      */         
/*  863 */         if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  864 */         return buffer;
/*      */       } 
/*      */       
/*  867 */       ChunkedBooleanRegion selectionRegion = new ChunkedBooleanRegion();
/*  868 */       SelectionBuffer.addAABBToBooleanRegion(selectionRegion, this.min, this.max);
/*  869 */       return (new SelectionBuffer.Set(selectionRegion)).subtractAABB(min, max, history);
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer intersectAABB(class_2338 min, class_2338 max, boolean history) {
/*  874 */       class_2338 oldCenter = center();
/*  875 */       int oldCount = size();
/*  876 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  878 */       int minX = Math.max(min.method_10263(), this.min.method_10263());
/*  879 */       int minY = Math.max(min.method_10264(), this.min.method_10264());
/*  880 */       int minZ = Math.max(min.method_10260(), this.min.method_10260());
/*  881 */       int maxX = Math.min(max.method_10263(), this.max.method_10263());
/*  882 */       int maxY = Math.min(max.method_10264(), this.max.method_10264());
/*  883 */       int maxZ = Math.min(max.method_10260(), this.max.method_10260());
/*      */       
/*  885 */       if (minX > maxX || minY > maxY || minZ > maxZ) {
/*  886 */         if (history) Dispatcher.clearActiveSelectionHistory(); 
/*  887 */         return EMPTY;
/*      */       } 
/*      */       
/*  890 */       SelectionBuffer buffer = new AABB(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ));
/*      */ 
/*      */ 
/*      */       
/*  894 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  895 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer addSet(PositionSet set, boolean history) {
/*  900 */       ChunkedBooleanRegion selectionRegion = new ChunkedBooleanRegion();
/*  901 */       SelectionBuffer.addAABBToBooleanRegion(selectionRegion, this.min, this.max);
/*  902 */       return (new SelectionBuffer.Set(selectionRegion)).addSet(set, history);
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer subtractSet(PositionSet set, boolean history) {
/*  907 */       class_2338 oldCenter = center();
/*  908 */       int oldCount = size();
/*  909 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  911 */       ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*  912 */       int minX = this.min.method_10263();
/*  913 */       int minY = this.min.method_10264();
/*  914 */       int minZ = this.min.method_10260();
/*  915 */       int maxX = this.max.method_10263();
/*  916 */       int maxY = this.max.method_10264();
/*  917 */       int maxZ = this.max.method_10260();
/*  918 */       for (int x = minX; x <= maxX; x++) {
/*  919 */         for (int y = minY; y <= maxY; y++) {
/*  920 */           for (int z = minZ; z <= maxZ; z++) {
/*  921 */             if (!set.contains(x, y, z)) region.add(x, y, z);
/*      */           
/*      */           } 
/*      */         } 
/*      */       } 
/*  926 */       SelectionBuffer buffer = (new SelectionBuffer.Set(region)).optimize();
/*  927 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  928 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer intersectSet(PositionSet set, boolean history) {
/*  933 */       class_2338 oldCenter = center();
/*  934 */       int oldCount = size();
/*  935 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  937 */       ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*  938 */       int minX = this.min.method_10263();
/*  939 */       int minY = this.min.method_10264();
/*  940 */       int minZ = this.min.method_10260();
/*  941 */       int maxX = this.max.method_10263();
/*  942 */       int maxY = this.max.method_10264();
/*  943 */       int maxZ = this.max.method_10260();
/*  944 */       for (int x = minX; x <= maxX; x++) {
/*  945 */         for (int y = minY; y <= maxY; y++) {
/*  946 */           for (int z = minZ; z <= maxZ; z++) {
/*  947 */             if (set.contains(x, y, z)) region.add(x, y, z);
/*      */           
/*      */           } 
/*      */         } 
/*      */       } 
/*  952 */       SelectionBuffer buffer = (new SelectionBuffer.Set(region)).optimize();
/*  953 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  954 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer move(int x, int y, int z, boolean history) {
/*  959 */       class_2338 oldCenter = center();
/*  960 */       int oldCount = size();
/*  961 */       SelectionHistoryElement oldElement = history ? createHistoryElement() : null;
/*      */       
/*  963 */       SelectionBuffer buffer = new AABB(this.min.method_10069(x, y, z), this.max.method_10069(x, y, z));
/*      */       
/*  965 */       if (history) buffer.pushActiveSelectionHistory(oldCenter, oldCount, oldElement); 
/*  966 */       return buffer;
/*      */     }
/*      */ 
/*      */     
/*      */     public void callDelete() {
/*  971 */       class_638 world = (class_310.method_1551()).field_1687;
/*  972 */       if (world == null)
/*      */         return; 
/*  974 */       BlockBuffer setOperation = new BlockBuffer();
/*  975 */       BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*      */       
/*  977 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*      */       
/*  979 */       int changeCount = 0;
/*      */       
/*  981 */       class_2680 air = class_2246.field_10124.method_9564();
/*      */       
/*  983 */       for (int x = this.min.method_10263(); x <= this.max.method_10263(); x++) {
/*  984 */         for (int y = this.min.method_10264(); y <= this.max.method_10264(); y++) {
/*  985 */           for (int z = this.min.method_10260(); z <= this.max.method_10260(); z++) {
/*  986 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  987 */             if (!block.method_26215()) {
/*  988 */               setOperation.set(x, y, z, air);
/*  989 */               previousBlocksForUndo.set(x, y, z, block);
/*  990 */               changeCount++;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  996 */       String countString = NumberFormat.getInstance().format(changeCount);
/*  997 */       String historyDescription = AxiomI18n.get("axiom.history_description.deleted", new Object[] { countString });
/*  998 */       Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, center(), historyDescription, HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public CompletableFuture<SelectionBuffer.CopyResult> callCopy(boolean cut, boolean copyAir) {
/* 1004 */       class_638 world = (class_310.method_1551()).field_1687;
/* 1005 */       if (world == null) return CompletableFuture.completedFuture(null);
/*      */       
/* 1007 */       class_2338 offset = center();
/*      */       
/* 1009 */       BlockBuffer forwards = cut ? new BlockBuffer() : null;
/* 1010 */       BlockBuffer backwards = cut ? new BlockBuffer() : null;
/* 1011 */       IntWrapper changeCount = cut ? new IntWrapper() : null;
/* 1012 */       class_2680 air = class_2246.field_10124.method_9564();
/*      */       
/* 1014 */       LongOpenHashSet longOpenHashSet1 = new LongOpenHashSet();
/* 1015 */       LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
/* 1016 */       ChunkedBlockRegion blockBuffer = new ChunkedBlockRegion();
/* 1017 */       ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 1018 */       Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/* 1019 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*      */       
/* 1021 */       int minSectionX = this.min.method_10263() >> 4;
/* 1022 */       int minSectionY = Math.max(world.method_32891(), this.min.method_10264() >> 4);
/* 1023 */       int minSectionZ = this.min.method_10260() >> 4;
/*      */       
/* 1025 */       int maxSectionX = this.max.method_10263() >> 4;
/* 1026 */       int maxSectionY = Math.min(world.method_31597(), this.max.method_10264() >> 4);
/* 1027 */       int maxSectionZ = this.max.method_10260() >> 4;
/*      */       
/* 1029 */       ServerConfig serverConfig = (Axiom.getInstance()).serverConfig;
/*      */       
/* 1031 */       for (int sx = minSectionX; sx <= maxSectionX; sx++) {
/* 1032 */         for (int sz = minSectionZ; sz <= maxSectionZ; sz++) {
/* 1033 */           class_2818 chunk = (class_2818)world.method_8402(sx, sz, class_2806.field_12803, false);
/*      */           
/* 1035 */           if (chunk == null) {
/* 1036 */             for (int sy = minSectionY; sy <= maxSectionY; sy++) {
/* 1037 */               longOpenHashSet2.add(class_2338.method_10064(sx, sy, sz));
/*      */             }
/*      */           }
/*      */           else {
/*      */             
/* 1042 */             for (int sy = minSectionY; sy <= maxSectionY; sy++) {
/* 1043 */               class_2826 section = chunk.method_38259(chunk.method_31603(sy));
/* 1044 */               if (!section.method_38292()) {
/*      */ 
/*      */ 
/*      */                 
/* 1048 */                 int lx = Math.max(0, this.min.method_10263() - sx * 16);
/* 1049 */                 int ux = Math.min(15, this.max.method_10263() - sx * 16);
/* 1050 */                 int ly = Math.max(0, this.min.method_10264() - sy * 16);
/* 1051 */                 int uy = Math.min(15, this.max.method_10264() - sy * 16);
/* 1052 */                 int lz = Math.max(0, this.min.method_10260() - sz * 16);
/* 1053 */                 int uz = Math.min(15, this.max.method_10260() - sz * 16);
/*      */                 
/* 1055 */                 class_2841<class_2680> container = section.method_12265();
/* 1056 */                 for (int x = lx; x <= ux; x++) {
/* 1057 */                   for (int y = ly; y <= uy; y++) {
/* 1058 */                     for (int z = lz; z <= uz; z++) {
/* 1059 */                       class_2680 blockState = (class_2680)container.method_12321(x, y, z);
/* 1060 */                       if (copyAir || !blockState.method_26215()) {
/* 1061 */                         if (cut) {
/* 1062 */                           forwards.set(x + sx * 16, y + sy * 16, z + sz * 16, air);
/* 1063 */                           backwards.set(x + sx * 16, y + sy * 16, z + sz * 16, blockState);
/* 1064 */                           changeCount.value++;
/*      */                         } 
/*      */                         
/* 1067 */                         blockBuffer.addBlock(x + sx * 16 - offset
/* 1068 */                             .method_10263(), y + sy * 16 - offset
/* 1069 */                             .method_10264(), z + sz * 16 - offset
/* 1070 */                             .method_10260(), blockState);
/*      */ 
/*      */ 
/*      */                         
/* 1074 */                         if (serverConfig.blocksWithCustomData().contains(blockState.method_26204())) {
/* 1075 */                           longOpenHashSet1.add(class_2338.method_10064(x + sx * 16, y + sy * 16, z + sz * 16));
/* 1076 */                         } else if (blockState.method_31709()) {
/* 1077 */                           mutableBlockPos.method_10103(x + sx * 16, y + sy * 16, z + sz * 16);
/* 1078 */                           class_2586 blockEntity = chunk.method_12201((class_2338)mutableBlockPos, class_2818.class_2819.field_12859);
/* 1079 */                           if (blockEntity != null) {
/* 1080 */                             class_2487 nbt = ClientBlockEntitySerializer.serialize(blockEntity, (class_7225.class_7874)world.method_30349());
/* 1081 */                             if (nbt != null) {
/* 1082 */                               if (!nbt.method_33133()) {
/* 1083 */                                 CompressedBlockEntity compressedBlockEntity = CompressedBlockEntity.compress(nbt, baos);
/* 1084 */                                 long pos = class_2338.method_10064(x + sx * 16 - offset
/* 1085 */                                     .method_10263(), y + sy * 16 - offset
/* 1086 */                                     .method_10264(), z + sz * 16 - offset
/* 1087 */                                     .method_10260());
/*      */                                 
/* 1089 */                                 if (cut) {
/* 1090 */                                   backwards.putBlockEntity(x + sx * 16, y + sy * 16, z + sz * 16, compressedBlockEntity);
/*      */                                 }
/* 1092 */                                 long2ObjectOpenHashMap.put(pos, compressedBlockEntity);
/*      */                               } 
/*      */                             } else {
/* 1095 */                               longOpenHashSet1.add(mutableBlockPos.method_10063());
/*      */                             } 
/*      */                           } 
/*      */                         } 
/*      */                       } 
/*      */                     } 
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/* 1107 */       }  if (longOpenHashSet1.isEmpty() && longOpenHashSet2.isEmpty()) {
/* 1108 */         if (cut && !blockBuffer.isEmpty()) {
/* 1109 */           class_2338 newOffset = offset.method_10069((blockBuffer
/* 1110 */               .max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer
/* 1111 */               .max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer
/* 1112 */               .max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*      */ 
/*      */           
/* 1115 */           String countString = NumberFormat.getInstance().format(changeCount.value);
/* 1116 */           String historyDescription = AxiomI18n.get("axiom.history_description.cut", new Object[] { countString });
/* 1117 */           Dispatcher.push(new HistoryEntry(forwards, backwards, newOffset, historyDescription, HistoryEntry.MODIFIER_CUT | HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */         } 
/*      */         
/* 1120 */         return CompletableFuture.completedFuture(new SelectionBuffer.CopyResult(blockBuffer, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, offset.method_35830(-1)));
/*      */       } 
/* 1122 */       CompletableFuture<SelectionBuffer.CopyResult> future = new CompletableFuture<>();
/* 1123 */       int minX = this.min.method_10263();
/* 1124 */       int minY = this.min.method_10264();
/* 1125 */       int minZ = this.min.method_10260();
/* 1126 */       int maxX = this.max.method_10263();
/* 1127 */       int maxY = this.max.method_10264();
/* 1128 */       int maxZ = this.max.method_10260();
/* 1129 */       Dispatcher.requestChunkData((LongSet)longOpenHashSet1, (LongSet)longOpenHashSet2, true, (compressedBlockEntities, chunkSections) -> {
/*      */             chunkSections.forEach(());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             compressedBlockEntities.forEach(());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             if (cut && !blockBuffer.isEmpty()) {
/*      */               class_2338 newOffset = offset.method_10069((blockBuffer.max().method_10263() + blockBuffer.min().method_10263()) / 2, (blockBuffer.max().method_10264() + blockBuffer.min().method_10264()) / 2, (blockBuffer.max().method_10260() + blockBuffer.min().method_10260()) / 2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               String countString = NumberFormat.getInstance().format(changeCount.value);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               String historyDescription = AxiomI18n.get("axiom.history_description.cut", new Object[] { countString });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               Dispatcher.push(new HistoryEntry(forwards, backwards, newOffset, historyDescription, HistoryEntry.MODIFIER_CUT | HistoryEntry.MODIFIER_SELECT_ON_BACKSTEP));
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             future.complete(new SelectionBuffer.CopyResult(blockBuffer, loadedNbt, offset.method_35830(-1)));
/*      */           });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1194 */       return future;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void forEach(TriIntConsumer consumer) {
/* 1200 */       int minX = this.min.method_10263();
/* 1201 */       int minY = this.min.method_10264();
/* 1202 */       int minZ = this.min.method_10260();
/* 1203 */       int maxX = this.max.method_10263();
/* 1204 */       int maxY = this.max.method_10264();
/* 1205 */       int maxZ = this.max.method_10260();
/* 1206 */       for (int x = minX; x <= maxX; x++) {
/* 1207 */         for (int y = minY; y <= maxY; y++) {
/* 1208 */           for (int z = minZ; z <= maxZ; z++) {
/* 1209 */             consumer.accept(x, y, z);
/*      */           }
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public void render(class_4184 camera, long time, class_4587 matrices, Matrix4f projection, int effects) {
/* 1217 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*      */       
/* 1219 */       double minX = this.min.method_10263() - 1.0E-4D;
/* 1220 */       double minY = this.min.method_10264() - 1.0E-4D;
/* 1221 */       double minZ = this.min.method_10260() - 1.0E-4D;
/* 1222 */       double maxX = (this.max.method_10263() + 1) + 1.0E-4D;
/* 1223 */       double maxY = (this.max.method_10264() + 1) + 1.0E-4D;
/* 1224 */       double maxZ = (this.max.method_10260() + 1) + 1.0E-4D;
/*      */       
/* 1226 */       matrices.method_22903();
/* 1227 */       matrices.method_22904(minX - (camera.method_19326()).field_1352, minY - (camera.method_19326()).field_1351, minZ - (camera.method_19326()).field_1350);
/* 1228 */       RenderHelper.tryApplyModelViewMatrix();
/*      */       
/* 1230 */       float sizeX = (float)(maxX - minX);
/* 1231 */       float sizeY = (float)(maxY - minY);
/* 1232 */       float sizeZ = (float)(maxZ - minZ);
/*      */       
/* 1234 */       if ((effects & 0x4) != 0) {
/*      */         
/* 1236 */         AxiomRenderer.setShaderColour(1.0F, 0.9F, 0.12F, 1.0F);
/*      */ 
/*      */         
/* 1239 */         class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 1240 */         Shapes.lineBox(matrices, (class_4588)bufferBuilder, 0.0F, 0.0F, 0.0F, sizeX, sizeY, sizeZ, 1.0F, 1.0F, 1.0F, 0.5F, 1.0F, 1.0F, 1.0F);
/*      */ 
/*      */         
/* 1243 */         AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH.render(provider.build());
/*      */ 
/*      */         
/* 1246 */         bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 1247 */         Shapes.lineBox(matrices, (class_4588)bufferBuilder, 0.0F, 0.0F, 0.0F, sizeX, sizeY, sizeZ, 1.0F, 1.0F, 1.0F, 0.15F, 1.0F, 1.0F, 1.0F);
/*      */ 
/*      */         
/* 1250 */         AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*      */         
/* 1252 */         AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*      */       } 
/*      */       
/* 1255 */       EffectRenderer.render((pipeline, target) -> { Shapes.shadedBox(provider, matrices.method_23760().method_23761(), sizeX, sizeY, sizeZ, -1); pipeline.render(target, provider.build()); }time, effects & 0xFFFFFFFB);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1260 */       matrices.method_22909();
/*      */     }
/*      */ 
/*      */     
/*      */     public SelectionBuffer optimize() {
/* 1265 */       if (this.min.method_10263() > this.max.method_10263()) {
/* 1266 */         close();
/* 1267 */         return EMPTY;
/*      */       } 
/* 1269 */       if (this.min.method_10264() > this.max.method_10264()) {
/* 1270 */         close();
/* 1271 */         return EMPTY;
/*      */       } 
/* 1273 */       if (this.min.method_10260() > this.max.method_10260()) {
/* 1274 */         close();
/* 1275 */         return EMPTY;
/*      */       } 
/* 1277 */       return this;
/*      */     }
/*      */     
/*      */     private static boolean aabbCompletelyOverlapsAabb(class_2338 min1, class_2338 max1, class_2338 min2, class_2338 max2) {
/* 1281 */       return (min1.method_10263() <= min2.method_10263() && min1.method_10264() <= min2.method_10264() && min1.method_10260() <= min2.method_10260() && max1
/* 1282 */         .method_10263() >= max2.method_10263() && max1.method_10264() >= max2.method_10264() && max1.method_10260() >= max2.method_10260());
/*      */     }
/*      */     
/*      */     private static boolean areLineSegmentsContinuous(int min1, int max1, int min2, int max2) {
/* 1286 */       int size1 = max1 - min1 + 1;
/* 1287 */       int size2 = max2 - min2 + 1;
/*      */       
/* 1289 */       float mid1 = (min1 + max1);
/* 1290 */       float mid2 = (min2 + max2);
/*      */       
/* 1292 */       float midDiff = Math.abs(mid1 - mid2);
/* 1293 */       return (midDiff <= (size1 + size2));
/*      */     }
/*      */     
/*      */     private static boolean lineSegmentsIntersect(int min1, int max1, int min2, int max2) {
/* 1297 */       int size1 = max1 - min1 + 1;
/* 1298 */       int size2 = max2 - min2 + 1;
/*      */       
/* 1300 */       float mid1 = (min1 + max1);
/* 1301 */       float mid2 = (min2 + max2);
/*      */       
/* 1303 */       float midDiff = Math.abs(mid1 - mid2);
/* 1304 */       return (midDiff < (size1 + size2));
/*      */     } }
/*      */   
/*      */   default void pushActiveSelectionHistory(class_2338 oldCenter, int oldCount, SelectionHistoryElement oldElement) {
/*      */     String historyDescription;
/* 1309 */     int newCount = size();
/* 1310 */     int selectionDelta = newCount - oldCount;
/*      */     
/* 1312 */     SelectionHistoryElement newElement = createHistoryElement();
/*      */ 
/*      */     
/* 1315 */     if (selectionDelta > 0) {
/* 1316 */       if (oldCount == 0) {
/* 1317 */         historyDescription = AxiomI18n.get("axiom.history_description.selected", new Object[] {
/* 1318 */               NumberFormat.getInstance().format(newCount) });
/*      */       } else {
/* 1320 */         historyDescription = AxiomI18n.get("axiom.history_description.selected_additional", new Object[] {
/* 1321 */               NumberFormat.getInstance().format(selectionDelta) });
/*      */       } 
/* 1323 */     } else if (selectionDelta < 0) {
/* 1324 */       if (newCount == 0) {
/* 1325 */         historyDescription = AxiomI18n.get("axiom.history_description.deselected_all");
/*      */       } else {
/* 1327 */         historyDescription = AxiomI18n.get("axiom.history_description.deselected", new Object[] { NumberFormat.getInstance().format(-selectionDelta) });
/*      */       } 
/*      */     } else {
/* 1330 */       historyDescription = AxiomI18n.get("axiom.history_description.selected", new Object[] {
/* 1331 */             NumberFormat.getInstance().format(newCount)
/*      */           });
/*      */     } 
/* 1334 */     class_2338 center = center();
/* 1335 */     if (center == null) {
/* 1336 */       if (oldCenter == null)
/* 1337 */         return;  center = oldCenter;
/*      */     } 
/*      */     
/* 1340 */     Dispatcher.pushActiveSelection(new HistoryEntry(newElement, oldElement, center, historyDescription, 0));
/*      */   }
/*      */   
/*      */   static boolean addAABBToBooleanRegion(ChunkedBooleanRegion selectionRegion, class_2338 min, class_2338 max) {
/* 1344 */     boolean changed = false;
/* 1345 */     int minX = min.method_10263();
/* 1346 */     int minY = min.method_10264();
/* 1347 */     int minZ = min.method_10260();
/* 1348 */     int maxX = max.method_10263();
/* 1349 */     int maxY = max.method_10264();
/* 1350 */     int maxZ = max.method_10260();
/* 1351 */     for (int x = minX; x <= maxX; x++) {
/* 1352 */       for (int y = minY; y <= maxY; y++) {
/* 1353 */         for (int z = minZ; z <= maxZ; z++) {
/* 1354 */           changed |= selectionRegion.add(x, y, z);
/*      */         }
/*      */       } 
/*      */     } 
/* 1358 */     return changed;
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\SelectionBuffer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */