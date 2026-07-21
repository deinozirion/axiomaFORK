/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.tutorial.TutorialManager;
/*     */ import com.moulberry.axiom.editor.tutorial.TutorialStage;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.BlockBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import com.moulberry.axiom.world_modification.UndoRedoTracer;
/*     */ import com.moulberry.axiοm.utils.Authorization;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImGuiListClipper;
/*     */ import imgui.callback.ImListClipperCallback;
/*     */ import java.text.NumberFormat;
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
/*     */ public class HistoryWindow
/*     */ {
/*  30 */   private static int lastHistoryPosition = -1;
/*  31 */   private static int historyPopupPosition = -1;
/*     */   private static boolean hiddenHistoryIdentifier = false;
/*     */   private static boolean obscuredHistoryIdentifier = true;
/*     */   private static boolean revertHistoryIKnowWhatImDoing = false;
/*     */   private static boolean bigUndoIKnowWhatImDoing = false;
/*     */   
/*     */   public static void render() {
/*  38 */     boolean showTutorial = (TutorialManager.getCurrentStage() == TutorialStage.HISTORY);
/*  39 */     if (!EditorWindowType.HISTORY.isOpen() && !showTutorial)
/*     */       return; 
/*  41 */     if (EditorWindowType.HISTORY.begin("###History", true)) {
/*  42 */       String bytesString; if (!hiddenHistoryIdentifier) {
/*  43 */         if (Dispatcher.historyIdentifier != null) {
/*  44 */           if (obscuredHistoryIdentifier) {
/*  45 */             String[] split = Dispatcher.historyIdentifier.split("/");
/*  46 */             if (split.length >= 3) {
/*  47 */               StringBuilder builder = new StringBuilder();
/*  48 */               boolean first = true;
/*  49 */               for (int i = 2; i < split.length; i++) {
/*  50 */                 if (first) {
/*  51 */                   first = false;
/*     */                 } else {
/*  53 */                   builder.append(",");
/*     */                 } 
/*  55 */                 builder.append(split[i]);
/*     */               } 
/*  57 */               ImGui.text(split[0] + "/(Hidden)/" + split[0]);
/*  58 */               if (ImGui.isItemClicked()) {
/*  59 */                 obscuredHistoryIdentifier = false;
/*     */               }
/*  61 */               ImGuiHelper.tooltip("Click to show");
/*     */             } else {
/*  63 */               ImGui.text(Dispatcher.historyIdentifier);
/*     */             } 
/*     */           } else {
/*  66 */             ImGui.text(Dispatcher.historyIdentifier);
/*     */           } 
/*     */         } else {
/*  69 */           ImGui.text("⚠ History is not being saved");
/*  70 */           if (!Authorization.hasCommercialLicense()) {
/*  71 */             ImGuiHelper.tooltip("Automatic history persistence is a Commercial License feature. Click for more information");
/*  72 */             ImGuiHelper.openCommercialLicenseOnClick();
/*     */           } 
/*     */         } 
/*     */         
/*  76 */         ImGui.sameLine();
/*  77 */         if (ImGui.smallButton("Hide")) {
/*  78 */           hiddenHistoryIdentifier = true;
/*     */         }
/*     */         
/*  81 */         ImGui.separator();
/*     */       } 
/*     */       
/*  84 */       long historyBytes = Dispatcher.getHistoryBytes();
/*     */       
/*  86 */       if (historyBytes < 1024L) {
/*  87 */         bytesString = NumberFormat.getInstance().format(historyBytes) + " bytes";
/*  88 */       } else if (historyBytes < 1048576L) {
/*  89 */         bytesString = NumberFormat.getInstance().format(historyBytes / 1024L) + "kB";
/*     */       } else {
/*  91 */         bytesString = NumberFormat.getInstance().format(historyBytes / 1024L / 1024L) + "MB";
/*     */       } 
/*  93 */       ImGui.text(AxiomI18n.get("axiom.editorui.window.history.history_size", new Object[] { bytesString }));
/*  94 */       ImGui.sameLine();
/*  95 */       if (ImGui.smallButton(AxiomI18n.get("axiom.editorui.window.history.clear") + "##ClearHistory")) {
/*  96 */         Dispatcher.clear();
/*     */       }
/*  98 */       ImGui.separator();
/*     */       
/* 100 */       if (Dispatcher.getHistoryDataCount() == 0) {
/* 101 */         ImGui.textDisabled(AxiomI18n.get("axiom.editorui.window.history.no_history"));
/*     */         
/* 103 */         if (showTutorial) {
/* 104 */           TutorialStage.HISTORY.render(ImGui.getWindowPos(), ImGui.getWindowSize());
/*     */         }
/* 106 */         EditorWindowType.HISTORY.end();
/*     */         
/*     */         return;
/*     */       } 
/* 110 */       if (ImGui.beginChild("##Scroller")) {
/* 111 */         final int position = Dispatcher.getHistoryPosition();
/*     */         
/* 113 */         boolean historyPositionChanged = (position != lastHistoryPosition);
/* 114 */         if (historyPositionChanged) {
/* 115 */           lastHistoryPosition = position;
/*     */ 
/*     */           
/* 118 */           float textLineHeightWithSpacing = ImGui.getTextLineHeightWithSpacing();
/* 119 */           float localY = ImGui.getCursorStartPosY() + textLineHeightWithSpacing * position;
/* 120 */           float windowHeight = ImGui.getWindowHeight();
/* 121 */           if (ImGui.getWindowHeight() < textLineHeightWithSpacing * 4.0F) {
/*     */             
/* 123 */             if (localY < textLineHeightWithSpacing) {
/* 124 */               ImGui.setScrollFromPosY(ImGui.getCursorStartPosY() + textLineHeightWithSpacing * position, 0.0F);
/* 125 */             } else if (localY > windowHeight - textLineHeightWithSpacing) {
/* 126 */               ImGui.setScrollFromPosY(ImGui.getCursorStartPosY() + textLineHeightWithSpacing * position + textLineHeightWithSpacing, 1.0F);
/*     */             }
/*     */           
/*     */           }
/* 130 */           else if (localY < textLineHeightWithSpacing * 2.0F) {
/* 131 */             ImGui.setScrollFromPosY(ImGui.getCursorStartPosY() + textLineHeightWithSpacing * position - textLineHeightWithSpacing, 0.0F);
/* 132 */           } else if (localY > windowHeight - textLineHeightWithSpacing * 2.0F) {
/* 133 */             ImGui.setScrollFromPosY(ImGui.getCursorStartPosY() + textLineHeightWithSpacing * position + textLineHeightWithSpacing * 2.0F, 1.0F);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 138 */         final AtomicBoolean disabledAlpha = new AtomicBoolean(false);
/* 139 */         final AtomicInteger setHistoryPosition = new AtomicInteger(-1);
/* 140 */         final AtomicInteger revertHistoryPosition = new AtomicInteger(-1);
/*     */         
/* 142 */         final int historyCount = Dispatcher.getHistoryDataCount();
/* 143 */         final int historyPosition = Dispatcher.getHistoryPosition();
/* 144 */         ImGuiListClipper.forEach(historyCount, (int)ImGui.getTextLineHeightWithSpacing(), new ImListClipperCallback()
/*     */             {
/*     */               public void accept(int index) {
/* 147 */                 Dispatcher.HistoryData historyData = Dispatcher.getHistoryData(index);
/* 148 */                 if (historyData == null)
/*     */                   return; 
/* 150 */                 ImGui.pushID(index);
/*     */                 
/* 152 */                 boolean shouldUseDisabledAlpha = (index != position);
/* 153 */                 if (disabledAlpha.get() != shouldUseDisabledAlpha) {
/* 154 */                   disabledAlpha.set(shouldUseDisabledAlpha);
/* 155 */                   if (shouldUseDisabledAlpha) {
/* 156 */                     ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha());
/*     */                   } else {
/* 158 */                     ImGuiHelper.popStyleVar();
/*     */                   } 
/*     */                 } 
/*     */                 
/* 162 */                 if (ImGui.menuItem("(" + historyData.getIndexIdentifier() + ") " + historyData.entry().description())) {
/* 163 */                   ImGui.openPopup("##HistoryItemPopup");
/* 164 */                   HistoryWindow.historyPopupPosition = index;
/*     */                 } 
/*     */                 
/* 167 */                 if (ImGui.isItemClicked(1)) {
/* 168 */                   ImGui.openPopup("##HistoryItemPopup");
/* 169 */                   HistoryWindow.historyPopupPosition = index;
/*     */                 } 
/*     */                 
/* 172 */                 if (HistoryWindow.historyPopupPosition == index) {
/* 173 */                   if (disabledAlpha.get()) {
/* 174 */                     ImGuiHelper.popStyleVar();
/*     */                   }
/* 176 */                   boolean openUndoWarningPopup = false;
/* 177 */                   boolean openRevertPopup = false;
/* 178 */                   if (ImGui.beginPopup("##HistoryItemPopup", 64)) {
/* 179 */                     String message = (HistoryWindow.historyPopupPosition <= historyPosition) ? "Undo to this point" : "Redo to this point";
/*     */                     
/* 181 */                     if (HistoryWindow.historyPopupPosition == historyPosition) ImGui.beginDisabled(); 
/* 182 */                     if (ImGui.menuItem(message)) {
/* 183 */                       if (Math.abs(HistoryWindow.historyPopupPosition - historyPosition) >= 10) {
/* 184 */                         openUndoWarningPopup = true;
/*     */                       } else {
/* 186 */                         setHistoryPosition.set(HistoryWindow.historyPopupPosition);
/*     */                       } 
/*     */                     }
/* 189 */                     if (HistoryWindow.historyPopupPosition == historyPosition) ImGui.endDisabled(); 
/* 190 */                     if (ImGui.menuItem("Locate change")) {
/* 191 */                       (class_310.method_1551()).field_1724.method_5702(class_2183.class_2184.field_9851, historyData.entry().origin().method_46558());
/* 192 */                       Dispatcher.addTracer(new UndoRedoTracer(historyData.entry().origin().method_46558(), -256, false));
/*     */                     } 
/* 194 */                     if (historyData.entry().backwards() instanceof BlockBuffer && HistoryWindow.historyPopupPosition <= historyPosition - 1 && historyPosition >= historyCount - 2 && 
/* 195 */                       ImGui.menuItem("Revert without undo")) {
/* 196 */                       openRevertPopup = true;
/*     */                     }
/*     */                     
/* 199 */                     ImGui.endPopup();
/*     */                   } 
/* 201 */                   if (openUndoWarningPopup) {
/* 202 */                     ImGui.openPopup("Undo/Redo Warning!##HistoryUndoWarning");
/*     */                   }
/* 204 */                   if (ImGuiHelper.beginPopupModalCloseable("Undo/Redo Warning!##HistoryUndoWarning", 64)) {
/* 205 */                     int changeCount = Math.abs(HistoryWindow.historyPopupPosition - historyPosition);
/* 206 */                     String warning = (HistoryWindow.historyPopupPosition <= historyPosition) ? "Undoing" : "Redoing";
/* 207 */                     warning = warning + " to this point will result in a lot of changes. If you have modified the world by hand or by using a non-Axiom tool, these changes may get overriden and may be impossible to recover!";
/*     */                     
/* 209 */                     ImGui.pushTextWrapPos(500.0F);
/* 210 */                     ImGui.textWrapped(warning);
/* 211 */                     ImGui.popTextWrapPos();
/*     */                     
/* 213 */                     if (!HistoryWindow.bigUndoIKnowWhatImDoing) {
/* 214 */                       if (ImGui.button("I know what I'm doing!")) {
/* 215 */                         HistoryWindow.bigUndoIKnowWhatImDoing = true;
/*     */                       }
/*     */                     } else {
/* 218 */                       if (ImGui.button((HistoryWindow.historyPopupPosition <= historyPosition) ? ("Undo " + changeCount + " changes") : ("Redo " + changeCount + " changes"))) {
/* 219 */                         setHistoryPosition.set(HistoryWindow.historyPopupPosition);
/* 220 */                         ImGui.closeCurrentPopup();
/*     */                       } 
/* 222 */                       ImGui.sameLine();
/* 223 */                       if (ImGui.button("Cancel")) {
/* 224 */                         ImGui.closeCurrentPopup();
/*     */                       }
/*     */                     } 
/* 227 */                     ImGuiHelper.endPopupModalCloseable();
/*     */                   } 
/* 229 */                   if (openRevertPopup) {
/* 230 */                     ImGui.openPopup("Revert Change##RevertWarning");
/*     */                   }
/*     */                   
/* 233 */                   if (ImGuiHelper.beginPopupModalCloseable("Revert Change##RevertWarning")) {
/* 234 */                     String explanation = "This function will revert the history change without undoing to that point. It will create a new history element. This is an advanced feature and should not be used unless you know what you're doing!";
/*     */                     
/* 236 */                     ImGui.pushTextWrapPos(500.0F);
/* 237 */                     ImGui.textWrapped(explanation);
/* 238 */                     ImGui.popTextWrapPos();
/*     */                     
/* 240 */                     if (!HistoryWindow.revertHistoryIKnowWhatImDoing) {
/* 241 */                       if (ImGui.button("I know what I'm doing!")) {
/* 242 */                         HistoryWindow.revertHistoryIKnowWhatImDoing = true;
/*     */                       }
/*     */                     } else {
/* 245 */                       if (ImGui.button("Revert '" + historyData.entry().description() + "'")) {
/* 246 */                         revertHistoryPosition.set(HistoryWindow.historyPopupPosition);
/* 247 */                         ImGui.closeCurrentPopup();
/*     */                       } 
/* 249 */                       ImGui.sameLine();
/* 250 */                       if (ImGui.button("Cancel")) {
/* 251 */                         ImGui.closeCurrentPopup();
/*     */                       }
/*     */                     } 
/*     */                     
/* 255 */                     ImGuiHelper.endPopupModalCloseable();
/*     */                   } 
/* 257 */                   if (disabledAlpha.get()) {
/* 258 */                     ImGuiHelper.pushStyleVar(0, ImGui.getStyle().getAlpha() * ImGui.getStyle().getDisabledAlpha());
/*     */                   }
/*     */                 } 
/*     */                 
/* 262 */                 ImGui.popID();
/*     */               }
/*     */             });
/*     */         
/* 266 */         if (setHistoryPosition.get() != -1) {
/* 267 */           Dispatcher.setHistoryPosition(setHistoryPosition.get());
/*     */         }
/* 269 */         if (revertHistoryPosition.get() != -1) {
/* 270 */           Dispatcher.HistoryData history = Dispatcher.getHistoryData(revertHistoryPosition.get());
/* 271 */           HistoryEntry<?> entry = history.entry();
/* 272 */           Object backwards = entry.backwards();
/*     */           
/* 274 */           if (backwards instanceof BlockBuffer) { BlockBuffer blockBuffer = (BlockBuffer)backwards;
/* 275 */             String description = "Revert '" + entry.description() + "'";
/* 276 */             RegionHelper.pushBlockBufferChange(blockBuffer, entry.origin(), description, null); }
/*     */         
/*     */         } 
/*     */         
/* 280 */         if (disabledAlpha.get()) {
/* 281 */           ImGuiHelper.popStyleVar();
/*     */         }
/*     */       } 
/* 284 */       ImGui.endChild();
/*     */       
/* 286 */       if (showTutorial) {
/* 287 */         TutorialStage.HISTORY.render(ImGui.getWindowPos(), ImGui.getWindowSize());
/*     */       }
/* 289 */     } else if (showTutorial) {
/* 290 */       TutorialManager.nextTutorialStage();
/*     */     } 
/* 292 */     EditorWindowType.HISTORY.end();
/*     */   }
/*     */   
/*     */   private static String formatBytes(int bytes) {
/* 296 */     String[] shorthand = { "b", "kB", "MB", "GB" };
/* 297 */     int exp = 0;
/*     */     
/* 299 */     while (bytes >= 10000 && exp < shorthand.length - 1) {
/* 300 */       bytes = (bytes + 512) / 1024;
/* 301 */       exp++;
/*     */     } 
/*     */     
/* 304 */     return NumberFormat.getInstance().format(bytes) + NumberFormat.getInstance().format(bytes);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\HistoryWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */