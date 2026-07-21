/*    */ package com.moulberry.axiom.editor.styles;
/*    */ 
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import imgui.ImGui;
/*    */ import imgui.ImGuiStyle;
/*    */ 
/*    */ public class BuiltinStyles
/*    */ {
/*  9 */   public static final ImGuiStyle IMGUI_DARK = new ImGuiStyle();
/*    */   static {
/* 11 */     ImGui.styleColorsDark(IMGUI_DARK);
/*    */   }
/*    */   
/* 14 */   public static final ImGuiStyle IMGUI_LIGHT = new ImGuiStyle();
/*    */   static {
/* 16 */     ImGui.styleColorsLight(IMGUI_LIGHT);
/*    */   }
/*    */   
/* 19 */   public static final ImGuiStyle[] BASE_STYLES = new ImGuiStyle[] { IMGUI_DARK, IMGUI_LIGHT };
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String[] getBaseStyleNames() {
/* 25 */     return new String[] {
/* 26 */         AxiomI18n.get("axiom.editorui.styles.imgui_dark"), 
/* 27 */         AxiomI18n.get("axiom.editorui.styles.imgui_light")
/*    */       };
/*    */   }
/*    */   
/*    */   public static String getStringId(int index) {
/* 32 */     switch (index) { default: case 1: break; }  return 
/*    */       
/* 34 */       "ImGuiLight";
/*    */   }
/*    */ 
/*    */   
/*    */   public static int getIndexForStringId(String id) {
/* 39 */     switch (id) { default: case "ImGuiLight": break; }  return 
/*    */       
/* 41 */       1;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\styles\BuiltinStyles.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */