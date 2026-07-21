/*    */ package com.moulberry.axiom.editor.windows;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.world_properties.WorldPropertyCategory;
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldPropertiesRegistry;
/*    */ import com.moulberry.axiom.world_properties.client.ClientWorldProperty;
/*    */ import imgui.ImGui;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ public class WorldPropertiesWindow
/*    */ {
/*    */   public static void render() {
/* 19 */     if ((Axiom.getInstance()).serverConfig == null)
/* 20 */       return;  if (!EditorWindowType.WORLD_PROPERTIES.isOpen())
/*    */       return; 
/* 22 */     if (EditorWindowType.WORLD_PROPERTIES.begin("###WorldProperties", true)) {
/* 23 */       if (ClientWorldPropertiesRegistry.PROPERTY_MAP.isEmpty()) {
/* 24 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.world_properties.unavailable"));
/* 25 */         ImGuiHelper.tooltip(AxiomI18n.get("axiom.editorui.window.world_properties.unavailable_description"));
/* 26 */         EditorWindowType.WORLD_PROPERTIES.end();
/*    */         
/*    */         return;
/*    */       } 
/* 30 */       for (Map.Entry<WorldPropertyCategory, List<ClientWorldProperty<?>>> entry : (Iterable<Map.Entry<WorldPropertyCategory, List<ClientWorldProperty<?>>>>)ClientWorldPropertiesRegistry.PROPERTY_LIST.entrySet()) {
/* 31 */         if (ImGui.collapsingHeader(((WorldPropertyCategory)entry.getKey()).getLocalizedName())) {
/* 32 */           ImGui.indent(8.0F * EditorUI.getUiScale());
/*    */           
/* 34 */           for (ClientWorldProperty<?> property : entry.getValue()) {
/* 35 */             property.renderImgui();
/*    */           }
/*    */           
/* 38 */           ImGui.unindent(8.0F * EditorUI.getUiScale());
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 43 */     EditorWindowType.WORLD_PROPERTIES.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\WorldPropertiesWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */