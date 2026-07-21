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
/*     */ public class DrainOperation {
/*  23 */   private static final class_2680 AIR = class_2246.field_10124.method_9564();
/*     */   
/*     */   public static void drain() {
/*  26 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  27 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  28 */       drainAABB(aabb); }
/*  29 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  30 */       drainSet(set); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void drainAABB(SelectionBuffer.AABB aabb) {
/*  35 */     class_638 world = (class_310.method_1551()).field_1687;
/*  36 */     if (world == null)
/*     */       return; 
/*  38 */     BlockBuffer setOperation = new BlockBuffer();
/*  39 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  41 */     int changeCount = 0;
/*     */     
/*  43 */     int minX = aabb.min().method_10263();
/*  44 */     int minY = aabb.min().method_10264();
/*  45 */     int minZ = aabb.min().method_10260();
/*  46 */     int maxX = aabb.max().method_10263();
/*  47 */     int maxY = aabb.max().method_10264();
/*  48 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  50 */     minY = Math.max(world.method_31607(), minY);
/*  51 */     maxY = Math.min(world.method_31600(), maxY);
/*     */     
/*  53 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  55 */     for (int x = minX; x <= maxX; x++) {
/*  56 */       for (int y = minY; y <= maxY; y++) {
/*  57 */         for (int z = minZ; z <= maxZ; z++) {
/*  58 */           mutableBlockPos.method_10103(x, y, z);
/*     */           
/*  60 */           if (!world.method_31606((class_2338)mutableBlockPos)) {
/*     */ 
/*     */             
/*  63 */             class_2818 levelChunk = (class_2818)world.method_8402(class_4076.method_18675(x), class_4076.method_18675(z), class_2806.field_12803, false);
/*     */             
/*  65 */             if (levelChunk != null) {
/*     */ 
/*     */ 
/*     */               
/*  69 */               class_2680 block = levelChunk.method_8320((class_2338)mutableBlockPos);
/*  70 */               if (block.method_26204() != class_2246.field_10243)
/*     */               {
/*  72 */                 if (!block.method_26227().method_15769()) {
/*  73 */                   if (block.method_28498((class_2769)class_2741.field_12508)) {
/*  74 */                     setOperation.set(x, y, z, (class_2680)block.method_11657((class_2769)class_2741.field_12508, Boolean.valueOf(false)));
/*     */                   } else {
/*  76 */                     setOperation.set(x, y, z, AIR);
/*     */                   } 
/*     */                   
/*  79 */                   previousBlocksForUndo.set(x, y, z, block);
/*  80 */                   changeCount++;
/*     */                 }  } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*  86 */     }  String countString = NumberFormat.getInstance().format(changeCount);
/*  87 */     String historyDescription = AxiomI18n.get("axiom.history_description.drained_n", new Object[] { countString });
/*  88 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void drainSet(SelectionBuffer.Set set) {
/*  92 */     class_638 world = (class_310.method_1551()).field_1687;
/*  93 */     if (world == null)
/*     */       return; 
/*  95 */     BlockBuffer setOperation = new BlockBuffer();
/*  96 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  98 */     IntWrapper intWrapper = new IntWrapper();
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
/*     */           
/*     */           class_2680 block = levelChunk.method_8320((class_2338)mutableBlockPos);
/*     */           if (block.method_26204() == class_2246.field_10243) {
/*     */             return;
/*     */           }
/*     */           if (!block.method_26227().method_15769()) {
/*     */             if (block.method_28498((class_2769)class_2741.field_12508)) {
/*     */               setOperation.set(x, y, z, (class_2680)block.method_11657((class_2769)class_2741.field_12508, Boolean.valueOf(false)));
/*     */             } else {
/*     */               setOperation.set(x, y, z, AIR);
/*     */             } 
/*     */             previousBlocksForUndo.set(x, y, z, block);
/*     */             intWrapper.value++;
/*     */           } 
/*     */         });
/* 129 */     String countString = NumberFormat.getInstance().format(intWrapper.value);
/* 130 */     String historyDescription = AxiomI18n.get("axiom.history_description.drained_n", new Object[] { countString });
/* 131 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.selectionRegion.getCenter(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\DrainOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */