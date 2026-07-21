/*    */ package com.moulberry.axiom.mixin.special_place;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.capabilities.SpecialPlace;
/*    */ import net.minecraft.class_1309;
/*    */ import net.minecraft.class_1750;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_1937;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2248;
/*    */ import net.minecraft.class_2320;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_4970;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_2320.class})
/*    */ public abstract class MixinDoublePlantBlock extends class_2248 {
/*    */   public MixinDoublePlantBlock(class_4970.class_2251 properties) {
/* 25 */     super(properties);
/* 26 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   @Inject(method = {"getStateForPlacement"}, at = {@At("RETURN")}, cancellable = true)
/*    */   public void getStateForPlacementReturn(class_1750 blockPlaceContext, CallbackInfoReturnable<class_2680> cir) {
/* 31 */     if (cir.getReturnValue() == null && SpecialPlace.isForcePlacing((class_1922)blockPlaceContext.method_8045())) {
/* 32 */       cir.setReturnValue(method_9605(blockPlaceContext));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   @Inject(method = {"setPlacedBy"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void setPlacedBy(class_1937 level, class_2338 blockPos, class_2680 blockState, class_1309 livingEntity, class_1799 itemStack, CallbackInfo ci) {
/* 39 */     if (level.field_9236 && Axiom.configuration.internal.tallGrassIsActuallyNotTall && this.field_10647.method_11660() == class_2246.field_10214)
/* 40 */       ci.cancel(); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\special_place\MixinDoublePlantBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */