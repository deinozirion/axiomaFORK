/*    */ package com.moulberry.axiom.mixin.special_place;
/*    */ 
/*    */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2341;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_4538;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Redirect;
/*    */ 
/*    */ @Mixin({class_2341.class})
/*    */ public class MixinFaceAttachedHorizontalDirectionalBlock {
/*    */   @Redirect(method = {"getStateForPlacement"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;canSurvive(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z"))
/*    */   public boolean getStateForPlacementCanSurvive(class_2680 instance, class_4538 levelReader, class_2338 blockPos) {
/* 17 */     boolean canSurvive = instance.method_26184(levelReader, blockPos);
/* 18 */     if (!canSurvive && SpecialPlace.isForcePlacing((class_1922)levelReader)) {
/* 19 */       return true;
/*    */     }
/* 21 */     return canSurvive;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinFaceAttachedHorizontalDirectionalBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */