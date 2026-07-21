/*      */ package com.moulberry.axiom.tools.shape;
/*      */ import com.moulberry.axiom.RayCaster;
/*      */ import com.moulberry.axiom.UserAction;
/*      */ import com.moulberry.axiom.clipboard.Selection;
/*      */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*      */ import com.moulberry.axiom.collections.PositionSet;
/*      */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.editor.GenericRadiusAdjustment;
/*      */ import com.moulberry.axiom.editor.ImGuiHelper;
/*      */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*      */ import com.moulberry.axiom.gizmo.Gizmo;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.mask.MaskContext;
/*      */ import com.moulberry.axiom.mask.MaskElement;
/*      */ import com.moulberry.axiom.mask.elements.ConstantMaskElement;
/*      */ import com.moulberry.axiom.rasterization.ConeRasterization;
/*      */ import com.moulberry.axiom.rasterization.CuboidRasterization;
/*      */ import com.moulberry.axiom.rasterization.CylinderRasterization;
/*      */ import com.moulberry.axiom.rasterization.DodecahedronRasterization;
/*      */ import com.moulberry.axiom.rasterization.IcosahedronRasterization;
/*      */ import com.moulberry.axiom.rasterization.OctahedronRasterization;
/*      */ import com.moulberry.axiom.rasterization.PyramidRasterization;
/*      */ import com.moulberry.axiom.rasterization.SphereRasterization;
/*      */ import com.moulberry.axiom.rasterization.SupersphereRasterization;
/*      */ import com.moulberry.axiom.rasterization.TorusRasterization;
/*      */ import com.moulberry.axiom.render.ChunkRenderOverrider;
/*      */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*      */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*      */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import com.moulberry.axiom.utils.RegionHelper;
/*      */ import imgui.ImGui;
/*      */ import java.util.EnumSet;
/*      */ import net.minecraft.class_1937;
/*      */ import net.minecraft.class_2246;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2350;
/*      */ import net.minecraft.class_2382;
/*      */ import net.minecraft.class_241;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_287;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_3532;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_638;
/*      */ import net.minecraft.class_9801;
/*      */ import org.joml.Matrix4f;
/*      */ import org.joml.Quaternionf;
/*      */ import org.joml.Quaternionfc;
/*      */ import org.joml.Vector3d;
/*      */ import org.joml.Vector3f;
/*      */ import org.joml.Vector3i;
/*      */ 
/*      */ public class ShapeTool implements Tool {
/*   59 */   private final ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*   60 */   private Gizmo gizmo = null;
/*      */   
/*      */   private boolean cutout = false;
/*      */   private boolean recalculate = false;
/*   64 */   private class_2680 lastActiveBlock = null;
/*      */   
/*      */   private boolean maskWindowOpen = false;
/*      */   
/*      */   private boolean reorientPoint = false;
/*      */   
/*      */   private boolean usingRealCoordinates = false;
/*      */   private static final int SHAPE_CATEGORY_SOLID = 0;
/*      */   private static final int SHAPE_CATEGORY_PLANE = 1;
/*   73 */   private final int[] shapeCategory = new int[] { 0 };
/*      */   
/*      */   private static final int SHAPE_SOLID_SPHERE = 0;
/*      */   private static final int SHAPE_SOLID_CUBOID = 1;
/*      */   private static final int SHAPE_SOLID_OCTAHEDRON = 2;
/*      */   private static final int SHAPE_SOLID_SUPERSPHERE = 3;
/*      */   private static final int SHAPE_SOLID_CYLINDER = 4;
/*      */   private static final int SHAPE_SOLID_TUBE = 5;
/*      */   private static final int SHAPE_SOLID_CONE = 6;
/*      */   private static final int SHAPE_SOLID_PYRAMID = 7;
/*      */   private static final int SHAPE_SOLID_TORUS = 8;
/*      */   private static final int SHAPE_SOLID_DODECAHEDRON = 9;
/*      */   private static final int SHAPE_SOLID_ICOSAHEDRON = 10;
/*   86 */   private final int[] shapeSolid = new int[] { 0 };
/*      */   
/*      */   private static final int SHAPE_PLANE_DISK = 0;
/*      */   private static final int SHAPE_PLANE_PLANE = 1;
/*      */   private static final int SHAPE_PLANE_REGULAR_POLYGON = 2;
/*      */   private static final int SHAPE_PLANE_SUPERELLIPSE = 3;
/*      */   private static final int SHAPE_PLANE_ARCHIMEDEAN_SPIRAL = 4;
/*   93 */   private final int[] shapePlane = new int[] { 0 };
/*      */   
/*      */   private boolean separateXYZ = false;
/*      */   
/*   97 */   private final int[] sizeXYZ = new int[] { 5 };
/*   98 */   private final int[] sizeX = new int[] { 5 };
/*   99 */   private final int[] sizeY = new int[] { 5 };
/*  100 */   private final int[] sizeZ = new int[] { 5 };
/*  101 */   private final GenericRadiusAdjustment radiusAdjustment = new GenericRadiusAdjustment(64);
/*  102 */   private final float[] rotationX = new float[] { 0.0F };
/*  103 */   private final float[] rotationY = new float[] { 0.0F };
/*  104 */   private final float[] rotationZ = new float[] { 0.0F };
/*  105 */   private final Quaternionf rotationQuaternion = new Quaternionf();
/*      */   
/*      */   private boolean hollow = false;
/*      */   
/*      */   private boolean metaball = false;
/*  110 */   private final int[] metaballRange = new int[] { 8 };
/*  111 */   private final int[] polygonSides = new int[] { 3 };
/*  112 */   private final int[] thickness = new int[] { 1 };
/*      */   private boolean separateHV = false;
/*  114 */   private final int[] ringH = new int[] { 2 };
/*  115 */   private final int[] ringV = new int[] { 2 };
/*  116 */   private final float[] exponent = new float[] { 2.0F };
/*  117 */   private final float[] loops = new float[] { 5.0F };
/*  118 */   private final float[] coneRounding = new float[] { 0.0F };
/*      */   
/*      */   private boolean offsetWhenPlacing = true;
/*      */   
/*      */   private static final int GIZMO_SPACE_GLOBAL = 0;
/*      */   private static final int GIZMO_SPACE_LOCAL = 1;
/*  124 */   private final int[] gizmoSpace = new int[] { 0 };
/*      */   private static final int PIVOT_CENTER = 0;
/*      */   private static final int PIVOT_BASE = 1;
/*  127 */   private final int[] pivot = new int[] { 0 };
/*      */   private static final int PLACE_ROTATION_KEEP = 0;
/*      */   private static final int PLACE_ROTATION_AUTO = 1;
/*      */   private static final int PLACE_ROTATION_RESET = 2;
/*  131 */   private final int[] placeRotation = new int[] { 0 };
/*      */   
/*      */   private boolean keepExisting = false;
/*      */   
/*      */   private boolean extendToGround = false;
/*      */ 
/*      */   
/*      */   public void reset() {
/*  139 */     this.gizmo = null;
/*  140 */     this.chunkedBlockRegion.clear();
/*  141 */     this.recalculate = true;
/*      */     
/*  143 */     if (this.cutout) {
/*  144 */       ChunkRenderOverrider.INSTANCE.release("Shape Tool");
/*  145 */       this.cutout = false;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void markDirty() {
/*  150 */     this.recalculate = true;
/*      */   }
/*      */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*      */     RayCaster.RaycastResult result;
/*      */     UserAction.ScrollAmount scrollAmount;
/*  155 */     switch (action) {
/*      */       case field_11048:
/*  157 */         if (!this.chunkedBlockRegion.isEmpty() && this.gizmo != null) {
/*  158 */           pasteShape(false);
/*  159 */           reset();
/*  160 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*  162 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */       
/*      */       case field_11052:
/*  165 */         result = Tool.raycastBlock(false, true, true);
/*  166 */         if (result != null) {
/*  167 */           int placeRotationMode = getPlaceRotation();
/*  168 */           if (placeRotationMode == 2) {
/*  169 */             this.rotationZ[0] = 0.0F; this.rotationY[0] = 0.0F; this.rotationX[0] = 0.0F;
/*  170 */             this.rotationQuaternion.identity();
/*  171 */           } else if (placeRotationMode == 1) {
/*  172 */             setRotationAuto(result.blockPos());
/*      */           } 
/*      */           
/*  175 */           class_2338 blockPos = result.blockPos();
/*  176 */           if (this.offsetWhenPlacing) {
/*  177 */             blockPos = blockPos.method_10093(result.direction());
/*      */           }
/*      */           
/*  180 */           if (this.gizmo != null) {
/*  181 */             this.gizmo.moveTo(blockPos);
/*  182 */             this.gizmo.enableAxes = true;
/*      */           } else {
/*  184 */             this.gizmo = new Gizmo(blockPos);
/*      */           } 
/*  186 */           this.reorientPoint = true;
/*  187 */           this.recalculate = true;
/*      */         } 
/*  189 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case field_11051:
/*  192 */         if (this.gizmo != null && this.gizmo.leftClick()) {
/*  193 */           return UserAction.ActionResult.USED_STOP;
/*      */         }
/*      */         break;
/*      */       case null:
/*  197 */         if (this.gizmo != null && this.gizmo.enableAxes) {
/*  198 */           this.gizmo.enableAxes = false;
/*  199 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         break;
/*      */       case null:
/*  203 */         reset();
/*  204 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case null:
/*  207 */         scrollAmount = (UserAction.ScrollAmount)object;
/*  208 */         if (handleScroll(scrollAmount.scrollX(), scrollAmount.scrollY())) {
/*  209 */           return UserAction.ActionResult.USED_STOP;
/*      */         }
/*      */         break;
/*      */       case null:
/*  213 */         if (this.gizmo != null) {
/*  214 */           reset();
/*  215 */           return UserAction.ActionResult.USED_STOP;
/*      */         } 
/*      */         break;
/*      */     } 
/*  219 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */   
/*      */   public boolean handleScroll(int xScroll, int yScroll) {
/*  223 */     if (this.gizmo != null) {
/*  224 */       class_243 look = Tool.getLookDirection();
/*  225 */       this.gizmo.handleScroll(xScroll, yScroll, EditorUI.isCtrlOrCmdDown(), look);
/*  226 */       return true;
/*      */     } 
/*  228 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/*  233 */     Selection.render(camera, time, matrices, projection, 4);
/*      */     
/*  235 */     class_243 lookDirection = Tool.getLookDirection();
/*  236 */     boolean isLeftDown = Tool.isMouseDown(0);
/*  237 */     boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/*  238 */     boolean showGizmo = (!EditorUI.isActive() || !isCtrlDown);
/*  239 */     boolean renderGizmos = showGizmo;
/*      */     
/*  241 */     if (Tool.isMouseDown(1) && this.gizmo != null && this.gizmo.enableAxes && this.reorientPoint) {
/*  242 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, Tool.defaultIncludeFluids());
/*  243 */       if (result != null) {
/*  244 */         class_2338 blockPos = result.blockPos();
/*  245 */         if (this.offsetWhenPlacing) {
/*  246 */           blockPos = blockPos.method_10093(result.direction());
/*      */         }
/*      */         
/*  249 */         if (!this.gizmo.getTargetPosition().equals(blockPos)) {
/*      */           
/*  251 */           int placeRotationMode = getPlaceRotation();
/*  252 */           if (placeRotationMode == 2) {
/*  253 */             this.rotationZ[0] = 0.0F; this.rotationY[0] = 0.0F; this.rotationX[0] = 0.0F;
/*  254 */             this.rotationQuaternion.identity();
/*  255 */           } else if (placeRotationMode == 1) {
/*  256 */             setRotationAuto(result.blockPos());
/*      */           } 
/*      */ 
/*      */           
/*  260 */           this.gizmo.moveTo(blockPos);
/*  261 */           this.gizmo.enableAxes = true;
/*  262 */           this.recalculate = true;
/*      */         } 
/*      */       } 
/*      */     } else {
/*  266 */       this.reorientPoint = false;
/*      */     } 
/*      */     
/*  269 */     boolean hasGrabbedGizmo = false;
/*      */     
/*  271 */     if (this.gizmo != null) {
/*  272 */       this.gizmo.enableRotation = true;
/*  273 */       this.gizmo.rotationSnapRadians = 0.017453292F;
/*      */       
/*  275 */       if (getGizmoSpace() == 1) {
/*  276 */         this.gizmo.localRotation = (new Quaternionf((Quaternionfc)this.rotationQuaternion)).invert();
/*      */       } else {
/*  278 */         this.gizmo.localRotation = null;
/*      */       } 
/*      */       
/*  281 */       class_2338 before = this.gizmo.getTargetPosition();
/*      */       
/*  283 */       this.gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*      */       
/*  285 */       if (getGizmoSpace() == 0) {
/*  286 */         this.gizmo.setAxisDirections(((camera.method_19326()).field_1352 > this.gizmo.getTargetPosition().method_10263()), 
/*  287 */             ((camera.method_19326()).field_1351 > this.gizmo.getTargetPosition().method_10264()), 
/*  288 */             ((camera.method_19326()).field_1350 > this.gizmo.getTargetPosition().method_10260()));
/*      */       } else {
/*  290 */         this.gizmo.setAxisDirections(true, true, true);
/*      */       } 
/*      */       
/*  293 */       if (this.gizmo.isGrabbed()) {
/*  294 */         renderGizmos = true;
/*  295 */         hasGrabbedGizmo = true;
/*      */       } 
/*      */       
/*  298 */       Gizmo.GizmoRotation rotation = this.gizmo.popRotation();
/*  299 */       if (rotation != null) {
/*  300 */         performRotation(rotation.axis(), rotation.radians());
/*  301 */         this.recalculate = true;
/*      */       } 
/*      */       
/*  304 */       if (this.usingRealCoordinates && !this.gizmo.getTargetPosition().equals(before)) {
/*  305 */         this.recalculate = true;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  310 */     if (!hasGrabbedGizmo && this.gizmo == null) {
/*  311 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/*  312 */       if (result != null) {
/*  313 */         class_2338 blockPos = result.blockPos();
/*  314 */         if (this.offsetWhenPlacing) {
/*  315 */           blockPos = blockPos.method_10093(result.direction());
/*      */         }
/*  317 */         Tool.renderRaycastOverlay(blockPos, matrices, camera);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  322 */     if (Tool.getActiveBlock() != this.lastActiveBlock) {
/*  323 */       this.lastActiveBlock = Tool.getActiveBlock();
/*  324 */       this.recalculate = true;
/*      */     } 
/*      */     
/*  327 */     boolean maskWindowOpen = EditorWindowType.TOOL_MASKS.isOpen();
/*  328 */     if (this.maskWindowOpen != maskWindowOpen) {
/*  329 */       this.maskWindowOpen = maskWindowOpen;
/*  330 */       this.recalculate = true;
/*      */     } 
/*      */ 
/*      */     
/*  334 */     if (this.recalculate) {
/*  335 */       recalculate();
/*      */     }
/*      */     
/*  338 */     if (this.gizmo == null) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  343 */     float opacity = (float)Math.sin(((float)time / 1000000.0F / 50.0F / 8.0F));
/*  344 */     if (this.usingRealCoordinates) {
/*      */       
/*  346 */       this.chunkedBlockRegion.render(camera, class_243.field_1353, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*      */ 
/*      */ 
/*      */       
/*  350 */       renderShapeBounds(matrices, camera);
/*  351 */     } else if (this.gizmoSpace[0] == 1) {
/*  352 */       Quaternionf rotation; Gizmo.GizmoRotation gizmoRotation = this.gizmo.peekGizmoRotation();
/*      */ 
/*      */       
/*  355 */       if (gizmoRotation != null) {
/*  356 */         rotation = (new Quaternionf((Quaternionfc)this.rotationQuaternion)).invert();
/*  357 */         switch (gizmoRotation.axis()) { case field_11048:
/*  358 */             rotation.rotateX(gizmoRotation.radians()); break;
/*  359 */           case field_11052: rotation.rotateY(gizmoRotation.radians()); break;
/*  360 */           case field_11051: rotation.rotateZ(gizmoRotation.radians()); break; }
/*      */         
/*  362 */         rotation.mul((Quaternionfc)this.rotationQuaternion);
/*      */       } else {
/*  364 */         rotation = null;
/*      */       } 
/*      */       
/*  367 */       Vector3f offset = new Vector3f(-0.5F, -0.5F, -0.5F);
/*  368 */       if (rotation != null) rotation.transform(offset);
/*      */ 
/*      */       
/*  371 */       this.chunkedBlockRegion.render(camera, this.gizmo.getInterpPosition().method_1031(offset.x, offset.y, offset.z), rotation, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*      */ 
/*      */ 
/*      */       
/*  375 */       renderShapeBounds(matrices, camera);
/*      */     } else {
/*  377 */       Quaternionf rotation = this.gizmo.peekRotation();
/*      */       
/*  379 */       Vector3f offset = new Vector3f(-0.5F, -0.5F, -0.5F);
/*  380 */       if (rotation != null) rotation.transform(offset);
/*      */ 
/*      */       
/*  383 */       this.chunkedBlockRegion.render(camera, this.gizmo.getInterpPosition().method_1031(offset.x, offset.y, offset.z), rotation, matrices, projection, 0.75F + opacity * 0.25F, 0.3F - opacity * 0.2F);
/*      */ 
/*      */ 
/*      */       
/*  387 */       renderShapeBounds(matrices, camera);
/*      */     } 
/*      */ 
/*      */     
/*  391 */     if (renderGizmos && this.gizmo != null)
/*  392 */       this.gizmo.render(matrices, camera, isCtrlDown);  } private void renderShapeBounds(class_4587 matrices, class_4184 camera) { int diameterX; int diameterY;
/*      */     int diameterZ;
/*      */     Quaternionf rotation;
/*      */     class_243 center;
/*      */     class_2338 pivot;
/*  397 */     switch (this.shapeCategory[0]) {
/*      */       case 0:
/*  399 */         diameterX = this.sizeX[0];
/*  400 */         diameterY = this.sizeY[0];
/*  401 */         diameterZ = this.sizeZ[0];
/*      */         
/*  403 */         if (!this.separateXYZ) {
/*  404 */           diameterX = diameterY = diameterZ = this.sizeXYZ[0];
/*      */         }
/*      */ 
/*      */ 
/*      */         
/*  409 */         if (this.gizmoSpace[0] == 0) {
/*  410 */           rotation = this.gizmo.peekRotation();
/*  411 */         } else if (this.gizmoSpace[0] == 1) {
/*  412 */           Gizmo.GizmoRotation gizmoRotation = this.gizmo.peekGizmoRotation();
/*  413 */           if (gizmoRotation != null) {
/*  414 */             rotation = (new Quaternionf((Quaternionfc)this.rotationQuaternion)).invert();
/*  415 */             switch (gizmoRotation.axis()) { case field_11048:
/*  416 */                 rotation.rotateX(gizmoRotation.radians()); break;
/*  417 */               case field_11052: rotation.rotateY(gizmoRotation.radians()); break;
/*  418 */               case field_11051: rotation.rotateZ(gizmoRotation.radians()); break; }
/*      */             
/*  420 */             rotation.mul((Quaternionfc)this.rotationQuaternion);
/*      */           } else {
/*  422 */             rotation = null;
/*      */           } 
/*      */         } else {
/*  425 */           throw new UnsupportedOperationException();
/*      */         } 
/*      */ 
/*      */         
/*  429 */         center = this.gizmo.getInterpPosition();
/*  430 */         matrices.method_22903();
/*  431 */         matrices.method_22904(-(camera.method_19326()).field_1352 + center.field_1352 - 0.5D, -(camera.method_19326()).field_1351 + center.field_1351 - 0.5D, 
/*  432 */             -(camera.method_19326()).field_1350 + center.field_1350 - 0.5D);
/*  433 */         if (rotation != null) matrices.method_22907(rotation); 
/*  434 */         matrices.method_22907((new Quaternionf((Quaternionfc)this.rotationQuaternion)).invert());
/*      */         
/*  436 */         switch (this.shapeSolid[0]) { case 0: case 1: case 2:
/*      */           case 3:
/*      */           case 9:
/*      */           case 10:
/*  440 */             pivot = calculateRawPivot(diameterY);
/*  441 */             matrices.method_46416(pivot.method_10263(), pivot.method_10264(), pivot.method_10260());
/*  442 */             renderBoundingBox(matrices, diameterX, diameterY, diameterZ); break;
/*      */           case 4: case 5:
/*      */           case 6:
/*      */           case 7:
/*  446 */             pivot = calculateRawPivot(this.sizeY[0]);
/*  447 */             matrices.method_46416(pivot.method_10263(), pivot.method_10264(), pivot.method_10260());
/*  448 */             renderBoundingBox(matrices, diameterX, this.sizeY[0], diameterZ);
/*      */             break;
/*      */           case 8:
/*  451 */             pivot = calculateRawPivot(this.ringV[0]);
/*  452 */             matrices.method_46416(pivot.method_10263(), pivot.method_10264(), pivot.method_10260());
/*  453 */             renderBoundingBox(matrices, diameterX, this.ringV[0], diameterZ); break;
/*      */           default:
/*  455 */             throw new FaultyImplementationError(); }
/*      */ 
/*      */         
/*  458 */         matrices.method_22909();
/*      */         break;
/*      */     }  }
/*      */ 
/*      */   
/*      */   private void renderBoundingBox(class_4587 matrices, int sizeX, int sizeY, int sizeZ) {
/*  464 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*      */     
/*  466 */     float offsetX = 1.0F - sizeX / 2.0F % 1.0F;
/*  467 */     float offsetY = 1.0F - sizeY / 2.0F % 1.0F;
/*  468 */     float offsetZ = 1.0F - sizeZ / 2.0F % 1.0F;
/*      */     
/*  470 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*  471 */     RenderSystem.lineWidth(2.0F);
/*  472 */     Shapes.lineBox(matrices, (class_4588)bufferBuilder, -sizeX / 2.0F + offsetX, -sizeY / 2.0F + offsetY, -sizeZ / 2.0F + offsetZ, sizeX / 2.0F + offsetX, sizeY / 2.0F + offsetY, sizeZ / 2.0F + offsetZ, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F);
/*      */ 
/*      */ 
/*      */     
/*  476 */     class_9801 meshData = provider.build();
/*      */ 
/*      */     
/*  479 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 0.4F);
/*  480 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, false);
/*      */     
/*  482 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 0.1F);
/*  483 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_IGNORE_DEPTH, null, meshData, true);
/*  484 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*      */   }
/*      */   
/*      */   private void performRotation(class_2350.class_2351 axis, float radians) {
/*  488 */     Quaternionf rotation = new Quaternionf();
/*  489 */     rotation.rotateYXZ((float)Math.toRadians(this.rotationY[0]), (float)Math.toRadians(this.rotationX[0]), 
/*  490 */         (float)Math.toRadians(this.rotationZ[0]));
/*      */     
/*  492 */     if (getGizmoSpace() == 1) {
/*      */       
/*  494 */       switch (axis) { case field_11048:
/*  495 */           rotation.rotateLocalX(-radians); break;
/*  496 */         case field_11052: rotation.rotateLocalY(-radians); break;
/*  497 */         case field_11051: rotation.rotateLocalZ(-radians);
/*      */           break; }
/*      */     
/*      */     } else {
/*  501 */       switch (axis) { case field_11048:
/*  502 */           rotation.rotateX(-radians); break;
/*  503 */         case field_11052: rotation.rotateY(-radians); break;
/*  504 */         case field_11051: rotation.rotateZ(-radians);
/*      */           break; }
/*      */     
/*      */     } 
/*  508 */     Vector3f euler = rotation.getEulerAnglesYXZ(new Vector3f());
/*      */     
/*  510 */     this.rotationX[0] = (float)Math.round(Math.toDegrees(euler.x));
/*  511 */     this.rotationY[0] = (float)Math.round(Math.toDegrees(euler.y));
/*  512 */     this.rotationZ[0] = (float)Math.round(Math.toDegrees(euler.z));
/*      */ 
/*      */     
/*  515 */     this.rotationQuaternion.identity();
/*  516 */     this.rotationQuaternion.rotateYXZ((float)Math.toRadians(this.rotationY[0]), (float)Math.toRadians(this.rotationX[0]), 
/*  517 */         (float)Math.toRadians(this.rotationZ[0]));
/*      */   }
/*      */   
/*      */   public void pasteShape(boolean select) {
/*  521 */     recalculate();
/*      */     
/*  523 */     if (this.chunkedBlockRegion.isEmpty() || this.gizmo == null) {
/*      */       return;
/*      */     }
/*      */     
/*  527 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/*  528 */     if (this.extendToGround && class_638 != null) {
/*  529 */       class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  530 */       Position2ObjectMap<class_2680> newBlocks = new Position2ObjectMap(k -> new class_2680[4096]);
/*      */       
/*  532 */       class_2338 offset = this.usingRealCoordinates ? class_2338.field_10980 : this.gizmo.getTargetPosition();
/*      */       
/*  534 */       this.chunkedBlockRegion.forEachEntry((x, y, z, block) -> {
/*      */             if (block.method_26215()) {
/*      */               return;
/*      */             }
/*      */             
/*      */             int yo = 1;
/*      */             
/*      */             while (yo < 256 && this.chunkedBlockRegion.getBlockStateOrAir(x, y - yo, z).method_26215()) {
/*      */               class_2680 below = level.method_8320((class_2338)mutableBlockPos.method_10103(x + offset.method_10263(), y - yo + offset.method_10264(), z + offset.method_10260()));
/*      */               
/*      */               if (below.method_26204() == class_2246.field_10243 || !below.method_45474()) {
/*      */                 break;
/*      */               }
/*      */               
/*      */               newBlocks.put(x, y - yo, z, block);
/*      */               yo++;
/*      */             } 
/*      */           });
/*  552 */       Objects.requireNonNull(this.chunkedBlockRegion); newBlocks.forEachEntry(this.chunkedBlockRegion::addBlock);
/*      */     } 
/*      */     
/*  555 */     String countString = NumberFormat.getInstance().format(this.chunkedBlockRegion.count());
/*  556 */     String historyDescription = AxiomI18n.get("axiom.history_description.placed", new Object[] { countString });
/*  557 */     int modifiers = this.keepExisting ? HistoryEntry.MODIFIER_KEEP_EXISTING : 0;
/*      */     
/*  559 */     MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*  560 */     MaskElement maskElement = MaskManager.getDestMask();
/*  561 */     if (maskElement instanceof ConstantMaskElement) { ConstantMaskElement constantMaskElement = (ConstantMaskElement)maskElement;
/*  562 */       if (constantMaskElement.getConstant()) {
/*  563 */         if (this.usingRealCoordinates) {
/*  564 */           if (select) {
/*  565 */             PositionSet selection = new PositionSet();
/*  566 */             this.chunkedBlockRegion.forEachEntry((x, y, z, blockState) -> {
/*      */                   if (blockState.method_26215())
/*      */                     return;  selection.add(x, y, z);
/*      */                 });
/*  570 */             Selection.clearSelection();
/*  571 */             Selection.addSet(selection);
/*      */           } 
/*  573 */           RegionHelper.pushBlockRegionChange(this.chunkedBlockRegion, historyDescription, modifiers);
/*      */         } else {
/*  575 */           class_2338 offset = this.gizmo.getTargetPosition();
/*  576 */           if (select) {
/*  577 */             PositionSet selection = new PositionSet();
/*  578 */             this.chunkedBlockRegion.forEachEntry((x, y, z, blockState) -> {
/*      */                   if (blockState.method_26215())
/*      */                     return;  selection.add(x + offset.method_10263(), y + offset.method_10264(), z + offset.method_10260());
/*      */                 });
/*  582 */             Selection.clearSelection();
/*  583 */             Selection.addSet(selection);
/*      */           } 
/*  585 */           RegionHelper.pushBlockRegionChangeOffset(this.chunkedBlockRegion, offset, historyDescription, modifiers);
/*      */         } 
/*      */       } }
/*      */     else
/*  589 */     { ChunkedBlockRegion newChunkedBlockRegion = new ChunkedBlockRegion();
/*  590 */       PositionSet selection = select ? new PositionSet() : null;
/*  591 */       if (this.usingRealCoordinates) {
/*  592 */         this.chunkedBlockRegion.forEachEntry((x, y, z, block) -> {
/*      */               if (maskElement.test(maskContext.reset(), x, y, z)) {
/*      */                 newChunkedBlockRegion.addBlockWithoutDirty(x, y, z, block);
/*      */                 if (selection != null && !block.method_26215()) {
/*      */                   selection.add(x, y, z);
/*      */                 }
/*      */               } 
/*      */             });
/*      */       } else {
/*  601 */         class_2338 target = this.gizmo.getTargetPosition();
/*  602 */         int offsetX = target.method_10263();
/*  603 */         int offsetY = target.method_10264();
/*  604 */         int offsetZ = target.method_10260();
/*      */         
/*  606 */         this.chunkedBlockRegion.forEachEntry((x, y, z, block) -> {
/*      */               if (maskElement.test(maskContext.reset(), x + offsetX, y + offsetY, z + offsetZ)) {
/*      */                 newChunkedBlockRegion.addBlockWithoutDirty(x + offsetX, y + offsetY, z + offsetZ, block);
/*      */                 if (selection != null && !block.method_26215()) {
/*      */                   selection.add(offsetX, y + offsetY, z + offsetZ);
/*      */                 }
/*      */               } 
/*      */             });
/*      */       } 
/*  615 */       if (selection != null) {
/*  616 */         Selection.clearSelection();
/*  617 */         Selection.addSet(selection);
/*      */       } 
/*  619 */       RegionHelper.pushBlockRegionChange(newChunkedBlockRegion, historyDescription, modifiers); }
/*      */   
/*      */   } private void recalculate() {
/*      */     class_2338 center;
/*      */     int sizeX, diameterX, sizeZ, diameterY, diameterZ;
/*  624 */     this.recalculate = false;
/*      */     
/*  626 */     this.chunkedBlockRegion.clear();
/*  627 */     if (this.gizmo == null) {
/*  628 */       if (this.cutout) {
/*  629 */         ChunkRenderOverrider.INSTANCE.release("Shape Tool");
/*  630 */         this.cutout = false;
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/*  635 */     class_2680 block = Tool.getActiveBlock();
/*      */     
/*  637 */     switch (this.shapeCategory[0]) {
/*      */       case 0:
/*  639 */         center = this.gizmo.getTargetPosition();
/*      */         
/*  641 */         diameterX = this.sizeX[0];
/*  642 */         diameterY = this.sizeY[0];
/*  643 */         diameterZ = this.sizeZ[0];
/*      */         
/*  645 */         if (!this.separateXYZ) {
/*  646 */           diameterX = diameterY = diameterZ = this.sizeXYZ[0];
/*      */         }
/*      */         
/*  649 */         switch (this.shapeSolid[0]) {
/*      */           case 0:
/*  651 */             if (this.metaball) {
/*  652 */               SphereRasterization.sphereMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  653 */                   .method_10081((class_2382)calculatePivot(diameterY)), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  656 */             SphereRasterization.sphere(this.chunkedBlockRegion, block, calculatePivot(diameterY), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 1:
/*  661 */             if (this.metaball) {
/*  662 */               CuboidRasterization.cuboidMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  663 */                   .method_10081((class_2382)calculatePivot(diameterY)), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  666 */             CuboidRasterization.cuboid(this.chunkedBlockRegion, block, calculatePivot(diameterY), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 2:
/*  671 */             if (this.metaball) {
/*  672 */               OctahedronRasterization.octahedronMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  673 */                   .method_10081((class_2382)calculatePivot(diameterY)), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  676 */             OctahedronRasterization.octahedron(this.chunkedBlockRegion, block, calculatePivot(diameterY), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 3:
/*  681 */             if (this.metaball) {
/*  682 */               SupersphereRasterization.supersphereMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  683 */                   .method_10081((class_2382)calculatePivot(diameterY)), diameterX, diameterY, diameterZ, this.hollow, this.exponent[0], this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  686 */             SupersphereRasterization.supersphere(this.chunkedBlockRegion, block, calculatePivot(diameterY), diameterX, diameterY, diameterZ, this.hollow, this.exponent[0], this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 4:
/*  691 */             if (this.metaball) {
/*  692 */               CylinderRasterization.cylinderMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  693 */                   .method_10081((class_2382)calculatePivot(this.sizeY[0])), diameterX, this.sizeY[0], diameterZ, this.hollow, this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  696 */             CylinderRasterization.cylinder(this.chunkedBlockRegion, block, calculatePivot(this.sizeY[0]), diameterX, this.sizeY[0], diameterZ, this.hollow, this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 5:
/*  701 */             if (this.metaball) {
/*  702 */               TubeRasterization.tubeMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  703 */                   .method_10081((class_2382)calculatePivot(this.sizeY[0])), diameterX, this.sizeY[0], diameterZ, this.hollow, this.thickness[0], this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  706 */             TubeRasterization.tube(this.chunkedBlockRegion, block, calculatePivot(this.sizeY[0]), diameterX, this.sizeY[0], diameterZ, this.hollow, this.thickness[0], this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 6:
/*  711 */             if (this.metaball) {
/*  712 */               ConeRasterization.coneMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  713 */                   .method_10081((class_2382)calculatePivot(this.sizeY[0])), diameterX, this.sizeY[0], diameterZ, this.hollow, this.coneRounding[0], this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  716 */             ConeRasterization.cone(this.chunkedBlockRegion, block, calculatePivot(this.sizeY[0]), diameterX, this.sizeY[0], diameterZ, this.hollow, this.coneRounding[0], this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 7:
/*  721 */             if (this.metaball) {
/*  722 */               PyramidRasterization.pyramidMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  723 */                   .method_10081((class_2382)calculatePivot(this.sizeY[0])), diameterX, this.sizeY[0], diameterZ, this.hollow, this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  726 */             PyramidRasterization.pyramid(this.chunkedBlockRegion, block, calculatePivot(this.sizeY[0]), diameterX, this.sizeY[0], diameterZ, this.hollow, this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 8:
/*  731 */             if (this.metaball) {
/*  732 */               TorusRasterization.torusMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  733 */                   .method_10081((class_2382)calculatePivot(this.ringV[0])), diameterX, diameterZ, this.hollow, this.ringH[0], this.ringV[0], this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  736 */             TorusRasterization.torus(this.chunkedBlockRegion, block, calculatePivot(this.ringV[0]), diameterX, diameterZ, this.hollow, this.ringH[0], this.ringV[0], this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 9:
/*  741 */             if (this.metaball) {
/*  742 */               DodecahedronRasterization.dodhecahedronMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  743 */                   .method_10081((class_2382)calculatePivot(diameterY)), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  746 */             DodecahedronRasterization.dodhecahedron(this.chunkedBlockRegion, block, calculatePivot(diameterY), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */             break;
/*      */ 
/*      */           
/*      */           case 10:
/*  751 */             if (this.metaball) {
/*  752 */               IcosahedronRasterization.icosahedronMetaball(this.chunkedBlockRegion, this.metaballRange[0] * 2, block, center
/*  753 */                   .method_10081((class_2382)calculatePivot(diameterY)), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */               break;
/*      */             } 
/*  756 */             IcosahedronRasterization.icosahedron(this.chunkedBlockRegion, block, calculatePivot(diameterY), diameterX, diameterY, diameterZ, this.hollow, this.rotationQuaternion);
/*      */             break;
/*      */         } 
/*      */         
/*  760 */         throw new FaultyImplementationError();
/*      */ 
/*      */       
/*      */       case 1:
/*  764 */         sizeX = this.sizeX[0];
/*  765 */         sizeZ = this.sizeZ[0];
/*      */         
/*  767 */         if (!this.separateXYZ) {
/*  768 */           sizeX = sizeZ = this.sizeXYZ[0];
/*      */         }
/*      */         
/*  771 */         switch (this.shapePlane[0]) {
/*      */           case 0:
/*  773 */             DiskRasterization.disk(new Vector3i(0, 0, 0), sizeX, sizeZ, this.hollow, this.rotationQuaternion, (x, y, z) -> this.chunkedBlockRegion.addBlock(x, y, z, block));
/*      */             break;
/*      */           
/*      */           case 1:
/*  777 */             PlaneRasterization.plane(new Vector3i(0, 0, 0), sizeX, sizeZ, this.hollow, this.rotationQuaternion, (x, y, z) -> this.chunkedBlockRegion.addBlock(x, y, z, block));
/*      */             break;
/*      */           
/*      */           case 2:
/*  781 */             RegularPolygonRasterization.regularPolygon(new Vector3i(0, 0, 0), sizeX, sizeZ, this.hollow, this.polygonSides[0], this.rotationQuaternion, (x, y, z) -> this.chunkedBlockRegion.addBlock(x, y, z, block));
/*      */             break;
/*      */           
/*      */           case 3:
/*  785 */             SuperellipseRasterization.superellipse(new Vector3i(0, 0, 0), sizeX, sizeZ, this.hollow, this.exponent[0], this.rotationQuaternion, (x, y, z) -> this.chunkedBlockRegion.addBlock(x, y, z, block));
/*      */             break;
/*      */           
/*      */           case 4:
/*  789 */             SpiralRasterization.archimedean(new Vector3i(0, 0, 0), sizeX, sizeZ, this.loops[0], this.rotationQuaternion, (x, y, z) -> this.chunkedBlockRegion.addBlock(x, y, z, block));
/*      */             break;
/*      */         } 
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void displayImguiOptions() {
/*  799 */     this.usingRealCoordinates = true;
/*      */     
/*  801 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape"));
/*      */     
/*  803 */     boolean changed = ImGuiHelper.combo(AxiomI18n.get("axiom.tool.shape.shape_category"), this.shapeCategory, new String[] {
/*  804 */           AxiomI18n.get("axiom.tool.shape.shape_category.solid"), 
/*  805 */           AxiomI18n.get("axiom.tool.shape.shape_category.flat")
/*      */         });
/*      */     
/*  808 */     switch (this.shapeCategory[0]) {
/*      */       case 0:
/*  810 */         changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.shape"), this.shapeSolid, new String[] { 
/*  811 */               AxiomI18n.get("axiom.tool.shape.sphere"), 
/*  812 */               AxiomI18n.get("axiom.tool.shape.cuboid"), 
/*  813 */               AxiomI18n.get("axiom.tool.shape.octahedron"), 
/*  814 */               AxiomI18n.get("axiom.tool.shape.supersphere"), 
/*  815 */               AxiomI18n.get("axiom.tool.shape.cylinder"), 
/*  816 */               AxiomI18n.get("axiom.tool.shape.tube"), 
/*  817 */               AxiomI18n.get("axiom.tool.shape.cone"), 
/*  818 */               AxiomI18n.get("axiom.tool.shape.pyramid"), 
/*  819 */               AxiomI18n.get("axiom.tool.shape.torus"), 
/*  820 */               AxiomI18n.get("axiom.tool.shape.dodecahedron"), 
/*  821 */               AxiomI18n.get("axiom.tool.shape.icosahedron") });
/*      */         
/*  823 */         switch (this.shapeSolid[0]) { case 0: case 9:
/*      */           case 10:
/*  825 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  826 */             changed |= displayDiameterXYZ(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  827 */             changed |= displayGenericShape(true, true);
/*  828 */             this.usingRealCoordinates = this.metaball; break;
/*      */           case 1:
/*      */           case 2:
/*  831 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  832 */             changed |= displayDiameterXYZ(AxiomI18n.get("axiom.tool.shape.width"));
/*  833 */             changed |= displayGenericShape(true, true);
/*  834 */             this.usingRealCoordinates = this.metaball;
/*      */             break;
/*      */           case 3:
/*  837 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.supersphere"));
/*  838 */             changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.shape.supersphere.exponent"), this.exponent, 0.5F, 20.0F, "%.2f", 32);
/*      */             
/*  840 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  841 */             changed |= displayDiameterXYZ(AxiomI18n.get("axiom.tool.shape.width"));
/*  842 */             changed |= displayGenericShape(true, true);
/*  843 */             this.usingRealCoordinates = this.metaball;
/*      */             break;
/*      */           case 4:
/*  846 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  847 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  848 */             changed |= displayHeight();
/*  849 */             changed |= displayGenericShape(true, true);
/*  850 */             this.usingRealCoordinates = this.metaball;
/*      */             break;
/*      */           case 6:
/*  853 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.cone"));
/*  854 */             changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.shape.cone.rounding"), this.coneRounding, 0.0F, 1.0F);
/*  855 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  856 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  857 */             changed |= displayHeight();
/*  858 */             changed |= displayGenericShape(true, true);
/*  859 */             this.usingRealCoordinates = this.metaball;
/*      */             break;
/*      */           case 5:
/*  862 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.tube"));
/*  863 */             changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.shape.tube.thickness"), this.thickness, 1, 64);
/*  864 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  865 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  866 */             changed |= displayHeight();
/*  867 */             changed |= displayGenericShape(true, true);
/*  868 */             this.usingRealCoordinates = this.metaball;
/*      */             break;
/*      */           case 7:
/*  871 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  872 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.width"));
/*  873 */             changed |= displayHeight();
/*  874 */             changed |= displayGenericShape(true, true);
/*  875 */             this.usingRealCoordinates = this.metaball;
/*      */             break;
/*      */           case 8:
/*  878 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.torus.outer"));
/*  879 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  880 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.torus.ring"));
/*  881 */             changed |= displayRingHV(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  882 */             changed |= displayGenericShape(true, true);
/*  883 */             this.usingRealCoordinates = this.metaball; break; }
/*      */         
/*  885 */         throw new FaultyImplementationError();
/*      */ 
/*      */       
/*      */       case 1:
/*  889 */         changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.shape"), this.shapePlane, new String[] {
/*  890 */               AxiomI18n.get("axiom.tool.shape.disk"), 
/*  891 */               AxiomI18n.get("axiom.tool.shape.plane"), 
/*  892 */               AxiomI18n.get("axiom.tool.shape.regular_polygon"), 
/*  893 */               AxiomI18n.get("axiom.tool.shape.superellipse"), 
/*  894 */               AxiomI18n.get("axiom.tool.shape.archimedean_spiral")
/*      */             });
/*  896 */         switch (this.shapePlane[0]) {
/*      */           case 0:
/*  898 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  899 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  900 */             changed |= displayGenericShape(true, false);
/*      */             break;
/*      */           case 1:
/*  903 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  904 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.width"));
/*  905 */             changed |= displayGenericShape(true, false);
/*      */             break;
/*      */           case 2:
/*  908 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.regular_polygon"));
/*  909 */             changed |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.shape.regular_polygon.sides"), this.polygonSides, 3, 9);
/*  910 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  911 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.width"));
/*  912 */             changed |= displayGenericShape(true, false);
/*      */             break;
/*      */           case 3:
/*  915 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.superellipse"));
/*  916 */             changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.shape.supersphere.exponent"), this.exponent, 0.5F, 20.0F, "%.2f", 32);
/*      */             
/*  918 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  919 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  920 */             changed |= displayGenericShape(true, false);
/*      */             break;
/*      */           case 4:
/*  923 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.archimedean_spiral"));
/*  924 */             changed |= ImGui.sliderFloat(AxiomI18n.get("axiom.tool.shape.archimedean_spiral.loops"), this.loops, 0.1F, 20.0F);
/*  925 */             ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.widget.options"));
/*  926 */             changed |= displayDiameterXZ(AxiomI18n.get("axiom.tool.shape.diameter"));
/*  927 */             changed |= displayGenericShape(false, false);
/*      */             break;
/*      */         } 
/*  930 */         this.usingRealCoordinates = false; break;
/*      */       default:
/*  932 */         throw new FaultyImplementationError();
/*      */     } 
/*      */     
/*  935 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.placement_options"));
/*  936 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.shape.offset_when_placing"), this.offsetWhenPlacing)) {
/*  937 */       this.offsetWhenPlacing = !this.offsetWhenPlacing;
/*  938 */       changed = true;
/*      */     } 
/*  940 */     changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.shape.gizmo_space"), this.gizmoSpace, new String[] {
/*  941 */           AxiomI18n.get("axiom.tool.shape.gizmo_space.global"), 
/*  942 */           AxiomI18n.get("axiom.tool.shape.gizmo_space.local")
/*      */         });
/*  944 */     if (this.shapeCategory[0] != 1) {
/*  945 */       changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.shape.pivot"), this.pivot, new String[] {
/*  946 */             AxiomI18n.get("axiom.tool.shape.pivot.center"), 
/*  947 */             AxiomI18n.get("axiom.tool.shape.pivot.base")
/*      */           });
/*      */     }
/*  950 */     changed |= ImGuiHelper.combo(AxiomI18n.get("axiom.tool.shape.rotation"), this.placeRotation, new String[] {
/*  951 */           AxiomI18n.get("axiom.tool.shape.rotation.keep"), 
/*  952 */           AxiomI18n.get("axiom.tool.shape.rotation.auto"), 
/*  953 */           AxiomI18n.get("axiom.tool.shape.rotation.reset")
/*      */         });
/*      */     
/*  956 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.paste_options"));
/*  957 */     if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.clipboard.placement_options.keep_existing"), this.keepExisting)) {
/*  958 */       this.keepExisting = !this.keepExisting;
/*  959 */       changed = true;
/*      */     } 
/*  961 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.path.extend_to_ground"), this.extendToGround)) {
/*  962 */       this.extendToGround = !this.extendToGround;
/*      */     }
/*      */     
/*  965 */     if (ImGui.button("Paste Copy")) {
/*  966 */       pasteShape(false);
/*      */     }
/*  968 */     if (ImGui.button("Paste and Select")) {
/*  969 */       pasteShape(true);
/*  970 */       reset();
/*      */     } 
/*      */     
/*  973 */     if (changed) {
/*  974 */       this.recalculate = true;
/*      */     }
/*      */   }
/*      */   
/*      */   private boolean displayDiameterXYZ(String diameterTerm) {
/*  979 */     boolean settingsChanged = false;
/*      */     
/*  981 */     if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.create_shape.separate_xyz") + "##SeparateXYZ", this.separateXYZ)) {
/*  982 */       this.separateXYZ = !this.separateXYZ;
/*  983 */       if (this.separateXYZ) {
/*  984 */         this.sizeX[0] = this.sizeXYZ[0];
/*  985 */         this.sizeY[0] = this.sizeXYZ[0];
/*  986 */         this.sizeZ[0] = this.sizeXYZ[0];
/*      */       } else {
/*  988 */         this.sizeXYZ[0] = Math.round(this.sizeX[0] / 3.0F + this.sizeY[0] / 3.0F + this.sizeZ[0] / 3.0F);
/*      */       } 
/*      */       
/*  991 */       settingsChanged = true;
/*      */     } 
/*      */     
/*  994 */     if (this.separateXYZ) {
/*  995 */       settingsChanged |= ImGui.sliderInt(diameterTerm + " X##SizeX", this.sizeX, 1, 64);
/*  996 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*  997 */       settingsChanged |= ImGui.sliderInt(diameterTerm + " Y##SizeY", this.sizeY, 1, 64);
/*  998 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*  999 */       settingsChanged |= ImGui.sliderInt(diameterTerm + " Z##SizeZ", this.sizeZ, 1, 64);
/* 1000 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*      */       
/* 1002 */       this.sizeXYZ[0] = Math.round(this.sizeX[0] / 3.0F + this.sizeY[0] / 3.0F + this.sizeZ[0] / 3.0F);
/*      */     } else {
/* 1004 */       settingsChanged |= ImGui.sliderInt(diameterTerm + "##Size", this.sizeXYZ, 1, 64);
/* 1005 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*      */       
/* 1007 */       this.sizeX[0] = this.sizeXYZ[0];
/* 1008 */       this.sizeY[0] = this.sizeXYZ[0];
/* 1009 */       this.sizeZ[0] = this.sizeXYZ[0];
/*      */     } 
/*      */     
/* 1012 */     return settingsChanged;
/*      */   }
/*      */   
/*      */   private boolean displayDiameterXZ(String diameterTerm) {
/* 1016 */     boolean settingsChanged = false;
/*      */     
/* 1018 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.shape.separate_xz"), this.separateXYZ)) {
/* 1019 */       this.separateXYZ = !this.separateXYZ;
/* 1020 */       if (this.separateXYZ) {
/* 1021 */         this.sizeX[0] = this.sizeXYZ[0];
/* 1022 */         this.sizeZ[0] = this.sizeXYZ[0];
/*      */       } else {
/* 1024 */         this.sizeXYZ[0] = Math.round(this.sizeX[0] / 2.0F + this.sizeZ[0] / 2.0F);
/*      */       } 
/*      */       
/* 1027 */       settingsChanged = true;
/*      */     } 
/*      */     
/* 1030 */     if (this.separateXYZ) {
/* 1031 */       settingsChanged |= ImGui.sliderInt(diameterTerm + " X##SizeX", this.sizeX, 1, 64);
/* 1032 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/* 1033 */       settingsChanged |= ImGui.sliderInt(diameterTerm + " Z##SizeZ", this.sizeZ, 1, 64);
/* 1034 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*      */       
/* 1036 */       this.sizeXYZ[0] = Math.round(this.sizeX[0] / 2.0F + this.sizeZ[0] / 2.0F);
/*      */     } else {
/* 1038 */       settingsChanged |= ImGui.sliderInt(diameterTerm + "##Size", this.sizeXYZ, 1, 64);
/* 1039 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*      */       
/* 1041 */       this.sizeX[0] = this.sizeXYZ[0];
/* 1042 */       this.sizeZ[0] = this.sizeXYZ[0];
/*      */     } 
/*      */     
/* 1045 */     return settingsChanged;
/*      */   }
/*      */   
/*      */   private boolean displayRingHV(String diameterTerm) {
/* 1049 */     boolean settingsChanged = false;
/*      */     
/* 1051 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.shape.separate_hv"), this.separateHV)) {
/* 1052 */       this.separateHV = !this.separateHV;
/* 1053 */       settingsChanged = true;
/*      */     } 
/*      */     
/* 1056 */     if (this.separateHV) {
/* 1057 */       settingsChanged |= ImGui.sliderInt(diameterTerm + " H##RingH", this.ringH, 1, 64);
/* 1058 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/* 1059 */       settingsChanged |= ImGui.sliderInt(diameterTerm + " V##RingV", this.ringV, 1, 64);
/* 1060 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*      */     } else {
/* 1062 */       settingsChanged |= ImGui.sliderInt(diameterTerm + "##RingHV", this.ringH, 1, 64);
/* 1063 */       ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/*      */       
/* 1065 */       this.ringV[0] = this.ringH[0];
/*      */     } 
/*      */     
/* 1068 */     return settingsChanged;
/*      */   }
/*      */   
/*      */   private boolean displayHeight() {
/* 1072 */     boolean settingsChanged = ImGui.sliderInt(AxiomI18n.get("axiom.tool.shape.height") + "##SizeY", this.sizeY, 1, 64);
/* 1073 */     ImGuiHelper.tooltip(AxiomI18n.get("axiom.widget.ctrl_click_hint"));
/* 1074 */     return settingsChanged;
/*      */   }
/*      */   
/*      */   private boolean displayGenericShape(boolean hollow, boolean metaball) {
/* 1078 */     boolean settingsChanged = displayAdvancedRotation();
/* 1079 */     if (hollow || metaball) {
/* 1080 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.shape.modifiers"));
/* 1081 */       if (hollow) {
/* 1082 */         settingsChanged |= displayHollow();
/*      */       }
/* 1084 */       if (metaball) {
/* 1085 */         settingsChanged |= displayMetaball();
/*      */       }
/*      */     } 
/* 1088 */     return settingsChanged;
/*      */   }
/*      */   
/*      */   private boolean displayHollow() {
/* 1092 */     if (ImGui.checkbox(AxiomI18n.get("axiom.editorui.window.create_shape.hollow") + "##Hollow", this.hollow)) {
/* 1093 */       this.hollow = !this.hollow;
/* 1094 */       return true;
/*      */     } 
/* 1096 */     return false;
/*      */   }
/*      */   
/*      */   private boolean displayMetaball() {
/* 1100 */     boolean settingsChanged = false;
/*      */     
/* 1102 */     if (ImGui.checkbox(AxiomI18n.get("axiom.tool.shape.metaball") + "##Metaball", this.metaball)) {
/* 1103 */       this.metaball = !this.metaball;
/* 1104 */       settingsChanged = true;
/*      */     } 
/* 1106 */     if (this.metaball) {
/* 1107 */       settingsChanged |= ImGui.sliderInt(AxiomI18n.get("axiom.tool.shape.metaball_range"), this.metaballRange, 2, 16);
/*      */     }
/*      */     
/* 1110 */     return settingsChanged;
/*      */   }
/*      */   
/*      */   private boolean displayAdvancedRotation() {
/* 1114 */     boolean settingsChanged = false;
/*      */     
/* 1116 */     if (ImGui.collapsingHeader("Rotation##AdvancedRotation")) {
/* 1117 */       ImGui.indent(8.0F * EditorUI.getUiScale());
/* 1118 */       if (ImGui.button(AxiomI18n.get("axiom.tool.shape.reset_rotation"), ImGui.calcItemWidth(), 0.0F)) {
/* 1119 */         this.rotationX[0] = 0.0F;
/* 1120 */         this.rotationY[0] = 0.0F;
/* 1121 */         this.rotationZ[0] = 0.0F;
/* 1122 */         settingsChanged = true;
/*      */       } 
/* 1124 */       settingsChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.editorui.window.create_shape.yaw") + "##Yaw", this.rotationY, -180.0F, 180.0F, "%.2f°");
/*      */       
/* 1126 */       settingsChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.editorui.window.create_shape.pitch") + "##Pitch", this.rotationX, -180.0F, 180.0F, "%.2f°");
/*      */       
/* 1128 */       settingsChanged |= ImGui.sliderFloat(AxiomI18n.get("axiom.editorui.window.create_shape.roll") + "##Roll", this.rotationZ, -180.0F, 180.0F, "%.2f°");
/*      */       
/* 1130 */       ImGui.unindent(8.0F * EditorUI.getUiScale());
/*      */     } 
/*      */     
/* 1133 */     if (settingsChanged) {
/* 1134 */       this.rotationQuaternion.identity();
/* 1135 */       this.rotationQuaternion.rotateYXZ((float)Math.toRadians(this.rotationY[0]), (float)Math.toRadians(this.rotationX[0]), 
/* 1136 */           (float)Math.toRadians(this.rotationZ[0]));
/*      */     } 
/*      */     
/* 1139 */     return settingsChanged;
/*      */   }
/*      */   
/*      */   private int getGizmoSpace() {
/* 1143 */     return this.gizmoSpace[0];
/*      */   }
/*      */   
/*      */   private int getPivot() {
/* 1147 */     if (this.shapeCategory[0] != 0) {
/* 1148 */       return 0;
/*      */     }
/* 1150 */     return this.pivot[0];
/*      */   }
/*      */   
/*      */   private class_2338 calculateRawPivot(int height) {
/* 1154 */     int pivot = getPivot();
/* 1155 */     if (pivot == 0)
/* 1156 */       return class_2338.field_10980; 
/* 1157 */     if (pivot == 1) {
/* 1158 */       return new class_2338(0, (int)Math.floor(((height - 1) / 2.0F)), 0);
/*      */     }
/* 1160 */     throw new FaultyImplementationError();
/*      */   }
/*      */ 
/*      */   
/*      */   private class_2338 calculatePivot(int height) {
/* 1165 */     int pivot = getPivot();
/* 1166 */     if (pivot == 0)
/* 1167 */       return class_2338.field_10980; 
/* 1168 */     if (pivot == 1) {
/* 1169 */       Vector3d vector = new Vector3d(0.0D, Math.floor(((height - 1) / 2.0F)), 0.0D);
/* 1170 */       this.rotationQuaternion.transformInverse(vector);
/* 1171 */       return class_2338.method_49637(vector.x + 0.5D, vector.y + 0.5D, vector.z + 0.5D);
/*      */     } 
/* 1173 */     throw new FaultyImplementationError();
/*      */   }
/*      */ 
/*      */   
/*      */   private int getPlaceRotation() {
/* 1178 */     return this.placeRotation[0];
/*      */   }
/*      */ 
/*      */   
/*      */   private void setRotationAuto(class_2338 at) {
/* 1183 */     this.rotationZ[0] = 0.0F; this.rotationY[0] = 0.0F; this.rotationX[0] = 0.0F;
/* 1184 */     this.rotationQuaternion.identity();
/*      */     
/* 1186 */     float offsetX = 0.0F;
/* 1187 */     float offsetY = 0.0F;
/* 1188 */     float offsetZ = 0.0F;
/*      */     
/* 1190 */     int checkRadiusSq = 12;
/* 1191 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*      */     
/* 1193 */     class_638 world = (class_310.method_1551()).field_1687;
/* 1194 */     if (world == null) {
/*      */       return;
/*      */     }
/*      */     
/* 1198 */     int x = at.method_10263();
/* 1199 */     int y = at.method_10264();
/* 1200 */     int z = at.method_10260();
/*      */     
/* 1202 */     for (int xo = -3; xo <= 3; xo++) {
/* 1203 */       for (int yo = -3; yo <= 3; yo++) {
/* 1204 */         for (int zo = -3; zo <= 3; zo++) {
/* 1205 */           int distSq = xo * xo + yo * yo + zo * zo;
/* 1206 */           if (distSq <= checkRadiusSq) {
/*      */             
/* 1208 */             class_2680 block = world.method_8320((class_2338)mutableBlockPos.method_10103(x + xo, y + yo, z + zo));
/* 1209 */             if (block.method_51366()) {
/* 1210 */               float factor = 1.0F / (float)Math.max(1.0D, Math.sqrt(distSq));
/*      */               
/* 1212 */               offsetX -= xo * factor;
/* 1213 */               offsetY -= yo * factor;
/* 1214 */               offsetZ -= zo * factor;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/* 1220 */     float lengthSq = offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ;
/* 1221 */     if (lengthSq > 0.01F) {
/* 1222 */       float invNormalLength = 1.0F / (float)Math.sqrt(lengthSq);
/* 1223 */       float normalX = offsetX * invNormalLength;
/* 1224 */       float normalY = offsetY * invNormalLength;
/* 1225 */       float normalZ = offsetZ * invNormalLength;
/*      */       
/* 1227 */       if (Math.abs(normalX) < 1.0E-4D) normalX = 0.0F; 
/* 1228 */       if (Math.abs(normalY) < 1.0E-4D) normalY = 0.0F; 
/* 1229 */       if (Math.abs(normalZ) < 1.0E-4D) normalZ = 0.0F;
/*      */       
/* 1231 */       double horizontal = Math.sqrt((normalX * normalX + normalZ * normalZ));
/* 1232 */       float pitch = class_3532.method_15393((float)-(class_3532.method_15349(normalY, horizontal) * 57.2957763671875D) + 90.0F);
/* 1233 */       float yaw = class_3532.method_15393((float)(class_3532.method_15349(normalZ, normalX) * 57.2957763671875D) + 90.0F);
/*      */       
/* 1235 */       this.rotationQuaternion.rotateXYZ((float)Math.toRadians(pitch), (float)Math.toRadians(yaw), 0.0F);
/* 1236 */       Vector3f euler = this.rotationQuaternion.getEulerAnglesYXZ(new Vector3f());
/*      */       
/* 1238 */       this.rotationX[0] = (float)Math.round(Math.toDegrees(euler.x));
/* 1239 */       this.rotationY[0] = (float)Math.round(Math.toDegrees(euler.y));
/* 1240 */       this.rotationZ[0] = (float)Math.round(Math.toDegrees(euler.z));
/*      */       
/* 1242 */       this.rotationQuaternion.identity();
/* 1243 */       this.rotationQuaternion.rotateYXZ((float)Math.toRadians(this.rotationY[0]), (float)Math.toRadians(this.rotationX[0]), 
/* 1244 */           (float)Math.toRadians(this.rotationZ[0]));
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public String listenForEsc() {
/* 1250 */     if (this.gizmo != null && this.gizmo.enableAxes)
/* 1251 */       return "Deselect Point"; 
/* 1252 */     if (this.gizmo != null) {
/* 1253 */       return AxiomI18n.get("axiom.widget.cancel");
/*      */     }
/* 1255 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean initiateAdjustment() {
/* 1260 */     boolean allowAdjustment = false;
/*      */     
/* 1262 */     if (this.gizmo == null) {
/* 1263 */       return false;
/*      */     }
/*      */     
/* 1266 */     if (this.shapeCategory[0] == 1) {
/* 1267 */       allowAdjustment = true;
/* 1268 */     } else if (this.shapeCategory[0] == 0) {
/* 1269 */       allowAdjustment = (this.shapeSolid[0] != 8);
/*      */     } 
/*      */     
/* 1272 */     if (allowAdjustment) {
/*      */       int radius, height;
/*      */       
/* 1275 */       if (this.separateXYZ) {
/* 1276 */         radius = Math.round(this.sizeX[0] / 2.0F + this.sizeZ[0] / 2.0F);
/* 1277 */         height = this.sizeY[0];
/*      */       } else {
/* 1279 */         radius = this.sizeXYZ[0];
/* 1280 */         height = -1;
/*      */       } 
/* 1282 */       float distance = (float)this.gizmo.getInterpPosition().method_1022((class_310.method_1551()).field_1724.method_33571());
/* 1283 */       this.radiusAdjustment.initiateAdjustment(radius, height, distance);
/* 1284 */       return true;
/*      */     } 
/*      */     
/* 1287 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta) {
/* 1292 */     GenericRadiusAdjustment.Result result = this.radiusAdjustment.renderAdjustment(mouseX, mouseY, mouseDelta);
/*      */     
/* 1294 */     if (result.changed()) {
/* 1295 */       if (this.separateXYZ) {
/* 1296 */         this.sizeX[0] = result.radius();
/* 1297 */         if (result.height() >= 0) {
/* 1298 */           this.sizeY[0] = result.height();
/*      */         }
/* 1300 */         this.sizeZ[0] = result.radius();
/*      */       } else {
/* 1302 */         this.sizeXYZ[0] = result.radius();
/*      */       } 
/* 1304 */       this.recalculate = true;
/*      */     } 
/*      */     
/* 1307 */     return result.mouseDelta();
/*      */   }
/*      */ 
/*      */   
/*      */   public String listenForEnter() {
/* 1312 */     if (!this.chunkedBlockRegion.isEmpty()) {
/* 1313 */       return AxiomI18n.get("axiom.widget.confirm");
/*      */     }
/* 1315 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public String name() {
/* 1320 */     return AxiomI18n.get("axiom.tool.shape");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeSettings(class_2487 tag) {}
/*      */ 
/*      */   
/*      */   public void loadSettings(class_2487 tag) {
/* 1329 */     this.recalculate = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public char iconChar() {
/* 1334 */     return '';
/*      */   }
/*      */ 
/*      */   
/*      */   public String keybindId() {
/* 1339 */     return "shape";
/*      */   }
/*      */ 
/*      */   
/*      */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 1344 */     return EnumSet.of(AxiomPermission.TOOL_SHAPE, AxiomPermission.BUILD_SECTION);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\shape\ShapeTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */