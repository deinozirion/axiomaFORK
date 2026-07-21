/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.AxiomClient;
/*    */ import com.moulberry.axiom.UserAction;
/*    */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*    */ import net.minecraft.class_239;
/*    */ import net.minecraft.class_310;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin(value = {class_310.class}, priority = 907)
/*    */ public class MixinMinecraftPickBlock
/*    */ {
/*    */   @Shadow
/*    */   @Nullable
/*    */   public class_239 field_1765;
/*    */   
/*    */   @Inject(method = {"pickBlock"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void pickBlock(CallbackInfo ci) {
/* 24 */     if (!AxiomClient.isAxiomActive())
/*    */       return; 
/* 26 */     if (BuilderToolManager.isToolSlotActive()) {
/* 27 */       BuilderToolManager.middleClick(this.field_1765);
/* 28 */       ci.cancel();
/*    */     } 
/*    */     
/* 31 */     if (UserAction.MIDDLE_MOUSE.call(null) == UserAction.ActionResult.USED_STOP)
/* 32 */       ci.cancel(); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinMinecraftPickBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */