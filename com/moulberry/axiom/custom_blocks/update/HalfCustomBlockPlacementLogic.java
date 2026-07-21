/*    */ package com.moulberry.axiom.custom_blocks.update;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2741;
/*    */ import net.minecraft.class_2760;
/*    */ import net.minecraft.class_2769;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class HalfCustomBlockPlacementLogic
/*    */   implements CustomBlockPlacementLogic
/*    */ {
/*    */   public boolean hasRequiredProperties(Collection<class_2769<?>> properties) {
/* 18 */     return properties.contains(class_2741.field_12518);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public CustomBlockState getStateForPlacement(CustomBlockState blockState, class_1750 blockPlaceContext) {
/* 23 */     class_2350 direction = blockPlaceContext.method_8038();
/* 24 */     class_2338 blockPos = blockPlaceContext.method_8037();
/*    */     
/* 26 */     if (direction == class_2350.field_11033)
/* 27 */       return blockState.setPropertyUnsafe((class_2769)class_2741.field_12518, (Comparable)class_2760.field_12619); 
/* 28 */     if (direction == class_2350.field_11036) {
/* 29 */       return blockState.setPropertyUnsafe((class_2769)class_2741.field_12518, (Comparable)class_2760.field_12617);
/*    */     }
/* 31 */     return blockState.setPropertyUnsafe((class_2769)class_2741.field_12518, ((blockPlaceContext.method_17698()).field_1351 - blockPos.method_10264() > 0.5D) ? (Comparable)class_2760.field_12619 : (Comparable)class_2760.field_12617);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_block\\update\HalfCustomBlockPlacementLogic.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */