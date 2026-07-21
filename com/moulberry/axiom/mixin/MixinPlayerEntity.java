/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import com.moulberry.axiom.capabilities.ArcballCamera;
/*    */ import com.moulberry.axiom.capabilities.EnhancedFlight;
/*    */ import com.moulberry.axiom.capabilities.NoClip;
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import com.moulberry.axiom.configuration.FlightDirection;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import net.minecraft.class_1309;
/*    */ import net.minecraft.class_1657;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_4050;
/*    */ import net.minecraft.class_746;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_1657.class})
/*    */ public abstract class MixinPlayerEntity
/*    */   extends class_1309 {
/*    */   protected MixinPlayerEntity() {
/* 29 */     super(null, null);
/*    */   }
/*    */ 
/*    */   
/*    */   @Shadow
/*    */   public abstract void method_6091(class_243 paramclass_243);
/*    */ 
/*    */   
/*    */   @WrapOperation(method = {"tick"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;isSpectator()Z", ordinal = 0)})
/*    */   public boolean tick_isSpectator(class_1657 instance, Operation<Boolean> original) {
/* 39 */     MixinPlayerEntity mixinPlayerEntity = this; if (mixinPlayerEntity instanceof class_746) { class_746 player = (class_746)mixinPlayerEntity; if (NoClip.canNoClip(player))
/* 40 */         return true;  }
/*    */     
/* 42 */     return ((Boolean)original.call(new Object[] { instance })).booleanValue();
/*    */   } @Shadow
/*    */   protected abstract float method_49484();
/*    */   @Inject(method = {"updatePlayerPose"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void updatePlayerPose(CallbackInfo ci) {
/* 47 */     MixinPlayerEntity mixinPlayerEntity = this; if (mixinPlayerEntity instanceof class_746) { class_746 player = (class_746)mixinPlayerEntity; if (NoClip.canNoClip(player)) {
/* 48 */         method_18380(class_4050.field_18076);
/* 49 */         ci.cancel();
/*    */       }  }
/*    */   
/*    */   }
/*    */   @Inject(method = {"getFlyingSpeed"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void getFlyingSpeed(CallbackInfoReturnable<Float> cir) {
/* 55 */     MixinPlayerEntity mixinPlayerEntity = this; if (mixinPlayerEntity instanceof class_746) { class_746 player = (class_746)mixinPlayerEntity;
/* 56 */       if (!AxiomClient.isAxiomActive())
/*    */         return; 
/* 58 */       AxiomConfig.SubcategoryMovement config = Axiom.configuration.movement;
/* 59 */       boolean doAirplaneFlight = ((EditorUI.isActive() && !config.syncIngameMovementWithEditorUI) || config.flightDirection != FlightDirection.HORIZONTAL || config.flightMomentum < 98);
/* 60 */       if (doAirplaneFlight && (player.method_31549()).field_7479 && !player.method_5765() && !player.method_6128()) {
/* 61 */         cir.setReturnValue(Float.valueOf(EnhancedFlight.getFlightSpeed(player)));
/*    */       } }
/*    */   
/*    */   }
/*    */   
/*    */   @Inject(method = {"travel"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void travel(class_243 movementInput, CallbackInfo ci) {
/* 68 */     MixinPlayerEntity mixinPlayerEntity = this; if (mixinPlayerEntity instanceof class_746) { class_746 player = (class_746)mixinPlayerEntity;
/* 69 */       if (!AxiomClient.isAxiomActive())
/*    */         return; 
/* 71 */       if (ArcballCamera.isLocked()) {
/* 72 */         ci.cancel();
/*    */         
/*    */         return;
/*    */       } 
/* 76 */       AxiomConfig.SubcategoryMovement config = Axiom.configuration.movement;
/* 77 */       boolean doAirplaneFlight = ((EditorUI.isActive() && !config.syncIngameMovementWithEditorUI) || config.flightDirection != FlightDirection.HORIZONTAL || config.flightMomentum < 98);
/* 78 */       if (doAirplaneFlight && (player.method_31549()).field_7479 && !player.method_5765() && !player.method_6128()) {
/* 79 */         EnhancedFlight.doFlight(player, movementInput, method_49484(), x$0 -> super.method_6091(x$0));
/* 80 */         ci.cancel();
/*    */       }  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinPlayerEntity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */