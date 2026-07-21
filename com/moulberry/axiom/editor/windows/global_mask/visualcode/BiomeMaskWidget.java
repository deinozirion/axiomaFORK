/*     */ package com.moulberry.axiom.editor.windows.global_mask.visualcode;
/*     */ 
/*     */ import com.moulberry.axiom.BiomeDataManager;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.windows.global_mask.ToolMaskWindow;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.BooleanWrapper;
/*     */ import imgui.ImGui;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import net.minecraft.class_1959;
/*     */ import net.minecraft.class_5321;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BiomeMaskWidget
/*     */   extends MaskWidget
/*     */ {
/*  20 */   private final int[] selectedBiome = new int[] { 0 };
/*  21 */   private final List<BiomeWithIndex> filteredBiomes = new ArrayList<>();
/*  22 */   private String biomeFilter = ""; public BiomeMaskWidget() {} private static final class BiomeWithIndex extends Record { private final String prettyName; private final int index;
/*  23 */     private BiomeWithIndex(String prettyName, int index) { this.prettyName = prettyName; this.index = index; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/BiomeMaskWidget$BiomeWithIndex;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #23	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  23 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/BiomeMaskWidget$BiomeWithIndex; } public String prettyName() { return this.prettyName; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/BiomeMaskWidget$BiomeWithIndex;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #23	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/BiomeMaskWidget$BiomeWithIndex; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/BiomeMaskWidget$BiomeWithIndex;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #23	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/global_mask/visualcode/BiomeMaskWidget$BiomeWithIndex;
/*  23 */       //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; }
/*     */      }
/*     */ 
/*     */ 
/*     */   
/*     */   public BiomeMaskWidget(class_5321<class_1959> biome) {
/*  29 */     BiomeDataManager biomeDataManager = BiomeDataManager.get();
/*  30 */     if (biomeDataManager == null)
/*     */       return; 
/*  32 */     List<BiomeDataManager.BiomeDataEntry> biomes = biomeDataManager.biomes();
/*  33 */     if (biomes.isEmpty())
/*     */       return; 
/*  35 */     for (int i = 0; i < biomes.size(); i++) {
/*  36 */       BiomeDataManager.BiomeDataEntry biomeDataEntry = biomes.get(i);
/*  37 */       if (biomeDataEntry.key().equals(biome)) {
/*  38 */         this.selectedBiome[0] = i;
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public MaskWidget copy() {
/*  46 */     BiomeMaskWidget widget = new BiomeMaskWidget();
/*  47 */     widget.selectedBiome[0] = this.selectedBiome[0];
/*  48 */     widget.filteredBiomes.addAll(this.filteredBiomes);
/*  49 */     widget.biomeFilter = this.biomeFilter;
/*  50 */     return widget;
/*     */   }
/*     */ 
/*     */   
/*     */   public void doRender(boolean allowDragDropSource, BooleanWrapper allowDragDropTarget) {
/*  55 */     ImGui.button(AxiomI18n.get("axiom.editorui.window.tool_masks.mask_biome") + " =");
/*  56 */     if (ImGui.isItemHovered()) ImGui.setMouseCursor(7); 
/*  57 */     if (allowDragDropSource && ImGui.beginDragDropSource()) {
/*  58 */       ToolMaskWindow.setDragDroppingWidget(this);
/*  59 */       ImGui.endDragDropSource();
/*     */     } 
/*     */     
/*  62 */     ImGui.sameLine();
/*  63 */     ImGui.setCursorPosX(ImGui.getCursorPosX() - ImGui.getStyle().getItemSpacingX());
/*     */     
/*  65 */     boolean changed = false;
/*     */     
/*  67 */     BiomeDataManager biomeDataManager = BiomeDataManager.get();
/*  68 */     if (biomeDataManager == null) {
/*  69 */       ImGui.text(AxiomI18n.get("axiom.widget.error_biome_registry"));
/*     */       
/*     */       return;
/*     */     } 
/*  73 */     if (biomeDataManager.justRefreshed()) {
/*  74 */       this.filteredBiomes.clear();
/*  75 */       this.biomeFilter = "";
/*     */     } 
/*     */     
/*  78 */     List<BiomeDataManager.BiomeDataEntry> biomes = biomeDataManager.biomes();
/*  79 */     if (biomes.isEmpty()) {
/*  80 */       ImGui.text(AxiomI18n.get("axiom.widget.error_biome_registry"));
/*     */       
/*     */       return;
/*     */     } 
/*  84 */     if (this.selectedBiome[0] >= biomes.size()) this.selectedBiome[0] = 0;
/*     */     
/*  86 */     String currentBiome = ((BiomeDataManager.BiomeDataEntry)biomes.get(this.selectedBiome[0])).prettyName();
/*     */     
/*  88 */     if (ImGui.beginCombo("##Biomes", this.biomeFilter.isEmpty() ? currentBiome : this.biomeFilter)) {
/*  89 */       ImGui.captureKeyboardFromApp();
/*     */       
/*  91 */       String biomeFilterOld = this.biomeFilter;
/*  92 */       this.biomeFilter = ImGuiHelper.modifyFromInput(this.biomeFilter);
/*     */       
/*  94 */       if (this.biomeFilter.isEmpty()) {
/*  95 */         for (int i = 0; i < biomes.size(); i++) {
/*  96 */           ImGui.pushID(i);
/*  97 */           boolean selected = (i == this.selectedBiome[0]);
/*  98 */           if (ImGui.selectable(((BiomeDataManager.BiomeDataEntry)biomes.get(i)).prettyName(), selected) && !selected) {
/*  99 */             this.selectedBiome[0] = i;
/* 100 */             changed = true;
/*     */           } 
/* 102 */           if (selected) ImGui.setItemDefaultFocus(); 
/* 103 */           ImGui.popID();
/*     */         } 
/*     */       } else {
/* 106 */         if (!this.biomeFilter.equals(biomeFilterOld)) {
/* 107 */           String filterLower = this.biomeFilter.toLowerCase(Locale.ROOT);
/* 108 */           this.filteredBiomes.clear();
/* 109 */           for (int j = 0; j < biomes.size(); j++) {
/* 110 */             String biome = ((BiomeDataManager.BiomeDataEntry)biomes.get(j)).prettyName();
/* 111 */             if (biome.toLowerCase(Locale.ROOT).contains(filterLower)) {
/* 112 */               this.filteredBiomes.add(new BiomeWithIndex(biome, j));
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 117 */         if (this.filteredBiomes.size() > 0 && ImGui.isKeyDown(257)) {
/* 118 */           this.selectedBiome[0] = ((BiomeWithIndex)this.filteredBiomes.get(0)).index;
/* 119 */           changed = true;
/* 120 */           ImGui.closeCurrentPopup();
/*     */         } 
/*     */         
/* 123 */         for (int i = 0; i < this.filteredBiomes.size(); i++) {
/* 124 */           ImGui.pushID(i);
/* 125 */           BiomeWithIndex biomeWithIndex = this.filteredBiomes.get(i);
/* 126 */           boolean selected = (biomeWithIndex.index == this.selectedBiome[0]);
/* 127 */           if (ImGui.selectable(biomeWithIndex.prettyName, selected) && !selected) {
/* 128 */             this.selectedBiome[0] = biomeWithIndex.index;
/* 129 */             changed = true;
/*     */           } 
/* 131 */           if (selected) ImGui.setItemDefaultFocus(); 
/* 132 */           ImGui.popID();
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 137 */       ImGui.endCombo();
/*     */     } else {
/* 139 */       this.biomeFilter = "";
/*     */     } 
/*     */     
/* 142 */     if (changed) {
/* 143 */       ToolMaskWindow.markDirty(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public class_5321<class_1959> getBiome() {
/* 148 */     BiomeDataManager biomeDataManager = BiomeDataManager.get();
/* 149 */     if (biomeDataManager == null) return null;
/*     */     
/* 151 */     List<BiomeDataManager.BiomeDataEntry> biomes = biomeDataManager.biomes();
/* 152 */     if (biomes.isEmpty()) return null;
/*     */     
/* 154 */     return ((BiomeDataManager.BiomeDataEntry)biomes.get(this.selectedBiome[0])).key();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\global_mask\visualcode\BiomeMaskWidget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */