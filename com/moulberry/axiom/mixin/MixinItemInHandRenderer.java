/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
/*    */ import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
/*    */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*    */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*    */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*    */ import net.minecraft.class_1799;
/*    */ import net.minecraft.class_746;
/*    */ import net.minecraft.class_759;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ @Mixin({class_759.class})
/*    */ public class MixinItemInHandRenderer
/*    */ {
/*    */   @Shadow
/*    */   private class_1799 field_4047;
/*    */   @Shadow
/*    */   private float field_4043;
/*    */   
/*    */   @WrapOperation(method = {"tick"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getMainHandItem()Lnet/minecraft/world/item/ItemStack;")})
/*    */   public class_1799 getMainHandItem(class_746 localPlayer, Operation<class_1799> original) {
/* 28 */     boolean noHeldItem = (BuilderToolManager.isToolSlotActive() || DisplayEntityManipulator.hasActiveGizmo() || MarkerEntityManipulator.hasActiveGizmo());
/* 29 */     if (noHeldItem) {
/* 30 */       return class_1799.field_8037;
/*    */     }
/* 32 */     return (class_1799)original.call(new Object[] { localPlayer });
/*    */   }
/*    */ 
/*    */   
/*    */   @Inject(method = {"tick"}, at = {@At("RETURN")})
/*    */   public void tickEnd(CallbackInfo ci) {
/* 38 */     boolean noHeldItem = (BuilderToolManager.isToolSlotActive() || DisplayEntityManipulator.hasActiveGizmo() || MarkerEntityManipulator.hasActiveGizmo());
/* 39 */     if (noHeldItem && this.field_4047.method_7960())
/* 40 */       this.field_4043 = 0.0F; 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinItemInHandRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */