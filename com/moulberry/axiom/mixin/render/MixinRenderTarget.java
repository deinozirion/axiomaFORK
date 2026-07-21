/*    */ package com.moulberry.axiom.mixin.render;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.utils.FramebufferUtils;
/*    */ import com.moulberry.axiom.utils.WindowSizeTracker;
/*    */ import net.minecraft.class_1041;
/*    */ import net.minecraft.class_276;
/*    */ import net.minecraft.class_310;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mixin(value = {class_276.class}, priority = 800)
/*    */ public abstract class MixinRenderTarget
/*    */ {
/*    */   @Inject(method = {"blitToScreen(II)V"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void blitToScreen(int width, int height, CallbackInfo ci) {
/* 26 */     if (this == class_310.method_1551().method_1522() && EditorUI.isActive() && EditorUI.frameWidth > 1 && EditorUI.frameHeight > 1) {
/* 27 */       class_1041 window = class_310.method_1551().method_22683();
/* 28 */       float frameTop = EditorUI.frameY / EditorUI.viewportSizeY;
/* 29 */       float frameLeft = EditorUI.frameX / EditorUI.viewportSizeX;
/* 30 */       float frameWidth = Math.max(1, EditorUI.frameWidth) / EditorUI.viewportSizeX;
/* 31 */       float frameHeight = Math.max(1, EditorUI.frameHeight) / EditorUI.viewportSizeY;
/*    */       
/* 33 */       int framebufferWidth = WindowSizeTracker.getWidth(window);
/* 34 */       int framebufferHeight = WindowSizeTracker.getHeight(window);
/*    */       
/* 36 */       FramebufferUtils.blitToScreenPartial((class_276)this, framebufferWidth, framebufferHeight, frameLeft, frameTop, frameLeft + frameWidth, frameTop + frameHeight);
/*    */ 
/*    */       
/* 39 */       ci.cancel();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\render\MixinRenderTarget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */