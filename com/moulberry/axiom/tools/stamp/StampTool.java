/*      */ package com.moulberry.axiom.tools.stamp;
/*      */ 
/*      */ import com.moulberry.axiom.AxiomClient;
/*      */ import com.moulberry.axiom.RayCaster;
/*      */ import com.moulberry.axiom.UserAction;
/*      */ import com.moulberry.axiom.VersionUtilsNbt;
/*      */ import com.moulberry.axiom.blueprint.Blueprint;
/*      */ import com.moulberry.axiom.blueprint.BlueprintHeader;
/*      */ import com.moulberry.axiom.blueprint.BlueprintIo;
/*      */ import com.moulberry.axiom.clipboard.Clipboard;
/*      */ import com.moulberry.axiom.clipboard.ClipboardObject;
/*      */ import com.moulberry.axiom.clipboard.Selection;
/*      */ import com.moulberry.axiom.collections.Position2dSet;
/*      */ import com.moulberry.axiom.collections.Position2dToIntMap;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.editor.EditorWindowType;
/*      */ import com.moulberry.axiom.editor.GenericRadiusAdjustment;
/*      */ import com.moulberry.axiom.editor.ImGuiHelper;
/*      */ import com.moulberry.axiom.editor.widgets.PresetWidget;
/*      */ import com.moulberry.axiom.editor.windows.clipboard.BlueprintBrowserWindow;
/*      */ import com.moulberry.axiom.gizmo.Gizmo;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.mask.MaskContext;
/*      */ import com.moulberry.axiom.mask.MaskElement;
/*      */ import com.moulberry.axiom.mask.MaskManager;
/*      */ import com.moulberry.axiom.mask.elements.ConstantMaskElement;
/*      */ import com.moulberry.axiom.noise.WhiteNoise;
/*      */ import com.moulberry.axiom.noise.generic.PositionalRandom;
/*      */ import com.moulberry.axiom.pather.ToolPatherSurface;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*      */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import com.moulberry.axiom.tools.ToolManager;
/*      */ import com.moulberry.axiom.utils.NbtHelper;
/*      */ import com.moulberry.axiom.utils.RegionHelper;
/*      */ import com.moulberry.axiom.world_modification.CompressedBlockEntity;
/*      */ import com.moulberry.axiom.world_modification.HistoryEntry;
/*      */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*      */ import com.moulberry.axiomclientapi.regions.BooleanRegion;
/*      */ import imgui.ImGui;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*      */ import it.unimi.dsi.fastutil.longs.LongList;
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.text.NumberFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.Comparator;
/*      */ import java.util.EnumSet;
/*      */ import java.util.HashMap;
/*      */ import java.util.IdentityHashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.concurrent.Future;
/*      */ import java.util.function.Predicate;
/*      */ import net.minecraft.class_1011;
/*      */ import net.minecraft.class_1923;
/*      */ import net.minecraft.class_1937;
/*      */ import net.minecraft.class_2335;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2350;
/*      */ import net.minecraft.class_2374;
/*      */ import net.minecraft.class_2382;
/*      */ import net.minecraft.class_241;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2499;
/*      */ import net.minecraft.class_2520;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_638;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.joml.Matrix4f;
/*      */ 
/*      */ public class StampTool implements Tool {
/*   81 */   private final List<StampPlacement> brushPlacements = new ArrayList<>();
/*   82 */   private final List<IntermediatePlacement> intermediatePlacements = new ArrayList<>();
/*   83 */   private final ChunkedBooleanRegion previewFailingDestinationMask = new ChunkedBooleanRegion();
/*   84 */   private final ChunkedBooleanRegion previewFailingDestinationMaskForSinglePlacement = new ChunkedBooleanRegion();
/*      */   
/*   86 */   private final Map<ChunkedBlockRegion, List<class_243>> renderMap = new IdentityHashMap<>();
/*      */   
/*   88 */   private StampPlacement cachedSinglePlacementPreview = null;
/*   89 */   private class_2338 cachedSinglePlacementPreviewLocation = null;
/*      */   
/*   91 */   private final ChunkedBooleanRegion previewSphere = new ChunkedBooleanRegion();
/*   92 */   private final ChunkedBooleanRegion stampBlocksPreview = new ChunkedBooleanRegion();
/*   93 */   private int oldRadius = -1;
/*   94 */   private int oldBrushShape = -1;
/*      */   
/*      */   private boolean usingTool = false;
/*   97 */   private ToolPatherSurface toolPather = null;
/*      */   
/*   99 */   private class_243 lastPlayerPos = class_243.field_1353;
/*      */   
/*      */   private boolean updateRenderMap = false;
/*  102 */   private final Position2dToIntMap heightMap = new Position2dToIntMap(-2147483648);
/*      */   static final class AsyncComputationResult extends Record { private final Position2dSet spacingBlacklistSet; private final List<StampPlacement> newBrushPlacements;
/*  104 */     AsyncComputationResult(Position2dSet spacingBlacklistSet, List<StampPlacement> newBrushPlacements) { this.spacingBlacklistSet = spacingBlacklistSet; this.newBrushPlacements = newBrushPlacements; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/tools/stamp/StampTool$AsyncComputationResult;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #104	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*  104 */       //   0	7	0	this	Lcom/moulberry/axiom/tools/stamp/StampTool$AsyncComputationResult; } public Position2dSet spacingBlacklistSet() { return this.spacingBlacklistSet; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/tools/stamp/StampTool$AsyncComputationResult;)I
/*      */       //   6: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #104	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*  104 */       //   0	7	0	this	Lcom/moulberry/axiom/tools/stamp/StampTool$AsyncComputationResult; } public List<StampPlacement> newBrushPlacements() { return this.newBrushPlacements; } public final boolean equals(Object o) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/tools/stamp/StampTool$AsyncComputationResult;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Line number table:
/*      */       //   Java source line number -> byte code offset
/*      */       //   #104	-> 0
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lcom/moulberry/axiom/tools/stamp/StampTool$AsyncComputationResult;
/*      */       //   0	8	1	o	Ljava/lang/Object; } }
/*  105 */    private Future<AsyncComputationResult> asyncComputationFuture = null;
/*      */   
/*      */   private boolean heightMapDirty = false;
/*      */   
/*      */   private boolean selectedGizmo = false;
/*  110 */   private final int[] brushShape = new int[] { 0 };
/*  111 */   private final int[] radius = new int[] { 4 };
/*  112 */   private final GenericRadiusAdjustment radiusAdjustment = new GenericRadiusAdjustment(64);
/*      */   
/*  114 */   private final int[] placeMode = new int[] { 0 };
/*  115 */   private final int[] stampDirection = new int[] { 0 };
/*  116 */   private final float[] baseChance = new float[] { 1.0F };
/*  117 */   private final int[] minSpacingPercentage = new int[] { 100 };
/*      */   
/*  119 */   private final int[] maskMode = new int[] { 0 };
/*      */   
/*      */   private boolean randomYaw = true;
/*      */   
/*      */   private boolean randomXZFlip = true;
/*      */   
/*      */   private boolean keepExisting = false;
/*      */   private boolean extendFoundationToGround = false;
/*      */   private boolean applyGravity = false;
/*  128 */   private final List<ClipboardObject> blueprints = new ArrayList<>();
/*  129 */   private final List<TransformedBlockRegions> transformedBlueprints = new ArrayList<>();
/*  130 */   private final List<StampBlueprintConfig> blueprintSettings = new ArrayList<>();
/*  131 */   private final Map<String, class_2338> savedOffsets = new HashMap<>();
/*      */   
/*  133 */   private class_2350 currentDirection = class_2350.field_11036;
/*      */   
/*  135 */   private final PresetWidget presetWidget = new PresetWidget(this, "stamp");
/*      */   
/*      */   private boolean settingsChanged = false;
/*      */   
/*      */   public void reset() {
/*  140 */     partialReset();
/*      */     
/*  142 */     this.renderMap.clear();
/*      */     
/*  144 */     this.previewFailingDestinationMask.clear();
/*  145 */     this.intermediatePlacements.clear();
/*  146 */     this.selectedGizmo = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void toolDeselected() {
/*  151 */     BlueprintBrowserWindow.resetCallback();
/*      */   }
/*      */   
/*      */   private void partialReset() {
/*  155 */     this.usingTool = false;
/*  156 */     this.brushPlacements.clear();
/*  157 */     this.stampBlocksPreview.clear();
/*  158 */     this.cachedSinglePlacementPreview = null;
/*  159 */     this.previewFailingDestinationMaskForSinglePlacement.clear();
/*      */     
/*  161 */     if (this.asyncComputationFuture != null) {
/*  162 */       this.asyncComputationFuture.cancel(true);
/*  163 */       this.asyncComputationFuture = null;
/*      */     } 
/*      */     
/*  166 */     this.heightMap.clear();
/*  167 */     this.heightMapDirty = false;
/*      */   }
/*      */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*      */     Gizmo disableExcept;
/*      */     boolean disabled;
/*      */     boolean removed;
/*      */     int i;
/*  174 */     switch (action) {
/*      */       case field_11036:
/*  176 */         partialReset();
/*      */         
/*  178 */         switch (this.stampDirection[0]) { case 0:
/*  179 */             this.currentDirection = class_2350.field_11036; break;
/*  180 */           case 1: this.currentDirection = class_2350.field_11033; break;
/*  181 */           case 2: this.currentDirection = class_2350.field_11043; break;
/*  182 */           case 3: this.currentDirection = class_2350.field_11034; break;
/*  183 */           case 4: this.currentDirection = class_2350.field_11035; break;
/*  184 */           case 5: this.currentDirection = class_2350.field_11039;
/*      */             break; }
/*      */         
/*  187 */         if (!this.blueprints.isEmpty()) {
/*      */           ConstantMaskElement constantMaskElement;
/*  189 */           if (this.maskMode[0] != 1) {
/*  190 */             MaskElement mask = MaskManager.getSourceMask();
/*      */           } else {
/*  192 */             constantMaskElement = new ConstantMaskElement(true);
/*      */           } 
/*  194 */           if (isSinglePlacement()) {
/*      */             
/*  196 */             RayCaster.RaycastResult raycastResult = Tool.raycastBlock(false, false, Tool.defaultIncludeFluids());
/*      */             
/*  198 */             class_2338 hovered = raycastResult.blockPos();
/*  199 */             if (raycastResult != null && constantMaskElement.test(new MaskContext((class_1937)(class_310.method_1551()).field_1687), hovered.method_10263(), hovered.method_10264(), hovered.method_10260())) {
/*  200 */               class_2338 offset = hovered.method_10093(raycastResult.direction());
/*  201 */               StampPlacement placement = createSinglePlacement(offset.method_10263(), offset.method_10264(), offset.method_10260(), raycastResult.direction());
/*  202 */               if (placement != null) {
/*  203 */                 if (isImmediatePlacement()) {
/*  204 */                   this.brushPlacements.add(placement);
/*  205 */                   doPlacement();
/*      */                 } else {
/*  207 */                   Gizmo gizmo = new Gizmo(new class_2338(placement.baseX(), placement.baseY(), placement.baseZ()));
/*  208 */                   gizmo.enableAxes = false;
/*  209 */                   gizmo.enableRotation = true;
/*  210 */                   gizmo.yAxisRotationOnly = true;
/*  211 */                   this.intermediatePlacements.add(new IntermediatePlacement(gizmo, placement));
/*      */                   
/*  213 */                   partialReset();
/*  214 */                   updateClosestGizmos((class_310.method_1551()).field_1724.method_33571());
/*      */                   
/*  216 */                   this.updateRenderMap = true;
/*      */                 } 
/*      */               }
/*      */             } 
/*      */           } else {
/*      */             
/*  222 */             this.usingTool = true;
/*  223 */             this.toolPather = new ToolPatherSurface(this.radius[0], BallShape.getByIndex(this.brushShape[0]), (MaskElement)constantMaskElement, this.currentDirection);
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  228 */         for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  229 */           intermediate.gizmo.enableAxes = false;
/*      */         }
/*  231 */         this.selectedGizmo = false;
/*      */         
/*  233 */         return UserAction.ActionResult.USED_STOP;
/*      */ 
/*      */       
/*      */       case field_11033:
/*  237 */         for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  238 */           if (intermediate.gizmo.enableAxes && intermediate.gizmo.leftClick()) {
/*  239 */             this.selectedGizmo = true;
/*  240 */             return UserAction.ActionResult.USED_STOP;
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  245 */         disableExcept = null;
/*  246 */         for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  247 */           if (!intermediate.gizmo.enableAxes && intermediate.gizmo.leftClick()) {
/*  248 */             this.selectedGizmo = true;
/*  249 */             disableExcept = intermediate.gizmo;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  254 */         if (disableExcept != null) {
/*      */           
/*  256 */           for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  257 */             if (intermediate.gizmo != disableExcept) intermediate.gizmo.enableAxes = false; 
/*      */           } 
/*  259 */           return UserAction.ActionResult.USED_STOP;
/*  260 */         }  if (!EditorUI.isCtrlOrCmdDown()) {
/*      */           
/*  262 */           for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  263 */             intermediate.gizmo.enableAxes = false;
/*      */           }
/*  265 */           this.selectedGizmo = false;
/*      */         } 
/*  267 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */       
/*      */       case field_11043:
/*  270 */         if (!this.brushPlacements.isEmpty() || !this.intermediatePlacements.isEmpty()) {
/*  271 */           doPlacement();
/*      */         }
/*      */         break;
/*      */       case field_11035:
/*  275 */         if (this.usingTool || !this.intermediatePlacements.isEmpty()) {
/*  276 */           return UserAction.ActionResult.USED_STOP;
/*      */         }
/*      */         break;
/*      */       case field_11034:
/*  280 */         disabled = false;
/*  281 */         this.updateRenderMap = true;
/*      */         
/*  283 */         for (IntermediatePlacement intermediatePlacement : this.intermediatePlacements) {
/*  284 */           if (intermediatePlacement.gizmo.enableAxes) {
/*  285 */             intermediatePlacement.gizmo.enableAxes = false;
/*  286 */             disabled = true;
/*      */           } 
/*      */         } 
/*      */         
/*  290 */         this.selectedGizmo = false;
/*      */         
/*  292 */         if (disabled)
/*  293 */           return UserAction.ActionResult.USED_STOP; 
/*  294 */         if (this.usingTool) {
/*  295 */           partialReset();
/*  296 */           updateRenderMap();
/*  297 */           return UserAction.ActionResult.USED_STOP;
/*  298 */         }  if (!this.intermediatePlacements.isEmpty()) {
/*  299 */           reset();
/*  300 */           return UserAction.ActionResult.USED_STOP;
/*      */         }  break;
/*      */       case field_11039:
/*      */       case null:
/*  304 */         this.updateRenderMap = true;
/*  305 */         removed = false;
/*      */         
/*  307 */         for (i = 0; i < this.intermediatePlacements.size(); i++) {
/*  308 */           if (((IntermediatePlacement)this.intermediatePlacements.get(i)).gizmo.enableAxes) {
/*  309 */             this.intermediatePlacements.remove(i);
/*  310 */             i--;
/*  311 */             removed = true;
/*      */           } 
/*      */         } 
/*      */         
/*  315 */         this.selectedGizmo = false;
/*      */         
/*  317 */         if (removed)
/*  318 */           return UserAction.ActionResult.USED_STOP; 
/*  319 */         if (this.usingTool || !this.intermediatePlacements.isEmpty()) {
/*  320 */           reset();
/*  321 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         break;
/*      */     } 
/*  325 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */   private void doPlacement() {
/*      */     ConstantMaskElement constantMaskElement;
/*  329 */     ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*  330 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*      */ 
/*      */     
/*  333 */     if (this.maskMode[0] != 0) {
/*  334 */       MaskElement mask = MaskManager.getDestMask();
/*      */     } else {
/*  336 */       constantMaskElement = new ConstantMaskElement(true);
/*      */     } 
/*  338 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*      */     
/*  340 */     if (this.extendFoundationToGround) {
/*  341 */       for (StampPlacement placement : this.brushPlacements) {
/*  342 */         placement.pasteIntoExtendToGround(chunkedBlockRegion, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, maskContext, (MaskElement)constantMaskElement);
/*      */       }
/*  344 */       for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  345 */         intermediate.placement.pasteIntoExtendToGround(chunkedBlockRegion, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, maskContext, (MaskElement)constantMaskElement);
/*      */       }
/*  347 */     } else if (this.applyGravity) {
/*  348 */       for (StampPlacement placement : this.brushPlacements) {
/*  349 */         placement.pasteIntoApplyGravity(chunkedBlockRegion, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, (class_1937)(class_310.method_1551()).field_1687, maskContext, (MaskElement)constantMaskElement);
/*      */       }
/*  351 */       for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  352 */         intermediate.placement.pasteIntoApplyGravity(chunkedBlockRegion, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, (class_1937)(class_310.method_1551()).field_1687, maskContext, (MaskElement)constantMaskElement);
/*      */       }
/*      */     } else {
/*  355 */       for (StampPlacement placement : this.brushPlacements) {
/*  356 */         placement.pasteInto(chunkedBlockRegion, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, maskContext, (MaskElement)constantMaskElement);
/*      */       }
/*  358 */       for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  359 */         intermediate.placement.pasteInto(chunkedBlockRegion, (Long2ObjectMap<CompressedBlockEntity>)long2ObjectOpenHashMap, maskContext, (MaskElement)constantMaskElement);
/*      */       }
/*      */     } 
/*      */     
/*  363 */     int modifiers = this.keepExisting ? HistoryEntry.MODIFIER_KEEP_EXISTING : 0;
/*      */     
/*  365 */     String countString = NumberFormat.getInstance().format(chunkedBlockRegion.count());
/*  366 */     String historyDescription = AxiomI18n.get("axiom.history_description.placed", new Object[] { countString });
/*  367 */     RegionHelper.pushBlockRegionChange(chunkedBlockRegion, (Long2ObjectMap)long2ObjectOpenHashMap, historyDescription, modifiers);
/*  368 */     reset();
/*      */   }
/*      */ 
/*      */   
/*      */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/*  373 */     if (this.blueprints.isEmpty() && this.intermediatePlacements.isEmpty()) {
/*  374 */       Selection.render(camera, time, matrices, projection, 4);
/*      */       
/*      */       return;
/*      */     } 
/*  378 */     class_243 lookDirection = Tool.getLookDirection();
/*  379 */     boolean isLeftDown = Tool.isMouseDown(0);
/*  380 */     boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/*  381 */     boolean showGizmo = !isCtrlDown;
/*  382 */     boolean renderGizmos = showGizmo;
/*  383 */     boolean gizmoHovered = false;
/*      */     
/*  385 */     boolean placementMoved = false;
/*      */     
/*  387 */     class_243 playerPos = (class_310.method_1551()).field_1724.method_33571();
/*  388 */     if (playerPos.method_1025(this.lastPlayerPos) > 1.0D) {
/*  389 */       this.lastPlayerPos = playerPos;
/*  390 */       updateClosestGizmos(playerPos);
/*      */     } 
/*      */     
/*  393 */     int maxPlacements = Math.min(64, this.intermediatePlacements.size());
/*  394 */     for (int i = 0; i < maxPlacements; i++) {
/*  395 */       IntermediatePlacement intermediate = this.intermediatePlacements.get(i);
/*      */       
/*  397 */       Gizmo gizmo = intermediate.gizmo;
/*  398 */       class_2338 previousTarget = gizmo.getTargetPosition();
/*      */       
/*  400 */       gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*  401 */       if (gizmo.enableAxes) {
/*  402 */         gizmo.setAxisDirections(((camera.method_19326()).field_1352 > gizmo.getTargetPosition().method_10263()), 
/*  403 */             ((camera.method_19326()).field_1351 > gizmo.getTargetPosition().method_10264()), 
/*  404 */             ((camera.method_19326()).field_1350 > gizmo.getTargetPosition().method_10260()));
/*  405 */         gizmoHovered = true;
/*  406 */         this.selectedGizmo = true;
/*      */         
/*  408 */         if (!gizmo.isGrabbed()) {
/*  409 */           Gizmo.GizmoRotation gizmoRotation = gizmo.popRotation();
/*  410 */           if (gizmoRotation != null) {
/*  411 */             int rotations = Math.round((float)Math.toDegrees(gizmoRotation.radians()) / 90.0F);
/*  412 */             if (rotations != 0) {
/*  413 */               intermediate.placement = intermediate.placement.rotate(rotations);
/*  414 */               placementMoved = true;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  420 */       if (gizmo.isGrabbed()) renderGizmos = true; 
/*  421 */       if (gizmo.isHovered()) gizmoHovered = true;
/*      */       
/*  423 */       class_2338 newTarget = gizmo.getTargetPosition();
/*  424 */       if (!newTarget.equals(previousTarget)) {
/*  425 */         intermediate.placement = intermediate.placement.withBasePosition(newTarget.method_10263(), newTarget.method_10264(), newTarget.method_10260());
/*  426 */         placementMoved = true;
/*      */       } 
/*      */     } 
/*      */     
/*  430 */     float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/*      */     
/*  432 */     if (!this.usingTool) {
/*  433 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, false, Tool.defaultIncludeFluids());
/*  434 */       if (result == null) {
/*  435 */         Selection.render(camera, time, matrices, projection, 
/*  436 */             this.intermediatePlacements.isEmpty() ? 7 : 4);
/*      */       } else {
/*  438 */         Selection.render(camera, time, matrices, projection, 4);
/*      */         
/*  440 */         if (!gizmoHovered) {
/*  441 */           if (isSinglePlacement()) {
/*  442 */             MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*  443 */             MaskElement sourceMask = null;
/*  444 */             if (this.maskMode[0] != 1) {
/*  445 */               sourceMask = MaskManager.getSourceMask();
/*      */             }
/*      */             
/*  448 */             class_2338 hovered = result.blockPos();
/*  449 */             if (sourceMask == null || sourceMask.test(maskContext.reset(), hovered.method_10263(), hovered.method_10264(), hovered.method_10260())) {
/*  450 */               StampPlacement placement; class_2338 offset = hovered.method_10093(result.direction());
/*      */ 
/*      */               
/*  453 */               if (this.cachedSinglePlacementPreview == null || !Objects.equals(this.cachedSinglePlacementPreviewLocation, offset)) {
/*  454 */                 this.previewFailingDestinationMaskForSinglePlacement.clear();
/*      */                 
/*  456 */                 placement = createSinglePlacement(offset.method_10263(), offset.method_10264(), offset.method_10260(), result.direction());
/*  457 */                 if (placement != null && this.maskMode[0] != 0) {
/*  458 */                   MaskElement destMask = MaskManager.getDestMask();
/*  459 */                   placement.applyFailingDestinationMaskPreview(this.previewFailingDestinationMaskForSinglePlacement, maskContext, destMask);
/*      */                 } 
/*      */                 
/*  462 */                 this.cachedSinglePlacementPreview = placement;
/*  463 */                 this.cachedSinglePlacementPreviewLocation = offset;
/*      */               } else {
/*  465 */                 placement = this.cachedSinglePlacementPreview;
/*      */               } 
/*  467 */               if (placement != null) {
/*  468 */                 Tool.renderRaycastOverlay(result, matrices, camera);
/*  469 */                 placement.blockRegion().render(camera, placement.getRenderOffset(), matrices, projection, 0.35F, 0.15F - opacity * 0.1F);
/*      */                 
/*  471 */                 if (this.maskMode[0] != 0) {
/*  472 */                   this.previewFailingDestinationMaskForSinglePlacement.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } else {
/*  477 */             int radius = this.radius[0];
/*  478 */             int brushShape = this.brushShape[0];
/*  479 */             if (this.oldRadius != radius || this.oldBrushShape != brushShape) {
/*  480 */               this.oldRadius = radius;
/*  481 */               this.oldBrushShape = brushShape;
/*  482 */               this.previewSphere.clear();
/*  483 */               BallShape.getByIndex(brushShape).fillRegion((BooleanRegion)this.previewSphere, radius);
/*      */             } 
/*      */             
/*  486 */             this.previewSphere.render(camera, class_243.method_24954((class_2382)result.getBlockPos()), matrices, projection, time, 1);
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/*  491 */       if (placementMoved || this.updateRenderMap) {
/*  492 */         updateRenderMap();
/*      */       }
/*      */ 
/*      */       
/*  496 */       for (Map.Entry<ChunkedBlockRegion, List<class_243>> entry : this.renderMap.entrySet()) {
/*  497 */         for (class_243 offset : entry.getValue()) {
/*  498 */           ((ChunkedBlockRegion)entry.getKey()).render(camera, offset, matrices, projection, 1.0F, 0.15F - opacity * 0.1F);
/*      */         }
/*      */       } 
/*      */       
/*  502 */       if (renderGizmos) {
/*  503 */         maxPlacements = Math.min(64, this.intermediatePlacements.size());
/*  504 */         for (int j = 0; j < maxPlacements; j++) {
/*  505 */           IntermediatePlacement intermediate = this.intermediatePlacements.get(j);
/*  506 */           intermediate.gizmo.render(matrices, camera, isCtrlDown);
/*      */         } 
/*      */       } 
/*  509 */     } else if (Tool.cancelUsing()) {
/*  510 */       partialReset();
/*  511 */       updateRenderMap();
/*  512 */     } else if (!Tool.isMouseDown(1)) {
/*  513 */       if (isImmediatePlacement()) {
/*  514 */         doPlacement();
/*      */       } else {
/*      */         
/*  517 */         for (StampPlacement placement : this.brushPlacements) {
/*  518 */           Gizmo gizmo = new Gizmo(new class_2338(placement.baseX(), placement.baseY(), placement.baseZ()));
/*  519 */           gizmo.enableAxes = false;
/*  520 */           gizmo.enableRotation = true;
/*  521 */           gizmo.yAxisRotationOnly = true;
/*  522 */           this.intermediatePlacements.add(new IntermediatePlacement(gizmo, placement));
/*      */         } 
/*      */         
/*  525 */         partialReset();
/*  526 */         updateClosestGizmos((class_310.method_1551()).field_1724.method_33571());
/*      */       } 
/*      */     } else {
/*  529 */       class_638 level = (class_310.method_1551()).field_1687;
/*  530 */       if (level == null)
/*  531 */         return;  Selection.render(camera, time, matrices, projection, 4);
/*      */       
/*  533 */       WhiteNoise whiteNoise = new WhiteNoise(428362042L);
/*      */       
/*  535 */       int surfaceDirection = (this.currentDirection.method_10171() == class_2350.class_2352.field_11060) ? -1 : 1;
/*  536 */       class_2335 axisCycle = class_2335.method_10057(this.currentDirection.method_10166(), class_2350.class_2351.field_11052);
/*      */       
/*  538 */       this.heightMapDirty |= this.toolPather.update((x, y, z) -> {
/*      */             this.stampBlocksPreview.add(x, y, z);
/*      */             
/*      */             if (this.baseChance[0] > 0.99D || whiteNoise.evaluate(x, z) < this.baseChance[0]) {
/*      */               int a = axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11048);
/*      */               int b = axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11052);
/*      */               int c = axisCycle.method_10056(x, y, z, class_2350.class_2351.field_11051);
/*      */               this.heightMap.put(a, c, b + surfaceDirection);
/*      */             } 
/*      */           });
/*  548 */       boolean changed = false;
/*  549 */       if (this.asyncComputationFuture != null) {
/*  550 */         if (this.asyncComputationFuture.isDone()) {
/*      */           try {
/*  552 */             AsyncComputationResult result = this.asyncComputationFuture.get();
/*      */ 
/*      */             
/*  555 */             this.brushPlacements.clear();
/*  556 */             this.brushPlacements.addAll(result.newBrushPlacements);
/*      */ 
/*      */             
/*  559 */             this.intermediatePlacements.removeIf(intermediate -> {
/*      */                   StampPlacement placement = intermediate.placement;
/*      */                   
/*      */                   return result.spacingBlacklistSet.contains(placement.baseX(), placement.baseZ());
/*      */                 });
/*  564 */             changed = true;
/*  565 */           } catch (InterruptedException|java.util.concurrent.ExecutionException e) {
/*  566 */             throw new RuntimeException(e);
/*      */           } 
/*      */           
/*  569 */           this.asyncComputationFuture = null;
/*      */         } 
/*  571 */       } else if (this.heightMapDirty) {
/*  572 */         Position2dToIntMap heightMap = this.heightMap.copy();
/*  573 */         int minSpacingPercentage = this.minSpacingPercentage[0];
/*      */         
/*  575 */         List<StampBlueprintConfig> blueprintSettings = new ArrayList<>();
/*  576 */         for (StampBlueprintConfig blueprintSetting : this.blueprintSettings) {
/*  577 */           blueprintSettings.add(blueprintSetting.copy());
/*      */         }
/*      */         
/*  580 */         updateTransformedBlueprintList();
/*  581 */         this.asyncComputationFuture = Tool.sharedSingleThreadExecutor.submit(() -> update(heightMap, blueprintSettings, new ArrayList<>(this.transformedBlueprints), minSpacingPercentage, this.randomYaw, this.randomXZFlip, this.currentDirection));
/*      */         
/*  583 */         this.heightMapDirty = false;
/*      */       } 
/*      */       
/*  586 */       if (changed || placementMoved || this.updateRenderMap) {
/*  587 */         updateRenderMap();
/*      */       }
/*      */ 
/*      */       
/*  591 */       for (Map.Entry<ChunkedBlockRegion, List<class_243>> entry : this.renderMap.entrySet()) {
/*  592 */         for (class_243 offset : entry.getValue()) {
/*  593 */           ((ChunkedBlockRegion)entry.getKey()).render(camera, offset, matrices, projection, 1.0F, 0.15F - opacity * 0.1F);
/*      */         }
/*      */       } 
/*      */       
/*  597 */       if (this.maskMode[0] != 0) {
/*  598 */         this.previewFailingDestinationMask.render(camera, class_243.field_1353, matrices, projection, time, 8);
/*      */       }
/*      */       
/*  601 */       this.stampBlocksPreview.render(camera, class_243.field_1353, matrices, projection, time, 1);
/*      */       
/*  603 */       if (renderGizmos) {
/*  604 */         maxPlacements = Math.min(64, this.intermediatePlacements.size());
/*  605 */         for (int j = 0; j < maxPlacements; j++) {
/*  606 */           IntermediatePlacement intermediate = this.intermediatePlacements.get(j);
/*  607 */           intermediate.gizmo.render(matrices, camera, isCtrlDown);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private boolean isSinglePlacement() {
/*  614 */     return (this.placeMode[0] == 2 || this.placeMode[0] == 3);
/*      */   }
/*      */   
/*      */   private boolean isImmediatePlacement() {
/*  618 */     return (this.placeMode[0] == 0 || this.placeMode[0] == 2);
/*      */   }
/*      */   
/*      */   private void updateTransformedBlueprintList() {
/*  622 */     if (this.transformedBlueprints.size() < this.blueprints.size()) {
/*      */       
/*  624 */       for (int j = this.transformedBlueprints.size(); j < this.blueprints.size(); j++) {
/*  625 */         this.transformedBlueprints.add(new TransformedBlockRegions(((ClipboardObject)this.blueprints.get(j)).blockRegion(), ((ClipboardObject)this.blueprints.get(j)).blockEntities()));
/*      */       }
/*  627 */     } else if (this.transformedBlueprints.size() > this.blueprints.size()) {
/*      */       
/*  629 */       int toRemove = this.transformedBlueprints.size() - this.blueprints.size();
/*  630 */       for (int j = 0; j < toRemove; j++) {
/*  631 */         this.transformedBlueprints.remove(this.transformedBlueprints.size() - 1);
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  636 */     for (int i = 0; i < this.transformedBlueprints.size(); i++) {
/*  637 */       TransformedBlockRegions transformed = this.transformedBlueprints.get(i);
/*  638 */       ChunkedBlockRegion blockRegion = ((ClipboardObject)this.blueprints.get(i)).blockRegion();
/*      */       
/*  640 */       if (transformed.getBlocks(0, false, false) != blockRegion) {
/*  641 */         this.transformedBlueprints.set(i, new TransformedBlockRegions(blockRegion, ((ClipboardObject)this.blueprints.get(i)).blockEntities()));
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private void updateClosestGizmos(class_243 playerPos) {
/*  647 */     this.intermediatePlacements.sort(Comparator.comparingDouble(intermediate -> intermediate.gizmo.enableAxes ? 0.0D : intermediate.gizmo.getTargetPosition().method_19770((class_2374)playerPos)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void updateRenderMap() {
/*  654 */     this.updateRenderMap = false;
/*      */     
/*  656 */     this.renderMap.clear();
/*  657 */     this.previewFailingDestinationMask.clear();
/*      */     
/*  659 */     MaskContext maskContext = null;
/*  660 */     MaskElement destMask = null;
/*  661 */     if (this.maskMode[0] != 0) {
/*  662 */       maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*  663 */       destMask = MaskManager.getDestMask();
/*      */     } 
/*      */     
/*  666 */     for (StampPlacement placement : this.brushPlacements) {
/*  667 */       ((List<class_243>)this.renderMap.computeIfAbsent(placement.blockRegion(), k -> new ArrayList()))
/*  668 */         .add(placement.getRenderOffset());
/*  669 */       if (destMask != null) {
/*  670 */         placement.applyFailingDestinationMaskPreview(this.previewFailingDestinationMask, maskContext, destMask);
/*      */       }
/*      */     } 
/*      */     
/*  674 */     for (IntermediatePlacement intermediate : this.intermediatePlacements) {
/*  675 */       StampPlacement placement = intermediate.placement;
/*  676 */       ((List<class_243>)this.renderMap.computeIfAbsent(placement.blockRegion(), k -> new ArrayList()))
/*  677 */         .add(placement.getRenderOffset());
/*  678 */       if (destMask != null) {
/*  679 */         placement.applyFailingDestinationMaskPreview(this.previewFailingDestinationMask, maskContext, destMask);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static AsyncComputationResult update(Position2dToIntMap heightMap, List<StampBlueprintConfig> blueprintSettings, List<TransformedBlockRegions> transformedBlueprints, int minSpacingPercentage, boolean randomYaw, boolean randomXZFlip, class_2350 direction) {
/*  687 */     class_2335 axisCycle = class_2335.method_10057(direction.method_10166(), class_2350.class_2351.field_11052);
/*  688 */     class_2335 axisCycleInverse = axisCycle.method_10055();
/*      */     
/*  690 */     PositionalRandom positionalRandom = new PositionalRandom(0L, 0L);
/*      */     
/*  692 */     class_1923 chunkPos = heightMap.getLastChunk();
/*  693 */     int relA = chunkPos.field_9181 * 16 + 8;
/*  694 */     int relC = chunkPos.field_9180 * 16 + 8;
/*      */     
/*  696 */     LongArrayList longArrayList = new LongArrayList();
/*      */     
/*  698 */     heightMap.forEachEntry((a, c, b) -> {
/*      */           positionalRandom.at(c, a, b);
/*      */           
/*      */           int weight = positionalRandom.nextInt();
/*      */           
/*      */           long position = (weight & 0xFFFFFFFFL) << 32L | ((short)(a - relA) & 0xFFFFL) << 16L | (short)(c - relC) & 0xFFFFL;
/*      */           positions.add(position);
/*      */         });
/*  706 */     longArrayList.unstableSort(null);
/*      */     
/*  708 */     Position2dSet spacingBlacklistSet = new Position2dSet();
/*  709 */     List<StampPlacement> newBrushPlacements = new ArrayList<>();
/*      */     
/*  711 */     float totalWeight = 0.0F;
/*  712 */     for (StampBlueprintConfig config : blueprintSettings) {
/*  713 */       totalWeight += config.chance()[0];
/*      */     }
/*      */     
/*  716 */     float invTotalWeight = 1.0F / totalWeight;
/*      */     
/*  718 */     for (int index = 0; index < longArrayList.size(); index++) {
/*  719 */       long pos = longArrayList.getLong(index);
/*  720 */       int a = (short)(int)(pos >>> 16L & 0xFFFFL) + relA;
/*  721 */       int c = (short)(int)(pos & 0xFFFFL) + relC;
/*  722 */       int b = heightMap.get(a, c);
/*      */       
/*  724 */       if (!spacingBlacklistSet.contains(a, c)) {
/*      */         
/*  726 */         positionalRandom.at(a, b, c);
/*      */ 
/*      */         
/*  729 */         int blueprintIndex = -1;
/*  730 */         float blueprintFloat = positionalRandom.nextFloat();
/*  731 */         for (int i = 0; i < blueprintSettings.size(); i++) {
/*  732 */           StampBlueprintConfig stampBlueprintConfig = blueprintSettings.get(i);
/*      */           
/*  734 */           blueprintFloat -= stampBlueprintConfig.chance()[0] * invTotalWeight;
/*  735 */           if (blueprintFloat <= 0.0F) {
/*  736 */             blueprintIndex = i;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*  741 */         if (blueprintIndex < 0) {
/*  742 */           blueprintIndex = blueprintSettings.size() - 1;
/*      */         }
/*      */         
/*  745 */         StampBlueprintConfig config = blueprintSettings.get(blueprintIndex);
/*      */         
/*  747 */         int rotation = randomYaw ? positionalRandom.nextInt(4) : 0;
/*  748 */         boolean flipX = (randomXZFlip && positionalRandom.nextBoolean());
/*  749 */         boolean flipZ = (!randomYaw && randomXZFlip && positionalRandom.nextBoolean());
/*      */         
/*  751 */         int x = axisCycleInverse.method_10056(a, b, c, class_2350.class_2351.field_11048);
/*  752 */         int y = axisCycleInverse.method_10056(a, b, c, class_2350.class_2351.field_11052);
/*  753 */         int z = axisCycleInverse.method_10056(a, b, c, class_2350.class_2351.field_11051);
/*      */         
/*  755 */         TransformedBlockRegions transformed = transformedBlueprints.get(blueprintIndex);
/*  756 */         ChunkedBlockRegion blockRegion = transformed.getBlocks(rotation, flipX, flipZ);
/*      */         
/*  758 */         int[] offset = { 0, 0, 0 };
/*  759 */         if (config.automaticOffset()[0]) {
/*  760 */           class_2338 class_23381 = blockRegion.min();
/*  761 */           class_2338 class_23382 = blockRegion.max();
/*  762 */           if (class_23381 != null && class_23382 != null)
/*  763 */             switch (direction) { case field_11036:
/*  764 */                 offset[1] = (class_23381.method_10264() + class_23382.method_10264()) / 2 - class_23381.method_10264(); break;
/*  765 */               case field_11033: offset[1] = (class_23381.method_10264() + class_23382.method_10264()) / 2 - class_23382.method_10264(); break;
/*  766 */               case field_11043: offset[2] = (class_23381.method_10260() + class_23382.method_10260()) / 2 - class_23382.method_10260(); break;
/*  767 */               case field_11035: offset[2] = (class_23381.method_10260() + class_23382.method_10260()) / 2 - class_23381.method_10260(); break;
/*  768 */               case field_11034: offset[0] = (class_23381.method_10263() + class_23382.method_10263()) / 2 - class_23381.method_10263(); break;
/*  769 */               case field_11039: offset[0] = (class_23381.method_10263() + class_23382.method_10263()) / 2 - class_23382.method_10263();
/*      */                 break; }
/*      */              
/*      */         } else {
/*  773 */           offset = config.offset();
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  778 */         StampPlacement stampPlacement = new StampPlacement(blockRegion, transformed.getBlockEntities(rotation, flipX, flipZ), transformed, rotation, flipX, flipZ, x + offset[0], y + offset[1], z + offset[2], x, y, z);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  783 */         newBrushPlacements.add(stampPlacement);
/*      */         
/*  785 */         float minSpacingA = 0.0F;
/*  786 */         float minSpacingC = 0.0F;
/*  787 */         ChunkedBlockRegion region = stampPlacement.blockRegion();
/*  788 */         class_2338 regionMin = region.min();
/*  789 */         class_2338 regionMax = region.max();
/*  790 */         if (regionMin != null && regionMax != null) {
/*  791 */           class_2338 class_23381 = regionMax.method_10059((class_2382)regionMin);
/*  792 */           int sizeA = axisCycle.method_10056(class_23381.method_10263(), class_23381.method_10264(), class_23381.method_10260(), class_2350.class_2351.field_11048) + 1;
/*  793 */           int sizeC = axisCycle.method_10056(class_23381.method_10263(), class_23381.method_10264(), class_23381.method_10260(), class_2350.class_2351.field_11051) + 1;
/*  794 */           minSpacingA = (sizeA * minSpacingPercentage) / 100.0F * 1.414F;
/*  795 */           minSpacingC = (sizeC * minSpacingPercentage) / 100.0F * 1.414F;
/*      */         } 
/*      */         
/*  798 */         if (minSpacingA > 0.0F && minSpacingC > 0.0F) {
/*  799 */           int halfA = (int)Math.ceil((minSpacingA / 2.0F));
/*  800 */           int halfC = (int)Math.ceil((minSpacingC / 2.0F));
/*  801 */           for (int ao = -halfA; ao <= halfA; ao++) {
/*  802 */             for (int co = -halfC; co <= halfC; co++) {
/*  803 */               float ar = ao / (minSpacingA / 2.0F + 1.0F);
/*  804 */               float cr = co / (minSpacingC / 2.0F + 1.0F);
/*      */               
/*  806 */               if (ar * ar + cr * cr <= 1.0F) {
/*  807 */                 spacingBlacklistSet.add(a + ao, c + co);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*  814 */     return new AsyncComputationResult(spacingBlacklistSet, newBrushPlacements);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   private StampPlacement createSinglePlacement(int x, int y, int z, class_2350 direction) {
/*  819 */     if (this.blueprintSettings.isEmpty()) {
/*  820 */       return null;
/*      */     }
/*      */     
/*  823 */     updateTransformedBlueprintList();
/*      */     
/*  825 */     PositionalRandom positionalRandom = new PositionalRandom(0L, 0L);
/*      */     
/*  827 */     float totalWeight = 0.0F;
/*  828 */     for (StampBlueprintConfig stampBlueprintConfig : this.blueprintSettings) {
/*  829 */       totalWeight += stampBlueprintConfig.chance()[0];
/*      */     }
/*      */     
/*  832 */     float invTotalWeight = 1.0F / totalWeight;
/*      */     
/*  834 */     positionalRandom.at(x, y, z);
/*      */ 
/*      */     
/*  837 */     int blueprintIndex = -1;
/*  838 */     float blueprintFloat = positionalRandom.nextFloat();
/*  839 */     for (int i = 0; i < this.blueprintSettings.size(); i++) {
/*  840 */       StampBlueprintConfig stampBlueprintConfig = this.blueprintSettings.get(i);
/*      */       
/*  842 */       blueprintFloat -= stampBlueprintConfig.chance()[0] * invTotalWeight;
/*  843 */       if (blueprintFloat <= 0.0F) {
/*  844 */         blueprintIndex = i;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  849 */     if (blueprintIndex < 0) {
/*  850 */       blueprintIndex = this.blueprintSettings.size() - 1;
/*      */     }
/*      */     
/*  853 */     StampBlueprintConfig config = this.blueprintSettings.get(blueprintIndex);
/*      */     
/*  855 */     int rotation = this.randomYaw ? positionalRandom.nextInt(4) : 0;
/*  856 */     boolean flipX = (this.randomXZFlip && positionalRandom.nextBoolean());
/*  857 */     boolean flipZ = (!this.randomYaw && this.randomXZFlip && positionalRandom.nextBoolean());
/*      */     
/*  859 */     TransformedBlockRegions transformed = this.transformedBlueprints.get(blueprintIndex);
/*  860 */     ChunkedBlockRegion blockRegion = transformed.getBlocks(rotation, flipX, flipZ);
/*      */     
/*  862 */     int[] offset = { 0, 0, 0 };
/*  863 */     if (config.automaticOffset()[0]) {
/*  864 */       class_2338 class_23381 = blockRegion.min();
/*  865 */       class_2338 class_23382 = blockRegion.max();
/*  866 */       if (class_23381 != null && class_23382 != null)
/*  867 */         switch (direction) { case field_11036:
/*  868 */             offset[1] = (class_23381.method_10264() + class_23382.method_10264()) / 2 - class_23381.method_10264(); break;
/*  869 */           case field_11033: offset[1] = (class_23381.method_10264() + class_23382.method_10264()) / 2 - class_23382.method_10264(); break;
/*  870 */           case field_11043: offset[2] = (class_23381.method_10260() + class_23382.method_10260()) / 2 - class_23382.method_10260(); break;
/*  871 */           case field_11035: offset[2] = (class_23381.method_10260() + class_23382.method_10260()) / 2 - class_23381.method_10260(); break;
/*  872 */           case field_11034: offset[0] = (class_23381.method_10263() + class_23382.method_10263()) / 2 - class_23381.method_10263(); break;
/*  873 */           case field_11039: offset[0] = (class_23381.method_10263() + class_23382.method_10263()) / 2 - class_23382.method_10263();
/*      */             break; }
/*      */          
/*      */     } else {
/*  877 */       offset = config.offset();
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  882 */     StampPlacement stampPlacement = new StampPlacement(blockRegion, transformed.getBlockEntities(rotation, flipX, flipZ), transformed, rotation, flipX, flipZ, x + offset[0], y + offset[1], z + offset[2], x, y, z);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  888 */     return stampPlacement;
/*      */   }
/*      */ 
/*      */   
/*      */   public void displayImguiOptions() {
/*  893 */     if (!this.blueprints.isEmpty()) {
/*  894 */       if (!isSinglePlacement()) {
/*  895 */         ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.generic.brush"));
/*  896 */         this.settingsChanged |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.generic.brush_shape"), this.brushShape, BallShape.getAllNames());
/*  897 */         this.settingsChanged |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.generic.brush_radius"), this.radius, 0, 64);
/*      */       } 
/*      */       
/*  900 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.stamp"));
/*      */       
/*  902 */       this.settingsChanged |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.stamp.place"), this.placeMode, new String[] {
/*  903 */             AxiomI18n.get("axiom.tool.stamp.place_immediate"), 
/*  904 */             AxiomI18n.get("axiom.tool.stamp.place_deferred"), "Single (Immediate)", "Single (Deferred)"
/*      */           });
/*      */ 
/*      */ 
/*      */       
/*  909 */       if (!isSinglePlacement()) {
/*  910 */         this.settingsChanged |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.stamp.direction"), this.stampDirection, new String[] { "Top", "Bottom", "North", "East", "South", "West" });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  919 */         this.settingsChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.stamp.base_chance"), this.baseChance, 0.001F, 1.0F, "%.3f", 32);
/*  920 */         this.settingsChanged |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.stamp.min_spacing"), this.minSpacingPercentage, 0, 800, "%d%%");
/*      */       } 
/*      */       
/*  923 */       if (EditorWindowType.TOOL_MASKS.isOpen() || !Selection.getSelectionBuffer().isEmpty()) {
/*  924 */         ImGuiHelper.separatorWithText("Masking");
/*      */         
/*  926 */         ImGuiHelper.combo("Mask Mode", this.maskMode, new String[] { "Source", "Destination", "Source & Destination" });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  932 */         if (this.maskMode[0] == 0) {
/*  933 */           ImGuiHelper.tooltip("Mask/selection only affects where the blueprints can be positioned, e.g. masking 'block = grass_block' will make it so that the stamp tool can only place on grass blocks");
/*  934 */         } else if (this.maskMode[0] == 1) {
/*  935 */           ImGuiHelper.tooltip("Mask/selection only affects final block placement");
/*  936 */         } else if (this.maskMode[0] == 2) {
/*  937 */           ImGuiHelper.tooltip("Mask/selection affects both blueprint positioning and final block placement");
/*      */         } 
/*      */       } 
/*      */       
/*  941 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.smooth.modifiers"));
/*      */       
/*  943 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.stamp.random_yaw"), this.randomYaw)) {
/*  944 */         this.randomYaw = !this.randomYaw;
/*  945 */         this.settingsChanged = true;
/*      */       } 
/*  947 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.stamp.random_xz_flip"), this.randomXZFlip)) {
/*  948 */         this.randomXZFlip = !this.randomXZFlip;
/*  949 */         this.settingsChanged = true;
/*      */       } 
/*      */       
/*  952 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.stamp.paste_options"));
/*  953 */       if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.clipboard.placement_options.keep_existing"), this.keepExisting)) {
/*  954 */         this.keepExisting = !this.keepExisting;
/*  955 */         this.settingsChanged = true;
/*      */       } 
/*  957 */       if (ImGui.checkbox(AxiomI18n.get("axiom.tool.stamp.extend_foundation_to_ground"), this.extendFoundationToGround)) {
/*  958 */         this.extendFoundationToGround = !this.extendFoundationToGround;
/*  959 */         this.settingsChanged = true;
/*      */       } 
/*  961 */       ImGui.sameLine();
/*  962 */       ImGuiHelper.helpMarker(AxiomI18n.get("axiom.tool.stamp.extend_foundation_to_ground_tooltip"));
/*      */       
/*  964 */       if (!this.extendFoundationToGround && ImGui.checkbox("Apply Gravity", this.applyGravity)) {
/*  965 */         this.applyGravity = !this.applyGravity;
/*  966 */         this.settingsChanged = true;
/*      */       } 
/*      */     } 
/*      */     
/*  970 */     boolean canCreatePreset = (AxiomClient.hasPermission(AxiomPermission.CAN_EXPORT_BLOCKS) && !this.blueprints.isEmpty());
/*  971 */     if (canCreatePreset || this.presetWidget.getPresetCount() > 0) {
/*  972 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.presets"));
/*  973 */       this.presetWidget.displayImgui(this.settingsChanged, canCreatePreset);
/*      */     } 
/*      */     
/*  976 */     if (this.settingsChanged) {
/*  977 */       this.cachedSinglePlacementPreview = null;
/*      */     }
/*  979 */     this.settingsChanged = false;
/*      */     
/*  981 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.stamp.blueprints"));
/*      */     
/*  983 */     if (!AxiomClient.hasPermission(AxiomPermission.CAN_IMPORT_BLOCKS)) {
/*  984 */       ImGui.beginDisabled();
/*  985 */       ImGui.button(AxiomI18n.get("axiom.tool.stamp.add_blueprint"));
/*  986 */       ImGui.endDisabled();
/*  987 */       ImGuiHelper.tooltip("The server has disallowed the use of blueprints", 512);
/*  988 */     } else if (ImGui.button(AxiomI18n.get("axiom.tool.stamp.add_blueprint"))) {
/*  989 */       Predicate<Blueprint> callback = blueprint -> {
/*      */           if (!ToolManager.isToolActive() || ToolManager.getCurrentTool() != this) {
/*      */             return false;
/*      */           }
/*      */           
/*      */           addBlueprint((ClipboardObject)new ClipboardObject.FromBlueprint(blueprint));
/*      */           return true;
/*      */         };
/*  997 */       BlueprintBrowserWindow.open(callback, true);
/*      */     } 
/*      */     
/* 1000 */     ImGui.sameLine();
/*      */     
/* 1002 */     if (Clipboard.INSTANCE.isEmpty()) {
/* 1003 */       ImGui.beginDisabled();
/* 1004 */       ImGui.button("Add Clipboard");
/* 1005 */       ImGui.endDisabled();
/* 1006 */       ImGuiHelper.tooltip("Clipboard is empty", 512);
/* 1007 */     } else if (ImGui.button("Add Clipboard")) {
/* 1008 */       addBlueprint(Clipboard.INSTANCE.getClipboard());
/*      */     } 
/*      */     
/* 1011 */     ImGui.sameLine();
/*      */     
/* 1013 */     if (ImGui.button(AxiomI18n.get("axiom.editorui.window.clipboard.clear"))) {
/* 1014 */       this.blueprints.clear();
/* 1015 */       this.blueprintSettings.clear();
/* 1016 */       this.settingsChanged = true;
/*      */     } 
/*      */     
/* 1019 */     int removeIndex = -1;
/*      */     
/* 1021 */     for (int i = 0; i < Math.min(this.blueprintSettings.size(), this.blueprints.size()); i++) {
/* 1022 */       ClipboardObject blueprint = this.blueprints.get(i);
/* 1023 */       StampBlueprintConfig blueprintConfig = this.blueprintSettings.get(i);
/*      */       
/* 1025 */       ImGui.imageButton(blueprint.thumbnailTextureId(), 64.0F, 64.0F, 0.0F, 1.0F, 1.0F, 0.0F, 2);
/*      */ 
/*      */       
/* 1028 */       if (ImGui.isItemClicked(1)) {
/* 1029 */         ImGui.openPopup("##EditBlueprint" + i);
/*      */       }
/* 1031 */       if (ImGuiHelper.beginPopup("##EditBlueprint" + i)) {
/* 1032 */         if (ImGui.menuItem(AxiomI18n.get("axiom.tool.path.remove"))) {
/* 1033 */           removeIndex = i;
/*      */         }
/* 1035 */         if (ImGui.menuItem("Rotate Clockwise (X)")) {
/* 1036 */           this.blueprints.set(i, ClipboardObject.rotate(blueprint, class_2350.class_2351.field_11048, -1));
/*      */         }
/* 1038 */         if (ImGui.menuItem("Rotate Clockwise (Y)")) {
/* 1039 */           this.blueprints.set(i, ClipboardObject.rotate(blueprint, class_2350.class_2351.field_11052, -1));
/*      */         }
/* 1041 */         if (ImGui.menuItem("Rotate Clockwise (Z)")) {
/* 1042 */           this.blueprints.set(i, ClipboardObject.rotate(blueprint, class_2350.class_2351.field_11051, -1));
/*      */         }
/* 1044 */         if (ImGui.menuItem("Flip (X)")) {
/* 1045 */           this.blueprints.set(i, ClipboardObject.flip(blueprint, class_2350.class_2351.field_11048));
/*      */         }
/* 1047 */         if (ImGui.menuItem("Flip (Y)")) {
/* 1048 */           this.blueprints.set(i, ClipboardObject.flip(blueprint, class_2350.class_2351.field_11052));
/*      */         }
/* 1050 */         if (ImGui.menuItem("Flip (Z)")) {
/* 1051 */           this.blueprints.set(i, ClipboardObject.flip(blueprint, class_2350.class_2351.field_11051));
/*      */         }
/* 1053 */         ImGui.endPopup();
/*      */       } 
/*      */       
/* 1056 */       ImGui.sameLine();
/*      */       
/* 1058 */       ImGui.beginGroup();
/*      */       
/* 1060 */       String name = blueprint.name();
/* 1061 */       boolean blankName = name.isBlank();
/* 1062 */       String displayName = !blankName ? name : AxiomI18n.get("axiom.editorui.window.blueprint_browser.unnamed_blueprint");
/* 1063 */       String formattedCount = NumberFormat.getNumberInstance().format(blueprint.blockRegion().count());
/* 1064 */       String blockCount = AxiomI18n.get("axiom.editorui.window.clipboard.n_blocks", new Object[] { formattedCount });
/*      */       
/* 1066 */       ImGui.text(displayName + " (" + displayName + ")");
/*      */       
/* 1068 */       if (blueprintConfig.automaticOffset()[0]) {
/* 1069 */         if (ImGui.checkbox(AxiomI18n.get("axiom.tool.stamp.automatic_offset"), true)) {
/* 1070 */           blueprintConfig.automaticOffset()[0] = false;
/*      */           
/* 1072 */           class_2338 class_23381 = blueprint.blockRegion().min();
/* 1073 */           class_2338 class_23382 = blueprint.blockRegion().max();
/* 1074 */           if (class_23381 != null && class_23382 != null) {
/* 1075 */             Arrays.fill(blueprintConfig.offset(), 0);
/* 1076 */             switch (this.stampDirection[0]) { case 0:
/* 1077 */                 blueprintConfig.offset()[1] = (class_23381.method_10264() + class_23382.method_10264()) / 2 - class_23381.method_10264(); break;
/* 1078 */               case 1: blueprintConfig.offset()[1] = (class_23381.method_10264() + class_23382.method_10264()) / 2 - class_23382.method_10264(); break;
/* 1079 */               case 2: blueprintConfig.offset()[2] = (class_23381.method_10260() + class_23382.method_10260()) / 2 - class_23382.method_10260(); break;
/* 1080 */               case 4: blueprintConfig.offset()[2] = (class_23381.method_10260() + class_23382.method_10260()) / 2 - class_23381.method_10260(); break;
/* 1081 */               case 3: blueprintConfig.offset()[0] = (class_23381.method_10263() + class_23382.method_10263()) / 2 - class_23381.method_10263(); break;
/* 1082 */               case 5: blueprintConfig.offset()[0] = (class_23381.method_10263() + class_23382.method_10263()) / 2 - class_23382.method_10263(); break; }
/*      */           
/*      */           } 
/*      */         } 
/* 1086 */       } else if (ImGuiHelper.inputInt(AxiomI18n.get("axiom.tool.stamp.offset") + "##" + AxiomI18n.get("axiom.tool.stamp.offset"), blueprintConfig.offset(), true)) {
/* 1087 */         if (!blankName) {
/* 1088 */           this.savedOffsets.put(name, new class_2338(blueprintConfig.offset()[0], blueprintConfig
/* 1089 */                 .offset()[1], blueprintConfig.offset()[2]));
/*      */         }
/* 1091 */         this.settingsChanged = true;
/*      */       } 
/*      */       
/* 1094 */       ImGui.setNextItemWidth(ImGui.calcItemWidth() - (ImGui.getCursorPosX() - ImGui.getStyle().getWindowPaddingX()) * 2.0F / 3.0F);
/* 1095 */       this.settingsChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.stamp.chance") + "##" + AxiomI18n.get("axiom.tool.stamp.chance"), blueprintConfig
/* 1096 */           .chance(), 0.0F, 100.0F, "%.1f%%");
/*      */       
/* 1098 */       ImGui.endGroup();
/*      */     } 
/*      */     
/* 1101 */     if (removeIndex >= 0) {
/* 1102 */       this.blueprints.remove(removeIndex);
/* 1103 */       this.blueprintSettings.remove(removeIndex);
/* 1104 */       this.settingsChanged = true;
/*      */     } 
/*      */     
/* 1107 */     if (this.settingsChanged) {
/* 1108 */       this.cachedSinglePlacementPreview = null;
/*      */     }
/*      */   }
/*      */   
/*      */   private void addBlueprint(ClipboardObject blueprint) {
/* 1113 */     float newChance, total = 0.0F;
/* 1114 */     for (StampBlueprintConfig config : this.blueprintSettings) {
/* 1115 */       total += config.chance()[0];
/*      */     }
/*      */ 
/*      */     
/* 1119 */     if (total < 100.0F) {
/* 1120 */       newChance = 100.0F - total;
/*      */     } else {
/* 1122 */       float factor = this.blueprintSettings.size() / (this.blueprintSettings.size() + 1);
/* 1123 */       for (StampBlueprintConfig config : this.blueprintSettings) {
/* 1124 */         config.chance()[0] = config.chance()[0] * factor;
/*      */       }
/*      */       
/* 1127 */       newChance = 100.0F / (this.blueprintSettings.size() + 1);
/*      */     } 
/*      */     
/* 1130 */     int[] offset = new int[3];
/* 1131 */     boolean[] automaticOffset = { true };
/*      */     
/* 1133 */     String name = blueprint.name();
/* 1134 */     if (!name.isBlank() && this.savedOffsets.containsKey(name)) {
/* 1135 */       class_2338 savedOffset = this.savedOffsets.get(name);
/* 1136 */       offset[0] = savedOffset.method_10263();
/* 1137 */       offset[1] = savedOffset.method_10264();
/* 1138 */       offset[2] = savedOffset.method_10260();
/* 1139 */       automaticOffset[0] = false;
/*      */     } else {
/* 1141 */       class_2338 class_23381 = blueprint.blockRegion().min();
/* 1142 */       class_2338 class_23382 = blueprint.blockRegion().max();
/* 1143 */       if (class_23381 != null && class_23382 != null) {
/* 1144 */         switch (this.stampDirection[0]) { case 0:
/* 1145 */             offset[1] = (class_23381.method_10264() + class_23382.method_10264()) / 2 - class_23381.method_10264(); break;
/* 1146 */           case 1: offset[1] = (class_23381.method_10264() + class_23382.method_10264()) / 2 - class_23382.method_10264(); break;
/* 1147 */           case 2: offset[2] = (class_23381.method_10260() + class_23382.method_10260()) / 2 - class_23382.method_10260(); break;
/* 1148 */           case 4: offset[2] = (class_23381.method_10260() + class_23382.method_10260()) / 2 - class_23381.method_10260(); break;
/* 1149 */           case 3: offset[0] = (class_23381.method_10263() + class_23382.method_10263()) / 2 - class_23381.method_10263(); break;
/* 1150 */           case 5: offset[0] = (class_23381.method_10263() + class_23382.method_10263()) / 2 - class_23382.method_10263();
/*      */             break; }
/*      */       
/*      */       }
/*      */     } 
/* 1155 */     this.blueprints.add(blueprint);
/* 1156 */     this.blueprintSettings.add(new StampBlueprintConfig(automaticOffset, offset, new float[] { newChance }));
/* 1157 */     this.settingsChanged = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public String listenForEsc() {
/* 1162 */     if (!this.intermediatePlacements.isEmpty() && this.selectedGizmo)
/* 1163 */       return "Deselect Gizmo"; 
/* 1164 */     if (this.usingTool || !this.intermediatePlacements.isEmpty()) {
/* 1165 */       return AxiomI18n.get("axiom.widget.cancel");
/*      */     }
/* 1167 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean initiateAdjustment() {
/* 1172 */     return this.radiusAdjustment.initiateAdjustment(this.radius[0], -1);
/*      */   }
/*      */ 
/*      */   
/*      */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 1177 */     GenericRadiusAdjustment.Result result = this.radiusAdjustment.renderAdjustment(mouseX, mouseY, mouseDelta);
/* 1178 */     this.radius[0] = result.radius();
/* 1179 */     return result.mouseDelta();
/*      */   }
/*      */ 
/*      */   
/*      */   public String listenForEnter() {
/* 1184 */     if (!this.brushPlacements.isEmpty() || !this.intermediatePlacements.isEmpty()) {
/* 1185 */       return AxiomI18n.get("axiom.widget.confirm");
/*      */     }
/* 1187 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public String name() {
/* 1192 */     return AxiomI18n.get("axiom.tool.stamp");
/*      */   }
/*      */ 
/*      */   
/*      */   public void writeSettings(class_2487 tag) {
/* 1197 */     tag.method_10567("BrushShape", (byte)this.brushShape[0]);
/* 1198 */     tag.method_10569("BrushRadius", this.radius[0]);
/* 1199 */     tag.method_10569("PlaceMode", this.placeMode[0]);
/* 1200 */     tag.method_10569("StampDirection", this.stampDirection[0]);
/*      */     
/* 1202 */     tag.method_10548("BaseChance", this.baseChance[0]);
/* 1203 */     tag.method_10569("MinSpacingPercentage", this.minSpacingPercentage[0]);
/*      */     
/* 1205 */     tag.method_10556("RandomYaw", this.randomYaw);
/* 1206 */     tag.method_10556("RandomXZFlip", this.randomXZFlip);
/*      */     
/* 1208 */     tag.method_10569("MaskMode", this.maskMode[0]);
/*      */     
/* 1210 */     class_2499 blueprintsTag = new class_2499();
/* 1211 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 1212 */     for (int i = 0; i < this.blueprints.size(); i++) {
/* 1213 */       baos.reset();
/* 1214 */       ClipboardObject blueprint = this.blueprints.get(i);
/* 1215 */       StampBlueprintConfig blueprintConfig = this.blueprintSettings.get(i); try {
/*      */         class_1011 image;
/*      */         BlueprintHeader header;
/* 1218 */         class_2487 stampBlueprint = new class_2487();
/*      */ 
/*      */ 
/*      */         
/* 1222 */         if (blueprint instanceof ClipboardObject.FromBlueprint) { ClipboardObject.FromBlueprint fromBlueprint = (ClipboardObject.FromBlueprint)blueprint;
/* 1223 */           image = fromBlueprint.blueprint().thumbnail().getPixels();
/* 1224 */           header = fromBlueprint.blueprint().header(); }
/*      */         else
/* 1226 */         { if (blueprint instanceof ClipboardObject.Anonymous) { ClipboardObject.Anonymous anonymous = (ClipboardObject.Anonymous)blueprint;
/* 1227 */             image = (anonymous.texture == null) ? null : anonymous.texture.method_4525(); }
/*      */           else
/* 1229 */           { image = null; }
/*      */ 
/*      */           
/* 1232 */           header = new BlueprintHeader(blueprint.name(), "", new ArrayList(), 0.0F, 0.0F, false, blueprint.blockRegion().count(), blueprint.containsAir()); }
/*      */ 
/*      */         
/* 1235 */         boolean closeNativeImage = false;
/* 1236 */         if (image == null) {
/* 1237 */           image = new class_1011(96, 96, true);
/* 1238 */           closeNativeImage = true;
/*      */         } 
/*      */         
/* 1241 */         BlueprintIo.write(baos, header, image, blueprint
/* 1242 */             .blockRegion(), (Long2ObjectMap)new Long2ObjectOpenHashMap(), List.of());
/*      */         
/* 1244 */         stampBlueprint.method_10570("Blueprint", baos.toByteArray());
/* 1245 */         stampBlueprint.method_10556("AutomaticOffset", blueprintConfig.automaticOffset()[0]);
/* 1246 */         stampBlueprint.method_10569("OffsetX", blueprintConfig.offset()[0]);
/* 1247 */         stampBlueprint.method_10569("OffsetY", blueprintConfig.offset()[1]);
/* 1248 */         stampBlueprint.method_10569("OffsetZ", blueprintConfig.offset()[2]);
/* 1249 */         stampBlueprint.method_10548("Chance", blueprintConfig.chance()[0]);
/*      */         
/* 1251 */         blueprintsTag.add(stampBlueprint);
/*      */         
/* 1253 */         if (closeNativeImage) {
/* 1254 */           image.close();
/*      */         }
/* 1256 */       } catch (Exception e) {
/* 1257 */         e.printStackTrace();
/*      */       } 
/*      */     } 
/* 1260 */     tag.method_10566("Blueprints", (class_2520)blueprintsTag);
/*      */   }
/*      */   
/*      */   public void clearBlueprints() {
/* 1264 */     this.blueprints.clear();
/* 1265 */     this.blueprintSettings.clear();
/*      */   }
/*      */ 
/*      */   
/*      */   public void loadSettings(class_2487 tag) {
/* 1270 */     this.brushShape[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BrushShape", 0);
/* 1271 */     this.radius[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "BrushRadius", 4);
/* 1272 */     this.placeMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "PlaceMode", 0);
/* 1273 */     this.stampDirection[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "StampDirection", 0);
/*      */     
/* 1275 */     this.baseChance[0] = VersionUtilsNbt.helperCompoundTagGetFloatOr(tag, "BaseChance", 1.0F);
/* 1276 */     this.minSpacingPercentage[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "MinSpacingPercentage", 100);
/*      */     
/* 1278 */     this.randomYaw = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "RandomYaw", true);
/* 1279 */     this.randomXZFlip = VersionUtilsNbt.helperCompoundTagGetBooleanOr(tag, "RandomXZFlip", true);
/*      */     
/* 1281 */     this.maskMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "MaskMode", 0);
/*      */ 
/*      */     
/* 1284 */     clearBlueprints();
/*      */ 
/*      */     
/* 1287 */     if (AxiomClient.hasPermission(AxiomPermission.CAN_IMPORT_BLOCKS)) {
/* 1288 */       class_2499 blueprintsTag = NbtHelper.getList(tag, "Blueprints", 10);
/* 1289 */       for (class_2520 blueprintTag : blueprintsTag) {
/* 1290 */         class_2487 blueprint = (class_2487)blueprintTag;
/*      */         
/*      */         try {
/* 1293 */           byte[] blueprintData = VersionUtilsNbt.helperCompoundTagGetByteArray(blueprint, "Blueprint").orElse(null);
/* 1294 */           Blueprint fullBlueprint = BlueprintIo.readBlueprint(new ByteArrayInputStream(blueprintData));
/*      */ 
/*      */           
/* 1297 */           boolean[] automaticOffset = { VersionUtilsNbt.helperCompoundTagGetBooleanOr(blueprint, "AutomaticOffset", false) };
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1302 */           int[] offset = { VersionUtilsNbt.helperCompoundTagGetIntOr(blueprint, "OffsetX", 0), VersionUtilsNbt.helperCompoundTagGetIntOr(blueprint, "OffsetY", 0), VersionUtilsNbt.helperCompoundTagGetIntOr(blueprint, "OffsetZ", 0) };
/*      */           
/* 1304 */           float chance = VersionUtilsNbt.helperCompoundTagGetFloatOr(blueprint, "Chance", 0.0F);
/*      */           
/* 1306 */           this.blueprints.add(new ClipboardObject.FromBlueprint(fullBlueprint));
/* 1307 */           this.blueprintSettings.add(new StampBlueprintConfig(automaticOffset, offset, new float[] { chance }));
/* 1308 */         } catch (Exception e) {
/* 1309 */           e.printStackTrace();
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public char iconChar() {
/* 1317 */     return '';
/*      */   }
/*      */ 
/*      */   
/*      */   public String keybindId() {
/* 1322 */     return "stamp";
/*      */   }
/*      */ 
/*      */   
/*      */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 1327 */     return EnumSet.of(AxiomPermission.TOOL_STAMP, AxiomPermission.BUILD_SECTION);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\stamp\StampTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */