/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import net.minecraft.class_2940;
/*    */ import net.minecraft.class_8113;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.gen.Accessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_8113.class})
/*    */ public interface DisplayAccessor
/*    */ {
/*    */   @Accessor("DATA_TRANSFORMATION_INTERPOLATION_DURATION_ID")
/*    */   static class_2940<Integer> getDataTransformationInterpolationDurationId() {
/* 15 */     throw new AssertionError();
/*    */   }
/*    */   
/*    */   @Accessor("DATA_POS_ROT_INTERPOLATION_DURATION_ID")
/*    */   static class_2940<Integer> getDataPosRotInterpolationId() {
/* 20 */     throw new AssertionError();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\DisplayAccessor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */