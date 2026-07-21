/*    */ package com.moulberry.axiom.editor.windows.selection;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.editor.BlockList;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.operations.MaskSelection;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2246;
/*    */ 
/*    */ public class MaskSelectionWindow
/*    */ {
/* 15 */   private static final BlockConditionWidget blockConditionWidget = new BlockConditionWidget(class_2246.field_10340);
/* 16 */   private static float propertiesWidth = -1.0F;
/*    */   
/*    */   public static void render(BlockList blockList) {
/* 19 */     if (!EditorWindowType.FILTER_SELECTION.isOpen())
/*    */       return; 
/* 21 */     if (EditorWindowType.FILTER_SELECTION.begin("###MaskSelection", true)) {
/* 22 */       boolean docked = ImGui.isWindowDocked();
/*    */       
/* 24 */       String name = EditorWindowType.FILTER_SELECTION.getName();
/* 25 */       float currWidth = docked ? ImGui.getContentRegionAvailX() : Math.max(propertiesWidth, ImGuiHelper.calcTextWidth(name) + 40.0F);
/*    */       
/* 27 */       ImGui.setCursorPosX(ImGui.getCursorPosX() + (currWidth - 52.0F) / 2.0F);
/* 28 */       blockConditionWidget.renderBlockSwitcher(blockList, "MaskBlock");
/*    */       
/* 30 */       propertiesWidth = blockConditionWidget.renderPropertySettings("MaskBlock", docked).width();
/*    */       
/* 32 */       boolean disable = Selection.getSelectionBuffer().isEmpty();
/*    */       
/* 34 */       if (disable) ImGui.beginDisabled(); 
/* 35 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.filter_selection.filter") + "###MaskButton", currWidth, 0.0F))
/*    */       {
/* 37 */         MaskSelection.mask(blockConditionWidget.createCondition());
/*    */       }
/* 39 */       if (disable) ImGui.endDisabled(); 
/*    */     } 
/* 41 */     EditorWindowType.FILTER_SELECTION.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\selection\MaskSelectionWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */