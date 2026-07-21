/*    */ package com.moulberry.axiom.editor.windows;
/*    */ 
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import imgui.ImGui;
/*    */ import imgui.ImGuiViewport;
/*    */ import imgui.ImVec2;
/*    */ import net.minecraft.class_276;
/*    */ import net.minecraft.class_310;
/*    */ 
/*    */ public class DebugInfoWindow
/*    */ {
/*    */   public static void render() {
/* 14 */     if (!EditorWindowType.DEBUG_INFO.isOpen())
/*    */       return; 
/* 16 */     ImGui.setNextWindowSize(350.0F, 0.0F);
/* 17 */     if (EditorWindowType.DEBUG_INFO.begin("###DebugInfo", true)) {
/* 18 */       ImGuiViewport viewport = ImGui.getMainViewport();
/* 19 */       class_310 minecraft = class_310.method_1551();
/* 20 */       class_276 mainRenderTarget = minecraft.method_1522();
/*    */       
/* 22 */       ImVec2 dpiScale = EditorUI.getIO().getDisplayFramebufferScale();
/*    */       
/* 24 */       ImGui.text("Window = " + floatToString(viewport.getSizeX()) + "x" + floatToString(viewport.getSizeY()));
/* 25 */       ImGui.text("MC FBO = " + floatToString(mainRenderTarget.field_1482) + "x" + floatToString(mainRenderTarget.field_1481));
/* 26 */       ImGui.text("DPI Scale = " + floatToString(dpiScale.x) + "x" + floatToString(dpiScale.y));
/*    */     } 
/*    */     
/* 29 */     EditorWindowType.DEBUG_INFO.end();
/*    */   }
/*    */   
/*    */   public static String floatToString(float f) {
/* 33 */     if (f % 1.0F == 0.0F) {
/* 34 */       return String.valueOf((int)f);
/*    */     }
/* 36 */     return String.valueOf(f);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\DebugInfoWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */