/*    */ package com.moulberry.axiom.mixin.special_place;
/*    */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*    */ import net.minecraft.class_1269;
/*    */ import net.minecraft.class_1747;
/*    */ import net.minecraft.class_1792;
/*    */ import net.minecraft.class_1838;
/*    */ import net.minecraft.class_1841;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_239;
/*    */ import net.minecraft.class_3959;
/*    */ import net.minecraft.class_3965;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_1841.class})
/*    */ public class MixinPlaceOnWaterBlockItem extends class_1747 {
/*    */   public MixinPlaceOnWaterBlockItem(class_2248 block, class_1792.class_1793 properties) {
/* 21 */     super(block, properties);
/*    */   }
/*    */   
/*    */   @Inject(method = {"useOn"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void useOn(class_1838 useOnContext, CallbackInfoReturnable<class_1269> cir) {
/* 26 */     if (SpecialPlace.isForcePlacing((class_1922)useOnContext.method_8045())) {
/* 27 */       class_3965 blockHitResult = class_1841.method_7872(useOnContext.method_8045(), useOnContext
/* 28 */           .method_8036(), class_3959.class_242.field_1345);
/*    */       
/* 30 */       if (blockHitResult.method_17783() == class_239.class_240.field_1333 || blockHitResult
/* 31 */         .method_17777().equals(useOnContext.method_8037()))
/* 32 */         cir.setReturnValue(method_7884(useOnContext)); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinPlaceOnWaterBlockItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */