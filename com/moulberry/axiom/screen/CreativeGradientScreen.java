/*     */ package com.moulberry.axiom.screen;
/*     */ 
/*     */ import com.moulberry.axiom.Dummy;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.block_maps.BlockColourMap;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.hooks.CreativeModeInventoryScreenExt;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.tools.gradient_painter.GradientPainterTool;
/*     */ import com.moulberry.axiom.tools.painter.PainterTool;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.fabricmc.api.EnvType;
/*     */ import net.fabricmc.api.Environment;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1263;
/*     */ import net.minecraft.class_1277;
/*     */ import net.minecraft.class_1657;
/*     */ import net.minecraft.class_1661;
/*     */ import net.minecraft.class_1703;
/*     */ import net.minecraft.class_1713;
/*     */ import net.minecraft.class_1723;
/*     */ import net.minecraft.class_1735;
/*     */ import net.minecraft.class_1761;
/*     */ import net.minecraft.class_1799;
/*     */ import net.minecraft.class_1802;
/*     */ import net.minecraft.class_1935;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2371;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_364;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_465;
/*     */ import net.minecraft.class_481;
/*     */ import net.minecraft.class_490;
/*     */ import net.minecraft.class_5244;
/*     */ import net.minecraft.class_5250;
/*     */ import net.minecraft.class_5916;
/*     */ import net.minecraft.class_746;
/*     */ import net.minecraft.class_7706;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CreativeGradientScreen
/*     */   extends class_465<CreativeGradientScreen.ItemPickerMenu>
/*     */ {
/*  62 */   private static final class_1277 CONTAINER = new class_1277(18);
/*  63 */   private static final int[] GRADIENT_REFRESH_COUNT = new int[] { -1, -1, -1, -1, -1, -1, -1, -1, -1 };
/*     */   
/*  65 */   private static final class_2960 BACKGROUND_TEXTURE = class_2960.method_60655("axiom", "textures/gui/creative_tab_gradient_helper.png");
/*  66 */   private static final class_2960 INSET_CREATIVE_COLOUR_FLAG = class_2960.method_60654("axiom:inset_creative_colour_flag_toggle");
/*  67 */   private static final class_2960 CREATIVE_GRADIENT_REFRESH = class_2960.method_60654("axiom:creative_gradient_refresh");
/*  68 */   private static final class_1799 COPY_BUTTON_ICON = new class_1799((class_1935)class_1802.field_8674);
/*  69 */   private static final class_1799 GRADIENT_PAINTER_ICON = new class_1799((class_1935)class_1802.field_8318);
/*  70 */   private static final class_1799 GRADIENT_BRUSH_ICON = new class_1799((class_1935)class_1802.field_42716);
/*     */   
/*     */   private final class_481 creativeScreen;
/*     */   private boolean blockTakenFromGradientInput = false;
/*     */   private boolean isHoveringRefresh = false;
/*     */   
/*     */   public CreativeGradientScreen(class_746 localPlayer, class_481 creativeScreen) {
/*  77 */     super(new ItemPickerMenu((class_1657)localPlayer), localPlayer.method_31548(), class_5244.field_39003);
/*     */     
/*  79 */     localPlayer.field_7512 = this.field_2797;
/*  80 */     this.creativeScreen = creativeScreen;
/*  81 */     this.field_2779 = 136;
/*  82 */     this.field_2792 = 195;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_25426() {
/*  87 */     if (this.field_22787 != null && !this.field_22787.field_1724.method_56992()) {
/*  88 */       this.field_22787.method_1507((class_437)new class_490((class_1657)this.field_22787.field_1724));
/*     */       
/*     */       return;
/*     */     } 
/*  92 */     super.method_25426();
/*  93 */     this.creativeScreen.method_25423(this.field_22787, this.field_22789, this.field_22790);
/*     */     
/*  95 */     method_37063((class_364)new CustomCreativeTabButton(this.field_2776 - 36, this.field_2800 + 30, 26, 26, (class_2561)class_2561.method_43470("Colour Picker"), new class_1799((class_1935)class_1802.field_8192), () -> class_310.method_1551().method_1507((class_437)new CreativeColourScreen(this.field_22787.field_1724, this.creativeScreen))));
/*     */ 
/*     */ 
/*     */     
/*  99 */     CustomCreativeTabButton button = new CustomCreativeTabButton(this.field_2776 - 36, this.field_2800 + 30 + 36, 26, 26, (class_2561)class_2561.method_43470("Gradient Helper"), new class_1799((class_1935)class_1802.field_42716), () -> class_310.method_1551().method_1507((class_437)new CreativeGradientScreen(this.field_22787.field_1724, this.creativeScreen)));
/*     */ 
/*     */     
/* 102 */     button.field_22763 = false;
/* 103 */     method_37063((class_364)button);
/*     */   }
/*     */   
/*     */   public void method_25410(class_310 minecraft, int width, int height) {
/* 107 */     method_25423(minecraft, width, height);
/*     */   }
/*     */   
/*     */   private void updateGradient(boolean resetRefreshCount) {
/* 111 */     if (resetRefreshCount) {
/* 112 */       Arrays.fill(GRADIENT_REFRESH_COUNT, -1);
/*     */     }
/*     */     
/* 115 */     CustomBlock from = null;
/* 116 */     int fromIndex = -1;
/*     */     
/* 118 */     for (int i = 9; i < 18; i++) {
/* 119 */       CONTAINER.method_5447(i, class_1799.field_8037);
/*     */     }
/*     */     
/* 122 */     double[][] labForBlocks = new double[9][];
/* 123 */     CustomBlock[] originalBlocksWithoutRefresh = new CustomBlock[9];
/*     */     
/* 125 */     for (int index = 0; index < 9; index++) {
/* 126 */       class_1799 itemStack = CONTAINER.method_5438(index);
/* 127 */       CustomBlock block = ServerCustomBlocks.getFromItemStack(itemStack);
/* 128 */       if (block != class_2246.field_10124) {
/* 129 */         CONTAINER.method_5447(index + 9, itemStack);
/* 130 */         originalBlocksWithoutRefresh[index] = block;
/*     */         
/* 132 */         if (from != null) {
/*     */           
/* 134 */           int gradientSteps = index - fromIndex - 1;
/*     */           
/* 136 */           double[] fromLab = BlockColourMap.getLab(from);
/* 137 */           double[] toLab = BlockColourMap.getLab(block);
/*     */           
/* 139 */           if (fromLab != null && toLab != null) {
/* 140 */             for (int step = 0; step < gradientSteps; step++) {
/* 141 */               class_2680 targetBlock; float partial = (step + 1) / (gradientSteps + 1);
/*     */               
/* 143 */               double l = fromLab[0] + (toLab[0] - fromLab[0]) * partial;
/* 144 */               double a = fromLab[1] + (toLab[1] - fromLab[1]) * partial;
/* 145 */               double b = fromLab[2] + (toLab[2] - fromLab[2]) * partial;
/*     */ 
/*     */ 
/*     */               
/* 149 */               int gradientIndex = fromIndex + step + 1;
/* 150 */               int refreshCount = GRADIENT_REFRESH_COUNT[gradientIndex];
/* 151 */               if (refreshCount > 0) {
/* 152 */                 List<class_2680> targetBlocks = BlockColourMap.getNearestLabN(l, a, b, CreativeColourScreen.currentFlags, refreshCount + 1);
/* 153 */                 targetBlock = targetBlocks.get(0);
/* 154 */                 originalBlocksWithoutRefresh[gradientIndex] = ServerCustomBlocks.getCustomOrVanillaStateFor(targetBlocks.get(targetBlocks.size() - 1)).getCustomBlock();
/*     */               } else {
/* 156 */                 targetBlock = BlockColourMap.getNearestLab(l, a, b, CreativeColourScreen.currentFlags);
/* 157 */                 originalBlocksWithoutRefresh[gradientIndex] = ServerCustomBlocks.getCustomOrVanillaStateFor(targetBlock).getCustomBlock();
/*     */               } 
/*     */               
/* 160 */               (new double[3])[0] = l; (new double[3])[1] = a; (new double[3])[2] = b; labForBlocks[gradientIndex] = new double[3];
/* 161 */               CONTAINER.method_5447(gradientIndex + 9, ServerCustomBlocks.getCustomOrVanillaStateFor(targetBlock).getCustomBlock().axiom$asItemStack());
/*     */               
/* 163 */               if (GRADIENT_REFRESH_COUNT[gradientIndex] < 0) {
/* 164 */                 GRADIENT_REFRESH_COUNT[gradientIndex] = 0;
/*     */               }
/*     */             } 
/*     */           }
/*     */         } 
/*     */         
/* 170 */         from = block;
/* 171 */         fromIndex = index;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 176 */     for (int j = 1; j < 8; j++) {
/* 177 */       double[] lab = labForBlocks[j];
/* 178 */       if (lab != null) {
/*     */ 
/*     */ 
/*     */         
/* 182 */         CustomBlock block = originalBlocksWithoutRefresh[j];
/* 183 */         if (block != class_2246.field_10124) {
/*     */ 
/*     */ 
/*     */           
/* 187 */           CustomBlock leftBlock = originalBlocksWithoutRefresh[j - 1];
/* 188 */           if (leftBlock != class_2246.field_10124) {
/*     */ 
/*     */ 
/*     */             
/* 192 */             CustomBlock rightBlock = originalBlocksWithoutRefresh[j + 1];
/* 193 */             if (rightBlock != class_2246.field_10124)
/*     */             {
/*     */ 
/*     */               
/* 197 */               if (leftBlock != rightBlock)
/*     */               {
/*     */ 
/*     */ 
/*     */                 
/* 202 */                 if (block == leftBlock || block == rightBlock) {
/*     */ 
/*     */ 
/*     */                   
/* 206 */                   List<class_2680> targetBlocks = BlockColourMap.getNearestLabN(lab[0], lab[1], lab[2], CreativeColourScreen.currentFlags, 2);
/* 207 */                   CustomBlock targetBlock = ServerCustomBlocks.getCustomOrVanillaStateFor(targetBlocks.get(0)).getCustomBlock();
/*     */                   
/* 209 */                   if (targetBlock != leftBlock && targetBlock != rightBlock) {
/*     */                     
/* 211 */                     originalBlocksWithoutRefresh[j] = targetBlock;
/*     */                     
/* 213 */                     if (GRADIENT_REFRESH_COUNT[j] == 0) {
/*     */                       
/* 215 */                       CONTAINER.method_5447(j + 9, targetBlock.axiom$asItemStack());
/* 216 */                       GRADIENT_REFRESH_COUNT[j] = 1;
/*     */                     } 
/*     */                   } 
/*     */                 }  }  } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }  } public boolean method_25404(int i, int j, int k) {
/* 224 */     if (this.field_22787.field_1690.field_1890.method_1417(i, j)) {
/* 225 */       ((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$selectTab(class_7706.method_47344());
/* 226 */       this.field_22787.method_1507((class_437)this.creativeScreen);
/* 227 */       return true;
/*     */     } 
/* 229 */     return super.method_25404(i, j, k);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void method_2389(class_332 guiGraphics, float partialTick, int mouseX, int mouseY) {
/* 235 */     for (class_1761 creativeModeTab : class_7706.method_47335()) {
/* 236 */       ((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$renderTabButton(guiGraphics, creativeModeTab, true);
/*     */     }
/*     */     
/* 239 */     guiGraphics.method_25290(VersionUtilsClient.pipelineToLegacyFunction(Dummy.GUI_TEXTURED), BACKGROUND_TEXTURE, this.field_2776, this.field_2800, 0.0F, 0.0F, this.field_2792, this.field_2779, 256, 256);
/*     */     
/* 241 */     guiGraphics.method_51445(COPY_BUTTON_ICON, this.field_2776 + 173, this.field_2800 + 90);
/* 242 */     guiGraphics.method_51445(GRADIENT_PAINTER_ICON, this.field_2776 + 173, this.field_2800 + 72);
/* 243 */     guiGraphics.method_51445(GRADIENT_BRUSH_ICON, this.field_2776 + 173, this.field_2800 + 54);
/*     */     
/* 245 */     if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_FULL_CUBE) != 0) {
/* 246 */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, INSET_CREATIVE_COLOUR_FLAG, this.field_2776 + 116, this.field_2800 + 39, 12, 12);
/*     */     }
/* 248 */     if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_SOLID) != 0) {
/* 249 */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, INSET_CREATIVE_COLOUR_FLAG, this.field_2776 + 130, this.field_2800 + 39, 12, 12);
/*     */     }
/* 251 */     if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_OPAQUE) != 0) {
/* 252 */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, INSET_CREATIVE_COLOUR_FLAG, this.field_2776 + 144, this.field_2800 + 39, 12, 12);
/*     */     }
/* 254 */     if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_SAME_TEXTURE) != 0) {
/* 255 */       VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, INSET_CREATIVE_COLOUR_FLAG, this.field_2776 + 158, this.field_2800 + 39, 12, 12);
/*     */     }
/* 257 */     guiGraphics.method_25300(this.field_22793, "F", this.field_2776 + 122, this.field_2800 + 41, -1);
/* 258 */     guiGraphics.method_25300(this.field_22793, "S", this.field_2776 + 136, this.field_2800 + 41, -1);
/* 259 */     guiGraphics.method_25300(this.field_22793, "O", this.field_2776 + 150, this.field_2800 + 41, -1);
/* 260 */     guiGraphics.method_25300(this.field_22793, "T", this.field_2776 + 164, this.field_2800 + 41, -1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_2388(class_332 guiGraphics, int i, int j) {
/* 265 */     guiGraphics.method_51433(this.field_22793, "Gradient Helper", 8, 6, -12566464, false);
/* 266 */     guiGraphics.method_51433(this.field_22793, "Inputs", 8, 42, -12566464, false);
/* 267 */     guiGraphics.method_51433(this.field_22793, "Outputs", 8, 78, -12566464, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean method_2378(int i, int j, int k, int l, double d, double e) {
/* 272 */     if (this.isHoveringRefresh) {
/* 273 */       return false;
/*     */     }
/* 275 */     return super.method_2378(i, j, k, l, d, e);
/*     */   }
/*     */ 
/*     */   
/*     */   public void method_25394(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) {
/* 280 */     this.isHoveringRefresh = false;
/*     */ 
/*     */ 
/*     */     
/* 284 */     for (int i = 0; i < 9; i++) {
/* 285 */       int refreshes = GRADIENT_REFRESH_COUNT[i];
/* 286 */       if (refreshes >= 0) {
/*     */ 
/*     */ 
/*     */         
/* 290 */         int x = this.field_2776 + 17 + 18 * i;
/* 291 */         int y = this.field_2800 + 100;
/*     */         
/* 293 */         if (mouseX >= x && mouseX <= x + 9 && mouseY >= y && mouseY <= y + 7) {
/* 294 */           this.isHoveringRefresh = true;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 299 */     super.method_25394(guiGraphics, mouseX, mouseY, partialTick);
/*     */ 
/*     */     
/* 302 */     class_4587 pose = guiGraphics.method_51448();
/* 303 */     pose.method_22903();
/* 304 */     pose.method_46416(0.0F, 0.0F, 266.0F);
/*     */     
/* 306 */     for (int j = 0; j < 9; j++) {
/* 307 */       int refreshes = GRADIENT_REFRESH_COUNT[j];
/* 308 */       if (refreshes >= 0) {
/*     */ 
/*     */ 
/*     */         
/* 312 */         int x = this.field_2776 + 17 + 18 * j;
/* 313 */         int y = this.field_2800 + 100;
/*     */         
/* 315 */         if (refreshes >= 32) {
/* 316 */           VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, CREATIVE_GRADIENT_REFRESH, x, y, 9, 7, -8355712);
/*     */         } else {
/* 318 */           VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, CREATIVE_GRADIENT_REFRESH, x, y, 9, 7);
/*     */         } 
/*     */         
/* 321 */         if (this.isHoveringRefresh && mouseX >= x && mouseX <= x + 9 && mouseY >= y && mouseY <= y + 7) {
/* 322 */           List<class_2561> lines = List.of(
/* 323 */               (refreshes >= 32) ? class_2561.method_43470("Refresh (32) (Max)") : ((refreshes == 0) ? class_2561.method_43470("Refresh") : class_2561.method_43470("Refresh (" + refreshes + ")")), 
/* 324 */               class_2561.method_43470("Left Click - Next Block"), 
/* 325 */               class_2561.method_43470("Right Click - Previous Block"));
/*     */           
/* 327 */           guiGraphics.method_64038(this.field_22793, lines, Optional.empty(), mouseX, mouseY);
/*     */         } 
/*     */       } 
/*     */     } 
/* 331 */     pose.method_22909();
/*     */ 
/*     */     
/* 334 */     if (this.isHoveringRefresh) {
/*     */       return;
/*     */     }
/*     */     
/* 338 */     if (mouseY >= this.field_2800 + 39 && mouseY <= this.field_2800 + 51) {
/* 339 */       if (mouseX >= this.field_2776 + 116 && mouseX <= this.field_2776 + 128) {
/*     */         class_5250 class_5250;
/* 341 */         if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_FULL_CUBE) != 0) {
/* 342 */           class_5250 = class_2561.method_43470("[Enabled]").method_27692(class_124.field_1060);
/*     */         } else {
/* 344 */           class_5250 = class_2561.method_43470("[Disabled]").method_27692(class_124.field_1061);
/*     */         } 
/* 346 */         guiGraphics.method_64038(this.field_22793, List.of(
/* 347 */               class_2561.method_43470("Full Cube").method_27692(class_124.field_1054), 
/* 348 */               class_2561.method_43470("Must be a full 1x1x1 cube"), class_5250), 
/*     */             
/* 350 */             Optional.empty(), mouseX, mouseY); return;
/*     */       } 
/* 352 */       if (mouseX >= this.field_2776 + 130 && mouseX <= this.field_2776 + 142) {
/*     */         class_5250 class_5250;
/* 354 */         if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_SOLID) != 0) {
/* 355 */           class_5250 = class_2561.method_43470("[Enabled]").method_27692(class_124.field_1060);
/*     */         } else {
/* 357 */           class_5250 = class_2561.method_43470("[Disabled]").method_27692(class_124.field_1061);
/*     */         } 
/* 359 */         guiGraphics.method_64038(this.field_22793, List.of(
/* 360 */               class_2561.method_43470("Solid").method_27692(class_124.field_1054), 
/* 361 */               class_2561.method_43470("Must be collidable"), class_5250), 
/*     */             
/* 363 */             Optional.empty(), mouseX, mouseY); return;
/*     */       } 
/* 365 */       if (mouseX >= this.field_2776 + 144 && mouseX <= this.field_2776 + 156) {
/*     */         class_5250 class_5250;
/* 367 */         if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_OPAQUE) != 0) {
/* 368 */           class_5250 = class_2561.method_43470("[Enabled]").method_27692(class_124.field_1060);
/*     */         } else {
/* 370 */           class_5250 = class_2561.method_43470("[Disabled]").method_27692(class_124.field_1061);
/*     */         } 
/* 372 */         guiGraphics.method_64038(this.field_22793, List.of(
/* 373 */               class_2561.method_43470("Opaque").method_27692(class_124.field_1054), 
/* 374 */               class_2561.method_43470("Must not be transparent"), class_5250), 
/*     */             
/* 376 */             Optional.empty(), mouseX, mouseY); return;
/*     */       } 
/* 378 */       if (mouseX >= this.field_2776 + 158 && mouseX <= this.field_2776 + 170) {
/*     */         class_5250 class_5250;
/* 380 */         if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_SAME_TEXTURE) != 0) {
/* 381 */           class_5250 = class_2561.method_43470("[Enabled]").method_27692(class_124.field_1060);
/*     */         } else {
/* 383 */           class_5250 = class_2561.method_43470("[Disabled]").method_27692(class_124.field_1061);
/*     */         } 
/* 385 */         guiGraphics.method_64038(this.field_22793, List.of(
/* 386 */               class_2561.method_43470("Same Texture").method_27692(class_124.field_1054), 
/* 387 */               class_2561.method_43470("Must have the same texture on all sides"), class_5250), 
/*     */             
/* 389 */             Optional.empty(), mouseX, mouseY);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 394 */     for (class_1761 creativeModeTab : class_7706.method_47335()) {
/* 395 */       if (((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$checkTabHovering(guiGraphics, creativeModeTab, mouseX, mouseY)) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 400 */     if (mouseX >= this.field_2776 + 172 && mouseX <= this.field_2776 + 190 && mouseY >= this.field_2800 + 90 && mouseY <= this.field_2800 + 108) {
/* 401 */       guiGraphics.method_51438(this.field_22793, (class_2561)class_2561.method_43470("Copy to Hotbar"), mouseX, mouseY);
/*     */     }
/* 403 */     if (mouseX >= this.field_2776 + 172 && mouseX <= this.field_2776 + 190 && mouseY >= this.field_2800 + 72 && mouseY <= this.field_2800 + 90) {
/* 404 */       guiGraphics.method_51438(this.field_22793, (class_2561)class_2561.method_43470("Export to Editor Gradient Painter"), mouseX, mouseY);
/*     */     }
/* 406 */     if (mouseX >= this.field_2776 + 172 && mouseX <= this.field_2776 + 190 && mouseY >= this.field_2800 + 54 && mouseY <= this.field_2800 + 72) {
/* 407 */       guiGraphics.method_51438(this.field_22793, (class_2561)class_2561.method_43470("Export to Editor Gradient Brush"), mouseX, mouseY);
/*     */     }
/*     */     
/* 410 */     method_2380(guiGraphics, mouseX, mouseY);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25402(double mouseX, double mouseY, int mouseButton) {
/* 415 */     method_48267();
/*     */     
/* 417 */     if (mouseButton == 0 || mouseButton == 1) {
/* 418 */       int change = (mouseButton == 0) ? 1 : -1;
/*     */ 
/*     */       
/* 421 */       for (int i = 0; i < 9; i++) {
/* 422 */         int refreshes = GRADIENT_REFRESH_COUNT[i];
/* 423 */         if (refreshes >= 0 && refreshes + change >= 0 && refreshes + change <= 32) {
/*     */ 
/*     */ 
/*     */           
/* 427 */           int x = this.field_2776 + 17 + 18 * i;
/* 428 */           int y = this.field_2800 + 100;
/*     */           
/* 430 */           if (mouseX >= x && mouseX <= (x + 9) && mouseY >= y && mouseY <= (y + 7)) {
/* 431 */             GRADIENT_REFRESH_COUNT[i] = GRADIENT_REFRESH_COUNT[i] + change;
/* 432 */             updateGradient(false);
/* 433 */             return true;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 438 */     if (mouseButton == 0) {
/* 439 */       double relX = mouseX - this.field_2776;
/* 440 */       double relY = mouseY - this.field_2800;
/*     */       
/* 442 */       if (mouseY >= (this.field_2800 + 39) && mouseY <= (this.field_2800 + 51)) {
/* 443 */         if (mouseX >= (this.field_2776 + 116) && mouseX <= (this.field_2776 + 128)) {
/* 444 */           if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_FULL_CUBE) != 0) {
/* 445 */             CreativeColourScreen.currentFlags &= BlockColourMap.FLAG_FULL_CUBE ^ 0xFFFFFFFF;
/*     */           } else {
/* 447 */             CreativeColourScreen.currentFlags |= BlockColourMap.FLAG_FULL_CUBE;
/*     */           } 
/* 449 */           updateGradient(false);
/* 450 */           return true;
/* 451 */         }  if (mouseX >= (this.field_2776 + 130) && mouseX <= (this.field_2776 + 142)) {
/* 452 */           if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_SOLID) != 0) {
/* 453 */             CreativeColourScreen.currentFlags &= BlockColourMap.FLAG_SOLID ^ 0xFFFFFFFF;
/*     */           } else {
/* 455 */             CreativeColourScreen.currentFlags |= BlockColourMap.FLAG_SOLID;
/*     */           } 
/* 457 */           updateGradient(false);
/* 458 */           return true;
/* 459 */         }  if (mouseX >= (this.field_2776 + 144) && mouseX <= (this.field_2776 + 156)) {
/* 460 */           if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_OPAQUE) != 0) {
/* 461 */             CreativeColourScreen.currentFlags &= BlockColourMap.FLAG_OPAQUE ^ 0xFFFFFFFF;
/*     */           } else {
/* 463 */             CreativeColourScreen.currentFlags |= BlockColourMap.FLAG_OPAQUE;
/*     */           } 
/* 465 */           updateGradient(false);
/* 466 */           return true;
/* 467 */         }  if (mouseX >= (this.field_2776 + 158) && mouseX <= (this.field_2776 + 170)) {
/* 468 */           if ((CreativeColourScreen.currentFlags & BlockColourMap.FLAG_SAME_TEXTURE) != 0) {
/* 469 */             CreativeColourScreen.currentFlags &= BlockColourMap.FLAG_SAME_TEXTURE ^ 0xFFFFFFFF;
/*     */           } else {
/* 471 */             CreativeColourScreen.currentFlags |= BlockColourMap.FLAG_SAME_TEXTURE;
/*     */           } 
/* 473 */           updateGradient(false);
/* 474 */           return true;
/*     */         } 
/*     */       } 
/*     */       
/* 478 */       for (class_1761 creativeModeTab : class_7706.method_47335()) {
/* 479 */         if (((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$checkTabClicked(creativeModeTab, relX, relY)) {
/* 480 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 484 */       if (mouseX >= (this.field_2776 + 172) && mouseX <= (this.field_2776 + 190)) {
/* 485 */         if (mouseY >= (this.field_2800 + 90) && mouseY <= (this.field_2800 + 108)) {
/*     */           
/* 487 */           for (int index = 0; index < 9; index++) {
/* 488 */             class_1799 itemStack = CONTAINER.method_5438(index + 9);
/* 489 */             this.field_22787.field_1724.method_31548().method_5447(index, itemStack);
/* 490 */             this.field_22787.field_1761.method_2909(itemStack, 36 + index);
/*     */           } 
/* 492 */           return true;
/* 493 */         }  if (mouseY >= (this.field_2800 + 72) && mouseY <= (this.field_2800 + 90)) {
/*     */           
/* 495 */           class_310.method_1551().method_1507(null);
/* 496 */           EditorUI.enable();
/* 497 */           ToolManager.setToolSelected(true);
/* 498 */           ToolManager.setTool(GradientPainterTool.class);
/* 499 */           Tool tool = ToolManager.getCurrentTool(); if (tool instanceof GradientPainterTool) { GradientPainterTool gradientPainterTool = (GradientPainterTool)tool;
/* 500 */             List<CustomBlockState> blocks = new ArrayList<>();
/*     */             
/* 502 */             for (int index = 0; index < 9; index++) {
/* 503 */               class_1799 itemStack = CONTAINER.method_5438(index + 9);
/* 504 */               if (!itemStack.method_7960()) {
/* 505 */                 blocks.add(ServerCustomBlocks.getFromItemStack(itemStack).axiom$defaultCustomState());
/*     */               }
/*     */             } 
/*     */             
/* 509 */             gradientPainterTool.setBlocks(blocks); }
/*     */           
/* 511 */           return true;
/* 512 */         }  if (mouseY >= (this.field_2800 + 54) && mouseY <= (this.field_2800 + 72)) {
/*     */           
/* 514 */           class_310.method_1551().method_1507(null);
/* 515 */           EditorUI.enable();
/* 516 */           ToolManager.setToolSelected(true);
/* 517 */           ToolManager.setTool(PainterTool.class);
/* 518 */           Tool tool = ToolManager.getCurrentTool(); if (tool instanceof PainterTool) { PainterTool painterTool = (PainterTool)tool;
/* 519 */             List<CustomBlockState> blocks = new ArrayList<>();
/*     */             
/* 521 */             for (int index = 0; index < 9; index++) {
/* 522 */               class_1799 itemStack = CONTAINER.method_5438(index + 9);
/* 523 */               if (!itemStack.method_7960()) {
/* 524 */                 blocks.add(ServerCustomBlocks.getFromItemStack(itemStack).axiom$defaultCustomState());
/*     */               }
/*     */             } 
/*     */             
/* 528 */             painterTool.setGradientBlocks(blocks); }
/*     */           
/* 530 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 535 */     return super.method_25402(mouseX, mouseY, mouseButton);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean method_25406(double mouseX, double mouseY, int mouseButton) {
/* 540 */     if (mouseButton == 0) {
/* 541 */       double relX = mouseX - this.field_2776;
/* 542 */       double relY = mouseY - this.field_2800;
/*     */       
/* 544 */       for (class_1761 creativeModeTab : class_7706.method_47335()) {
/* 545 */         if (((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$checkTabClicked(creativeModeTab, relX, relY)) {
/* 546 */           ((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$selectTab(creativeModeTab);
/* 547 */           class_310.method_1551().method_1507((class_437)this.creativeScreen);
/* 548 */           return true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 553 */     return super.method_25406(mouseX, mouseY, mouseButton);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void method_2383(@Nullable class_1735 slot, int i, int j, class_1713 clickType) {
/* 558 */     boolean isShiftClick = (clickType == class_1713.field_7794);
/* 559 */     clickType = (i == -999 && clickType == class_1713.field_7790) ? class_1713.field_7795 : clickType;
/*     */     
/* 561 */     boolean wasTakenFromGradientInput = this.blockTakenFromGradientInput;
/* 562 */     this.blockTakenFromGradientInput = false;
/*     */     
/* 564 */     if (slot == null && clickType != class_1713.field_7789) {
/* 565 */       ((ItemPickerMenu)this.field_2797).method_34254(class_1799.field_8037);
/*     */       
/*     */       return;
/*     */     } 
/* 569 */     if (slot != null && !slot.method_7674((class_1657)this.field_22787.field_1724)) {
/*     */       return;
/*     */     }
/*     */     
/* 573 */     if (slot == ((ItemPickerMenu)this.field_2797).destroyItemSlot && isShiftClick) {
/* 574 */       for (int slotIndex = 0; slotIndex < this.field_22787.field_1724.field_7498.method_7602().size(); slotIndex++) {
/* 575 */         if (class_1723.method_36211(slotIndex)) {
/*     */ 
/*     */           
/* 578 */           this.field_22787.field_1724.field_7498.method_7611(slotIndex).method_7673(class_1799.field_8037);
/* 579 */           this.field_22787.field_1761.method_2909(class_1799.field_8037, slotIndex);
/*     */         } 
/*     */       } 
/*     */       return;
/*     */     } 
/* 584 */     if (slot == ((ItemPickerMenu)this.field_2797).destroyItemSlot) {
/* 585 */       ((ItemPickerMenu)this.field_2797).method_34254(class_1799.field_8037);
/*     */       
/*     */       return;
/*     */     } 
/* 589 */     if (clickType != class_1713.field_7789 && slot.field_7871 == CONTAINER) {
/* 590 */       class_1799 carried = ((ItemPickerMenu)this.field_2797).method_34255();
/* 591 */       class_1799 target = slot.method_7677();
/* 592 */       if (clickType == class_1713.field_7791) {
/* 593 */         if (!target.method_7960()) {
/* 594 */           this.field_22787.field_1724.method_31548().method_5447(j, target.method_46651(target.method_7914()));
/* 595 */           ((ItemPickerMenu)this.field_2797).method_7623();
/* 596 */           this.field_22787.field_1724.field_7498.method_7623();
/*     */         } 
/*     */         
/*     */         return;
/*     */       } 
/* 601 */       if (clickType == class_1713.field_7796) {
/* 602 */         if (((ItemPickerMenu)this.field_2797).method_34255().method_7960() && slot.method_7681()) {
/* 603 */           class_1799 itemStack3 = slot.method_7677();
/* 604 */           ((ItemPickerMenu)this.field_2797).method_34254(itemStack3.method_46651(itemStack3.method_7914()));
/*     */         } 
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 610 */       if (!carried.method_7960() && !target.method_7960() && class_1799.method_31577(carried, target)) {
/* 611 */         if (slot.field_7874 < 9) {
/* 612 */           slot.method_7673(class_1799.field_8037);
/* 613 */           this.blockTakenFromGradientInput = wasTakenFromGradientInput;
/* 614 */           updateGradient(true);
/* 615 */         } else if (j == 0) {
/* 616 */           if (isShiftClick) {
/* 617 */             carried.method_7939(carried.method_7914());
/* 618 */           } else if (carried.method_7947() < carried.method_7914()) {
/* 619 */             carried.method_7933(1);
/*     */           } 
/*     */         } else {
/* 622 */           carried.method_7934(1);
/*     */         } 
/* 624 */       } else if (!target.method_7960() && carried.method_7960()) {
/* 625 */         if (slot.field_7874 < 9) {
/* 626 */           slot.method_7673(class_1799.field_8037);
/* 627 */           updateGradient(true);
/*     */           
/* 629 */           if (!isShiftClick) {
/* 630 */             this.blockTakenFromGradientInput = true;
/* 631 */             ((ItemPickerMenu)this.field_2797).method_34254(target.method_7972());
/*     */           } 
/*     */         } else {
/* 634 */           int count = isShiftClick ? target.method_7914() : target.method_7947();
/* 635 */           ((ItemPickerMenu)this.field_2797).method_34254(target.method_46651(count));
/*     */         } 
/* 637 */       } else if (j == 0) {
/* 638 */         if (slot.field_7874 < 9) {
/* 639 */           slot.method_7673(carried.method_46651(1));
/* 640 */           if (wasTakenFromGradientInput) {
/* 641 */             ((ItemPickerMenu)this.field_2797).method_34254(class_1799.field_8037);
/*     */           }
/* 643 */           if (carried.method_7909() != target.method_7909()) {
/* 644 */             updateGradient(true);
/*     */           }
/*     */         } else {
/* 647 */           ((ItemPickerMenu)this.field_2797).method_34254(class_1799.field_8037);
/*     */         } 
/* 649 */       } else if (!((ItemPickerMenu)this.field_2797).method_34255().method_7960()) {
/* 650 */         if (slot.field_7874 < 9) {
/* 651 */           slot.method_7673(carried.method_46651(1));
/* 652 */           if (wasTakenFromGradientInput) {
/* 653 */             ((ItemPickerMenu)this.field_2797).method_34254(class_1799.field_8037);
/*     */           }
/* 655 */           if (carried.method_7909() != target.method_7909()) {
/* 656 */             updateGradient(true);
/*     */           }
/*     */         } else {
/* 659 */           ((ItemPickerMenu)this.field_2797).method_34255().method_7934(1);
/*     */         } 
/*     */       } 
/* 662 */     } else if (this.field_2797 != null) {
/* 663 */       ((ItemPickerMenu)this.field_2797).method_7593((slot == null) ? i : slot.field_7874, j, clickType, (class_1657)this.field_22787.field_1724);
/* 664 */       ((ItemPickerMenu)this.field_2797).method_7623();
/* 665 */       this.field_22787.field_1724.field_7498.method_7623();
/*     */     } 
/*     */   }
/*     */   
/*     */   @Environment(EnvType.CLIENT)
/*     */   public static class ItemPickerMenu extends class_1703 {
/*     */     private final class_1703 inventoryMenu;
/*     */     private final class_1735 destroyItemSlot;
/*     */     
/*     */     public ItemPickerMenu(class_1657 player) {
/* 675 */       super(null, 0);
/* 676 */       this.inventoryMenu = (class_1703)player.field_7498;
/* 677 */       class_1661 inventory = player.method_31548();
/*     */       
/* 679 */       for (int i = 0; i < CreativeGradientScreen.CONTAINER.method_5439(); i++) {
/* 680 */         if (i < 9) {
/* 681 */           method_7621(new class_1735((class_1263)CreativeGradientScreen.CONTAINER, i, 9 + i * 18, 54));
/*     */         } else {
/* 683 */           method_7621(new class_1735((class_1263)CreativeGradientScreen.CONTAINER, i, 9 + (i - 9) * 18, 90));
/*     */         } 
/*     */       } 
/*     */       
/* 687 */       for (int k = 0; k < 9; k++) {
/* 688 */         method_7621(new class_1735((class_1263)inventory, k, 9 + k * 18, 112));
/*     */       }
/*     */       
/* 691 */       this.destroyItemSlot = new class_1735((class_1263)CreativeGradientScreen.CONTAINER, 999, 173, 112);
/* 692 */       method_7621(this.destroyItemSlot);
/*     */       
/* 694 */       method_34248(new class_5916()
/*     */           {
/*     */             public void method_34263(class_1703 abstractContainerMenu, class_2371<class_1799> nonNullList, class_1799 itemStack, int[] is) {}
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void method_34261(class_1703 abstractContainerMenu, int index, class_1799 itemStack) {
/* 718 */               if (index >= CreativeGradientScreen.CONTAINER.method_5439() && index < CreativeGradientScreen.CONTAINER.method_5439() + 9) {
/* 719 */                 (class_310.method_1551()).field_1761.method_2909(itemStack, 36 + index - CreativeGradientScreen.CONTAINER.method_5439());
/*     */               }
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void method_34262(class_1703 abstractContainerMenu, class_1799 itemStack) {}
/*     */ 
/*     */ 
/*     */             
/*     */             public void method_34260(class_1703 abstractContainerMenu, int i, int j) {}
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean method_7597(class_1657 player) {
/* 735 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public class_1799 method_7601(class_1657 player, int i) {
/* 740 */       if (i >= this.field_7761.size() - 10 && i < this.field_7761.size() - 1) {
/* 741 */         class_1735 slot = (class_1735)this.field_7761.get(i);
/* 742 */         if (slot != null && slot.method_7681()) {
/* 743 */           slot.method_53512(class_1799.field_8037);
/*     */         }
/*     */       } 
/*     */       
/* 747 */       return class_1799.field_8037;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean method_7613(class_1799 itemStack, class_1735 slot) {
/* 752 */       return (slot.field_7871 != CreativeGradientScreen.CONTAINER);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean method_7615(class_1735 slot) {
/* 757 */       return (slot.field_7871 != CreativeGradientScreen.CONTAINER);
/*     */     }
/*     */ 
/*     */     
/*     */     public class_1799 method_34255() {
/* 762 */       return this.inventoryMenu.method_34255();
/*     */     }
/*     */ 
/*     */     
/*     */     public void method_34254(class_1799 itemStack) {
/* 767 */       this.inventoryMenu.method_34254(itemStack);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void method_7619(int index, int state, class_1799 itemStack) {
/* 773 */       if (index >= CreativeGradientScreen.CONTAINER.method_5439() && index < CreativeGradientScreen.CONTAINER.method_5439() + 9)
/* 774 */         super.method_7619(index, state, itemStack); 
/*     */     }
/*     */   }
/*     */   
/*     */   class null implements class_5916 {
/*     */     public void method_34263(class_1703 abstractContainerMenu, class_2371<class_1799> nonNullList, class_1799 itemStack, int[] is) {}
/*     */     
/*     */     public void method_34261(class_1703 abstractContainerMenu, int index, class_1799 itemStack) {
/*     */       if (index >= CreativeGradientScreen.CONTAINER.method_5439() && index < CreativeGradientScreen.CONTAINER.method_5439() + 9)
/*     */         (class_310.method_1551()).field_1761.method_2909(itemStack, 36 + index - CreativeGradientScreen.CONTAINER.method_5439()); 
/*     */     }
/*     */     
/*     */     public void method_34262(class_1703 abstractContainerMenu, class_1799 itemStack) {}
/*     */     
/*     */     public void method_34260(class_1703 abstractContainerMenu, int i, int j) {}
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\CreativeGradientScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */