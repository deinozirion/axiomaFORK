/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.BlockCondition;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import java.text.NumberFormat;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ReplaceOperation
/*     */ {
/*     */   public static void replace(BlockCondition blockCondition, class_2680 to) {
/*  27 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  28 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  29 */       replaceAABB(aabb, blockCondition, to); }
/*  30 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  31 */       replaceSet(set, blockCondition, to); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void replaceAABB(SelectionBuffer.AABB aabb, BlockCondition blockCondition, class_2680 to) {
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
/*  59 */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  60 */           if (blockCondition.matches(block) && block.method_26204() != class_2246.field_10243) {
/*  61 */             setOperation.set(x, y, z, to);
/*  62 */             previousBlocksForUndo.set(x, y, z, block);
/*  63 */             changeCount++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  69 */     if (changeCount == 0)
/*     */       return; 
/*  71 */     String countString = NumberFormat.getInstance().format(changeCount);
/*  72 */     String blockName = AxiomI18n.get(to.method_26204().method_63499());
/*  73 */     String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/*  74 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void replaceSet(SelectionBuffer.Set set, BlockCondition blockCondition, class_2680 to) {
/*  78 */     class_638 world = (class_310.method_1551()).field_1687;
/*  79 */     if (world == null)
/*     */       return; 
/*  81 */     BlockBuffer setOperation = new BlockBuffer();
/*  82 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  84 */     IntWrapper changeCount = new IntWrapper();
/*     */     
/*  86 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  88 */     set.selectionRegion.forEach((x, y, z) -> {
/*     */           class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           
/*     */           if (blockCondition.matches(block) && block.method_26204() != class_2246.field_10243) {
/*     */             setOperation.set(x, y, z, to);
/*     */             previousBlocksForUndo.set(x, y, z, block);
/*     */             changeCount.value++;
/*     */           } 
/*     */         });
/*  97 */     if (changeCount.value == 0)
/*     */       return; 
/*  99 */     String countString = NumberFormat.getInstance().format(changeCount.value);
/* 100 */     String blockName = AxiomI18n.get(to.method_26204().method_63499());
/* 101 */     String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/* 102 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.selectionRegion.getCenter(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\ReplaceOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */