/*     */ package com.moulberry.axiom.editor.windows;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.AxiomClient;
/*     */ import com.moulberry.axiom.blueprint.BlueprintHeader;
/*     */ import com.moulberry.axiom.blueprint.BlueprintIo;
/*     */ import com.moulberry.axiom.editor.BlueprintPreview;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.TagListWidget;
/*     */ import com.moulberry.axiom.editor.windows.clipboard.BlueprintBrowserWindow;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.utils.AsyncFileDialogs;
/*     */ import com.moulberry.axiom.utils.ChatUtils;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import imgui.type.ImString;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_310;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlueprintCreateWindow
/*     */ {
/*  44 */   private static BlueprintPreview blueprintPreview = null;
/*  45 */   private static final ImString blueprintName = new ImString();
/*  46 */   private static final ImString authorName = new ImString();
/*     */   
/*     */   private static boolean showingWindow = false;
/*  49 */   private static final TagListWidget tagListWidget = new TagListWidget();
/*     */   
/*  51 */   private static ChunkedBlockRegion blockRegion = null;
/*  52 */   private static Long2ObjectMap<CompressedBlockEntity> blockEntities = null;
/*  53 */   private static List<class_2487> entities = null;
/*     */   private static boolean containsAir = false;
/*     */   private static boolean isRotating = false;
/*  56 */   private static float lastMouseX = 0.0F;
/*  57 */   private static float lastMouseY = 0.0F;
/*     */   
/*     */   private static boolean focusFirst = false;
/*     */   
/*     */   private static boolean focusLast = false;
/*  62 */   private static CompletableFuture<String> saveFileCompletableFuture = null;
/*  63 */   private static CompletableFuture<class_1011> blueprintPreviewFuture = null;
/*     */   
/*     */   public static void render() {
/*  66 */     String createBlueprint = AxiomI18n.get("axiom.editorui.window.create_blueprint");
/*     */     
/*  68 */     if (!showingWindow) {
/*  69 */       if (ImGui.isPopupOpen(createBlueprint + "###CreateBlueprint")) close(); 
/*     */       return;
/*     */     } 
/*  72 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/*  73 */     ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*  74 */     if (!ImGui.isPopupOpen(createBlueprint + "###CreateBlueprint")) ImGui.openPopup("###CreateBlueprint"); 
/*  75 */     if (ImGuiHelper.beginPopupModalCloseable(createBlueprint + "###CreateBlueprint", 68)) {
/*  76 */       if (EditorUI.consumeNavClose()) {
/*  77 */         close();
/*  78 */         ImGui.closeCurrentPopup();
/*  79 */         ImGui.endPopup();
/*     */         
/*     */         return;
/*     */       } 
/*  83 */       if (saveFileCompletableFuture != null && saveFileCompletableFuture.isDone()) {
/*  84 */         class_1011 nativeImage = tryGetImage();
/*  85 */         if (nativeImage != null) {
/*  86 */           String filePath = saveFileCompletableFuture.join();
/*  87 */           saveFileCompletableFuture = null;
/*     */           
/*  89 */           if (filePath != null) {
/*  90 */             save(filePath, nativeImage);
/*     */             
/*  92 */             close();
/*  93 */             ImGui.closeCurrentPopup();
/*  94 */             ImGui.endPopup();
/*     */             return;
/*     */           } 
/*     */         } 
/*  98 */         ImGui.endPopup();
/*     */         
/*     */         return;
/*     */       } 
/* 102 */       if (blueprintPreview == null) {
/* 103 */         blueprintPreview = new BlueprintPreview();
/*     */       }
/*     */       
/* 106 */       if (blockRegion.count() < 16777216) {
/* 107 */         ImGui.image(blueprintPreview.render(512, true, true), 256.0F, 256.0F, 0.0F, 1.0F, 1.0F, 0.0F);
/*     */         
/* 109 */         if (isRotating) {
/* 110 */           if (!ImGui.isMouseDown(0)) {
/* 111 */             isRotating = false;
/* 112 */             blueprintPreview.mouseReleased();
/*     */           } else {
/* 114 */             float mouseX = ImGui.getMousePosX();
/* 115 */             float mouseY = ImGui.getMousePosY();
/* 116 */             blueprintPreview.mouseMoved(mouseX - lastMouseX, mouseY - lastMouseY, EditorUI.isCtrlOrCmdDown());
/* 117 */             lastMouseX = mouseX;
/* 118 */             lastMouseY = mouseY;
/*     */           } 
/* 120 */         } else if (ImGui.isItemClicked(0)) {
/* 121 */           isRotating = true;
/* 122 */           lastMouseX = ImGui.getMousePosX();
/* 123 */           lastMouseY = ImGui.getMousePosY();
/*     */         } 
/*     */       } 
/*     */       
/* 127 */       boolean handledFocusNext = false;
/*     */       
/* 129 */       if (focusFirst) {
/* 130 */         focusFirst = false;
/* 131 */         handledFocusNext = true;
/* 132 */         ImGui.setKeyboardFocusHere();
/*     */       } 
/*     */       
/* 135 */       String username = (class_310.method_1551()).field_1724.method_5820();
/* 136 */       ImGui.inputText(AxiomI18n.get("axiom.editorui.window.create_blueprint.name"), blueprintName);
/*     */       
/* 138 */       if (!handledFocusNext && ImGui.isItemActive() && ImGui.isKeyPressed(258, false)) {
/* 139 */         handledFocusNext = true;
/* 140 */         ImGui.setKeyboardFocusHere();
/*     */       } 
/*     */       
/* 143 */       ImGui.inputTextWithHint(AxiomI18n.get("axiom.editorui.window.create_blueprint.author"), username, authorName);
/*     */       
/* 145 */       if (!handledFocusNext && ImGui.isItemActive() && ImGui.isKeyPressed(258, false)) {
/* 146 */         handledFocusNext = true;
/* 147 */         ImGui.setKeyboardFocusHere(1);
/*     */       } 
/*     */       
/* 150 */       tagListWidget.render(256);
/*     */       
/* 152 */       float[] angleArray = { blueprintPreview.getYaw(), blueprintPreview.getPitch() };
/*     */       
/* 154 */       if (focusLast) {
/* 155 */         focusLast = false;
/* 156 */         handledFocusNext = true;
/* 157 */         ImGui.setKeyboardFocusHere(1);
/*     */       } 
/*     */       
/* 160 */       if (ImGui.inputFloat2(AxiomI18n.get("axiom.editorui.window.create_blueprint.angle"), angleArray, "%.2f")) {
/* 161 */         blueprintPreview.setYaw(angleArray[0], false);
/* 162 */         blueprintPreview.setPitch(angleArray[1], false);
/*     */       } 
/*     */       
/* 165 */       if (!handledFocusNext && ImGui.isItemActive() && ImGui.isKeyPressed(258, false)) {
/* 166 */         handledFocusNext = true;
/* 167 */         focusLast = true;
/*     */       } 
/*     */       
/* 170 */       if (!handledFocusNext && ImGui.isKeyPressed(258, false)) {
/* 171 */         focusFirst = true;
/*     */       }
/*     */       
/* 174 */       boolean save = ImGui.button(AxiomI18n.get("axiom.editorui.window.create_blueprint.save"));
/* 175 */       ImGui.sameLine();
/* 176 */       if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/* 177 */         close();
/* 178 */         ImGui.closeCurrentPopup();
/* 179 */         ImGui.endPopup();
/*     */         
/*     */         return;
/*     */       } 
/* 183 */       if (save || ImGui.isKeyPressed(257, false)) {
/* 184 */         Path blueprintDir = Axiom.getInstance().getBlueprintDirectory();
/* 185 */         String separator = blueprintDir.getFileSystem().getSeparator();
/*     */         
/* 187 */         String blueprintNameString = ImGuiHelper.getString(blueprintName).trim();
/*     */         
/* 189 */         if (blueprintNameString.isEmpty()) {
/* 190 */           snakeName = "unnamed.bp";
/*     */         }
/*     */         else {
/*     */           
/* 194 */           snakeName = blueprintNameString.toLowerCase(Locale.ROOT).replace(' ', '_').replace(separator, "_") + ".bp";
/*     */         } 
/* 196 */         String snakeName = StringUtils.sanitizePath(snakeName);
/*     */         
/*     */         try {
/* 199 */           saveFileCompletableFuture = AsyncFileDialogs.saveFileDialog(blueprintDir.toString(), snakeName, "Blueprint Files", new String[] { "bp" });
/*     */         }
/* 201 */         catch (Exception e) {
/* 202 */           e.printStackTrace();
/*     */         } 
/*     */       } 
/*     */       
/* 206 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/* 208 */     if (!ImGui.isPopupOpen(createBlueprint + "###CreateBlueprint")) close(); 
/*     */   }
/*     */   
/*     */   private static class_1011 tryGetImage() {
/* 212 */     if (blueprintPreview == null) {
/* 213 */       blueprintPreview = new BlueprintPreview();
/*     */     }
/*     */     
/* 216 */     if (blueprintPreviewFuture != null) {
/* 217 */       if (blueprintPreviewFuture.isDone()) {
/* 218 */         class_1011 nativeImage = blueprintPreviewFuture.join();
/* 219 */         blueprintPreviewFuture = null;
/* 220 */         return nativeImage;
/*     */       } 
/* 222 */       return null;
/*     */     } 
/*     */     
/* 225 */     if (blockRegion.count() < 16777216) {
/* 226 */       blueprintPreview.render(960, false, false);
/* 227 */       blueprintPreviewFuture = blueprintPreview.toNativeImage(96, true);
/*     */     } else {
/* 229 */       return new class_1011(96, 96, true);
/*     */     } 
/*     */     
/* 232 */     return null;
/*     */   }
/*     */   
/*     */   private static void save(String filePathName, class_1011 nativeImage) {
/* 236 */     if (blueprintPreview == null) {
/* 237 */       blueprintPreview = new BlueprintPreview();
/*     */     }
/*     */     
/* 240 */     filePathName = filePathName.replace(".bp.bp", ".bp");
/* 241 */     Path path = Path.of(filePathName, new String[0]);
/*     */     
/* 243 */     String authorNameStr = ImGuiHelper.getString(authorName).trim();
/* 244 */     if (authorNameStr.isEmpty()) {
/* 245 */       authorNameStr = ((class_310.method_1551()).field_1724 == null) ? "Unknown" : (class_310.method_1551()).field_1724.method_5820();
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 255 */     BlueprintHeader header = new BlueprintHeader(ImGuiHelper.getString(blueprintName).trim(), authorNameStr, tagListWidget.tags(), blueprintPreview.getYaw(), blueprintPreview.getPitch(), false, blockRegion.count(), containsAir);
/*     */ 
/*     */ 
/*     */     
/* 259 */     BlueprintBrowserWindow.updatedBlueprintPaths.add(path);
/*     */     
/* 261 */     try { OutputStream outputStream = new BufferedOutputStream(Files.newOutputStream(path, new java.nio.file.OpenOption[0])); 
/* 262 */       try { BlueprintIo.write(outputStream, header, nativeImage, blockRegion, blockEntities, entities);
/* 263 */         outputStream.close(); } catch (Throwable throwable) { try { outputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException e)
/* 264 */     { e.printStackTrace(); }
/*     */ 
/*     */     
/* 267 */     nativeImage.close();
/*     */   }
/*     */   
/*     */   public static void open(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, List<class_2487> entities, boolean containsAir) {
/* 271 */     if (!AxiomClient.hasPermission(AxiomPermission.CAN_EXPORT_BLOCKS)) {
/* 272 */       ChatUtils.error("Server has disallowed saving blueprints");
/*     */       
/*     */       return;
/*     */     } 
/* 276 */     EditorWindowType.KEYBINDS.setOpen(false);
/*     */     
/* 278 */     if (blueprintPreview == null) {
/* 279 */       blueprintPreview = new BlueprintPreview();
/*     */     }
/*     */     
/* 282 */     showingWindow = true;
/* 283 */     blueprintPreview.setBlockRegion(blockRegion);
/* 284 */     BlueprintCreateWindow.blockRegion = blockRegion;
/* 285 */     BlueprintCreateWindow.blockEntities = blockEntities;
/* 286 */     BlueprintCreateWindow.entities = entities;
/* 287 */     BlueprintCreateWindow.containsAir = containsAir;
/* 288 */     saveFileCompletableFuture = null;
/*     */   }
/*     */   
/*     */   private static void close() {
/* 292 */     saveFileCompletableFuture = null;
/* 293 */     if (blueprintPreviewFuture != null) {
/* 294 */       blueprintPreviewFuture.thenAccept(class_1011::close);
/* 295 */       blueprintPreviewFuture = null;
/*     */     } 
/* 297 */     showingWindow = false;
/* 298 */     blockRegion = null;
/* 299 */     blockEntities = null;
/* 300 */     entities = null;
/* 301 */     if (blueprintPreview != null) {
/* 302 */       blueprintPreview.clear();
/*     */     }
/* 304 */     blueprintName.clear();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\BlueprintCreateWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */