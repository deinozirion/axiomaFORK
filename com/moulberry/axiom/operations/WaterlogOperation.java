/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import java.text.NumberFormat;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4076;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class WaterlogOperation
/*     */ {
/*  24 */   private static final class_2680 WATER = class_2246.field_10382.method_9564();
/*     */   
/*     */   public static void waterlog() {
/*  27 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  28 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  29 */       waterlogAABB(aabb); }
/*  30 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  31 */       waterlogSet(set); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void waterlogAABB(SelectionBuffer.AABB aabb) {
/*  36 */     class_638 world = (class_310.method_1551()).field_1687;
/*  37 */     if (world == null)
/*     */       return; 
/*  39 */     BlockBuffer setOperation = new BlockBuffer();
/*  40 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  42 */     int changeCount = 0;
/*     */     
/*  44 */     int minX = aabb.min().method_10263();
/*  45 */     int minY = aabb.min().method_10264();
/*  46 */     int minZ = aabb.min().method_10260();
/*  47 */     int maxX = aabb.max().method_10263();
/*  48 */     int maxY = aabb.max().method_10264();
/*  49 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  51 */     minY = Math.max(world.method_31607(), minY);
/*  52 */     maxY = Math.min(world.method_31600(), maxY);
/*     */     
/*  54 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  56 */     for (int x = minX; x <= maxX; x++) {
/*  57 */       for (int y = minY; y <= maxY; y++) {
/*  58 */         for (int z = minZ; z <= maxZ; z++) {
/*  59 */           mutableBlockPos.method_10103(x, y, z);
/*     */           
/*  61 */           if (!world.method_31606((class_2338)mutableBlockPos)) {
/*     */ 
/*     */             
/*  64 */             class_2818 levelChunk = (class_2818)world.method_8402(class_4076.method_18675(x), class_4076.method_18675(z), class_2806.field_12803, false);
/*     */             
/*  66 */             if (levelChunk != null) {
/*     */ 
/*     */ 
/*     */               
/*  70 */               class_2680 block = levelChunk.method_8320((class_2338)mutableBlockPos);
/*  71 */               if (block.method_26204() != class_2246.field_10243)
/*     */               {
/*  73 */                 if (block.method_26215() || (block.method_26204() instanceof net.minecraft.class_2404 && block.method_45474())) {
/*  74 */                   setOperation.set(x, y, z, WATER);
/*  75 */                   previousBlocksForUndo.set(x, y, z, block);
/*  76 */                   changeCount++;
/*  77 */                 } else if (block.method_28498((class_2769)class_2741.field_12508)) {
/*  78 */                   setOperation.set(x, y, z, (class_2680)block.method_11657((class_2769)class_2741.field_12508, Boolean.valueOf(true)));
/*  79 */                   previousBlocksForUndo.set(x, y, z, block);
/*  80 */                   changeCount++;
/*     */                 }  } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*  86 */     }  String countString = NumberFormat.getInstance().format(changeCount);
/*  87 */     String historyDescription = AxiomI18n.get("axiom.history_description.waterlogged_n", new Object[] { countString });
/*  88 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void waterlogSet(SelectionBuffer.Set set) {
/*  92 */     class_638 world = (class_310.method_1551()).field_1687;
/*  93 */     if (world == null)
/*     */       return; 
/*  95 */     BlockBuffer setOperation = new BlockBuffer();
/*  96 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  98 */     IntWrapper changeCount = new IntWrapper();
/*     */     
/* 100 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 102 */     set.selectionRegion.forEach((x, y, z) -> {
/*     */           mutableBlockPos.method_10103(x, y, z);
/*     */           
/*     */           if (world.method_31606((class_2338)mutableBlockPos)) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2818 levelChunk = (class_2818)world.method_8402(class_4076.method_18675(x), class_4076.method_18675(z), class_2806.field_12803, false);
/*     */           
/*     */           if (levelChunk == null) {
/*     */             return;
/*     */           }
/*     */           class_2680 block = levelChunk.method_8320((class_2338)mutableBlockPos);
/*     */           if (block.method_26204() == class_2246.field_10243) {
/*     */             return;
/*     */           }
/*     */           if (block.method_26215() || (block.method_26204() instanceof net.minecraft.class_2404 && block.method_45474())) {
/*     */             setOperation.set(x, y, z, WATER);
/*     */             previousBlocksForUndo.set(x, y, z, block);
/*     */             changeCount.value++;
/*     */           } else if (block.method_28498((class_2769)class_2741.field_12508)) {
/*     */             setOperation.set(x, y, z, (class_2680)block.method_11657((class_2769)class_2741.field_12508, Boolean.valueOf(true)));
/*     */             previousBlocksForUndo.set(x, y, z, block);
/*     */             changeCount.value++;
/*     */           } 
/*     */         });
/* 128 */     String countString = NumberFormat.getInstance().format(changeCount.value);
/* 129 */     String historyDescription = AxiomI18n.get("axiom.history_description.waterlogged_n", new Object[] { countString });
/* 130 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.selectionRegion.getCenter(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\WaterlogOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */