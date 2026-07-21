/*     */ package com.moulberry.axiom.hooks;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.ContextMenuManager;
/*     */ import com.moulberry.axiom.Dummy;
/*     */ import com.moulberry.axiom.KeyPressOverlay;
/*     */ import com.moulberry.axiom.Toasts;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.buildertools.BuilderToolManager;
/*     */ import com.moulberry.axiom.displayentity.DisplayEntityManipulator;
/*     */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_1041;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1306;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_327;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_5348;
/*     */ 
/*     */ public class ScreenRenderHook {
/*  27 */   private static final class_2960 HOTBAR_SELECTION_SPRITE = class_2960.method_60654("hud/hotbar_selection");
/*  28 */   private static final class_2960 HOTBAR_OFFHAND_LEFT_SPRITE = class_2960.method_60654("hud/hotbar_offhand_left");
/*  29 */   private static final class_2960 HOTBAR_OFFHAND_RIGHT_SPRITE = class_2960.method_60654("hud/hotbar_offhand_right");
/*     */ 
/*     */ 
/*     */   
/*  33 */   private static final class_2960 TOOL_SWAPPER_LOCATION = class_2960.method_60654("axiom:gui/tool_swapper.png");
/*     */   
/*  35 */   private static int waitingForServerToGiveDispatchSendsTimer = 0;
/*     */   
/*     */   private static class_2561 overlayText;
/*     */   private static int overlayTextTicks;
/*     */   
/*     */   public static void render(class_332 guiGraphics, int scaledWidth, int scaledHeight, float tickDelta) {
/*  41 */     if (!AxiomClient.isAxiomActive()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  47 */     class_310 mc = class_310.method_1551();
/*     */     
/*  49 */     BlockRenderCache.renderTick(guiGraphics);
/*     */     
/*  51 */     if (mc.field_1755 == null) {
/*     */       
/*  53 */       guiGraphics.method_51448().method_22903();
/*  54 */       guiGraphics.method_51448().method_46416(0.0F, 0.0F, 5000.0F);
/*     */ 
/*     */       
/*  57 */       if (ContextMenuManager.getInstance().isActive()) {
/*  58 */         ContextMenuManager.getInstance().render(guiGraphics, scaledWidth, scaledHeight, tickDelta);
/*  59 */       } else if (BuilderToolManager.isToolSlotActive()) {
/*  60 */         BuilderToolManager.renderScreen(guiGraphics, scaledWidth, scaledHeight, tickDelta);
/*     */       } 
/*     */       
/*  63 */       if (Axiom.configuration.visuals.showKeyHints) {
/*  64 */         List<String> keyHints = List.of();
/*  65 */         if (BuilderToolManager.isToolSlotActive()) {
/*  66 */           keyHints = BuilderToolManager.getKeyHints();
/*  67 */         } else if (DisplayEntityManipulator.hasActiveGizmo()) {
/*  68 */           keyHints = DisplayEntityManipulator.getKeyHints();
/*  69 */         } else if (MarkerEntityManipulator.hasActiveGizmo()) {
/*  70 */           keyHints = MarkerEntityManipulator.getKeyHints();
/*     */         } 
/*     */         
/*  73 */         if (!keyHints.isEmpty()) {
/*  74 */           class_327 class_327 = (class_310.method_1551()).field_1772;
/*     */           
/*  76 */           int[] widths = new int[keyHints.size()];
/*  77 */           int maxWidth = 0;
/*     */           
/*  79 */           for (int i = 0; i < keyHints.size(); i++) {
/*  80 */             String keyHint = keyHints.get(i);
/*  81 */             int width = class_327.method_1727(keyHint);
/*  82 */             if (width > maxWidth) maxWidth = width; 
/*  83 */             widths[i] = width;
/*     */           } 
/*     */           
/*  86 */           class_1041 window = class_310.method_1551().method_22683();
/*  87 */           double otherScale = 4.0D / window.method_4495();
/*     */           
/*  89 */           Objects.requireNonNull(class_327); int hintHeight = 9 * keyHints.size();
/*     */           
/*  91 */           int padding = 2;
/*     */           
/*  93 */           Objects.requireNonNull(mc.field_1772); int y = scaledHeight - (int)(9.0D * otherScale) - hintHeight - 30 - padding + 1;
/*     */           
/*  95 */           if (Toasts.isRenderingToast()) {
/*  96 */             y -= 43;
/*     */           }
/*     */           
/*  99 */           guiGraphics.method_25294(scaledWidth - maxWidth - padding * 2, y - padding, scaledWidth, y + hintHeight + padding - 1, -1728053248);
/*     */           
/* 101 */           for (int j = 0; j < keyHints.size(); j++) {
/* 102 */             String keyHint = keyHints.get(j);
/* 103 */             Objects.requireNonNull(class_327); guiGraphics.method_25303(class_327, keyHint, scaledWidth - widths[j] - padding, y + 9 * j, -1);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 109 */       guiGraphics.method_51448().method_22909();
/*     */     } 
/*     */ 
/*     */     
/* 113 */     Toasts.render(guiGraphics, scaledWidth, scaledHeight, tickDelta);
/*     */     
/* 115 */     if (Axiom.configuration.visuals.keypressOverlay) {
/* 116 */       renderKeypressOverlay(guiGraphics, scaledWidth, scaledHeight, mc);
/*     */     }
/*     */     
/* 119 */     class_327 font = (class_310.method_1551()).field_1772;
/*     */     
/* 121 */     if (waitingForServerToGiveDispatchSendsTimer > 10) {
/* 122 */       float timerWithPartial = waitingForServerToGiveDispatchSendsTimer + tickDelta;
/* 123 */       float alphaFactor = (timerWithPartial >= 20.0F) ? 1.0F : ((timerWithPartial - 10.0F) / 10.0F);
/* 124 */       int alpha = (int)(255.0F * alphaFactor);
/* 125 */       guiGraphics.method_25300(font, "[Axiom] Waiting for server to process chunk changes...", scaledWidth / 2, scaledHeight - 90, alpha << 24 | 0xFFFF55);
/*     */     } 
/*     */     
/* 128 */     if (overlayText != null && overlayTextTicks > 0) {
/* 129 */       float timerWithPartial = overlayTextTicks - tickDelta;
/* 130 */       float alphaFactor = (timerWithPartial >= 10.0F) ? 1.0F : (timerWithPartial / 10.0F);
/* 131 */       int alpha = (int)(255.0F * alphaFactor);
/*     */       
/* 133 */       int width = font.method_27525((class_5348)overlayText);
/* 134 */       int x = scaledWidth / 2 - width / 2;
/* 135 */       int y = scaledHeight - 80;
/* 136 */       Objects.requireNonNull(font); guiGraphics.method_25294(x - 2, y - 2, x + width + 1, y + 9 + 1, alpha / 2 << 24);
/* 137 */       guiGraphics.method_51439(font, overlayText, x, y, alpha << 24 | 0xFFFFFF, false);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     RenderHelper.tryFlush(guiGraphics);
/*     */   }
/*     */   
/*     */   public static void setOverlayText(class_2561 component) {
/* 150 */     overlayText = component;
/* 151 */     overlayTextTicks = 60;
/*     */   }
/*     */   
/*     */   public static void tick() {
/* 155 */     if (Dispatcher.exhaustedDispatchSends()) {
/* 156 */       if (waitingForServerToGiveDispatchSendsTimer < 30) {
/* 157 */         waitingForServerToGiveDispatchSendsTimer++;
/*     */       }
/*     */     }
/* 160 */     else if (waitingForServerToGiveDispatchSendsTimer > 0) {
/* 161 */       waitingForServerToGiveDispatchSendsTimer--;
/*     */     } 
/*     */     
/* 164 */     if (overlayTextTicks > 0) {
/* 165 */       overlayTextTicks--;
/*     */     }
/*     */   }
/*     */   
/*     */   private static void renderKeypressOverlay(class_332 guiGraphics, int screenWidth, int screenHeight, class_310 mc) {
/* 170 */     List<KeyPressOverlay.StringWithOpacity> strings = KeyPressOverlay.getStrings(mc.field_1772);
/* 171 */     if (!strings.isEmpty()) {
/* 172 */       class_1041 window = class_310.method_1551().method_22683();
/* 173 */       float scale = 4.0F / (float)window.method_4495();
/*     */       
/* 175 */       int width = 0;
/* 176 */       for (KeyPressOverlay.StringWithOpacity string : strings) {
/* 177 */         width += string.width();
/*     */       }
/* 179 */       int scaledWidth = (int)Math.ceil((width * scale));
/*     */       
/* 181 */       int hotbarRight = screenWidth / 2 + 120;
/* 182 */       int centerX = (hotbarRight + screenWidth) / 2;
/*     */       
/* 184 */       if (centerX + scaledWidth / 2 > screenWidth) {
/* 185 */         centerX = screenWidth - scaledWidth / 2;
/*     */       }
/*     */       
/* 188 */       int baseY = screenHeight - 24;
/*     */       
/* 190 */       class_4587 pose = guiGraphics.method_51448();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 197 */       pose.method_22903();
/* 198 */       pose.method_46416(centerX, baseY, 0.0F);
/* 199 */       pose.method_22905(scale, scale, scale);
/* 200 */       pose.method_46416(-centerX, -baseY, 0.0F);
/*     */ 
/*     */       
/* 203 */       int x = centerX - width / 2;
/* 204 */       Objects.requireNonNull(mc.field_1772); int y = baseY - 9;
/*     */       
/* 206 */       Objects.requireNonNull(mc.field_1772); guiGraphics.method_25294(x - 1, y - 1, x + width + 1, y + 9, -1728053248);
/*     */       
/* 208 */       for (KeyPressOverlay.StringWithOpacity string : strings) {
/* 209 */         guiGraphics.method_25303(mc.field_1772, string.string(), x, y, 0xFFFFFF | string.opacity() << 24);
/* 210 */         x += string.width();
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 216 */       pose.method_22909();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderHotbar(class_332 guiGraphics, int scaledWidth, int scaledHeight, float tickDelta) {
/*     */     class_1657 player;
/* 222 */     class_1297 class_1297 = class_310.method_1551().method_1560(); if (class_1297 instanceof class_1657) { player = (class_1657)class_1297; }
/*     */     else
/*     */     { return; }
/*     */     
/* 226 */     if (ContextMenuManager.getInstance().getActiveScreen() instanceof com.moulberry.axiom.screen.SwitchBuilderToolScreen) {
/*     */       return;
/*     */     }
/*     */     
/* 230 */     if (!BuilderToolManager.isToolSlotActive() && !Axiom.configuration.builderTools.showBuilderToolSlot) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 235 */     RenderSystem.enableBlend();
/* 236 */     RenderSystem.defaultBlendFunc();
/*     */ 
/*     */     
/* 239 */     int mid = scaledWidth / 2;
/* 240 */     class_1306 humanoidArm = player.method_6068();
/* 241 */     if (humanoidArm == class_1306.field_6182) {
/*     */       
/* 243 */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, HOTBAR_OFFHAND_LEFT_SPRITE, mid - 91 - 29, scaledHeight - 23, 29, 24);
/* 244 */       if (BuilderToolManager.isToolSlotActive()) {
/* 245 */         VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, HOTBAR_SELECTION_SPRITE, mid - 91 - 30, scaledHeight - 23 - 1, 24, 24);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 254 */       VersionUtilsClient.blit256(guiGraphics, TOOL_SWAPPER_LOCATION, mid - 91 - 26, scaledHeight - 19, 46 + 16 * BuilderToolManager.getToolSlotSelected(), 0, 16, 16);
/*     */ 
/*     */       
/* 257 */       if (!BuilderToolManager.canUseBuilderTools()) {
/* 258 */         guiGraphics.method_25294(mid - 91 - 26, scaledHeight - 19, mid - 91 - 26 + 16, scaledHeight - 19 + 16, -1442840576);
/*     */       }
/*     */     } else {
/*     */       
/* 262 */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, HOTBAR_OFFHAND_RIGHT_SPRITE, mid + 91, scaledHeight - 23, 29, 24);
/* 263 */       if (BuilderToolManager.isToolSlotActive()) {
/* 264 */         VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, HOTBAR_SELECTION_SPRITE, mid + 91 + 6, scaledHeight - 23 - 1, 24, 24);
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 273 */       VersionUtilsClient.blit256(guiGraphics, TOOL_SWAPPER_LOCATION, mid + 101, scaledHeight - 19, 46 + 16 * BuilderToolManager.getToolSlotSelected(), 0, 16, 16);
/*     */ 
/*     */       
/* 276 */       if (!BuilderToolManager.canUseBuilderTools())
/* 277 */         guiGraphics.method_25294(mid + 101, scaledHeight - 19, mid + 101 + 16, scaledHeight - 19 + 16, -1442840576); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\hooks\ScreenRenderHook.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */