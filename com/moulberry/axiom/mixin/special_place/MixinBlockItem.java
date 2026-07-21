/*     */ package com.moulberry.axiom.mixin.special_place;
/*     */ 
/*     */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*     */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*     */ import com.llamalad7.mixinextras.sugar.Local;
/*     */ import com.moulberry.axiom.capabilities.Capability;
/*     */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import com.moulberry.axiom.utils.ItemStackDataHelper;
/*     */ import net.minecraft.class_1747;
/*     */ import net.minecraft.class_1750;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_3610;
/*     */ import net.minecraft.class_3612;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ 
/*     */ @Mixin({class_1747.class})
/*     */ public abstract class MixinBlockItem
/*     */ {
/*     */   @Shadow
/*     */   protected abstract boolean method_7709(class_1750 paramclass_1750, class_2680 paramclass_2680);
/*     */   
/*     */   @Shadow
/*     */   public abstract class_2248 method_7711();
/*     */   
/*     */   @WrapOperation(method = {"place"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/item/BlockItem;updatePlacementContext(Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/item/context/BlockPlaceContext;")})
/*     */   public class_1750 place$updatePlacementContext(class_1747 instance, class_1750 blockPlaceContext, Operation<class_1750> original) {
/*  40 */     if (!SpecialPlace.isSpecialPlacing((class_1922)blockPlaceContext.method_8045())) {
/*  41 */       return (class_1750)original.call(new Object[] { instance, blockPlaceContext });
/*     */     }
/*     */     
/*  44 */     class_1750 originalBlockPlaceContext = (class_1750)original.call(new Object[] { instance, blockPlaceContext });
/*  45 */     if (originalBlockPlaceContext == null && SpecialPlace.isForcePlacing((class_1922)blockPlaceContext.method_8045())) {
/*  46 */       return blockPlaceContext;
/*     */     }
/*  48 */     return originalBlockPlaceContext;
/*     */   }
/*     */ 
/*     */   
/*     */   @WrapOperation(method = {"place"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/item/BlockItem;getPlacementState(Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/level/block/state/BlockState;")})
/*     */   public class_2680 place$getPlacementState(class_1747 instance, class_1750 blockPlaceContext, Operation<class_2680> original) {
/*  54 */     if (!SpecialPlace.isSpecialPlacing((class_1922)blockPlaceContext.method_8045())) {
/*  55 */       return (class_2680)original.call(new Object[] { instance, blockPlaceContext });
/*     */     }
/*     */     
/*  58 */     class_2680 ret = (class_2680)original.call(new Object[] { instance, blockPlaceContext });
/*  59 */     if (ret == null && SpecialPlace.isForcePlacing((class_1922)blockPlaceContext.method_8045())) {
/*  60 */       ret = method_7711().method_9564();
/*  61 */       if (ret.method_28498((class_2769)class_2741.field_12508)) {
/*  62 */         class_3610 fluidState = blockPlaceContext.method_8045().method_8316(blockPlaceContext.method_8037());
/*  63 */         ret = (class_2680)ret.method_11657((class_2769)class_2741.field_12508, Boolean.valueOf((fluidState.method_15772() == class_3612.field_15910)));
/*     */       } 
/*     */     } 
/*     */     
/*  67 */     class_1799 itemStack = blockPlaceContext.method_8041();
/*  68 */     if (itemStack.method_7960()) return ret;
/*     */     
/*  70 */     String customBlockPlacer = ItemStackDataHelper.getCustomBlockPlacer(itemStack);
/*  71 */     if (customBlockPlacer == null) return ret;
/*     */     
/*  73 */     CustomBlock customBlock = ServerCustomBlocks.getCustomBlock(class_2960.method_60654(customBlockPlacer));
/*  74 */     if (customBlock == null) {
/*  75 */       ChatUtils.error("Unknown custom block: " + customBlockPlacer);
/*  76 */       return ret;
/*     */     } 
/*     */     
/*  79 */     CustomBlockState placedState = customBlock.getCustomStateForPlacement(blockPlaceContext, Capability.FORCE_PLACE.isEnabled());
/*  80 */     class_2680 vanillaState = (placedState == null) ? null : placedState.getVanillaState();
/*  81 */     if (vanillaState != null && !method_7709(blockPlaceContext, vanillaState)) {
/*  82 */       vanillaState = null;
/*     */     }
/*  84 */     if (vanillaState == null) {
/*  85 */       if (ret != null) {
/*  86 */         SpecialPlace.markCustomPlacement((class_1922)blockPlaceContext.method_8045());
/*  87 */         return null;
/*     */       } 
/*  89 */     } else if (ret != vanillaState) {
/*  90 */       SpecialPlace.markCustomPlacement((class_1922)blockPlaceContext.method_8045());
/*  91 */       return vanillaState;
/*     */     } 
/*     */     
/*  94 */     return ret;
/*     */   }
/*     */   
/*     */   @ModifyReturnValue(method = {"canPlace"}, at = {@At("RETURN")})
/*     */   public boolean canPlace(boolean canPlace, @Local(argsOnly = true) class_1750 blockPlaceContext) {
/*  99 */     if (!canPlace && SpecialPlace.isForcePlacing((class_1922)blockPlaceContext.method_8045())) {
/* 100 */       return true;
/*     */     }
/* 102 */     return canPlace;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinBlockItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */