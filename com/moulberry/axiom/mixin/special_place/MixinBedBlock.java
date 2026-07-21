/*    */ package com.moulberry.axiom.mixin.special_place;
/*    */ 
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2244;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Redirect;
/*    */ 
/*    */ 
/*    */ @Mixin({class_2244.class})
/*    */ public class MixinBedBlock
/*    */ {
/*    */   @Redirect(method = {"setPlacedBy"}, at = @At(value = "FIELD", target = "Lnet/minecraft/world/level/Level;isClientSide:Z", opcode = 180))
/*    */   public boolean setPlacedByIsClientSide(class_1937 instance) {
/* 15 */     return false;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinBedBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */