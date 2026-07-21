/*      */ package com.moulberry.axiom.screen;
/*      */ 
/*      */ import com.moulberry.axiom.Dummy;
/*      */ import com.moulberry.axiom.VersionUtilsClient;
/*      */ import com.moulberry.axiom.block_maps.BlockColourMap;
/*      */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*      */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*      */ import com.moulberry.axiom.hooks.CreativeModeInventoryScreenExt;
/*      */ import com.moulberry.axiom.utils.AutoCleaningDynamicTexture;
/*      */ import com.moulberry.axiom.utils.ColourUtils;
/*      */ import com.moulberry.axiom.utils.OkLabColourUtils;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import net.fabricmc.api.EnvType;
/*      */ import net.fabricmc.api.Environment;
/*      */ import net.minecraft.class_1011;
/*      */ import net.minecraft.class_1041;
/*      */ import net.minecraft.class_1044;
/*      */ import net.minecraft.class_124;
/*      */ import net.minecraft.class_1263;
/*      */ import net.minecraft.class_1277;
/*      */ import net.minecraft.class_1657;
/*      */ import net.minecraft.class_1661;
/*      */ import net.minecraft.class_1703;
/*      */ import net.minecraft.class_1713;
/*      */ import net.minecraft.class_1723;
/*      */ import net.minecraft.class_1735;
/*      */ import net.minecraft.class_1761;
/*      */ import net.minecraft.class_1799;
/*      */ import net.minecraft.class_1802;
/*      */ import net.minecraft.class_1935;
/*      */ import net.minecraft.class_2246;
/*      */ import net.minecraft.class_2371;
/*      */ import net.minecraft.class_2561;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_2960;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_332;
/*      */ import net.minecraft.class_342;
/*      */ import net.minecraft.class_364;
/*      */ import net.minecraft.class_437;
/*      */ import net.minecraft.class_465;
/*      */ import net.minecraft.class_481;
/*      */ import net.minecraft.class_490;
/*      */ import net.minecraft.class_5244;
/*      */ import net.minecraft.class_5250;
/*      */ import net.minecraft.class_5916;
/*      */ import net.minecraft.class_746;
/*      */ import net.minecraft.class_7706;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.lwjgl.glfw.GLFW;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class CreativeColourScreen
/*      */   extends class_465<CreativeColourScreen.ItemPickerMenu>
/*      */ {
/*   63 */   private static final class_1277 CONTAINER = new class_1277(10);
/*   64 */   private static int scrollAmount = 0;
/*   65 */   private static final class_2960 BACKGROUND_TEXTURE = class_2960.method_60655("axiom", "textures/gui/creative_tab_colour_picker.png");
/*   66 */   private static final class_2960 DYNAMIC_TEXTURE_LOCATION = class_2960.method_60655("axiom", "dynamic/creative_colour_screen");
/*   67 */   private static final class_2960 INSET_CREATIVE_COLOUR_FLAG = class_2960.method_60654("axiom:inset_creative_colour_flag_toggle");
/*      */   
/*      */   private final class_481 creativeScreen;
/*      */   
/*   71 */   private AutoCleaningDynamicTexture dynamicTexture = null;
/*      */   
/*   73 */   public static int currentFlags = BlockColourMap.FLAG_SOLID | BlockColourMap.FLAG_OPAQUE | BlockColourMap.FLAG_FULL_CUBE;
/*   74 */   private static float currentHue = 0.0F;
/*   75 */   private static float currentSaturation = 1.0F;
/*   76 */   private static float currentBrightness = 1.0F;
/*      */   
/*   78 */   private float lastHue = currentHue;
/*   79 */   private int lastScale = 1;
/*   80 */   private float lastSaturation = currentSaturation;
/*   81 */   private float lastBrightness = currentBrightness;
/*      */   
/*   83 */   private int draggingElement = -1;
/*   84 */   private static int DRAGGING_SATVAL = 0;
/*   85 */   private static int DRAGGING_LARGE_HUE = 1;
/*   86 */   private static int DRAGGING_RGB_OR_HSV_START = 2;
/*      */   
/*   88 */   private final class_342[] rgbHsbInputs = new class_342[6];
/*   89 */   private class_342 hexEditBox = null;
/*      */   private boolean settingEditBoxes;
/*      */   
/*   92 */   public CreativeColourScreen(class_746 localPlayer, class_481 creativeScreen) { super(new ItemPickerMenu((class_1657)localPlayer), localPlayer.method_31548(), class_5244.field_39003);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  623 */     this.settingEditBoxes = false; localPlayer.field_7512 = this.field_2797; this.creativeScreen = creativeScreen; this.field_2779 = 136; this.field_2792 = 195; }
/*      */   protected void method_25426() { if (this.field_22787 != null && !this.field_22787.field_1724.method_56992()) { this.field_22787.method_1507((class_437)new class_490((class_1657)this.field_22787.field_1724)); return; }  super.method_25426(); this.creativeScreen.method_25423(this.field_22787, this.field_22789, this.field_22790); CustomCreativeTabButton button = new CustomCreativeTabButton(this.field_2776 - 36, this.field_2800 + 30, 26, 26, (class_2561)class_2561.method_43470("Colour Picker"), new class_1799((class_1935)class_1802.field_8192), () -> class_310.method_1551().method_1507((class_437)new CreativeColourScreen(this.field_22787.field_1724, this.creativeScreen))); button.field_22763 = false; method_37063((class_364)button); method_37063((class_364)new CustomCreativeTabButton(this.field_2776 - 36, this.field_2800 + 30 + 36, 26, 26, (class_2561)class_2561.method_43470("Gradient Helper"), new class_1799((class_1935)class_1802.field_42716), () -> class_310.method_1551().method_1507((class_437)new CreativeGradientScreen(this.field_22787.field_1724, this.creativeScreen)))); for (int i = 0; i < 6; i++) { int y = this.field_2800 + 19 + 11 * i; if (i >= 3) y += 6;  class_342 editBox = new class_342(this.field_22793, this.field_2776 + 156, y, 31, 9, class_5244.field_39003); editBox.method_1880(6); editBox.method_1858(false); editBox.method_1862(true); editBox.method_1868(-1); int editBoxType = i; editBox.method_1863(input -> { if (this.settingEditBoxes) return;  editBox.method_1868(-65536); try { float value = Float.parseFloat(input); switch (editBoxType) { case 0: setRGB(Math.max(0.0F, Math.min(255.0F, value)), -1.0F, -1.0F, true, false); break;case 1: setRGB(-1.0F, Math.max(0.0F, Math.min(255.0F, value)), -1.0F, true, false); break;case 2: setRGB(-1.0F, -1.0F, Math.max(0.0F, Math.min(255.0F, value)), true, false); break;case 3: setHSB(Math.max(0.0F, Math.min(360.0F, value)) / 360.0F, -1.0F, -1.0F, true); break;case 4: setHSB(-1.0F, Math.max(0.0F, Math.min(100.0F, value)) / 100.0F, -1.0F, true); break;case 5: setHSB(-1.0F, -1.0F, Math.max(0.0F, Math.min(100.0F, value) / 100.0F), true); break; }  editBox.method_1868(-1); } catch (NumberFormatException numberFormatException) {} }); method_37063((class_364)editBox); this.rgbHsbInputs[i] = editBox; }  this.hexEditBox = new class_342(this.field_22793, this.field_2776 + 128, this.field_2800 + 94, 60, 9, class_5244.field_39003); this.hexEditBox.method_1880(10); this.hexEditBox.method_1858(false); this.hexEditBox.method_1868(-1); this.hexEditBox.method_47404((class_2561)class_2561.method_43470("#FF0000")); this.hexEditBox.method_1863(input -> { if (this.settingEditBoxes) return;  this.hexEditBox.method_1868(-65536); if (input.startsWith("0x")) input = input.substring(2);  String replaced = input.trim().toLowerCase(Locale.ROOT).replaceAll("[^0-9a-f]", ""); if (replaced.isEmpty()) return;  if (replaced.length() > 6) { replaced = replaced.substring(0, 6); } else if (replaced.length() < 6) { char lastChar = replaced.charAt(replaced.length() - 1); StringBuilder builder = new StringBuilder(replaced); while (builder.length() < 6) builder.append(lastChar);  replaced = builder.toString(); }  try { int hex = (int)Long.parseLong(replaced, 16); int red = hex >> 16 & 0xFF; int green = hex >> 8 & 0xFF; int blue = hex & 0xFF; setRGB(red, green, blue, false, true); this.hexEditBox.method_1868(-1); } catch (NumberFormatException numberFormatException) {} }); method_37063((class_364)this.hexEditBox); float[] rgb = new float[3]; ColourUtils.HSBtoRGB(currentHue, currentSaturation, currentBrightness, rgb); this.settingEditBoxes = true; this.rgbHsbInputs[0].method_1852(String.format("%.1f", new Object[] { Float.valueOf(rgb[0]) })); this.rgbHsbInputs[1].method_1852(String.format("%.1f", new Object[] { Float.valueOf(rgb[1]) })); this.rgbHsbInputs[2].method_1852(String.format("%.1f", new Object[] { Float.valueOf(rgb[2]) })); this.rgbHsbInputs[3].method_1852(String.format("%.1f", new Object[] { Float.valueOf(currentHue * 360.0F) })); this.rgbHsbInputs[4].method_1852(String.format("%.1f", new Object[] { Float.valueOf(currentSaturation * 100.0F) })); this.rgbHsbInputs[5].method_1852(String.format("%.1f", new Object[] { Float.valueOf(currentBrightness * 100.0F) })); this.hexEditBox.method_1852(String.format("#%06x", new Object[] { Integer.valueOf((int)rgb[0] << 16 | (int)rgb[1] << 8 | (int)rgb[2]) })); this.settingEditBoxes = false; }
/*      */   public void method_25410(class_310 minecraft, int width, int height) { method_25423(minecraft, width, height); }
/*  626 */   public boolean method_25400(char c, int i) { for (class_342 rgbHsbInput : this.rgbHsbInputs) { if (rgbHsbInput.method_25400(c, i)) return true;  }  if (this.hexEditBox.method_25400(c, i)) return true;  return false; } public boolean method_25404(int i, int j, int k) { boolean hasFocused = false; for (class_342 rgbHsbInput : this.rgbHsbInputs) { if (rgbHsbInput.method_25404(i, j, k)) return true;  if (rgbHsbInput.method_25370() && i == 256) { rgbHsbInput.method_25365(false); return true; }  hasFocused |= rgbHsbInput.method_25370(); }  if (this.hexEditBox.method_25404(i, j, k)) return true;  if (this.hexEditBox.method_25370() && i == 256) { this.hexEditBox.method_25365(false); return true; }  hasFocused |= this.hexEditBox.method_25370(); if (hasFocused) return true;  if (this.field_22787.field_1690.field_1890.method_1417(i, j)) { ((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$selectTab(class_7706.method_47344()); this.field_22787.method_1507((class_437)this.creativeScreen); return true; }  return super.method_25404(i, j, k); } private void setRGB(float r, float g, float b, boolean skipSameEditBox, boolean skipHex) { float[] rgb = new float[3];
/*  627 */     ColourUtils.HSBtoRGB(currentHue, currentSaturation, currentBrightness, rgb);
/*      */     
/*  629 */     if (r >= 0.0F) {
/*  630 */       rgb[0] = r;
/*      */     }
/*  632 */     if (g >= 0.0F) {
/*  633 */       rgb[1] = g;
/*      */     }
/*  635 */     if (b >= 0.0F) {
/*  636 */       rgb[2] = b;
/*      */     }
/*      */     
/*  639 */     float[] hsb = new float[3];
/*  640 */     ColourUtils.RGBtoHSB(rgb[0], rgb[1], rgb[2], hsb);
/*  641 */     currentHue = hsb[0];
/*  642 */     currentSaturation = hsb[1];
/*  643 */     currentBrightness = hsb[2];
/*      */     
/*  645 */     this.settingEditBoxes = true;
/*  646 */     if (!skipSameEditBox || r < 0.0F) setValueIfDifferent(this.rgbHsbInputs[0], String.format("%.1f", new Object[] { Float.valueOf(rgb[0]) })); 
/*  647 */     if (!skipSameEditBox || g < 0.0F) setValueIfDifferent(this.rgbHsbInputs[1], String.format("%.1f", new Object[] { Float.valueOf(rgb[1]) })); 
/*  648 */     if (!skipSameEditBox || b < 0.0F) setValueIfDifferent(this.rgbHsbInputs[2], String.format("%.1f", new Object[] { Float.valueOf(rgb[2]) })); 
/*  649 */     setValueIfDifferent(this.rgbHsbInputs[3], String.format("%.1f", new Object[] { Float.valueOf(currentHue * 360.0F) }));
/*  650 */     setValueIfDifferent(this.rgbHsbInputs[4], String.format("%.1f", new Object[] { Float.valueOf(currentSaturation * 100.0F) }));
/*  651 */     setValueIfDifferent(this.rgbHsbInputs[5], String.format("%.1f", new Object[] { Float.valueOf(currentBrightness * 100.0F) }));
/*  652 */     if (!skipHex) setValueIfDifferent(this.hexEditBox, String.format("#%06x", new Object[] { Integer.valueOf((int)rgb[0] << 16 | (int)rgb[1] << 8 | (int)rgb[2]) })); 
/*  653 */     this.settingEditBoxes = false; }
/*      */   protected void method_2389(class_332 guiGraphics, float partialTick, int mouseX, int mouseY) { for (class_1761 creativeModeTab : class_7706.method_47335()) ((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$renderTabButton(guiGraphics, creativeModeTab, true);  guiGraphics.method_25290(VersionUtilsClient.pipelineToLegacyFunction(Dummy.GUI_TEXTURED), BACKGROUND_TEXTURE, this.field_2776, this.field_2800, 0.0F, 0.0F, this.field_2792, this.field_2779, 256, 256); int sliderHeight = 11; for (int i = 0; i < 6; i++) { String letter = "RGBHSB".substring(i, i + 1); int y = this.field_2800 + 19 + sliderHeight * i; if (i >= 3) y += 6;  guiGraphics.method_51433(this.field_22793, letter, this.field_2776 + 104, y, -12566464, false); }  guiGraphics.method_51433(this.field_22793, "Hex:", this.field_2776 + 103, this.field_2800 + 94, -12566464, false); if ((currentFlags & BlockColourMap.FLAG_FULL_CUBE) != 0) VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, INSET_CREATIVE_COLOUR_FLAG, this.field_2776 + 46, this.field_2800 + 92, 12, 12);  if ((currentFlags & BlockColourMap.FLAG_SOLID) != 0) VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, INSET_CREATIVE_COLOUR_FLAG, this.field_2776 + 60, this.field_2800 + 92, 12, 12);  if ((currentFlags & BlockColourMap.FLAG_OPAQUE) != 0) VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, INSET_CREATIVE_COLOUR_FLAG, this.field_2776 + 74, this.field_2800 + 92, 12, 12);  if ((currentFlags & BlockColourMap.FLAG_SAME_TEXTURE) != 0) VersionUtilsClient.genericBlitSprite(guiGraphics, Dummy.GUI_TEXTURED, INSET_CREATIVE_COLOUR_FLAG, this.field_2776 + 88, this.field_2800 + 92, 12, 12);  guiGraphics.method_25300(this.field_22793, "F", this.field_2776 + 52, this.field_2800 + 94, -1); guiGraphics.method_25300(this.field_22793, "S", this.field_2776 + 66, this.field_2800 + 94, -1); guiGraphics.method_25300(this.field_22793, "O", this.field_2776 + 80, this.field_2800 + 94, -1); guiGraphics.method_25300(this.field_22793, "T", this.field_2776 + 94, this.field_2800 + 94, -1); int scale = Math.max(1, (int)class_310.method_1551().method_22683().method_4495()); if (this.dynamicTexture == null || this.lastHue != currentHue || this.lastSaturation != currentSaturation || this.lastBrightness != currentBrightness || this.lastScale != scale) { this.lastHue = currentHue; this.lastSaturation = currentSaturation; this.lastBrightness = currentBrightness; if (this.dynamicTexture == null) { this.dynamicTexture = new AutoCleaningDynamicTexture(107 * scale, 70 * scale, true); this.lastScale = scale; } else if (this.lastScale != scale) { this.dynamicTexture.close(); this.dynamicTexture = new AutoCleaningDynamicTexture(107 * scale, 70 * scale, true); this.lastScale = scale; }  class_1011 image = this.dynamicTexture.method_4525(); int currentHueH = (int)(currentHue * (52 * scale - 1)); float[] rgb = new float[3]; for (int h = 0; h < 52 * scale; h++) { int m, currentHueDelta = Math.abs(currentHueH - h); if (currentHueDelta == 0) { m = -16777216; } else if (currentHueDelta <= 1) { m = -1; } else { float hue = h / (52.0F * scale - 1.0F); ColourUtils.HSBtoRGB(hue, 1.0F, 1.0F, rgb); m = 0xFF000000 | (int)rgb[0] << 16 | (int)rgb[1] << 8 | (int)rgb[2]; }  for (int n = 45 * scale; n < 54 * scale; n++) image.method_61941(n, h, m);  }  int currentSaturationX = (int)(currentSaturation * (43 * scale - 1)); int currentBrightnessY = (int)((1.0F - currentBrightness) * (52 * scale - 1)); for (int x = 0; x < 43 * scale; x++) { for (int y = 0; y < 52 * scale; y++) { int m; float saturation = x / (43.0F * scale - 1.0F); float brightness = 1.0F - y / (52.0F * scale - 1.0F); int currentSaturationDelta = Math.abs(currentSaturationX - x); int currentBrightnessDelta = Math.abs(currentBrightnessY - y); int currentDelta = Math.min(currentSaturationDelta, currentBrightnessDelta); if (currentDelta == 0) { m = -16777216; } else if (Math.abs(currentDelta) <= 1) { m = -1; } else { ColourUtils.HSBtoRGB(currentHue, saturation, brightness, rgb); m = 0xFF000000 | (int)rgb[0] << 16 | (int)rgb[1] << 8 | (int)rgb[2]; }  image.method_61941(x, y, m); }  }  ColourUtils.HSBtoRGB(currentHue, currentSaturation, currentBrightness, rgb); int argb = 0xFF000000 | (int)rgb[0] << 16 | (int)rgb[1] << 8 | (int)rgb[2]; for (int j = 0; j < 36 * scale; j++) { for (int y = 54 * scale; y < 70 * scale; y++) image.method_61941(j, y, argb);  }  float currentRed = rgb[0]; float currentGreen = rgb[1]; float currentBlue = rgb[2]; int currentRedX = (int)(currentRed / 255.0F * (42 * scale - 1)); int currentGreenX = (int)(currentGreen / 255.0F * (42 * scale - 1)); int currentBlueX = (int)(currentBlue / 255.0F * (42 * scale - 1)); int currentHX = (int)(currentHue * (42 * scale - 1)); int currentSX = (int)(currentSaturation * (42 * scale - 1)); int currentBX = (int)(currentBrightness * (42 * scale - 1)); for (int k = 0; k < 6; k++) { if (k < 3) { for (int m = 0; m < 42 * scale; m++) { int currentDelta; if (k == 0) { currentDelta = Math.abs(currentRedX - m); } else if (k == 1) { currentDelta = Math.abs(currentGreenX - m); } else { currentDelta = Math.abs(currentBlueX - m); }  if (currentDelta == 0) { argb = -16777216; } else if (Math.abs(currentDelta) <= 1) { argb = -1; } else { float red = (k == 0) ? (m / (42.0F * scale - 1.0F) * 255.0F) : currentRed; float green = (k == 1) ? (m / (42.0F * scale - 1.0F) * 255.0F) : currentGreen; float blue = (k == 2) ? (m / (42.0F * scale - 1.0F) * 255.0F) : currentBlue; argb = 0xFF000000 | (int)red << 16 | (int)green << 8 | (int)blue; }  for (int y = 0; y < 9 * scale; y++) image.method_61941(m + 65 * scale, sliderHeight * k * scale + y, argb);  }  } else { for (int m = 0; m < 42 * scale; m++) { int currentDelta; if (k == 3) { currentDelta = Math.abs(currentHX - m); } else if (k == 4) { currentDelta = Math.abs(currentSX - m); } else { currentDelta = Math.abs(currentBX - m); }  if (currentDelta == 0) { argb = -16777216; } else if (Math.abs(currentDelta) <= 1) { argb = -1; } else { float f1 = (k == 3) ? (m / (42.0F * scale - 1.0F)) : currentHue; float s = (k == 4) ? (m / (42.0F * scale - 1.0F)) : currentSaturation; float b = (k == 5) ? (m / (42.0F * scale - 1.0F)) : currentBrightness; ColourUtils.HSBtoRGB(f1, s, b, rgb); argb = 0xFF000000 | (int)rgb[0] << 16 | (int)rgb[1] << 8 | (int)rgb[2]; }  for (int y = 0; y < 9 * scale; y++) image.method_61941(m + 65 * scale, (6 + sliderHeight * k) * scale + y, argb);  }  }  }  this.dynamicTexture.method_4524(); updateNearestBlocks(true); }  class_310.method_1551().method_1531().method_4616(DYNAMIC_TEXTURE_LOCATION, (class_1044)this.dynamicTexture); guiGraphics.method_25293(VersionUtilsClient.pipelineToLegacyFunction(Dummy.GUI_TEXTURED), DYNAMIC_TEXTURE_LOCATION, this.field_2776 + 46, this.field_2800 + 18, 0.0F, 0.0F, 107, 70, 107 * scale, 70 * scale, 107 * scale, 70 * scale, -1); }
/*      */   private void updateNearestBlocks(boolean resetScroll) { if (resetScroll) scrollAmount = 0;  float[] rgb = new float[3]; ColourUtils.HSBtoRGB(currentHue, currentSaturation, currentBrightness, rgb); double[] lab = new double[3]; OkLabColourUtils.rgb2lab(rgb[0], rgb[1], rgb[2], lab); List<class_2680> blocks = BlockColourMap.getNearestLabN(lab[0], lab[1], lab[2], currentFlags, 20 + scrollAmount); CONTAINER.method_5448(); int toSkip = scrollAmount; int index = 0; Set<class_1799> addedItems = new HashSet<>(); for (int i = blocks.size() - 1; i >= 0; i--) { class_2680 blockState = blocks.get(i); class_1799 itemStack = ServerCustomBlocks.getCustomOrVanillaStateFor(blockState).getCustomBlock().axiom$asItemStack(); if (!itemStack.method_7960() && addedItems.add(itemStack)) if (toSkip > 0) { toSkip--; } else { CONTAINER.method_5447(index, itemStack); index++; if (index >= 10) break;  }   }  }
/*      */   protected void method_2388(class_332 guiGraphics, int i, int j) { guiGraphics.method_51433(this.field_22793, "Colour Picker", 8, 6, -12566464, false); }
/*  657 */   public void method_25394(class_332 guiGraphics, int mouseX, int mouseY, float partialTick) { super.method_25394(guiGraphics, mouseX, mouseY, partialTick); if (this.draggingElement != -1) return;  if (mouseX >= this.field_2776 + 8 && mouseX <= this.field_2776 + 44 && mouseY >= this.field_2800 + 16 && mouseY <= this.field_2800 + 16 + 90) { guiGraphics.method_51448().method_22903(); int scale = Math.max(1, (int)class_310.method_1551().method_22683().method_4495()); float offset = (float)Math.floor((scale / 2.0F + 0.4F)) / scale; guiGraphics.method_51448().method_46416(offset, offset, 266.0F); for (int i = 0; i < 10; i++) { int x = 17 + i % 2 * 18; int y = 22 + i / 2 * 18; guiGraphics.method_25300(this.field_22793, "#" + i + 1 + scrollAmount, this.field_2776 + x, this.field_2800 + y, 1090519039); }  guiGraphics.method_51448().method_22909(); }  if (mouseY >= this.field_2800 + 92 && mouseY <= this.field_2800 + 104) { if (mouseX >= this.field_2776 + 46 && mouseX <= this.field_2776 + 58) { class_5250 class_5250; if ((currentFlags & BlockColourMap.FLAG_FULL_CUBE) != 0) { class_5250 = class_2561.method_43470("[Enabled]").method_27692(class_124.field_1060); } else { class_5250 = class_2561.method_43470("[Disabled]").method_27692(class_124.field_1061); }  guiGraphics.method_64038(this.field_22793, List.of(class_2561.method_43470("Full Cube").method_27692(class_124.field_1054), class_2561.method_43470("Must be a full 1x1x1 cube"), class_5250), Optional.empty(), mouseX, mouseY); return; }  if (mouseX >= this.field_2776 + 60 && mouseX <= this.field_2776 + 72) { class_5250 class_5250; if ((currentFlags & BlockColourMap.FLAG_SOLID) != 0) { class_5250 = class_2561.method_43470("[Enabled]").method_27692(class_124.field_1060); } else { class_5250 = class_2561.method_43470("[Disabled]").method_27692(class_124.field_1061); }  guiGraphics.method_64038(this.field_22793, List.of(class_2561.method_43470("Solid").method_27692(class_124.field_1054), class_2561.method_43470("Must be collidable"), class_5250), Optional.empty(), mouseX, mouseY); return; }  if (mouseX >= this.field_2776 + 74 && mouseX <= this.field_2776 + 86) { class_5250 class_5250; if ((currentFlags & BlockColourMap.FLAG_OPAQUE) != 0) { class_5250 = class_2561.method_43470("[Enabled]").method_27692(class_124.field_1060); } else { class_5250 = class_2561.method_43470("[Disabled]").method_27692(class_124.field_1061); }  guiGraphics.method_64038(this.field_22793, List.of(class_2561.method_43470("Opaque").method_27692(class_124.field_1054), class_2561.method_43470("Must not be transparent"), class_5250), Optional.empty(), mouseX, mouseY); return; }  if (mouseX >= this.field_2776 + 88 && mouseX <= this.field_2776 + 100) { class_5250 class_5250; if ((currentFlags & BlockColourMap.FLAG_SAME_TEXTURE) != 0) { class_5250 = class_2561.method_43470("[Enabled]").method_27692(class_124.field_1060); } else { class_5250 = class_2561.method_43470("[Disabled]").method_27692(class_124.field_1061); }  guiGraphics.method_64038(this.field_22793, List.of(class_2561.method_43470("Same Texture").method_27692(class_124.field_1054), class_2561.method_43470("Must have the same texture on all sides"), class_5250), Optional.empty(), mouseX, mouseY); return; }  }  for (class_1761 creativeModeTab : class_7706.method_47335()) { if (((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$checkTabHovering(guiGraphics, creativeModeTab, mouseX, mouseY)) break;  }  method_2380(guiGraphics, mouseX, mouseY); } public boolean method_25403(double mouseX, double mouseY, int mouseButton, double deltaX, double deltaY) { if (this.draggingElement != -1) { float relX = (float)mouseX - this.field_2776; float relY = (float)mouseY - this.field_2800; if (this.draggingElement == DRAGGING_SATVAL) { float s = Math.max(0.0F, Math.min(1.0F, (relX - 46.0F) / 43.0F)); float b = 1.0F - Math.max(0.0F, Math.min(1.0F, (relY - 18.0F) / 52.0F)); setHSB(-1.0F, s, b, false); } else if (this.draggingElement == DRAGGING_LARGE_HUE) { float h = Math.max(0.0F, Math.min(1.0F, (relY - 18.0F) / 52.0F)); setHSB(h, -1.0F, -1.0F, false); } else { float value = Math.max(0.0F, Math.min(1.0F, (relX - 111.0F) / 42.0F)); switch (this.draggingElement) { case 2: setRGB(value * 255.0F, -1.0F, -1.0F, false, false); break;case 3: setRGB(-1.0F, value * 255.0F, -1.0F, false, false); break;case 4: setRGB(-1.0F, -1.0F, value * 255.0F, false, false); break;case 5: setHSB(value, -1.0F, -1.0F, false); break;case 6: setHSB(-1.0F, value, -1.0F, false); break;case 7: setHSB(-1.0F, -1.0F, value, false); break; }  }  return true; }  return super.method_25403(mouseX, mouseY, mouseButton, deltaX, deltaY); } private void setHSB(float h, float s, float b, boolean skipSameEditBox) { if (h >= 0.0F) {
/*  658 */       currentHue = h;
/*      */     }
/*  660 */     if (s >= 0.0F) {
/*  661 */       currentSaturation = s;
/*      */     }
/*  663 */     if (b >= 0.0F) {
/*  664 */       currentBrightness = b;
/*      */     }
/*      */     
/*  667 */     float[] rgb = new float[3];
/*  668 */     ColourUtils.HSBtoRGB(currentHue, currentSaturation, currentBrightness, rgb);
/*      */     
/*  670 */     this.settingEditBoxes = true;
/*  671 */     setValueIfDifferent(this.rgbHsbInputs[0], String.format("%.1f", new Object[] { Float.valueOf(rgb[0]) }));
/*  672 */     setValueIfDifferent(this.rgbHsbInputs[1], String.format("%.1f", new Object[] { Float.valueOf(rgb[1]) }));
/*  673 */     setValueIfDifferent(this.rgbHsbInputs[2], String.format("%.1f", new Object[] { Float.valueOf(rgb[2]) }));
/*  674 */     if (!skipSameEditBox || h < 0.0F) setValueIfDifferent(this.rgbHsbInputs[3], String.format("%.1f", new Object[] { Float.valueOf(currentHue * 360.0F) })); 
/*  675 */     if (!skipSameEditBox || s < 0.0F) setValueIfDifferent(this.rgbHsbInputs[4], String.format("%.1f", new Object[] { Float.valueOf(currentSaturation * 100.0F) })); 
/*  676 */     if (!skipSameEditBox || b < 0.0F) setValueIfDifferent(this.rgbHsbInputs[5], String.format("%.1f", new Object[] { Float.valueOf(currentBrightness * 100.0F) })); 
/*  677 */     setValueIfDifferent(this.hexEditBox, String.format("#%06x", new Object[] { Integer.valueOf((int)rgb[0] << 16 | (int)rgb[1] << 8 | (int)rgb[2]) }));
/*  678 */     this.settingEditBoxes = false; }
/*      */ 
/*      */   
/*      */   private static void setValueIfDifferent(class_342 editBox, String value) {
/*  682 */     if (!editBox.method_1882().equals(value)) {
/*  683 */       editBox.method_1852(value);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_25402(double mouseX, double mouseY, int mouseButton) {
/*  689 */     method_48267();
/*      */     
/*  691 */     if (mouseButton == 0) {
/*  692 */       this.draggingElement = -1;
/*  693 */       double relX = mouseX - this.field_2776;
/*  694 */       double relY = mouseY - this.field_2800;
/*      */       
/*  696 */       if (mouseY >= (this.field_2800 + 92) && mouseY <= (this.field_2800 + 104)) {
/*  697 */         if (mouseX >= (this.field_2776 + 46) && mouseX <= (this.field_2776 + 58)) {
/*  698 */           if ((currentFlags & BlockColourMap.FLAG_FULL_CUBE) != 0) {
/*  699 */             currentFlags &= BlockColourMap.FLAG_FULL_CUBE ^ 0xFFFFFFFF;
/*      */           } else {
/*  701 */             currentFlags |= BlockColourMap.FLAG_FULL_CUBE;
/*      */           } 
/*  703 */           updateNearestBlocks(true);
/*  704 */           return true;
/*  705 */         }  if (mouseX >= (this.field_2776 + 60) && mouseX <= (this.field_2776 + 72)) {
/*  706 */           if ((currentFlags & BlockColourMap.FLAG_SOLID) != 0) {
/*  707 */             currentFlags &= BlockColourMap.FLAG_SOLID ^ 0xFFFFFFFF;
/*      */           } else {
/*  709 */             currentFlags |= BlockColourMap.FLAG_SOLID;
/*      */           } 
/*  711 */           updateNearestBlocks(true);
/*  712 */           return true;
/*  713 */         }  if (mouseX >= (this.field_2776 + 74) && mouseX <= (this.field_2776 + 86)) {
/*  714 */           if ((currentFlags & BlockColourMap.FLAG_OPAQUE) != 0) {
/*  715 */             currentFlags &= BlockColourMap.FLAG_OPAQUE ^ 0xFFFFFFFF;
/*      */           } else {
/*  717 */             currentFlags |= BlockColourMap.FLAG_OPAQUE;
/*      */           } 
/*  719 */           updateNearestBlocks(true);
/*  720 */           return true;
/*  721 */         }  if (mouseX >= (this.field_2776 + 88) && mouseX <= (this.field_2776 + 100)) {
/*  722 */           if ((currentFlags & BlockColourMap.FLAG_SAME_TEXTURE) != 0) {
/*  723 */             currentFlags &= BlockColourMap.FLAG_SAME_TEXTURE ^ 0xFFFFFFFF;
/*      */           } else {
/*  725 */             currentFlags |= BlockColourMap.FLAG_SAME_TEXTURE;
/*      */           } 
/*  727 */           updateNearestBlocks(true);
/*  728 */           return true;
/*      */         } 
/*      */       } 
/*      */       
/*  732 */       for (class_1761 creativeModeTab : class_7706.method_47335()) {
/*  733 */         if (((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$checkTabClicked(creativeModeTab, relX, relY)) {
/*  734 */           return true;
/*      */         }
/*      */       } 
/*      */       
/*  738 */       if (relX >= 46.0D && relX <= 89.0D && relY >= 18.0D && relY <= 70.0D) {
/*  739 */         this.draggingElement = DRAGGING_SATVAL;
/*  740 */       } else if (relX >= 91.0D && relX <= 100.0D && relY >= 18.0D && relY <= 70.0D) {
/*  741 */         this.draggingElement = DRAGGING_LARGE_HUE;
/*  742 */       } else if (relX >= 111.0D && relX <= 153.0D) {
/*  743 */         for (int i = 0; i < 6; i++) {
/*  744 */           int y = 18 + 11 * i;
/*  745 */           if (i >= 3) {
/*  746 */             y += 6;
/*      */           }
/*  748 */           if (relY >= y && relY <= (y + 9)) {
/*  749 */             this.draggingElement = DRAGGING_RGB_OR_HSV_START + i;
/*      */           }
/*      */         } 
/*      */       } 
/*  753 */       if (this.draggingElement != -1) {
/*  754 */         class_1041 window = class_310.method_1551().method_22683();
/*  755 */         double[] xpos = new double[1];
/*  756 */         double[] ypos = new double[1];
/*  757 */         GLFW.glfwGetCursorPos(window.method_4490(), xpos, ypos);
/*  758 */         double mouseXD = xpos[0] * window.method_4486() / window.method_4480();
/*  759 */         double mouseYD = ypos[0] * window.method_4502() / window.method_4507();
/*  760 */         method_25403(mouseXD, mouseYD, mouseButton, 0.0D, 0.0D);
/*  761 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/*  765 */     return super.method_25402(mouseX, mouseY, mouseButton);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean method_25406(double mouseX, double mouseY, int mouseButton) {
/*  770 */     if (mouseButton == 0) {
/*  771 */       if (this.draggingElement != -1) {
/*  772 */         this.draggingElement = -1;
/*  773 */         return true;
/*      */       } 
/*  775 */       double relX = mouseX - this.field_2776;
/*  776 */       double relY = mouseY - this.field_2800;
/*      */       
/*  778 */       for (class_1761 creativeModeTab : class_7706.method_47335()) {
/*  779 */         if (((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$checkTabClicked(creativeModeTab, relX, relY)) {
/*  780 */           ((CreativeModeInventoryScreenExt)this.creativeScreen).axiom$selectTab(creativeModeTab);
/*  781 */           class_310.method_1551().method_1507((class_437)this.creativeScreen);
/*  782 */           return true;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  787 */     return super.method_25406(mouseX, mouseY, mouseButton);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean method_25401(double mouseX, double mouseY, double f, double scroll) {
/*  796 */     if (super.method_25401(mouseX, mouseY, f, scroll))
/*      */     {
/*      */ 
/*      */       
/*  800 */       return true; } 
/*  801 */     if (mouseX >= (this.field_2776 + 8) && mouseX <= (this.field_2776 + 44) && mouseY >= (this.field_2800 + 16) && mouseY <= (this.field_2800 + 16 + 90)) {
/*  802 */       int newScrollAmount = Math.max(0, Math.min(90, scrollAmount - (int)Math.signum(scroll) * 2));
/*  803 */       if (newScrollAmount != scrollAmount) {
/*  804 */         scrollAmount = newScrollAmount;
/*  805 */         updateNearestBlocks(false);
/*  806 */         return true;
/*      */       } 
/*      */     } 
/*  809 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void method_2383(@Nullable class_1735 slot, int i, int j, class_1713 clickType) {
/*  814 */     boolean isShiftClick = (clickType == class_1713.field_7794);
/*  815 */     clickType = (i == -999 && clickType == class_1713.field_7790) ? class_1713.field_7795 : clickType;
/*      */     
/*  817 */     if (slot == null && clickType != class_1713.field_7789) {
/*  818 */       ((ItemPickerMenu)this.field_2797).method_34254(class_1799.field_8037);
/*      */       
/*      */       return;
/*      */     } 
/*  822 */     if (slot != null && !slot.method_7674((class_1657)this.field_22787.field_1724)) {
/*      */       return;
/*      */     }
/*      */     
/*  826 */     if (slot == ((ItemPickerMenu)this.field_2797).pickColourItemSlot) {
/*  827 */       class_1799 carried = ((ItemPickerMenu)this.field_2797).method_34255();
/*  828 */       CustomBlock block = ServerCustomBlocks.getFromItemStack(carried);
/*  829 */       if (block != null && block != class_2246.field_10124) {
/*  830 */         double[] lab = BlockColourMap.getLab(block);
/*  831 */         if (lab != null) {
/*  832 */           int rgb = OkLabColourUtils.lab2rgb(lab[0], lab[1], lab[2]);
/*  833 */           float[] hsb = new float[3];
/*  834 */           ColourUtils.RGBtoHSB((rgb >> 16 & 0xFF), (rgb >> 8 & 0xFF), (rgb & 0xFF), hsb);
/*  835 */           setHSB(hsb[0], hsb[1], hsb[2], false);
/*      */         } 
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/*  841 */     if (slot == ((ItemPickerMenu)this.field_2797).destroyItemSlot && isShiftClick) {
/*  842 */       for (int slotIndex = 0; slotIndex < this.field_22787.field_1724.field_7498.method_7602().size(); slotIndex++) {
/*  843 */         if (class_1723.method_36211(slotIndex)) {
/*      */ 
/*      */           
/*  846 */           this.field_22787.field_1724.field_7498.method_7611(slotIndex).method_7673(class_1799.field_8037);
/*  847 */           this.field_22787.field_1761.method_2909(class_1799.field_8037, slotIndex);
/*      */         } 
/*      */       } 
/*      */       return;
/*      */     } 
/*  852 */     if (slot == ((ItemPickerMenu)this.field_2797).destroyItemSlot) {
/*  853 */       ((ItemPickerMenu)this.field_2797).method_34254(class_1799.field_8037);
/*      */       
/*      */       return;
/*      */     } 
/*  857 */     if (clickType != class_1713.field_7789 && slot.field_7871 == CONTAINER) {
/*  858 */       class_1799 itemStack = ((ItemPickerMenu)this.field_2797).method_34255();
/*  859 */       class_1799 itemStack2 = slot.method_7677();
/*  860 */       if (clickType == class_1713.field_7791) {
/*  861 */         if (!itemStack2.method_7960()) {
/*  862 */           this.field_22787.field_1724.method_31548().method_5447(j, itemStack2.method_46651(itemStack2.method_7914()));
/*  863 */           ((ItemPickerMenu)this.field_2797).method_7623();
/*  864 */           this.field_22787.field_1724.field_7498.method_7623();
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  870 */       if (clickType == class_1713.field_7796) {
/*  871 */         if (((ItemPickerMenu)this.field_2797).method_34255().method_7960() && slot.method_7681()) {
/*  872 */           class_1799 itemStack3 = slot.method_7677();
/*  873 */           ((ItemPickerMenu)this.field_2797).method_34254(itemStack3.method_46651(itemStack3.method_7914()));
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  879 */       if (!itemStack.method_7960() && !itemStack2.method_7960() && class_1799.method_31577(itemStack, itemStack2)) {
/*  880 */         if (j == 0) {
/*  881 */           if (isShiftClick) {
/*  882 */             itemStack.method_7939(itemStack.method_7914());
/*  883 */           } else if (itemStack.method_7947() < itemStack.method_7914()) {
/*  884 */             itemStack.method_7933(1);
/*      */           } 
/*      */         } else {
/*  887 */           itemStack.method_7934(1);
/*      */         } 
/*  889 */       } else if (!itemStack2.method_7960() && itemStack.method_7960()) {
/*  890 */         int l = isShiftClick ? itemStack2.method_7914() : itemStack2.method_7947();
/*  891 */         ((ItemPickerMenu)this.field_2797).method_34254(itemStack2.method_46651(l));
/*  892 */       } else if (j == 0) {
/*  893 */         ((ItemPickerMenu)this.field_2797).method_34254(class_1799.field_8037);
/*  894 */       } else if (!((ItemPickerMenu)this.field_2797).method_34255().method_7960()) {
/*  895 */         ((ItemPickerMenu)this.field_2797).method_34255().method_7934(1);
/*      */       } 
/*  897 */     } else if (this.field_2797 != null) {
/*  898 */       ((ItemPickerMenu)this.field_2797).method_7593((slot == null) ? i : slot.field_7874, j, clickType, (class_1657)this.field_22787.field_1724);
/*  899 */       ((ItemPickerMenu)this.field_2797).method_7623();
/*  900 */       this.field_22787.field_1724.field_7498.method_7623();
/*      */     } 
/*      */   }
/*      */   
/*      */   @Environment(EnvType.CLIENT)
/*      */   public static class ItemPickerMenu extends class_1703 {
/*      */     private final class_1703 inventoryMenu;
/*      */     private final class_1735 destroyItemSlot;
/*      */     private final class_1735 pickColourItemSlot;
/*      */     
/*      */     public ItemPickerMenu(class_1657 player) {
/*  911 */       super(null, 0);
/*  912 */       this.inventoryMenu = (class_1703)player.field_7498;
/*  913 */       class_1661 inventory = player.method_31548();
/*      */       
/*  915 */       for (int i = 0; i < CreativeColourScreen.CONTAINER.method_5439(); i++) {
/*  916 */         method_7621(new class_1735((class_1263)CreativeColourScreen.CONTAINER, i, 9 + i % 2 * 18, 18 + i / 2 * 18));
/*      */       }
/*      */       
/*  919 */       for (int k = 0; k < 9; k++) {
/*  920 */         method_7621(new class_1735((class_1263)inventory, k, 9 + k * 18, 112));
/*      */       }
/*      */       
/*  923 */       this.pickColourItemSlot = new class_1735((class_1263)CreativeColourScreen.CONTAINER, 999, 84, 72);
/*  924 */       method_7621(this.pickColourItemSlot);
/*      */       
/*  926 */       this.destroyItemSlot = new class_1735((class_1263)CreativeColourScreen.CONTAINER, 999, 173, 112);
/*  927 */       method_7621(this.destroyItemSlot);
/*      */       
/*  929 */       method_34248(new class_5916()
/*      */           {
/*      */             public void method_34263(class_1703 abstractContainerMenu, class_2371<class_1799> nonNullList, class_1799 itemStack, int[] is) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void method_34261(class_1703 abstractContainerMenu, int index, class_1799 itemStack) {
/*  953 */               if (index >= CreativeColourScreen.CONTAINER.method_5439() && index < CreativeColourScreen.CONTAINER.method_5439() + 9) {
/*  954 */                 (class_310.method_1551()).field_1761.method_2909(itemStack, 36 + index - CreativeColourScreen.CONTAINER.method_5439());
/*      */               }
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void method_34262(class_1703 abstractContainerMenu, class_1799 itemStack) {}
/*      */ 
/*      */ 
/*      */             
/*      */             public void method_34260(class_1703 abstractContainerMenu, int i, int j) {}
/*      */           });
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean method_7597(class_1657 player) {
/*  970 */       return true;
/*      */     }
/*      */ 
/*      */     
/*      */     public class_1799 method_7601(class_1657 player, int i) {
/*  975 */       if (i >= this.field_7761.size() - 11 && i < this.field_7761.size() - 2) {
/*  976 */         class_1735 slot = (class_1735)this.field_7761.get(i);
/*  977 */         if (slot != null && slot.method_7681()) {
/*  978 */           slot.method_53512(class_1799.field_8037);
/*      */         }
/*      */       } 
/*      */       
/*  982 */       return class_1799.field_8037;
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean method_7613(class_1799 itemStack, class_1735 slot) {
/*  987 */       return (slot.field_7871 != CreativeColourScreen.CONTAINER);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean method_7615(class_1735 slot) {
/*  992 */       return (slot.field_7871 != CreativeColourScreen.CONTAINER);
/*      */     }
/*      */ 
/*      */     
/*      */     public class_1799 method_34255() {
/*  997 */       return this.inventoryMenu.method_34255();
/*      */     }
/*      */ 
/*      */     
/*      */     public void method_34254(class_1799 itemStack) {
/* 1002 */       this.inventoryMenu.method_34254(itemStack);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void method_7619(int index, int state, class_1799 itemStack) {
/* 1008 */       if (index >= CreativeColourScreen.CONTAINER.method_5439() && index < CreativeColourScreen.CONTAINER.method_5439() + 9)
/* 1009 */         super.method_7619(index, state, itemStack); 
/*      */     }
/*      */   }
/*      */   
/*      */   class null implements class_5916 {
/*      */     public void method_34263(class_1703 abstractContainerMenu, class_2371<class_1799> nonNullList, class_1799 itemStack, int[] is) {}
/*      */     
/*      */     public void method_34261(class_1703 abstractContainerMenu, int index, class_1799 itemStack) {
/*      */       if (index >= CreativeColourScreen.CONTAINER.method_5439() && index < CreativeColourScreen.CONTAINER.method_5439() + 9)
/*      */         (class_310.method_1551()).field_1761.method_2909(itemStack, 36 + index - CreativeColourScreen.CONTAINER.method_5439()); 
/*      */     }
/*      */     
/*      */     public void method_34262(class_1703 abstractContainerMenu, class_1799 itemStack) {}
/*      */     
/*      */     public void method_34260(class_1703 abstractContainerMenu, int i, int j) {}
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\screen\CreativeColourScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */