/*    */ package com.moulberry.axiom.editor.windows.operations;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.operations.AnalyzeBlocksOperation;
/*    */ import imgui.ImGui;
/*    */ import java.text.NumberFormat;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AnalyzeBlocksWindow
/*    */ {
/* 14 */   private static AnalyzeBlocksOperation.Information blockCountInformation = null;
/*    */   private static boolean filterBlockEntities = false;
/*    */   
/*    */   public static void render() {
/* 18 */     if (!EditorWindowType.ANALYZE.isOpen())
/*    */       return; 
/* 20 */     if (EditorWindowType.ANALYZE.begin("###AnalyzeBlocks", true)) {
/* 21 */       if (blockCountInformation != null && 
/* 22 */         ImGui.beginTable("##BlockCounts", 3, 1920)) {
/* 23 */         ImGui.tableNextColumn();
/*    */         
/* 25 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.analyze.block_type"));
/* 26 */         ImGui.tableNextColumn();
/* 27 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.analyze.block_count"));
/* 28 */         ImGui.tableNextColumn();
/* 29 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.analyze.block_distribution"));
/* 30 */         ImGui.tableNextColumn();
/*    */         
/* 32 */         ImGui.tableNextColumn();
/* 33 */         ImGui.tableNextColumn();
/* 34 */         ImGui.tableNextColumn();
/*    */         
/* 36 */         for (AnalyzeBlocksOperation.InformationEntry entry : blockCountInformation.list()) {
/* 37 */           String countString = NumberFormat.getInstance().format(entry.count());
/* 38 */           String blockName = AxiomI18n.get(entry.block().axiom$translationKey());
/*    */           
/* 40 */           float ratio = entry.count() * 100.0F / blockCountInformation.total();
/*    */           
/* 42 */           ImGui.text(blockName);
/* 43 */           ImGui.tableNextColumn();
/* 44 */           ImGui.text(countString);
/* 45 */           ImGui.tableNextColumn();
/* 46 */           ImGui.text(String.format("%.1f%%", new Object[] { Float.valueOf(ratio) }));
/* 47 */           ImGui.tableNextColumn();
/*    */         } 
/*    */         
/* 50 */         ImGui.tableNextColumn();
/* 51 */         ImGui.tableNextColumn();
/* 52 */         ImGui.tableNextColumn();
/*    */         
/* 54 */         ImGui.text(AxiomI18n.get("axiom.editorui.window.block_distribution_total"));
/* 55 */         ImGui.tableNextColumn();
/* 56 */         ImGui.text(NumberFormat.getInstance().format(blockCountInformation.total()));
/* 57 */         ImGui.tableNextColumn();
/* 58 */         ImGui.text("100.0%");
/*    */         
/* 60 */         ImGui.endTable();
/*    */       } 
/*    */ 
/*    */       
/* 64 */       if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.analyze.filter_block_entities"), filterBlockEntities)) {
/* 65 */         filterBlockEntities = !filterBlockEntities;
/*    */       }
/*    */       
/* 68 */       boolean disable = Selection.getSelectionBuffer().isEmpty();
/* 69 */       if (disable) ImGui.beginDisabled(); 
/* 70 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.analyze.do_analyze"))) {
/* 71 */         blockCountInformation = AnalyzeBlocksOperation.analyze(filterBlockEntities);
/*    */       }
/* 73 */       if (disable) ImGui.endDisabled();
/*    */       
/* 75 */       ImGui.sameLine();
/* 76 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.analyze.clear_information"))) {
/* 77 */         blockCountInformation = null;
/*    */       }
/*    */     } 
/* 80 */     EditorWindowType.ANALYZE.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\AnalyzeBlocksWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */