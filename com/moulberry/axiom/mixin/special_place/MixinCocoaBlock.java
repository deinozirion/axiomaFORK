/*    */ package com.moulberry.axiom.mixin.special_place;
/*    */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2282;
/*    */ import net.minecraft.class_2350;
/*    */ import net.minecraft.class_2383;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_2769;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_2282.class})
/*    */ public class MixinCocoaBlock {
/*    */   @Inject(method = {"getStateForPlacement"}, at = {@At("RETURN")}, cancellable = true)
/*    */   public void getStateForPlacementReturn(class_1750 blockPlaceContext, CallbackInfoReturnable<class_2680> cir) {
/* 19 */     if (cir.getReturnValue() == null && 
/* 20 */       SpecialPlace.isForcePlacing((class_1922)blockPlaceContext.method_8045())) {
/* 21 */       class_2680 blockState = ((class_2282)this).method_9564(); class_2350[] arrayOfClass_2350; int i; byte b;
/* 22 */       for (arrayOfClass_2350 = blockPlaceContext.method_7718(), i = arrayOfClass_2350.length, b = 0; b < i; ) { class_2350 direction = arrayOfClass_2350[b];
/* 23 */         if (!direction.method_10166().method_10179()) { b++; continue; }
/* 24 */          cir.setReturnValue(blockState.method_11657((class_2769)class_2383.field_11177, (Comparable)direction));
/*    */         return; }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinCocoaBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */