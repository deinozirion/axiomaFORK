/*     */ package com.moulberry.axiom.mixin;
/*     */ 
/*     */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.hooks.ClientLevelExt;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_5539;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.Unique;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*     */ 
/*     */ @Mixin({class_638.class})
/*     */ public abstract class MixinClientLevel
/*     */   implements class_5539, ClientLevelExt {
/*     */   @Shadow
/*     */   private boolean field_54500;
/*     */   
/*     */   @Shadow
/*     */   public abstract void method_31595(class_2338 paramclass_2338, class_2680 paramclass_2680);
/*     */   
/*     */   public boolean axiom$isTimeFrozen() {
/*  39 */     return !this.field_54500;
/*     */   }
/*     */   
/*     */   public void axiom$setTimeFrozen(boolean frozen) {
/*  43 */     this.field_54500 = !frozen;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"setBlock"}, at = {@At("HEAD")})
/*     */   public void setBlock(class_2338 blockPos, class_2680 blockState, int i, int j, CallbackInfoReturnable<Boolean> cir) {
/*  59 */     SpecialPlace.tryCollectBlockChange((class_1937)this, blockPos, blockState);
/*     */   }
/*     */   
/*     */   @WrapOperation(method = {"removeEntity"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;onClientRemoval()V")})
/*     */   public void onRemoveEntity(class_1297 instance, Operation<Void> original) {
/*  64 */     original.call(new Object[] { instance });
/*  65 */     DisplayEntityManipulator.onEntityRemoved(instance);
/*     */   }
/*     */   
/*     */   @ModifyReturnValue(method = {"getMarkerParticleTarget"}, at = {@At("RETURN")})
/*     */   public class_2248 getMarkerParticleTarget(class_2248 block) {
/*  70 */     if (AxiomClient.isAxiomActive()) {
/*  71 */       if (Axiom.configuration.blockAttributes.showLightBlocks && block == class_2246.field_31037) {
/*  72 */         return null;
/*     */       }
/*  74 */       if (Axiom.configuration.blockAttributes.showCollisionMesh && block == class_2246.field_10499) {
/*  75 */         return null;
/*     */       }
/*     */     } 
/*  78 */     return block;
/*     */   }
/*     */   
/*     */   @Unique
/*     */   private boolean playedBlockBreakThisTick = false;
/*     */   
/*     */   @Inject(method = {"tick"}, at = {@At("HEAD")})
/*     */   public void onTick(CallbackInfo ci) {
/*  86 */     this.playedBlockBreakThisTick = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"levelEvent"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void onLevelEvent(@Nullable class_1657 player, int event, class_2338 blockPos, int j, CallbackInfo ci) {
/*  97 */     if (event == 2001 && AxiomClient.isAxiomActive()) {
/*  98 */       if (this.playedBlockBreakThisTick) {
/*  99 */         class_2680 blockState = class_2248.method_9531(j);
/* 100 */         method_31595(blockPos, blockState);
/* 101 */         ci.cancel();
/*     */       } 
/* 103 */       this.playedBlockBreakThisTick = true;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinClientLevel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */