/*     */ package com.moulberry.axiom.editor.windows.operations;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlock;
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import com.moulberry.axiom.editor.BlockList;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.widgets.BlockConditionWidget;
/*     */ import com.moulberry.axiom.editor.widgets.BlockStateWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.operations.ReplaceCopyPropertiesOperation;
/*     */ import com.moulberry.axiom.operations.ReplaceOperation;
/*     */ import com.moulberry.axiom.utils.BlockCondition;
/*     */ import imgui.ImGui;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2769;
/*     */ 
/*     */ 
/*     */ public class ReplaceBlocksWindow
/*     */ {
/*  21 */   private static final BlockConditionWidget blockConditionWidget = new BlockConditionWidget(class_2246.field_10340);
/*  22 */   private static final BlockStateWidget blockStateWidget = new BlockStateWidget(class_2246.field_10474);
/*     */   
/*     */   private static boolean copyProperties = false;
/*     */   
/*     */   public static void render(BlockList blockList) {
/*  27 */     if (!EditorWindowType.REPLACE.isOpen())
/*     */       return; 
/*  29 */     if (EditorWindowType.REPLACE.begin("###ReplaceBlocks", true)) {
/*  30 */       boolean docked = ImGui.isWindowDocked();
/*     */       
/*  32 */       float start = ImGui.getCursorPosX();
/*  33 */       float width = 140.0F;
/*     */       
/*  35 */       if (ImGui.beginTable("##Table", 2, 33280)) {
/*  36 */         ImGui.tableNextColumn();
/*     */         
/*  38 */         String from = AxiomI18n.get("axiom.widget.from_block");
/*  39 */         String to = AxiomI18n.get("axiom.widget.to_block");
/*  40 */         String properties = AxiomI18n.get("axiom.widget.block_properties");
/*     */         
/*  42 */         if (!docked) {
/*  43 */           ImGui.textDisabled(from);
/*  44 */           ImGui.tableNextColumn();
/*  45 */           ImGui.textDisabled(to);
/*  46 */           ImGui.tableNextColumn();
/*     */         } 
/*     */         
/*  49 */         blockConditionWidget.renderBlockSwitcher(blockList, "From");
/*     */         
/*  51 */         ImGui.tableNextColumn();
/*     */         
/*  53 */         blockStateWidget.renderBlockSwitcher(blockList, "To");
/*     */         
/*  55 */         ImGui.sameLine(0.0F, 0.0F);
/*  56 */         width = Math.max(width, ImGui.getCursorPosX() - start);
/*  57 */         ImGui.dummy(0.0F, 0.0F);
/*     */         
/*  59 */         if (!copyProperties) {
/*  60 */           ImGui.tableNextColumn();
/*     */           
/*  62 */           if (blockConditionWidget.hasEditableProperties()) {
/*  63 */             ImGui.textDisabled(properties);
/*  64 */             float propertyWidth = blockConditionWidget.renderPropertySettings("From", docked).width();
/*  65 */             width = Math.max(width, propertyWidth * 2.0F + 5.0F);
/*     */           } 
/*     */           
/*  68 */           ImGui.tableNextColumn();
/*     */           
/*  70 */           if (blockStateWidget.hasEditableProperties()) {
/*  71 */             ImGui.textDisabled(properties);
/*  72 */             float propertyWidth = blockStateWidget.renderPropertySettings("To", docked);
/*  73 */             width = Math.max(width, propertyWidth * 2.0F + 5.0F);
/*     */           } 
/*     */         } 
/*     */         
/*  77 */         ImGui.endTable();
/*     */       } 
/*     */       
/*  80 */       CustomBlock fromBlock = blockConditionWidget.getBlock();
/*  81 */       CustomBlockState toBlockState = blockStateWidget.getBlockState();
/*     */       
/*  83 */       boolean sharesProperties = false;
/*  84 */       if (fromBlock != null && toBlockState != null) {
/*  85 */         for (class_2769<?> property : (Iterable<class_2769<?>>)blockConditionWidget.getBlock().axiom$getProperties()) {
/*  86 */           if (toBlockState.axiomHasProperty(property)) {
/*  87 */             sharesProperties = true;
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/*  92 */       if (sharesProperties) {
/*  93 */         if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.replace.copy_properties"), copyProperties)) {
/*  94 */           copyProperties = !copyProperties;
/*     */         }
/*     */       } else {
/*  97 */         copyProperties = false;
/*     */       } 
/*     */       
/* 100 */       boolean disable = (Selection.getSelectionBuffer().isEmpty() || fromBlock == null || toBlockState == null);
/* 101 */       if (disable) ImGui.beginDisabled(); 
/* 102 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.replace.do_replace"), width, 0.0F) && !disable) {
/* 103 */         if (copyProperties) {
/* 104 */           ReplaceCopyPropertiesOperation.replace(BlockCondition.fromCustomBlock(fromBlock), toBlockState);
/*     */         } else {
/* 106 */           ReplaceOperation.replace(blockConditionWidget.createCondition(), toBlockState.getVanillaState());
/*     */         } 
/*     */       }
/* 109 */       if (disable) ImGui.endDisabled(); 
/*     */     } 
/* 111 */     EditorWindowType.REPLACE.end();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\ReplaceBlocksWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */