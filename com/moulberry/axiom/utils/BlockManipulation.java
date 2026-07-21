/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.google.common.collect.Iterables;
/*    */ import com.moulberry.axiom.block_maps.FamilyMap;
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import com.moulberry.axiom.mask.MaskContext;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*    */ import java.util.List;
/*    */ import java.util.Random;
/*    */ import java.util.Set;
/*    */ import java.util.concurrent.ThreadLocalRandom;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_310;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BlockManipulation
/*    */ {
/*    */   public static CustomBlockState applyRandomProperties(CustomBlockState blockState, @Nullable Set<class_2769<?>> randomizedProperties) {
/* 22 */     if (randomizedProperties != null && !randomizedProperties.isEmpty()) {
/* 23 */       Random random = ThreadLocalRandom.current();
/* 24 */       for (class_2769<?> randomizedProperty : randomizedProperties) {
/* 25 */         if (blockState.axiomHasProperty(randomizedProperty)) {
/* 26 */           List<? extends Comparable<?>> possibleValues = randomizedProperty.method_11898();
/* 27 */           Comparable<?> value = (Comparable)Iterables.get(possibleValues, random.nextInt(possibleValues.size()));
/* 28 */           blockState = blockState.setPropertyUnsafe(randomizedProperty, value);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 33 */     return blockState;
/*    */   }
/*    */ 
/*    */   
/*    */   public static void setWithCopyPropertiesAndTypeReplace(ChunkedBlockRegion chunkedBlockRegion, int x, int y, int z, CustomBlockState blockState, boolean typeReplace, boolean copyProperties, @Nullable Set<class_2769<?>> randomizedProperties, MaskContext maskContext, class_2338.class_2339 mutableBlockPos) {
/* 38 */     FamilyMap.AxiomBlockFamily typeReplaceFamily = typeReplace ? FamilyMap.getFamilyForBase(blockState.getVanillaState().method_26204()) : null;
/* 39 */     if (typeReplaceFamily != null) {
/* 40 */       class_2680 existing = maskContext.getBlockState(x, y, z);
/* 41 */       class_2680 to = FamilyMap.typeReplace(existing, typeReplaceFamily, (class_2338)mutableBlockPos.method_10103(x, y, z), (class_1937)(class_310.method_1551()).field_1687);
/* 42 */       if (to != null) {
/* 43 */         chunkedBlockRegion.addBlock(x, y, z, to);
/*    */         
/*    */         return;
/*    */       } 
/*    */     } 
/* 48 */     blockState = applyRandomProperties(blockState, randomizedProperties);
/*    */     
/* 50 */     if (copyProperties) {
/* 51 */       class_2680 existing = maskContext.getBlockState(x, y, z);
/*    */       
/* 53 */       for (class_2769<?> property : (Iterable<class_2769<?>>)existing.method_28501()) {
/* 54 */         if (!blockState.axiomHasProperty(property))
/* 55 */           continue;  blockState = blockState.setPropertyUnsafe(property, existing.method_11654(property));
/*    */       } 
/*    */     } 
/*    */     
/* 59 */     chunkedBlockRegion.addBlock(x, y, z, blockState.getVanillaState());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\BlockManipulation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */