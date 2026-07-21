/*    */ package com.moulberry.axiom.editor.styles;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import imgui.ImGui;
/*    */ import imgui.ImGuiStyle;
/*    */ import imgui.type.ImString;
/*    */ 
/*    */ 
/*    */ public class StyleManager
/*    */ {
/* 12 */   private static int baseStyleIndex = 0;
/* 13 */   private static final ImString customThemeName = new ImString(64);
/*    */   
/*    */   public static void initialize() {
/* 16 */     if (Axiom.configuration.internal.savedCustomTheme != null) {
/* 17 */       StyleHelper.Theme theme = StyleHelper.Theme.convertFromBase64(Axiom.configuration.internal.savedCustomTheme.trim());
/* 18 */       if (theme != null) loadTheme(theme); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public static ImGuiStyle getBaseStyle() {
/* 23 */     return BuiltinStyles.BASE_STYLES[baseStyleIndex];
/*    */   }
/*    */   
/*    */   public static int getBaseStyleIndex() {
/* 27 */     return baseStyleIndex;
/*    */   }
/*    */   
/*    */   public static ImString getCustomThemeName() {
/* 31 */     return customThemeName;
/*    */   }
/*    */   
/*    */   public static StyleHelper.Theme createTheme() {
/* 35 */     if (ImGui.getCurrentContext().isNotValidPtr()) {
/* 36 */       return null;
/*    */     }
/*    */     
/* 39 */     StyleHelper.ModifiedStyleValues modified = StyleHelper.calcModifiedStyleValues(getBaseStyle(), ImGui.getStyle());
/* 40 */     String themeId = BuiltinStyles.getStringId(baseStyleIndex);
/* 41 */     return new StyleHelper.Theme(ImGuiHelper.getString(getCustomThemeName()), themeId, modified);
/*    */   }
/*    */   
/*    */   public static void loadTheme(StyleHelper.Theme theme) {
/* 45 */     customThemeName.set(theme.name());
/* 46 */     int styleIndex = BuiltinStyles.getIndexForStringId(theme.baseTheme());
/* 47 */     resetToBaseStyle(styleIndex);
/* 48 */     StyleHelper.applyModifiedStyleValues(ImGui.getStyle(), theme.values());
/*    */   }
/*    */   
/*    */   public static void switchBaseStyle(int newBaseStyleIndex) {
/* 52 */     StyleHelper.ModifiedStyleValues modified = StyleHelper.calcModifiedStyleValues(getBaseStyle(), ImGui.getStyle());
/* 53 */     baseStyleIndex = newBaseStyleIndex;
/* 54 */     StyleHelper.copyStyleValues(getBaseStyle(), ImGui.getStyle());
/* 55 */     StyleHelper.applyModifiedStyleValues(ImGui.getStyle(), modified);
/*    */   }
/*    */   
/*    */   public static void resetToBaseStyle(int baseStyleIndex) {
/* 59 */     StyleManager.baseStyleIndex = baseStyleIndex;
/* 60 */     StyleHelper.copyStyleValues(getBaseStyle(), ImGui.getStyle());
/*    */   }
/*    */   
/*    */   public static void reset() {
/* 64 */     StyleHelper.copyStyleValues(getBaseStyle(), ImGui.getStyle());
/* 65 */     getCustomThemeName().set("");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\styles\StyleManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */