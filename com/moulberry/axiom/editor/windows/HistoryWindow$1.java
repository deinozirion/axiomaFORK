/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.UndoRedoTracer;
/*     */ import imgui.ImGui;
/*     */ import imgui.callback.ImListClipperCallback;
/*     */ import java.util.concurrent.atomic.AtomicBoolean;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import net.minecraft.class_2183;
/*     */ import net.minecraft.class_310;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 147 */     Dispatcher.HistoryData historyData = Dispatcher.getHistoryData(index);
/* 148 */     if (historyData == null)
/*     */       return; 
/* 150 */     ImGui.pushID(index);
/*     */     
/* 152 */     boolean shouldUseDisabledAlpha = (index != position);
/* 153 */     if (disabledAlpha.get() != shouldUseDisabledAlpha) {
/* 154 */       disabledAlpha.set(shouldUseDisabledAlpha);
/* 155 */       if (shouldUseDisabledAlpha) {
/* 156 */         ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha());
/*     */       } else {
/* 158 */         ImGuiHelper.popStyleVar();
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     if (ImGui.menuItem("(" + historyData.getIndexIdentifier() + ") " + historyData.entry().description())) {
/* 163 */       ImGui.openPopup("##HistoryItemPopup");
/* 164 */       HistoryWindow.historyPopupPosition = index;
/*     */     } 
/*     */     
/* 167 */     if (ImGui.isItemClicked(1)) {
/* 168 */       ImGui.openPopup("##HistoryItemPopup");
/* 169 */       HistoryWindow.historyPopupPosition = index;
/*     */     } 
/*     */     
/* 172 */     if (HistoryWindow.historyPopupPosition == index) {
/* 173 */       if (disabledAlpha.get()) {
/* 174 */         ImGuiHelper.popStyleVar();
/*     */       }
/* 176 */       boolean openUndoWarningPopup = false;
/* 177 */       boolean openRevertPopup = false;
/* 178 */       if (ImGui.beginPopup("##HistoryItemPopup", 64)) {
/* 179 */         String message = (HistoryWindow.historyPopupPosition <= historyPosition) ? "Undo to this point" : "Redo to this point";
/*     */         
/* 181 */         if (HistoryWindow.historyPopupPosition == historyPosition) ImGui.beginDisabled(); 
/* 182 */         if (ImGui.menuItem(message)) {
/* 183 */           if (Math.abs(HistoryWindow.historyPopupPosition - historyPosition) >= 10) {
/* 184 */             openUndoWarningPopup = true;
/*     */           } else {
/* 186 */             setHistoryPosition.set(HistoryWindow.historyPopupPosition);
/*     */           } 
/*     */         }
/* 189 */         if (HistoryWindow.historyPopupPosition == historyPosition) ImGui.endDisabled(); 
/* 190 */         if (ImGui.menuItem("Locate change")) {
/* 191 */           (class_310.method_1551()).field_1724.method_5702(class_2183.class_2184.field_9851, historyData.entry().origin().method_46558());
/* 192 */           Dispatcher.addTracer(new UndoRedoTracer(historyData.entry().origin().method_46558(), -256, false));
/*     */         } 
/* 194 */         if (historyData.entry().backwards() instanceof com.moulberry.axiom.world_modification.BlockBuffer && HistoryWindow.historyPopupPosition <= historyPosition - 1 && historyPosition >= historyCount - 2 && 
/* 195 */           ImGui.menuItem("Revert without undo")) {
/* 196 */           openRevertPopup = true;
/*     */         }
/*     */         
/* 199 */         ImGui.endPopup();
/*     */       } 
/* 201 */       if (openUndoWarningPopup) {
/* 202 */         ImGui.openPopup("Undo/Redo Warning!##HistoryUndoWarning");
/*     */       }
/* 204 */       if (ImGuiHelper.beginPopupModalCloseable("Undo/Redo Warning!##HistoryUndoWarning", 64)) {
/* 205 */         int changeCount = Math.abs(HistoryWindow.historyPopupPosition - historyPosition);
/* 206 */         String warning = (HistoryWindow.historyPopupPosition <= historyPosition) ? "Undoing" : "Redoing";
/* 207 */         warning = warning + " to this point will result in a lot of changes. If you have modified the world by hand or by using a non-Axiom tool, these changes may get overriden and may be impossible to recover!";
/*     */         
/* 209 */         ImGui.pushTextWrapPos(500.0F);
/* 210 */         ImGui.textWrapped(warning);
/* 211 */         ImGui.popTextWrapPos();
/*     */         
/* 213 */         if (!HistoryWindow.bigUndoIKnowWhatImDoing) {
/* 214 */           if (ImGui.button("I know what I'm doing!")) {
/* 215 */             HistoryWindow.bigUndoIKnowWhatImDoing = true;
/*     */           }
/*     */         } else {
/* 218 */           if (ImGui.button((HistoryWindow.historyPopupPosition <= historyPosition) ? ("Undo " + changeCount + " changes") : ("Redo " + changeCount + " changes"))) {
/* 219 */             setHistoryPosition.set(HistoryWindow.historyPopupPosition);
/* 220 */             ImGui.closeCurrentPopup();
/*     */           } 
/* 222 */           ImGui.sameLine();
/* 223 */           if (ImGui.button("Cancel")) {
/* 224 */             ImGui.closeCurrentPopup();
/*     */           }
/*     */         } 
/* 227 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/* 229 */       if (openRevertPopup) {
/* 230 */         ImGui.openPopup("Revert Change##RevertWarning");
/*     */       }
/*     */       
/* 233 */       if (ImGuiHelper.beginPopupModalCloseable("Revert Change##RevertWarning")) {
/* 234 */         String explanation = "This function will revert the history change without undoing to that point. It will create a new history element. This is an advanced feature and should not be used unless you know what you're doing!";
/*     */         
/* 236 */         ImGui.pushTextWrapPos(500.0F);
/* 237 */         ImGui.textWrapped(explanation);
/* 238 */         ImGui.popTextWrapPos();
/*     */         
/* 240 */         if (!HistoryWindow.revertHistoryIKnowWhatImDoing) {
/* 241 */           if (ImGui.button("I know what I'm doing!")) {
/* 242 */             HistoryWindow.revertHistoryIKnowWhatImDoing = true;
/*     */           }
/*     */         } else {
/* 245 */           if (ImGui.button("Revert '" + historyData.entry().description() + "'")) {
/* 246 */             revertHistoryPosition.set(HistoryWindow.historyPopupPosition);
/* 247 */             ImGui.closeCurrentPopup();
/*     */           } 
/* 249 */           ImGui.sameLine();
/* 250 */           if (ImGui.button("Cancel")) {
/* 251 */             ImGui.closeCurrentPopup();
/*     */           }
/*     */         } 
/*     */         
/* 255 */         ImGuiHelper.endPopupModalCloseable();
/*     */       } 
/* 257 */       if (disabledAlpha.get()) {
/* 258 */         ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha());
/*     */       }
/*     */     } 
/*     */     
/* 262 */     ImGui.popID();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\HistoryWindow$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */