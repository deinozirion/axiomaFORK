/*    */ package com.moulberry.axiom.mixin.special_place;
/*    */ 
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_5808;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Redirect;
/*    */ 
/*    */ @Mixin({class_5808.class})
/*    */ public class MixinSmallDripleafBlock
/*    */ {
/*    */   @Redirect(method = {"setPlacedBy"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;isClientSide()Z"))
/*    */   public boolean setPlacedByIsClientSide(class_1937 instance) {
/* 14 */     return false;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinSmallDripleafBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */