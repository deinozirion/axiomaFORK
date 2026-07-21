/*     */ package com.moulberry.axiom.tools.modelling;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.EditorWindowType;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.gizmo.ExtrudedGizmo;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.mask.elements.ConstantMaskElement;
/*     */ import com.moulberry.axiom.rasterization.HullRasterization;
/*     */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*     */ import com.moulberry.axiom.rasterization.SmartSurfaceRasterization;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.ExpandOffsets;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*     */ import com.moulberry.axiom.world_modification.undo.AdditionalUndoOperation;
/*     */ import com.moulberry.axiom.world_modification.undo.ModellingAdditionalUndoOperation;
/*     */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*     */ import imgui.ImGui;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Future;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_9801;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class ModellingTool
/*     */   implements Tool {
/*  60 */   private ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  61 */   private GizmoList gizmoList = new GizmoList();
/*  62 */   private final List<GizmoList> gridGizmos = new ArrayList<>();
/*     */   
/*     */   private boolean recalculate = false;
/*  65 */   private class_2680 lastActiveBlock = null;
/*     */   
/*     */   private boolean maskWindowOpen = false;
/*  68 */   private Future<ChunkedBlockRegion> pendingCalculation = null;
/*     */   
/*  70 */   private ExtrudedGizmo extrudedGizmo = null;
/*     */   
/*     */   private static final int MODE_FLAT_SURFACE = 0;
/*     */   
/*     */   private static final int MODE_CATMULL_ROM_SURFACE = 1;
/*     */   private static final int MODE_BEZIER_SURFACE = 2;
/*     */   private static final int MODE_CONVEX_HULL = 3;
/*     */   private static final int MODE_SMART_SURFACE = 4;
/*     */   private static final int MODE_TRIANGLE_STRIP = 5;
/*     */   private static final int MODE_TRIANGLE_FAN = 6;
/*  80 */   private final int[] mode = new int[] { 0 };
/*     */   
/*  82 */   private final int[] thickness = new int[] { 1 };
/*     */   
/*     */   private boolean visualizeMesh = false;
/*     */   
/*     */   private boolean offsetWhenPlacing = true;
/*     */   
/*     */   private boolean keepExisting = false;
/*     */   
/*     */   private boolean extendToGround = false;
/*     */   
/*     */   public ModellingTool() {
/*  93 */     this.gridGizmos.add(this.gizmoList);
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/*  98 */     this.gizmoList = new GizmoList();
/*  99 */     this.gridGizmos.clear();
/* 100 */     this.gridGizmos.add(this.gizmoList);
/*     */     
/* 102 */     this.chunkedBlockRegion.clear();
/* 103 */     this.recalculate = true;
/*     */   }
/*     */   
/*     */   public void restore(List<List<class_2338>> positions, int mode, int thickness, boolean keepExisting, boolean extendToGround) {
/* 107 */     reset();
/*     */     
/* 109 */     if (positions.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 113 */     this.gridGizmos.clear();
/*     */     
/* 115 */     for (List<class_2338> line : positions) {
/* 116 */       this.gizmoList.deselectActiveGizmo();
/* 117 */       this.gizmoList = new GizmoList();
/* 118 */       for (class_2338 pos : line) {
/* 119 */         this.gizmoList.addGizmo(class_243.method_24953((class_2382)pos));
/*     */       }
/* 121 */       this.gridGizmos.add(this.gizmoList);
/*     */     } 
/*     */     
/* 124 */     this.mode[0] = mode;
/* 125 */     this.thickness[0] = thickness;
/* 126 */     this.keepExisting = keepExisting;
/* 127 */     this.extendToGround = extendToGround;
/*     */   }
/*     */   
/*     */   public void markDirty() {
/* 131 */     this.recalculate = true;
/*     */   }
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     RayCaster.RaycastResult result;
/*     */     UserAction.ScrollAmount scrollAmount;
/* 136 */     switch (action) {
/*     */       case EXTRUDE:
/* 138 */         if (this.extrudedGizmo == null) {
/* 139 */           this.extrudedGizmo = this.gizmoList.extrude();
/* 140 */           if (this.extrudedGizmo == null) {
/* 141 */             for (GizmoList line : this.gridGizmos) {
/* 142 */               this.extrudedGizmo = line.extrude();
/* 143 */               if (this.extrudedGizmo != null) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */           }
/*     */         } 
/* 149 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case ENTER:
/* 152 */         if (this.extrudedGizmo != null) {
/* 153 */           finishExtrudeGizmo();
/* 154 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         
/* 157 */         pasteShape();
/* 158 */         reset();
/* 159 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case RIGHT_MOUSE:
/* 162 */         if (this.extrudedGizmo != null) {
/* 163 */           finishExtrudeGizmo();
/* 164 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         
/* 167 */         result = Tool.raycastBlock(false, true, true);
/* 168 */         if (result != null) {
/* 169 */           class_2338 blockPos = result.blockPos();
/*     */           
/* 171 */           if (this.offsetWhenPlacing) {
/* 172 */             blockPos = blockPos.method_10093(result.direction());
/*     */           }
/*     */           
/* 175 */           for (GizmoList line : this.gridGizmos) {
/* 176 */             if (line != this.gizmoList) {
/* 177 */               line.deselectActiveGizmo();
/*     */             }
/*     */           } 
/*     */           
/* 181 */           this.gizmoList.addGizmo(class_243.method_24953((class_2382)blockPos));
/* 182 */           this.recalculate = true;
/*     */         } 
/*     */         
/* 185 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case LEFT_MOUSE:
/* 188 */         if (this.extrudedGizmo != null) {
/* 189 */           finishExtrudeGizmo();
/* 190 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */ 
/*     */         
/* 194 */         if (this.gizmoList.leftClick()) {
/* 195 */           return UserAction.ActionResult.USED_STOP;
/*     */         }
/* 197 */         for (GizmoList line : this.gridGizmos) {
/* 198 */           if (line.leftClick()) {
/* 199 */             this.gizmoList = line;
/* 200 */             return UserAction.ActionResult.USED_STOP;
/*     */           } 
/*     */         } 
/*     */         
/* 204 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */       
/*     */       case ESCAPE:
/* 207 */         if (this.extrudedGizmo != null) {
/* 208 */           this.extrudedGizmo = null;
/* 209 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         
/* 212 */         if (this.gizmoList.hasActiveGizmo()) {
/* 213 */           this.gizmoList.deselectActiveGizmo();
/* 214 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */       case DELETE:
/* 218 */         if (this.extrudedGizmo != null) {
/* 219 */           this.extrudedGizmo = null;
/* 220 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         
/* 223 */         if (this.gizmoList.isEmpty()) {
/* 224 */           reset();
/*     */         } else {
/* 226 */           this.gizmoList.delete();
/*     */         } 
/*     */         
/* 229 */         this.recalculate = true;
/* 230 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case SCROLL:
/* 233 */         scrollAmount = (UserAction.ScrollAmount)object;
/* 234 */         if (handleScroll(scrollAmount.scrollX(), scrollAmount.scrollY())) {
/* 235 */           this.recalculate = true;
/* 236 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */       case REDO:
/* 240 */         if (this.gizmoList.redo()) {
/* 241 */           this.recalculate = true;
/* 242 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */       case UNDO:
/* 246 */         if (this.gizmoList.undo()) {
/* 247 */           this.recalculate = true;
/* 248 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         break;
/*     */     } 
/* 252 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */   
/*     */   private void finishExtrudeGizmo() {
/* 256 */     for (GizmoList line : this.gridGizmos) {
/* 257 */       if (line != this.gizmoList) {
/* 258 */         line.deselectActiveGizmo();
/*     */       }
/*     */     } 
/*     */     
/* 262 */     this.gizmoList.finishExtrude(this.extrudedGizmo, Tool.getLookDirection());
/* 263 */     this.recalculate = true;
/* 264 */     this.extrudedGizmo = null;
/*     */   }
/*     */   
/*     */   public boolean handleScroll(int xScroll, int yScroll) {
/* 268 */     return this.gizmoList.handleScroll(xScroll, yScroll);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 273 */     class_243 lookDirection = Tool.getLookDirection();
/*     */ 
/*     */     
/* 276 */     if (lookDirection != null && this.extrudedGizmo != null) {
/* 277 */       this.extrudedGizmo.render(matrices, camera, lookDirection);
/*     */     }
/*     */     
/* 280 */     if (modeSupportsGridGizmos()) {
/* 281 */       for (GizmoList line : this.gridGizmos) {
/* 282 */         this.recalculate |= line.updateGizmos(camera, time);
/*     */       }
/*     */     } else {
/* 285 */       this.recalculate |= this.gizmoList.updateGizmos(camera, time);
/*     */     } 
/*     */ 
/*     */     
/* 289 */     if (!this.gizmoList.hasGrabbedGizmo() && this.extrudedGizmo == null) {
/* 290 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/* 291 */       if (result != null) {
/* 292 */         class_2338 blockPos = result.blockPos();
/* 293 */         if (this.offsetWhenPlacing) {
/* 294 */           blockPos = blockPos.method_10093(result.direction());
/*     */         }
/* 296 */         Tool.renderRaycastOverlay(blockPos, matrices, camera);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 301 */     if (Tool.getActiveBlock() != this.lastActiveBlock) {
/* 302 */       this.lastActiveBlock = Tool.getActiveBlock();
/* 303 */       this.recalculate = true;
/*     */     } 
/*     */     
/* 306 */     boolean maskWindowOpen = EditorWindowType.TOOL_MASKS.isOpen();
/* 307 */     if (this.maskWindowOpen != maskWindowOpen) {
/* 308 */       this.maskWindowOpen = maskWindowOpen;
/* 309 */       this.recalculate = true;
/*     */     } 
/*     */ 
/*     */     
/* 313 */     if (this.recalculate) {
/* 314 */       recalculate();
/*     */     }
/*     */ 
/*     */     
/* 318 */     if (this.pendingCalculation != null && this.pendingCalculation.isDone()) {
/* 319 */       this.chunkedBlockRegion.clear();
/*     */       
/*     */       try {
/* 322 */         ChunkedBlockRegion output = this.pendingCalculation.get();
/* 323 */         if (output != null) {
/* 324 */           this.chunkedBlockRegion = output;
/*     */         }
/* 326 */       } catch (Exception exception) {}
/*     */       
/* 328 */       this.pendingCalculation = null;
/*     */     } 
/*     */     
/* 331 */     if (!this.chunkedBlockRegion.isEmpty()) {
/*     */       
/* 333 */       float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/*     */ 
/*     */       
/* 336 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*     */ 
/*     */ 
/*     */       
/* 340 */       renderShapeBounds(matrices, camera);
/*     */     } 
/*     */ 
/*     */     
/* 344 */     if (modeSupportsGridGizmos()) {
/* 345 */       for (GizmoList gridGizmo : this.gridGizmos) {
/* 346 */         gridGizmo.renderGizmos(matrices, camera);
/*     */       }
/*     */     } else {
/* 349 */       this.gizmoList.renderGizmos(matrices, camera);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean modeSupportsGridGizmos() {
/* 354 */     return (this.mode[0] == 2 || this.mode[0] == 1 || this.mode[0] == 0);
/*     */   } private void renderShapeBounds(class_4587 matrices, class_4184 camera) {
/*     */     List<Gizmo> lastLine, gizmos;
/*     */     int i;
/* 358 */     matrices.method_22903();
/* 359 */     matrices.method_22904(-(camera.method_19326()).field_1352, -(camera.method_19326()).field_1351, -(camera.method_19326()).field_1350);
/*     */     
/* 361 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 362 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 363 */     class_4587.class_4665 pose = matrices.method_23760();
/*     */     
/* 365 */     class_243 previewNewPos = null;
/*     */     
/* 367 */     if (this.gizmoList.hasActiveGizmo() && !Tool.isMouseDown(1) && !Tool.isMouseDown(0) && !EditorUI.isCtrlOrCmdDown()) {
/* 368 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/* 369 */       if (result != null) {
/* 370 */         class_2338 blockPos = result.blockPos();
/* 371 */         if (this.offsetWhenPlacing) {
/* 372 */           blockPos = blockPos.method_10093(result.direction());
/*     */         }
/*     */         
/* 375 */         previewNewPos = class_243.method_24953((class_2382)blockPos);
/*     */       } 
/*     */     } 
/*     */     
/* 379 */     switch (this.mode[0]) { case 0: case 1:
/*     */       case 2:
/* 381 */         lastLine = null;
/* 382 */         for (GizmoList gizmoList : this.gridGizmos) {
/* 383 */           if (gizmoList.isEmpty()) {
/*     */             continue;
/*     */           }
/*     */           
/* 387 */           List<Gizmo> line = gizmoList.getGizmos();
/* 388 */           for (int j = 0; j < line.size() - 1; j++) {
/* 389 */             boolean isActive = (gizmoList == this.gizmoList);
/* 390 */             class_243 from = ((Gizmo)line.get(j)).getInterpPosition();
/* 391 */             class_243 to = ((Gizmo)line.get(j + 1)).getInterpPosition();
/* 392 */             Shapes.line(bufferBuilder, pose, isActive ? 0.0F : 1.0F, isActive ? 1.0F : 0.0F, 0.0F, from, to);
/*     */             
/* 394 */             if (isActive && previewNewPos != null && ((Gizmo)line.get(j)).enableAxes) {
/* 395 */               Shapes.line(bufferBuilder, pose, 1.0F, 1.0F, 1.0F, from, previewNewPos);
/* 396 */               Shapes.line(bufferBuilder, pose, 1.0F, 1.0F, 1.0F, previewNewPos, to);
/*     */             } 
/*     */           } 
/*     */           
/* 400 */           if (lastLine != null) {
/* 401 */             drawConnectingLines(line, lastLine, bufferBuilder, pose);
/*     */           }
/* 403 */           lastLine = line;
/*     */         } 
/*     */         break;
/*     */       case 5:
/* 407 */         gizmos = this.gizmoList.getGizmos();
/* 408 */         for (i = 0; i < gizmos.size() - 1; i++) {
/* 409 */           class_243 from = ((Gizmo)gizmos.get(i)).getInterpPosition();
/* 410 */           class_243 to = ((Gizmo)gizmos.get(i + 1)).getInterpPosition();
/* 411 */           Shapes.line(bufferBuilder, pose, 1.0F, 0.0F, 0.0F, from, to);
/*     */           
/* 413 */           if (i < gizmos.size() - 2) {
/* 414 */             to = ((Gizmo)gizmos.get(i + 2)).getInterpPosition();
/* 415 */             Shapes.line(bufferBuilder, pose, 1.0F, 0.0F, 0.0F, from, to);
/*     */           } 
/*     */         } 
/*     */         break;
/*     */       case 6:
/* 420 */         gizmos = this.gizmoList.getGizmos();
/* 421 */         if (!gizmos.isEmpty()) {
/* 422 */           class_243 start = ((Gizmo)gizmos.get(0)).getInterpPosition();
/*     */           
/* 424 */           for (int j = 1; j < gizmos.size(); j++) {
/* 425 */             class_243 curr = ((Gizmo)gizmos.get(j)).getInterpPosition();
/* 426 */             Shapes.line(bufferBuilder, pose, 1.0F, 0.0F, 0.0F, start, curr);
/*     */             
/* 428 */             if (j < gizmos.size() - 1) {
/* 429 */               class_243 next = ((Gizmo)gizmos.get(j + 1)).getInterpPosition();
/* 430 */               Shapes.line(bufferBuilder, pose, 1.0F, 0.0F, 0.0F, curr, next);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         break; }
/*     */ 
/*     */     
/* 437 */     class_9801 meshData = bufferBuilder.method_60794();
/* 438 */     if (meshData != null) {
/* 439 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 0.5F);
/* 440 */       AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(meshData);
/* 441 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */     
/* 444 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   private static void drawConnectingLines(List<Gizmo> one, List<Gizmo> two, class_287 bufferBuilder, class_4587.class_4665 pose) {
/* 448 */     if (one.isEmpty() || two.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 452 */     if (one.size() < two.size()) {
/* 453 */       List<Gizmo> temp = one;
/* 454 */       one = two;
/* 455 */       two = temp;
/*     */     } 
/*     */     
/* 458 */     int skip = 0;
/*     */     
/* 460 */     while (one.size() - skip * 2 >= two.size() + 2) {
/* 461 */       class_243 from = ((Gizmo)one.get(skip)).getInterpPosition();
/* 462 */       class_243 to = ((Gizmo)two.get(0)).getInterpPosition();
/* 463 */       Shapes.line(bufferBuilder, pose, 0.33F, 1.0F, 1.0F, from, to);
/*     */       
/* 465 */       from = ((Gizmo)one.get(one.size() - 1 - skip)).getInterpPosition();
/* 466 */       to = ((Gizmo)two.get(two.size() - 1)).getInterpPosition();
/* 467 */       Shapes.line(bufferBuilder, pose, 0.33F, 1.0F, 1.0F, from, to);
/*     */       
/* 469 */       skip++;
/*     */     } 
/*     */     
/* 472 */     if (one.size() - skip * 2 == two.size()) {
/* 473 */       for (int i = 0; i < two.size(); i++) {
/* 474 */         class_243 from = ((Gizmo)two.get(i)).getInterpPosition();
/* 475 */         class_243 to = ((Gizmo)one.get(skip + i)).getInterpPosition();
/* 476 */         Shapes.line(bufferBuilder, pose, 0.33F, 1.0F, 1.0F, from, to);
/*     */       } 
/*     */     } else {
/* 479 */       for (int i = 0; i < two.size(); i++) {
/* 480 */         class_243 from = ((Gizmo)two.get(i)).getInterpPosition();
/* 481 */         class_243 to = ((Gizmo)one.get(skip + i)).getInterpPosition();
/* 482 */         Shapes.line(bufferBuilder, pose, 0.33F, 1.0F, 1.0F, from, to);
/*     */         
/* 484 */         to = ((Gizmo)one.get(skip + i + 1)).getInterpPosition();
/* 485 */         Shapes.line(bufferBuilder, pose, 0.33F, 1.0F, 1.0F, from, to);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void pasteShape() {
/* 491 */     List<List<class_2338>> positions = convertGizmosToPositions();
/* 492 */     ChunkedBlockRegion result = calculate(this.mode[0], positions, Tool.getActiveBlock(), this.visualizeMesh, this.thickness[0]);
/*     */     
/* 494 */     if (result == null || result.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 498 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/* 499 */     if (this.extendToGround && class_638 != null) {
/* 500 */       Position2ObjectMap<class_2680> newBlocks = new Position2ObjectMap(k -> new class_2680[4096]);
/*     */       
/* 502 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */       
/* 504 */       result.forEachEntry((x, y, z, block) -> {
/*     */             int yo = 1;
/*     */             
/*     */             while (yo < 256 && result.getBlockStateOrAir(x, y - yo, z).method_26215()) {
/*     */               class_2680 below = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - yo, z));
/*     */               
/*     */               if (below.method_26204() == class_2246.field_10243 || !below.method_45474()) {
/*     */                 break;
/*     */               }
/*     */               
/*     */               newBlocks.put(x, y - yo, z, block);
/*     */               
/*     */               yo++;
/*     */             } 
/*     */           });
/* 519 */       Objects.requireNonNull(result); newBlocks.forEachEntry(result::addBlock);
/*     */     } 
/*     */     
/* 522 */     String countString = NumberFormat.getInstance().format(result.count());
/* 523 */     String historyDescription = AxiomI18n.get("axiom.history_description.placed", new Object[] { countString });
/* 524 */     int modifiers = this.keepExisting ? HistoryEntry.MODIFIER_KEEP_EXISTING : 0;
/*     */     
/* 526 */     ModellingAdditionalUndoOperation additionalUndoOperation = new ModellingAdditionalUndoOperation(positions, this.mode[0], this.thickness[0], this.keepExisting, this.extendToGround);
/*     */     
/* 528 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/* 529 */     MaskElement maskElement = MaskManager.getDestMask();
/* 530 */     if (maskElement instanceof ConstantMaskElement) { ConstantMaskElement constantMaskElement = (ConstantMaskElement)maskElement;
/* 531 */       if (constantMaskElement.getConstant()) {
/* 532 */         RegionHelper.pushBlockRegionChange(result, null, historyDescription, modifiers, (AdditionalUndoOperation)additionalUndoOperation);
/*     */       } }
/*     */     else
/* 535 */     { ChunkedBlockRegion newChunkedBlockRegion = new ChunkedBlockRegion();
/* 536 */       result.forEachEntry((x, y, z, block) -> {
/*     */             if (maskElement.test(maskContext.reset(), x, y, z)) {
/*     */               newChunkedBlockRegion.addBlockWithoutDirty(x, y, z, block);
/*     */             }
/*     */           });
/* 541 */       RegionHelper.pushBlockRegionChange(newChunkedBlockRegion, null, historyDescription, modifiers, (AdditionalUndoOperation)additionalUndoOperation); }
/*     */   
/*     */   }
/*     */   
/*     */   private void recalculate() {
/* 546 */     if (this.pendingCalculation != null) {
/*     */       return;
/*     */     }
/*     */     
/* 550 */     this.recalculate = false;
/*     */     
/* 552 */     if (this.gridGizmos.isEmpty() || (this.gridGizmos.size() == 1 && this.gizmoList.isEmpty())) {
/* 553 */       this.chunkedBlockRegion.clear();
/*     */       
/*     */       return;
/*     */     } 
/* 557 */     List<List<class_2338>> positions = convertGizmosToPositions();
/* 558 */     this.pendingCalculation = Tool.sharedSingleThreadExecutor.submit(() -> calculate(this.mode[0], positions, Tool.getActiveBlock(), this.visualizeMesh, this.thickness[0]));
/*     */   }
/*     */   
/*     */   private List<List<class_2338>> convertGizmosToPositions() {
/* 562 */     List<List<class_2338>> positions = new ArrayList<>();
/*     */     
/* 564 */     if (modeSupportsGridGizmos()) {
/* 565 */       for (GizmoList line : this.gridGizmos) {
/* 566 */         if (line.isEmpty()) {
/*     */           continue;
/*     */         }
/*     */         
/* 570 */         List<class_2338> linePositions = new ArrayList<>();
/* 571 */         for (Gizmo gizmo : line.getGizmos()) {
/* 572 */           linePositions.add(gizmo.getTargetPosition());
/*     */         }
/* 574 */         positions.add(linePositions);
/*     */       } 
/*     */     } else {
/* 577 */       List<class_2338> linePositions = new ArrayList<>();
/* 578 */       for (Gizmo gizmo : this.gizmoList.getGizmos()) {
/* 579 */         linePositions.add(gizmo.getTargetPosition());
/*     */       }
/* 581 */       positions.add(linePositions);
/*     */     } 
/*     */     
/* 584 */     return positions; } private static ChunkedBlockRegion calculate(int mode, List<List<class_2338>> positions, class_2680 block, boolean visualizeMesh, int thickness) { PositionSet positionSet; class_2338[] points;
/*     */     int i;
/*     */     class_2338 start;
/*     */     int allOffsets[][], j;
/* 588 */     if (positions.isEmpty()) {
/* 589 */       return null;
/*     */     }
/*     */     
/* 592 */     List<class_2338> singlePositions = positions.get(0);
/*     */     
/* 594 */     ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */     
/* 596 */     switch (mode) {
/*     */       case 2:
/* 598 */         if (thickness <= 1) {
/* 599 */           GridSurface.calculateBezier(positions, (x, y, z) -> chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block)); break;
/*     */         } 
/* 601 */         positionSet = new PositionSet();
/*     */         
/* 603 */         Objects.requireNonNull(positionSet); GridSurface.calculateBezier(positions, positionSet::add);
/*     */         
/* 605 */         allOffsets = ExpandOffsets.create(BallShape.SPHERE, thickness - 1);
/*     */         
/* 607 */         positionSet.forEach((x, y, z) -> {
/*     */               int offsetIndex = 63; if (positionSet.contains(x - 1, y, z))
/*     */                 offsetIndex--;  if (positionSet.contains(x, y - 1, z))
/*     */                 offsetIndex -= 2;  if (positionSet.contains(x, y, z - 1))
/*     */                 offsetIndex -= 4; 
/*     */               if (positionSet.contains(x + 1, y, z))
/*     */                 offsetIndex -= 8; 
/*     */               if (positionSet.contains(x, y + 1, z))
/*     */                 offsetIndex -= 16; 
/*     */               if (positionSet.contains(x, y, z + 1))
/*     */                 offsetIndex -= 32; 
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block);
/*     */               int[] offsets = allOffsets[offsetIndex];
/*     */               for (int i = 0; i < offsets.length; i += 3)
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x + offsets[i], y + offsets[i + 1], z + offsets[i + 2], block); 
/*     */             });
/*     */         break;
/*     */       case 1:
/* 625 */         if (thickness <= 1) {
/* 626 */           GridSurface.calculateCatmullRom(positions, (x, y, z) -> chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block)); break;
/*     */         } 
/* 628 */         positionSet = new PositionSet();
/*     */         
/* 630 */         Objects.requireNonNull(positionSet); GridSurface.calculateCatmullRom(positions, positionSet::add);
/*     */         
/* 632 */         allOffsets = ExpandOffsets.create(BallShape.SPHERE, thickness - 1);
/*     */         
/* 634 */         positionSet.forEach((x, y, z) -> {
/*     */               int offsetIndex = 63; if (positionSet.contains(x - 1, y, z))
/*     */                 offsetIndex--;  if (positionSet.contains(x, y - 1, z))
/*     */                 offsetIndex -= 2;  if (positionSet.contains(x, y, z - 1))
/*     */                 offsetIndex -= 4; 
/*     */               if (positionSet.contains(x + 1, y, z))
/*     */                 offsetIndex -= 8; 
/*     */               if (positionSet.contains(x, y + 1, z))
/*     */                 offsetIndex -= 16; 
/*     */               if (positionSet.contains(x, y, z + 1))
/*     */                 offsetIndex -= 32; 
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block);
/*     */               int[] offsets = allOffsets[offsetIndex];
/*     */               for (int i = 0; i < offsets.length; i += 3)
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x + offsets[i], y + offsets[i + 1], z + offsets[i + 2], block); 
/*     */             });
/*     */         break;
/*     */       case 0:
/* 652 */         if (thickness <= 1) {
/* 653 */           GridSurface.calculateFlat(positions, (x, y, z) -> chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block)); break;
/*     */         } 
/* 655 */         positionSet = new PositionSet();
/*     */         
/* 657 */         Objects.requireNonNull(positionSet); GridSurface.calculateFlat(positions, positionSet::add);
/*     */         
/* 659 */         allOffsets = ExpandOffsets.create(BallShape.SPHERE, thickness - 1);
/*     */         
/* 661 */         positionSet.forEach((x, y, z) -> {
/*     */               int offsetIndex = 63; if (positionSet.contains(x - 1, y, z))
/*     */                 offsetIndex--;  if (positionSet.contains(x, y - 1, z))
/*     */                 offsetIndex -= 2;  if (positionSet.contains(x, y, z - 1))
/*     */                 offsetIndex -= 4; 
/*     */               if (positionSet.contains(x + 1, y, z))
/*     */                 offsetIndex -= 8; 
/*     */               if (positionSet.contains(x, y + 1, z))
/*     */                 offsetIndex -= 16; 
/*     */               if (positionSet.contains(x, y, z + 1))
/*     */                 offsetIndex -= 32; 
/*     */               chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block);
/*     */               int[] offsets = allOffsets[offsetIndex];
/*     */               for (int i = 0; i < offsets.length; i += 3)
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x + offsets[i], y + offsets[i + 1], z + offsets[i + 2], block); 
/*     */             });
/*     */         break;
/*     */       case 3:
/* 679 */         if (singlePositions.isEmpty()) {
/* 680 */           return null;
/*     */         }
/*     */         try {
/* 683 */           double[] arrayOfDouble = new double[singlePositions.size() * 3];
/* 684 */           for (int k = 0; k < singlePositions.size(); k++) {
/* 685 */             class_2338 pos = singlePositions.get(k);
/* 686 */             arrayOfDouble[k * 3] = pos.method_10263();
/* 687 */             arrayOfDouble[k * 3 + 1] = pos.method_10264();
/* 688 */             arrayOfDouble[k * 3 + 2] = pos.method_10260();
/*     */           } 
/*     */           
/* 691 */           HullRasterization.quickHullBlockRegion(chunkedBlockRegion, block, arrayOfDouble);
/* 692 */         } catch (Exception e) {
/* 693 */           e.printStackTrace();
/*     */         } 
/*     */         break;
/*     */       case 4:
/* 697 */         if (singlePositions.isEmpty()) {
/* 698 */           return null;
/*     */         }
/* 700 */         points = new class_2338[singlePositions.size()];
/* 701 */         for (j = 0; j < singlePositions.size(); j++) {
/* 702 */           points[j] = singlePositions.get(j);
/*     */         }
/* 704 */         SmartSurfaceRasterization.smartSurface(chunkedBlockRegion, block, points, visualizeMesh);
/*     */         break;
/*     */       case 5:
/* 707 */         if (singlePositions.isEmpty()) {
/* 708 */           return null;
/*     */         }
/* 710 */         for (i = 0; i < singlePositions.size() - 2; i++) {
/* 711 */           Rasterization3D.triangle(singlePositions.get(i), singlePositions
/* 712 */               .get(i + 1), singlePositions.get(i + 2), (x, y, z) -> chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block));
/*     */         }
/*     */         break;
/*     */       
/*     */       case 6:
/* 717 */         if (singlePositions.isEmpty()) {
/* 718 */           return null;
/*     */         }
/* 720 */         start = singlePositions.get(0);
/* 721 */         for (j = 1; j < singlePositions.size() - 1; j++) {
/* 722 */           Rasterization3D.triangle(start, singlePositions
/* 723 */               .get(j), singlePositions.get(j + 1), (x, y, z) -> chunkedBlockRegion.addBlockWithoutDirty(x, y, z, block));
/*     */         }
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 729 */     chunkedBlockRegion.dirtyAll();
/* 730 */     chunkedBlockRegion.uniqueBlockState = block;
/* 731 */     return chunkedBlockRegion; }
/*     */    public void displayImguiOptions() {
/*     */     int removeRow;
/*     */     boolean canRemove;
/*     */     int i;
/* 736 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.modelling"));
/*     */     
/* 738 */     boolean changed = ImGuiHelper.combo(AxiomI18n.get("axiom.tool.shape"), this.mode, new String[] {
/* 739 */           AxiomI18n.get("axiom.tool.shape.flat_surface"), 
/* 740 */           AxiomI18n.get("axiom.tool.shape.catmull_rom_surface"), 
/* 741 */           AxiomI18n.get("axiom.tool.shape.bezier_surface"), 
/* 742 */           AxiomI18n.get("axiom.tool.shape.convex_hull"), 
/* 743 */           AxiomI18n.get("axiom.tool.shape.smart_surface"), 
/* 744 */           AxiomI18n.get("axiom.tool.shape.triangle_strip"), 
/* 745 */           AxiomI18n.get("axiom.tool.shape.triangle_fan")
/*     */         });
/*     */     
/* 748 */     switch (this.mode[0]) {
/*     */       case 4:
/* 750 */         ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.smart_surface"));
/* 751 */         if (ImGui.checkbox(AxiomI18n.get("axiom.tool.shape.smart_surface.visualize_mesh"), this.visualizeMesh))
/* 752 */         { this.visualizeMesh = !this.visualizeMesh;
/* 753 */           changed = true; }  break;
/*     */       case 0:
/*     */       case 1:
/*     */       case 2:
/* 757 */         changed |= ImGui.sliderInt("Thickness", this.thickness, 1, 16);
/*     */         
/* 759 */         ImGuiHelper.separatorWithText("Rows");
/*     */         
/* 761 */         removeRow = -1;
/* 762 */         canRemove = (this.gridGizmos.size() > 1);
/* 763 */         for (i = 0; i < this.gridGizmos.size(); i++) {
/* 764 */           boolean selected = (this.gridGizmos.get(i) == this.gizmoList);
/*     */           
/* 766 */           ImGui.pushID(i);
/*     */           
/* 768 */           if (selected) {
/* 769 */             ImGui.beginDisabled();
/*     */           }
/* 771 */           if (ImGui.smallButton("Row #" + i + 1)) {
/* 772 */             this.gizmoList = this.gridGizmos.get(i);
/*     */           }
/* 774 */           if (selected) {
/* 775 */             ImGui.endDisabled();
/*     */           }
/*     */           
/* 778 */           if (canRemove) {
/* 779 */             ImGui.sameLine();
/* 780 */             if (ImGui.smallButton("X")) {
/* 781 */               removeRow = i;
/*     */             }
/*     */           } 
/*     */           
/* 785 */           ImGui.popID();
/*     */         } 
/* 787 */         if (canRemove && removeRow >= 0) {
/* 788 */           GizmoList removed = this.gridGizmos.remove(removeRow);
/* 789 */           if (removed == this.gizmoList) {
/* 790 */             this.gizmoList = this.gridGizmos.get(this.gridGizmos.size() - 1);
/*     */           }
/* 792 */           this.recalculate = true;
/*     */         } 
/*     */         
/* 795 */         if (ImGui.smallButton("Add Row")) {
/* 796 */           this.gizmoList = new GizmoList();
/* 797 */           this.gridGizmos.add(this.gizmoList);
/*     */         } 
/*     */         break;
/*     */     } 
/*     */     
/* 802 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.placement_options"));
/* 803 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.shape.offset_when_placing"), this.offsetWhenPlacing)) {
/* 804 */       this.offsetWhenPlacing = !this.offsetWhenPlacing;
/* 805 */       changed = true;
/*     */     } 
/*     */     
/* 808 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.paste_options"));
/* 809 */     if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.clipboard.placement_options.keep_existing"), this.keepExisting)) {
/* 810 */       this.keepExisting = !this.keepExisting;
/* 811 */       changed = true;
/*     */     } 
/* 813 */     ImGui.sameLine();
/* 814 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.extend_to_ground"), this.extendToGround)) {
/* 815 */       this.extendToGround = !this.extendToGround;
/* 816 */       changed = true;
/*     */     } 
/*     */     
/* 819 */     if (this.gizmoList.hasActiveGizmo()) {
/* 820 */       ImGui.separator();
/* 821 */       ImGui.text(AxiomI18n.get("axiom.tool.shape.extrude_tip", new Object[] { Keybinds.EXTRUDE_POINT.longKeyIdentifier() }));
/*     */     } 
/*     */     
/* 824 */     if (ImGui.button("Paste Copy")) {
/* 825 */       pasteShape();
/*     */     }
/*     */     
/* 828 */     if (changed) {
/* 829 */       this.recalculate = true;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEsc() {
/* 835 */     if (this.gizmoList.hasActiveGizmo())
/* 836 */       return "Deselect Point"; 
/* 837 */     if (!this.gizmoList.isEmpty()) {
/* 838 */       return AxiomI18n.get("axiom.widget.cancel");
/*     */     }
/* 840 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String listenForEnter() {
/* 845 */     if (!this.chunkedBlockRegion.isEmpty()) {
/* 846 */       return AxiomI18n.get("axiom.widget.confirm");
/*     */     }
/* 848 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 853 */     return AxiomI18n.get("axiom.tool.modelling");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {}
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 862 */     this.recalculate = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 867 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 872 */     return "modelling";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 877 */     return EnumSet.of(AxiomPermission.TOOL_MODELLING, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\modelling\ModellingTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */