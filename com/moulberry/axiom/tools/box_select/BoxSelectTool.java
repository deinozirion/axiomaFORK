/*      */ package com.moulberry.axiom.tools.box_select;
/*      */ 
/*      */ import com.moulberry.axiom.Axiom;
/*      */ import com.moulberry.axiom.RayCaster;
/*      */ import com.moulberry.axiom.UserAction;
/*      */ import com.moulberry.axiom.VersionUtilsNbt;
/*      */ import com.moulberry.axiom.clipboard.Selection;
/*      */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*      */ import com.moulberry.axiom.collections.PositionSet;
/*      */ import com.moulberry.axiom.editor.EditorUI;
/*      */ import com.moulberry.axiom.editor.ImGuiHelper;
/*      */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*      */ import com.moulberry.axiom.editor.tutorial.Tutorial;
/*      */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*      */ import com.moulberry.axiom.gizmo.Gizmo;
/*      */ import com.moulberry.axiom.i18n.AxiomI18n;
/*      */ import com.moulberry.axiom.marker.MarkerEntityManipulator;
/*      */ import com.moulberry.axiom.mask.MaskContext;
/*      */ import com.moulberry.axiom.mask.MaskElement;
/*      */ import com.moulberry.axiom.mask.MaskManager;
/*      */ import com.moulberry.axiom.mask.elements.ConstantMaskElement;
/*      */ import com.moulberry.axiom.render.EffectRenderer;
/*      */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*      */ import com.moulberry.axiom.tools.Tool;
/*      */ import imgui.ImGui;
/*      */ import java.util.Arrays;
/*      */ import java.util.EnumSet;
/*      */ import java.util.Objects;
/*      */ import net.minecraft.class_1937;
/*      */ import net.minecraft.class_2338;
/*      */ import net.minecraft.class_2350;
/*      */ import net.minecraft.class_2382;
/*      */ import net.minecraft.class_243;
/*      */ import net.minecraft.class_2487;
/*      */ import net.minecraft.class_2680;
/*      */ import net.minecraft.class_2818;
/*      */ import net.minecraft.class_2826;
/*      */ import net.minecraft.class_2841;
/*      */ import net.minecraft.class_310;
/*      */ import net.minecraft.class_4184;
/*      */ import net.minecraft.class_4587;
/*      */ import net.minecraft.class_638;
/*      */ import org.joml.Matrix4f;
/*      */ 
/*      */ public class BoxSelectTool
/*      */   implements Tool
/*      */ {
/*   48 */   private class_2338 dragOrigin = null;
/*      */   
/*      */   private boolean dragging = false;
/*   51 */   private Gizmo firstGizmo = null;
/*   52 */   private Gizmo secondGizmo = null;
/*   53 */   private Gizmo centerGizmo = null;
/*      */ 
/*      */   
/*   56 */   private final int[] mode = new int[] { 1 };
/*      */   
/*      */   private static final int MODE_REPLACE = 0;
/*      */   private static final int MODE_ADD = 1;
/*      */   private static final int MODE_SUBTRACT = 2;
/*      */   private static final int MODE_INTERSECT = 3;
/*   62 */   private final int[] inputMode = new int[] { 0 };
/*   63 */   private final int[] position = new int[3];
/*   64 */   private final int[] size = new int[3];
/*      */   
/*      */   public boolean handleScroll(int xScroll, int yScroll) {
/*   67 */     if (this.firstGizmo != null && this.secondGizmo != null && this.centerGizmo != null) {
/*   68 */       if (EditorUI.isCtrlOrCmdDown() && !this.firstGizmo.isGrabbed() && !this.secondGizmo.isGrabbed() && !this.centerGizmo.isGrabbed()) {
/*   69 */         return false;
/*      */       }
/*      */       
/*   72 */       class_2338 oldCenterPos = this.centerGizmo.getTargetPosition();
/*      */       
/*   74 */       class_243 lookDirection = Tool.getLookDirection();
/*      */       
/*   76 */       if (this.centerGizmo.enableAxes && lookDirection != null) this.centerGizmo.handleScroll(xScroll, yScroll, EditorUI.isCtrlOrCmdDown(), lookDirection);
/*      */       
/*   78 */       class_2338 oldFirstPos = this.firstGizmo.getTargetPosition();
/*   79 */       class_2338 oldSecondPos = this.secondGizmo.getTargetPosition();
/*      */       
/*   81 */       if (!this.centerGizmo.getTargetPosition().equals(oldCenterPos)) {
/*   82 */         class_2338 delta = this.centerGizmo.getTargetPosition().method_10059((class_2382)oldCenterPos);
/*   83 */         this.firstGizmo.moveTo(this.firstGizmo.getTargetPosition().method_10081((class_2382)delta));
/*   84 */         this.secondGizmo.moveTo(this.secondGizmo.getTargetPosition().method_10081((class_2382)delta));
/*      */       } 
/*      */       
/*   87 */       if (this.firstGizmo.enableAxes && lookDirection != null) this.firstGizmo.handleScroll(xScroll, yScroll, EditorUI.isCtrlOrCmdDown(), lookDirection); 
/*   88 */       if (this.secondGizmo.enableAxes && lookDirection != null) this.secondGizmo.handleScroll(xScroll, yScroll, EditorUI.isCtrlOrCmdDown(), lookDirection);
/*      */       
/*   90 */       if (!oldFirstPos.equals(this.firstGizmo.getTargetPosition()) || !oldSecondPos.equals(this.secondGizmo.getTargetPosition())) {
/*   91 */         updateGizmoState(oldFirstPos, oldSecondPos);
/*      */       }
/*      */       
/*   94 */       return true;
/*      */     } 
/*   96 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*      */     UserAction.ScrollAmount scrollObject;
/*  102 */     switch (action) { case field_11048: case field_11052:
/*      */       case field_11051:
/*  104 */         if (this.dragOrigin != null) {
/*  105 */           RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/*  106 */           if (result == null) return UserAction.ActionResult.NOT_HANDLED; 
/*  107 */           setupGizmos(this.dragOrigin, result.getBlockPos());
/*      */         } 
/*  109 */         if (this.firstGizmo == null) return UserAction.ActionResult.NOT_HANDLED; 
/*  110 */         reset();
/*  111 */         return UserAction.ActionResult.USED_CONT;
/*      */       
/*      */       case null:
/*  114 */         if (this.dragOrigin != null) {
/*  115 */           RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/*  116 */           if (result == null) return UserAction.ActionResult.NOT_HANDLED; 
/*  117 */           setupGizmos(this.dragOrigin, result.getBlockPos());
/*      */         } 
/*  119 */         if (this.firstGizmo == null) return UserAction.ActionResult.NOT_HANDLED; 
/*  120 */         reset();
/*  121 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case null:
/*  124 */         if (leftClick()) return UserAction.ActionResult.USED_STOP; 
/*  125 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */       
/*      */       case null:
/*  128 */         rightClick();
/*  129 */         return UserAction.ActionResult.USED_STOP;
/*      */       
/*      */       case null:
/*  132 */         scrollObject = (UserAction.ScrollAmount)object;
/*  133 */         if (handleScroll(scrollObject.scrollX(), scrollObject.scrollY())) return UserAction.ActionResult.USED_STOP; 
/*  134 */         return UserAction.ActionResult.NOT_HANDLED;
/*      */       
/*      */       case null:
/*  137 */         if (this.firstGizmo == null && this.dragOrigin == null) return UserAction.ActionResult.NOT_HANDLED; 
/*  138 */         resetWithoutApplyingSelection();
/*  139 */         return UserAction.ActionResult.USED_STOP; }
/*      */ 
/*      */     
/*  142 */     return UserAction.ActionResult.NOT_HANDLED;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void applyActiveSelection() {
/*  148 */     class_2338 one = this.firstGizmo.getTargetPosition();
/*  149 */     class_2338 two = this.secondGizmo.getTargetPosition();
/*      */     
/*  151 */     int minX = Math.min(one.method_10263(), two.method_10263());
/*  152 */     int minY = Math.min(one.method_10264(), two.method_10264());
/*  153 */     int minZ = Math.min(one.method_10260(), two.method_10260());
/*  154 */     int maxX = Math.max(one.method_10263(), two.method_10263());
/*  155 */     int maxY = Math.max(one.method_10264(), two.method_10264());
/*  156 */     int maxZ = Math.max(one.method_10260(), two.method_10260());
/*      */     
/*  158 */     MaskElement maskElement = MaskManager.getSelectionMask();
/*      */     
/*  160 */     if (maskElement instanceof ConstantMaskElement) { ConstantMaskElement constantMaskElement = (ConstantMaskElement)maskElement;
/*  161 */       if (constantMaskElement.getConstant()) {
/*  162 */         int mode = this.mode[0];
/*  163 */         if (mode == 0) {
/*  164 */           Selection.clearSelection();
/*  165 */           Selection.addAABB(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ));
/*  166 */         } else if (mode == 1) {
/*  167 */           Selection.addAABB(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ));
/*  168 */         } else if (mode == 2) {
/*  169 */           Selection.subtractAABB(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ));
/*  170 */         } else if (mode == 3) {
/*  171 */           Selection.intersectAABB(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ));
/*      */         } else {
/*  173 */           throw new FaultyImplementationError();
/*      */         } 
/*      */       }  }
/*      */     else
/*  177 */     { MaskContext maskContext = new MaskContext((class_1937)(class_310.method_1551()).field_1687);
/*  178 */       PositionSet positionSet = new PositionSet();
/*      */       
/*  180 */       for (int x = minX; x <= maxX; x++) {
/*  181 */         for (int y = minY; y <= maxY; y++) {
/*  182 */           for (int z = minZ; z <= maxZ; z++) {
/*  183 */             if (maskElement.test(maskContext.reset(), x, y, z)) {
/*  184 */               positionSet.add(x, y, z);
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  190 */       int mode = this.mode[0];
/*  191 */       if (mode == 0) {
/*  192 */         Selection.clearSelection();
/*  193 */         Selection.addSet(positionSet);
/*  194 */       } else if (mode == 1) {
/*  195 */         Selection.addSet(positionSet);
/*  196 */       } else if (mode == 2) {
/*  197 */         Selection.subtractSet(positionSet);
/*  198 */       } else if (mode == 3) {
/*  199 */         Selection.intersectSet(positionSet);
/*      */       } else {
/*  201 */         throw new FaultyImplementationError();
/*      */       }  }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public void reset() {
/*  208 */     if (this.firstGizmo != null) {
/*  209 */       applyActiveSelection();
/*      */     }
/*  211 */     resetWithoutApplyingSelection();
/*      */   }
/*      */   
/*      */   private void resetWithoutApplyingSelection() {
/*  215 */     this.dragOrigin = null;
/*  216 */     this.firstGizmo = null;
/*  217 */     this.secondGizmo = null;
/*  218 */     this.centerGizmo = null;
/*      */     
/*  220 */     Arrays.fill(this.position, 0);
/*  221 */     Arrays.fill(this.size, 0);
/*      */   }
/*      */   
/*      */   private boolean leftClick() {
/*  225 */     if (this.firstGizmo != null && this.secondGizmo != null && this.centerGizmo != null) {
/*  226 */       if (EditorUI.isCtrlOrCmdDown() && !this.firstGizmo.isGrabbed() && !this.secondGizmo.isGrabbed() && !this.centerGizmo.isGrabbed()) {
/*  227 */         return false;
/*      */       }
/*      */       
/*  230 */       if (this.centerGizmo.leftClick()) {
/*  231 */         this.firstGizmo.enableAxes = false;
/*  232 */         this.secondGizmo.enableAxes = false;
/*  233 */         return true;
/*  234 */       }  if (this.firstGizmo.leftClick()) {
/*  235 */         this.centerGizmo.enableAxes = false;
/*  236 */         this.secondGizmo.enableAxes = false;
/*  237 */         return true;
/*  238 */       }  if (this.secondGizmo.leftClick()) {
/*  239 */         this.centerGizmo.enableAxes = false;
/*  240 */         this.firstGizmo.enableAxes = false;
/*  241 */         return true;
/*      */       } 
/*      */     } 
/*  244 */     return false;
/*      */   }
/*      */   
/*      */   private void rightClick() {
/*  248 */     if (this.dragOrigin == null) {
/*  249 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/*  250 */       if (result != null) {
/*  251 */         reset();
/*  252 */         this.dragOrigin = result.getBlockPos();
/*  253 */         this.dragging = true;
/*      */         
/*  255 */         boolean isEmpty = Selection.getSelectionBuffer().isEmpty();
/*      */         
/*  257 */         if (this.mode[0] == 0 && !isEmpty) {
/*  258 */           Selection.clearSelection();
/*  259 */         } else if (isEmpty && (this.mode[0] == 3 || this.mode[0] == 2)) {
/*      */ 
/*      */ 
/*      */           
/*  263 */           this.mode[0] = 0;
/*      */         } 
/*      */       } 
/*  266 */     } else if (!this.dragging) {
/*  267 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/*  268 */       if (result != null) {
/*      */         
/*  270 */         for (int i = 0; i < 3; i++) {
/*  271 */           class_2350.class_2351 axis = class_2350.class_2351.field_23780[i];
/*  272 */           this.position[i] = Math.min(this.dragOrigin.method_30558(axis), result.getBlockPos().method_30558(axis));
/*  273 */           this.size[i] = Math.abs(this.dragOrigin.method_30558(axis) - result.getBlockPos().method_30558(axis)) + 1;
/*      */         } 
/*      */         
/*  276 */         setupGizmos(this.dragOrigin, result.getBlockPos());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/*  283 */     if (this.firstGizmo != null) {
/*  284 */       Objects.requireNonNull(this.secondGizmo);
/*  285 */       Objects.requireNonNull(this.centerGizmo);
/*      */       
/*  287 */       Selection.render(camera, time, matrices, projection, 4);
/*      */       
/*  289 */       class_2338 oldCenterPos = this.centerGizmo.getTargetPosition();
/*      */       
/*  291 */       class_243 lookDirection = Tool.getLookDirection();
/*  292 */       boolean isLeftDown = Tool.isMouseDown(0);
/*  293 */       boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/*  294 */       boolean showGizmo = (!EditorUI.isActive() || !isCtrlDown);
/*      */       
/*  296 */       this.centerGizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*  297 */       this.centerGizmo.setAxisDirections(((camera.method_19326()).field_1352 > this.centerGizmo.getTargetPosition().method_10263()), 
/*  298 */           ((camera.method_19326()).field_1351 > this.centerGizmo.getTargetPosition().method_10264()), 
/*  299 */           ((camera.method_19326()).field_1350 > this.centerGizmo.getTargetPosition().method_10260()));
/*      */       
/*  301 */       class_2338 oldFirstPos = this.firstGizmo.getTargetPosition();
/*  302 */       class_2338 oldSecondPos = this.secondGizmo.getTargetPosition();
/*      */       
/*  304 */       if (!this.centerGizmo.getTargetPosition().equals(oldCenterPos)) {
/*  305 */         class_2338 delta = this.centerGizmo.getTargetPosition().method_10059((class_2382)oldCenterPos);
/*  306 */         this.firstGizmo.moveTo(this.firstGizmo.getTargetPosition().method_10081((class_2382)delta));
/*  307 */         this.secondGizmo.moveTo(this.secondGizmo.getTargetPosition().method_10081((class_2382)delta));
/*      */       } 
/*      */       
/*  310 */       this.firstGizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*  311 */       this.secondGizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*      */       
/*  313 */       if (!oldFirstPos.equals(this.firstGizmo.getTargetPosition()) || !oldSecondPos.equals(this.secondGizmo.getTargetPosition())) {
/*  314 */         updateGizmoState(oldFirstPos, oldSecondPos);
/*      */       }
/*      */       
/*  317 */       if (showGizmo || this.firstGizmo.isGrabbed() || this.secondGizmo.isGrabbed() || this.centerGizmo.isGrabbed()) {
/*  318 */         this.firstGizmo.render(matrices, camera, isCtrlDown);
/*  319 */         this.secondGizmo.render(matrices, camera, isCtrlDown);
/*  320 */         this.centerGizmo.render(matrices, camera, isCtrlDown);
/*      */       } 
/*      */       
/*  323 */       EffectRenderer.renderBoundingBox(camera, time, matrices, this.firstGizmo
/*  324 */           .getInterpPosition(), this.secondGizmo
/*  325 */           .getInterpPosition(), 3);
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  330 */     if (this.dragOrigin == null) {
/*  331 */       Selection.render(camera, time, matrices, projection, 7);
/*      */     } else {
/*  333 */       Selection.render(camera, time, matrices, projection, 4);
/*      */       
/*  335 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/*  336 */       if (result != null)
/*      */       
/*  338 */       { for (int i = 0; i < 3; i++) {
/*  339 */           class_2350.class_2351 axis = class_2350.class_2351.field_23780[i];
/*  340 */           this.position[i] = Math.min(this.dragOrigin.method_30558(axis), result.getBlockPos().method_30558(axis));
/*  341 */           this.size[i] = Math.abs(this.dragOrigin.method_30558(axis) - result.getBlockPos().method_30558(axis)) + 1;
/*      */         }  }
/*  343 */       else { if (this.dragging) {
/*  344 */           if (!Tool.isMouseDown(1)) {
/*  345 */             this.dragOrigin = null;
/*      */           }
/*  347 */           Arrays.fill(this.position, 0);
/*  348 */           Arrays.fill(this.size, 0);
/*      */           
/*      */           return;
/*      */         } 
/*      */         return; }
/*      */       
/*  354 */       if (!this.dragging || Tool.isMouseDown(1)) {
/*  355 */         float minX = Math.min(this.dragOrigin.method_10263(), result.getBlockPos().method_10263());
/*  356 */         float minY = Math.min(this.dragOrigin.method_10264(), result.getBlockPos().method_10264());
/*  357 */         float minZ = Math.min(this.dragOrigin.method_10260(), result.getBlockPos().method_10260());
/*  358 */         float maxX = Math.max(this.dragOrigin.method_10263(), result.getBlockPos().method_10263());
/*  359 */         float maxY = Math.max(this.dragOrigin.method_10264(), result.getBlockPos().method_10264());
/*  360 */         float maxZ = Math.max(this.dragOrigin.method_10260(), result.getBlockPos().method_10260());
/*      */         
/*  362 */         EffectRenderer.renderBoundingBox(camera, time, matrices, new class_243(minX, minY, minZ), new class_243((maxX + 1.0F), (maxY + 1.0F), (maxZ + 1.0F)), 3);
/*      */       }
/*  364 */       else if (this.dragOrigin.equals(result.getBlockPos())) {
/*  365 */         this.dragging = false;
/*      */       } else {
/*      */         
/*  368 */         for (int i = 0; i < 3; i++) {
/*  369 */           class_2350.class_2351 axis = class_2350.class_2351.field_23780[i];
/*  370 */           this.position[i] = Math.min(this.dragOrigin.method_30558(axis), result.getBlockPos().method_30558(axis));
/*  371 */           this.size[i] = Math.abs(this.dragOrigin.method_30558(axis) - result.getBlockPos().method_30558(axis)) + 1;
/*      */         } 
/*      */         
/*  374 */         setupGizmos(this.dragOrigin, result.getBlockPos());
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void setupGizmos(class_2338 first, class_2338 second) {
/*  380 */     float offsetX = (first.method_10263() <= second.method_10263()) ? -0.5F : 0.5F;
/*  381 */     float offsetY = (first.method_10264() <= second.method_10264()) ? -0.5F : 0.5F;
/*  382 */     float offsetZ = (first.method_10260() <= second.method_10260()) ? -0.5F : 0.5F;
/*      */     
/*  384 */     float centerX = (first.method_10263() + second.method_10263()) / 2.0F;
/*  385 */     float centerY = (first.method_10264() + second.method_10264()) / 2.0F;
/*  386 */     float centerZ = (first.method_10260() + second.method_10260()) / 2.0F;
/*      */ 
/*      */     
/*  389 */     this.firstGizmo = new Gizmo(first, new class_243(offsetX, offsetY, offsetZ));
/*  390 */     this.secondGizmo = new Gizmo(second, new class_243(-offsetX, -offsetY, -offsetZ));
/*  391 */     this
/*  392 */       .centerGizmo = new Gizmo(class_2338.method_49637(centerX, centerY, centerZ), new class_243(centerX - Math.floor(centerX), centerY - Math.floor(centerY), centerZ - Math.floor(centerZ)));
/*      */ 
/*      */     
/*  395 */     boolean firstXGreater = (this.firstGizmo.getInterpPosition().method_10216() > this.secondGizmo.getInterpPosition().method_10216());
/*  396 */     boolean firstYGreater = (this.firstGizmo.getInterpPosition().method_10214() > this.secondGizmo.getInterpPosition().method_10214());
/*  397 */     boolean firstZGreater = (this.firstGizmo.getInterpPosition().method_10215() > this.secondGizmo.getInterpPosition().method_10215());
/*  398 */     this.firstGizmo.setAxisDirections(firstXGreater, firstYGreater, firstZGreater);
/*  399 */     this.secondGizmo.setAxisDirections(!firstXGreater, !firstYGreater, !firstZGreater);
/*      */ 
/*      */     
/*  402 */     this.firstGizmo.enableAxes = false;
/*  403 */     this.secondGizmo.enableAxes = true;
/*  404 */     this.centerGizmo.enableAxes = false;
/*      */     
/*  406 */     this.dragOrigin = null;
/*      */   }
/*      */ 
/*      */   
/*      */   private void updateGizmoState(class_2338 oldFirstPos, class_2338 oldSecondPos) {
/*  411 */     maybeSwapOffsetsForAxis(oldFirstPos, oldSecondPos, class_2350.class_2351.field_11048);
/*  412 */     maybeSwapOffsetsForAxis(oldFirstPos, oldSecondPos, class_2350.class_2351.field_11052);
/*  413 */     maybeSwapOffsetsForAxis(oldFirstPos, oldSecondPos, class_2350.class_2351.field_11051);
/*      */     
/*  415 */     class_2338 firstPos = this.firstGizmo.getTargetPosition();
/*  416 */     class_2338 secondPos = this.secondGizmo.getTargetPosition();
/*      */ 
/*      */     
/*  419 */     boolean firstXGreater = (this.firstGizmo.getInterpPosition().method_10216() > this.secondGizmo.getInterpPosition().method_10216());
/*  420 */     boolean firstYGreater = (this.firstGizmo.getInterpPosition().method_10214() > this.secondGizmo.getInterpPosition().method_10214());
/*  421 */     boolean firstZGreater = (this.firstGizmo.getInterpPosition().method_10215() > this.secondGizmo.getInterpPosition().method_10215());
/*  422 */     this.firstGizmo.setAxisDirections(firstXGreater, firstYGreater, firstZGreater);
/*  423 */     this.secondGizmo.setAxisDirections(!firstXGreater, !firstYGreater, !firstZGreater);
/*      */ 
/*      */     
/*  426 */     float centerX = (firstPos.method_10263() + secondPos.method_10263()) / 2.0F;
/*  427 */     float centerY = (firstPos.method_10264() + secondPos.method_10264()) / 2.0F;
/*  428 */     float centerZ = (firstPos.method_10260() + secondPos.method_10260()) / 2.0F;
/*  429 */     this.centerGizmo.moveTo(class_2338.method_49637(centerX, centerY, centerZ));
/*  430 */     this.centerGizmo.setOffset(new class_243(centerX - Math.floor(centerX), centerY - Math.floor(centerY), centerZ - Math.floor(centerZ)));
/*      */ 
/*      */     
/*  433 */     for (int i = 0; i < 3; i++) {
/*  434 */       class_2350.class_2351 axis = class_2350.class_2351.field_23780[i];
/*  435 */       this.position[i] = Math.min(firstPos.method_30558(axis), secondPos.method_30558(axis));
/*  436 */       this.size[i] = Math.abs(firstPos.method_30558(axis) - secondPos.method_30558(axis)) + 1;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void maybeSwapOffsetsForAxis(class_2338 oldFirstPos, class_2338 oldSecondPos, class_2350.class_2351 axis) {
/*  441 */     int size = this.firstGizmo.getTargetPosition().method_30558(axis) - this.secondGizmo.getTargetPosition().method_30558(axis);
/*  442 */     if ((size > 0 && this.firstGizmo.getOffset().method_18043(axis) < 0.0D) || (size < 0 && this.firstGizmo.getOffset().method_18043(axis) > 0.0D)) {
/*  443 */       double temp = this.firstGizmo.getOffset().method_18043(axis);
/*  444 */       this.firstGizmo.setOffset(this.firstGizmo.getOffset().method_38499(axis, this.secondGizmo.getOffset().method_18043(axis)));
/*  445 */       this.secondGizmo.setOffset(this.secondGizmo.getOffset().method_38499(axis, temp));
/*      */       
/*  447 */       int firstDelta = oldFirstPos.method_30558(axis) - this.firstGizmo.getTargetPosition().method_30558(axis);
/*  448 */       if (firstDelta > 0) {
/*  449 */         this.firstGizmo.moveTo(this.firstGizmo.getTargetPosition().method_30513(axis, 1));
/*  450 */       } else if (firstDelta < 0) {
/*  451 */         this.firstGizmo.moveTo(this.firstGizmo.getTargetPosition().method_30513(axis, -1));
/*      */       } 
/*      */       
/*  454 */       int secondDelta = oldSecondPos.method_30558(axis) - this.secondGizmo.getTargetPosition().method_30558(axis);
/*  455 */       if (secondDelta > 0) {
/*  456 */         this.secondGizmo.moveTo(this.secondGizmo.getTargetPosition().method_30513(axis, 1));
/*  457 */       } else if (secondDelta < 0) {
/*  458 */         this.secondGizmo.moveTo(this.secondGizmo.getTargetPosition().method_30513(axis, -1));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void updateGizmosFromPositionSize() {
/*  465 */     for (int i = 0; i < 4; i++) {
/*  466 */       if (i == 3)
/*  467 */         return;  if (this.position[i] != 0 || 
/*  468 */         this.size[i] != 0)
/*      */         break; 
/*      */     } 
/*  471 */     if (this.firstGizmo == null) {
/*  472 */       class_2338 first = new class_2338(this.position[0], this.position[1], this.position[2]);
/*  473 */       class_2338 second = first.method_10069(this.size[0] - 1, this.size[1] - 1, this.size[2] - 1);
/*  474 */       setupGizmos(first, second);
/*      */       
/*      */       return;
/*      */     } 
/*  478 */     class_2338 oldFirstPos = this.firstGizmo.getTargetPosition();
/*  479 */     class_2338 oldSecondPos = this.secondGizmo.getTargetPosition();
/*      */     
/*  481 */     class_2338.class_2339 newFirstPos = new class_2338.class_2339();
/*  482 */     class_2338.class_2339 newSecondPos = new class_2338.class_2339();
/*      */     
/*  484 */     for (int j = 0; j < 3; j++) {
/*      */       class_2338.class_2339 lesser, greater;
/*      */       
/*  487 */       class_2350.class_2351 axis = class_2350.class_2351.field_23780[j];
/*      */       
/*  489 */       int oldFirstPosAxis = oldFirstPos.method_30558(axis);
/*  490 */       int oldSecondPosAxis = oldSecondPos.method_30558(axis);
/*  491 */       if (oldFirstPosAxis < oldSecondPosAxis) {
/*  492 */         lesser = newFirstPos;
/*  493 */         greater = newSecondPos;
/*  494 */       } else if (oldFirstPosAxis > oldSecondPosAxis) {
/*  495 */         lesser = newSecondPos;
/*  496 */         greater = newFirstPos;
/*      */       } else {
/*  498 */         double firstOffsetAxis = this.firstGizmo.getOffset().method_18043(axis);
/*  499 */         double secondOffsetAxis = this.secondGizmo.getOffset().method_18043(axis);
/*  500 */         if (firstOffsetAxis < secondOffsetAxis) {
/*  501 */           lesser = newFirstPos;
/*  502 */           greater = newSecondPos;
/*  503 */         } else if (firstOffsetAxis > secondOffsetAxis) {
/*  504 */           lesser = newSecondPos;
/*  505 */           greater = newFirstPos;
/*      */         } else {
/*  507 */           throw new FaultyImplementationError("Offsets are equal");
/*      */         } 
/*      */       } 
/*      */       
/*  511 */       if (this.size[j] == 0) {
/*  512 */         this.size[j] = 1;
/*  513 */       } else if (this.size[j] < 0) {
/*  514 */         this.position[j] = this.position[j] + this.size[j];
/*  515 */         this.size[j] = Math.abs(this.size[j]);
/*      */       } 
/*      */       
/*  518 */       switch (axis) {
/*      */         case field_11048:
/*  520 */           lesser.method_33097(this.position[j]);
/*  521 */           greater.method_33097(this.position[j] + this.size[j] - 1);
/*      */           break;
/*      */         case field_11052:
/*  524 */           lesser.method_33098(this.position[j]);
/*  525 */           greater.method_33098(this.position[j] + this.size[j] - 1);
/*      */           break;
/*      */         case field_11051:
/*  528 */           lesser.method_33099(this.position[j]);
/*  529 */           greater.method_33099(this.position[j] + this.size[j] - 1);
/*      */           break;
/*      */       } 
/*      */     
/*      */     } 
/*  534 */     this.firstGizmo.moveTo((class_2338)newFirstPos);
/*  535 */     this.secondGizmo.moveTo((class_2338)newSecondPos);
/*      */     
/*  537 */     if (!oldFirstPos.equals(this.firstGizmo.getTargetPosition()) || !oldSecondPos.equals(this.secondGizmo.getTargetPosition())) {
/*  538 */       updateGizmoState(oldFirstPos, oldSecondPos);
/*      */     }
/*      */   }
/*      */   
/*      */   private void shrinkToFit() {
/*  543 */     if (this.firstGizmo == null)
/*      */       return; 
/*  545 */     class_638 level = (class_310.method_1551()).field_1687;
/*  546 */     if (level == null)
/*      */       return; 
/*  548 */     int minWorldSectionY = level.method_32891();
/*      */     
/*  550 */     class_2338 firstPosition = this.firstGizmo.getTargetPosition();
/*  551 */     class_2338 secondPosition = this.secondGizmo.getTargetPosition();
/*      */ 
/*      */ 
/*      */     
/*  555 */     class_2338.class_2339 minPosition = new class_2338.class_2339(Math.min(firstPosition.method_10263(), secondPosition.method_10263()), Math.max(Math.min(firstPosition.method_10264(), secondPosition.method_10264()), level.method_31607()), Math.min(firstPosition.method_10260(), secondPosition.method_10260()));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  560 */     class_2338.class_2339 maxPosition = new class_2338.class_2339(Math.max(firstPosition.method_10263(), secondPosition.method_10263()), Math.min(Math.max(firstPosition.method_10264(), secondPosition.method_10264()), level.method_31600()), Math.max(firstPosition.method_10260(), secondPosition.method_10260()));
/*      */     
/*  562 */     int minSectionX = minPosition.method_10263() >> 4;
/*  563 */     int minSectionY = minPosition.method_10264() >> 4;
/*  564 */     int minSectionZ = minPosition.method_10260() >> 4;
/*  565 */     int maxSectionX = maxPosition.method_10263() >> 4;
/*  566 */     int maxSectionY = maxPosition.method_10264() >> 4;
/*  567 */     int maxSectionZ = maxPosition.method_10260() >> 4;
/*      */     
/*  569 */     boolean foundAnyBlock = false;
/*      */     
/*  571 */     int locMinX = minPosition.method_10263() & 0xF;
/*  572 */     int locMinY = minPosition.method_10264() & 0xF;
/*  573 */     int locMinZ = minPosition.method_10260() & 0xF;
/*  574 */     int locMaxX = maxPosition.method_10263() & 0xF;
/*  575 */     int locMaxY = maxPosition.method_10264() & 0xF;
/*  576 */     int locMaxZ = maxPosition.method_10260() & 0xF;
/*      */     
/*      */     int x;
/*  579 */     for (x = minSectionX; x <= maxSectionX; x++) {
/*  580 */       int fromX = (x == minSectionX) ? locMinX : 0;
/*  581 */       int toX = (x == maxSectionX) ? locMaxX : 15;
/*  582 */       int foundMinX = toX + 1;
/*      */       
/*      */       int i;
/*  585 */       label383: for (i = minSectionZ; i <= maxSectionZ; i++) {
/*  586 */         int fromZ = (i == minSectionZ) ? locMinZ : 0;
/*  587 */         int toZ = (i == maxSectionZ) ? locMaxZ : 15;
/*      */         
/*  589 */         class_2818 chunk = level.method_8497(x, i);
/*  590 */         for (int j = minSectionY; j <= maxSectionY; j++) {
/*  591 */           int fromY = (j == minSectionY) ? locMinY : 0;
/*  592 */           int toY = (j == maxSectionY) ? locMaxY : 15;
/*      */           
/*  594 */           class_2826 section = chunk.method_38259(j - minWorldSectionY);
/*  595 */           if (!section.method_38292())
/*  596 */           { class_2841<class_2680> states = section.method_12265();
/*      */             
/*      */             int lx;
/*  599 */             label365: for (lx = fromX; lx < foundMinX; lx++) {
/*  600 */               for (int ly = fromY; ly <= toY; ly++) {
/*  601 */                 for (int lz = fromZ; lz <= toZ; lz++) {
/*  602 */                   if (!((class_2680)states.method_12321(lx, ly, lz)).method_26215()) {
/*  603 */                     foundMinX = lx;
/*      */                     
/*      */                     break label365;
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             } 
/*  610 */             if (foundMinX == fromX)
/*      */               break label383;  } 
/*      */         } 
/*  613 */       }  if (foundMinX < toX + 1) {
/*  614 */         foundAnyBlock = true;
/*  615 */         minPosition.method_33097(x * 16 + foundMinX);
/*  616 */         minSectionX = minPosition.method_10263() >> 4;
/*  617 */         locMinX = minPosition.method_10263() & 0xF;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  622 */     if (!foundAnyBlock) {
/*  623 */       resetWithoutApplyingSelection();
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/*  628 */     for (x = maxSectionX; x >= minSectionX; x--) {
/*  629 */       int fromX = (x == minSectionX) ? locMinX : 0;
/*  630 */       int toX = (x == maxSectionX) ? locMaxX : 15;
/*  631 */       int foundMaxX = fromX - 1;
/*      */       
/*      */       int i;
/*  634 */       label384: for (i = minSectionZ; i <= maxSectionZ; i++) {
/*  635 */         int fromZ = (i == minSectionZ) ? locMinZ : 0;
/*  636 */         int toZ = (i == maxSectionZ) ? locMaxZ : 15;
/*      */         
/*  638 */         class_2818 chunk = level.method_8497(x, i);
/*  639 */         for (int j = minSectionY; j <= maxSectionY; j++) {
/*  640 */           int fromY = (j == minSectionY) ? locMinY : 0;
/*  641 */           int toY = (j == maxSectionY) ? locMaxY : 15;
/*      */           
/*  643 */           class_2826 section = chunk.method_38259(j - minWorldSectionY);
/*  644 */           if (!section.method_38292())
/*  645 */           { class_2841<class_2680> states = section.method_12265();
/*      */             
/*      */             int lx;
/*  648 */             label366: for (lx = toX; lx > foundMaxX; lx--) {
/*  649 */               for (int ly = fromY; ly <= toY; ly++) {
/*  650 */                 for (int lz = fromZ; lz <= toZ; lz++) {
/*  651 */                   if (!((class_2680)states.method_12321(lx, ly, lz)).method_26215()) {
/*  652 */                     foundMaxX = lx;
/*      */                     
/*      */                     break label366;
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             } 
/*  659 */             if (foundMaxX == toX)
/*      */               break label384;  } 
/*      */         } 
/*  662 */       }  if (foundMaxX > fromX - 1) {
/*  663 */         maxPosition.method_33097(x * 16 + foundMaxX);
/*  664 */         maxSectionX = maxPosition.method_10263() >> 4;
/*  665 */         locMaxX = maxPosition.method_10263() & 0xF;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     int z;
/*  671 */     for (z = minSectionZ; z <= maxSectionZ; z++) {
/*  672 */       int fromZ = (z == minSectionZ) ? locMinZ : 0;
/*  673 */       int toZ = (z == maxSectionZ) ? locMaxZ : 15;
/*  674 */       int foundMinZ = toZ + 1;
/*      */       
/*      */       int i;
/*  677 */       label385: for (i = minSectionX; i <= maxSectionX; i++) {
/*  678 */         int fromX = (i == minSectionX) ? locMinX : 0;
/*  679 */         int toX = (i == maxSectionX) ? locMaxX : 15;
/*      */         
/*  681 */         class_2818 chunk = level.method_8497(i, z);
/*  682 */         for (int j = minSectionY; j <= maxSectionY; j++) {
/*  683 */           int fromY = (j == minSectionY) ? locMinY : 0;
/*  684 */           int toY = (j == maxSectionY) ? locMaxY : 15;
/*      */           
/*  686 */           class_2826 section = chunk.method_38259(j - minWorldSectionY);
/*  687 */           if (!section.method_38292())
/*  688 */           { class_2841<class_2680> states = section.method_12265();
/*      */             
/*      */             int lz;
/*  691 */             label367: for (lz = fromZ; lz < foundMinZ; lz++) {
/*  692 */               for (int lx = fromX; lx <= toX; lx++) {
/*  693 */                 for (int ly = fromY; ly <= toY; ly++) {
/*  694 */                   if (!((class_2680)states.method_12321(lx, ly, lz)).method_26215()) {
/*  695 */                     foundMinZ = lz;
/*      */                     
/*      */                     break label367;
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             } 
/*  702 */             if (foundMinZ == fromZ)
/*      */               break label385;  } 
/*      */         } 
/*  705 */       }  if (foundMinZ < toZ + 1) {
/*  706 */         minPosition.method_33099(z * 16 + foundMinZ);
/*  707 */         minSectionZ = minPosition.method_10260() >> 4;
/*  708 */         locMinZ = minPosition.method_10260() & 0xF;
/*      */ 
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/*  715 */     for (z = maxSectionZ; z >= minSectionZ; z--) {
/*  716 */       int fromZ = (z == minSectionZ) ? locMinZ : 0;
/*  717 */       int toZ = (z == maxSectionZ) ? locMaxZ : 15;
/*  718 */       int foundMaxZ = fromZ - 1;
/*      */       
/*      */       int i;
/*  721 */       label386: for (i = minSectionX; i <= maxSectionX; i++) {
/*  722 */         int fromX = (i == minSectionX) ? locMinX : 0;
/*  723 */         int toX = (i == maxSectionX) ? locMaxX : 15;
/*      */         
/*  725 */         class_2818 chunk = level.method_8497(i, z);
/*  726 */         for (int j = minSectionY; j <= maxSectionY; j++) {
/*  727 */           int fromY = (j == minSectionY) ? locMinY : 0;
/*  728 */           int toY = (j == maxSectionY) ? locMaxY : 15;
/*      */           
/*  730 */           class_2826 section = chunk.method_38259(j - minWorldSectionY);
/*  731 */           if (!section.method_38292())
/*  732 */           { class_2841<class_2680> states = section.method_12265();
/*      */             
/*      */             int lz;
/*  735 */             label368: for (lz = toZ; lz > foundMaxZ; lz--) {
/*  736 */               for (int lx = fromX; lx <= toX; lx++) {
/*  737 */                 for (int ly = fromY; ly <= toY; ly++) {
/*  738 */                   if (!((class_2680)states.method_12321(lx, ly, lz)).method_26215()) {
/*  739 */                     foundMaxZ = lz;
/*      */                     
/*      */                     break label368;
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             } 
/*  746 */             if (foundMaxZ == toZ)
/*      */               break label386;  } 
/*      */         } 
/*  749 */       }  if (foundMaxZ > fromZ - 1) {
/*  750 */         maxPosition.method_33099(z * 16 + foundMaxZ);
/*  751 */         maxSectionZ = maxPosition.method_10260() >> 4;
/*  752 */         locMaxZ = maxPosition.method_10260() & 0xF;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     int y;
/*  758 */     for (y = minSectionY; y <= maxSectionY; y++) {
/*  759 */       int fromY = (y == minSectionY) ? locMinY : 0;
/*  760 */       int toY = (y == maxSectionY) ? locMaxY : 15;
/*  761 */       int foundMinY = toY + 1;
/*      */       
/*      */       int i;
/*  764 */       label387: for (i = minSectionZ; i <= maxSectionZ; i++) {
/*  765 */         int fromZ = (i == minSectionZ) ? locMinZ : 0;
/*  766 */         int toZ = (i == maxSectionZ) ? locMaxZ : 15;
/*      */         
/*  768 */         for (int j = minSectionX; j <= maxSectionX; j++) {
/*  769 */           int fromX = (j == minSectionX) ? locMinX : 0;
/*  770 */           int toX = (j == maxSectionX) ? locMaxX : 15;
/*      */           
/*  772 */           class_2818 chunk = level.method_8497(j, i);
/*      */           
/*  774 */           class_2826 section = chunk.method_38259(y - minWorldSectionY);
/*  775 */           if (!section.method_38292())
/*  776 */           { class_2841<class_2680> states = section.method_12265();
/*      */             
/*      */             int ly;
/*  779 */             label369: for (ly = fromY; ly < foundMinY; ly++) {
/*  780 */               for (int lx = fromX; lx <= toX; lx++) {
/*  781 */                 for (int lz = fromZ; lz <= toZ; lz++) {
/*  782 */                   if (!((class_2680)states.method_12321(lx, ly, lz)).method_26215()) {
/*  783 */                     foundMinY = ly;
/*      */                     
/*      */                     break label369;
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             } 
/*  790 */             if (foundMinY == fromY)
/*      */               break label387;  } 
/*      */         } 
/*  793 */       }  if (foundMinY < toY + 1) {
/*  794 */         minPosition.method_33098(y * 16 + foundMinY);
/*  795 */         minSectionY = minPosition.method_10264() >> 4;
/*  796 */         locMinY = minPosition.method_10264() & 0xF;
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/*  802 */     for (y = maxSectionY; y >= minSectionY; y--) {
/*  803 */       int fromY = (y == minSectionY) ? locMinY : 0;
/*  804 */       int toY = (y == maxSectionY) ? locMaxY : 15;
/*  805 */       int foundMaxY = fromY - 1;
/*      */       
/*      */       int i;
/*  808 */       label388: for (i = minSectionZ; i <= maxSectionZ; i++) {
/*  809 */         int fromZ = (i == minSectionZ) ? locMinZ : 0;
/*  810 */         int toZ = (i == maxSectionZ) ? locMaxZ : 15;
/*      */         
/*  812 */         for (int j = minSectionX; j <= maxSectionX; j++) {
/*  813 */           int fromX = (j == minSectionX) ? locMinX : 0;
/*  814 */           int toX = (j == maxSectionX) ? locMaxX : 15;
/*      */           
/*  816 */           class_2818 chunk = level.method_8497(j, i);
/*      */           
/*  818 */           class_2826 section = chunk.method_38259(y - minWorldSectionY);
/*  819 */           if (!section.method_38292())
/*  820 */           { class_2841<class_2680> states = section.method_12265();
/*      */             
/*      */             int ly;
/*  823 */             label370: for (ly = toY; ly > foundMaxY; ly--) {
/*  824 */               for (int lx = fromX; lx <= toX; lx++) {
/*  825 */                 for (int lz = fromZ; lz <= toZ; lz++) {
/*  826 */                   if (!((class_2680)states.method_12321(lx, ly, lz)).method_26215()) {
/*  827 */                     foundMaxY = ly;
/*      */                     
/*      */                     break label370;
/*      */                   } 
/*      */                 } 
/*      */               } 
/*      */             } 
/*  834 */             if (foundMaxY == toY)
/*      */               break label388;  } 
/*      */         } 
/*  837 */       }  if (foundMaxY > fromY - 1) {
/*  838 */         maxPosition.method_33098(y * 16 + foundMaxY);
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  843 */     this.position[0] = minPosition.method_10263();
/*  844 */     this.position[1] = minPosition.method_10264();
/*  845 */     this.position[2] = minPosition.method_10260();
/*  846 */     this.size[0] = maxPosition.method_10263() - minPosition.method_10263() + 1;
/*  847 */     this.size[1] = maxPosition.method_10264() - minPosition.method_10264() + 1;
/*  848 */     this.size[2] = maxPosition.method_10260() - minPosition.method_10260() + 1;
/*  849 */     updateGizmosFromPositionSize();
/*      */   }
/*      */ 
/*      */   
/*      */   public void displayImguiOptions() {
/*  854 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.box_select"));
/*      */     
/*  856 */     ImGuiHelper.combo(AxiomI18n.get("axiom.tool.box_select.input_mode"), this.inputMode, new String[] {
/*  857 */           AxiomI18n.get("axiom.tool.box_select.input_mode.position_and_size"), 
/*  858 */           AxiomI18n.get("axiom.tool.box_select.input_mode.pos1_and_pos2")
/*      */         });
/*      */     
/*  861 */     boolean changed = false;
/*  862 */     if (this.inputMode[0] == 0) {
/*  863 */       changed |= ImGuiHelper.inputInt(AxiomI18n.get("axiom.tool.box_select.position"), this.position);
/*  864 */       changed |= ImGuiHelper.inputInt(AxiomI18n.get("axiom.tool.box_select.size"), this.size);
/*      */     } else {
/*  866 */       int[] pos1 = { 0, 0, 0 };
/*  867 */       int[] pos2 = { 0, 0, 0 };
/*      */       
/*  869 */       if (this.firstGizmo != null) {
/*  870 */         class_2338 first = this.firstGizmo.getTargetPosition();
/*  871 */         pos1[0] = first.method_10263();
/*  872 */         pos1[1] = first.method_10264();
/*  873 */         pos1[2] = first.method_10260();
/*      */       } 
/*  875 */       if (this.secondGizmo != null) {
/*  876 */         class_2338 second = this.secondGizmo.getTargetPosition();
/*  877 */         pos2[0] = second.method_10263();
/*  878 */         pos2[1] = second.method_10264();
/*  879 */         pos2[2] = second.method_10260();
/*      */       } 
/*      */       
/*  882 */       changed |= ImGuiHelper.inputInt(AxiomI18n.get("axiom.tool.box_select.pos1"), pos1);
/*  883 */       ImGui.sameLine();
/*  884 */       if (ImGui.button("Set##SetPos1")) {
/*  885 */         class_2338 blockPos = (class_310.method_1551()).field_1724.method_24515();
/*  886 */         pos1[0] = blockPos.method_10263();
/*  887 */         pos1[1] = blockPos.method_10264();
/*  888 */         pos1[2] = blockPos.method_10260();
/*  889 */         changed = true;
/*      */       } 
/*  891 */       ImGuiHelper.tooltip("Set Pos1 to the player's current position");
/*  892 */       changed |= ImGuiHelper.inputInt(AxiomI18n.get("axiom.tool.box_select.pos2"), pos2);
/*  893 */       ImGui.sameLine();
/*  894 */       if (ImGui.button("Set##SetPos2")) {
/*  895 */         class_2338 blockPos = (class_310.method_1551()).field_1724.method_24515();
/*  896 */         pos2[0] = blockPos.method_10263();
/*  897 */         pos2[1] = blockPos.method_10264();
/*  898 */         pos2[2] = blockPos.method_10260();
/*  899 */         changed = true;
/*      */       } 
/*  901 */       ImGuiHelper.tooltip("Set Pos2 to the player's current position");
/*      */       
/*  903 */       if (changed) {
/*  904 */         if (this.firstGizmo != null && this.secondGizmo != null) {
/*  905 */           class_2338 oldFirstPos = this.firstGizmo.getTargetPosition();
/*  906 */           class_2338 oldSecondPos = this.secondGizmo.getTargetPosition();
/*      */           
/*  908 */           this.firstGizmo.moveTo(new class_2338(pos1[0], pos1[1], pos1[2]));
/*  909 */           this.secondGizmo.moveTo(new class_2338(pos2[0], pos2[1], pos2[2]));
/*      */           
/*  911 */           maybeSwapOffsetsForAxis(oldFirstPos, oldSecondPos, class_2350.class_2351.field_11048);
/*  912 */           maybeSwapOffsetsForAxis(oldFirstPos, oldSecondPos, class_2350.class_2351.field_11052);
/*  913 */           maybeSwapOffsetsForAxis(oldFirstPos, oldSecondPos, class_2350.class_2351.field_11051);
/*      */         } else {
/*  915 */           setupGizmos(new class_2338(pos1[0], pos1[1], pos1[2]), new class_2338(pos2[0], pos2[1], pos2[2]));
/*      */         } 
/*      */         
/*  918 */         this.position[0] = Math.min(pos1[0], pos2[0]);
/*  919 */         this.position[1] = Math.min(pos1[1], pos2[1]);
/*  920 */         this.position[2] = Math.min(pos1[2], pos2[2]);
/*  921 */         this.size[0] = Math.abs(pos1[0] - pos2[0]) + 1;
/*  922 */         this.size[1] = Math.abs(pos1[1] - pos2[1]) + 1;
/*  923 */         this.size[2] = Math.abs(pos1[2] - pos2[2]) + 1;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  928 */     boolean sizePositive = (this.size[0] >= 0 && this.size[1] >= 0 && this.size[2] >= 0);
/*  929 */     if ((changed || !sizePositive) && (
/*  930 */       !ImGui.isAnyItemActive() || sizePositive)) {
/*  931 */       updateGizmosFromPositionSize();
/*      */     }
/*      */ 
/*      */     
/*  935 */     boolean shrinkDisabled = (this.firstGizmo == null);
/*  936 */     if (shrinkDisabled) ImGui.beginDisabled(); 
/*  937 */     if (ImGui.button(AxiomI18n.get("axiom.tool.box_select.shrink"))) {
/*  938 */       shrinkToFit();
/*      */     }
/*  940 */     if (shrinkDisabled) ImGui.endDisabled(); 
/*  941 */     ImGui.sameLine();
/*  942 */     ImGuiHelper.helpMarker(AxiomI18n.get("axiom.tool.box_select.shrink_description"));
/*      */     
/*  944 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.selection"));
/*  945 */     ImGuiHelper.combo(AxiomI18n.get("axiom.tool.selection.mode"), this.mode, new String[] {
/*  946 */           AxiomI18n.get("axiom.tool.selection.replace"), 
/*  947 */           AxiomI18n.get("axiom.tool.selection.add"), 
/*  948 */           AxiomI18n.get("axiom.tool.selection.subtract"), 
/*  949 */           AxiomI18n.get("axiom.tool.selection.intersect")
/*      */         });
/*      */     
/*  952 */     if (this.firstGizmo != null) {
/*  953 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.selection.actions"));
/*  954 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.confirm_selection", new Object[] { Keybinds.CONFIRM.longKeyIdentifier() }))) {
/*  955 */         reset();
/*      */       }
/*  957 */     } else if (Selection.selectedBlockCount() > 0) {
/*  958 */       ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.selection.actions"));
/*  959 */       if (ImGui.button(AxiomI18n.get("axiom.tool.selection.clear_selection", new Object[] { Keybinds.CONFIRM.longKeyIdentifier() }))) {
/*  960 */         Selection.clearSelection();
/*      */       }
/*      */       
/*  963 */       SelectionBuffer selectionBuffer = Selection.getSelectionBuffer(); if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  964 */         if (ImGui.button("Unconfirm")) {
/*  965 */           Selection.clearSelection();
/*      */           
/*  967 */           class_2338 min = aabb.min();
/*  968 */           class_2338 max = aabb.max();
/*  969 */           this.position[0] = min.method_10263();
/*  970 */           this.position[1] = min.method_10264();
/*  971 */           this.position[2] = min.method_10260();
/*  972 */           this.size[0] = max.method_10263() - min.method_10263() + 1;
/*  973 */           this.size[1] = max.method_10264() - min.method_10264() + 1;
/*  974 */           this.size[2] = max.method_10260() - min.method_10260() + 1;
/*  975 */           updateGizmosFromPositionSize();
/*      */         }  }
/*      */     
/*      */     } 
/*      */     
/*  980 */     if (Axiom.configuration.entityManipulation.showMarkerEntities) {
/*  981 */       if (this.firstGizmo != null)
/*  982 */       { if (ImGui.button(AxiomI18n.get("axiom.tool.box_select.box_select.create_marker_region"))) {
/*  983 */           class_2338 first = this.firstGizmo.getTargetPosition();
/*  984 */           class_2338 second = this.secondGizmo.getTargetPosition();
/*  985 */           MarkerEntityManipulator.spawnNewMarkerRegion(first, second);
/*      */         }  }
/*  987 */       else { SelectionBuffer selectionBuffer = Selection.getSelectionBuffer(); if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  988 */           if (ImGui.button(AxiomI18n.get("axiom.tool.box_select.box_select.create_marker_region"))) {
/*  989 */             class_2338 first = aabb.min();
/*  990 */             class_2338 second = aabb.max();
/*  991 */             MarkerEntityManipulator.spawnNewMarkerRegion(first, second);
/*      */           }  }
/*      */          }
/*      */     
/*      */     }
/*      */   }
/*      */   
/*      */   public String name() {
/*  999 */     return AxiomI18n.get("axiom.tool.box_select");
/*      */   }
/*      */ 
/*      */   
/*      */   public Tutorial getTutorial() {
/* 1004 */     return Tutorial.BOX_SELECT_TOOL;
/*      */   }
/*      */ 
/*      */   
/*      */   public void writeSettings(class_2487 tag) {
/* 1009 */     tag.method_10567("SelectionMode", (byte)this.mode[0]);
/*      */   }
/*      */ 
/*      */   
/*      */   public void loadSettings(class_2487 tag) {
/* 1014 */     this.mode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "SelectionMode", 1);
/*      */   }
/*      */ 
/*      */   
/*      */   public char iconChar() {
/* 1019 */     return '';
/*      */   }
/*      */ 
/*      */   
/*      */   public String keybindId() {
/* 1024 */     return "box_select";
/*      */   }
/*      */ 
/*      */   
/*      */   public int defaultKeybind() {
/* 1029 */     return 66;
/*      */   }
/*      */ 
/*      */   
/*      */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 1034 */     return EnumSet.of(AxiomPermission.TOOL_BOXSELECT);
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\box_select\BoxSelectTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */