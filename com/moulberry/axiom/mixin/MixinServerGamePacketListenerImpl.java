/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*    */ import com.moulberry.axiom.AxiomServer;
/*    */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*    */ import net.minecraft.class_3222;
/*    */ import net.minecraft.class_3244;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ @Mixin({class_3244.class})
/*    */ public class MixinServerGamePacketListenerImpl
/*    */ {
/*    */   @Shadow
/*    */   public class_3222 field_14140;
/*    */   
/*    */   @WrapOperation(method = {"handleMovePlayer"}, at = {@At(value = "FIELD", target = "Lnet/minecraft/server/level/ServerPlayer;noPhysics:Z")})
/*    */   public boolean handleMovePlayer_noPhysics(class_3222 instance, Operation<Boolean> original) {
/* 24 */     if (AxiomServer.canUseAxiom(this.field_14140, AxiomPermission.PLAYER_BYPASS_MOVEMENT_RESTRICTIONS) && (instance.method_31549()).field_7479) {
/* 25 */       return true;
/*    */     }
/* 27 */     return ((Boolean)original.call(new Object[] { instance })).booleanValue();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Inject(method = {"shouldCheckPlayerMovement"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void shouldCheckPlayerMovement(boolean elytra, CallbackInfoReturnable<Boolean> cir) {
/* 34 */     if (AxiomServer.canUseAxiom(this.field_14140, AxiomPermission.PLAYER_BYPASS_MOVEMENT_RESTRICTIONS))
/* 35 */       cir.setReturnValue(Boolean.valueOf(false)); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinServerGamePacketListenerImpl.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */