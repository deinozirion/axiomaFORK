/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.text.NumberFormat;
/*     */ import net.minecraft.class_1923;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class SimulateGravityOperation {
/*     */   public static void gravity() {
/*  23 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  24 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  25 */       gravity(aabb); }
/*  26 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  27 */       gravity(set); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void gravity(SelectionBuffer.AABB aabb) {
/*  32 */     class_638 world = (class_310.method_1551()).field_1687;
/*  33 */     if (world == null)
/*     */       return; 
/*  35 */     BlockBuffer setOperation = new BlockBuffer();
/*  36 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  38 */     int minX = aabb.min().method_10263();
/*  39 */     int minY = aabb.min().method_10264();
/*  40 */     int minZ = aabb.min().method_10260();
/*  41 */     int maxX = aabb.max().method_10263();
/*  42 */     int maxY = aabb.max().method_10264();
/*  43 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  45 */     minY = Math.max(world.method_31607(), minY);
/*  46 */     maxY = Math.min(world.method_31600(), maxY);
/*     */     
/*  48 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  50 */     int movedCount = 0;
/*     */     
/*  52 */     int minWorldY = world.method_31607();
/*     */     
/*  54 */     for (int x = minX; x <= maxX; x++) {
/*  55 */       for (int z = minZ; z <= maxZ; z++) {
/*  56 */         int currentY = Integer.MIN_VALUE;
/*  57 */         for (int searchY = minY - 1; searchY >= minWorldY; searchY--) {
/*  58 */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, searchY, z));
/*  59 */           if (!block.method_45474()) {
/*  60 */             currentY = searchY + 1;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*  65 */         if (currentY == Integer.MIN_VALUE) {
/*  66 */           for (int y = minY; y <= maxY; y++) {
/*  67 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  68 */             if (!block.method_26215()) {
/*  69 */               setOperation.set(x, y, z, class_2246.field_10124.method_9564());
/*  70 */               previousBlocksForUndo.set(x, y, z, block);
/*  71 */               movedCount++;
/*     */             } 
/*     */           } 
/*     */         } else {
/*  75 */           for (int y = minY; y <= maxY; y++) {
/*  76 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  77 */             if (!block.method_26215()) {
/*  78 */               if (currentY != y) {
/*  79 */                 setOperation.set(x, currentY, z, block);
/*  80 */                 previousBlocksForUndo.set(x, currentY, z, world.method_8320((class_2338)mutableBlockPos.method_10103(x, currentY, z)));
/*     */                 
/*  82 */                 setOperation.set(x, y, z, class_2246.field_10124.method_9564());
/*  83 */                 previousBlocksForUndo.set(x, y, z, block);
/*     */                 
/*  85 */                 movedCount++;
/*     */               } 
/*  87 */               currentY++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  94 */     String countString = NumberFormat.getInstance().format(movedCount);
/*  95 */     String historyDescription = AxiomI18n.get("axiom.history_description.moved", new Object[] { countString });
/*  96 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void gravity(SelectionBuffer.Set set) {
/* 100 */     class_638 world = (class_310.method_1551()).field_1687;
/* 101 */     if (world == null)
/*     */       return; 
/* 103 */     BlockBuffer setOperation = new BlockBuffer();
/* 104 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 106 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 108 */     IntWrapper movedCount = new IntWrapper();
/*     */     
/* 110 */     int minSection = world.method_32891();
/* 111 */     int maxSection = world.method_31597();
/* 112 */     int sectionCount = world.method_32890();
/* 113 */     int maxWorldY = world.method_31600();
/* 114 */     int minWorldY = world.method_31607();
/*     */     
/* 116 */     LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/*     */     
/* 118 */     PositionSet positionSet = set.selectionRegion.unsafeGetPositionSet();
/* 119 */     positionSet.forEachChunk((cx, cy, cz, blocks) -> {
/*     */           long chunkPos = class_1923.method_8331(cx, cz);
/*     */           
/*     */           if (visitedChunks.add(chunkPos)) {
/*     */             short[][] sections = new short[sectionCount][];
/*     */             
/*     */             for (int i = minSection; i <= maxSection; i++) {
/*     */               short[] section = positionSet.getChunk(cx, i, cz);
/*     */               
/*     */               sections[i - minSection] = section;
/*     */             } 
/*     */             
/*     */             for (int x = 0; x < 16; x++) {
/*     */               for (int z = 0; z < 16; z++) {
/*     */                 int minY;
/*     */                 
/*     */                 for (minY = minWorldY; minY <= maxWorldY; minY++) {
/*     */                   short[] section = sections[(minY >> 4) - minSection];
/*     */                   
/*     */                   if (section == null) {
/*     */                     minY |= 0xF;
/*     */                   } else {
/*     */                     int offset = (minY & 0xF) + z * 16;
/*     */                     
/*     */                     if ((section[offset] & 1 << x) != 0) {
/*     */                       break;
/*     */                     }
/*     */                   } 
/*     */                 } 
/*     */                 
/*     */                 int currentY = Integer.MIN_VALUE;
/*     */                 
/*     */                 for (int searchY = minY - 1; searchY >= minWorldY; searchY--) {
/*     */                   int wx = cx * 16 + x;
/*     */                   
/*     */                   int wz = cz * 16 + z;
/*     */                   class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(wx, searchY, wz));
/*     */                   if (!block.method_45474()) {
/*     */                     currentY = searchY + 1;
/*     */                     break;
/*     */                   } 
/*     */                 } 
/*     */                 if (currentY == Integer.MIN_VALUE) {
/*     */                   for (int y = minY; y < maxWorldY; y++) {
/*     */                     short[] section = sections[(y >> 4) - minSection];
/*     */                     if (section == null) {
/*     */                       y |= 0xF;
/*     */                     } else {
/*     */                       int offset = (y & 0xF) + z * 16;
/*     */                       if ((section[offset] & 1 << x) != 0) {
/*     */                         int wx = cx * 16 + x;
/*     */                         int wz = cz * 16 + z;
/*     */                         class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(wx, y, wz));
/*     */                         if (!block.method_26215()) {
/*     */                           setOperation.set(wx, y, wz, class_2246.field_10124.method_9564());
/*     */                           previousBlocksForUndo.set(wx, y, wz, block);
/*     */                           movedCount.value++;
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/*     */                   for (int y = minY; y < maxWorldY; y++) {
/*     */                     short[] section = sections[(y >> 4) - minSection];
/*     */                     if (section == null) {
/*     */                       y |= 0xF;
/*     */                     } else {
/*     */                       int offset = (y & 0xF) + z * 16;
/*     */                       if ((section[offset] & 1 << x) != 0) {
/*     */                         int wx = cx * 16 + x;
/*     */                         int wz = cz * 16 + z;
/*     */                         class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(wx, y, wz));
/*     */                         if (!block.method_26215()) {
/*     */                           if (currentY != y) {
/*     */                             setOperation.set(wx, currentY, wz, block);
/*     */                             previousBlocksForUndo.set(wx, currentY, wz, world.method_8320((class_2338)mutableBlockPos.method_10103(wx, currentY, wz)));
/*     */                             setOperation.set(wx, y, wz, class_2246.field_10124.method_9564());
/*     */                             previousBlocksForUndo.set(wx, y, wz, block);
/*     */                             movedCount.value++;
/*     */                           } 
/*     */                           currentY++;
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         });
/* 209 */     String countString = NumberFormat.getInstance().format(movedCount.value);
/* 210 */     String historyDescription = AxiomI18n.get("axiom.history_description.moved", new Object[] { countString });
/* 211 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.center(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\SimulateGravityOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */