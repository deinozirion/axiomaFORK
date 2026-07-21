/*    */ package com.moulberry.axiom.custom_blocks.update;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2754;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_4538;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public interface CustomBlockPlacementLogic
/*    */ {
/*    */   boolean hasRequiredProperties(Collection<class_2769<?>> paramCollection);
/*    */   
/*    */   default CustomBlockState customShapeUpdate(CustomBlockState blockState, class_4538 levelReader, class_2338 blockPos) {
/* 19 */     return blockState;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   default CustomBlockState getStateForPlacement(CustomBlockState blockState, class_1750 blockPlaceContext) {
/* 24 */     return blockState;
/*    */   }
/*    */   @Nullable
/*    */   static class_2754<class_2350> findFacingProperty(Collection<class_2769<?>> collection) {
/* 28 */     for (class_2769<?> property : collection) {
/* 29 */       if (property.method_11899().equals("facing")) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 35 */         if (property instanceof class_2754) { class_2754<?> enumProperty = (class_2754)property; if (enumProperty.method_11902() == class_2350.class)
/* 36 */             return (class_2754)enumProperty;  }
/*    */         
/* 38 */         return null;
/*    */       } 
/*    */     } 
/*    */     
/* 42 */     return null;
/*    */   }
/*    */   @Nullable
/*    */   static class_2754<class_2350.class_2351> findAxisProperty(Collection<class_2769<?>> collection) {
/* 46 */     for (class_2769<?> property : collection) {
/* 47 */       if (property.method_11899().equals("axis")) {
/* 48 */         if (property instanceof class_2754) { class_2754<?> enumProperty = (class_2754)property; if (enumProperty.method_11902() == class_2350.class_2351.class)
/* 49 */             return (class_2754)enumProperty;  }
/*    */         
/* 51 */         return null;
/*    */       } 
/*    */     } 
/*    */     
/* 55 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_block\\update\CustomBlockPlacementLogic.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */