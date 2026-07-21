/*    */ package com.moulberry.axiom.operations;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*    */ import com.moulberry.axiom.utils.BlockCondition;
/*    */ import com.moulberry.axiom.utils.BooleanWrapper;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_638;
/*    */ 
/*    */ public class MaskSelection {
/*    */   public static void mask(BlockCondition blockCondition) {
/* 16 */     if (Selection.getSelectionBuffer().isEmpty())
/*    */       return; 
/* 18 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 19 */     if (class_638 == null)
/*    */       return; 
/* 21 */     Selection.modify(region -> {
/*    */           ChunkedBooleanRegion chunkedBooleanRegion = new ChunkedBooleanRegion();
/*    */           class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*    */           BooleanWrapper allMatch = new BooleanWrapper(true);
/*    */           region.forEach(());
/*    */           if (allMatch.value) {
/*    */             chunkedBooleanRegion.close();
/*    */             return region;
/*    */           } 
/*    */           return chunkedBooleanRegion;
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\MaskSelection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */