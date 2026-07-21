/*    */ package com.moulberry.axiom.editor.windows;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import com.moulberry.axiom.editor.BlockList;
/*    */ import com.moulberry.axiom.editor.EditorWindowType;
/*    */ import com.moulberry.axiom.editor.ImGuiHelper;
/*    */ import com.moulberry.axiom.editor.palette.ActiveBlockHistory;
/*    */ import com.moulberry.axiom.editor.tutorial.TutorialManager;
/*    */ import com.moulberry.axiom.editor.tutorial.TutorialStage;
/*    */ import com.moulberry.axiom.editor.widgets.BlockStateWidget;
/*    */ import com.moulberry.axiom.i18n.AxiomI18n;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_2246;
/*    */ 
/*    */ 
/*    */ public class CurrentBlockWindow
/*    */ {
/* 18 */   private static final BlockStateWidget blockStateWidget = new BlockStateWidget(class_2246.field_10340);
/*    */   
/*    */   public static void render(ActiveBlockHistory activeBlockHistory, BlockList blockList) {
/* 21 */     boolean showTutorial = (TutorialManager.getCurrentStage() == TutorialStage.ACTIVE_BLOCK);
/* 22 */     if (!EditorWindowType.ACTIVE_BLOCK.isOpen() && !showTutorial)
/*    */       return; 
/* 24 */     if (EditorWindowType.ACTIVE_BLOCK.begin("###ActiveBlock", true)) {
/* 25 */       CustomBlockState blockState = activeBlockHistory.getActive();
/* 26 */       blockStateWidget.setBlockState(blockState);
/*    */       
/* 28 */       blockStateWidget.renderBlockSwitcher(blockList, "Block");
/* 29 */       ImGui.sameLine();
/*    */ 
/*    */       
/* 32 */       ImGui.beginGroup();
/* 33 */       ImGuiHelper.pushStyleVar(14, ImGui.getStyle().getItemSpacingX(), 1.0F);
/* 34 */       ImGui.text(AxiomI18n.get(blockState.getCustomBlock().axiom$translationKey()));
/* 35 */       ImGui.text(blockState.getCustomBlock().axiom$getResourceLocation().toString());
/* 36 */       if (blockStateWidget.hasEditableProperties()) {
/* 37 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.active_block.edit_properties_below"));
/*    */       }
/* 39 */       ImGuiHelper.popStyleVar();
/* 40 */       ImGui.endGroup();
/*    */       
/* 42 */       blockStateWidget.renderPropertySettings("Block", ImGui.isWindowDocked());
/* 43 */       activeBlockHistory.setActive(blockStateWidget.getBlockState());
/*    */       
/* 45 */       if (showTutorial) {
/* 46 */         TutorialStage.ACTIVE_BLOCK.render(ImGui.getWindowPos(), ImGui.getWindowSize());
/*    */       }
/* 48 */     } else if (showTutorial) {
/* 49 */       TutorialManager.nextTutorialStage();
/*    */     } 
/* 51 */     EditorWindowType.ACTIVE_BLOCK.end();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\CurrentBlockWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */