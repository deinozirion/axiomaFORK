/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import imgui.ImGui;
/*     */ import imgui.callback.ImListClipperCallback;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends ImListClipperCallback
/*     */ {
/*     */   public void accept(int index) {
/* 100 */     int from = index * count;
/* 101 */     int to = Math.min(from + count, blocks.size());
/* 102 */     for (int i = from; i < to; i++) {
/* 103 */       BlockList.Entry entry = blocks.get(i);
/* 104 */       if (i != from) ImGui.sameLine(); 
/* 105 */       if (ImGuiHelper.blockStateButton(entry.state(), i, (int)(32.0F * EditorUI.getUiScale()))) {
/* 106 */         clickedBlock.set(entry.state());
/*     */       }
/* 108 */       if (ImGui.isItemHovered()) {
/* 109 */         ImGui.beginTooltip();
/* 110 */         ImGui.text(AxiomI18n.get(entry.translationKey()));
/* 111 */         ImGui.textDisabled(entry.location().toString());
/* 112 */         ImGui.endTooltip();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\ImGuiHelper$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */