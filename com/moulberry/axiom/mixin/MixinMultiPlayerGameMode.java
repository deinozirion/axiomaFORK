/*     */ package com.moulberry.axiom.mixin;
/*     */ 
/*     */ import com.moulberry.axiom.GeneralGameFeatures;
/*     */ import com.moulberry.axiom.capabilities.ArcballCamera;
/*     */ import com.moulberry.axiom.capabilities.FastPlace;
/*     */ import com.moulberry.axiom.capabilities.ReplaceMode;
/*     */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*     */ import com.moulberry.axiom.capabilities.Tinker;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1934;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_636;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_7204;
/*     */ import net.minecraft.class_746;
/*     */ import org.spongepowered.asm.mixin.Final;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Mixin({class_636.class})
/*     */ public abstract class MixinMultiPlayerGameMode
/*     */ {
/*     */   @Shadow
/*     */   private int field_3716;
/*     */   @Shadow
/*     */   @Final
/*     */   private class_310 field_3712;
/*     */   @Shadow
/*     */   private class_1934 field_3719;
/*     */   
/*     */   @Inject(method = {"handlePickItemFromBlock"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void handlePickItemFromBlock(class_2338 blockPos, boolean copyData, CallbackInfo ci) {
/*  53 */     if (GeneralGameFeatures.tryAxiomPickBlock(this.field_3712.field_1724, (class_1937)this.field_3712.field_1687, blockPos, false, copyData, false))
/*  54 */       ci.cancel(); 
/*     */   } @Shadow
/*     */   protected abstract void method_41931(class_638 paramclass_638, class_7204 paramclass_7204); @Shadow
/*     */   protected abstract class_1269 method_41934(class_746 paramclass_746, class_1268 paramclass_1268, class_3965 paramclass_3965); @Shadow
/*     */   public abstract boolean method_2899(class_2338 paramclass_2338);
/*     */   @Inject(method = {"isAlwaysFlying"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void isAlwaysFlying(CallbackInfoReturnable<Boolean> cir) {
/*  61 */     if (ArcballCamera.isLocked() || EditorUI.isActive()) {
/*  62 */       cir.setReturnValue(Boolean.valueOf(true));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   @Inject(method = {"useItemOn"}, at = {@At("RETURN")})
/*     */   public void useItemOnReturn(class_746 localPlayer, class_1268 interactionHand, class_3965 blockHitResult, CallbackInfoReturnable<class_1269> cir) {
/*  69 */     if (((class_1269)cir.getReturnValue()).method_23665()) {
/*  70 */       FastPlace.afterUseItemOn((class_239)blockHitResult, false);
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"useItemOn"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;startPrediction(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/client/multiplayer/prediction/PredictiveAction;)V", shift = At.Shift.BEFORE)}, cancellable = true)
/*     */   public void performUseItemOn(class_746 localPlayer, class_1268 interactionHand, class_3965 blockHitResult, CallbackInfoReturnable<class_1269> cir) {
/*  76 */     class_1269 result = GeneralGameFeatures.handleUseCustomItemOn(localPlayer, interactionHand, blockHitResult);
/*  77 */     if (result != class_1269.field_5811) {
/*  78 */       cir.setReturnValue(result);
/*     */       
/*     */       return;
/*     */     } 
/*  82 */     result = ReplaceMode.performUseItemOn(localPlayer, interactionHand, blockHitResult);
/*  83 */     if (result != class_1269.field_5811) {
/*  84 */       cir.setReturnValue(result);
/*     */       
/*     */       return;
/*     */     } 
/*  88 */     result = Tinker.performUseItemOn(localPlayer, interactionHand, blockHitResult);
/*  89 */     if (result != class_1269.field_5811) {
/*  90 */       cir.setReturnValue(result);
/*  91 */       FastPlace.disableTemporarily();
/*     */       
/*     */       return;
/*     */     } 
/*  95 */     result = SpecialPlace.performUseItemOn(localPlayer, interactionHand, blockHitResult, this::method_41934);
/*  96 */     if (result != class_1269.field_5811) {
/*  97 */       cir.setReturnValue(result);
/*  98 */       FastPlace.afterUseItemOn((class_239)blockHitResult, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Inject(method = {"startDestroyBlock", "continueDestroyBlock"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;startPrediction(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/client/multiplayer/prediction/PredictiveAction;)V", shift = At.Shift.BEFORE, ordinal = 0)}, cancellable = true)
/*     */   public void startDestroyBlock(class_2338 blockPos, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
/* 105 */     if (this.field_3712.field_1724.method_21701((class_1937)this.field_3712.field_1687, blockPos, this.field_3719)) {
/*     */       return;
/*     */     }
/*     */     
/* 109 */     class_638 level = this.field_3712.field_1687;
/* 110 */     class_2680 blockState = level.method_8320(blockPos);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     if (!this.field_3712.field_1724.method_6047().method_7909().method_7885(blockState, (class_1937)level, blockPos, (class_1657)this.field_3712.field_1724)) {
/*     */       return;
/*     */     }
/* 119 */     class_2248 block = blockState.method_26204();
/* 120 */     if (block instanceof net.minecraft.class_5552 && !this.field_3712.field_1724.method_7338())
/*     */       return; 
/* 122 */     if (blockState.method_26215()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 127 */     class_3965 blockHitResult = (class_3965)(class_310.method_1551()).field_1765;
/* 128 */     if (Tinker.startDestroyBlockCreative(blockHitResult)) {
/* 129 */       this.field_3716 = 5;
/* 130 */       cir.setReturnValue(Boolean.valueOf(true));
/*     */       
/*     */       return;
/*     */     } 
/* 134 */     if (SpecialPlace.destroyBlock(this.field_3712.field_1687, blockPos, direction, this::method_2899)) {
/* 135 */       this.field_3716 = 5;
/* 136 */       cir.setReturnValue(Boolean.valueOf(true));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinMultiPlayerGameMode.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */