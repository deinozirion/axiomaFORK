/*    */ package com.moulberry.axiom.mixin.special_place;
/*    */ import com.llamalad7.mixinextras.injector.ModifyReturnValue;
/*    */ import com.llamalad7.mixinextras.sugar.Local;
/*    */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2383;
/*    */ import net.minecraft.class_2399;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2741;
/*    */ import net.minecraft.class_2769;
/*    */ import net.minecraft.class_3610;
/*    */ import net.minecraft.class_3612;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ 
/*    */ @Mixin({class_2399.class})
/*    */ public class MixinLadderBlock {
/*    */   @ModifyReturnValue(method = {"getStateForPlacement"}, at = {@At("RETURN")})
/*    */   public class_2680 getStateForPlacementReturn(class_2680 blockState, @Local(argsOnly = true) class_1750 blockPlaceContext) {
/* 22 */     if (blockState == null && 
/* 23 */       SpecialPlace.isForcePlacing((class_1922)blockPlaceContext.method_8045())) {
/* 24 */       class_3610 fluidState = blockPlaceContext.method_8045().method_8316(blockPlaceContext.method_8037());
/*    */       
/* 26 */       blockState = (class_2680)((class_2399)this).method_9564().method_11657((class_2769)class_2741.field_12508, Boolean.valueOf((fluidState.method_15772() == class_3612.field_15910))); class_2350[] arrayOfClass_2350; int i;
/*    */       byte b;
/* 28 */       for (arrayOfClass_2350 = blockPlaceContext.method_7718(), i = arrayOfClass_2350.length, b = 0; b < i; ) { class_2350 direction = arrayOfClass_2350[b];
/* 29 */         if (!direction.method_10166().method_10179()) { b++; continue; }
/* 30 */          return (class_2680)blockState.method_11657((class_2769)class_2383.field_11177, (Comparable)direction.method_10153()); }
/*    */     
/*    */     } 
/*    */     
/* 34 */     return blockState;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinLadderBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */