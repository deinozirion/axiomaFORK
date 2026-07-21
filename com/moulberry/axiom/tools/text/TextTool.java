/*     */ package com.moulberry.axiom.tools.text;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.block_maps.HDVoxelMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.AsyncFileDialogs;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import imgui.ImGui;
/*     */ import imgui.type.ImString;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.minecraft.class_156;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_9801;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class TextTool implements Tool {
/*  48 */   private final PositionSet cutout = new PositionSet();
/*  49 */   private final ChunkedBlockRegion blocks = new ChunkedBlockRegion(); @Nullable
/*  50 */   private Gizmo gizmo = null;
/*     */   
/*  52 */   private class_2680 oldActiveBlock = null;
/*  53 */   private Path oldCustomFont = null;
/*     */   
/*  55 */   private final ImString text = new ImString(256);
/*  56 */   private final int[] direction = new int[] { 0 };
/*     */   
/*  58 */   private final int[] size = new int[] { 64 };
/*     */   private boolean useFullBlocks = false;
/*     */   private boolean useBuiltinFont = true;
/*  61 */   private Path customFont = null;
/*     */ 
/*     */   
/*     */   public void reset() {
/*  65 */     if (this.gizmo != null) {
/*  66 */       ChunkRenderOverrider.INSTANCE.release("text_tool");
/*  67 */       this.gizmo = null;
/*     */     } 
/*  69 */     this.blocks.clear();
/*     */   }
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     RayCaster.RaycastResult result;
/*  74 */     switch (action) {
/*     */       case field_1135:
/*  76 */         result = Tool.raycastBlock();
/*  77 */         if (result != null) {
/*  78 */           if (this.gizmo == null) {
/*  79 */             ChunkRenderOverrider.INSTANCE.acquire("text_tool");
/*     */           }
/*  81 */           this.gizmo = new Gizmo(result.getBlockPos());
/*     */           
/*  83 */           drawText();
/*     */         } 
/*  85 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case field_1134:
/*  88 */         if (this.gizmo != null)
/*  89 */           return UserAction.ActionResult.USED_STOP;  break;
/*     */       case field_1133:
/*     */       case field_1137:
/*     */       case null:
/*  93 */         if (this.gizmo == null) return UserAction.ActionResult.NOT_HANDLED; 
/*  94 */         reset();
/*  95 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case null:
/*  98 */         if (this.gizmo != null && !this.blocks.isEmpty()) {
/*     */           
/* 100 */           String countString = NumberFormat.getInstance().format(this.blocks.count());
/* 101 */           String historyDescription = AxiomI18n.get("axiom.history_description.text_tool", new Object[] { countString });
/*     */           
/* 103 */           if (this.direction[0] == 0 || this.direction[0] == 1) {
/* 104 */             int minX = this.blocks.min().method_10263();
/* 105 */             int minZ = this.blocks.min().method_10260();
/* 106 */             RegionHelper.pushBlockRegionChangeOffset(this.blocks, this.gizmo.getTargetPosition().method_10069(-minX, 0, -minZ), historyDescription, 0);
/*     */           } else {
/*     */             
/* 109 */             int maxX = this.blocks.max().method_10263();
/* 110 */             int maxZ = this.blocks.max().method_10260();
/* 111 */             RegionHelper.pushBlockRegionChangeOffset(this.blocks, this.gizmo.getTargetPosition().method_10069(-maxX, 0, -maxZ), historyDescription, 0);
/*     */           } 
/*     */           
/* 114 */           reset();
/*     */         } 
/* 116 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case null:
/* 119 */         if (leftClick()) return UserAction.ActionResult.USED_STOP; 
/* 120 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */       
/*     */       case null:
/* 123 */         if (this.gizmo != null) {
/* 124 */           UserAction.ScrollAmount scrollObject = (UserAction.ScrollAmount)object;
/* 125 */           handleScroll(scrollObject.scrollX(), scrollObject.scrollY());
/* 126 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 130 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */   
/*     */   private boolean leftClick() {
/* 134 */     if (this.gizmo == null) return false; 
/* 135 */     return this.gizmo.leftClick();
/*     */   }
/*     */   
/*     */   public void handleScroll(int xScroll, int yScroll) {
/* 139 */     if (this.gizmo == null || (EditorUI.isCtrlOrCmdDown() && !this.gizmo.isGrabbed()))
/*     */       return; 
/* 141 */     if (this.gizmo != null) {
/* 142 */       class_243 lookDirection = Tool.getLookDirection();
/* 143 */       if (lookDirection == null)
/*     */         return; 
/* 145 */       class_2338 oldPosition = this.gizmo.getTargetPosition();
/* 146 */       this.gizmo.handleScroll(xScroll, yScroll, EditorUI.isCtrlOrCmdDown(), lookDirection);
/* 147 */       if (!oldPosition.equals(this.gizmo.getTargetPosition()) && !this.blocks.isEmpty()) {
/* 148 */         if (this.direction[0] == 0 || this.direction[0] == 1) {
/* 149 */           int minX = this.blocks.min().method_10263();
/* 150 */           int minZ = this.blocks.min().method_10260();
/* 151 */           ChunkRenderOverrider.INSTANCE.cutoutBoolean(this.cutout, this.gizmo.getTargetPosition().method_10069(-minX, 0, -minZ));
/*     */         } else {
/* 153 */           int maxX = this.blocks.max().method_10263();
/* 154 */           int maxZ = this.blocks.max().method_10260();
/* 155 */           ChunkRenderOverrider.INSTANCE.cutoutBoolean(this.cutout, this.gizmo.getTargetPosition().method_10069(-maxX, 0, -maxZ));
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void drawText() {
/* 162 */     if (this.gizmo == null)
/* 163 */       return;  this.oldActiveBlock = Tool.getActiveBlock();
/* 164 */     this.oldCustomFont = this.customFont;
/*     */     
/* 166 */     float size = this.size[0];
/* 167 */     if (size < 8.0F) size = 8.0F; 
/* 168 */     if (size > 256.0F) size = 256.0F;
/*     */     
/* 170 */     String text = ImGuiHelper.getString(this.text);
/*     */     
/* 172 */     this.blocks.clear();
/* 173 */     HDVoxelMap.HDVoxelBaseBlocks blocks = HDVoxelMap.getAssociatedBlocks(this.oldActiveBlock.method_26204());
/* 174 */     if (blocks != null && !this.useFullBlocks) {
/* 175 */       TextDrawing.drawFancy(this.blocks, this.useBuiltinFont ? null : this.customFont, blocks, text, this.direction[0], size);
/*     */     } else {
/* 177 */       TextDrawing.drawSimple(this.blocks, this.useBuiltinFont ? null : this.customFont, this.oldActiveBlock, text, this.direction[0], size / 2.0F);
/*     */     } 
/*     */     
/* 180 */     if (this.blocks.isEmpty()) {
/* 181 */       this.cutout.clear();
/* 182 */       ChunkRenderOverrider.INSTANCE.clear();
/*     */     } else {
/* 184 */       this.cutout.clear();
/* 185 */       this.blocks.forEachEntry((x, y, z, block) -> this.cutout.add(x, y, z));
/*     */ 
/*     */       
/* 188 */       if (this.direction[0] == 0 || this.direction[0] == 1) {
/* 189 */         int minX = this.blocks.min().method_10263();
/* 190 */         int minZ = this.blocks.min().method_10260();
/* 191 */         ChunkRenderOverrider.INSTANCE.cutoutBoolean(this.cutout, this.gizmo.getTargetPosition().method_10069(-minX, 0, -minZ));
/*     */       } else {
/* 193 */         int maxX = this.blocks.max().method_10263();
/* 194 */         int maxZ = this.blocks.max().method_10260();
/* 195 */         ChunkRenderOverrider.INSTANCE.cutoutBoolean(this.cutout, this.gizmo.getTargetPosition().method_10069(-maxX, 0, -maxZ));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 202 */     if (this.gizmo == null) {
/* 203 */       Tool.renderRaycastOverlay(Tool.raycastBlock(), matrices, camera);
/*     */     }
/*     */     
/* 206 */     if (this.oldActiveBlock != Tool.getActiveBlock()) {
/* 207 */       drawText();
/*     */     }
/* 209 */     if (this.customFont != this.oldCustomFont) {
/* 210 */       drawText();
/*     */     }
/*     */     
/* 213 */     if (this.gizmo != null) {
/* 214 */       class_243 lookDirection = Tool.getLookDirection();
/* 215 */       boolean isLeftDown = Tool.isMouseDown(0);
/* 216 */       boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/* 217 */       boolean showGizmo = (!EditorUI.isActive() || !isCtrlDown);
/*     */       
/* 219 */       class_2338 oldPosition = this.gizmo.getTargetPosition();
/* 220 */       this.gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*     */       
/* 222 */       this.gizmo.setAxisDirections(((camera.method_19326()).field_1352 > this.gizmo.getTargetPosition().method_10263()), 
/* 223 */           ((camera.method_19326()).field_1351 > this.gizmo.getTargetPosition().method_10264()), 
/* 224 */           ((camera.method_19326()).field_1350 > this.gizmo.getTargetPosition().method_10260()));
/*     */       
/* 226 */       if (!this.blocks.isEmpty()) {
/* 227 */         class_243 blockOffset, one, two; if (!oldPosition.equals(this.gizmo.getTargetPosition())) {
/* 228 */           if (this.direction[0] == 0 || this.direction[0] == 1) {
/* 229 */             int i = this.blocks.min().method_10263();
/* 230 */             int j = this.blocks.min().method_10260();
/* 231 */             ChunkRenderOverrider.INSTANCE.cutoutBoolean(this.cutout, this.gizmo.getTargetPosition().method_10069(-i, 0, -j));
/*     */           } else {
/* 233 */             int i = this.blocks.max().method_10263();
/* 234 */             int j = this.blocks.max().method_10260();
/* 235 */             ChunkRenderOverrider.INSTANCE.cutoutBoolean(this.cutout, this.gizmo.getTargetPosition().method_10069(-i, 0, -j));
/*     */           } 
/*     */         }
/*     */         
/* 239 */         int minX = this.blocks.min().method_10263();
/* 240 */         int minY = this.blocks.min().method_10264();
/* 241 */         int minZ = this.blocks.min().method_10260();
/* 242 */         int maxX = this.blocks.max().method_10263();
/* 243 */         int maxY = this.blocks.max().method_10264();
/* 244 */         int maxZ = this.blocks.max().method_10260();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 250 */         if (this.direction[0] == 0 || this.direction[0] == 1) {
/* 251 */           blockOffset = this.gizmo.getInterpPosition().method_1023(0.5D, 0.5D, 0.5D).method_1023(minX, 0.0D, minZ);
/*     */           
/* 253 */           one = this.gizmo.getInterpPosition().method_1023(0.5D, 0.5D, 0.5D).method_1031(0.0D, minY, 0.0D);
/* 254 */           two = this.gizmo.getInterpPosition().method_1031(0.5D, 0.5D, 0.5D).method_1031((maxX - minX), maxY, (maxZ - minZ));
/*     */         } else {
/* 256 */           blockOffset = this.gizmo.getInterpPosition().method_1023(0.5D, 0.5D, 0.5D).method_1023(maxX, 0.0D, maxZ);
/*     */           
/* 258 */           one = this.gizmo.getInterpPosition().method_1023(0.5D, 0.5D, 0.5D).method_1031((minX - maxX), minY, (minZ - maxZ));
/* 259 */           two = this.gizmo.getInterpPosition().method_1031(0.5D, 0.5D, 0.5D).method_1031(0.0D, maxY, 0.0D);
/*     */         } 
/* 261 */         this.blocks.render(camera, blockOffset, null, matrices, projection, 1.0F, 0.0F, false);
/*     */         
/* 263 */         renderBoundingBox(camera, time, matrices, one, two);
/*     */       } 
/*     */       
/* 266 */       if (this.gizmo.isGrabbed() || showGizmo) this.gizmo.render(matrices, camera, isCtrlDown); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void renderBoundingBox(class_4184 camera, long time, class_4587 matrices, class_243 one, class_243 two) {
/* 271 */     double minX = Math.min(one.method_10216(), two.method_10216()) - 1.0E-4D;
/* 272 */     double minY = Math.min(one.method_10214(), two.method_10214()) - 1.0E-4D;
/* 273 */     double minZ = Math.min(one.method_10215(), two.method_10215()) - 1.0E-4D;
/* 274 */     double maxX = Math.max(one.method_10216(), two.method_10216()) + 1.0E-4D;
/* 275 */     double maxY = Math.max(one.method_10214(), two.method_10214()) + 1.0E-4D;
/* 276 */     double maxZ = Math.max(one.method_10215(), two.method_10215()) + 1.0E-4D;
/*     */     
/* 278 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*     */     
/* 280 */     matrices.method_22903();
/* 281 */     matrices.method_22904(minX - (camera.method_19326()).field_1352, minY - (camera.method_19326()).field_1351, minZ - (camera.method_19326()).field_1350);
/* 282 */     RenderHelper.tryApplyModelViewMatrix();
/*     */     
/* 284 */     float sizeX = (float)(maxX - minX);
/* 285 */     float sizeY = (float)(maxY - minY);
/* 286 */     float sizeZ = (float)(maxZ - minZ);
/*     */ 
/*     */     
/* 289 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 290 */     Shapes.lineBox(matrices, (class_4588)bufferBuilder, 0.0F, 0.0F, 0.0F, sizeX, sizeY, sizeZ, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */     
/* 293 */     class_9801 meshData = bufferBuilder.method_60794();
/*     */ 
/*     */     
/* 296 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 0.5F);
/* 297 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, false);
/*     */     
/* 299 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 0.15F);
/* 300 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_IGNORE_DEPTH, null, meshData, true);
/* 301 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 303 */     matrices.method_22909();
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 308 */     boolean changed = false;
/*     */     
/* 310 */     changed |= ImGui.inputText(AxiomI18n.get("axiom.tool.text.text_input"), this.text);
/*     */     
/* 312 */     changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.text.direction"), this.direction, new String[] { "+X", "+Z", "-X", "-Z" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 319 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.text.font"));
/*     */     
/* 321 */     changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.text.text_size"), this.size, 12, 256);
/*     */     
/* 323 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.text.use_builtin_font"), this.useBuiltinFont)) {
/* 324 */       this.useBuiltinFont = !this.useBuiltinFont;
/* 325 */       changed = true;
/*     */     } 
/*     */     
/* 328 */     if (!this.useBuiltinFont) {
/*     */       String selectFontText;
/* 330 */       if (this.customFont != null) {
/* 331 */         selectFontText = AxiomI18n.get("axiom.tool.text.font") + ": " + AxiomI18n.get("axiom.tool.text.font");
/*     */       } else {
/* 333 */         selectFontText = AxiomI18n.get("axiom.tool.text.select_font");
/*     */       } 
/* 335 */       if (ImGui.button(selectFontText)) {
/* 336 */         Path fontDirectory = getDefaultFontDirectory();
/* 337 */         String defaultPath = fontDirectory.toString();
/* 338 */         String separator = fontDirectory.getFileSystem().getSeparator();
/* 339 */         if (!defaultPath.endsWith(separator)) defaultPath = defaultPath + defaultPath; 
/* 340 */         CompletableFuture<String> future = AsyncFileDialogs.openFileDialog(defaultPath, "TrueType Font", new String[] { "ttf", "otf" });
/*     */         
/* 342 */         future.thenAccept(path -> this.customFont = Path.of(path, new String[0]));
/*     */       } 
/*     */     } 
/*     */     
/* 346 */     class_2680 activeBlock = Tool.getActiveBlock();
/* 347 */     if (HDVoxelMap.getAssociatedBlocks(activeBlock.method_26204()) != null) {
/* 348 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.text.rasterization"));
/* 349 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.text.use_full_blocks"), this.useFullBlocks)) {
/* 350 */         this.useFullBlocks = !this.useFullBlocks;
/* 351 */         changed = true;
/*     */       } 
/*     */     } 
/*     */     
/* 355 */     if (changed)
/* 356 */       drawText(); 
/*     */   }
/*     */   
/*     */   private Path getDefaultFontDirectory() {
/*     */     Path path;
/* 361 */     List<Path> possiblePaths = new ArrayList<>();
/*     */     
/* 363 */     switch (class_156.method_668()) { case field_1135:
/*     */       case field_1134:
/* 365 */         path = Path.of("/usr", new String[] { "share", "fonts" });
/* 366 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) possiblePaths.add(path); 
/* 367 */         path = Path.of("/usr", new String[] { "local", "share", "fonts" });
/* 368 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) possiblePaths.add(path); 
/* 369 */         path = Path.of(System.getProperty("user.home"), new String[] { ".local", "share", "fonts" });
/* 370 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) possiblePaths.add(path); 
/*     */         break;
/*     */       case field_1133:
/* 373 */         path = Path.of("C:/Windows", new String[] { "Fonts" });
/* 374 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) possiblePaths.add(path); 
/*     */         break;
/*     */       case field_1137:
/* 377 */         path = Path.of("/Library", new String[] { "Fonts" });
/* 378 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) possiblePaths.add(path); 
/* 379 */         path = Path.of("/System", new String[] { "Library", "Fonts" });
/* 380 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) possiblePaths.add(path); 
/* 381 */         path = Path.of(System.getProperty("user.home"), new String[] { "Library", "Fonts" });
/* 382 */         if (Files.exists(path, new java.nio.file.LinkOption[0])) possiblePaths.add(path);
/*     */         
/*     */         break; }
/*     */     
/* 386 */     int highestCount = 0;
/* 387 */     Path bestPath = null;
/* 388 */     for (Path possiblePath : possiblePaths) {
/* 389 */       int pathCount = countFontFiles(possiblePath);
/* 390 */       if (bestPath == null || pathCount > highestCount) {
/* 391 */         bestPath = possiblePath;
/* 392 */         highestCount = pathCount;
/*     */       } 
/*     */     } 
/*     */     
/* 396 */     if (bestPath != null) {
/* 397 */       return bestPath;
/*     */     }
/* 399 */     return FabricLoader.getInstance().getGameDir();
/*     */   }
/*     */ 
/*     */   
/*     */   private int countFontFiles(Path path) {
/* 404 */     if (!Files.exists(path, new java.nio.file.LinkOption[0]) || !Files.isDirectory(path, new java.nio.file.LinkOption[0])) {
/* 405 */       return 0;
/*     */     }
/*     */     try {
/* 408 */       int count = 0;
/* 409 */       for (Path child : Files.newDirectoryStream(path)) {
/* 410 */         String childName = child.getFileName().toString();
/* 411 */         if (childName.endsWith(".ttf") || childName.endsWith(".otf")) {
/* 412 */           count++;
/*     */         }
/*     */       } 
/* 415 */       return count;
/* 416 */     } catch (IOException e) {
/* 417 */       return 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 423 */     if (this.gizmo == null) return null; 
/* 424 */     return AxiomI18n.get("axiom.widget.cancel");
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEnter() {
/* 429 */     if (this.gizmo == null || this.blocks.isEmpty()) return null; 
/* 430 */     return AxiomI18n.get("axiom.widget.confirm");
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 435 */     return AxiomI18n.get("axiom.tool.text");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 440 */     tag.method_10569("Size", this.size[0]);
/* 441 */     tag.method_10556("UseFullBlocks", this.useFullBlocks);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 446 */     this.size[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Size", 64);
/* 447 */     this.useFullBlocks = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "UseFullBlocks", false);
/* 448 */     this.useBuiltinFont = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 453 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 458 */     return "text";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 463 */     return EnumSet.of(AxiomPermission.TOOL_TEXT, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\text\TextTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */