/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
/*     */ import java.text.NumberFormat;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class HollowOperation
/*     */ {
/*     */   public static void hollow() {
/*  28 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  29 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  30 */       hollowOrFillGapsAABB(aabb, false); }
/*  31 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  32 */       hollowOrFillGapsSet(set, false); }
/*     */   
/*     */   }
/*     */   
/*     */   public static void fillGaps() {
/*  37 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  38 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  39 */       hollowOrFillGapsAABB(aabb, true); }
/*  40 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  41 */       hollowOrFillGapsSet(set, true); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void hollowOrFillGapsAABB(SelectionBuffer.AABB aabb, boolean fillGaps) {
/*  46 */     class_638 world = (class_310.method_1551()).field_1687;
/*  47 */     if (world == null)
/*     */       return; 
/*  49 */     int minX = aabb.min().method_10263();
/*  50 */     int minY = aabb.min().method_10264();
/*  51 */     int minZ = aabb.min().method_10260();
/*  52 */     int maxX = aabb.max().method_10263();
/*  53 */     int maxY = aabb.max().method_10264();
/*  54 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  56 */     minY = Math.max(world.method_31607(), minY);
/*  57 */     maxY = Math.min(world.method_31600(), maxY);
/*     */     
/*  59 */     LongArrayFIFOQueue queue = new LongArrayFIFOQueue();
/*  60 */     PositionSet visited = new PositionSet();
/*     */     
/*  62 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     int x;
/*  64 */     for (x = minX; x <= maxX; x++) {
/*  65 */       for (int z = minZ; z <= maxZ; z++) {
/*  66 */         propagate((class_1937)world, mutableBlockPos.method_10103(x, maxY + 1, z), class_2350.field_11033, queue, visited);
/*  67 */         propagate((class_1937)world, mutableBlockPos.method_10103(x, minY - 1, z), class_2350.field_11036, queue, visited);
/*     */       } 
/*     */     } 
/*  70 */     for (x = minX; x <= maxX; x++) {
/*  71 */       for (int j = minY; j <= maxY; j++) {
/*  72 */         propagate((class_1937)world, mutableBlockPos.method_10103(x, j, maxZ + 1), class_2350.field_11043, queue, visited);
/*  73 */         propagate((class_1937)world, mutableBlockPos.method_10103(x, j, minZ - 1), class_2350.field_11035, queue, visited);
/*     */       } 
/*     */     } 
/*  76 */     for (int y = minY; y <= maxY; y++) {
/*  77 */       for (int z = minZ; z <= maxZ; z++) {
/*  78 */         propagate((class_1937)world, mutableBlockPos.method_10103(maxX + 1, y, z), class_2350.field_11039, queue, visited);
/*  79 */         propagate((class_1937)world, mutableBlockPos.method_10103(minX - 1, y, z), class_2350.field_11034, queue, visited);
/*     */       } 
/*     */     } 
/*     */     
/*  83 */     class_2350[] directions = class_2350.values();
/*  84 */     while (!queue.isEmpty()) {
/*  85 */       long pos = queue.dequeueLong();
/*  86 */       for (class_2350 direction : directions) {
/*  87 */         mutableBlockPos.method_16363(pos);
/*     */         
/*  89 */         int neighborX = mutableBlockPos.method_10263() + direction.method_10148();
/*  90 */         int neighborY = mutableBlockPos.method_10264() + direction.method_10164();
/*  91 */         int neighborZ = mutableBlockPos.method_10260() + direction.method_10165();
/*     */         
/*  93 */         if (neighborX >= minX && neighborY >= minY && neighborZ >= minZ && neighborX <= maxX && neighborY <= maxY && neighborZ <= maxZ && 
/*     */           
/*  95 */           !visited.contains(neighborX, neighborY, neighborZ))
/*     */         {
/*     */ 
/*     */           
/*  99 */           propagate((class_1937)world, mutableBlockPos, direction, queue, visited);
/*     */         }
/*     */       } 
/*     */     } 
/* 103 */     BlockBuffer setOperation = new BlockBuffer();
/* 104 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 106 */     int changeCount = 0;
/*     */     
/* 108 */     class_2680 activeBlock = Tool.getActiveBlock();
/*     */     
/* 110 */     for (int i = minX; i <= maxX; i++) {
/* 111 */       for (int j = minY; j <= maxY; j++) {
/* 112 */         for (int z = minZ; z <= maxZ; z++) {
/* 113 */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(i, j, z));
/* 114 */           if (block.method_26204() != class_2246.field_10243 && 
/* 115 */             block.method_26215() == fillGaps && 
/* 116 */             !visited.contains(i, j, z) && 
/* 117 */             !visited.contains(i + 1, j, z) && 
/* 118 */             !visited.contains(i - 1, j, z) && 
/* 119 */             !visited.contains(i, j + 1, z) && 
/* 120 */             !visited.contains(i, j - 1, z) && 
/* 121 */             !visited.contains(i, j, z + 1) && 
/* 122 */             !visited.contains(i, j, z - 1)) {
/*     */             
/* 124 */             changeCount++;
/* 125 */             if (fillGaps) {
/* 126 */               setOperation.set(i, j, z, activeBlock);
/* 127 */               previousBlocksForUndo.set(i, j, z, block);
/*     */             } else {
/* 129 */               setOperation.set(i, j, z, class_2246.field_10124.method_9564());
/* 130 */               previousBlocksForUndo.set(i, j, z, block);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 136 */     String desc = fillGaps ? "axiom.history_description.filled_gaps" : "axiom.history_description.hollowed";
/*     */     
/* 138 */     String countString = NumberFormat.getInstance().format(changeCount);
/* 139 */     String historyDescription = AxiomI18n.get(desc, new Object[] { countString });
/* 140 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void hollowOrFillGapsSet(SelectionBuffer.Set set, boolean fillGaps) {
/* 144 */     class_638 world = (class_310.method_1551()).field_1687;
/* 145 */     if (world == null)
/*     */       return; 
/* 147 */     ChunkedBooleanRegion region = set.selectionRegion;
/*     */     
/* 149 */     LongArrayFIFOQueue queue = new LongArrayFIFOQueue();
/* 150 */     PositionSet visited = new PositionSet();
/*     */     
/* 152 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 154 */     region.forEach((x, y, z) -> {
/*     */           if (!region.contains(x + 1, y, z)) {
/*     */             propagate((class_1937)world, mutableBlockPos.method_10103(x + 1, y, z), class_2350.field_11039, queue, visited);
/*     */           }
/*     */           
/*     */           if (!region.contains(x - 1, y, z)) {
/*     */             propagate((class_1937)world, mutableBlockPos.method_10103(x - 1, y, z), class_2350.field_11034, queue, visited);
/*     */           }
/*     */           if (!region.contains(x, y + 1, z)) {
/*     */             propagate((class_1937)world, mutableBlockPos.method_10103(x, y + 1, z), class_2350.field_11033, queue, visited);
/*     */           }
/*     */           if (!region.contains(x, y - 1, z)) {
/*     */             propagate((class_1937)world, mutableBlockPos.method_10103(x, y - 1, z), class_2350.field_11036, queue, visited);
/*     */           }
/*     */           if (!region.contains(x, y, z + 1)) {
/*     */             propagate((class_1937)world, mutableBlockPos.method_10103(x, y, z + 1), class_2350.field_11043, queue, visited);
/*     */           }
/*     */           if (!region.contains(x, y, z - 1)) {
/*     */             propagate((class_1937)world, mutableBlockPos.method_10103(x, y, z - 1), class_2350.field_11035, queue, visited);
/*     */           }
/*     */         });
/* 175 */     class_2350[] directions = class_2350.values();
/* 176 */     while (!queue.isEmpty()) {
/* 177 */       long pos = queue.dequeueLong();
/* 178 */       for (class_2350 direction : directions) {
/* 179 */         mutableBlockPos.method_16363(pos);
/*     */         
/* 181 */         int neighborX = mutableBlockPos.method_10263() + direction.method_10148();
/* 182 */         int neighborY = mutableBlockPos.method_10264() + direction.method_10164();
/* 183 */         int neighborZ = mutableBlockPos.method_10260() + direction.method_10165();
/*     */         
/* 185 */         if (region.contains(neighborX, neighborY, neighborZ) && !visited.contains(neighborX, neighborY, neighborZ))
/*     */         {
/*     */ 
/*     */           
/* 189 */           propagate((class_1937)world, mutableBlockPos, direction, queue, visited);
/*     */         }
/*     */       } 
/*     */     } 
/* 193 */     BlockBuffer setOperation = new BlockBuffer();
/* 194 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 196 */     IntWrapper changeCount = new IntWrapper();
/*     */     
/* 198 */     class_2680 activeBlock = Tool.getActiveBlock();
/*     */     
/* 200 */     region.forEach((x, y, z) -> {
/*     */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z)); if (block.method_26204() == class_2246.field_10243)
/*     */             return;  if (block.method_26215() != fillGaps)
/*     */             return;  if (visited.contains(x, y, z))
/*     */             return;  if (visited.contains(x + 1, y, z) || !region.contains(x + 1, y, z))
/*     */             return;  if (visited.contains(x - 1, y, z) || !region.contains(x - 1, y, z))
/*     */             return;  if (visited.contains(x, y + 1, z) || !region.contains(x, y + 1, z))
/*     */             return;  if (visited.contains(x, y - 1, z) || !region.contains(x, y - 1, z))
/*     */             return; 
/*     */           if (visited.contains(x, y, z + 1) || !region.contains(x, y, z + 1))
/*     */             return; 
/*     */           if (visited.contains(x, y, z - 1) || !region.contains(x, y, z - 1))
/*     */             return; 
/*     */           changeCount.value++;
/*     */           if (fillGaps) {
/*     */             setOperation.set(x, y, z, activeBlock);
/*     */             previousBlocksForUndo.set(x, y, z, block);
/*     */           } else {
/*     */             setOperation.set(x, y, z, class_2246.field_10124.method_9564());
/*     */             previousBlocksForUndo.set(x, y, z, block);
/*     */           } 
/*     */         });
/* 222 */     String desc = fillGaps ? "axiom.history_description.filled_gaps" : "axiom.history_description.hollowed";
/*     */     
/* 224 */     String countString = NumberFormat.getInstance().format(changeCount.value);
/* 225 */     String historyDescription = AxiomI18n.get(desc, new Object[] { countString });
/* 226 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void propagate(class_1937 level, class_2338.class_2339 pos, class_2350 direction, LongArrayFIFOQueue queue, PositionSet visited) {
/* 230 */     class_2680 fromBlock = level.method_8320((class_2338)pos);
/* 231 */     class_265 fromShape = fromBlock.method_26173(direction);
/*     */     
/* 233 */     pos.method_10098(direction);
/*     */     
/* 235 */     class_2680 toBlock = level.method_8320((class_2338)pos);
/* 236 */     if (toBlock.method_26225()) {
/* 237 */       class_265 toShape = toBlock.method_26173(direction.method_10153());
/* 238 */       if (class_259.method_20713(fromShape, toShape)) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 243 */     queue.enqueue(pos.method_10063());
/* 244 */     visited.add(pos.method_10263(), pos.method_10264(), pos.method_10260());
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\HollowOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */