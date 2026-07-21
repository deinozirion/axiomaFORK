/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class FillNearestOperation
/*     */ {
/*  25 */   private static final class_2680 AIR = class_2246.field_10124.method_9564();
/*     */   
/*     */   public static void fillNearest() {
/*  28 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*     */     
/*  30 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  31 */       fillNearestAABB(aabb); }
/*  32 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  33 */       fillNearestSet(set); }
/*     */   
/*     */   }
/*     */   private static final class PropagateDataBlock extends Record { private final long origin; private final class_2680 blockState;
/*  37 */     private PropagateDataBlock(long origin, class_2680 blockState) { this.origin = origin; this.blockState = blockState; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/operations/FillNearestOperation$PropagateDataBlock;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #37	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  37 */       //   0	7	0	this	Lcom/moulberry/axiom/operations/FillNearestOperation$PropagateDataBlock; } public long origin() { return this.origin; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/operations/FillNearestOperation$PropagateDataBlock;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #37	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  37 */       //   0	7	0	this	Lcom/moulberry/axiom/operations/FillNearestOperation$PropagateDataBlock; } public class_2680 blockState() { return this.blockState; }
/*     */     
/*     */     public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/operations/FillNearestOperation$PropagateDataBlock;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #37	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/operations/FillNearestOperation$PropagateDataBlock;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */     } }
/*     */   private static final class PropagateData { private int minDistanceSq; private boolean queued = false; private final List<FillNearestOperation.PropagateDataBlock> blocks;
/*     */     PropagateData(int minDistanceSq, List<FillNearestOperation.PropagateDataBlock> blocks) {
/*  44 */       this.minDistanceSq = minDistanceSq;
/*  45 */       this.blocks = blocks;
/*     */     } }
/*     */ 
/*     */   
/*     */   private static void fillNearestAABB(SelectionBuffer.AABB aabb) {
/*  50 */     class_638 world = (class_310.method_1551()).field_1687;
/*  51 */     if (world == null)
/*     */       return; 
/*  53 */     int minX = aabb.min().method_10263();
/*  54 */     int minY = aabb.min().method_10264();
/*  55 */     int minZ = aabb.min().method_10260();
/*  56 */     int maxX = aabb.max().method_10263();
/*  57 */     int maxY = aabb.max().method_10264();
/*  58 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  60 */     minY = Math.max(world.method_31607(), minY);
/*  61 */     maxY = Math.min(world.method_31600(), maxY);
/*     */     
/*  63 */     Position2ObjectMap<PropagateData> propagateDataMap = new Position2ObjectMap(k -> new PropagateData[4096]);
/*     */     
/*  65 */     LongArrayFIFOQueue propagateQueue = new LongArrayFIFOQueue();
/*     */     
/*  67 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*     */     int i;
/*  70 */     for (i = minX; i <= maxX; i++) {
/*  71 */       for (int z = minZ; z <= maxZ; z++) {
/*  72 */         class_2680 maxBlock = world.method_8320((class_2338)mutableBlockPos.method_10103(i, maxY + 1, z));
/*  73 */         if (!maxBlock.method_26215()) {
/*  74 */           PropagateDataBlock maxPropagateDataBlock = new PropagateDataBlock(class_2338.method_10064(i, maxY + 1, z), maxBlock);
/*  75 */           initialPropagateTo((class_1937)world, i, maxY, z, mutableBlockPos, propagateDataMap, propagateQueue, maxPropagateDataBlock);
/*     */         } 
/*     */         
/*  78 */         class_2680 minBlock = world.method_8320((class_2338)mutableBlockPos.method_10103(i, minY - 1, z));
/*  79 */         if (!minBlock.method_26215()) {
/*  80 */           PropagateDataBlock minPropagateDataBlock = new PropagateDataBlock(class_2338.method_10064(i, minY - 1, z), minBlock);
/*  81 */           initialPropagateTo((class_1937)world, i, minY, z, mutableBlockPos, propagateDataMap, propagateQueue, minPropagateDataBlock);
/*     */         } 
/*     */       } 
/*     */     } 
/*  85 */     for (i = minX; i <= maxX; i++) {
/*  86 */       for (int j = minY; j <= maxY; j++) {
/*  87 */         class_2680 maxBlock = world.method_8320((class_2338)mutableBlockPos.method_10103(i, j, maxZ + 1));
/*  88 */         if (!maxBlock.method_26215()) {
/*  89 */           PropagateDataBlock maxPropagateDataBlock = new PropagateDataBlock(class_2338.method_10064(i, j, maxZ + 1), maxBlock);
/*  90 */           initialPropagateTo((class_1937)world, i, j, maxZ, mutableBlockPos, propagateDataMap, propagateQueue, maxPropagateDataBlock);
/*     */         } 
/*     */         
/*  93 */         class_2680 minBlock = world.method_8320((class_2338)mutableBlockPos.method_10103(i, j, minZ - 1));
/*  94 */         if (!minBlock.method_26215()) {
/*  95 */           PropagateDataBlock minPropagateDataBlock = new PropagateDataBlock(class_2338.method_10064(i, j, minZ - 1), minBlock);
/*  96 */           initialPropagateTo((class_1937)world, i, j, minZ, mutableBlockPos, propagateDataMap, propagateQueue, minPropagateDataBlock);
/*     */         } 
/*     */       } 
/*     */     } 
/* 100 */     for (int y = minY; y <= maxY; y++) {
/* 101 */       for (int z = minZ; z <= maxZ; z++) {
/* 102 */         class_2680 maxBlock = world.method_8320((class_2338)mutableBlockPos.method_10103(maxX + 1, y, z));
/* 103 */         if (!maxBlock.method_26215()) {
/* 104 */           PropagateDataBlock maxPropagateDataBlock = new PropagateDataBlock(class_2338.method_10064(maxX + 1, y, z), maxBlock);
/* 105 */           initialPropagateTo((class_1937)world, maxX, y, z, mutableBlockPos, propagateDataMap, propagateQueue, maxPropagateDataBlock);
/*     */         } 
/*     */         
/* 108 */         class_2680 minBlock = world.method_8320((class_2338)mutableBlockPos.method_10103(minX - 1, y, z));
/* 109 */         if (!minBlock.method_26215()) {
/* 110 */           PropagateDataBlock minPropagateDataBlock = new PropagateDataBlock(class_2338.method_10064(minX - 1, y, z), minBlock);
/* 111 */           initialPropagateTo((class_1937)world, minX, y, z, mutableBlockPos, propagateDataMap, propagateQueue, minPropagateDataBlock);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 117 */     for (int x = minX; x <= maxX; x++) {
/* 118 */       for (int z = minZ; z <= maxZ; z++) {
/* 119 */         for (int j = minY; j <= maxY; j++) {
/* 120 */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, j, z));
/* 121 */           if (!block.method_26215()) {
/* 122 */             PropagateDataBlock propagateDataBlock = new PropagateDataBlock(class_2338.method_10064(x, j, z), block);
/* 123 */             propagateDataMap.put(x, j, z, new PropagateData(0, null));
/*     */             
/* 125 */             if (x < maxX) {
/* 126 */               initialPropagateTo((class_1937)world, x + 1, j, z, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/* 128 */             if (x > minX) {
/* 129 */               initialPropagateTo((class_1937)world, x - 1, j, z, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/* 131 */             if (j < maxY) {
/* 132 */               initialPropagateTo((class_1937)world, x, j + 1, z, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/* 134 */             if (j > minY) {
/* 135 */               initialPropagateTo((class_1937)world, x, j - 1, z, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/* 137 */             if (z < maxZ) {
/* 138 */               initialPropagateTo((class_1937)world, x, j, z + 1, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/* 140 */             if (z > minZ) {
/* 141 */               initialPropagateTo((class_1937)world, x, j, z - 1, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 148 */     while (!propagateQueue.isEmpty()) {
/* 149 */       long pos = propagateQueue.dequeueLong();
/* 150 */       int j = class_2338.method_10061(pos);
/* 151 */       int k = class_2338.method_10071(pos);
/* 152 */       int z = class_2338.method_10083(pos);
/*     */       
/* 154 */       PropagateData propagateData = (PropagateData)propagateDataMap.get(j, k, z);
/* 155 */       propagateData.queued = false;
/*     */       
/* 157 */       if (j < maxX) {
/* 158 */         propagateTo(j + 1, k, z, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 160 */       if (j > minX) {
/* 161 */         propagateTo(j - 1, k, z, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 163 */       if (k < maxY) {
/* 164 */         propagateTo(j, k + 1, z, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 166 */       if (k > minY) {
/* 167 */         propagateTo(j, k - 1, z, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 169 */       if (z < maxZ) {
/* 170 */         propagateTo(j, k, z + 1, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 172 */       if (z > minZ) {
/* 173 */         propagateTo(j, k, z - 1, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/*     */     } 
/*     */     
/* 177 */     BlockBuffer setOperation = new BlockBuffer();
/* 178 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/* 179 */     IntWrapper changeCount = new IntWrapper();
/* 180 */     propagateDataMap.forEachEntry((x, y, z, data) -> {
/*     */           if (data.blocks != null) {
/*     */             class_2680 blockState = ((PropagateDataBlock)data.blocks.get(0)).blockState;
/*     */             
/*     */             setOperation.set(x, y, z, blockState);
/*     */             previousBlocksForUndo.set(x, y, z, AIR);
/*     */             changeCount.value++;
/*     */           } 
/*     */         });
/* 189 */     if (changeCount.value == 0)
/*     */       return; 
/* 191 */     String countString = NumberFormat.getInstance().format(changeCount.value);
/* 192 */     String historyDescription = AxiomI18n.get("axiom.history_description.fill_nearest", new Object[] { countString });
/* 193 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void fillNearestSet(SelectionBuffer.Set set) {
/* 197 */     class_638 world = (class_310.method_1551()).field_1687;
/* 198 */     if (world == null)
/*     */       return; 
/* 200 */     Position2ObjectMap<PropagateData> propagateDataMap = new Position2ObjectMap(k -> new PropagateData[4096]);
/*     */     
/* 202 */     LongArrayFIFOQueue propagateQueue = new LongArrayFIFOQueue();
/*     */     
/* 204 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 206 */     ChunkedBooleanRegion region = set.selectionRegion;
/*     */     
/* 208 */     region.forEach((x, y, z) -> {
/*     */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           
/*     */           if (!block.method_26215()) {
/*     */             PropagateDataBlock propagateDataBlock = new PropagateDataBlock(class_2338.method_10064(x, y, z), block);
/*     */             
/*     */             propagateDataMap.put(x, y, z, new PropagateData(0, null));
/*     */             
/*     */             if (region.contains(x + 1, y, z)) {
/*     */               initialPropagateTo((class_1937)world, x + 1, y, z, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/*     */             
/*     */             if (region.contains(x - 1, y, z)) {
/*     */               initialPropagateTo((class_1937)world, x - 1, y, z, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/*     */             if (region.contains(x, y + 1, z)) {
/*     */               initialPropagateTo((class_1937)world, x, y + 1, z, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/*     */             if (region.contains(x, y - 1, z)) {
/*     */               initialPropagateTo((class_1937)world, x, y - 1, z, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/*     */             if (region.contains(x, y, z + 1)) {
/*     */               initialPropagateTo((class_1937)world, x, y, z + 1, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/*     */             if (region.contains(x, y, z - 1)) {
/*     */               initialPropagateTo((class_1937)world, x, y, z - 1, mutableBlockPos, propagateDataMap, propagateQueue, propagateDataBlock);
/*     */             }
/*     */           } else {
/*     */             if (!region.contains(x + 1, y, z)) {
/*     */               class_2680 neighbor = world.method_8320((class_2338)mutableBlockPos.method_10103(x + 1, y, z));
/*     */               if (!neighbor.method_26215()) {
/*     */                 PropagateDataBlock propagateNeighbor = new PropagateDataBlock(class_2338.method_10064(x + 1, y, z), neighbor);
/*     */                 initialPropagateToAssumeAir(x, y, z, propagateDataMap, propagateQueue, propagateNeighbor);
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */             if (!region.contains(x - 1, y, z)) {
/*     */               class_2680 neighbor = world.method_8320((class_2338)mutableBlockPos.method_10103(x - 1, y, z));
/*     */               if (!neighbor.method_26215()) {
/*     */                 PropagateDataBlock propagateNeighbor = new PropagateDataBlock(class_2338.method_10064(x - 1, y, z), neighbor);
/*     */                 initialPropagateToAssumeAir(x, y, z, propagateDataMap, propagateQueue, propagateNeighbor);
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */             if (!region.contains(x, y + 1, z)) {
/*     */               class_2680 neighbor = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y + 1, z));
/*     */               if (!neighbor.method_26215()) {
/*     */                 PropagateDataBlock propagateNeighbor = new PropagateDataBlock(class_2338.method_10064(x, y + 1, z), neighbor);
/*     */                 initialPropagateToAssumeAir(x, y, z, propagateDataMap, propagateQueue, propagateNeighbor);
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */             if (!region.contains(x, y - 1, z)) {
/*     */               class_2680 neighbor = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z));
/*     */               if (!neighbor.method_26215()) {
/*     */                 PropagateDataBlock propagateNeighbor = new PropagateDataBlock(class_2338.method_10064(x, y - 1, z), neighbor);
/*     */                 initialPropagateToAssumeAir(x, y, z, propagateDataMap, propagateQueue, propagateNeighbor);
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */             if (!region.contains(x, y, z + 1)) {
/*     */               class_2680 neighbor = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z + 1));
/*     */               if (!neighbor.method_26215()) {
/*     */                 PropagateDataBlock propagateNeighbor = new PropagateDataBlock(class_2338.method_10064(x, y, z + 1), neighbor);
/*     */                 initialPropagateToAssumeAir(x, y, z, propagateDataMap, propagateQueue, propagateNeighbor);
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */             if (!region.contains(x, y, z - 1)) {
/*     */               class_2680 neighbor = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z - 1));
/*     */               if (!neighbor.method_26215()) {
/*     */                 PropagateDataBlock propagateNeighbor = new PropagateDataBlock(class_2338.method_10064(x, y, z - 1), neighbor);
/*     */                 initialPropagateToAssumeAir(x, y, z, propagateDataMap, propagateQueue, propagateNeighbor);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/* 285 */     while (!propagateQueue.isEmpty()) {
/* 286 */       long pos = propagateQueue.dequeueLong();
/* 287 */       int x = class_2338.method_10061(pos);
/* 288 */       int y = class_2338.method_10071(pos);
/* 289 */       int z = class_2338.method_10083(pos);
/*     */       
/* 291 */       PropagateData propagateData = (PropagateData)propagateDataMap.get(x, y, z);
/* 292 */       propagateData.queued = false;
/*     */       
/* 294 */       if (region.contains(x + 1, y, z)) {
/* 295 */         propagateTo(x + 1, y, z, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 297 */       if (region.contains(x - 1, y, z)) {
/* 298 */         propagateTo(x - 1, y, z, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 300 */       if (region.contains(x, y + 1, z)) {
/* 301 */         propagateTo(x, y + 1, z, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 303 */       if (region.contains(x, y - 1, z)) {
/* 304 */         propagateTo(x, y - 1, z, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 306 */       if (region.contains(x, y, z + 1)) {
/* 307 */         propagateTo(x, y, z + 1, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/* 309 */       if (region.contains(x, y, z - 1)) {
/* 310 */         propagateTo(x, y, z - 1, propagateDataMap, propagateQueue, propagateData.blocks);
/*     */       }
/*     */     } 
/*     */     
/* 314 */     BlockBuffer setOperation = new BlockBuffer();
/* 315 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/* 316 */     IntWrapper changeCount = new IntWrapper();
/* 317 */     propagateDataMap.forEachEntry((x, y, z, data) -> {
/*     */           if (data.blocks != null) {
/*     */             class_2680 blockState = ((PropagateDataBlock)data.blocks.get(0)).blockState;
/*     */             
/*     */             setOperation.set(x, y, z, blockState);
/*     */             previousBlocksForUndo.set(x, y, z, AIR);
/*     */             changeCount.value++;
/*     */           } 
/*     */         });
/* 326 */     if (changeCount.value == 0)
/*     */       return; 
/* 328 */     String countString = NumberFormat.getInstance().format(changeCount.value);
/* 329 */     String historyDescription = AxiomI18n.get("axiom.history_description.fill_nearest", new Object[] { countString });
/* 330 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.center(), historyDescription, 0));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void initialPropagateTo(class_1937 level, int x, int y, int z, class_2338.class_2339 mutableBlockPos, Position2ObjectMap<PropagateData> propagateDataMap, LongArrayFIFOQueue propagateQueue, PropagateDataBlock propagateDataBlock) {
/* 336 */     class_2680 state = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/* 337 */     if (!state.method_26215())
/*     */       return; 
/* 339 */     PropagateData propagateData = (PropagateData)propagateDataMap.get(x, y, z);
/* 340 */     if (propagateData == null) {
/* 341 */       List<PropagateDataBlock> list = new ArrayList<>();
/* 342 */       list.add(propagateDataBlock);
/* 343 */       propagateData = new PropagateData(1, list);
/* 344 */       propagateData.queued = true;
/* 345 */       propagateDataMap.put(x, y, z, propagateData);
/* 346 */       propagateQueue.enqueue(class_2338.method_10064(x, y, z));
/* 347 */     } else if (propagateData.minDistanceSq != 0) {
/* 348 */       propagateData.blocks.add(propagateDataBlock);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void initialPropagateToAssumeAir(int x, int y, int z, Position2ObjectMap<PropagateData> propagateDataMap, LongArrayFIFOQueue propagateQueue, PropagateDataBlock propagateDataBlock) {
/* 354 */     PropagateData propagateData = (PropagateData)propagateDataMap.get(x, y, z);
/* 355 */     if (propagateData == null) {
/* 356 */       List<PropagateDataBlock> list = new ArrayList<>();
/* 357 */       list.add(propagateDataBlock);
/* 358 */       propagateData = new PropagateData(1, list);
/* 359 */       propagateData.queued = true;
/* 360 */       propagateDataMap.put(x, y, z, propagateData);
/* 361 */       propagateQueue.enqueue(class_2338.method_10064(x, y, z));
/* 362 */     } else if (propagateData.minDistanceSq != 0) {
/* 363 */       propagateData.blocks.add(propagateDataBlock);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void propagateTo(int x, int y, int z, Position2ObjectMap<PropagateData> propagateDataMap, LongArrayFIFOQueue propagateQueue, List<PropagateDataBlock> blocks) {
/* 369 */     PropagateData propagateData = (PropagateData)propagateDataMap.get(x, y, z);
/* 370 */     if (propagateData != null && propagateData.minDistanceSq == 0)
/*     */       return; 
/* 372 */     int minDistanceSq = Integer.MAX_VALUE;
/* 373 */     PropagateDataBlock minPropagate = null;
/*     */     
/* 375 */     for (PropagateDataBlock block : blocks) {
/* 376 */       int dx = class_2338.method_10061(block.origin) - x;
/* 377 */       int dy = class_2338.method_10071(block.origin) - y;
/* 378 */       int dz = class_2338.method_10083(block.origin) - z;
/*     */       
/* 380 */       int distanceSq = dx * dx + dy * dy + dz * dz;
/* 381 */       if (distanceSq < minDistanceSq) {
/* 382 */         minDistanceSq = distanceSq;
/* 383 */         minPropagate = block;
/*     */       } 
/*     */     } 
/*     */     
/* 387 */     if (propagateData == null) {
/* 388 */       List<PropagateDataBlock> list = new ArrayList<>();
/* 389 */       list.add(minPropagate);
/* 390 */       propagateData = new PropagateData(minDistanceSq, list);
/* 391 */       propagateData.queued = true;
/* 392 */       propagateDataMap.put(x, y, z, propagateData);
/* 393 */       propagateQueue.enqueue(class_2338.method_10064(x, y, z));
/* 394 */     } else if (minDistanceSq < propagateData.minDistanceSq) {
/* 395 */       propagateData.minDistanceSq = minDistanceSq;
/* 396 */       propagateData.blocks.clear();
/* 397 */       propagateData.blocks.add(minPropagate);
/* 398 */       if (!propagateData.queued) {
/* 399 */         propagateQueue.enqueue(class_2338.method_10064(x, y, z));
/* 400 */         propagateData.queued = true;
/*     */       } 
/* 402 */     } else if (minDistanceSq == propagateData.minDistanceSq) {
/* 403 */       propagateData.blocks.add(minPropagate);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\FillNearestOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */