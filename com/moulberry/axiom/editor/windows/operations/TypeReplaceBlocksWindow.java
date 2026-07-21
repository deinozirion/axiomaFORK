/*    */ package com.moulberry.axiom.editor.windows.operations;
/*    */ 
/*    */ import com.moulberry.axiom.block_maps.FamilyMap;
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import com.moulberry.axiom.editor.BlockList;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.widgets.BlockStateWidget;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.operations.TypeReplaceOperation;
/*    */ import imgui.ImGui;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.class_2246;
/*    */ import net.minecraft.class_2680;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TypeReplaceBlocksWindow
/*    */ {
/* 21 */   private static final BlockStateWidget fromWidget = new BlockStateWidget(class_2246.field_10340);
/* 22 */   private static final BlockStateWidget toWidget = new BlockStateWidget(class_2246.field_10474);
/*    */   static {
/* 24 */     Predicate<CustomBlockState> blockFamilyFilter = blockState -> (FamilyMap.getFamilyForBase(blockState.getVanillaState().method_26204()) != null);
/* 25 */     fromWidget.setFilter(blockFamilyFilter);
/* 26 */     toWidget.setFilter(blockFamilyFilter);
/*    */   }
/*    */   
/*    */   public static void render(BlockList blockList) {
/* 30 */     if (!EditorWindowType.TYPE_REPLACE.isOpen())
/*    */       return; 
/* 32 */     if (EditorWindowType.TYPE_REPLACE.begin("###TypeReplaceBlocks", true)) {
/* 33 */       boolean docked = ImGui.isWindowDocked();
/*    */       
/* 35 */       float start = ImGui.getCursorPosX();
/* 36 */       float width = 140.0F;
/*    */       
/* 38 */       if (ImGui.beginTable("##Table", 2, 33280)) {
/* 39 */         ImGui.tableNextColumn();
/*    */         
/* 41 */         String from = AxiomI18n.get("axiom.widget.from_block");
/* 42 */         String to = AxiomI18n.get("axiom.widget.to_block");
/*    */         
/* 44 */         if (!docked) {
/* 45 */           ImGui.textDisabled(from);
/* 46 */           ImGui.tableNextColumn();
/* 47 */           ImGui.textDisabled(to);
/* 48 */           ImGui.tableNextColumn();
/*    */         } 
/*    */         
/* 51 */         fromWidget.renderBlockSwitcher(blockList, "From");
/*    */         
/* 53 */         ImGui.tableNextColumn();
/*    */         
/* 55 */         toWidget.renderBlockSwitcher(blockList, "To");
/*    */         
/* 57 */         ImGui.sameLine(0.0F, 0.0F);
/* 58 */         width = Math.max(width, ImGui.getCursorPosX() - start);
/* 59 */         ImGui.dummy(0.0F, 0.0F);
/*    */         
/* 61 */         ImGui.endTable();
/*    */       } 
/*    */       
/* 64 */       boolean disable = Selection.getSelectionBuffer().isEmpty();
/* 65 */       if (disable) ImGui.beginDisabled(); 
/* 66 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.replace.do_replace"), width, 0.0F)) {
/* 67 */         class_2680 first = fromWidget.getBlockState().getVanillaState();
/* 68 */         class_2680 second = toWidget.getBlockState().getVanillaState();
/*    */         
/* 70 */         FamilyMap.AxiomBlockFamily firstFamily = FamilyMap.getFamilyForBase(first.method_26204());
/* 71 */         FamilyMap.AxiomBlockFamily secondFamily = FamilyMap.getFamilyForBase(second.method_26204());
/*    */         
/* 73 */         if (firstFamily != null && secondFamily != null) {
/* 74 */           TypeReplaceOperation.replace(firstFamily, secondFamily);
/*    */         }
/*    */       } 
/* 77 */       if (disable) ImGui.endDisabled(); 
/*    */     } 
/* 79 */     EditorWindowType.TYPE_REPLACE.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\TypeReplaceBlocksWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */