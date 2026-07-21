/*     */ package com.moulberry.axiom.mixin;
/*     */ 
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.WindowExt;
/*     */ import com.moulberry.axiom.utils.WindowSizeTracker;
/*     */ import net.minecraft.class_1041;
/*     */ import org.spongepowered.asm.mixin.Final;
/*     */ import org.spongepowered.asm.mixin.Mixin;
/*     */ import org.spongepowered.asm.mixin.Shadow;
/*     */ import org.spongepowered.asm.mixin.Unique;
/*     */ import org.spongepowered.asm.mixin.injection.At;
/*     */ import org.spongepowered.asm.mixin.injection.Inject;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*     */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/*     */ 
/*     */ 
/*     */ 
/*     */ @Mixin({class_1041.class})
/*     */ public abstract class MixinWindow
/*     */   implements WindowExt
/*     */ {
/*     */   @Shadow
/*     */   private int field_5181;
/*     */   @Shadow
/*     */   private int field_5196;
/*     */   @Shadow
/*     */   private int field_5182;
/*     */   @Shadow
/*     */   private int field_5197;
/*     */   @Shadow
/*     */   private double field_5179;
/*     */   @Shadow
/*     */   private int field_5180;
/*     */   @Shadow
/*     */   private int field_5194;
/*     */   @Shadow
/*     */   @Final
/*     */   private long field_5187;
/*     */   
/*     */   @Shadow
/*     */   protected abstract void method_4483();
/*     */   
/*     */   @Shadow
/*     */   protected abstract void method_4488(long paramLong, int paramInt1, int paramInt2);
/*     */   
/*     */   @Unique
/*     */   private float calculateWidthScaleFactor() {
/*  48 */     return Math.max(0.125F, Math.min(8.0F, this.field_5181 / this.field_5182));
/*     */   }
/*     */ 
/*     */   
/*     */   public void axiom$refreshFramebufferSize() {
/*  53 */     method_4483();
/*     */   }
/*     */ 
/*     */   
/*     */   public void axiom$resize(long window, int width, int height) {
/*  58 */     method_4488(window, width, height);
/*     */   }
/*     */   
/*     */   @Unique
/*     */   private float calculateHeightScaleFactor() {
/*  63 */     return Math.max(0.125F, Math.min(8.0F, this.field_5196 / this.field_5197));
/*     */   }
/*     */   
/*     */   @Inject(method = {"getWidth"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void getWidth(CallbackInfoReturnable<Integer> cir) {
/*  68 */     if (EditorUI.isActive()) {
/*  69 */       cir.setReturnValue(Integer.valueOf(EditorUI.getNewGameWidth(calculateWidthScaleFactor())));
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"getHeight"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void getHeight(CallbackInfoReturnable<Integer> cir) {
/*  75 */     if (EditorUI.isActive()) {
/*  76 */       cir.setReturnValue(Integer.valueOf(EditorUI.getNewGameHeight(calculateHeightScaleFactor())));
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"getScreenWidth"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void getScreenWidth(CallbackInfoReturnable<Integer> cir) {
/*  82 */     if (EditorUI.isActive()) {
/*  83 */       cir.setReturnValue(Integer.valueOf(EditorUI.getNewGameWidth(1.0F)));
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"getScreenHeight"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void getScreenHeight(CallbackInfoReturnable<Integer> cir) {
/*  89 */     if (EditorUI.isActive()) {
/*  90 */       cir.setReturnValue(Integer.valueOf(EditorUI.getNewGameHeight(1.0F)));
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"onResize"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void onResizeInject(long l, int i, int j, CallbackInfo ci) {
/*  96 */     if (EditorUI.isActive()) {
/*  97 */       if (l != this.field_5187) {
/*  98 */         ci.cancel();
/*     */       } else {
/* 100 */         WindowSizeTracker.dirty();
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"calculateScale"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void calculateScale(int scale, boolean forceEven, CallbackInfoReturnable<Integer> cir) {
/* 107 */     if (EditorUI.isActive()) {
/* 108 */       int fbw = EditorUI.getNewGameWidth(calculateWidthScaleFactor());
/* 109 */       int fbh = EditorUI.getNewGameHeight(calculateHeightScaleFactor());
/*     */       
/* 111 */       int j = 1;
/* 112 */       while (j != scale && j < fbw && j < fbh && fbw / (j + 1) >= 320 && fbh / (j + 1) >= 240) {
/* 113 */         j++;
/*     */       }
/* 115 */       if (forceEven && j % 2 != 0) {
/* 116 */         j++;
/*     */       }
/* 118 */       cir.setReturnValue(Integer.valueOf(j));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"setGuiScale"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void setGuiScale(double d, CallbackInfo ci) {
/* 128 */     if (EditorUI.isActive()) {
/* 129 */       int fbw = EditorUI.getNewGameWidth(calculateWidthScaleFactor());
/* 130 */       int fbh = EditorUI.getNewGameHeight(calculateHeightScaleFactor());
/*     */       
/* 132 */       this.field_5179 = d;
/* 133 */       int i = (int)(fbw / d);
/* 134 */       this.field_5180 = (fbw / d > i) ? (i + 1) : i;
/* 135 */       int j = (int)(fbh / d);
/* 136 */       this.field_5194 = (fbh / d > j) ? (j + 1) : j;
/*     */       
/* 138 */       ci.cancel();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\MixinWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */