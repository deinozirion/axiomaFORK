/*     */ package com.moulberry.axiom.operations;
/*     */ 
/*     */ import com.moulberry.axiom.block_maps.FamilyMap;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class TypeReplaceOperation
/*     */ {
/*     */   public static void replace(FamilyMap.AxiomBlockFamily from, FamilyMap.AxiomBlockFamily to) {
/*  25 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  26 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  27 */       replaceAABB(aabb, from, to); }
/*  28 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  29 */       replaceSet(set, from, to); }
/*     */   
/*     */   }
/*     */   
/*     */   private static <T extends Comparable<T>> class_2680 copyProperty(class_2680 blockState, class_2680 blockState2, class_2769<T> property) {
/*  34 */     return (class_2680)blockState2.method_11657(property, blockState.method_11654(property));
/*     */   }
/*     */   
/*     */   private static void replaceAABB(SelectionBuffer.AABB aabb, FamilyMap.AxiomBlockFamily from, FamilyMap.AxiomBlockFamily to) {
/*  38 */     class_638 world = (class_310.method_1551()).field_1687;
/*  39 */     if (world == null)
/*     */       return; 
/*  41 */     BlockBuffer setOperation = new BlockBuffer();
/*  42 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/*  44 */     int changeCount = 0;
/*     */     
/*  46 */     int minX = aabb.min().method_10263();
/*  47 */     int minY = aabb.min().method_10264();
/*  48 */     int minZ = aabb.min().method_10260();
/*  49 */     int maxX = aabb.max().method_10263();
/*  50 */     int maxY = aabb.max().method_10264();
/*  51 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  53 */     minY = Math.max(world.method_31607(), minY);
/*  54 */     maxY = Math.min(world.method_31600(), maxY);
/*     */     
/*  56 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  58 */     for (int x = minX; x <= maxX; x++) {
/*  59 */       for (int y = minY; y <= maxY; y++) {
/*  60 */         for (int z = minZ; z <= maxZ; z++) {
/*  61 */           class_2680 blockState = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  62 */           if (blockState.method_26204() != class_2246.field_10243)
/*     */           {
/*  64 */             if (blockState.method_26204() == from.getBaseBlock()) {
/*  65 */               setOperation.set(x, y, z, to.getBaseBlock().method_9564());
/*  66 */               previousBlocksForUndo.set(x, y, z, blockState);
/*  67 */               changeCount++;
/*  68 */             } else if (FamilyMap.getFamilyFor(blockState.method_26204()) == from) {
/*  69 */               FamilyMap.AxiomBlockVariant variant = FamilyMap.getVariantFor(blockState.method_26204());
/*     */               
/*  71 */               class_2680 toState = null;
/*  72 */               class_2248 toBlock = to.getVariant(variant);
/*  73 */               if (toBlock == null) {
/*  74 */                 Map<FamilyMap.AxiomBlockVariant, FamilyMap.VariantConverter> converters = FamilyMap.getVariantConverters(variant);
/*  75 */                 if (converters != null) {
/*  76 */                   for (Map.Entry<FamilyMap.AxiomBlockVariant, FamilyMap.VariantConverter> entry : converters.entrySet()) {
/*  77 */                     toBlock = to.getVariant(entry.getKey());
/*  78 */                     if (toBlock != null) {
/*  79 */                       toState = toBlock.method_9564();
/*  80 */                       for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/*  81 */                         if (!toState.method_28498(property))
/*  82 */                           continue;  toState = copyProperty(blockState, toState, property);
/*     */                       } 
/*  84 */                       toState = ((FamilyMap.VariantConverter)entry.getValue()).convert(blockState, toState, mutableBlockPos.method_10062(), (class_1922)world);
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 }
/*     */               } else {
/*  90 */                 toState = toBlock.method_9564();
/*  91 */                 for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/*  92 */                   if (!toState.method_28498(property))
/*  93 */                     continue;  toState = copyProperty(blockState, toState, property);
/*     */                 } 
/*     */               } 
/*     */               
/*  97 */               if (toState != null) {
/*     */ 
/*     */ 
/*     */                 
/* 101 */                 setOperation.set(x, y, z, toState);
/* 102 */                 previousBlocksForUndo.set(x, y, z, blockState);
/* 103 */                 changeCount++;
/*     */               } 
/*     */             }  } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 109 */     if (changeCount == 0)
/*     */       return; 
/* 111 */     String countString = NumberFormat.getInstance().format(changeCount);
/* 112 */     String blockName = AxiomI18n.get(to.getBaseBlock().method_63499());
/* 113 */     String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/* 114 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, aabb.center(), historyDescription, 0));
/*     */   }
/*     */   
/*     */   private static void replaceSet(SelectionBuffer.Set set, FamilyMap.AxiomBlockFamily from, FamilyMap.AxiomBlockFamily to) {
/* 118 */     class_638 world = (class_310.method_1551()).field_1687;
/* 119 */     if (world == null)
/*     */       return; 
/* 121 */     BlockBuffer setOperation = new BlockBuffer();
/* 122 */     BlockBuffer previousBlocksForUndo = new BlockBuffer();
/*     */     
/* 124 */     IntWrapper changeCount = new IntWrapper();
/*     */     
/* 126 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 128 */     set.selectionRegion.forEach((x, y, z) -> {
/*     */           class_2680 blockState = world.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           if (blockState.method_26204() == class_2246.field_10243) {
/*     */             return;
/*     */           }
/*     */           if (blockState.method_26204() == from.getBaseBlock()) {
/*     */             setOperation.set(x, y, z, to.getBaseBlock().method_9564());
/*     */             previousBlocksForUndo.set(x, y, z, blockState);
/*     */             changeCount.value++;
/*     */           } else if (FamilyMap.getFamilyFor(blockState.method_26204()) == from) {
/*     */             FamilyMap.AxiomBlockVariant variant = FamilyMap.getVariantFor(blockState.method_26204());
/*     */             class_2680 toState = null;
/*     */             class_2248 toBlock = to.getVariant(variant);
/*     */             if (toBlock == null) {
/*     */               Map<FamilyMap.AxiomBlockVariant, FamilyMap.VariantConverter> converters = FamilyMap.getVariantConverters(variant);
/*     */               if (converters != null)
/*     */                 for (Map.Entry<FamilyMap.AxiomBlockVariant, FamilyMap.VariantConverter> entry : converters.entrySet()) {
/*     */                   toBlock = to.getVariant(entry.getKey());
/*     */                   if (toBlock != null) {
/*     */                     toState = toBlock.method_9564();
/*     */                     for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/*     */                       if (!toState.method_28498(property)) {
/*     */                         continue;
/*     */                       }
/*     */                       toState = copyProperty(blockState, toState, property);
/*     */                     } 
/*     */                     toState = ((FamilyMap.VariantConverter)entry.getValue()).convert(blockState, toState, mutableBlockPos.method_10062(), (class_1922)world);
/*     */                     break;
/*     */                   } 
/*     */                 }  
/*     */             } else {
/*     */               toState = toBlock.method_9564();
/*     */               for (class_2769<?> property : (Iterable<class_2769<?>>)blockState.method_28501()) {
/*     */                 if (!toState.method_28498(property))
/*     */                   continue; 
/*     */                 toState = copyProperty(blockState, toState, property);
/*     */               } 
/*     */             } 
/*     */             setOperation.set(x, y, z, toState);
/*     */             previousBlocksForUndo.set(x, y, z, blockState);
/*     */             changeCount.value++;
/*     */           } 
/*     */         });
/* 171 */     if (changeCount.value == 0)
/*     */       return; 
/* 173 */     String countString = NumberFormat.getInstance().format(changeCount.value);
/* 174 */     String blockName = AxiomI18n.get(to.getBaseBlock().method_63499());
/* 175 */     String historyDescription = AxiomI18n.get("axiom.history_description.set_n_blocks_to", new Object[] { countString, blockName });
/* 176 */     Dispatcher.push(new HistoryEntry(setOperation, previousBlocksForUndo, set.selectionRegion.getCenter(), historyDescription, 0));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\TypeReplaceOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */