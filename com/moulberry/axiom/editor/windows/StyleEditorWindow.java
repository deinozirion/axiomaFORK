/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.styles.BuiltinStyles;
/*     */ import com.moulberry.axiom.editor.styles.StyleHelper;
/*     */ import com.moulberry.axiom.editor.styles.StyleManager;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiStyle;
/*     */ import imgui.ImVec4;
/*     */ import imgui.type.ImString;
/*     */ import net.minecraft.class_310;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StyleEditorWindow
/*     */ {
/*  21 */   private static final ImVec4 colorBuf = new ImVec4();
/*  22 */   private static final float[] colorBufArr = new float[4];
/*     */   
/*  24 */   private static final ImString demoTextInput = new ImString(64);
/*     */   private static boolean demoCheckbox = true;
/*  26 */   private static final int[] demoIntSlider = new int[] { 0 };
/*     */   
/*  28 */   private static long copiedToClipboardMillis = 0L;
/*     */   
/*  30 */   private static long updateClipboardMillis = 0L;
/*     */   private static String lastStyleOnClipboard;
/*     */   
/*     */   public static void render() {
/*  34 */     if (!EditorWindowType.STYLE_EDITOR.isOpen()) {
/*     */       return;
/*     */     }
/*     */     
/*  38 */     ImGui.setNextWindowSizeConstraints(500.0F, 350.0F, 5000.0F, 3000.0F);
/*  39 */     if (EditorWindowType.STYLE_EDITOR.begin("###StyleEditor", true)) {
/*  40 */       int[] baseStyleIndex = { StyleManager.getBaseStyleIndex() };
/*  41 */       ImGui.setNextItemWidth(200.0F);
/*  42 */       if (ImGuiHelper.combo(AxiomI18n.get("axiom.editorui.window.style_editor.base_style"), baseStyleIndex, BuiltinStyles.getBaseStyleNames())) {
/*  43 */         StyleManager.switchBaseStyle(baseStyleIndex[0]);
/*     */       }
/*     */       
/*  46 */       ImGuiStyle baseStyle = StyleManager.getBaseStyle();
/*  47 */       ImGuiStyle currentStyle = ImGui.getStyle();
/*     */       
/*  49 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.editorui.window.style_editor.custom_theme"));
/*  50 */       ImGui.setNextItemWidth(200.0F);
/*  51 */       ImGui.inputText(AxiomI18n.get("axiom.editorui.window.style_editor.theme_name"), StyleManager.getCustomThemeName());
/*     */       
/*  53 */       long currentTime = System.currentTimeMillis();
/*  54 */       long copyDelta = currentTime - copiedToClipboardMillis;
/*     */ 
/*     */       
/*  57 */       String clipboardText = (copyDelta >= 0L && copyDelta < 3000L) ? AxiomI18n.get("axiom.editorui.window.style_editor.copied") : AxiomI18n.get("axiom.editorui.window.style_editor.export_to_clipboard");
/*     */       
/*  59 */       if (ImGui.button(clipboardText + "##ClipboardExport", 200.0F, 0.0F)) {
/*  60 */         StyleHelper.Theme theme = StyleManager.createTheme();
/*  61 */         if (theme != null) {
/*  62 */           String base64 = theme.convertToBase64();
/*  63 */           (class_310.method_1551()).field_1774.method_1455(base64);
/*  64 */           copiedToClipboardMillis = currentTime;
/*     */         } 
/*     */       } 
/*     */       
/*  68 */       long updateDelta = currentTime - updateClipboardMillis;
/*  69 */       if (updateDelta < 0L || updateDelta > 200L) {
/*  70 */         updateClipboardMillis = currentTime;
/*     */         
/*  72 */         String clipboard = (class_310.method_1551()).field_1774.method_1460();
/*  73 */         if (clipboard.startsWith("AS")) {
/*  74 */           lastStyleOnClipboard = clipboard;
/*     */         } else {
/*  76 */           lastStyleOnClipboard = null;
/*     */         } 
/*     */       } 
/*     */       
/*  80 */       if (lastStyleOnClipboard == null) ImGui.beginDisabled(); 
/*  81 */       ImGui.sameLine();
/*  82 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.style_editor.import_from_clipboard"), 200.0F, 0.0F)) {
/*  83 */         StyleHelper.Theme theme = StyleHelper.Theme.convertFromBase64(lastStyleOnClipboard.trim());
/*  84 */         if (theme != null) StyleManager.loadTheme(theme); 
/*     */       } 
/*  86 */       if (lastStyleOnClipboard == null) ImGui.endDisabled();
/*     */       
/*  88 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.style_editor.reset"))) {
/*  89 */         StyleManager.reset();
/*     */       }
/*     */       
/*  92 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.editorui.window.style_editor.theme_parameters"));
/*     */       
/*  94 */       boolean showSizesOptions = false;
/*  95 */       boolean showColorOptions = false;
/*  96 */       if (ImGui.beginTabBar("###StyleOptions")) {
/*  97 */         if (ImGui.beginTabItem(AxiomI18n.get("axiom.editorui.window.style_editor.sizes") + "###SizesOptions")) {
/*  98 */           showSizesOptions = true;
/*  99 */           ImGui.endTabItem();
/*     */         } 
/* 101 */         if (ImGui.beginTabItem(AxiomI18n.get("axiom.editorui.window.style_editor.color") + "###ColorOptions")) {
/* 102 */           showColorOptions = true;
/* 103 */           ImGui.endTabItem();
/*     */         } 
/* 105 */         ImGui.endTabBar();
/*     */       } 
/* 107 */       if (ImGui.beginTable("##ColorAndPreviewTable", 2, 513)) {
/*     */         
/* 109 */         ImGui.tableNextColumn();
/* 110 */         if (showSizesOptions) {
/* 111 */           if (ImGui.beginChild("##SizesChild", 0.0F, -2.0F)) {
/* 112 */             if (ImGui.collapsingHeader(AxiomI18n.get("axiom.editorui.window.style_editor.borders_category"))) {
/* 113 */               ImGui.indent();
/* 114 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.window_borders"), currentStyle, baseStyle, 0, 1, ImGuiStyle::getWindowBorderSize, ImGuiStyle::setWindowBorderSize);
/*     */               
/* 116 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.child_borders"), currentStyle, baseStyle, 0, 1, ImGuiStyle::getChildBorderSize, ImGuiStyle::setChildBorderSize);
/*     */               
/* 118 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.popup_borders"), currentStyle, baseStyle, 0, 1, ImGuiStyle::getPopupBorderSize, ImGuiStyle::setPopupBorderSize);
/*     */               
/* 120 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.frame_borders"), currentStyle, baseStyle, 0, 1, ImGuiStyle::getFrameBorderSize, ImGuiStyle::setFrameBorderSize);
/*     */               
/* 122 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.tab_borders"), currentStyle, baseStyle, 0, 1, ImGuiStyle::getTabBorderSize, ImGuiStyle::setTabBorderSize);
/*     */               
/* 124 */               ImGui.unindent();
/*     */             } 
/* 126 */             if (ImGui.collapsingHeader(AxiomI18n.get("axiom.editorui.window.style_editor.rounding_category"))) {
/* 127 */               ImGui.indent();
/* 128 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.window_rounding"), currentStyle, baseStyle, 0, 12, ImGuiStyle::getWindowRounding, ImGuiStyle::setWindowRounding);
/*     */               
/* 130 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.child_rounding"), currentStyle, baseStyle, 0, 12, ImGuiStyle::getChildRounding, ImGuiStyle::setChildRounding);
/*     */               
/* 132 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.popup_rounding"), currentStyle, baseStyle, 0, 12, ImGuiStyle::getPopupRounding, ImGuiStyle::setPopupRounding);
/*     */               
/* 134 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.frame_rounding"), currentStyle, baseStyle, 0, 12, ImGuiStyle::getFrameRounding, ImGuiStyle::setFrameRounding);
/*     */               
/* 136 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.tab_rounding"), currentStyle, baseStyle, 0, 12, ImGuiStyle::getTabRounding, ImGuiStyle::setTabRounding);
/*     */               
/* 138 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.scrollbar_rounding"), currentStyle, baseStyle, 0, 12, ImGuiStyle::getScrollbarRounding, ImGuiStyle::setScrollbarRounding);
/*     */               
/* 140 */               renderVarChanger1(AxiomI18n.get("axiom.editorui.window.style_editor.slider_grab_rounding"), currentStyle, baseStyle, 0, 12, ImGuiStyle::getGrabRounding, ImGuiStyle::setGrabRounding);
/*     */               
/* 142 */               ImGui.unindent();
/*     */             } 
/*     */           } 
/* 145 */           ImGui.endChild();
/* 146 */         } else if (showColorOptions) {
/* 147 */           if (ImGui.beginChild("##ColorChild", 0.0F, -2.0F)) {
/* 148 */             if (ImGui.collapsingHeader(AxiomI18n.get("axiom.editorui.window.style_editor.text_category"))) {
/* 149 */               ImGui.indent();
/* 150 */               renderColorChanger(currentStyle, baseStyle, 0, AxiomI18n.get("axiom.editorui.window.style_editor.text"));
/* 151 */               renderColorChanger(currentStyle, baseStyle, 1, AxiomI18n.get("axiom.editorui.window.style_editor.disabled_text"));
/* 152 */               ImGui.unindent();
/*     */             } 
/* 154 */             if (ImGui.collapsingHeader(AxiomI18n.get("axiom.editorui.window.style_editor.window_category"))) {
/* 155 */               ImGui.indent();
/* 156 */               renderColorChanger(currentStyle, baseStyle, 2, AxiomI18n.get("axiom.editorui.window.style_editor.window_background"));
/* 157 */               renderColorChanger(currentStyle, baseStyle, 4, AxiomI18n.get("axiom.editorui.window.style_editor.popup_background"));
/* 158 */               renderColorChanger(currentStyle, baseStyle, 5, AxiomI18n.get("axiom.editorui.window.style_editor.border_color"));
/* 159 */               renderColorChanger(currentStyle, baseStyle, 10, AxiomI18n.get("axiom.editorui.window.style_editor.title_background"));
/* 160 */               renderColorChanger(currentStyle, baseStyle, 11, AxiomI18n.get("axiom.editorui.window.style_editor.title_background_active"));
/* 161 */               renderColorChanger(currentStyle, baseStyle, 12, AxiomI18n.get("axiom.editorui.window.style_editor.title_background_collapsed"));
/* 162 */               renderColorChanger(currentStyle, baseStyle, 30, AxiomI18n.get("axiom.editorui.window.style_editor.resize_grip"));
/* 163 */               renderColorChanger(currentStyle, baseStyle, 31, AxiomI18n.get("axiom.editorui.window.style_editor.resize_grip_hovered"));
/* 164 */               renderColorChanger(currentStyle, baseStyle, 32, AxiomI18n.get("axiom.editorui.window.style_editor.resize_grip_active"));
/* 165 */               ImGui.unindent();
/*     */             } 
/* 167 */             if (ImGui.collapsingHeader(AxiomI18n.get("axiom.editorui.window.style_editor.frame_category"))) {
/* 168 */               ImGui.indent();
/* 169 */               renderColorChanger(currentStyle, baseStyle, 7, AxiomI18n.get("axiom.editorui.window.style_editor.frame_background"));
/* 170 */               renderColorChanger(currentStyle, baseStyle, 8, AxiomI18n.get("axiom.editorui.window.style_editor.frame_background_hovered"));
/* 171 */               renderColorChanger(currentStyle, baseStyle, 9, AxiomI18n.get("axiom.editorui.window.style_editor.frame_background_active"));
/* 172 */               ImGui.unindent();
/*     */             } 
/* 174 */             if (ImGui.collapsingHeader(AxiomI18n.get("axiom.editorui.window.style_editor.widget_category"))) {
/* 175 */               ImGui.indent();
/* 176 */               renderColorChanger(currentStyle, baseStyle, 18, AxiomI18n.get("axiom.editorui.window.style_editor.checkmark"));
/* 177 */               renderColorChanger(currentStyle, baseStyle, 21, AxiomI18n.get("axiom.editorui.window.style_editor.button"));
/* 178 */               renderColorChanger(currentStyle, baseStyle, 22, AxiomI18n.get("axiom.editorui.window.style_editor.button_hovered"));
/* 179 */               renderColorChanger(currentStyle, baseStyle, 23, AxiomI18n.get("axiom.editorui.window.style_editor.button_active"));
/* 180 */               renderColorChanger(currentStyle, baseStyle, 19, AxiomI18n.get("axiom.editorui.window.style_editor.slider_grab"));
/* 181 */               renderColorChanger(currentStyle, baseStyle, 20, AxiomI18n.get("axiom.editorui.window.style_editor.slider_grab_active"));
/* 182 */               renderColorChanger(currentStyle, baseStyle, 24, AxiomI18n.get("axiom.editorui.window.style_editor.header"));
/* 183 */               renderColorChanger(currentStyle, baseStyle, 25, AxiomI18n.get("axiom.editorui.window.style_editor.header_hovered"));
/* 184 */               renderColorChanger(currentStyle, baseStyle, 26, AxiomI18n.get("axiom.editorui.window.style_editor.header_active"));
/* 185 */               renderColorChanger(currentStyle, baseStyle, 27, AxiomI18n.get("axiom.editorui.window.style_editor.separator"));
/* 186 */               renderColorChanger(currentStyle, baseStyle, 28, AxiomI18n.get("axiom.editorui.window.style_editor.separator_hovered"));
/* 187 */               renderColorChanger(currentStyle, baseStyle, 29, AxiomI18n.get("axiom.editorui.window.style_editor.separator_active"));
/* 188 */               renderColorChanger(currentStyle, baseStyle, 33, AxiomI18n.get("axiom.editorui.window.style_editor.tab"));
/* 189 */               renderColorChanger(currentStyle, baseStyle, 34, AxiomI18n.get("axiom.editorui.window.style_editor.tab_hovered"));
/* 190 */               renderColorChanger(currentStyle, baseStyle, 35, AxiomI18n.get("axiom.editorui.window.style_editor.tab_active"));
/* 191 */               renderColorChanger(currentStyle, baseStyle, 36, AxiomI18n.get("axiom.editorui.window.style_editor.unfocused_tab"));
/* 192 */               renderColorChanger(currentStyle, baseStyle, 37, AxiomI18n.get("axiom.editorui.window.style_editor.unfocused_tab_active"));
/* 193 */               renderColorChanger(currentStyle, baseStyle, 46, AxiomI18n.get("axiom.editorui.window.style_editor.table_border_light"));
/* 194 */               renderColorChanger(currentStyle, baseStyle, 45, AxiomI18n.get("axiom.editorui.window.style_editor.table_border_strong"));
/* 195 */               ImGui.unindent();
/*     */             } 
/* 197 */             if (ImGui.collapsingHeader(AxiomI18n.get("axiom.editorui.window.style_editor.scrollbar_category"))) {
/* 198 */               ImGui.indent();
/* 199 */               renderColorChanger(currentStyle, baseStyle, 14, AxiomI18n.get("axiom.editorui.window.style_editor.scrollbar_background"));
/* 200 */               renderColorChanger(currentStyle, baseStyle, 15, AxiomI18n.get("axiom.editorui.window.style_editor.scrollbar_grab"));
/* 201 */               renderColorChanger(currentStyle, baseStyle, 16, AxiomI18n.get("axiom.editorui.window.style_editor.scrollbar_grab_hovered"));
/* 202 */               renderColorChanger(currentStyle, baseStyle, 17, AxiomI18n.get("axiom.editorui.window.style_editor.scrollbar_grab_active"));
/* 203 */               ImGui.unindent();
/*     */             } 
/* 205 */             if (ImGui.collapsingHeader(AxiomI18n.get("axiom.editorui.window.style_editor.other_category"))) {
/* 206 */               ImGui.indent();
/* 207 */               renderColorChanger(currentStyle, baseStyle, 13, AxiomI18n.get("axiom.editorui.window.style_editor.menu_bar_background"));
/* 208 */               renderColorChanger(currentStyle, baseStyle, 50, AxiomI18n.get("axiom.editorui.window.style_editor.drag_drop_target"));
/* 209 */               renderColorChanger(currentStyle, baseStyle, 38, AxiomI18n.get("axiom.editorui.window.style_editor.docking_preview"));
/* 210 */               renderColorChanger(currentStyle, baseStyle, 39, AxiomI18n.get("axiom.editorui.window.style_editor.docking_empty_background"));
/* 211 */               ImGui.unindent();
/*     */             } 
/*     */           } 
/* 214 */           ImGui.endChild();
/*     */         } 
/* 216 */         ImGui.tableNextColumn();
/* 217 */         ImGui.text("Text");
/* 218 */         ImGui.textDisabled("Disabled Text");
/* 219 */         ImGui.inputText("Text Input", demoTextInput);
/* 220 */         if (ImGui.button("Button")) {
/* 221 */           ImGui.openPopup("##DemoPopup");
/*     */         }
/* 223 */         if (ImGui.checkbox("Checkbox", demoCheckbox)) {
/* 224 */           demoCheckbox = !demoCheckbox;
/*     */         }
/* 226 */         if (ImGui.beginPopup("##DemoPopup")) {
/* 227 */           ImGui.text("Demo Popup!");
/* 228 */           ImGui.endPopup();
/*     */         } 
/* 230 */         ImGui.sliderInt("Slider", demoIntSlider, 0, 100);
/* 231 */         if (ImGui.collapsingHeader("Collapsing Header")) {
/* 232 */           ImGui.indent();
/* 233 */           ImGui.text("Hello There!");
/* 234 */           ImGui.unindent();
/*     */         } 
/* 236 */         ImGuiHelper.separatorWithText("Separator");
/* 237 */         if (ImGui.beginTabBar("##DemoTabBar")) {
/* 238 */           if (ImGui.beginTabItem("Tab1")) {
/* 239 */             ImGui.text("Contents1");
/* 240 */             ImGui.endTabItem();
/*     */           } 
/* 242 */           if (ImGui.beginTabItem("Tab2")) {
/* 243 */             ImGui.text("Contents2");
/* 244 */             ImGui.endTabItem();
/*     */           } 
/* 246 */           if (ImGui.beginTabItem("Tab3")) {
/* 247 */             ImGui.text("Contents3");
/* 248 */             ImGui.endTabItem();
/*     */           } 
/* 250 */           ImGui.endTabBar();
/*     */         } 
/* 252 */         if (ImGui.beginChild("##ScrollChild", 0.0F, 50.0F, true, 2048)) {
/* 253 */           ImGui.text("Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.");
/*     */         }
/* 255 */         ImGui.endChild();
/* 256 */         if (ImGui.beginTable("##DemoTable", 2, 1920)) {
/* 257 */           ImGui.tableNextColumn();
/* 258 */           ImGui.text("Table 0,0");
/* 259 */           ImGui.tableNextColumn();
/* 260 */           ImGui.text("Table 1,0");
/* 261 */           ImGui.tableNextColumn();
/* 262 */           ImGui.text("Table 0,1");
/* 263 */           ImGui.tableNextColumn();
/* 264 */           ImGui.text("Table 1,1");
/* 265 */           ImGui.endTable();
/*     */         } 
/* 267 */         ImGui.endTable();
/*     */       } 
/*     */     } 
/* 270 */     EditorWindowType.STYLE_EDITOR.end();
/*     */   }
/*     */   
/*     */   private static void renderColorChanger(ImGuiStyle currentStyle, ImGuiStyle baseStyle, int colId, String name) {
/* 274 */     currentStyle.getColor(colId, colorBuf);
/* 275 */     colorBufArr[0] = colorBuf.x;
/* 276 */     colorBufArr[1] = colorBuf.y;
/* 277 */     colorBufArr[2] = colorBuf.z;
/* 278 */     colorBufArr[3] = colorBuf.w;
/*     */     
/* 280 */     ImGui.pushID(colId);
/* 281 */     int flags = 327712;
/* 282 */     if (ImGui.colorEdit4(name, colorBufArr, 327712)) {
/* 283 */       currentStyle.setColor(colId, colorBufArr[0], colorBufArr[1], colorBufArr[2], colorBufArr[3]);
/*     */     }
/*     */     
/* 286 */     baseStyle.getColor(colId, colorBuf);
/* 287 */     if (colorBufArr[0] != colorBuf.x || colorBufArr[1] != colorBuf.y || colorBufArr[2] != colorBuf.z || colorBufArr[3] != colorBuf.w) {
/* 288 */       ImGui.sameLine();
/* 289 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.style_editor.revert"))) {
/* 290 */         currentStyle.setColor(colId, colorBuf.x, colorBuf.y, colorBuf.z, colorBuf.w);
/*     */       }
/*     */     } 
/* 293 */     ImGui.popID();
/*     */   }
/*     */ 
/*     */   
/*     */   private static void renderVarChanger1(String name, ImGuiStyle currentStyle, ImGuiStyle baseStyle, int min, int max, StyleHelper.VarGetter1 getter, StyleHelper.VarSetter1 setter) {
/* 298 */     float value = getter.get(currentStyle);
/*     */     
/* 300 */     if (min == 0 && max == 1) {
/* 301 */       if (ImGui.checkbox(name, (value > 0.5D))) {
/* 302 */         setter.set(currentStyle, (value < 0.5D) ? 1.0F : 0.0F);
/*     */       }
/*     */     } else {
/* 305 */       colorBufArr[0] = value;
/* 306 */       ImGui.setNextItemWidth(150.0F);
/* 307 */       if (ImGui.sliderFloat(name, colorBufArr, min, max, "%.0f")) {
/* 308 */         setter.set(currentStyle, colorBufArr[0]);
/*     */       }
/*     */     } 
/*     */     
/* 312 */     float baseValue = getter.get(baseStyle);
/* 313 */     if (baseValue != value) {
/* 314 */       ImGui.sameLine();
/* 315 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.style_editor.revert") + "##Revert" + AxiomI18n.get("axiom.editorui.window.style_editor.revert")))
/* 316 */         setter.set(currentStyle, baseValue); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\StyleEditorWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */