/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*     */ import imgui.ImGui;
/*     */ import imgui.callback.ImListClipperCallback;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import net.minecraft.class_2248;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_7923;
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
/* 136 */     BlockList.TagEntry entry = tags.get(index);
/* 137 */     BlockList.MinecraftOrCustomTagSet tagSet = entry.tag();
/*     */     
/* 139 */     int minecraftSize = 0;
/* 140 */     int customSize = 0;
/* 141 */     if (tagSet.minecraft() != null) {
/* 142 */       minecraftSize = tagSet.minecraft().method_40247();
/*     */     }
/* 144 */     if (tagSet.customList() != null) {
/* 145 */       customSize = tagSet.customList().size();
/*     */     }
/* 147 */     int size = minecraftSize + customSize;
/*     */     
/* 149 */     if (ImGui.button(tagSet.name().toString() + " (" + tagSet.name().toString() + ")", -1.0F, 0.0F)) {
/* 150 */       clickedTag.set(tagSet);
/*     */     }
/* 152 */     if (ImGui.isItemHovered()) {
/* 153 */       ImGui.beginTooltip();
/* 154 */       if (size <= 9) {
/* 155 */         for (int i = 0; i < size; i++) {
/*     */           class_2248 block;
/* 157 */           if (i < minecraftSize) {
/* 158 */             block = (class_2248)tagSet.minecraft().method_40240(i).comp_349();
/*     */           } else {
/* 160 */             class_2960 blockLocation = tagSet.customList().get(i - minecraftSize);
/* 161 */             block = (class_2248)class_7923.field_41175.method_63535(blockLocation);
/*     */           } 
/* 163 */           float posX = ImGui.getCursorScreenPosX();
/* 164 */           float posY = ImGui.getCursorScreenPosY();
/* 165 */           ImGui.dummy(32.0F, 32.0F);
/* 166 */           ImGuiHelper.drawBlockState(ImGui.getWindowDrawList(), (CustomBlockState)block.method_9564(), posX, posY, 32.0F);
/*     */ 
/*     */           
/* 169 */           if (i != 2 && i != 5) ImGui.sameLine(); 
/*     */         } 
/*     */       } else {
/* 172 */         float hSpacing = 32.0F + ImGui.getStyle().getItemSpacingX();
/* 173 */         float vSpacing = 32.0F + ImGui.getStyle().getItemSpacingY();
/* 174 */         int verticalCount = (size + 2) / 3;
/* 175 */         long time = System.currentTimeMillis();
/*     */         
/* 177 */         int scroll = (int)(time / 500L);
/* 178 */         float partial = (float)(time - time / 500L * 500L) / 500.0F;
/*     */         
/* 180 */         scroll %= verticalCount;
/* 181 */         if (scroll < 0) scroll += verticalCount;
/*     */         
/* 183 */         for (int i = 0; i < 15; i++) {
/* 184 */           int j = scroll * 3 + i - 3;
/* 185 */           if (j < 0) j += verticalCount * 3; 
/* 186 */           if (j / 3 >= verticalCount) j -= verticalCount * 3; 
/* 187 */           if (j < size) {
/*     */             class_2248 block;
/*     */             
/* 190 */             if (j < minecraftSize) {
/* 191 */               block = (class_2248)tagSet.minecraft().method_40240(j).comp_349();
/*     */             } else {
/* 193 */               class_2960 blockLocation = tagSet.customList().get(j - minecraftSize);
/* 194 */               block = (class_2248)class_7923.field_41175.method_63535(blockLocation);
/*     */             } 
/*     */             
/* 197 */             float posX = ImGui.getCursorScreenPosX() + hSpacing * (i % 3);
/* 198 */             float posY = ImGui.getCursorScreenPosY() + vSpacing * ((i / 3) - partial);
/*     */             
/* 200 */             if (j == 0) {
/* 201 */               ImGui.getWindowDrawList().addLine(ImGui.getCursorScreenPosX(), posY - 3.0F, 
/* 202 */                   ImGui.getCursorScreenPosX() + hSpacing * 3.0F, posY - 3.0F, 
/* 203 */                   ImGui.getColorU32(27));
/*     */             }
/*     */             
/* 206 */             ImGuiHelper.drawBlockState(ImGui.getWindowDrawList(), (CustomBlockState)block.method_9564(), posX, posY, 32.0F);
/*     */           } 
/*     */         } 
/*     */         
/* 210 */         ImGui.dummy(hSpacing * 3.0F - ImGui.getStyle().getItemSpacingX(), vSpacing * 3.0F - ImGui.getStyle().getItemSpacingY());
/*     */       } 
/* 212 */       ImGui.endTooltip();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\ImGuiHelper$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */