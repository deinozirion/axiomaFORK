/*     */ package com.moulberry.axiom.editor.windows.operations;
/*     */ 
/*     */ import com.moulberry.axiom.BiomeDataManager;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.operations.SetBiomeOperation;
/*     */ import imgui.ImGui;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SetBiomeWindow
/*     */ {
/*  17 */   private static final int[] selectedBiome = new int[] { 0 };
/*  18 */   private static final List<BiomeWithIndex> filteredBiomes = new ArrayList<>();
/*  19 */   private static String biomeFilter = ""; private static boolean fillVertically = false;
/*     */   private static final class BiomeWithIndex extends Record { private final String prettyName; private final int index;
/*     */     
/*  22 */     private BiomeWithIndex(String prettyName, int index) { this.prettyName = prettyName; this.index = index; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #22	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  22 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex; } public String prettyName() { return this.prettyName; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #22	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  22 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex; } public int index() { return this.index; } public final boolean equals(Object o) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #22	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/windows/operations/SetBiomeWindow$BiomeWithIndex;
/*     */       //   0	8	1	o	Ljava/lang/Object;
/*     */     } } public static void render() {
/*  25 */     if (!EditorWindowType.SET_BIOME.isOpen()) {
/*  26 */       filteredBiomes.clear();
/*  27 */       biomeFilter = "";
/*     */       
/*     */       return;
/*     */     } 
/*  31 */     if (EditorWindowType.SET_BIOME.begin("###SetBiome", true)) {
/*  32 */       BiomeDataManager biomeDataManager = BiomeDataManager.get();
/*  33 */       if (biomeDataManager == null) {
/*  34 */         ImGui.text(AxiomI18n.get("axiom.widget.error_biome_registry"));
/*  35 */         EditorWindowType.SET_BIOME.end();
/*     */         
/*     */         return;
/*     */       } 
/*  39 */       if (biomeDataManager.justRefreshed()) {
/*  40 */         filteredBiomes.clear();
/*  41 */         biomeFilter = "";
/*     */       } 
/*     */       
/*  44 */       List<BiomeDataManager.BiomeDataEntry> biomes = biomeDataManager.biomes();
/*  45 */       if (biomes.isEmpty()) {
/*  46 */         ImGui.text(AxiomI18n.get("axiom.widget.error_biome_registry"));
/*  47 */         EditorWindowType.SET_BIOME.end();
/*     */         
/*     */         return;
/*     */       } 
/*  51 */       if (selectedBiome[0] >= biomes.size()) selectedBiome[0] = 0;
/*     */       
/*  53 */       String currentBiome = ((BiomeDataManager.BiomeDataEntry)biomes.get(selectedBiome[0])).prettyName();
/*     */       
/*  55 */       if (ImGui.beginCombo("##Biomes", biomeFilter.isEmpty() ? currentBiome : biomeFilter)) {
/*  56 */         ImGui.captureKeyboardFromApp();
/*     */         
/*  58 */         String biomeFilterOld = biomeFilter;
/*  59 */         biomeFilter = ImGuiHelper.modifyFromInput(biomeFilter);
/*     */         
/*  61 */         if (biomeFilter.isEmpty()) {
/*  62 */           for (int i = 0; i < biomes.size(); i++) {
/*  63 */             ImGui.pushID(i);
/*  64 */             boolean selected = (i == selectedBiome[0]);
/*  65 */             if (ImGui.selectable(((BiomeDataManager.BiomeDataEntry)biomes.get(i)).prettyName(), selected) && !selected) {
/*  66 */               selectedBiome[0] = i;
/*     */             }
/*  68 */             if (selected) ImGui.setItemDefaultFocus(); 
/*  69 */             ImGui.popID();
/*     */           } 
/*     */         } else {
/*  72 */           if (!biomeFilter.equals(biomeFilterOld)) {
/*  73 */             String filterLower = biomeFilter.toLowerCase(Locale.ROOT);
/*  74 */             filteredBiomes.clear();
/*  75 */             for (int j = 0; j < biomes.size(); j++) {
/*  76 */               String biome = ((BiomeDataManager.BiomeDataEntry)biomes.get(j)).prettyName();
/*  77 */               if (biome.toLowerCase(Locale.ROOT).contains(filterLower)) {
/*  78 */                 filteredBiomes.add(new BiomeWithIndex(biome, j));
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/*  83 */           if (filteredBiomes.size() > 0 && ImGui.isKeyDown(257)) {
/*  84 */             selectedBiome[0] = ((BiomeWithIndex)filteredBiomes.get(0)).index;
/*  85 */             ImGui.closeCurrentPopup();
/*     */           } 
/*     */           
/*  88 */           for (int i = 0; i < filteredBiomes.size(); i++) {
/*  89 */             ImGui.pushID(i);
/*  90 */             BiomeWithIndex biomeWithIndex = filteredBiomes.get(i);
/*  91 */             boolean selected = (biomeWithIndex.index == selectedBiome[0]);
/*  92 */             if (ImGui.selectable(biomeWithIndex.prettyName, selected) && !selected) {
/*  93 */               selectedBiome[0] = biomeWithIndex.index;
/*     */             }
/*  95 */             if (selected) ImGui.setItemDefaultFocus(); 
/*  96 */             ImGui.popID();
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 101 */         ImGui.endCombo();
/*     */       } else {
/* 103 */         biomeFilter = "";
/*     */       } 
/*     */       
/* 106 */       if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.set_biome.fill_vertically"), fillVertically)) {
/* 107 */         fillVertically = !fillVertically;
/*     */       }
/*     */       
/* 110 */       if (ImGui.button(AxiomI18n.get("axiom.editorui.window.set_biome.do_set_biome"))) {
/* 111 */         SetBiomeOperation.setBiome(((BiomeDataManager.BiomeDataEntry)biomes.get(selectedBiome[0])).key(), fillVertically);
/*     */       }
/*     */     } 
/* 114 */     EditorWindowType.SET_BIOME.end();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\operations\SetBiomeWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */