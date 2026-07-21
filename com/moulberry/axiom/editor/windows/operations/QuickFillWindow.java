/*    */ package com.moulberry.axiom.editor.windows.operations;
/*    */ 
/*    */ import com.moulberry.axiom.clipboard.Placement;
/*    */ import com.moulberry.axiom.clipboard.Selection;
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import com.moulberry.axiom.editor.BlockList;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*    */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import com.moulberry.axiom.operations.FillOperation;
/*    */ import com.moulberry.axiom.tools.ToolManager;
/*    */ 
/*    */ 
/*    */ public class QuickFillWindow
/*    */ {
/* 17 */   private static final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*    */   public static boolean openQuickFillWindow = false;
/*    */   
/*    */   public static void render(BlockList blockList) {
/* 21 */     if (Placement.INSTANCE.isPlacing())
/*    */       return; 
/* 23 */     boolean open = (EditorUI.canProcessKeybinds && Keybinds.QUICK_FILL.isPressed(false) && !Selection.getSelectionBuffer().isEmpty());
/* 24 */     if (open || openQuickFillWindow) {
/* 25 */       if (ToolManager.isToolActive()) ToolManager.getCurrentTool().reset(); 
/* 26 */       if (Selection.getSelectionBuffer().isEmpty())
/*    */         return; 
/* 28 */       selectBlockWidget.open();
/* 29 */       openQuickFillWindow = false;
/* 30 */     } else if (Selection.getSelectionBuffer().isEmpty()) {
/*    */       return;
/*    */     } 
/*    */     
/* 34 */     selectBlockWidget.render(AxiomI18n.get("axiom.keybinds.quick_fill.fill_with"), blockList);
/* 35 */     CustomBlockState blockState = selectBlockWidget.getResultState();
/* 36 */     if (blockState != null) FillOperation.fill(blockState.getVanillaState()); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\QuickFillWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */