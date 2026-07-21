/*    */ package com.moulberry.axiom.mixin.block_attributes;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import com.moulberry.axiom.StaticValues;
/*    */ import net.minecraft.class_1922;
/*    */ import net.minecraft.class_2338;
/*    */ import net.minecraft.class_2404;
/*    */ import net.minecraft.class_259;
/*    */ import net.minecraft.class_265;
/*    */ import net.minecraft.class_2680;
/*    */ import net.minecraft.class_3726;
/*    */ import net.minecraft.class_3727;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin({class_2404.class})
/*    */ public class MixinBubbleColumnBlock
/*    */ {
/*    */   @Inject(method = {"getShape"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void getShape(class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
/* 27 */     if (StaticValues.gameHasTicked && AxiomClient.isAxiomActive() && Axiom.configuration.blockAttributes.makeFluidHitboxesSolid && context instanceof class_3727) {
/* 28 */       class_3727 entityCollisionContext = (class_3727)context; if (entityCollisionContext.method_32480() instanceof net.minecraft.class_746)
/* 29 */         cir.setReturnValue(class_259.method_1077()); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\block_attributes\MixinBubbleColumnBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */