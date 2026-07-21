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
/*     */ import net.minecraft.class_10225;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4538;
/*     */ import net.minecraft.class_5819;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class UpdateBlocksOperation {
/*     */   public static void updateBlocks() {
/*  24 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  25 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  26 */       updateBlocksAABB(aabb); }
/*  27 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  28 */       updateBlocksSet(set); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void updateBlocksAABB(SelectionBuffer.AABB aabb) {
/*  33 */     class_638 world = (class_310.method_1551()).field_1687;
/*  34 */     if (world == null)
/*     */       return; 
/*  36 */     BlockBuffer setOperation = new BlockBuffer();
/*  37 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  39 */     int changeCount = 0;
/*     */     
/*  41 */     int minX = aabb.min().method_10263();
/*  42 */     int minY = aabb.min().method_10264();
/*  43 */     int minZ = aabb.min().method_10260();
/*  44 */     int maxX = aabb.max().method_10263();
/*  45 */     int maxY = aabb.max().method_10264();
/*  46 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  48 */     minY = Math.max(world.method_31607(), minY);
/*  49 */     maxY = Math.min(world.method_31600(), maxY);
/*     */     
/*  51 */     class_2350[] directions = class_2350.values();
/*  52 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  53 */     class_2338.class_2339 mutableBlockPos2 = new class_2338.class_2339();
/*     */     
/*  55 */     class_5819 randomSource = class_5819.method_43047();
/*  56 */     for (int x = minX; x <= maxX; x++) {
/*  57 */       for (int y = minY; y <= maxY; y++) {
/*  58 */         for (int z = minZ; z <= maxZ; z++) {
/*  59 */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  60 */           if (block.method_26204() != class_2246.field_10243) {
/*     */             
/*  62 */             class_2680 originalBlock = block;
/*     */             
/*  64 */             for (class_2350 direction : directions) {
/*  65 */               mutableBlockPos2.method_25505((class_2382)mutableBlockPos, direction);
/*     */               
/*  67 */               block = block.method_26191((class_4538)world, (class_10225)world, (class_2338)mutableBlockPos, direction, (class_2338)mutableBlockPos2, world.method_8320((class_2338)mutableBlockPos2), randomSource);
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  73 */             if (originalBlock != block) {
/*  74 */               setOperation.set(x, y, z, block);
/*  75 */               previousBlocksForUndo.set(x, y, z, originalBlock);
/*  76 */               changeCount++;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*  82 */     String countString = NumberFormat.getInstance().format(changeCount);
/*  83 */     String historyDescription = AxiomI18n.get("axiom.history_description.updated", new Object[] { countString });
/*  84 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void updateBlocksSet(SelectionBuffer.Set set) {
/*  88 */     class_638 world = (class_310.method_1551()).field_1687;
/*  89 */     if (world == null)
/*     */       return; 
/*  91 */     BlockBuffer setOperation = new BlockBuffer();
/*  92 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  94 */     IntWrapper intWrapper = new IntWrapper();
/*     */     
/*  96 */     class_2350[] directions = class_2350.values();
/*  97 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  98 */     class_2338.class_2339 mutableBlockPos2 = new class_2338.class_2339();
/*     */     
/* 100 */     class_5819 randomSource = class_5819.method_43047();
/* 101 */     set.selectionRegion.forEach((x, y, z) -> {
/*     */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           
/*     */           if (block.method_26204() == class_2246.field_10243) {
/*     */             return;
/*     */           }
/*     */           
/*     */           class_2680 originalBlock = block;
/*     */           
/*     */           for (class_2350 direction : directions) {
/*     */             mutableBlockPos2.method_25505((class_2382)mutableBlockPos, direction);
/*     */             
/*     */             block = block.method_26191((class_4538)world, (class_10225)world, (class_2338)mutableBlockPos, direction, (class_2338)mutableBlockPos2, world.method_8320((class_2338)mutableBlockPos2), randomSource);
/*     */           } 
/*     */           
/*     */           if (originalBlock != block) {
/*     */             setOperation.set(x, y, z, block);
/*     */             
/*     */             previousBlocksForUndo.set(x, y, z, originalBlock);
/*     */             intWrapper.value++;
/*     */           } 
/*     */         });
/* 123 */     String countString = NumberFormat.getInstance().format(intWrapper.value);
/* 124 */     String historyDescription = AxiomI18n.get("axiom.history_description.updated", new Object[] { countString });
/* 125 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.selectionRegion.getCenter(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\UpdateBlocksOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */