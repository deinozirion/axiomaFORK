/*    */ package com.moulberry.axiom.mixin.special_place;
/*    */ 
/*    */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2211;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2680;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_2211.class})
/*    */ public class MixinBambooStalkBlock {
/*    */   @Inject(method = {"getStateForPlacement"}, at = {@At("RETURN")}, cancellable = true)
/*    */   public void getStateForPlacementReturn(class_1750 blockPlaceContext, CallbackInfoReturnable<class_2680> cir) {
/* 18 */     if (cir.getReturnValue() == null && SpecialPlace.isForcePlacing((class_1922)blockPlaceContext.method_8045()))
/* 19 */       cir.setReturnValue(class_2246.field_10108.method_9564()); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinBambooStalkBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */