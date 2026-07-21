/*    */ package com.moulberry.axiom.custom_blocks.update;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2754;
/*    */ import net.minecraft.class_2769;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FacingClickedOppositeCustomBlockPlacementLogic
/*    */   implements CustomBlockPlacementLogic
/*    */ {
/*    */   public boolean hasRequiredProperties(Collection<class_2769<?>> properties) {
/* 18 */     return (CustomBlockPlacementLogic.findFacingProperty(properties) != null || CustomBlockPlacementLogic.findAxisProperty(properties) != null);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public CustomBlockState getStateForPlacement(CustomBlockState blockState, class_1750 blockPlaceContext) {
/* 23 */     class_2754<class_2350> facingProperty = CustomBlockPlacementLogic.findFacingProperty(blockState.getProperties());
/* 24 */     if (facingProperty != null) {
/* 25 */       class_2350 clicked = blockPlaceContext.method_8038();
/* 26 */       if (facingProperty.method_11898().contains(clicked.method_10153())) {
/* 27 */         return blockState.setPropertyUnsafe((class_2769)facingProperty, (Comparable)clicked.method_10153());
/*    */       }
/*    */       
/* 30 */       for (class_2350 nearest : class_2350.method_10159((class_1297)blockPlaceContext.method_8036())) {
/* 31 */         if (facingProperty.method_11898().contains(nearest)) {
/* 32 */           return blockState.setPropertyUnsafe((class_2769)facingProperty, (Comparable)nearest);
/*    */         }
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 38 */     class_2754<class_2350.class_2351> axisProperty = CustomBlockPlacementLogic.findAxisProperty(blockState.getProperties());
/* 39 */     if (axisProperty != null) {
/* 40 */       class_2350 clicked = blockPlaceContext.method_8038();
/* 41 */       if (axisProperty.method_11898().contains(clicked.method_10166())) {
/* 42 */         return blockState.setPropertyUnsafe((class_2769)axisProperty, (Comparable)clicked.method_10166());
/*    */       }
/* 44 */       for (class_2350 nearest : class_2350.method_10159((class_1297)blockPlaceContext.method_8036())) {
/* 45 */         if (axisProperty.method_11898().contains(nearest.method_10166())) {
/* 46 */           return blockState.setPropertyUnsafe((class_2769)axisProperty, (Comparable)nearest.method_10166());
/*    */         }
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 52 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_block\\update\FacingClickedOppositeCustomBlockPlacementLogic.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */