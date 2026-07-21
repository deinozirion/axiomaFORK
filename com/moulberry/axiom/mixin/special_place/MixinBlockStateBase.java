/*     */ package com.moulberry.axiom.mixin.special_place;
/*     */ 
/*     */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*     */ import com.llamalad7.mixinextras.sugar.Local;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.StaticValues;
/*     */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import net.minecraft.class_10225;
/*     */ import net.minecraft.class_1268;
/*     */ import net.minecraft.class_1269;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_3726;
/*     */ import net.minecraft.class_3727;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_4538;
/*     */ import net.minecraft.class_4970;
/*     */ import net.minecraft.class_5819;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Mixin({class_4970.class_4971.class})
/*     */ public abstract class MixinBlockStateBase
/*     */ {
/*     */   @Shadow
/*     */   protected abstract class_2680 method_26233();
/*     */   
/*     */   @Inject(method = {"updateShape"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void updateShapeHead(class_4538 levelAccessor, class_10225 scheduledTickAccess, class_2338 blockPos, class_2350 direction, class_2338 blockPos2, class_2680 blockState, class_5819 randomSource, CallbackInfoReturnable<class_2680> cir) {
/*  47 */     if (SpecialPlace.isCancellingUpdates((class_1922)levelAccessor)) {
/*  48 */       cir.setReturnValue(method_26233());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"updateShape"}, at = {@At("RETURN")}, cancellable = true)
/*     */   public void updateShapeRet(class_4538 levelAccessor, class_10225 scheduledTickAccess, class_2338 blockPos, class_2350 direction, class_2338 blockPos2, class_2680 blockState, class_5819 randomSource, CallbackInfoReturnable<class_2680> cir) {
/*  58 */     if (!SpecialPlace.isSpecialPlacing((class_1922)levelAccessor))
/*     */       return; 
/*  60 */     class_2680 currentState = method_26233();
/*  61 */     class_2680 vanillaUpdatedShape = (class_2680)cir.getReturnValue();
/*     */     
/*  63 */     if (vanillaUpdatedShape == currentState) {
/*     */       return;
/*     */     }
/*     */     
/*  67 */     if (SpecialPlace.isCancellingUpdates((class_1922)levelAccessor)) {
/*  68 */       cir.setReturnValue(currentState);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  73 */     CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(currentState);
/*  74 */     if (customBlockState != null && customBlockState.getCustomBlock().preventShapeUpdates()) {
/*  75 */       SpecialPlace.markCustomShapeUpdated((class_1922)levelAccessor, blockPos);
/*  76 */       cir.setReturnValue(currentState);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"useWithoutItem"}, at = {@At("HEAD")})
/*     */   public void useWithoutItemHead(class_1937 level, class_1657 player, class_3965 res, CallbackInfoReturnable<class_1269> cir) {
/*  87 */     if (!SpecialPlace.isUseWithoutItemCancellable((class_1922)level))
/*  88 */       return;  SpecialPlace.startDoingUseWithoutItem();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"useWithoutItem"}, at = {@At("RETURN")}, cancellable = true)
/*     */   public void useWithoutItemReturn(class_1937 level, class_1657 player, class_3965 res, CallbackInfoReturnable<class_1269> cir) {
/*  98 */     if (!SpecialPlace.isDoingUseWithoutItemChanges((class_1922)level))
/*     */       return; 
/* 100 */     class_1269 previousResult = (class_1269)cir.getReturnValue();
/* 101 */     if (previousResult != null && previousResult.method_23665()) {
/* 102 */       if (Axiom.configuration.blockAttributes.preventInteractions && player.method_5998(class_1268.field_5808).method_7909() instanceof net.minecraft.class_1747) {
/* 103 */         SpecialPlace.markPreventedDefaultInteraction((class_1922)level);
/* 104 */         SpecialPlace.finishDoingUseWithoutItem(level);
/* 105 */         cir.setReturnValue(class_1269.field_5811);
/*     */         
/*     */         return;
/*     */       } 
/* 109 */       CustomBlockState customBlockState = ServerCustomBlocks.getCustomStateFor(method_26233());
/* 110 */       if (customBlockState != null && customBlockState.getCustomBlock().preventRightClickInteraction()) {
/* 111 */         SpecialPlace.markPreventedDefaultInteraction((class_1922)level);
/* 112 */         SpecialPlace.finishDoingUseWithoutItem(level);
/* 113 */         cir.setReturnValue(class_1269.field_5811);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 118 */     SpecialPlace.finishDoingUseWithoutItem(level);
/*     */   }
/*     */   
/*     */   @ModifyReturnValue(method = {"getShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;"}, at = {@At("RETURN")})
/*     */   public class_265 getShape(class_265 shape, @Local(argsOnly = true) class_3726 context) {
/* 123 */     if (StaticValues.gameHasTicked && AxiomClient.isAxiomActive() && Axiom.configuration.blockAttributes.expandHitboxesToFullCube && context instanceof class_3727) {
/* 124 */       class_3727 entityCollisionContext = (class_3727)context; if (entityCollisionContext.method_32480() instanceof net.minecraft.class_746 && 
/* 125 */         !shape.method_1110()) {
/* 126 */         return class_259.method_1077();
/*     */       }
/*     */     } 
/* 129 */     return shape;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinBlockStateBase.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */