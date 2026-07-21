/*     */ package com.moulberry.axiom.mixin.render;
/*     */ 
/*     */ import com.llamalad7.mixinextras.injector.WrapWithCondition;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.ContextMenuManager;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.editor.CustomImGuiImplGlfw;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*     */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1921;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_327;
/*     */ import net.minecraft.class_329;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_5250;
/*     */ import net.minecraft.class_5348;
/*     */ import net.minecraft.class_9779;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Mixin({class_329.class})
/*     */ public abstract class MixinGui
/*     */ {
/*     */   @Shadow
/*     */   @Final
/*     */   private class_310 field_2035;
/*     */   @Shadow
/*     */   private class_1799 field_2031;
/*     */   @Shadow
/*     */   private int field_2040;
/*     */   
/*     */   @Shadow
/*     */   public abstract class_327 method_1756();
/*     */   
/*     */   @Inject(method = {"render"}, at = {@At("RETURN")})
/*     */   public void render(class_332 guiGraphics, class_9779 deltaTracker, CallbackInfo ci) {
/*  58 */     float tickDelta = deltaTracker.method_60637(false);
/*     */ 
/*     */ 
/*     */     
/*  62 */     if (!AxiomClient.isAxiomActive()) {
/*     */       return;
/*     */     }
/*  65 */     int screenWidth = guiGraphics.method_51421();
/*  66 */     int screenHeight = guiGraphics.method_51443();
/*     */ 
/*     */     
/*  69 */     ScreenRenderHook.render(guiGraphics, screenWidth, screenHeight, tickDelta);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Inject(method = {"renderCrosshair"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void renderCrosshair(class_332 guiGraphics, class_9779 deltaTracker, CallbackInfo ci) {
/*  80 */     if (!AxiomClient.isAxiomActive())
/*     */       return; 
/*  82 */     if (ContextMenuManager.getInstance().isActive()) {
/*  83 */       ci.cancel();
/*     */     }
/*     */   }
/*     */   
/*     */   @Inject(method = {"canRenderCrosshairForSpectator"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void canRenderCrosshairForSpectator(class_239 hitResult, CallbackInfoReturnable<Boolean> cir) {
/*  89 */     if (EditorUI.isActive() && EditorUI.imguiGlfw.getMouseHandledBy() == CustomImGuiImplGlfw.MouseHandledBy.GAME) {
/*  90 */       cir.setReturnValue(Boolean.valueOf(true));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WrapWithCondition(method = {"renderItemHotbar"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Ljava/util/function/Function;Lnet/minecraft/resources/ResourceLocation;IIII)V", ordinal = 1)})
/*     */   public boolean blitSelectedHotbar(class_332 instance, Function<class_2960, class_1921> function, class_2960 resourceLocation, int i, int j, int k, int l) {
/* 110 */     return (!BuilderToolManager.isToolSlotActive() && !DisplayEntityManipulator.hasActiveGizmo() && !MarkerEntityManipulator.hasActiveGizmo());
/*     */   }
/*     */ 
/*     */   
/*     */   @Inject(method = {"renderItemHotbar"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void renderHotbar(class_332 guiGraphics, class_9779 deltaTracker, CallbackInfo ci) {
/* 116 */     float tickDelta = deltaTracker.method_60637(false);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 124 */     if (!AxiomClient.isAxiomActive())
/*     */       return; 
/* 126 */     if (EditorUI.isActive()) {
/* 127 */       ci.cancel();
/*     */       
/*     */       return;
/*     */     } 
/* 131 */     if (ContextMenuManager.getInstance().getActiveScreen() instanceof com.moulberry.axiom.screen.SwitchHotbarScreen) {
/* 132 */       ci.cancel();
/*     */     } else {
/*     */       
/* 135 */       int screenWidth = guiGraphics.method_51421();
/* 136 */       int screenHeight = guiGraphics.method_51443();
/*     */ 
/*     */       
/* 139 */       ScreenRenderHook.renderHotbar(guiGraphics, screenWidth, screenHeight, tickDelta);
/*     */     } 
/*     */   }
/*     */   @Unique
/* 143 */   private int builderToolHighlight = -1;
/*     */   @Unique
/* 145 */   private int builderToolHighlightTimer = 0;
/*     */ 
/*     */   
/*     */   @Inject(method = {"tick()V"}, at = {@At("RETURN")})
/*     */   public void tick(CallbackInfo ci) {
/* 150 */     if (BuilderToolManager.isToolSlotActive()) {
/* 151 */       this.field_2031 = class_1799.field_8037;
/* 152 */       this.field_2040 = 0;
/*     */       
/* 154 */       int selected = BuilderToolManager.getToolSlotSelected();
/* 155 */       if (this.builderToolHighlight != selected) {
/* 156 */         this.builderToolHighlight = selected;
/* 157 */         this.builderToolHighlightTimer = (int)(40.0D * ((Double)this.field_2035.field_1690.method_48191().method_41753()).doubleValue());
/*     */       } 
/* 159 */       if (this.builderToolHighlightTimer > 0) {
/* 160 */         this.builderToolHighlightTimer--;
/*     */       }
/*     */     } else {
/* 163 */       this.builderToolHighlight = -1;
/* 164 */       this.builderToolHighlightTimer = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   @Inject(method = {"renderSelectedItemName"}, at = {@At("HEAD")}, cancellable = true)
/*     */   public void renderSelectedItemName(class_332 guiGraphics, CallbackInfo ci) {
/* 170 */     if (EditorUI.isActive() || DisplayEntityManipulator.hasActiveGizmo() || MarkerEntityManipulator.hasActiveGizmo()) {
/* 171 */       ci.cancel();
/*     */       
/*     */       return;
/*     */     } 
/* 175 */     if (BuilderToolManager.isToolSlotActive()) {
/* 176 */       ci.cancel();
/* 177 */       if (this.builderToolHighlightTimer > 0 && this.builderToolHighlight >= 0) {
/*     */         
/* 179 */         int screenWidth = guiGraphics.method_51421();
/* 180 */         int screenHeight = guiGraphics.method_51443();
/*     */ 
/*     */         
/* 183 */         class_5250 class_5250 = class_2561.method_43470(BuilderToolManager.getToolName(this.builderToolHighlight));
/* 184 */         int width = method_1756().method_27525((class_5348)class_5250);
/* 185 */         int x = (screenWidth - width) / 2;
/* 186 */         int y = screenHeight - 59;
/* 187 */         if (!this.field_2035.field_1761.method_2908()) {
/* 188 */           y += 14;
/*     */         }
/* 190 */         int opacity = (int)(this.builderToolHighlightTimer * 256.0F / 10.0F);
/* 191 */         if (opacity > 255) opacity = 255; 
/* 192 */         if (opacity > 0) {
/* 193 */           Objects.requireNonNull(method_1756()); guiGraphics.method_25294(x - 2, y - 2, x + width + 2, y + 9 + 2, this.field_2035.field_1690
/* 194 */               .method_19344(0));
/* 195 */           guiGraphics.method_27535(method_1756(), (class_2561)class_5250, x, y, 0xFFFFFF | opacity << 24);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mixin\render\MixinGui.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */