/*    */ package com.moulberry.axiom.mixin.no_physical_trigger;
/*    */ 
/*    */ import com.llamalad7.mixinextras.sugar.Local;
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import com.moulberry.axiom.capabilities.Capability;
/*    */ import net.minecraft.class_1297;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2344;
/*    */ import net.minecraft.class_2542;
/*    */ import net.minecraft.class_3222;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_2344.class, class_2542.class})
/*    */ public class MixinCancelFallOn
/*    */ {
/*    */   @Inject(method = {"fallOn"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void fallOn(CallbackInfo ci, @Local(argsOnly = true) class_1937 level, @Local(argsOnly = true) class_1297 entity) {
/* 26 */     if (level.field_9236)
/* 27 */     { if (Capability.PHANTOM.isEnabled()) {
/* 28 */         ci.cancel();
/*    */       } }
/* 30 */     else if (entity instanceof class_3222) { class_3222 serverPlayer = (class_3222)entity; if (AxiomServer.isNoPhysicalTrigger(serverPlayer))
/* 31 */         ci.cancel();  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\no_physical_trigger\MixinCancelFallOn.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */