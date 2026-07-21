/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.capabilities.ArcballCamera;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_746;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_1297.class})
/*    */ public class MixinEntityClient
/*    */ {
/*    */   @Inject(method = {"turn"}, at = {@At("RETURN")})
/*    */   public void onTurn(double d, double e, CallbackInfo ci) {
/* 19 */     MixinEntityClient mixinEntityClient = this; if (mixinEntityClient instanceof class_746) { class_746 localPlayer = (class_746)mixinEntityClient; if (!localPlayer.method_5765())
/* 20 */         ArcballCamera.handlePlayerTurn(localPlayer);  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinEntityClient.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */