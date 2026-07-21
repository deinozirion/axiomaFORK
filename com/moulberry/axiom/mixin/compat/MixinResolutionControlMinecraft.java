/*    */ package com.moulberry.axiom.mixin.compat;
/*    */ 
/*    */ import com.moulberry.mixinconstraints.annotations.IfModLoaded;
/*    */ import io.github.ultimateboomer.resolutioncontrol.ResolutionControlMod;
/*    */ import net.minecraft.class_310;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ @IfModLoaded("resolutioncontrol")
/*    */ @Mixin({class_310.class})
/*    */ public class MixinResolutionControlMinecraft
/*    */ {
/*    */   @Inject(method = {"resizeDisplay"}, at = {@At("RETURN")})
/*    */   public void onResolutionChanged(CallbackInfo ci) {
/* 18 */     ResolutionControlMod.getInstance().onResolutionChanged();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\compat\MixinResolutionControlMinecraft.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */