/*    */ package com.moulberry.axiom.mixin.no_physical_trigger;
/*    */ 
/*    */ import com.llamalad7.mixinextras.sugar.Local;
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_5712;
/*    */ import net.minecraft.class_7719;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({class_7719.class})
/*    */ public class MixinGameEventDispatcher {
/*    */   @Inject(method = {"post"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void post(CallbackInfo ci, @Local(argsOnly = true) class_5712.class_7397 context) {
/* 18 */     class_1297 class_1297 = context.comp_713(); if (class_1297 instanceof class_3222) { class_3222 serverPlayer = (class_3222)class_1297; if (AxiomServer.isNoPhysicalTrigger(serverPlayer))
/* 19 */         ci.cancel();  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\no_physical_trigger\MixinGameEventDispatcher.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */