/*     */ package com.moulberry.axiom.tools;
/*     */ 
/*     */ import imgui.ImGui;
/*     */ import imgui.callback.ImListClipperCallback;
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
/* 119 */     int from = index * countPerRow;
/* 120 */     int to = Math.min(from + countPerRow, ServerHeightmaps.filteredHeightmaps.size());
/*     */     
/* 122 */     for (int i = from; i < to; i++) {
/* 123 */       ServerHeightmaps.NamedImage namedImage = ServerHeightmaps.filteredHeightmaps.get(i);
/*     */       
/* 125 */       ImGui.pushID(i);
/* 126 */       if (ServerHeightmaps.renderItem(namedImage, (i == to - 1))) {
/* 127 */         result.set(namedImage.bufferedImage);
/*     */       }
/* 129 */       ImGui.popID();
/*     */       
/* 131 */       if (i < to - 1)
/* 132 */         ImGui.sameLine(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\ServerHeightmaps$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */