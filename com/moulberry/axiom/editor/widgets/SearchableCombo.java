/*     */ package com.moulberry.axiom.editor.widgets;
/*     */ 
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import imgui.ImGui;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SearchableCombo
/*     */ {
/*  14 */   private String filter = ""; private static final class StringWithIndex extends Record { private final String string; private final int index;
/*  15 */     private StringWithIndex(String string, int index) { this.string = string; this.index = index; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/editor/widgets/SearchableCombo$StringWithIndex;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #15	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  15 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/SearchableCombo$StringWithIndex; } public String string() { return this.string; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/editor/widgets/SearchableCombo$StringWithIndex;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #15	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  15 */       //   0	7	0	this	Lcom/moulberry/axiom/editor/widgets/SearchableCombo$StringWithIndex; } public int index() { return this.index; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/editor/widgets/SearchableCombo$StringWithIndex;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #15	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/editor/widgets/SearchableCombo$StringWithIndex;
/*     */       //   0	8	1	o	Ljava/lang/Object; } }
/*  16 */    private final List<StringWithIndex> available = new ArrayList<>();
/*  17 */   private final List<StringWithIndex> filtered = new ArrayList<>();
/*     */   
/*     */   public SearchableCombo(String[] values) {
/*  20 */     setElements(values);
/*     */   }
/*     */   
/*     */   public void setElements(String[] values) {
/*  24 */     this.available.clear();
/*  25 */     for (String value : values) {
/*  26 */       this.available.add(new StringWithIndex(value, this.available.size()));
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean render(String label, int[] selectedIndex) {
/*  31 */     int oldValue = selectedIndex[0];
/*  32 */     renderInner(label, selectedIndex);
/*  33 */     return (selectedIndex[0] != oldValue);
/*     */   }
/*     */   
/*     */   private void renderInner(String label, int[] selectedIndex) {
/*  37 */     if (selectedIndex[0] >= this.available.size()) {
/*  38 */       selectedIndex[0] = 0;
/*     */     }
/*     */     
/*  41 */     String currentBiome = (selectedIndex[0] < 0) ? "" : ((StringWithIndex)this.available.get(selectedIndex[0])).string;
/*     */     
/*  43 */     if (ImGui.beginCombo(label, this.filter.isEmpty() ? currentBiome : this.filter)) {
/*  44 */       ImGui.captureKeyboardFromApp();
/*     */       
/*  46 */       String filterOld = this.filter;
/*  47 */       this.filter = ImGuiHelper.modifyFromInput(this.filter);
/*     */       
/*  49 */       boolean enterPressed = ImGui.isKeyDown(257);
/*     */       
/*  51 */       if (this.filter.isEmpty()) {
/*  52 */         for (int i = 0; i < this.available.size(); i++) {
/*  53 */           ImGui.pushID(i);
/*  54 */           boolean selected = (i == selectedIndex[0]);
/*  55 */           if (ImGui.selectable(((StringWithIndex)this.available.get(i)).string, selected) && !selected) {
/*  56 */             selectedIndex[0] = i;
/*     */           }
/*  58 */           if (enterPressed && ImGui.isItemFocused()) {
/*  59 */             selectedIndex[0] = i;
/*  60 */             ImGui.popID();
/*  61 */             ImGui.closeCurrentPopup();
/*  62 */             ImGui.endCombo();
/*     */             return;
/*     */           } 
/*  65 */           if (selected) ImGui.setItemDefaultFocus(); 
/*  66 */           ImGui.popID();
/*     */         } 
/*     */         
/*  69 */         if (enterPressed) {
/*  70 */           selectedIndex[0] = 0;
/*  71 */           ImGui.closeCurrentPopup();
/*     */         } 
/*     */       } else {
/*  74 */         if (!this.filter.equals(filterOld)) {
/*  75 */           String filterLower = this.filter.toLowerCase(Locale.ROOT);
/*  76 */           this.filtered.clear();
/*  77 */           for (int j = 0; j < this.available.size(); j++) {
/*  78 */             String name = ((StringWithIndex)this.available.get(j)).string;
/*  79 */             if (name.toLowerCase(Locale.ROOT).contains(filterLower)) {
/*  80 */               this.filtered.add(new StringWithIndex(name, j));
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/*  85 */         for (int i = 0; i < this.filtered.size(); i++) {
/*  86 */           ImGui.pushID(i);
/*  87 */           StringWithIndex stringWithIndex = this.filtered.get(i);
/*  88 */           boolean selected = (stringWithIndex.index == selectedIndex[0]);
/*  89 */           if (ImGui.selectable(stringWithIndex.string, selected) && !selected) {
/*  90 */             selectedIndex[0] = stringWithIndex.index;
/*     */           }
/*  92 */           if (enterPressed && ImGui.isItemFocused()) {
/*  93 */             selectedIndex[0] = stringWithIndex.index;
/*  94 */             ImGui.popID();
/*  95 */             ImGui.closeCurrentPopup();
/*  96 */             ImGui.endCombo();
/*     */             return;
/*     */           } 
/*  99 */           if (selected) ImGui.setItemDefaultFocus(); 
/* 100 */           ImGui.popID();
/*     */         } 
/*     */         
/* 103 */         if (enterPressed && !this.filtered.isEmpty()) {
/* 104 */           selectedIndex[0] = ((StringWithIndex)this.filtered.get(0)).index;
/* 105 */           ImGui.closeCurrentPopup();
/*     */         } 
/*     */       } 
/*     */       
/* 109 */       ImGui.endCombo();
/*     */     } else {
/* 111 */       this.filter = "";
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\widgets\SearchableCombo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */