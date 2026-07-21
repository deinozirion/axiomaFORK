/*    */ package com.moulberry.axiom.mixin;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import net.minecraft.class_315;
/*    */ import net.minecraft.class_5498;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*    */ 
/*    */ @Mixin({class_315.class})
/*    */ public class MixinOptions
/*    */ {
/*    */   @Inject(method = {"getCameraType"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void getCameraType(CallbackInfoReturnable<class_5498> cir) {
/* 16 */     if (EditorUI.isActive())
/* 17 */       cir.setReturnValue(class_5498.field_26664); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinOptions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */