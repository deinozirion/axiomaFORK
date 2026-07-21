/*    */ package com.moulberry.axiom.editor.windows;
/*    */ 
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import imgui.ImGui;
/*    */ 
/*    */ public class BrushStudioWindow
/*    */ {
/*    */   public static void render() {
/*  9 */     if (ImGui.begin("Brush Studio")) {
/* 10 */       if (ImGui.beginChild("Category", 175.0F, -1.0F, true)) {
/* 11 */         ImGui.selectable("Shape", true);
/* 12 */         ImGui.selectable("Texture");
/* 13 */         ImGui.selectable("Taper");
/* 14 */         ImGui.selectable("Dynamics");
/*    */       } 
/* 16 */       ImGui.endChild();
/*    */       
/* 18 */       ImGui.sameLine();
/*    */       
/* 20 */       if (ImGui.beginChild("Properties", -175.0F, -1.0F, true)) {
/* 21 */         ImGuiHelper.combo("##Shape", new int[] { 0 }, new String[] { "Sphere", "Cube", "Octahedron", "Cylinder", "Capsule" });
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 29 */         ImGui.text("1");
/* 30 */         ImGui.text("2");
/* 31 */         ImGui.text("3");
/*    */       } 
/* 33 */       ImGui.endChild();
/*    */       
/* 35 */       ImGui.sameLine();
/*    */       
/* 37 */       if (ImGui.beginChild("Preview", -1.0F, -1.0F, true)) {
/* 38 */         ImGui.text("1");
/* 39 */         ImGui.text("2");
/* 40 */         ImGui.text("3");
/*    */       } 
/* 42 */       ImGui.endChild();
/*    */     } 
/*    */     
/* 45 */     ImGui.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\BrushStudioWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */