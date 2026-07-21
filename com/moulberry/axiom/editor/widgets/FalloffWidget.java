/*     */ package com.moulberry.axiom.editor.widgets;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.funcinterfaces.BiIntConsumer;
/*     */ import com.moulberry.axiom.rasterization.Rasterization2D;
/*     */ import com.moulberry.axiom.utils.ColourUtils;
/*     */ import imgui.ImGui;
/*     */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_1043;
/*     */ import net.minecraft.class_2487;
/*     */ import org.joml.Vector2i;
/*     */ 
/*     */ public class FalloffWidget {
/*     */   static {
/*  19 */     falloffFunctions = new FloatUnaryOperator[] { x -> 1.0F, x -> (float)Math.sqrt((1.0F - x * x)), x -> 1.0F - x, x -> 1.0F - x * x * x * x, x -> (x < 0.5D) ? (1.0F - 2.0F * x * x) : ((float)Math.pow((-2.0F * x + 2.0F), 2.0D) / 2.0F), x -> (1.0F - x) * (1.0F - x) * (1.0F - x) };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final FloatUnaryOperator[] falloffFunctions;
/*     */ 
/*     */   
/*  28 */   private final class_1043[] falloffDisplay = new class_1043[6];
/*  29 */   private int falloff = 1;
/*     */   
/*     */   public FloatUnaryOperator getFalloffFunction() {
/*  32 */     return falloffFunctions[this.falloff];
/*     */   }
/*     */   
/*     */   public void unload() {
/*  36 */     for (int i = 0; i < 6; i++) {
/*  37 */       class_1043 falloffDisplay = this.falloffDisplay[i];
/*  38 */       if (falloffDisplay != null) {
/*  39 */         falloffDisplay.close();
/*  40 */         this.falloffDisplay[i] = null;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean displayImgui() {
/*  46 */     int sizeH = (int)((256.0F * EditorUI.getUiScale() - ImGui.getStyle().getItemSpacingX() * 2.0F - ImGui.getStyle().getFramePaddingX() * 6.0F) / 3.0F);
/*  47 */     int sizeV = (int)(37.0F * EditorUI.getUiScale());
/*     */     
/*  49 */     uploadFalloffPreviews(sizeH, sizeV);
/*     */     
/*  51 */     boolean changed = false;
/*     */     
/*  53 */     for (int i = 0; i < 6; i++) {
/*  54 */       boolean selected = (this.falloff == i);
/*     */       
/*  56 */       if (selected) {
/*  57 */         ImGuiHelper.pushStyleColor(21, ImGui.getColorU32(23));
/*     */       }
/*  59 */       if (ImGui.imageButton((new AxiomGpuTexture(this.falloffDisplay[i].method_4624())).glId(), sizeH, sizeV) && !selected) {
/*  60 */         this.falloff = i;
/*  61 */         changed = true;
/*     */       } 
/*  63 */       if (selected) {
/*  64 */         ImGuiHelper.popStyleColor();
/*     */       }
/*  66 */       if (i % 3 != 2) {
/*  67 */         ImGui.sameLine();
/*     */       }
/*     */     } 
/*     */     
/*  71 */     return changed;
/*     */   }
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/*  75 */     tag.method_10569("FalloffType", this.falloff);
/*     */   }
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/*  79 */     this.falloff = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "FalloffType", 1);
/*     */   }
/*     */   
/*     */   private void uploadFalloffPreviews(int width, int height) {
/*  83 */     for (int i = 0; i < 6; i++) {
/*     */       class_1011 pixels;
/*  85 */       class_1043 dynamicTexture = this.falloffDisplay[i];
/*  86 */       if (dynamicTexture != null) {
/*  87 */         dynamicTexture.close();
/*     */       }
/*     */       
/*  90 */       if (dynamicTexture == null) {
/*  91 */         dynamicTexture = VersionUtilsClient.helperCreateNewWithSizeDynamicTexture((String)null, width, height, true);
/*  92 */         pixels = dynamicTexture.method_4525();
/*  93 */         this.falloffDisplay[i] = dynamicTexture;
/*     */       } else {
/*  95 */         class_1011 oldPixels = dynamicTexture.method_4525();
/*  96 */         if (oldPixels == null || oldPixels.method_4307() != width || oldPixels.method_4323() != height) {
/*  97 */           dynamicTexture.close();
/*  98 */           dynamicTexture = VersionUtilsClient.helperCreateNewWithSizeDynamicTexture((String)null, width, height, true);
/*  99 */           pixels = dynamicTexture.method_4525();
/* 100 */           this.falloffDisplay[i] = dynamicTexture;
/*     */         } else {
/*     */           continue;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 107 */       if (pixels != null) {
/* 108 */         FloatUnaryOperator operator = falloffFunctions[i];
/*     */         
/* 110 */         int windowBg = ImGui.getColorU32(2);
/* 111 */         for (int x = 0; x < width; x++) {
/* 112 */           for (int y = 0; y < height; y++) {
/* 113 */             pixels.method_61941(x, y, ColourUtils.abgrToArgb(windowBg));
/*     */           }
/*     */         } 
/*     */         
/* 117 */         BiIntConsumer consumer = (x, y) -> {
/*     */             for (int xo = -1; xo <= 1; xo++) {
/*     */               for (int yo = -1; yo <= 1; yo++) {
/*     */                 int radiusSq = xo * xo + yo * yo;
/*     */                 
/*     */                 if (radiusSq <= 1) {
/*     */                   int nx = x + xo;
/*     */                   
/*     */                   int ny = y + yo;
/*     */                   if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
/*     */                     int existing = pixels.method_61940(nx, ny);
/*     */                     int alpha = 255 - radiusSq * 255 / 2;
/*     */                     int result = ColourUtils.blendARGB(existing, alpha << 24 | 0xFFFFFF);
/*     */                     pixels.method_61941(nx, ny, result);
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           };
/* 136 */         float lastH = (1.0F - operator.apply(1.0F)) * (height - 3) + 1.0F;
/* 137 */         for (int j = 2; j < width - 1; j++) {
/* 138 */           float xf = (j - 1) / (width - 3);
/* 139 */           float h = (1.0F - operator.apply(Math.abs(2.0F * xf - 1.0F))) * (height - 3) + 1.0F;
/* 140 */           if (j == 2) {
/* 141 */             Rasterization2D.bresenham(new Vector2i(j - 1, Math.round(lastH)), new Vector2i(j, Math.round(h)), consumer, false);
/*     */           } else {
/* 143 */             Rasterization2D.bresenhamSkipFrom(new Vector2i(j - 1, Math.round(lastH)), new Vector2i(j, Math.round(h)), consumer, false);
/*     */           } 
/* 145 */           lastH = h;
/*     */         } 
/*     */         
/* 148 */         dynamicTexture.method_4524();
/*     */       } 
/*     */       continue;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\FalloffWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */