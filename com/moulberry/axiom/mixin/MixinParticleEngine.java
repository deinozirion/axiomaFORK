/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_259;
/*    */ import net.minecraft.class_265;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_638;
/*    */ import net.minecraft.class_702;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_702.class})
/*    */ public class MixinParticleEngine {
/*    */   @Shadow
/*    */   protected class_638 field_3834;
/*    */   
/*    */   @Inject(method = {"crack"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void crack(class_2338 blockPos, class_2350 direction, CallbackInfo ci) {
/* 24 */     class_2680 blockState = this.field_3834.method_8320(blockPos);
/* 25 */     class_265 shape = blockState.method_26218((class_1922)this.field_3834, blockPos);
/* 26 */     if (shape == class_259.method_1073())
/* 27 */       ci.cancel(); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinParticleEngine.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */