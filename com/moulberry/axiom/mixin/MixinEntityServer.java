/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_3222;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_1297.class})
/*    */ public class MixinEntityServer
/*    */ {
/*    */   @Inject(method = {"isIgnoringBlockTriggers"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void isIgnoringBlockTriggers(CallbackInfoReturnable<Boolean> cir) {
/* 16 */     MixinEntityServer mixinEntityServer = this; if (mixinEntityServer instanceof class_3222) { class_3222 serverPlayer = (class_3222)mixinEntityServer; if (AxiomServer.isNoPhysicalTrigger(serverPlayer))
/* 17 */         cir.setReturnValue(Boolean.valueOf(true));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinEntityServer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */