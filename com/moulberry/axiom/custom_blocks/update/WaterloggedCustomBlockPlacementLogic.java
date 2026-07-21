/*    */ package com.moulberry.axiom.custom_blocks.update;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_2741;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_3610;
/*    */ import net.minecraft.class_3612;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class WaterloggedCustomBlockPlacementLogic
/*    */   implements CustomBlockPlacementLogic
/*    */ {
/*    */   public boolean hasRequiredProperties(Collection<class_2769<?>> properties) {
/* 17 */     return properties.contains(class_2741.field_12508);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public CustomBlockState getStateForPlacement(CustomBlockState blockState, class_1750 blockPlaceContext) {
/* 22 */     class_3610 fluidState = blockPlaceContext.method_8045().method_8316(blockPlaceContext.method_8037());
/* 23 */     return blockState.setPropertyUnsafe((class_2769)class_2741.field_12508, Boolean.valueOf((fluidState.method_15772() == class_3612.field_15910)));
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\custom_block\\update\WaterloggedCustomBlockPlacementLogic.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */