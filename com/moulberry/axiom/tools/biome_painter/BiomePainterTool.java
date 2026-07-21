/*     */ package com.moulberry.axiom.tools.biome_painter;
/*     */ 
/*     */ import com.moulberry.axiom.BiomeDataManager;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.brush_shapes.BrushShape;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.widgets.BrushWidget;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPathProvider;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPather;
/*     */ import com.moulberry.axiom.pather.async.AsyncToolPatherUnique;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.IntWrapper;
/*     */ import com.moulberry.axiom.world_modification.BiomeBuffer;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import imgui.ImGui;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_1959;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2806;
/*     */ import net.minecraft.class_2818;
/*     */ import net.minecraft.class_2826;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_5321;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_6880;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class BiomePainterTool
/*     */   implements Tool {
/*  52 */   private final ChunkedBooleanRegion chunkedBooleanRegion = new ChunkedBooleanRegion();
/*     */   
/*     */   private boolean usingTool = false;
/*  55 */   private AsyncToolPathProvider pathProvider = null;
/*     */ 
/*     */   
/*  58 */   private final BrushWidget brushWidget = new BrushWidget();
/*     */   
/*     */   private boolean biomeOverlay = true;
/*     */   private boolean fillVertically = false;
/*  62 */   private static final int[] selectedBiome = new int[] { 0 };
/*  63 */   private static final List<BiomeWithIndex> filteredBiomes = new ArrayList<>();
/*  64 */   private static String biomeFilter = ""; private static final class BiomeWithIndex extends Record { private final String prettyName; private final int index;
/*  65 */     private BiomeWithIndex(String prettyName, int index) { this.prettyName = prettyName; this.index = index; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/biome_painter/BiomePainterTool$BiomeWithIndex;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #65	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  65 */       //   0	7	0	this	Lcom/moulberry/axiom/tools/biome_painter/BiomePainterTool$BiomeWithIndex; } public String prettyName() { return this.prettyName; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/biome_painter/BiomePainterTool$BiomeWithIndex;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #65	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/tools/biome_painter/BiomePainterTool$BiomeWithIndex; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/biome_painter/BiomePainterTool$BiomeWithIndex;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #65	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/tools/biome_painter/BiomePainterTool$BiomeWithIndex;
/*  65 */       //   0	8	1	o	Ljava/lang/Object; } public int index() { return this.index; }
/*     */      }
/*     */   
/*     */   public void reset() {
/*  69 */     this.usingTool = false;
/*  70 */     this.chunkedBooleanRegion.clear();
/*  71 */     if (this.pathProvider != null) {
/*  72 */       this.pathProvider.close();
/*  73 */       this.pathProvider = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*  79 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  81 */         reset();
/*     */         
/*  83 */         this.usingTool = true;
/*  84 */         this.pathProvider = new AsyncToolPathProvider(createToolPather(this.brushWidget.getBrushShape()));
/*     */         
/*  86 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ESCAPE:
/*  89 */         if (this.usingTool) {
/*  90 */           reset();
/*  91 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/*  95 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 100 */     if (!this.usingTool) {
/* 101 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 102 */       if (result == null) {
/* 103 */         Selection.render(camera, time, matrices, projection, 7);
/*     */         
/*     */         return;
/*     */       } 
/* 107 */       Selection.render(camera, time, matrices, projection, 4);
/* 108 */       this.brushWidget.renderPreview(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 3);
/*     */     }
/* 110 */     else if (Tool.cancelUsing()) {
/* 111 */       reset();
/* 112 */     } else if (!Tool.isMouseDown(1)) {
/* 113 */       class_638 level = (class_310.method_1551()).field_1687;
/* 114 */       if (level == null) {
/* 115 */         reset();
/*     */         
/*     */         return;
/*     */       } 
/* 119 */       BiomeDataManager biomeDataManager = BiomeDataManager.get();
/* 120 */       if (biomeDataManager == null) {
/* 121 */         reset();
/*     */         
/*     */         return;
/*     */       } 
/* 125 */       List<BiomeDataManager.BiomeDataEntry> biomes = biomeDataManager.biomes();
/* 126 */       if (selectedBiome[0] < 0 || selectedBiome[0] >= biomes.size()) {
/* 127 */         reset();
/*     */         
/*     */         return;
/*     */       } 
/* 131 */       this.pathProvider.finish();
/*     */       
/* 133 */       class_5321<class_1959> biome = ((BiomeDataManager.BiomeDataEntry)biomes.get(selectedBiome[0])).key();
/*     */       
/* 135 */       BiomeBuffer setOperation = new BiomeBuffer();
/* 136 */       BiomeBuffer previousBiomesForUndo = new BiomeBuffer();
/* 137 */       IntWrapper count = new IntWrapper();
/*     */       
/* 139 */       if (this.fillVertically) {
/* 140 */         PositionSet alreadyChecked = new PositionSet();
/*     */         
/* 142 */         this.chunkedBooleanRegion.forEach((x, y, z) -> {
/*     */               if (alreadyChecked.add(x, 0, z)) {
/*     */                 class_2818 chunk = (class_2818)level.method_8402(x >> 2, z >> 2, class_2806.field_12803, false);
/*     */                 if (chunk == null)
/*     */                   return; 
/*     */                 int sectionCount = chunk.method_32890();
/*     */                 int minSection = chunk.method_32891();
/*     */                 for (int i = 0; i < sectionCount; i++) {
/*     */                   class_2826 section = chunk.method_38259(i);
/*     */                   for (int ly = 0; ly < 4; ly++) {
/*     */                     class_6880<class_1959> oldBiome = section.method_38293(x & 0x3, ly, z & 0x3);
/*     */                     if (oldBiome instanceof class_6880.class_6883) {
/*     */                       class_6880.class_6883<class_1959> reference = (class_6880.class_6883<class_1959>)oldBiome;
/*     */                       class_5321<class_1959> oldBiomeKey = reference.method_40237();
/*     */                       if (oldBiomeKey != biome) {
/*     */                         int by = (i + minSection << 2) + ly;
/*     */                         setOperation.set(x, by, z, biome);
/*     */                         previousBiomesForUndo.set(x, by, z, oldBiomeKey);
/*     */                         count.value++;
/*     */                       } 
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             });
/*     */       } else {
/* 168 */         this.chunkedBooleanRegion.forEach((x, y, z) -> {
/*     */               class_2818 chunk = (class_2818)level.method_8402(x >> 2, z >> 2, class_2806.field_12803, false);
/*     */               if (chunk == null) {
/*     */                 return;
/*     */               }
/*     */               int index = level.method_31603(y >> 2);
/*     */               if (index < 0 || index >= level.method_32890()) {
/*     */                 return;
/*     */               }
/*     */               class_2826 section = chunk.method_38259(index);
/*     */               class_6880<class_1959> oldBiome = section.method_38293(x & 0x3, y & 0x3, z & 0x3);
/*     */               if (oldBiome instanceof class_6880.class_6883) {
/*     */                 class_6880.class_6883<class_1959> reference = (class_6880.class_6883<class_1959>)oldBiome;
/*     */                 class_5321<class_1959> oldBiomeKey = reference.method_40237();
/*     */                 if (oldBiomeKey != biome) {
/*     */                   setOperation.set(x, y, z, biome);
/*     */                   previousBiomesForUndo.set(x, y, z, oldBiomeKey);
/*     */                   count.value++;
/*     */                 } 
/*     */               } 
/*     */             });
/*     */       } 
/* 190 */       class_2338 center = this.chunkedBooleanRegion.getCenter();
/* 191 */       center = new class_2338(center.method_10263() * 4 + 2, center.method_10264() * 4 + 2, center.method_10260() * 4 + 2);
/*     */       
/* 193 */       String countString = NumberFormat.getInstance().format(count.value * 4L * 4L * 4L);
/* 194 */       String historyDescription = AxiomI18n.get("axiom.history_description.biome_painted", new Object[] { countString });
/* 195 */       Dispatcher.push(new HistoryEntry(setOperation, previousBiomesForUndo, center, historyDescription, 0));
/* 196 */       reset();
/*     */     } else {
/* 198 */       class_638 level = (class_310.method_1551()).field_1687;
/* 199 */       if (level == null)
/* 200 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*     */       
/* 202 */       this.pathProvider.update();
/*     */       
/* 204 */       this.chunkedBooleanRegion.setScale(4.0F, 4.0F, 4.0F);
/* 205 */       this.chunkedBooleanRegion.render(camera, class_243.field_1353, matrices, projection, time, 1);
/*     */     } 
/*     */   }
/*     */   
/*     */   private AsyncToolPather createToolPather(BrushShape brushShape) {
/* 210 */     class_638 level = (class_310.method_1551()).field_1687;
/* 211 */     MaskElement maskElement = MaskManager.getDestMask();
/* 212 */     MaskContext maskContext = new MaskContext((class_1937)level);
/*     */     
/* 214 */     return (AsyncToolPather)new AsyncToolPatherUnique(brushShape, (x, y, z) -> {
/*     */           if (maskElement.test(maskContext.reset(), x, y, z)) {
/*     */             this.chunkedBooleanRegion.add(x >> 2, y >> 2, z >> 2);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRenderBiomeOverlay() {
/* 223 */     return this.biomeOverlay;
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 228 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/* 229 */     this.brushWidget.displayImgui();
/*     */     
/* 231 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.biome_painter"));
/*     */     
/* 233 */     renderBiomeDropdown();
/*     */     
/* 235 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.biome_painter.fill_vertically"), this.fillVertically)) {
/* 236 */       this.fillVertically = !this.fillVertically;
/*     */     }
/*     */     
/* 239 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.biome_painter.visualize_biomes"), this.biomeOverlay)) {
/* 240 */       this.biomeOverlay = !this.biomeOverlay;
/*     */     }
/*     */   }
/*     */   
/*     */   private static void renderBiomeDropdown() {
/* 245 */     BiomeDataManager biomeDataManager = BiomeDataManager.get();
/* 246 */     if (biomeDataManager == null) {
/* 247 */       ImGui.text(AxiomI18n.get("axiom.widget.error_biome_registry"));
/*     */       
/*     */       return;
/*     */     } 
/* 251 */     if (biomeDataManager.justRefreshed()) {
/* 252 */       filteredBiomes.clear();
/* 253 */       biomeFilter = "";
/*     */     } 
/*     */     
/* 256 */     List<BiomeDataManager.BiomeDataEntry> biomes = biomeDataManager.biomes();
/* 257 */     if (biomes.isEmpty()) {
/* 258 */       ImGui.text(AxiomI18n.get("axiom.widget.error_biome_registry"));
/*     */       
/*     */       return;
/*     */     } 
/* 262 */     if (selectedBiome[0] >= biomes.size()) selectedBiome[0] = 0;
/*     */     
/* 264 */     String currentBiome = ((BiomeDataManager.BiomeDataEntry)biomes.get(selectedBiome[0])).prettyName();
/*     */     
/* 266 */     if (ImGui.beginCombo("##Biomes", biomeFilter.isEmpty() ? currentBiome : biomeFilter)) {
/* 267 */       ImGui.captureKeyboardFromApp();
/*     */       
/* 269 */       String biomeFilterOld = biomeFilter;
/* 270 */       biomeFilter = ImGuiHelper.modifyFromInput(biomeFilter);
/*     */       
/* 272 */       boolean enterPressed = ImGui.isKeyDown(257);
/*     */       
/* 274 */       if (biomeFilter.isEmpty()) {
/* 275 */         for (int i = 0; i < biomes.size(); i++) {
/* 276 */           ImGui.pushID(i);
/* 277 */           boolean selected = (i == selectedBiome[0]);
/* 278 */           if (ImGui.selectable(((BiomeDataManager.BiomeDataEntry)biomes.get(i)).prettyName(), selected) && !selected) {
/* 279 */             selectedBiome[0] = i;
/*     */           }
/* 281 */           if (enterPressed && ImGui.isItemFocused()) {
/* 282 */             selectedBiome[0] = i;
/* 283 */             ImGui.popID();
/* 284 */             ImGui.closeCurrentPopup();
/* 285 */             ImGui.endCombo();
/*     */             return;
/*     */           } 
/* 288 */           if (selected) ImGui.setItemDefaultFocus(); 
/* 289 */           ImGui.popID();
/*     */         } 
/*     */         
/* 292 */         if (enterPressed) {
/* 293 */           selectedBiome[0] = 0;
/* 294 */           ImGui.closeCurrentPopup();
/*     */         } 
/*     */       } else {
/* 297 */         if (!biomeFilter.equals(biomeFilterOld)) {
/* 298 */           String filterLower = biomeFilter.toLowerCase(Locale.ROOT);
/* 299 */           filteredBiomes.clear();
/* 300 */           for (int j = 0; j < biomes.size(); j++) {
/* 301 */             String biome = ((BiomeDataManager.BiomeDataEntry)biomes.get(j)).prettyName();
/* 302 */             if (biome.toLowerCase(Locale.ROOT).contains(filterLower)) {
/* 303 */               filteredBiomes.add(new BiomeWithIndex(biome, j));
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 308 */         for (int i = 0; i < filteredBiomes.size(); i++) {
/* 309 */           ImGui.pushID(i);
/* 310 */           BiomeWithIndex biomeWithIndex = filteredBiomes.get(i);
/* 311 */           boolean selected = (biomeWithIndex.index == selectedBiome[0]);
/* 312 */           if (ImGui.selectable(biomeWithIndex.prettyName, selected) && !selected) {
/* 313 */             selectedBiome[0] = biomeWithIndex.index;
/*     */           }
/* 315 */           if (enterPressed && ImGui.isItemFocused()) {
/* 316 */             selectedBiome[0] = biomeWithIndex.index;
/* 317 */             ImGui.popID();
/* 318 */             ImGui.closeCurrentPopup();
/* 319 */             ImGui.endCombo();
/*     */             return;
/*     */           } 
/* 322 */           if (selected) ImGui.setItemDefaultFocus(); 
/* 323 */           ImGui.popID();
/*     */         } 
/*     */         
/* 326 */         if (enterPressed && filteredBiomes.size() > 0) {
/* 327 */           selectedBiome[0] = ((BiomeWithIndex)filteredBiomes.get(0)).index;
/* 328 */           ImGui.closeCurrentPopup();
/*     */         } 
/*     */       } 
/*     */       
/* 332 */       ImGui.endCombo();
/*     */     } else {
/* 334 */       biomeFilter = "";
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 340 */     if (!this.usingTool) return null; 
/* 341 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean initiateAdjustment() {
/* 346 */     return this.brushWidget.initiateAdjustment();
/*     */   }
/*     */ 
/*     */   
/*     */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 351 */     return this.brushWidget.renderAdjustment(mouseX, mouseY, mouseDelta);
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 356 */     return AxiomI18n.get("axiom.tool.biome_painter");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 361 */     tag.method_10556("FillVertically", this.fillVertically);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 366 */     this.fillVertically = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "FillVertically", false);
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 371 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean showToolSmoothing() {
/* 376 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 381 */     return "biome_painter";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 386 */     return EnumSet.of(AxiomPermission.TOOL_BIOMEPAINTER, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\biome_painter\BiomePainterTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */