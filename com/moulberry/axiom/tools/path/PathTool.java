/*      */ package com.moulberry.axiom.tools.path;
/*      */ import com.moulberry.axiom.RayCaster;
/*      */ import com.moulberry.axiom.UserAction;
/*      */ import com.moulberry.axiom.VersionUtilsNbt;
/*      */ import com.moulberry.axiom.block_maps.HDVoxelMap;
/*      */ import com.moulberry.axiom.clipboard.Clipboard;
/*      */ import com.moulberry.axiom.clipboard.Selection;
/*      */ import com.moulberry.axiom.collections.Position2FloatMap;
/*      */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*      */ import com.moulberry.axiom.collections.PositionSet;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*      */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*      */ import com.moulberry.axiom.custom_blocks.ServerCustomBlocks;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.editor.EditorWindowType;
/*      */ import com.moulberry.axiom.editor.ImGuiHelper;
/*      */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*      */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*      */ import com.moulberry.axiom.editor.widgets.SelectBlockWidget;
/*      */ import com.moulberry.axiom.gizmo.ExtrudedGizmo;
/*      */ import com.moulberry.axiom.gizmo.Gizmo;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.mask.MaskContext;
/*      */ import com.moulberry.axiom.mask.MaskElement;
/*      */ import com.moulberry.axiom.mask.MaskManager;
/*      */ import com.moulberry.axiom.noise.WhiteNoise;
/*      */ import com.moulberry.axiom.rasterization.Rasterization3D;
/*      */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*      */ import com.moulberry.axiom.render.Shapes;
/*      */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*      */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import com.moulberry.axiom.utils.BezierOperator;
/*      */ import com.moulberry.axiom.utils.NbtHelper;
/*      */ import com.moulberry.axiom.utils.RegionHelper;
/*      */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*      */ import com.moulberry.axiom.world_modification.undo.AdditionalUndoOperation;
/*      */ import com.moulberry.axiom.world_modification.undo.CreatePathAdditionalUndoOperation;
/*      */ import imgui.ImGui;
/*      */ import it.unimi.dsi.fastutil.floats.FloatArrayList;
/*      */ import it.unimi.dsi.fastutil.floats.FloatOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*      */ import java.text.NumberFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.EnumSet;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.Set;
/*      */ import net.minecraft.class_1937;
/*      */ import net.minecraft.class_2246;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2382;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2482;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2499;
/*      */ import net.minecraft.class_2510;
/*      */ import net.minecraft.class_2520;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_2760;
/*      */ import net.minecraft.class_2769;
/*      */ import net.minecraft.class_2771;
/*      */ import net.minecraft.class_287;
/*      */ import net.minecraft.class_290;
/*      */ import net.minecraft.class_293;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_638;
/*      */ import net.minecraft.class_746;
/*      */ import net.minecraft.class_9801;
/*      */ import org.joml.Matrix4f;
/*      */ import org.joml.Vector3d;
/*      */ import org.joml.Vector3f;
/*      */ import org.joml.Vector3fc;
/*      */ import org.joml.Vector4f;
/*      */ 
/*      */ public class PathTool implements Tool {
/*   82 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*   83 */   private final List<Gizmo> gizmos = new ArrayList<>();
/*      */   
/*   85 */   private final SelectBlockWidget selectBlockWidget = new SelectBlockWidget(false);
/*      */   private boolean cutout = false;
/*      */   private boolean recalculate = false;
/*   88 */   private class_2680 lastActiveBlock = null;
/*      */   private boolean maskWindowOpen = false;
/*   90 */   private ExtrudedGizmo extrudedGizmo = null;
/*      */ 
/*      */   
/*   93 */   private final int[] curveType = new int[] { 1 };
/*      */   private boolean looped = false;
/*      */   private boolean useStairsAndSlabs = false;
/*   96 */   private final int[] shape = new int[] { 0 };
/*   97 */   private final int[] radius = new int[] { 0 };
/*   98 */   private final int[] endRadius = new int[] { 0 };
/*   99 */   private final int[] depth = new int[] { 0 };
/*      */   
/*  101 */   private final List<PointConfig> pointConfigs = new ArrayList<>();
/*  102 */   private int activePoint = -1;
/*  103 */   private int justDeselectedPoint = -1;
/*      */   
/*      */   private boolean inverted = false;
/*      */   
/*  107 */   private final int[] slack = new int[] { 20 };
/*      */   
/*      */   private boolean keepExisting = false;
/*      */   
/*      */   private boolean extendToGround = false;
/*  112 */   private final PresetWidget presetWidget = new PresetWidget(this, "path");
/*      */   
/*      */   private static final int CURVE_TYPE_BRESENHAM = 0;
/*      */   
/*      */   private static final int CURVE_TYPE_DDA = 1;
/*      */   private static final int CURVE_TYPE_CATENARY = 2;
/*      */   private static final int CURVE_TYPE_CATMULLROM = 3;
/*      */   private static final int CURVE_TYPE_BEZIER = 4;
/*      */   
/*      */   public void reset() {
/*  122 */     this.gizmos.clear();
/*  123 */     this.pointConfigs.clear();
/*  124 */     this.chunkedBlockRegion.clear();
/*  125 */     this.activePoint = -1;
/*  126 */     this.recalculate = true;
/*      */     
/*  128 */     if (this.cutout) {
/*  129 */       ChunkRenderOverrider.INSTANCE.release("Path Tool");
/*  130 */       this.cutout = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void restore(List<class_2338> positions, List<PointConfig> pointConfigs, int curveType, boolean looped, boolean useStairsAndSlabs, int shape, int radius, int endRadius, int depth, boolean inverted, int slack, boolean keepExisting, boolean extendToGround) {
/*  137 */     reset();
/*      */     
/*  139 */     for (class_2338 position : positions) {
/*  140 */       this.gizmos.add(new Gizmo(position));
/*      */     }
/*  142 */     for (PointConfig pointConfig : pointConfigs) {
/*  143 */       this.pointConfigs.add(new PointConfig(pointConfig));
/*      */     }
/*      */     
/*  146 */     this.curveType[0] = curveType;
/*  147 */     this.looped = looped;
/*  148 */     this.useStairsAndSlabs = useStairsAndSlabs;
/*  149 */     this.shape[0] = shape;
/*  150 */     this.radius[0] = radius;
/*  151 */     this.endRadius[0] = endRadius;
/*  152 */     this.depth[0] = depth;
/*  153 */     this.inverted = inverted;
/*  154 */     this.slack[0] = slack;
/*  155 */     this.keepExisting = keepExisting;
/*  156 */     this.extendToGround = extendToGround;
/*      */   }
/*      */   
/*      */   public void markDirty() {
/*  160 */     this.recalculate = true;
/*      */   } public UserAction.ActionResult callAction(UserAction action, Object object) {
/*      */     RayCaster.RaycastResult result;
/*      */     Gizmo disableExcept;
/*      */     int i;
/*  165 */     switch (action) {
/*      */       case EXTRUDE:
/*  167 */         for (Gizmo gizmo : this.gizmos) {
/*  168 */           if (gizmo.enableAxes) {
/*  169 */             this.extrudedGizmo = new ExtrudedGizmo((class_310.method_1551()).field_1724, gizmo);
/*  170 */             gizmo.enableAxes = false;
/*      */           } 
/*      */         } 
/*  173 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case ENTER:
/*  176 */         if (this.extrudedGizmo != null) {
/*  177 */           finishExtrudeGizmo();
/*  178 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         
/*  181 */         if (this.gizmos.isEmpty()) {
/*  182 */           return UserAction.ActionResult.NOT_HANDLED;
/*      */         }
/*      */         
/*  185 */         pastePath();
/*      */ 
/*      */         
/*  188 */         this.gizmos.clear();
/*  189 */         this.chunkedBlockRegion.clear();
/*  190 */         this.activePoint = -1;
/*  191 */         this.recalculate = true;
/*      */         
/*  193 */         if (this.cutout) {
/*  194 */           ChunkRenderOverrider.INSTANCE.release("Path Tool");
/*  195 */           this.cutout = false;
/*      */         } 
/*      */         
/*  198 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case RIGHT_MOUSE:
/*  201 */         if (this.extrudedGizmo != null) {
/*  202 */           finishExtrudeGizmo();
/*  203 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         
/*  206 */         result = Tool.raycastBlock(false, true, true);
/*  207 */         if (result != null) {
/*  208 */           if (this.gizmos.size() >= getPointLimit()) return UserAction.ActionResult.USED_STOP;
/*      */           
/*  210 */           this.recalculate = true;
/*  211 */           for (Gizmo gizmo : this.gizmos) {
/*  212 */             gizmo.enableAxes = false;
/*      */           }
/*      */           
/*  215 */           int activePoint = this.activePoint;
/*  216 */           if (activePoint < 0) activePoint = this.justDeselectedPoint;
/*      */           
/*  218 */           if (activePoint >= 0 && activePoint < this.gizmos.size() - 1) {
/*  219 */             this.gizmos.add(activePoint + 1, new Gizmo(result.getBlockPos()));
/*  220 */             if (this.pointConfigs.size() < this.gizmos.size()) {
/*  221 */               this.pointConfigs.add(activePoint + 1, new PointConfig(false, false, (CustomBlockState)class_2246.field_10340
/*  222 */                     .method_9564(), this.radius[0]));
/*      */             }
/*  224 */             this.activePoint = activePoint + 1;
/*      */           } else {
/*  226 */             this.gizmos.add(new Gizmo(result.getBlockPos()));
/*  227 */             while (this.pointConfigs.size() < this.gizmos.size()) {
/*  228 */               this.pointConfigs.add(new PointConfig(false, false, (CustomBlockState)class_2246.field_10340
/*  229 */                     .method_9564(), this.radius[0]));
/*      */             }
/*  231 */             this.activePoint = this.gizmos.size() - 1;
/*      */           } 
/*      */         } 
/*  234 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case LEFT_MOUSE:
/*  237 */         if (this.extrudedGizmo != null) {
/*  238 */           finishExtrudeGizmo();
/*  239 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */ 
/*      */         
/*  243 */         for (Gizmo gizmo : this.gizmos) {
/*  244 */           if (gizmo.enableAxes && gizmo.leftClick()) {
/*  245 */             return UserAction.ActionResult.USED_STOP;
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/*  250 */         disableExcept = null;
/*  251 */         for (i = 0; i < this.gizmos.size(); i++) {
/*  252 */           Gizmo gizmo = this.gizmos.get(i);
/*  253 */           if (!gizmo.enableAxes && gizmo.leftClick()) {
/*  254 */             this.activePoint = i;
/*  255 */             disableExcept = gizmo;
/*      */             break;
/*      */           } 
/*      */         } 
/*  259 */         if (disableExcept != null) {
/*  260 */           for (Gizmo gizmo : this.gizmos) {
/*  261 */             if (gizmo != disableExcept) gizmo.enableAxes = false; 
/*      */           } 
/*  263 */           return UserAction.ActionResult.USED_STOP;
/*  264 */         }  if (!EditorUI.isCtrlOrCmdDown()) {
/*  265 */           if (this.activePoint >= 0) this.justDeselectedPoint = this.activePoint;
/*      */ 
/*      */           
/*  268 */           for (Gizmo gizmo : this.gizmos) gizmo.enableAxes = false; 
/*  269 */           this.activePoint = -1;
/*      */         } 
/*  271 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */       
/*      */       case ESCAPE:
/*  274 */         if (this.extrudedGizmo != null) {
/*  275 */           this.extrudedGizmo = null;
/*  276 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         
/*  279 */         if (this.activePoint >= 0 && this.activePoint < this.gizmos.size()) {
/*  280 */           for (Gizmo gizmo : this.gizmos) gizmo.enableAxes = false; 
/*  281 */           this.activePoint = -1;
/*  282 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         break;
/*      */       case DELETE:
/*  286 */         if (this.activePoint >= 0 && this.activePoint < this.gizmos.size()) {
/*  287 */           this.gizmos.remove(this.activePoint);
/*  288 */           this.pointConfigs.remove(this.activePoint);
/*  289 */           this.activePoint = -1;
/*  290 */           this.recalculate = true;
/*  291 */           return UserAction.ActionResult.USED_STOP;
/*  292 */         }  if (!this.gizmos.isEmpty()) {
/*  293 */           reset();
/*  294 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         break;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  320 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */   
/*      */   private void pastePath() {
/*  324 */     recalculate();
/*      */     
/*  326 */     if (this.chunkedBlockRegion.isEmpty()) {
/*      */       return;
/*      */     }
/*      */     
/*  330 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/*  331 */     if (this.extendToGround && class_638 != null) {
/*  332 */       class_2680 full; Position2ObjectMap<class_2680> newBlocks = new Position2ObjectMap(k -> new class_2680[4096]);
/*      */       
/*  334 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*      */ 
/*      */       
/*  337 */       if (this.useStairsAndSlabs) {
/*  338 */         class_2680 activeBlock = Tool.getActiveBlock();
/*  339 */         HDVoxelMap.HDVoxelBaseBlocks blocks = HDVoxelMap.getAssociatedBlocks(activeBlock.method_26204());
/*  340 */         if (blocks == null) {
/*  341 */           full = class_2246.field_10340.method_9564();
/*      */         } else {
/*  343 */           full = blocks.full().method_9564();
/*      */         } 
/*      */       } else {
/*  346 */         full = null;
/*      */       } 
/*      */       
/*  349 */       this.chunkedBlockRegion.forEachEntry((x, y, z, block) -> {
/*      */             int yo = 1;
/*      */ 
/*      */             
/*      */             for (; yo < 256 && this.chunkedBlockRegion.getBlockStateOrAir(x, y - yo, z).method_26215(); newBlocks.put(x, y - yo, z, block), yo++) {
/*      */               if (this.useStairsAndSlabs && yo == 1) {
/*      */                 if (block.method_26204() instanceof class_2510 && block.method_11654((class_2769)class_2510.field_11572) == class_2760.field_12619) {
/*      */                   newBlocks.put(x, y, z, full);
/*      */                 } else if (block.method_26204() instanceof class_2482 && block.method_11654((class_2769)class_2482.field_11501) == class_2771.field_12679) {
/*      */                   newBlocks.put(x, y, z, full);
/*      */                 } 
/*      */ 
/*      */                 
/*      */                 block = full;
/*      */               } 
/*      */               
/*      */               class_2680 below = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - yo, z));
/*      */               
/*      */               if (below.method_26204() == class_2246.field_10243 || !below.method_45474()) {
/*      */                 break;
/*      */               }
/*      */             } 
/*      */           });
/*      */       
/*  373 */       Objects.requireNonNull(this.chunkedBlockRegion); newBlocks.forEachEntry(this.chunkedBlockRegion::addBlock);
/*      */     } 
/*      */     
/*  376 */     int modifiers = this.keepExisting ? HistoryEntry.MODIFIER_KEEP_EXISTING : 0;
/*      */     
/*  378 */     String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/*  379 */     String historyDescription = AxiomI18n.get("axiom.history_description.placed", new Object[] { countString });
/*      */     
/*  381 */     List<class_2338> positions = new ArrayList<>();
/*  382 */     List<PointConfig> pointConfigs = new ArrayList<>();
/*      */     
/*  384 */     for (Gizmo gizmo : this.gizmos) {
/*  385 */       positions.add(gizmo.getTargetPosition());
/*      */     }
/*  387 */     for (PointConfig pointConfig : this.pointConfigs) {
/*  388 */       pointConfigs.add(new PointConfig(pointConfig));
/*      */     }
/*      */     
/*  391 */     CreatePathAdditionalUndoOperation operation = new CreatePathAdditionalUndoOperation(positions, pointConfigs, this.curveType[0], this.looped, this.useStairsAndSlabs, this.shape[0], this.radius[0], this.endRadius[0], this.depth[0], this.inverted, this.slack[0], this.keepExisting, this.extendToGround);
/*      */ 
/*      */ 
/*      */     
/*  395 */     RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, null, historyDescription, modifiers, (AdditionalUndoOperation)operation);
/*      */   }
/*      */   
/*      */   private void finishExtrudeGizmo() {
/*  399 */     class_243 lookDirection = Tool.getLookDirection();
/*      */     
/*  401 */     if (lookDirection != null && this.gizmos.size() < getPointLimit()) {
/*  402 */       this.recalculate = true;
/*  403 */       for (Gizmo gizmo : this.gizmos) {
/*  404 */         gizmo.enableAxes = false;
/*      */       }
/*      */       
/*  407 */       class_2338 pos = this.extrudedGizmo.getBlockPos(lookDirection);
/*  408 */       if (pos != null) {
/*  409 */         if (this.activePoint >= 0 && this.activePoint < this.gizmos.size() - 1) {
/*  410 */           this.gizmos.add(this.activePoint + 1, new Gizmo(pos));
/*  411 */           if (this.pointConfigs.size() < this.gizmos.size()) {
/*  412 */             this.pointConfigs.add(this.activePoint + 1, new PointConfig(false, false, (CustomBlockState)class_2246.field_10340
/*  413 */                   .method_9564(), this.radius[0]));
/*      */           }
/*  415 */           this.activePoint++;
/*      */         } else {
/*  417 */           this.gizmos.add(new Gizmo(pos));
/*  418 */           while (this.pointConfigs.size() < this.gizmos.size()) {
/*  419 */             this.pointConfigs.add(new PointConfig(false, false, (CustomBlockState)class_2246.field_10340
/*  420 */                   .method_9564(), this.radius[0]));
/*      */           }
/*  422 */           this.activePoint = this.gizmos.size() - 1;
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  427 */     this.extrudedGizmo = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/*  432 */     class_243 lookDirection = Tool.getLookDirection();
/*  433 */     boolean isLeftDown = Tool.isMouseDown(0);
/*  434 */     boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/*  435 */     boolean showGizmo = (!EditorUI.isActive() || !isCtrlDown);
/*  436 */     boolean renderGizmos = showGizmo;
/*      */     
/*  438 */     Selection.render(camera, time, matrices, projection, 4);
/*      */ 
/*      */     
/*  441 */     if (lookDirection != null && this.extrudedGizmo != null) {
/*  442 */       this.extrudedGizmo.render(matrices, camera, lookDirection);
/*      */     }
/*      */ 
/*      */     
/*  446 */     int pointLimit = getPointLimit();
/*  447 */     while (this.gizmos.size() > pointLimit) {
/*  448 */       this.gizmos.remove(this.gizmos.size() - 1);
/*  449 */       this.recalculate = true;
/*      */     } 
/*      */     
/*  452 */     this.justDeselectedPoint = -1;
/*      */     
/*  454 */     boolean hasGrabbed = false;
/*      */ 
/*      */     
/*  457 */     for (Gizmo gizmo : this.gizmos) {
/*  458 */       class_2338 before = gizmo.getTargetPosition();
/*      */       
/*  460 */       gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*      */       
/*  462 */       gizmo.setAxisDirections(((camera.method_19326()).field_1352 > gizmo.getTargetPosition().method_10263()), 
/*  463 */           ((camera.method_19326()).field_1351 > gizmo.getTargetPosition().method_10264()), 
/*  464 */           ((camera.method_19326()).field_1350 > gizmo.getTargetPosition().method_10260()));
/*      */       
/*  466 */       if (gizmo.isGrabbed()) {
/*  467 */         renderGizmos = true;
/*  468 */         hasGrabbed = true;
/*      */       } 
/*      */       
/*  471 */       if (!gizmo.getTargetPosition().equals(before)) this.recalculate = true;
/*      */     
/*      */     } 
/*      */     
/*  475 */     if (!hasGrabbed && this.extrudedGizmo == null && this.gizmos.size() < getPointLimit()) {
/*  476 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/*  477 */       Tool.renderRaycastOverlay(result, matrices, camera);
/*      */     } 
/*      */     
/*  480 */     if (Tool.getActiveBlock() != this.lastActiveBlock) {
/*  481 */       this.lastActiveBlock = Tool.getActiveBlock();
/*  482 */       this.recalculate = true;
/*      */     } 
/*      */     
/*  485 */     boolean maskWindowOpen = EditorWindowType.TOOL_MASKS.isOpen();
/*  486 */     if (this.maskWindowOpen != maskWindowOpen) {
/*  487 */       this.maskWindowOpen = maskWindowOpen;
/*  488 */       this.recalculate = true;
/*      */     } 
/*      */     
/*  491 */     if (this.recalculate) {
/*  492 */       recalculate();
/*      */     }
/*      */     
/*  495 */     matrices.method_22903();
/*  496 */     matrices.method_22904(-(camera.method_19326()).field_1352, -(camera.method_19326()).field_1351, -(camera.method_19326()).field_1350);
/*      */     
/*  498 */     class_2338 raycastPos = null;
/*  499 */     if (this.activePoint >= 0 && !hasGrabbed && this.extrudedGizmo == null && this.gizmos.size() < getPointLimit()) {
/*  500 */       RayCaster.RaycastResult raycastResult = Tool.raycastBlock();
/*  501 */       if (raycastResult != null) {
/*  502 */         raycastPos = raycastResult.blockPos();
/*      */       }
/*      */     } 
/*      */     
/*  506 */     drawPoints(matrices, raycastPos);
/*      */     
/*  508 */     matrices.method_22909();
/*      */     
/*  510 */     float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/*  511 */     this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*      */     
/*  513 */     if (renderGizmos) {
/*  514 */       for (Gizmo gizmo : this.gizmos) {
/*  515 */         gizmo.render(matrices, camera, isCtrlDown);
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   private void drawPoints(class_4587 matrices, class_2338 raycastPos) {
/*  521 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*  522 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*  523 */     class_4587.class_4665 pose = matrices.method_23760();
/*      */     
/*  525 */     int count = (this.activePoint < 0 || raycastPos == null) ? (this.gizmos.size() - 1) : this.gizmos.size();
/*      */     
/*  527 */     for (int i = 0; i < count; i++) {
/*      */       class_243 from, to;
/*      */ 
/*      */       
/*  531 */       if (this.activePoint >= 0 && raycastPos != null) {
/*  532 */         if (i == this.activePoint) {
/*  533 */           from = ((Gizmo)this.gizmos.get(i)).getInterpPosition();
/*  534 */           to = class_243.method_24953((class_2382)raycastPos);
/*  535 */         } else if (i == this.activePoint + 1) {
/*  536 */           from = class_243.method_24953((class_2382)raycastPos);
/*  537 */           to = ((Gizmo)this.gizmos.get(i)).getInterpPosition();
/*  538 */         } else if (i > this.activePoint + 1) {
/*  539 */           from = ((Gizmo)this.gizmos.get(i - 1)).getInterpPosition();
/*  540 */           to = ((Gizmo)this.gizmos.get(i)).getInterpPosition();
/*      */         } else {
/*  542 */           from = ((Gizmo)this.gizmos.get(i)).getInterpPosition();
/*  543 */           to = ((Gizmo)this.gizmos.get(i + 1)).getInterpPosition();
/*      */         } 
/*      */       } else {
/*  546 */         from = ((Gizmo)this.gizmos.get(i)).getInterpPosition();
/*  547 */         to = ((Gizmo)this.gizmos.get(i + 1)).getInterpPosition();
/*      */       } 
/*      */       
/*  550 */       Shapes.line(bufferBuilder, pose, from, to);
/*      */     } 
/*      */     
/*  553 */     class_9801 meshData = provider.build();
/*  554 */     AxiomRenderer.setShaderColour(1.0F, 0.1F, 0.1F, 1.0F);
/*  555 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, false);
/*  556 */     AxiomRenderer.setShaderColour(1.0F, 0.1F, 0.1F, 0.35F);
/*  557 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_IGNORE_DEPTH, null, meshData, true);
/*  558 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*      */   }
/*      */   
/*      */   private int getPointLimit() {
/*  562 */     return (this.curveType[0] == 4) ? 50 : 256;
/*      */   } private void recalculate() {
/*      */     MaskElement destinationMask;
/*      */     PathRasterizer pathRasterizer;
/*  566 */     this.recalculate = false;
/*      */     
/*  568 */     this.chunkedBlockRegion.clear();
/*  569 */     if (this.gizmos.isEmpty() || (this.shape[0] == 2 && (Clipboard.INSTANCE.isEmpty() || this.gizmos.size() == 1))) {
/*  570 */       if (this.cutout) {
/*  571 */         ChunkRenderOverrider.INSTANCE.release("Path Tool");
/*  572 */         this.cutout = false;
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/*  577 */     boolean useStairsAndSlabs = (this.useStairsAndSlabs && this.shape[0] != 2);
/*  578 */     int scaleMult = useStairsAndSlabs ? 2 : 1;
/*      */ 
/*      */     
/*  581 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*  582 */     if (useStairsAndSlabs) {
/*  583 */       MaskElement raw = MaskManager.getDestMask();
/*  584 */       if (raw instanceof com.moulberry.axiom.mask.elements.ConstantMaskElement) {
/*  585 */         destinationMask = raw;
/*      */       } else {
/*  587 */         destinationMask = ((context, x, y, z) -> raw.test(context, x / 2, y / 2, z / 2));
/*      */       } 
/*      */     } else {
/*  590 */       destinationMask = MaskManager.getDestMask();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  605 */     ChunkedBlockRegion targetRegion = useStairsAndSlabs ? new ChunkedBlockRegion() { public void addBlockWithoutDirty(int x, int y, int z, class_2680 block) { super.addBlockWithoutDirty(x, y, z, block); super.addBlockWithoutDirty(x, y, z + 1, block); super.addBlockWithoutDirty(x, y + 1, z, block); super.addBlockWithoutDirty(x, y + 1, z + 1, block); super.addBlockWithoutDirty(x + 1, y, z, block); super.addBlockWithoutDirty(x + 1, y, z + 1, block); super.addBlockWithoutDirty(x + 1, y + 1, z, block); super.addBlockWithoutDirty(x + 1, y + 1, z + 1, block); } } : this.chunkedBlockRegion;
/*      */     
/*  607 */     if (this.gizmos.size() == 1) {
/*  608 */       class_2680 blockState; int radius; Gizmo gizmo = this.gizmos.get(0);
/*  609 */       PointConfig pointConfig = this.pointConfigs.get(0);
/*      */       
/*  611 */       class_2338 pos = gizmo.getTargetPosition().method_35830(scaleMult);
/*      */ 
/*      */ 
/*      */       
/*  615 */       if (pointConfig.overrideBlock) {
/*  616 */         blockState = pointConfig.block.getVanillaState();
/*      */       } else {
/*  618 */         blockState = Tool.getActiveBlock();
/*      */       } 
/*  620 */       if (this.curveType[0] == 0) {
/*  621 */         radius = 0;
/*  622 */       } else if (pointConfig.overrideRadius && this.shape[0] != 3) {
/*  623 */         radius = pointConfig.radius[0] * scaleMult;
/*      */       } else {
/*  625 */         radius = this.radius[0] * scaleMult;
/*      */       } 
/*      */       
/*  628 */       if (this.shape[0] != 1) {
/*  629 */         int maxRadiusSq = radius * radius + radius;
/*      */         
/*  631 */         for (int xo = -radius; xo <= radius; xo++) {
/*  632 */           for (int yo = -radius; yo <= radius; yo++) {
/*  633 */             for (int zo = -radius; zo <= radius; zo++) {
/*  634 */               if (xo * xo + yo * yo + zo * zo <= maxRadiusSq && destinationMask
/*  635 */                 .test(maskContext.reset(), pos.method_10263() + xo, pos.method_10264() + yo, pos.method_10260() + zo)) {
/*  636 */                 targetRegion.addBlockWithoutDirty(pos.method_10263() + xo, pos.method_10264() + yo, pos.method_10260() + zo, blockState);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } else {
/*  642 */         int depth = this.depth[0];
/*      */         
/*  644 */         for (int xo = -radius; xo <= radius; xo++) {
/*  645 */           for (int yo = -depth; yo <= 0; yo++) {
/*  646 */             for (int zo = -radius; zo <= radius; zo++) {
/*  647 */               if (destinationMask.test(maskContext.reset(), pos.method_10263() + xo, pos.method_10264() + yo, pos.method_10260() + zo)) {
/*  648 */                 targetRegion.addBlockWithoutDirty(pos.method_10263() + xo, pos.method_10264() + yo, pos.method_10260() + zo, blockState);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  655 */       if (useStairsAndSlabs) {
/*  656 */         if (this.cutout) {
/*  657 */           ChunkRenderOverrider.INSTANCE.release("Path Tool");
/*  658 */           this.cutout = false;
/*      */         } 
/*  660 */         HDVoxelMap.downsizePathTool(targetRegion, this.chunkedBlockRegion);
/*  661 */         this.chunkedBlockRegion.dirtyAll();
/*      */         return;
/*      */       } 
/*  664 */       this.chunkedBlockRegion.dirtyAll();
/*      */ 
/*      */ 
/*      */       
/*  668 */       if (blockState.method_26215() || blockState.method_26204() instanceof net.minecraft.class_2404) {
/*  669 */         if (!this.cutout) {
/*  670 */           ChunkRenderOverrider.INSTANCE.acquire("Path Tool");
/*  671 */           this.cutout = true;
/*      */         } 
/*      */         
/*  674 */         PositionSet positionSet = new PositionSet();
/*      */         
/*  676 */         this.chunkedBlockRegion.forEachEntry((x, y, z, b) -> positionSet.add(x, y, z));
/*      */ 
/*      */ 
/*      */         
/*  680 */         ChunkRenderOverrider.INSTANCE.cutoutBoolean(positionSet, class_2338.field_10980);
/*  681 */       } else if (this.cutout) {
/*  682 */         ChunkRenderOverrider.INSTANCE.release("Path Tool");
/*  683 */         this.cutout = false;
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  689 */     boolean loop = (this.gizmos.size() >= 3 && this.looped);
/*  690 */     boolean forceDDA = (this.gizmos.size() < 3 && (this.curveType[0] == 3 || this.curveType[0] == 4));
/*      */     
/*  692 */     if (this.curveType[0] == 0) {
/*      */       
/*  694 */       class_2338 last = loop ? ((Gizmo)this.gizmos.get(this.gizmos.size() - 1)).getTargetPosition().method_35830(scaleMult) : null;
/*  695 */       class_2680 blockState = Tool.getActiveBlock();
/*  696 */       for (Gizmo gizmo : this.gizmos) {
/*  697 */         class_2338 pos = gizmo.getTargetPosition().method_35830(scaleMult);
/*  698 */         if (last != null) {
/*  699 */           Rasterization3D.bresenham((class_2382)last, (class_2382)pos, (x, y, z) -> {
/*      */                 if (destinationMask.test(maskContext.reset(), x, y, z)) {
/*      */                   targetRegion.addBlockWithoutDirty(x, y, z, blockState);
/*      */                 }
/*      */               });
/*      */         }
/*  705 */         last = pos;
/*      */       } 
/*      */       
/*  708 */       if (useStairsAndSlabs) {
/*  709 */         if (this.cutout) {
/*  710 */           ChunkRenderOverrider.INSTANCE.release("Path Tool");
/*  711 */           this.cutout = false;
/*      */         } 
/*  713 */         HDVoxelMap.downsizePathTool(targetRegion, this.chunkedBlockRegion);
/*  714 */         this.chunkedBlockRegion.dirtyAll();
/*      */         return;
/*      */       } 
/*  717 */       this.chunkedBlockRegion.dirtyAll();
/*      */ 
/*      */ 
/*      */       
/*  721 */       if (blockState.method_26215() || blockState.method_26204() instanceof net.minecraft.class_2404) {
/*  722 */         if (!this.cutout) {
/*  723 */           ChunkRenderOverrider.INSTANCE.acquire("Path Tool");
/*  724 */           this.cutout = true;
/*      */         } 
/*      */         
/*  727 */         PositionSet positionSet = new PositionSet();
/*      */         
/*  729 */         this.chunkedBlockRegion.forEachEntry((x, y, z, b) -> positionSet.add(x, y, z));
/*      */ 
/*      */ 
/*      */         
/*  733 */         ChunkRenderOverrider.INSTANCE.cutoutBoolean(positionSet, class_2338.field_10980);
/*  734 */       } else if (this.cutout) {
/*  735 */         ChunkRenderOverrider.INSTANCE.release("Path Tool");
/*  736 */         this.cutout = false;
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  742 */     Set<class_2680> blockSet = new HashSet<>();
/*  743 */     List<class_2680> blocks = new ArrayList<>();
/*  744 */     FloatOpenHashSet floatOpenHashSet = new FloatOpenHashSet();
/*  745 */     FloatArrayList floatArrayList1 = new FloatArrayList();
/*  746 */     List<class_2338> positions = new ArrayList<>();
/*  747 */     List<FloatUnaryOperator> easings = new ArrayList<>();
/*  748 */     FloatArrayList floatArrayList2 = new FloatArrayList();
/*  749 */     FloatArrayList floatArrayList3 = new FloatArrayList();
/*  750 */     for (int i = 0; i < this.gizmos.size(); i++) {
/*  751 */       Gizmo gizmo = this.gizmos.get(i);
/*  752 */       PointConfig pointConfig = this.pointConfigs.get(i);
/*      */       
/*  754 */       class_2338 targetPos = gizmo.getTargetPosition().method_35830(scaleMult);
/*  755 */       positions.add(targetPos);
/*      */       
/*  757 */       if (pointConfig.overrideBlock) {
/*  758 */         blockSet.add(pointConfig.block.getVanillaState());
/*  759 */         blocks.add(pointConfig.block.getVanillaState());
/*      */       } else {
/*  761 */         blockSet.add(Tool.getActiveBlock());
/*  762 */         blocks.add(Tool.getActiveBlock());
/*      */       } 
/*  764 */       if (pointConfig.overrideRadius) {
/*  765 */         floatOpenHashSet.add((pointConfig.radius[0] * scaleMult));
/*  766 */         floatArrayList1.add((pointConfig.radius[0] * scaleMult));
/*      */       } else {
/*  768 */         floatOpenHashSet.add((this.radius[0] * scaleMult));
/*  769 */         floatArrayList1.add((this.radius[0] * scaleMult));
/*      */       } 
/*  771 */       switch (pointConfig.easing[0]) { default: 
/*      */         case 1:
/*  773 */           switch (pointConfig.easingType[0]) { default: 
/*      */             case 1: 
/*      */             case 2:
/*      */               break; } 
/*      */         case 2:
/*  778 */           switch (pointConfig.easingType[0]) { default: 
/*      */             case 1: 
/*      */             case 2:
/*      */               break; } 
/*      */         case 3:
/*  783 */           switch (pointConfig.easingType[0]) { default: 
/*      */             case 1: 
/*      */             case 2:
/*      */               break; } 
/*      */         case 4:
/*  788 */           switch (pointConfig.easingType[0]) { default: 
/*      */             case 1: 
/*      */             case 2:
/*  791 */               break; }  break; }  FloatUnaryOperator easing = Easings.EASE_IN_OUT_QUARTIC;
/*      */ 
/*      */       
/*  794 */       easings.add(easing);
/*      */       
/*  796 */       float angleLeft = Float.NaN;
/*  797 */       float angleRight = Float.NaN;
/*  798 */       if (i < this.gizmos.size() - 1 || loop) {
/*  799 */         int j = (i < this.gizmos.size() - 1) ? (i + 1) : 0;
/*  800 */         class_2338 to = ((Gizmo)this.gizmos.get(j)).getTargetPosition().method_35830(scaleMult);
/*  801 */         angleLeft = (float)Math.atan2((to.method_10263() - targetPos.method_10263()), (to.method_10260() - targetPos.method_10260()));
/*  802 */         floatArrayList3.add(angleLeft);
/*      */       } 
/*  804 */       if (i > 0 || loop) {
/*  805 */         int j = (i > 0) ? (i - 1) : (this.gizmos.size() - 1);
/*  806 */         class_2338 from = ((Gizmo)this.gizmos.get(j)).getTargetPosition().method_35830(scaleMult);
/*  807 */         angleRight = (float)Math.atan2((targetPos.method_10263() - from.method_10263()), (targetPos.method_10260() - from.method_10260()));
/*      */       } 
/*  809 */       if (Float.isNaN(angleLeft) && Float.isNaN(angleRight)) {
/*  810 */         floatArrayList2.add(0.0F);
/*  811 */       } else if (Float.isNaN(angleLeft)) {
/*  812 */         floatArrayList2.add(angleRight);
/*  813 */       } else if (Float.isNaN(angleRight)) {
/*  814 */         floatArrayList2.add(angleLeft);
/*      */       } else {
/*  816 */         float delta = angleLeft - angleRight;
/*  817 */         delta = (float)(delta % 6.283185307179586D);
/*  818 */         if (delta < -3.141592653589793D) {
/*  819 */           delta = (float)(delta + 6.283185307179586D);
/*      */         }
/*  821 */         if (delta > Math.PI) {
/*  822 */           delta = (float)(delta - 6.283185307179586D);
/*      */         }
/*  824 */         floatArrayList2.add(angleRight + delta / 2.0F);
/*      */       } 
/*      */     } 
/*  827 */     if (useStairsAndSlabs) {
/*  828 */       blockSet.clear();
/*  829 */       blocks.clear();
/*  830 */       blockSet.add(class_2246.field_10340.method_9564());
/*  831 */       blocks.add(class_2246.field_10340.method_9564());
/*      */     } 
/*      */     
/*  834 */     if (loop) {
/*  835 */       positions.add(positions.get(0));
/*  836 */       blocks.add(blocks.get(0));
/*  837 */       floatArrayList1.add(floatArrayList1.getFloat(0));
/*  838 */       easings.add(easings.get(0));
/*  839 */       floatArrayList2.add(floatArrayList2.getFloat(0));
/*      */     } 
/*      */     
/*  842 */     boolean constantBlockType = (blockSet.size() == 1);
/*  843 */     boolean constantRadius = (floatOpenHashSet.size() == 1);
/*  844 */     boolean zeroRadius = (constantRadius && floatArrayList1.getFloat(0) <= 0.0F);
/*      */     
/*  846 */     FloatUnaryOperator[] easingsArray = easings.<FloatUnaryOperator>toArray(new FloatUnaryOperator[0]);
/*  847 */     float[] anglesArray = floatArrayList2.toFloatArray();
/*  848 */     float[] lineAnglesArray = floatArrayList3.toFloatArray();
/*      */ 
/*      */     
/*  851 */     if (this.shape[0] == 2) {
/*      */       
/*  853 */       pathRasterizer = new PathRasterizer.Custom(easingsArray, anglesArray, lineAnglesArray, new float[] { 0.0F }, new Position2FloatMap(Float.MAX_VALUE), Clipboard.INSTANCE.getClipboard().blockRegion());
/*  854 */     } else if (this.shape[0] == 3) {
/*      */       
/*  856 */       pathRasterizer = new PathRasterizer.Spike(easingsArray, (this.radius[0] * scaleMult), (this.endRadius[0] * scaleMult), blocks.<class_2680>toArray(new class_2680[0]), new WhiteNoise(1705875030L), new Position2FloatMap(Float.MAX_VALUE));
/*  857 */     } else if (zeroRadius) {
/*  858 */       if (constantBlockType) {
/*  859 */         pathRasterizer = new PathRasterizer.ZeroRadiusConstantBlock(blocks.get(0));
/*      */       } else {
/*  861 */         pathRasterizer = new PathRasterizer.ZeroRadiusDynamicBlock(easingsArray, blocks.<class_2680>toArray(new class_2680[0]), new WhiteNoise(1705875030L));
/*      */       } 
/*  863 */     } else if (constantRadius) {
/*  864 */       if (constantBlockType) {
/*  865 */         if (this.shape[0] != 1) {
/*  866 */           pathRasterizer = new PathRasterizer.ConstantRadiusConstantBlock(floatArrayList1.getFloat(0), blocks.get(0));
/*      */         } else {
/*      */           
/*  869 */           pathRasterizer = new PathRasterizer.FlatConstantRadiusConstantBlock(easingsArray, anglesArray, lineAnglesArray, floatArrayList1.getFloat(0), this.depth[0] * scaleMult, blocks.get(0));
/*      */         }
/*      */       
/*  872 */       } else if (this.shape[0] != 1) {
/*  873 */         pathRasterizer = new PathRasterizer.ConstantRadiusDynamicBlock(easingsArray, floatArrayList1.getFloat(0), blocks.<class_2680>toArray(new class_2680[0]), new WhiteNoise(1705875030L), new Position2FloatMap(Float.MAX_VALUE));
/*      */       }
/*      */       else {
/*      */         
/*  877 */         pathRasterizer = new PathRasterizer.FlatConstantRadiusDynamicBlock(easingsArray, anglesArray, lineAnglesArray, floatArrayList1.getFloat(0), this.depth[0] * scaleMult, blocks.<class_2680>toArray(new class_2680[0]), new WhiteNoise(1705875030L), new Position2FloatMap(Float.MAX_VALUE));
/*      */       }
/*      */     
/*      */     }
/*  881 */     else if (constantBlockType) {
/*  882 */       if (this.shape[0] != 1) {
/*  883 */         pathRasterizer = new PathRasterizer.DynamicRadiusConstantBlock(easingsArray, floatArrayList1.toFloatArray(), blocks.get(0));
/*      */       } else {
/*      */         
/*  886 */         pathRasterizer = new PathRasterizer.FlatDynamicRadiusConstantBlock(easingsArray, anglesArray, lineAnglesArray, floatArrayList1.toFloatArray(), this.depth[0] * scaleMult, blocks.get(0));
/*      */       }
/*      */     
/*  889 */     } else if (this.shape[0] != 1) {
/*  890 */       pathRasterizer = new PathRasterizer.DynamicRadiusDynamicBlock(easingsArray, floatArrayList1.toFloatArray(), blocks.<class_2680>toArray(new class_2680[0]), new WhiteNoise(1705875030L), new Position2FloatMap(Float.MAX_VALUE));
/*      */     }
/*      */     else {
/*      */       
/*  894 */       pathRasterizer = new PathRasterizer.FlatDynamicRadiusDynamicBlock(easingsArray, anglesArray, lineAnglesArray, floatArrayList1.toFloatArray(), this.depth[0] * scaleMult, blocks.<class_2680>toArray(new class_2680[0]), new WhiteNoise(1705875030L), new Position2FloatMap(Float.MAX_VALUE));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  899 */     if (this.curveType[0] == 1 || forceDDA) {
/*      */       
/*  901 */       for (int j = 0; j < positions.size() - 1; j++) {
/*  902 */         class_2338 fromBlock = positions.get(j);
/*  903 */         class_2338 toBlock = positions.get(j + 1);
/*  904 */         Vector3d from = new Vector3d(fromBlock.method_10263() + 0.5D, fromBlock.method_10264() + 0.5D, fromBlock.method_10260() + 0.5D);
/*  905 */         Vector3d to = new Vector3d(toBlock.method_10263() + 0.5D, toBlock.method_10264() + 0.5D, toBlock.method_10260() + 0.5D);
/*  906 */         pathRasterizer.rasterize(targetRegion, destinationMask, maskContext, from, to, j, 0.0F, 1.0F);
/*      */       } 
/*  908 */     } else if (this.curveType[0] == 2) {
/*      */       
/*  910 */       for (int j = 0; j < positions.size() - 1; j++) {
/*  911 */         class_2338 fromBlock = positions.get(j);
/*  912 */         class_2338 toBlock = positions.get(j + 1);
/*      */         
/*  914 */         int fromX = fromBlock.method_10263();
/*  915 */         int fromY = fromBlock.method_10264();
/*  916 */         int fromZ = fromBlock.method_10260();
/*  917 */         int toX = toBlock.method_10263();
/*  918 */         int toY = toBlock.method_10264();
/*  919 */         int toZ = toBlock.method_10260();
/*      */         
/*  921 */         if (fromX == toX && fromZ == toZ) {
/*  922 */           Vector3d from = new Vector3d(fromBlock.method_10263() + 0.5D, fromBlock.method_10264() + 0.5D, fromBlock.method_10260() + 0.5D);
/*  923 */           Vector3d to = new Vector3d(toBlock.method_10263() + 0.5D, toBlock.method_10264() + 0.5D, toBlock.method_10260() + 0.5D);
/*  924 */           pathRasterizer.rasterize(targetRegion, destinationMask, maskContext, from, to, j, 0.0F, 1.0F);
/*      */         }
/*      */         else {
/*      */           
/*  928 */           double dx = (toX - fromX);
/*  929 */           double dy = (toY - fromY);
/*  930 */           double dz = (toZ - fromZ);
/*      */           
/*  932 */           double dh = Math.sqrt(dx * dx + dz * dz);
/*  933 */           double distanceSq = dx * dx + dy * dy + dz * dz;
/*      */           
/*  935 */           double l = Math.sqrt(distanceSq) * (1.0D + this.slack[0] / 100.0D);
/*  936 */           double r = Math.sqrt(l * l - dy * dy) / dh;
/*      */           
/*  938 */           if (r <= 1.0D)
/*  939 */           { Vector3d from = new Vector3d(fromBlock.method_10263() + 0.5D, fromBlock.method_10264() + 0.5D, fromBlock.method_10260() + 0.5D);
/*  940 */             Vector3d to = new Vector3d(toBlock.method_10263() + 0.5D, toBlock.method_10264() + 0.5D, toBlock.method_10260() + 0.5D);
/*  941 */             pathRasterizer.rasterize(targetRegion, destinationMask, maskContext, from, to, j, 0.0F, 1.0F); }
/*      */           
/*      */           else
/*      */           
/*  945 */           { double bigA = findBigA(r);
/*      */             
/*  947 */             double a = dh / 2.0D * bigA;
/*  948 */             double b = dh / 2.0D - a * atanh(dy / l);
/*  949 */             double c = (toY + fromY) / 2.0D - l / 2.0D * Math.tanh(bigA);
/*      */             
/*  951 */             int iterations = Math.max((int)Math.ceil(l / 2.0D), 4) - 1;
/*      */             
/*  953 */             Vector3d last = null;
/*  954 */             double lastAmount = 0.0D;
/*  955 */             for (int k = 0; k <= iterations; k++)
/*  956 */             { double amount = k / iterations;
/*      */               
/*  958 */               float y = (float)(a * Math.cosh((dh * amount - b) / a) + c);
/*      */               
/*  960 */               if (this.inverted) {
/*  961 */                 amount = 1.0D - amount;
/*  962 */                 y = (fromY + toY) - y;
/*      */               } 
/*      */               
/*  965 */               float x = (float)(toX * amount + fromX * (1.0D - amount));
/*  966 */               float z = (float)(toZ * amount + fromZ * (1.0D - amount));
/*      */               
/*  968 */               Vector3d pos = new Vector3d(x + 0.5D, y + 0.5D, z + 0.5D);
/*  969 */               if (last != null) {
/*  970 */                 pathRasterizer.rasterize(targetRegion, destinationMask, maskContext, last, pos, j, (float)lastAmount, (float)(amount - lastAmount));
/*      */               }
/*  972 */               last = pos;
/*  973 */               lastAmount = amount; }  } 
/*      */         } 
/*      */       } 
/*  976 */     } else if (this.curveType[0] == 3) {
/*      */       
/*  978 */       if (loop) positions.remove(positions.size() - 1);
/*      */       
/*  980 */       List<Vector3f> positionsF = new ArrayList<>();
/*  981 */       for (Gizmo gizmo : this.gizmos) {
/*  982 */         class_2338 pos = gizmo.getTargetPosition();
/*  983 */         positionsF.add((new Vector3f(pos.method_10263() + 0.5F, pos.method_10264() + 0.5F, pos.method_10260() + 0.5F)).mul(scaleMult));
/*      */       } 
/*      */       
/*  986 */       int size = positionsF.size();
/*  987 */       int maxI = loop ? size : (size - 1);
/*  988 */       for (int j = 0; j < maxI; j++) {
/*  989 */         int i0 = j - 1;
/*  990 */         int i1 = j + 1;
/*  991 */         int i2 = j + 2;
/*      */         
/*  993 */         if (loop) {
/*  994 */           i0 %= size;
/*  995 */           i1 %= size;
/*  996 */           i2 %= size;
/*  997 */           if (i0 < 0) i0 += size; 
/*      */         } else {
/*  999 */           if (i0 < 0) i0 = 0; 
/* 1000 */           if (i1 >= size) i1 = size - 1; 
/* 1001 */           if (i2 >= size) i2 = size - 1;
/*      */         
/*      */         } 
/* 1004 */         if (j != i1) {
/*      */           
/* 1006 */           float distance = ((Vector3f)positionsF.get(j)).distance((Vector3fc)positionsF.get(i1));
/* 1007 */           int numPoints = Math.max(4, (int)Math.ceil((distance / 2.0F)));
/* 1008 */           List<Vector4f> spline = CatmullRomSpline.createCatmullRomSplineWithPartial(positionsF.get(i0), positionsF.get(j), positionsF
/* 1009 */               .get(i1), positionsF.get(i2), numPoints, 0.0F);
/*      */           
/* 1011 */           for (int k = 0; k < spline.size() - 1; k++)
/* 1012 */           { Vector4f item1 = spline.get(k);
/* 1013 */             Vector4f item2 = spline.get(k + 1);
/* 1014 */             Vector3d pos1 = new Vector3d(item1.x, item1.y, item1.z);
/* 1015 */             Vector3d pos2 = new Vector3d(item2.x, item2.y, item2.z);
/* 1016 */             pathRasterizer.rasterize(targetRegion, destinationMask, maskContext, pos1, pos2, j, item1.w, item2.w - item1.w); } 
/*      */         } 
/*      */       } 
/* 1019 */     } else if (this.curveType[0] == 4) {
/*      */       
/* 1021 */       float totalLength = 0.0F;
/*      */       
/* 1023 */       int count = loop ? (this.gizmos.size() + 1) : this.gizmos.size();
/* 1024 */       BezierOperator[] factors = new BezierOperator[count];
/*      */       
/* 1026 */       class_2338 lastBlockPos = null;
/* 1027 */       for (int j = 0; j < this.gizmos.size(); j++) {
/* 1028 */         class_2338 pos = ((Gizmo)this.gizmos.get(j)).getTargetPosition().method_35830(scaleMult);
/* 1029 */         if (lastBlockPos != null) {
/* 1030 */           totalLength = (float)(totalLength + Math.sqrt(pos.method_10262((class_2382)lastBlockPos)));
/*      */         }
/* 1032 */         factors[j] = new BezierOperator(j, count);
/* 1033 */         lastBlockPos = pos;
/*      */       } 
/* 1035 */       if (loop) {
/* 1036 */         factors[count - 1] = new BezierOperator(count - 1, count);
/*      */       }
/*      */       
/* 1039 */       int iterations = Math.max((int)Math.ceil((totalLength / 2.0F)), 4) - 1;
/*      */       
/* 1041 */       Vector3d last = null;
/* 1042 */       double lastAmount = 0.0D;
/* 1043 */       for (int k = 0; k <= iterations; k++) {
/* 1044 */         double amount = k / iterations;
/*      */         
/* 1046 */         double x = 0.0D;
/* 1047 */         double y = 0.0D;
/* 1048 */         double z = 0.0D;
/*      */         
/* 1050 */         for (int m = 0; m < positions.size(); m++) {
/* 1051 */           class_2338 position = positions.get(m);
/* 1052 */           double factor = factors[m].applyAsDouble(amount);
/*      */           
/* 1054 */           x += factor * position.method_10263();
/* 1055 */           y += factor * position.method_10264();
/* 1056 */           z += factor * position.method_10260();
/*      */         } 
/*      */         
/* 1059 */         Vector3d pos = new Vector3d(x + 0.5D, y + 0.5D, z + 0.5D);
/* 1060 */         if (last != null) {
/* 1061 */           double lastFull = lastAmount * (count - 1);
/* 1062 */           double lastPartial = lastFull % 1.0D;
/* 1063 */           int lastIndex = (int)Math.floor(lastFull);
/* 1064 */           if (lastPartial == 0.0D && lastIndex > 0) {
/* 1065 */             lastPartial = 1.0D;
/* 1066 */             lastIndex--;
/*      */           } 
/*      */           
/* 1069 */           double currFull = amount * (count - 1);
/* 1070 */           double currPartial = currFull % 1.0D;
/* 1071 */           int currIndex = (int)Math.floor(currFull);
/* 1072 */           if (currPartial == 0.0D && currIndex > 0) {
/* 1073 */             currPartial = 1.0D;
/* 1074 */             currIndex--;
/*      */           } 
/*      */           
/* 1077 */           if (lastIndex != currIndex) {
/* 1078 */             double to = 1.0D - lastPartial;
/* 1079 */             float mid = (float)(to / (to + currPartial));
/*      */             
/* 1081 */             double midX = last.x * (1.0F - mid) + pos.x * mid;
/* 1082 */             double midY = last.y * (1.0F - mid) + pos.y * mid;
/* 1083 */             double midZ = last.z * (1.0F - mid) + pos.z * mid;
/*      */             
/* 1085 */             Vector3d midVec = new Vector3d(midX, midY, midZ);
/*      */             
/* 1087 */             pathRasterizer.rasterize(targetRegion, destinationMask, maskContext, last, midVec, lastIndex, (float)lastPartial, (float)to);
/*      */             
/* 1089 */             pathRasterizer.rasterize(targetRegion, destinationMask, maskContext, midVec, pos, currIndex, 0.0F, (float)currPartial);
/*      */           } else {
/*      */             
/* 1092 */             pathRasterizer.rasterize(targetRegion, destinationMask, maskContext, last, pos, currIndex, (float)lastPartial, (float)(currPartial - lastPartial));
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 1097 */         last = pos;
/* 1098 */         lastAmount = amount;
/*      */       } 
/*      */     } 
/*      */     
/* 1102 */     pathRasterizer.finish(targetRegion, destinationMask, maskContext);
/*      */     
/* 1104 */     if (useStairsAndSlabs) {
/* 1105 */       if (this.cutout) {
/* 1106 */         ChunkRenderOverrider.INSTANCE.release("Path Tool");
/* 1107 */         this.cutout = false;
/*      */       } 
/* 1109 */       HDVoxelMap.downsizePathTool(targetRegion, this.chunkedBlockRegion);
/* 1110 */       this.chunkedBlockRegion.dirtyAll();
/*      */       return;
/*      */     } 
/* 1113 */     this.chunkedBlockRegion.dirtyAll();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1118 */     boolean hasInvisible = false;
/* 1119 */     boolean hasVisible = false;
/*      */     
/* 1121 */     for (class_2680 blockState : blockSet) {
/* 1122 */       if (blockState.method_26215() || blockState.method_26204() instanceof net.minecraft.class_2404) {
/* 1123 */         hasInvisible = true; continue;
/*      */       } 
/* 1125 */       hasVisible = true;
/*      */     } 
/*      */ 
/*      */     
/* 1129 */     if (hasInvisible) {
/* 1130 */       if (!this.cutout) {
/* 1131 */         ChunkRenderOverrider.INSTANCE.acquire("Path Tool");
/* 1132 */         this.cutout = true;
/*      */       } 
/*      */       
/* 1135 */       PositionSet positionSet = new PositionSet();
/*      */       
/* 1137 */       if (hasVisible) {
/* 1138 */         this.chunkedBlockRegion.forEachEntry((x, y, z, b) -> {
/*      */               if (b.method_26215() || b.method_26204() instanceof net.minecraft.class_2404) {
/*      */                 positionSet.add(x, y, z);
/*      */               }
/*      */             });
/*      */       } else {
/* 1144 */         this.chunkedBlockRegion.forEachEntry((x, y, z, b) -> positionSet.add(x, y, z));
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1149 */       ChunkRenderOverrider.INSTANCE.cutoutBoolean(positionSet, class_2338.field_10980);
/* 1150 */     } else if (this.cutout) {
/* 1151 */       ChunkRenderOverrider.INSTANCE.release("Path Tool");
/* 1152 */       this.cutout = false;
/*      */     } 
/*      */   }
/*      */   
/*      */   private static double atanh(double v) {
/* 1157 */     return 0.5D * Math.log((1.0D + v) / (1.0D - v));
/*      */   }
/*      */   
/*      */   private static double findBigA(double r) {
/*      */     double bigA;
/* 1162 */     if (r < 3.0D) {
/* 1163 */       bigA = Math.sqrt(6.0D * (r - 1.0D));
/*      */     } else {
/* 1165 */       bigA = Math.log(2.0D * r) + Math.log(Math.log(2.0D * r));
/*      */     } 
/*      */ 
/*      */     
/* 1169 */     for (int i = 0; i < 5; i++) {
/* 1170 */       bigA -= (Math.sinh(bigA) - r * bigA) / (Math.cosh(bigA) - r);
/*      */     }
/*      */     
/* 1173 */     return bigA;
/*      */   }
/*      */ 
/*      */   
/*      */   public void displayImguiOptions() {
/* 1178 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.path.curve_category"));
/*      */     
/* 1180 */     boolean changed = ImGuiHelper.combo(AxiomI18n.get("axiom.tool.path.curve_type"), this.curveType, new String[] {
/* 1181 */           AxiomI18n.get("axiom.tool.path.curve_bresenham"), 
/* 1182 */           AxiomI18n.get("axiom.tool.path.curve_dda"), 
/* 1183 */           AxiomI18n.get("axiom.tool.path.curve_catenary"), 
/* 1184 */           AxiomI18n.get("axiom.tool.path.curve_catmull_rom"), 
/* 1185 */           AxiomI18n.get("axiom.tool.path.curve_bezier")
/*      */         });
/*      */     
/* 1188 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.looped"), this.looped)) {
/* 1189 */       this.looped = !this.looped;
/* 1190 */       changed = true;
/*      */     } 
/*      */     
/* 1193 */     class_2680 activeBlock = Tool.getActiveBlock();
/* 1194 */     if (HDVoxelMap.getAssociatedBlocks(activeBlock.method_26204()) != null && this.shape[0] != 2) {
/* 1195 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.use_stairs_and_slabs"), this.useStairsAndSlabs)) {
/* 1196 */         this.useStairsAndSlabs = !this.useStairsAndSlabs;
/* 1197 */         changed = true;
/*      */       } 
/* 1199 */     } else if (this.useStairsAndSlabs) {
/* 1200 */       this.useStairsAndSlabs = false;
/* 1201 */       changed = true;
/*      */     } 
/*      */     
/* 1204 */     if (this.curveType[0] == 2) {
/* 1205 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.inverted"), this.inverted)) {
/* 1206 */         this.inverted = !this.inverted;
/* 1207 */         changed = true;
/*      */       } 
/* 1209 */       changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.path.slack"), this.slack, 0, 200, "%d%%");
/*      */     } 
/*      */     
/* 1212 */     if (this.curveType[0] != 0) {
/* 1213 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush_shape"));
/* 1214 */       changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.generic.brush_shape"), this.shape, new String[] {
/* 1215 */             AxiomI18n.get("axiom.tool.shape.sphere"), 
/* 1216 */             AxiomI18n.get("axiom.tool.path.flat"), "Custom (Clipboard)", "Spike"
/*      */           });
/*      */ 
/*      */       
/* 1220 */       switch (this.shape[0]) {
/*      */         case 0:
/* 1222 */           changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.path.radius"), this.radius, 0, 32);
/*      */           break;
/*      */         case 1:
/* 1225 */           changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.path.depth"), this.depth, 0, 32);
/* 1226 */           changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.path.radius"), this.radius, 0, 32);
/*      */           break;
/*      */ 
/*      */         
/*      */         case 3:
/* 1231 */           changed |= ImGui.sliderInt("Start Radius", this.radius, 0, 32);
/* 1232 */           changed |= ImGui.sliderInt("End Radius", this.endRadius, 0, 32);
/*      */           break;
/*      */       } 
/*      */ 
/*      */     
/*      */     } 
/* 1238 */     if (this.activePoint >= 0 && this.activePoint < this.pointConfigs.size() && this.activePoint < this.gizmos.size()) {
/* 1239 */       PointConfig pointConfig = this.pointConfigs.get(this.activePoint);
/* 1240 */       Gizmo gizmo = this.gizmos.get(this.activePoint);
/* 1241 */       class_2338 pos = gizmo.getTargetPosition();
/*      */       
/* 1243 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.ruler.point_i", new Object[] { Integer.valueOf(this.activePoint + 1) }));
/*      */       
/* 1245 */       int[] positionInput = { pos.method_10263(), pos.method_10264(), pos.method_10260() };
/* 1246 */       if (ImGuiHelper.inputInt(AxiomI18n.get("axiom.tool.box_select.position"), positionInput)) {
/* 1247 */         gizmo.moveTo(new class_2338(positionInput[0], positionInput[1], positionInput[2]));
/* 1248 */         changed = true;
/*      */       } 
/*      */       
/* 1251 */       if (this.curveType[0] != 0) {
/* 1252 */         if (this.activePoint < this.gizmos.size() - 1 || (this.gizmos.size() >= 3 && this.looped)) {
/* 1253 */           changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.path.easing"), pointConfig.easing, new String[] {
/* 1254 */                 AxiomI18n.get("axiom.tool.path.easing_linear"), 
/* 1255 */                 AxiomI18n.get("axiom.tool.path.easing_slight"), 
/* 1256 */                 AxiomI18n.get("axiom.tool.path.easing_quadratic"), 
/* 1257 */                 AxiomI18n.get("axiom.tool.path.easing_cubic"), 
/* 1258 */                 AxiomI18n.get("axiom.tool.path.easing_quartic")
/*      */               });
/* 1260 */           if (pointConfig.easing[0] != 0) {
/* 1261 */             changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.path.easing_type"), pointConfig.easingType, new String[] {
/* 1262 */                   AxiomI18n.get("axiom.tool.path.easing_type_easein"), 
/* 1263 */                   AxiomI18n.get("axiom.tool.path.easing_type_easeout"), 
/* 1264 */                   AxiomI18n.get("axiom.tool.path.easing_type_easeinout")
/*      */                 });
/*      */           }
/*      */         } 
/*      */         
/* 1269 */         if (this.shape[0] != 2) {
/* 1270 */           if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.override_block"), pointConfig.overrideBlock)) {
/* 1271 */             pointConfig.overrideBlock = !pointConfig.overrideBlock;
/* 1272 */             changed = true;
/*      */           } 
/* 1274 */           if (this.shape[0] != 3) {
/* 1275 */             ImGui.sameLine();
/* 1276 */             if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.override_radius"), pointConfig.overrideRadius)) {
/* 1277 */               pointConfig.overrideRadius = !pointConfig.overrideRadius;
/* 1278 */               changed = true;
/*      */             } 
/*      */           } 
/*      */           
/* 1282 */           if (pointConfig.overrideBlock) {
/* 1283 */             CustomBlockState newBlock = ImGuiHelper.blockStateWidget(this.selectBlockWidget, pointConfig.block, null, 0);
/* 1284 */             if (newBlock != pointConfig.block) {
/* 1285 */               pointConfig.block = newBlock;
/* 1286 */               changed = true;
/*      */             } 
/*      */           } 
/* 1289 */           if (pointConfig.overrideRadius) {
/* 1290 */             changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.path.radius") + "##Point", pointConfig.radius, 0, 32);
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/* 1295 */       if (ImGui.button(AxiomI18n.get("axiom.tool.path.remove"))) {
/* 1296 */         this.gizmos.remove(this.activePoint);
/* 1297 */         this.pointConfigs.remove(this.activePoint);
/* 1298 */         this.activePoint = -1;
/* 1299 */         changed = true;
/*      */       } 
/*      */     } 
/*      */     
/* 1303 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.paste_options"));
/* 1304 */     if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.clipboard.placement_options.keep_existing"), this.keepExisting)) {
/* 1305 */       this.keepExisting = !this.keepExisting;
/* 1306 */       changed = true;
/*      */     } 
/* 1308 */     ImGui.sameLine();
/* 1309 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.extend_to_ground"), this.extendToGround)) {
/* 1310 */       this.extendToGround = !this.extendToGround;
/* 1311 */       changed = true;
/*      */     } 
/*      */     
/* 1314 */     if (ImGui.button("Paste Copy")) {
/* 1315 */       pastePath();
/*      */     }
/*      */     
/* 1318 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/* 1319 */     this.presetWidget.displayImgui(changed);
/*      */     
/* 1321 */     if (this.activePoint >= 0) {
/* 1322 */       ImGui.separator();
/* 1323 */       ImGui.text(AxiomI18n.get("axiom.tool.shape.extrude_tip", new Object[] { Keybinds.EXTRUDE_POINT.longKeyIdentifier() }));
/*      */     } 
/*      */     
/* 1326 */     this.recalculate |= changed;
/*      */   }
/*      */ 
/*      */   
/*      */   public String listenForEsc() {
/* 1331 */     if (this.activePoint >= 0 && this.activePoint < this.gizmos.size()) {
/* 1332 */       return AxiomI18n.get("axiom.tool.path.deselect_point_n", new Object[] { Integer.valueOf(this.activePoint + 1) });
/*      */     }
/* 1334 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public String listenForEnter() {
/* 1339 */     if (!this.chunkedBlockRegion.isEmpty()) {
/* 1340 */       return AxiomI18n.get("axiom.widget.confirm");
/*      */     }
/* 1342 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public String name() {
/* 1347 */     return AxiomI18n.get("axiom.tool.path");
/*      */   }
/*      */ 
/*      */   
/*      */   public void writeSettings(class_2487 tag) {
/* 1352 */     tag.method_10569("CurveType", this.curveType[0]);
/* 1353 */     tag.method_10556("Looped", this.looped);
/* 1354 */     tag.method_10569("Radius", this.radius[0]);
/* 1355 */     tag.method_10569("EndRadius", this.endRadius[0]);
/*      */ 
/*      */     
/* 1358 */     tag.method_10556("CatenaryInverted", this.inverted);
/* 1359 */     tag.method_10569("CatenarySlack", this.slack[0]);
/*      */     
/* 1361 */     tag.method_10556("KeepExisting", this.keepExisting);
/* 1362 */     tag.method_10556("ExtendToGround", this.extendToGround);
/*      */     
/* 1364 */     class_746 player = (class_310.method_1551()).field_1724;
/* 1365 */     if (player != null) {
/* 1366 */       class_2338 pos = player.method_24515();
/* 1367 */       tag.method_10569("PlayerPosX", pos.method_10263());
/* 1368 */       tag.method_10569("PlayerPosY", pos.method_10264());
/* 1369 */       tag.method_10569("PlayerPosZ", pos.method_10260());
/*      */     } 
/*      */     
/* 1372 */     class_2499 pathPointsTag = new class_2499();
/* 1373 */     for (int i = 0; i < this.gizmos.size(); i++) {
/* 1374 */       class_2338 position = ((Gizmo)this.gizmos.get(i)).getTargetPosition();
/* 1375 */       PointConfig pointConfig = this.pointConfigs.get(i);
/*      */       
/* 1377 */       class_2487 pathPoint = new class_2487();
/* 1378 */       pathPoint.method_10569("X", position.method_10263());
/* 1379 */       pathPoint.method_10569("Y", position.method_10264());
/* 1380 */       pathPoint.method_10569("Z", position.method_10260());
/* 1381 */       pathPoint.method_10556("OverrideBlock", pointConfig.overrideBlock);
/* 1382 */       pathPoint.method_10556("OverrideRadius", pointConfig.overrideRadius);
/* 1383 */       if (pointConfig.overrideBlock) {
/* 1384 */         pathPoint.method_10582("Block", ServerCustomBlocks.serialize(pointConfig.block));
/*      */       }
/* 1386 */       if (pointConfig.overrideRadius) {
/* 1387 */         pathPoint.method_10569("Radius", pointConfig.radius[0]);
/*      */       }
/* 1389 */       pathPoint.method_10569("Easing", pointConfig.easing[0]);
/* 1390 */       pathPoint.method_10569("EasingType", pointConfig.easingType[0]);
/*      */       
/* 1392 */       pathPointsTag.add(pathPoint);
/*      */     } 
/* 1394 */     tag.method_10566("PathPoints", (class_2520)pathPointsTag);
/*      */   }
/*      */ 
/*      */   
/*      */   public void loadSettings(class_2487 tag) {
/* 1399 */     this.curveType[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "CurveType", 1);
/* 1400 */     this.looped = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "Looped", false);
/* 1401 */     this.radius[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Radius", 0);
/* 1402 */     this.endRadius[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "EndRadius", 0);
/*      */     
/* 1404 */     this.inverted = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "CatenaryInverted", false);
/* 1405 */     this.slack[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "CatenarySlack", 20);
/*      */     
/* 1407 */     this.keepExisting = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "KeepExisting", false);
/* 1408 */     this.extendToGround = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "ExtendToGround", false);
/*      */     
/* 1410 */     class_2338 offset = class_2338.field_10980;
/* 1411 */     class_746 player = (class_310.method_1551()).field_1724;
/* 1412 */     if (player != null) {
/* 1413 */       if (tag.method_10545("PlayerPosX")) {
/* 1414 */         offset = new class_2338(player.method_31477() - VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "PlayerPosX", 0), offset.method_10264(), offset.method_10260());
/*      */       }
/* 1416 */       if (tag.method_10545("PlayerPosY")) {
/* 1417 */         offset = new class_2338(offset.method_10263(), player.method_31478() - VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "PlayerPosY", 0), offset.method_10260());
/*      */       }
/* 1419 */       if (tag.method_10545("PlayerPosZ")) {
/* 1420 */         offset = new class_2338(offset.method_10263(), offset.method_10264(), player.method_31479() - VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "PlayerPosZ", 0));
/*      */       }
/*      */     } 
/*      */     
/* 1424 */     this.gizmos.clear();
/* 1425 */     this.pointConfigs.clear();
/*      */     
/* 1427 */     class_2499 pathPointsTag = NbtHelper.getList(tag, "PathPoints", 10);
/* 1428 */     for (class_2520 pathPointTag : pathPointsTag) {
/* 1429 */       class_2487 pathPoint = (class_2487)pathPointTag;
/*      */       
/* 1431 */       int x = VersionUtilsNbt.helperCompoundTagGetIntOr(pathPoint, "X", 0) + offset.method_10263();
/* 1432 */       int y = VersionUtilsNbt.helperCompoundTagGetIntOr(pathPoint, "Y", 0) + offset.method_10264();
/* 1433 */       int z = VersionUtilsNbt.helperCompoundTagGetIntOr(pathPoint, "Z", 0) + offset.method_10260();
/*      */       
/* 1435 */       boolean overrideBlock = VersionUtilsNbt.helperCompoundTagGetBooleanOr(pathPoint, "OverrideBlock", false);
/* 1436 */       boolean overrideRadius = VersionUtilsNbt.helperCompoundTagGetBooleanOr(pathPoint, "OverrideRadius", false);
/*      */       
/* 1438 */       CustomBlockState customBlockState = (CustomBlockState)class_2246.field_10340.method_9564();
/* 1439 */       if (overrideBlock) {
/* 1440 */         String blockString = VersionUtilsNbt.helperCompoundTagGetStringOr(pathPoint, "Block", "");
/* 1441 */         if (!blockString.isEmpty()) {
/* 1442 */           customBlockState = (CustomBlockState)Objects.requireNonNullElse(ServerCustomBlocks.deserialize(blockString), customBlockState);
/*      */         }
/*      */       } 
/*      */       
/* 1446 */       int radius = this.radius[0];
/* 1447 */       if (overrideRadius) {
/* 1448 */         radius = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Radius", radius);
/*      */       }
/*      */       
/* 1451 */       int easing = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "Easing", 0);
/* 1452 */       int easingType = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "EasingType", 0);
/*      */       
/* 1454 */       this.gizmos.add(new Gizmo(new class_2338(x, y, z)));
/* 1455 */       this.pointConfigs.add(new PointConfig(overrideBlock, overrideRadius, customBlockState, radius, easing, easingType));
/*      */     } 
/*      */ 
/*      */     
/* 1459 */     this.recalculate = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public char iconChar() {
/* 1464 */     return '';
/*      */   }
/*      */ 
/*      */   
/*      */   public String keybindId() {
/* 1469 */     return "path";
/*      */   }
/*      */ 
/*      */   
/*      */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 1474 */     return EnumSet.of(AxiomPermission.TOOL_PATH, AxiomPermission.BUILD_SECTION);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PathTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */