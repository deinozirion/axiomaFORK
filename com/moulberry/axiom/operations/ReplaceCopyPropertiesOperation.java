/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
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
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ 
/*     */ public class ReplaceCopyPropertiesOperation
/*     */ {
/*     */   public static void replace(BlockCondition from, CustomBlockState to) {
/*  24 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  25 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  26 */       replaceAABB(aabb, from, to); }
/*  27 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  28 */       replaceSet(set, from, to); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void replaceAABB(SelectionBuffer.AABB aabb, BlockCondition from, CustomBlockState to) {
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
/*  51 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  53 */     for (int x = minX; x <= maxX; x++) {
/*  54 */       for (int y = minY; y <= maxY; y++) {
/*  55 */         for (int z = minZ; z <= maxZ; z++) {
/*  56 */           class_2680 blockState = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  57 */           if (from.matches(blockState) && blockState.method_26204() != class_2246.field_10243) {
/*  58 */             CustomBlockState newState = to;
/*     */             
/*  60 */             for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/*  61 */               if (!newState.axiomHasProperty(property))
/*  62 */                 continue;  newState = newState.setPropertyUnsafe(property, blockState.method_11654(property));
/*     */             } 
/*     */             
/*  65 */             setOperation.set(x, y, z, newState.getVanillaState());
/*  66 */             previousBlocksForUndo.set(x, y, z, blockState);
/*  67 */             changeCount++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  73 */     if (changeCount == 0)
/*     */       return; 
/*  75 */     String countString = NumberFormat.getInstance().format(changeCount);
/*  76 */     String blockName = AxiomI18n.get(to.getCustomBlock().axiom$translationKey());
/*  77 */     String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/*  78 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void replaceSet(SelectionBuffer.Set set, BlockCondition from, CustomBlockState to) {
/*  82 */     class_638 world = (class_310.method_1551()).field_1687;
/*  83 */     if (world == null)
/*     */       return; 
/*  85 */     BlockBuffer setOperation = new BlockBuffer();
/*  86 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  88 */     IntWrapper changeCount = new IntWrapper();
/*     */     
/*  90 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  92 */     set.selectionRegion.forEach((x, y, z) -> {
/*     */           class_2680 blockState = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           
/*     */           if (from.matches(blockState) && blockState.method_26204() != class_2246.field_10243) {
/*     */             CustomBlockState newState = to;
/*     */             for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/*     */               if (!newState.axiomHasProperty(property)) {
/*     */                 continue;
/*     */               }
/*     */               newState = newState.setPropertyUnsafe(property, blockState.method_11654(property));
/*     */             } 
/*     */             setOperation.set(x, y, z, newState.getVanillaState());
/*     */             previousBlocksForUndo.set(x, y, z, blockState);
/*     */             changeCount.value++;
/*     */           } 
/*     */         });
/* 108 */     if (changeCount.value == 0)
/*     */       return; 
/* 110 */     String countString = NumberFormat.getInstance().format(changeCount.value);
/* 111 */     String blockName = AxiomI18n.get(to.getCustomBlock().axiom$translationKey());
/* 112 */     String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/* 113 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.selectionRegion.getCenter(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\ReplaceCopyPropertiesOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */