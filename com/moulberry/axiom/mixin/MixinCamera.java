/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.capabilities.NoClip;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_4184;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_4184.class})
/*    */ public class MixinCamera
/*    */ {
/*    */   @Inject(method = {"getMaxZoom"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void getMaxZoom(float d, CallbackInfoReturnable<Float> cir) {
/* 20 */     if (NoClip.canNoClip((class_310.method_1551()).field_1724))
/* 21 */       cir.setReturnValue(Float.valueOf(d)); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinCamera.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */