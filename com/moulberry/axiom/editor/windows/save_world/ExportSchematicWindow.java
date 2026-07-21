/*     */ package com.moulberry.axiom.editor.windows.save_world;
/*     */ 
/*     */ import com.moulberry.axiom.downgrade.DowngradeVersion;
/*     */ import com.moulberry.axiom.downgrade.DowngradeVersionList;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.schematic.SchematicLoader;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.AsyncFileDialogs;
/*     */ import com.moulberry.axiom.utils.StringUtils;
/*     */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*     */ import com.moulberry.axiοm.utils.Authorization;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import imgui.type.ImString;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Locale;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_310;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExportSchematicWindow
/*     */ {
/*     */   private static boolean showingWindow = false;
/*  32 */   private static ChunkedBlockRegion blockRegion = null;
/*  33 */   private static Long2ObjectMap<CompressedBlockEntity> blockEntities = null;
/*  34 */   private static class_2487 additionalSchematicData = null;
/*  35 */   private static CompletableFuture<String> saveFileCompletableFuture = null;
/*     */   
/*  37 */   private static SaveSchematicAction saveSchematicAction = null;
/*  38 */   private static final ImString name = new ImString();
/*  39 */   private static final ImString author = new ImString();
/*  40 */   private static final int[] downgradeVersion = new int[] { 0 };
/*     */   
/*     */   public static void render() {
/*  43 */     String exportSchematic = "Export Schematic";
/*     */     
/*  45 */     if (!showingWindow) {
/*  46 */       if (ImGui.isPopupOpen(exportSchematic + "###ExportSchematic")) close(); 
/*     */       return;
/*     */     } 
/*  49 */     ImVec2 center = ImGui.getMainViewport().getCenter();
/*  50 */     ImGui.setNextWindowPos(center.x, center.y, 1, 0.5F, 0.5F);
/*  51 */     if (!ImGui.isPopupOpen(exportSchematic + "###ExportSchematic")) ImGui.openPopup("###ExportSchematic"); 
/*  52 */     if (ImGuiHelper.beginPopupModalCloseable(exportSchematic + "###ExportSchematic", 68)) {
/*  53 */       if (saveFileCompletableFuture != null && saveFileCompletableFuture.isDone()) {
/*  54 */         String filePath = saveFileCompletableFuture.join();
/*  55 */         saveFileCompletableFuture = null;
/*     */         
/*  57 */         if (filePath != null) {
/*  58 */           save(filePath);
/*     */           
/*  60 */           if (saveSchematicAction == null) {
/*  61 */             close();
/*  62 */             ImGui.closeCurrentPopup();
/*  63 */             ImGui.endPopup();
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/*     */       } 
/*  69 */       if (saveSchematicAction != null && saveSchematicAction.render()) {
/*  70 */         saveSchematicAction = null;
/*  71 */         close();
/*  72 */         ImGui.closeCurrentPopup();
/*  73 */         ImGui.endPopup();
/*     */         
/*     */         return;
/*     */       } 
/*  77 */       String[] versionStrings = DowngradeVersionList.getVersionStrings();
/*  78 */       if (versionStrings != null && versionStrings.length > 0) {
/*  79 */         if (!Authorization.hasCommercialLicense()) {
/*  80 */           ImGui.beginDisabled();
/*  81 */           ImGuiHelper.combo("Version", downgradeVersion, versionStrings);
/*  82 */           ImGui.endDisabled();
/*  83 */           ImGuiHelper.tooltip("Exporting to old versions is a Commercial License feature", 512);
/*     */         } else {
/*  85 */           ImGuiHelper.combo("Version", downgradeVersion, versionStrings);
/*     */         } 
/*  87 */       } else if (Authorization.hasCommercialLicense()) {
/*  88 */         ImGui.text("⚠ Missing data for 1.21.4. Version exporting is unavailable.");
/*     */       } 
/*     */       
/*  91 */       String username = (class_310.method_1551()).field_1724.method_5820();
/*  92 */       ImGui.inputText(AxiomI18n.get("axiom.editorui.window.create_blueprint.name"), name);
/*  93 */       ImGui.inputTextWithHint(AxiomI18n.get("axiom.editorui.window.create_blueprint.author"), username, author);
/*     */       
/*  95 */       boolean save = ImGui.button(AxiomI18n.get("axiom.editorui.window.create_blueprint.save"));
/*  96 */       ImGui.sameLine();
/*  97 */       if (ImGui.button(AxiomI18n.get("axiom.widget.cancel"))) {
/*  98 */         close();
/*  99 */         ImGui.closeCurrentPopup();
/* 100 */         ImGui.endPopup();
/*     */         
/*     */         return;
/*     */       } 
/* 104 */       if (save) {
/*     */         try {
/* 106 */           String extension; Path schematicDir = SchematicLoader.getDefaultSchematicDir();
/*     */           
/* 108 */           DowngradeVersion version = null;
/* 109 */           if (Authorization.hasCommercialLicense()) {
/* 110 */             version = DowngradeVersionList.getVersions().get(downgradeVersion[0]);
/*     */           }
/*     */ 
/*     */           
/* 114 */           if (version == null || version.getMaxDataVersion() >= 1631) {
/* 115 */             extension = "schem";
/*     */           } else {
/* 117 */             extension = "schematic";
/*     */           } 
/*     */           
/* 120 */           String blueprintNameString = ImGuiHelper.getString(name).trim();
/*     */           
/* 122 */           if (blueprintNameString.isEmpty()) {
/* 123 */             snakeName = "unnamed." + extension;
/*     */           } else {
/*     */             
/* 126 */             snakeName = blueprintNameString.toLowerCase(Locale.ROOT).replace(' ', '_') + "." + blueprintNameString.toLowerCase(Locale.ROOT).replace(' ', '_');
/*     */           } 
/*     */           
/* 129 */           String snakeName = StringUtils.sanitizePath(snakeName);
/*     */           
/* 131 */           saveFileCompletableFuture = AsyncFileDialogs.saveFileDialog(schematicDir.toString(), snakeName, "Schematic Files", new String[] { extension });
/*     */         }
/* 133 */         catch (Exception e) {
/* 134 */           e.printStackTrace();
/*     */         } 
/*     */       }
/*     */       
/* 138 */       ImGuiHelper.endPopupModalCloseable();
/*     */     } 
/* 140 */     if (!ImGui.isPopupOpen(exportSchematic + "###ExportSchematic")) close(); 
/*     */   }
/*     */   
/*     */   private static void save(String filePathName) {
/* 144 */     filePathName = filePathName.replace(".schem.schem", ".schem");
/* 145 */     filePathName = filePathName.replace(".schematic.schematic", ".schematic");
/* 146 */     Path path = Path.of(filePathName, new String[0]);
/*     */     
/* 148 */     DowngradeVersion version = null;
/* 149 */     if (Authorization.hasCommercialLicense()) {
/* 150 */       version = DowngradeVersionList.getVersions().get(downgradeVersion[0]);
/*     */     }
/*     */     
/* 153 */     String authorNameStr = ImGuiHelper.getString(author).trim();
/* 154 */     if (authorNameStr.isEmpty()) {
/* 155 */       authorNameStr = ((class_310.method_1551()).field_1724 == null) ? "Unknown" : (class_310.method_1551()).field_1724.method_5820();
/*     */     }
/* 157 */     String schematicNameStr = ImGuiHelper.getString(name);
/*     */     
/* 159 */     saveSchematicAction = new SaveSchematicAction(path, blockRegion, blockEntities, version, schematicNameStr, authorNameStr, additionalSchematicData);
/*     */     
/* 161 */     if (saveSchematicAction.run()) saveSchematicAction = null; 
/*     */   }
/*     */   
/*     */   public static void open(ChunkedBlockRegion blockRegion, Long2ObjectMap<CompressedBlockEntity> blockEntities, class_2487 additionalSchematicData) {
/* 165 */     showingWindow = true;
/* 166 */     ExportSchematicWindow.blockRegion = blockRegion;
/* 167 */     ExportSchematicWindow.blockEntities = blockEntities;
/* 168 */     ExportSchematicWindow.additionalSchematicData = additionalSchematicData;
/* 169 */     saveFileCompletableFuture = null;
/*     */   }
/*     */   
/*     */   private static void close() {
/* 173 */     saveFileCompletableFuture = null;
/* 174 */     showingWindow = false;
/* 175 */     blockRegion = null;
/* 176 */     blockEntities = null;
/* 177 */     additionalSchematicData = null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\windows\save_world\ExportSchematicWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */