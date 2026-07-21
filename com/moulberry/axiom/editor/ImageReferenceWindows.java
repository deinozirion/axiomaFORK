/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiViewport;
/*     */ import imgui.ImVec2;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_1043;
/*     */ import net.minecraft.class_310;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ImageReferenceWindows
/*     */ {
/*     */   private static final class Reference
/*     */   {
/*  27 */     private final UUID uuid = UUID.randomUUID();
/*     */     private final class_1043 texture;
/*     */     private float lastWidth;
/*     */     private boolean showInGameUI;
/*     */     private boolean borderless;
/*  32 */     private float[] opacity = new float[] { 1.0F };
/*     */     
/*     */     private boolean hasCalculatedCorner = false;
/*     */     private float cornerX;
/*     */     private float cornerY;
/*     */     private float pivotX;
/*     */     private float pivotY;
/*     */     
/*     */     private Reference(class_1043 texture, float lastWidth, boolean showInGameUI, boolean borderless) {
/*  41 */       this.texture = texture;
/*  42 */       this.lastWidth = lastWidth;
/*  43 */       this.showInGameUI = showInGameUI;
/*  44 */       this.borderless = borderless;
/*     */     }
/*     */   }
/*     */   
/*     */   private static boolean defaultShowInGameUi = false;
/*     */   private static boolean defaultBorderless = false;
/*  50 */   private static final List<Reference> references = new ArrayList<>();
/*     */   
/*     */   public static void add(class_1011 image) {
/*  53 */     references.add(new Reference(VersionUtilsClient.helperCreateFromNativeImageDynamicTexture(null, image), 0.0F, defaultShowInGameUi, defaultBorderless));
/*     */   }
/*     */   
/*     */   public static boolean hasReferenceInGameUI() {
/*  57 */     for (Reference reference : references) {
/*  58 */       if (reference.showInGameUI) return true; 
/*     */     } 
/*  60 */     return false;
/*     */   }
/*     */   
/*     */   public static void render() {
/*  64 */     if ((class_310.method_1551()).field_1687 == null || (class_310.method_1551()).field_1724 == null || (class_310.method_1551()).field_1755 != null) {
/*     */       return;
/*     */     }
/*     */     
/*  68 */     boolean isInEditor = EditorUI.isActive();
/*     */     
/*  70 */     boolean lastBorderless = false;
/*     */     
/*  72 */     boolean anyMouseDown = ImGui.isAnyMouseDown();
/*     */     
/*  74 */     for (int i = 0; i < references.size(); i++) {
/*  75 */       Reference reference = references.get(i);
/*  76 */       if (isInEditor || reference.showInGameUI) {
/*     */         
/*  78 */         if (lastBorderless != reference.borderless) {
/*  79 */           if (reference.borderless) {
/*  80 */             ImGuiHelper.pushStyleVar(2, 0.0F, 0.0F);
/*     */           } else {
/*  82 */             ImGuiHelper.popStyleVar();
/*     */           } 
/*  84 */           lastBorderless = reference.borderless;
/*     */         } 
/*     */         
/*  87 */         ImGui.pushID(i);
/*     */         
/*  89 */         class_1011 nativeImage = reference.texture.method_4525();
/*  90 */         if (nativeImage == null) throw new IllegalArgumentException();
/*     */         
/*  92 */         ImGuiViewport viewport = ImGui.getMainViewport();
/*  93 */         ImGui.setNextWindowPos(viewport.getCenterX(), viewport.getCenterY(), 4, 0.5F, 0.5F);
/*     */         
/*  95 */         float lastWidth = reference.lastWidth;
/*  96 */         if (lastWidth != 0.0F) {
/*  97 */           ImGui.setNextWindowSizeConstraints(64.0F, lastWidth / nativeImage.method_4307() * nativeImage.method_4323(), 2048.0F, lastWidth / nativeImage
/*  98 */               .method_4307() * nativeImage.method_4323());
/*     */         }
/*     */         
/* 101 */         int flags = 257;
/*     */         
/* 103 */         if (reference.borderless) {
/* 104 */           flags |= 0x80;
/*     */         }
/*     */         
/* 107 */         if (reference.hasCalculatedCorner && !anyMouseDown) {
/* 108 */           float screenX = reference.cornerX;
/* 109 */           float screenY = reference.cornerY;
/* 110 */           if (EditorUI.isActive()) {
/* 111 */             screenX += EditorUI.frameX + EditorUI.frameWidth * reference.pivotX;
/* 112 */             screenY += EditorUI.frameY + EditorUI.frameHeight * reference.pivotY;
/*     */           } else {
/* 114 */             screenX += viewport.getSizeX() * reference.pivotX;
/* 115 */             screenY += viewport.getSizeY() * reference.pivotY;
/*     */           } 
/* 117 */           ImGui.setNextWindowPos(screenX, screenY, 1, reference.pivotX, reference.pivotY);
/*     */         } 
/*     */         
/* 120 */         if (reference.opacity[0] < 0.99F) {
/* 121 */           int col = ImGui.getColorU32(2);
/* 122 */           int opacity = col >> 24 & 0xFF;
/* 123 */           opacity *= (int)(255.0F * reference.opacity[0]);
/* 124 */           opacity /= 255;
/* 125 */           col &= 0xFFFFFF;
/* 126 */           col |= opacity << 24;
/* 127 */           ImGuiHelper.pushStyleColor(2, col);
/*     */         } 
/* 129 */         boolean visible = ImGui.begin("##Reference" + String.valueOf(reference.uuid), flags);
/* 130 */         if (reference.opacity[0] < 0.99F) {
/* 131 */           ImGuiHelper.popStyleColor();
/*     */         }
/*     */         
/* 134 */         if (visible) {
/* 135 */           float windowWidth = ImGui.getWindowWidth();
/* 136 */           float windowHeight = windowWidth / nativeImage.method_4307() * nativeImage.method_4323();
/* 137 */           ImGui.setWindowSize(windowWidth, windowHeight);
/*     */           
/* 139 */           ImVec2 windowPos = ImGui.getWindowPos();
/*     */           
/* 141 */           if (EditorUI.isActive()) {
/* 142 */             if (windowPos.x + windowWidth / 2.0F < EditorUI.frameX + EditorUI.frameWidth / 2.0F) {
/* 143 */               reference.pivotX = 0.0F;
/*     */             } else {
/* 145 */               reference.pivotX = 1.0F;
/*     */             } 
/* 147 */             if (windowPos.y + windowHeight / 2.0F < EditorUI.frameY + EditorUI.frameHeight / 2.0F) {
/* 148 */               reference.pivotY = 0.0F;
/*     */             } else {
/* 150 */               reference.pivotY = 1.0F;
/*     */             } 
/* 152 */             reference.cornerX = windowPos.x + windowWidth * reference.pivotX - EditorUI.frameX + EditorUI.frameWidth * reference.pivotX;
/* 153 */             reference.cornerY = windowPos.y + windowHeight * reference.pivotY - EditorUI.frameY + EditorUI.frameHeight * reference.pivotY;
/* 154 */             reference.hasCalculatedCorner = true;
/*     */           } 
/*     */           
/* 157 */           reference.lastWidth = windowWidth;
/*     */           
/* 159 */           float availX = ImGui.getContentRegionAvailX();
/* 160 */           float availY = ImGui.getContentRegionAvailY();
/*     */           
/* 162 */           ImGui.image((new AxiomGpuTexture(reference.texture.method_4624())).glId(), availX, availY, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, reference.opacity[0]);
/*     */           
/* 164 */           String popupName = "##EditProperties" + String.valueOf(reference.uuid);
/*     */           
/* 166 */           if (ImGui.isItemClicked(1)) {
/* 167 */             ImGui.openPopup(popupName);
/*     */           }
/*     */           
/* 170 */           if (ImGui.isPopupOpen(popupName)) {
/* 171 */             boolean borderless = reference.borderless;
/* 172 */             if (borderless) {
/* 173 */               ImGuiHelper.popStyleVar();
/*     */             }
/* 175 */             if (ImGui.beginPopup(popupName)) {
/* 176 */               if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.reference_image.close_window"))) {
/* 177 */                 EditorUI.deferredClose((AutoCloseable)((Reference)references.remove(i)).texture);
/* 178 */                 i--;
/*     */               } 
/* 180 */               if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.reference_image.set_filtering_nearest"))) {
/* 181 */                 GlStateManager._bindTexture((new AxiomGpuTexture(reference.texture.method_4624())).glId());
/* 182 */                 GL11.glTexParameteri(3553, 10241, 9728);
/* 183 */                 GL11.glTexParameteri(3553, 10240, 9728);
/*     */               } 
/* 185 */               if (ImGui.menuItem(AxiomI18n.get("axiom.editorui.reference_image.set_filtering_linear"))) {
/* 186 */                 GlStateManager._bindTexture((new AxiomGpuTexture(reference.texture.method_4624())).glId());
/* 187 */                 GL11.glTexParameteri(3553, 10241, 9729);
/* 188 */                 GL11.glTexParameteri(3553, 10240, 9729);
/* 189 */                 GL11.glTexParameteri(3553, 10242, 33071);
/* 190 */                 GL11.glTexParameteri(3553, 10243, 33071);
/*     */               } 
/* 192 */               if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.reference_image.show_in_game_ui"), reference.showInGameUI)) {
/* 193 */                 reference.showInGameUI = !reference.showInGameUI;
/* 194 */                 defaultShowInGameUi = reference.showInGameUI;
/*     */               } 
/* 196 */               if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.reference_image.borderless"), reference.borderless)) {
/* 197 */                 reference.borderless = !reference.borderless;
/* 198 */                 defaultBorderless = reference.borderless;
/*     */               } 
/* 200 */               ImGui.sliderFloat("Opacity", reference.opacity, 0.0F, 1.0F);
/* 201 */               ImGui.endPopup();
/*     */             } 
/* 203 */             if (borderless) {
/* 204 */               ImGuiHelper.pushStyleVar(2, 0.0F, 0.0F);
/*     */             }
/*     */           } 
/*     */         } else {
/* 208 */           EditorUI.deferredClose((AutoCloseable)((Reference)references.remove(i)).texture);
/* 209 */           i--;
/*     */         } 
/* 211 */         ImGui.end();
/*     */         
/* 213 */         ImGui.popID();
/*     */       } 
/*     */     } 
/* 216 */     if (lastBorderless)
/* 217 */       ImGuiHelper.popStyleVar(); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\ImageReferenceWindows.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */