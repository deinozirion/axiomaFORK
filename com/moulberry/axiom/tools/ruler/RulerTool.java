/*     */ package com.moulberry.axiom.tools.ruler;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.VersionUtilsNbt;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.tools.modelling.GizmoList;
/*     */ import com.moulberry.axiom.utils.ProjectedText;
/*     */ import imgui.ImGui;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.class_1922;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3726;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_638;
/*     */ import net.minecraft.class_9801;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RulerTool
/*     */   implements Tool
/*     */ {
/*  50 */   private static final int[] shapeMode = new int[] { 0 };
/*  51 */   private static final int[] displayMode = new int[] { 0 };
/*  52 */   private static int lastGizmoList = -1;
/*  53 */   private static final List<GizmoList> lines = new ArrayList<>();
/*  54 */   private static final List<RulerCircle> circles = new ArrayList<>();
/*     */   
/*  56 */   private class_2338 circleOrigin = null;
/*  57 */   private class_2350.class_2351 circleAxis = null;
/*     */   
/*  59 */   private static final int[] splitSegments = new int[] { 2 };
/*     */   
/*  61 */   private class_2338 minimum = null;
/*  62 */   private class_2338 maximum = null;
/*  63 */   private float totalLengthEuclidean = 0.0F;
/*  64 */   private int totalLengthManhattan = 0;
/*     */   
/*  66 */   private static int RULER_SHAPE_LINE = 0;
/*  67 */   private static int RULER_SHAPE_CIRCLE = 1;
/*     */ 
/*     */   
/*     */   public void reset() {
/*  71 */     this.circleOrigin = null;
/*  72 */     this.circleAxis = null;
/*  73 */     recalculate();
/*     */   }
/*     */   
/*     */   private void clear() {
/*  77 */     lines.clear();
/*  78 */     circles.clear();
/*  79 */     reset();
/*     */   }
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     RayCaster.RaycastResult result;
/*     */     boolean deselected;
/*  84 */     switch (action) {
/*     */       case RIGHT_MOUSE:
/*  86 */         result = Tool.raycastBlock(false, true, true);
/*  87 */         if (result != null) {
/*  88 */           if (shapeMode[0] == RULER_SHAPE_LINE) {
/*  89 */             for (GizmoList line : lines) {
/*  90 */               if (line.hasActiveGizmo()) {
/*  91 */                 for (GizmoList other : lines) {
/*  92 */                   if (line != other) {
/*  93 */                     other.deselectActiveGizmo();
/*     */                   }
/*     */                 } 
/*     */                 
/*  97 */                 line.addGizmo(class_243.method_24953((class_2382)result.blockPos()));
/*  98 */                 recalculate();
/*  99 */                 return UserAction.ActionResult.USED_STOP;
/*     */               } 
/*     */             } 
/*     */             
/* 103 */             GizmoList gizmoList = new GizmoList();
/* 104 */             gizmoList.addGizmo(class_243.method_24953((class_2382)result.blockPos()));
/* 105 */             lines.add(gizmoList);
/* 106 */             recalculate();
/* 107 */           } else if (shapeMode[0] == RULER_SHAPE_CIRCLE) {
/* 108 */             if (this.circleOrigin == null) {
/* 109 */               this.circleOrigin = result.blockPos();
/* 110 */               this.circleAxis = result.direction().method_10166();
/*     */             } else {
/* 112 */               for (RulerCircle circle : circles) {
/* 113 */                 (circle.center()).enableAxes = false;
/*     */               }
/*     */               
/* 116 */               switch (this.circleAxis) { default: throw new IncompatibleClassChangeError();
/*     */                 case RIGHT_MOUSE: 
/*     */                 case LEFT_MOUSE: 
/* 119 */                 case ESCAPE: break; }  class_2338 targetPos = new class_2338(result.blockPos().method_10263(), result.blockPos().method_10264(), this.circleOrigin.method_10260());
/*     */               
/* 121 */               if (!this.circleOrigin.equals(targetPos)) {
/* 122 */                 circles.add(new RulerCircle(this.circleOrigin, targetPos, this.circleAxis));
/*     */               }
/* 124 */               this.circleOrigin = null;
/* 125 */               this.circleAxis = null;
/*     */             } 
/*     */           } 
/*     */         }
/* 129 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case LEFT_MOUSE:
/* 132 */         if (shapeMode[0] == RULER_SHAPE_LINE) {
/* 133 */           for (GizmoList line : lines) {
/* 134 */             if (line.hasActiveGizmo()) {
/* 135 */               if (line.leftClick()) {
/* 136 */                 return UserAction.ActionResult.USED_STOP;
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 141 */           for (GizmoList line : lines) {
/* 142 */             if (line.leftClick()) {
/* 143 */               return UserAction.ActionResult.USED_STOP;
/*     */             }
/*     */           } 
/* 146 */         } else if (shapeMode[0] == RULER_SHAPE_CIRCLE) {
/* 147 */           for (RulerCircle circle : circles) {
/* 148 */             Gizmo gizmo = circle.center();
/* 149 */             if (gizmo.enableAxes && gizmo.leftClick()) {
/* 150 */               return UserAction.ActionResult.USED_STOP;
/*     */             }
/* 152 */             gizmo.enableAxes = false;
/*     */           } 
/*     */           
/* 155 */           for (RulerCircle circle : circles) {
/* 156 */             Gizmo gizmo = circle.center();
/* 157 */             if (gizmo.leftClick()) {
/* 158 */               for (RulerCircle other : circles) {
/* 159 */                 if (circle != other) {
/* 160 */                   (other.center()).enableAxes = false;
/*     */                 }
/*     */               } 
/* 163 */               return UserAction.ActionResult.USED_STOP;
/*     */             } 
/* 165 */             gizmo.enableAxes = false;
/*     */           } 
/*     */         } 
/*     */         
/* 169 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */       case ESCAPE:
/*     */       case ENTER:
/* 172 */         deselected = false;
/* 173 */         for (GizmoList line : lines) {
/* 174 */           deselected |= line.hasActiveGizmo();
/* 175 */           line.deselectActiveGizmo();
/*     */         } 
/* 177 */         for (RulerCircle circle : circles) {
/* 178 */           deselected |= (circle.center()).enableAxes;
/* 179 */           (circle.center()).enableAxes = false;
/*     */         } 
/* 181 */         if (deselected) {
/* 182 */           return UserAction.ActionResult.USED_STOP;
/*     */         }
/*     */         break;
/*     */       case DELETE:
/* 186 */         if (shapeMode[0] == RULER_SHAPE_LINE) {
/* 187 */           for (GizmoList line : lines) {
/* 188 */             if (line.hasActiveGizmo()) {
/* 189 */               line.delete();
/* 190 */               recalculate();
/* 191 */               return UserAction.ActionResult.USED_STOP;
/*     */             } 
/*     */           } 
/* 194 */         } else if (shapeMode[0] == RULER_SHAPE_CIRCLE && 
/* 195 */           circles.removeIf(circle -> (circle.center()).enableAxes)) {
/* 196 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         
/* 199 */         clear();
/*     */         break;
/*     */       case REDO:
/* 202 */         if (shapeMode[0] == RULER_SHAPE_LINE) {
/* 203 */           if (lastGizmoList >= 0 && lastGizmoList < lines.size()) {
/* 204 */             GizmoList line = lines.get(lastGizmoList);
/* 205 */             if (line.redo()) {
/* 206 */               recalculate();
/* 207 */               return UserAction.ActionResult.USED_STOP;
/*     */             } 
/*     */           } 
/* 210 */           for (GizmoList line : lines) {
/* 211 */             if (line.redo()) {
/* 212 */               recalculate();
/* 213 */               return UserAction.ActionResult.USED_STOP;
/*     */             } 
/*     */           } 
/*     */         } 
/* 217 */         return UserAction.ActionResult.USED_STOP;
/*     */       
/*     */       case UNDO:
/* 220 */         if (shapeMode[0] == RULER_SHAPE_LINE) {
/* 221 */           if (lastGizmoList >= 0 && lastGizmoList < lines.size()) {
/* 222 */             GizmoList line = lines.get(lastGizmoList);
/* 223 */             if (line.undo()) {
/* 224 */               recalculate();
/* 225 */               return UserAction.ActionResult.USED_STOP;
/*     */             } 
/*     */           } 
/* 228 */           for (GizmoList line : lines) {
/* 229 */             if (line.undo()) {
/* 230 */               recalculate();
/* 231 */               return UserAction.ActionResult.USED_STOP;
/*     */             } 
/*     */           } 
/* 234 */         } else if (shapeMode[0] == RULER_SHAPE_CIRCLE && 
/* 235 */           circles.removeIf(circle -> (circle.center()).enableAxes)) {
/* 236 */           return UserAction.ActionResult.USED_STOP;
/*     */         } 
/*     */         
/* 239 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/* 242 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 247 */     Selection.render(camera, time, matrices, projection, 4);
/*     */     
/* 249 */     boolean showRaycastOverlay = true;
/* 250 */     if (shapeMode[0] == RULER_SHAPE_LINE) {
/* 251 */       for (GizmoList line : lines) {
/* 252 */         if (line.hasGrabbedGizmo()) {
/* 253 */           showRaycastOverlay = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     int i;
/* 260 */     for (i = 0; i < lines.size(); i++) {
/* 261 */       GizmoList line = lines.get(i);
/* 262 */       if (line.isEmpty() && 
/* 263 */         lastGizmoList != i) {
/* 264 */         lines.remove(i);
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*     */     
/* 270 */     if (shapeMode[0] == RULER_SHAPE_LINE) {
/* 271 */       for (i = 0; i < lines.size(); i++) {
/* 272 */         GizmoList line = lines.get(i);
/* 273 */         if (line.updateGizmos(camera, time)) {
/* 274 */           recalculate();
/*     */         }
/* 276 */         line.renderGizmos(matrices, camera);
/*     */         
/* 278 */         if (line.hasActiveGizmo()) {
/* 279 */           lastGizmoList = i;
/*     */           
/* 281 */           Gizmo last = line.getGizmos().get(line.getGizmos().size() - 1);
/* 282 */           if (last.enableAxes && !last.isGrabbed()) {
/* 283 */             RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/* 284 */             if (result != null) {
/* 285 */               class_2338 target = result.blockPos();
/* 286 */               matrices.method_22903();
/* 287 */               matrices.method_22904(target.method_10263() - (camera.method_19326()).field_1352, target.method_10264() - (camera.method_19326()).field_1351, target.method_10260() - (camera.method_19326()).field_1350);
/*     */               
/* 289 */               AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */               
/* 291 */               VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 292 */               class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 293 */               class_4587.class_4665 pose = matrices.method_23760();
/*     */               
/* 295 */               class_2338 offsetTarget = last.getTargetPosition().method_10059((class_2382)target);
/*     */               
/* 297 */               class_243 fromVec = class_243.method_24953((class_2382)offsetTarget);
/* 298 */               class_243 toVec = new class_243(0.5D, 0.5D, 0.5D);
/* 299 */               Shapes.line(bufferBuilder, pose, 1.0F, 1.0F, 1.0F, fromVec, toVec);
/*     */               
/* 301 */               class_9801 meshData = provider.build();
/* 302 */               AxiomRenderer.setShaderColour(0.961F, 0.796F, 0.259F, 1.0F);
/* 303 */               AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, false);
/* 304 */               AxiomRenderer.setShaderColour(0.961F, 0.796F, 0.259F, 0.35F);
/* 305 */               AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_IGNORE_DEPTH, null, meshData, true);
/* 306 */               AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */               
/* 308 */               boolean displayDistance = (displayMode[0] == 1);
/* 309 */               ProjectedText.setupProjectedText();
/* 310 */               drawDistanceTextForLine(matrices, projection, displayDistance, offsetTarget, class_2338.field_10980, class_243.field_1353);
/* 311 */               ProjectedText.finishProjectedText();
/*     */               
/* 313 */               matrices.method_22909();
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 318 */     } else if (shapeMode[0] == RULER_SHAPE_CIRCLE) {
/* 319 */       if (!circles.isEmpty()) {
/* 320 */         class_243 lookDirection = Tool.getLookDirection();
/* 321 */         boolean isLeftDown = Tool.isMouseDown(0);
/* 322 */         boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/* 323 */         boolean showGizmo = (!EditorUI.isActive() || !isCtrlDown);
/* 324 */         boolean renderGizmos = showGizmo;
/* 325 */         boolean positionChanged = false;
/*     */         
/* 327 */         for (RulerCircle circle : circles) {
/* 328 */           Gizmo gizmo = circle.center();
/*     */           
/* 330 */           class_243 before = gizmo.getTargetVec();
/*     */           
/* 332 */           gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*     */           
/* 334 */           gizmo.setAxisDirections(((camera.method_19326()).field_1352 > gizmo.getTargetPosition().method_10263()), 
/* 335 */               ((camera.method_19326()).field_1351 > gizmo.getTargetPosition().method_10264()), 
/* 336 */               ((camera.method_19326()).field_1350 > gizmo.getTargetPosition().method_10260()));
/*     */           
/* 338 */           if (gizmo.isGrabbed()) {
/* 339 */             renderGizmos = true;
/* 340 */             showRaycastOverlay = false;
/*     */           } 
/*     */           
/* 343 */           class_243 after = gizmo.getTargetVec();
/*     */           
/* 345 */           if (!before.equals(after)) {
/* 346 */             positionChanged = true;
/*     */           }
/*     */         } 
/*     */         
/* 350 */         if (renderGizmos) {
/* 351 */           for (RulerCircle circle : circles) {
/* 352 */             circle.center().render(matrices, camera, isCtrlDown);
/*     */           }
/*     */         }
/*     */         
/* 356 */         if (positionChanged) {
/* 357 */           recalculate();
/*     */         }
/*     */       } 
/*     */       
/* 361 */       if (this.circleOrigin != null) {
/* 362 */         showRaycastOverlay = false;
/*     */         
/* 364 */         RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/* 365 */         if (result != null) {
/* 366 */           switch (this.circleAxis) { default: throw new IncompatibleClassChangeError();
/*     */             case RIGHT_MOUSE: 
/*     */             case LEFT_MOUSE: 
/* 369 */             case ESCAPE: break; }  class_2338 targetPos = new class_2338(result.blockPos().method_10263(), result.blockPos().method_10264(), this.circleOrigin.method_10260());
/*     */           
/* 371 */           RulerCircle rulerCircle = new RulerCircle(this.circleOrigin, targetPos, this.circleAxis);
/*     */           
/* 373 */           class_243 origin = result.getLocation();
/*     */           
/* 375 */           matrices.method_22903();
/* 376 */           matrices.method_22904(origin.field_1352 - (camera.method_19326()).field_1352, origin.field_1351 - (camera.method_19326()).field_1351, origin.field_1350 - (camera.method_19326()).field_1350);
/*     */           
/* 378 */           VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 379 */           class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 380 */           class_4587.class_4665 pose = matrices.method_23760();
/*     */           
/* 382 */           rulerCircle.drawLineFromCenterToEdge(bufferBuilder, pose, origin);
/*     */           
/* 384 */           class_9801 meshData = provider.build();
/* 385 */           AxiomRenderer.setShaderColour(0.961F, 0.796F, 0.259F, 1.0F);
/* 386 */           AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, false);
/* 387 */           AxiomRenderer.setShaderColour(0.961F, 0.796F, 0.259F, 0.35F);
/* 388 */           AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_IGNORE_DEPTH, null, meshData, true);
/* 389 */           AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */           
/* 391 */           boolean displayDistance = (displayMode[0] == 1);
/* 392 */           ProjectedText.setupProjectedText();
/* 393 */           drawDistanceTextForCircle(matrices, projection, rulerCircle, displayDistance, origin);
/* 394 */           ProjectedText.finishProjectedText();
/*     */           
/* 396 */           bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 397 */           rulerCircle.drawCircle(camera, matrices, (class_310.method_1551()).field_1687, bufferBuilder, -668862, origin);
/* 398 */           meshData = provider.build();
/* 399 */           AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, true);
/*     */           
/* 401 */           matrices.method_22909();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 406 */     if (showRaycastOverlay) {
/* 407 */       RayCaster.RaycastResult result = Tool.raycastBlock(false, true, true);
/* 408 */       Tool.renderRaycastOverlay(result, matrices, camera);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderPoints(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 413 */     if (lines.isEmpty() && circles.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 417 */     class_243 origin = camera.method_19326();
/*     */     
/* 419 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 420 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 421 */     buildLines(bufferBuilder, matrices, origin);
/*     */     
/* 423 */     class_9801 meshData = provider.build();
/*     */     
/* 425 */     AxiomRenderer.setShaderColour(1.0F, 0.1F, 0.1F, 1.0F);
/* 426 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH, null, meshData, false);
/* 427 */     AxiomRenderer.setShaderColour(1.0F, 0.1F, 0.1F, 0.35F);
/* 428 */     AxiomRenderer.renderPipeline(AxiomRenderPipelines.LINES_IGNORE_DEPTH, null, meshData, true);
/* 429 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 431 */     drawDistanceText(matrices, projection, origin);
/*     */     
/* 433 */     drawBlockOutlines(camera, matrices, origin);
/*     */   }
/*     */   
/*     */   private static void drawDistanceText(class_4587 matrix, Matrix4f projection, class_243 origin) {
/* 437 */     ProjectedText.setupProjectedText();
/*     */     
/* 439 */     boolean displayDistance = (displayMode[0] == 1);
/*     */     
/* 441 */     for (GizmoList line : lines) {
/* 442 */       drawDistanceTextForLines(matrix, projection, line, displayDistance, origin);
/*     */     }
/* 444 */     for (RulerCircle circle : circles) {
/* 445 */       drawDistanceTextForCircle(matrix, projection, circle, displayDistance, origin);
/*     */     }
/*     */     
/* 448 */     ProjectedText.finishProjectedText();
/*     */   }
/*     */   
/*     */   private static void drawDistanceTextForLines(class_4587 matrix, Matrix4f projection, GizmoList line, boolean displayDistance, class_243 origin) {
/* 452 */     List<Gizmo> gizmos = line.getGizmos();
/* 453 */     for (int i = 0; i < gizmos.size() - 1; i++) {
/* 454 */       class_2338 from = ((Gizmo)gizmos.get(i)).getTargetPosition();
/* 455 */       class_2338 to = ((Gizmo)gizmos.get(i + 1)).getTargetPosition();
/*     */       
/* 457 */       drawDistanceTextForLine(matrix, projection, displayDistance, to, from, origin);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void drawDistanceTextForLine(class_4587 matrix, Matrix4f projection, boolean displayDistance, class_2338 to, class_2338 from, class_243 origin) {
/* 462 */     float dx = (to.method_10263() - from.method_10263());
/* 463 */     float dy = (to.method_10264() - from.method_10264());
/* 464 */     float dz = (to.method_10260() - from.method_10260());
/*     */     
/* 466 */     if (displayDistance) {
/* 467 */       float distance = (float)Math.sqrt((dx * dx + dy * dy + dz * dz));
/*     */       
/* 469 */       if (distance > 1.0F) {
/* 470 */         ProjectedText.renderProjectedText(String.format("+%.1f", new Object[] { Float.valueOf(distance) }), matrix, projection, 
/* 471 */             (float)(from.method_10263() - origin.field_1352) + dx * 0.5F + 0.5F, 
/* 472 */             (float)(from.method_10264() - origin.field_1351) + dy * 0.5F + 0.5F, 
/* 473 */             (float)(from.method_10260() - origin.field_1350) + dz * 0.5F + 0.5F);
/*     */       }
/*     */     } else {
/* 476 */       int bx = Math.abs(to.method_10263() - from.method_10263()) + 1;
/* 477 */       int by = Math.abs(to.method_10264() - from.method_10264()) + 1;
/* 478 */       int bz = Math.abs(to.method_10260() - from.method_10260()) + 1;
/* 479 */       int distance = Math.max(bx, Math.max(by, bz));
/*     */       
/* 481 */       if (distance > 1) {
/* 482 */         ProjectedText.renderProjectedText(String.format("%d", new Object[] { Integer.valueOf(distance) }), matrix, projection, 
/* 483 */             (float)(from.method_10263() - origin.field_1352) + dx * 0.5F + 0.5F, 
/* 484 */             (float)(from.method_10264() - origin.field_1351) + dy * 0.5F + 0.5F, 
/* 485 */             (float)(from.method_10260() - origin.field_1350) + dz * 0.5F + 0.5F);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void drawDistanceTextForCircle(class_4587 matrix, Matrix4f projection, RulerCircle circle, boolean displayDistance, class_243 origin) {
/* 491 */     class_2338 from = circle.center().getTargetPosition();
/* 492 */     class_2338 to = from.method_10081(circle.offset());
/*     */     
/* 494 */     float dx = (to.method_10263() - from.method_10263());
/* 495 */     float dy = (to.method_10264() - from.method_10264());
/* 496 */     float dz = (to.method_10260() - from.method_10260());
/*     */     
/* 498 */     if (displayDistance) {
/* 499 */       float distance = (float)Math.sqrt((dx * dx + dy * dy + dz * dz));
/*     */       
/* 501 */       if (distance > 1.0F) {
/* 502 */         ProjectedText.renderProjectedText(String.format("r=%.1f", new Object[] { Float.valueOf(distance) }), matrix, projection, 
/* 503 */             (float)(from.method_10263() - origin.field_1352) + dx * 0.5F + 0.5F, 
/* 504 */             (float)(from.method_10264() - origin.field_1351) + dy * 0.5F + 0.5F, 
/* 505 */             (float)(from.method_10260() - origin.field_1350) + dz * 0.5F + 0.5F);
/*     */       }
/*     */       
/* 508 */       int radius = circle.radius();
/* 509 */       float circumference = (float)((radius * 2) * Math.PI);
/* 510 */       ProjectedText.renderProjectedText(String.format("c=%.1f", new Object[] { Float.valueOf(circumference) }), matrix, projection, (float)(to.method_10263() - origin.field_1352), (float)(to.method_10264() - origin.field_1351), (float)(to.method_10260() - origin.field_1350));
/*     */     } else {
/* 512 */       int bx = Math.abs(to.method_10263() - from.method_10263()) + 1;
/* 513 */       int by = Math.abs(to.method_10264() - from.method_10264()) + 1;
/* 514 */       int bz = Math.abs(to.method_10260() - from.method_10260()) + 1;
/* 515 */       int distance = Math.max(bx, Math.max(by, bz));
/*     */       
/* 517 */       if (distance > 1) {
/* 518 */         ProjectedText.renderProjectedText(String.format("r=%d", new Object[] { Integer.valueOf(distance) }), matrix, projection, 
/* 519 */             (float)(from.method_10263() - origin.field_1352) + dx * 0.5F + 0.5F, 
/* 520 */             (float)(from.method_10264() - origin.field_1351) + dy * 0.5F + 0.5F, 
/* 521 */             (float)(from.method_10260() - origin.field_1350) + dz * 0.5F + 0.5F);
/*     */       }
/*     */       
/* 524 */       int blockCountCircumference = circle.blockCount();
/* 525 */       ProjectedText.renderProjectedText(String.format("c=%d", new Object[] { Integer.valueOf(blockCountCircumference) }), matrix, projection, (float)(to.method_10263() - origin.field_1352), (float)(to.method_10264() - origin.field_1351), (float)(to.method_10260() - origin.field_1350));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void drawBlockOutlines(class_4184 camera, class_4587 matrices, class_243 origin) {
/* 530 */     class_638 level = (class_310.method_1551()).field_1687;
/* 531 */     if (level == null)
/*     */       return; 
/* 533 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 534 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*     */     
/* 536 */     for (GizmoList line : lines) {
/* 537 */       for (Gizmo gizmo : line.getGizmos()) {
/* 538 */         class_2338 point = gizmo.getTargetPosition();
/* 539 */         class_2680 blockState = level.method_8320(point);
/* 540 */         class_265 voxelShape = blockState.method_26172((class_1922)level, point, class_3726.method_16195(camera.method_19331()));
/*     */         
/* 542 */         matrices.method_22903();
/* 543 */         matrices.method_22904(point.method_10263() - origin.field_1352, point.method_10264() - origin.field_1351, point.method_10260() - origin.field_1350);
/* 544 */         Shapes.blockOutline(bufferBuilder, matrices.method_23760(), voxelShape, -16399395);
/* 545 */         matrices.method_22909();
/*     */       } 
/*     */     } 
/* 548 */     for (RulerCircle circle : circles) {
/* 549 */       circle.drawCircle(camera, matrices, level, bufferBuilder, -16399395, origin);
/*     */     }
/*     */     
/* 552 */     AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH.render(bufferBuilder.method_60794());
/*     */   }
/*     */   
/*     */   private static void buildLines(class_287 bufferBuilder, class_4587 matrices, class_243 origin) {
/* 556 */     class_4587.class_4665 pose = matrices.method_23760();
/*     */     
/* 558 */     for (GizmoList line : lines) {
/* 559 */       List<Gizmo> gizmos = line.getGizmos();
/* 560 */       for (int i = 0; i < gizmos.size() - 1; i++) {
/* 561 */         class_243 from = ((Gizmo)gizmos.get(i)).getTargetVec();
/* 562 */         class_243 to = ((Gizmo)gizmos.get(i + 1)).getTargetVec();
/* 563 */         Shapes.line(bufferBuilder, pose, 1.0F, 1.0F, 1.0F, from.method_1020(origin), to.method_1020(origin));
/*     */       } 
/*     */     } 
/* 566 */     for (RulerCircle circle : circles) {
/* 567 */       circle.drawLineFromCenterToEdge(bufferBuilder, pose, origin);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 573 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.ruler"));
/*     */     
/* 575 */     ImGuiHelper.combo("Mode", shapeMode, new String[] { "Lines", "Circle" });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 580 */     ImGuiHelper.combo(AxiomI18n.get("axiom.tool.ruler.display"), displayMode, new String[] {
/* 581 */           AxiomI18n.get("axiom.tool.ruler.display.block_count"), 
/* 582 */           AxiomI18n.get("axiom.tool.ruler.display.distance")
/*     */         });
/*     */     
/* 585 */     ImGuiHelper.separatorWithText("Actions");
/*     */     
/* 587 */     boolean canSelectedCenter = (this.minimum != null && this.maximum != null);
/* 588 */     if (!canSelectedCenter) ImGui.beginDisabled(); 
/* 589 */     if (ImGui.button(AxiomI18n.get("axiom.tool.ruler.select_center")) && canSelectedCenter) {
/* 590 */       Selection.clearSelection();
/*     */       
/* 592 */       int minX = Math.floorDiv(this.minimum.method_10263() + this.maximum.method_10263(), 2);
/* 593 */       int minY = Math.floorDiv(this.minimum.method_10264() + this.maximum.method_10264(), 2);
/* 594 */       int minZ = Math.floorDiv(this.minimum.method_10260() + this.maximum.method_10260(), 2);
/* 595 */       int maxX = ((this.maximum.method_10263() - this.minimum.method_10263() & 0x1) == 0) ? minX : (minX + 1);
/* 596 */       int maxY = ((this.maximum.method_10264() - this.minimum.method_10264() & 0x1) == 0) ? minY : (minY + 1);
/* 597 */       int maxZ = ((this.maximum.method_10260() - this.minimum.method_10260() & 0x1) == 0) ? minZ : (minZ + 1);
/*     */       
/* 599 */       Selection.addAABBWithHistory(new class_2338(minX, minY, minZ), new class_2338(maxX, maxY, maxZ), true);
/* 600 */       ToolManager.setToolSelected(false);
/*     */     } 
/* 602 */     if (ImGui.button(AxiomI18n.get("axiom.tool.ruler.split")) && canSelectedCenter) {
/* 603 */       ImGui.openPopup("##SplitPopup");
/*     */     }
/* 605 */     if (!canSelectedCenter) ImGui.endDisabled();
/*     */     
/* 607 */     if (ImGuiHelper.beginPopup("##SplitPopup")) {
/* 608 */       if (splitSegments[0] < 2) splitSegments[0] = 2; 
/* 609 */       ImGui.setNextItemWidth(100.0F);
/* 610 */       ImGui.sliderInt("Segments", splitSegments, 2, 16);
/*     */       
/* 612 */       boolean canSplit = false;
/*     */       
/* 614 */       for (GizmoList line : lines) {
/* 615 */         int index = line.getActiveGizmoIndex();
/* 616 */         if (index > 0) {
/* 617 */           canSplit = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 622 */       if (!canSplit) ImGui.beginDisabled(); 
/* 623 */       if (ImGui.button("Split") && canSplit) {
/* 624 */         for (GizmoList line : lines) {
/* 625 */           int index = line.getActiveGizmoIndex();
/* 626 */           if (index > 0) {
/* 627 */             Gizmo previousGizmo = line.getGizmos().get(index - 1);
/* 628 */             Gizmo selectedGizmo = line.getGizmos().get(index);
/*     */             
/* 630 */             class_243 from = previousGizmo.getTargetVec();
/* 631 */             class_243 to = selectedGizmo.getTargetVec();
/* 632 */             class_243 delta = to.method_1020(from);
/*     */             
/* 634 */             line.setActiveGizmo(index - 1);
/* 635 */             int segments = Math.max(2, splitSegments[0]);
/* 636 */             for (int i = 1; i < segments; i++) {
/* 637 */               float partial = i / segments;
/* 638 */               class_243 mid = from.method_1019(delta.method_1021(partial));
/* 639 */               line.addGizmo(mid);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/* 644 */       if (!canSplit) ImGui.endDisabled(); 
/* 645 */       ImGui.sameLine();
/* 646 */       if (ImGui.button("Cancel")) {
/* 647 */         ImGui.closeCurrentPopup();
/*     */       }
/* 649 */       ImGui.endPopup();
/*     */     } 
/*     */     
/* 652 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.ruler.information"));
/*     */     
/* 654 */     NumberFormat format = NumberFormat.getInstance();
/*     */     
/* 656 */     if (this.minimum == null || this.maximum == null) {
/* 657 */       ImGui.beginDisabled();
/* 658 */       ImGui.text(AxiomI18n.get("axiom.tool.ruler.no_information"));
/* 659 */       ImGui.endDisabled();
/*     */     } else {
/* 661 */       ImGui.text(AxiomI18n.get("axiom.tool.ruler.total_length_euclidean", new Object[] { String.format("%.2f", new Object[] { Float.valueOf(this.totalLengthEuclidean) }) }));
/* 662 */       ImGui.text(AxiomI18n.get("axiom.tool.ruler.total_length_manhattan", new Object[] { format.format(this.totalLengthManhattan) }));
/* 663 */       ImGui.text(AxiomI18n.get("axiom.tool.ruler.minimum", new Object[] { format
/* 664 */               .format(this.minimum.method_10263()), format.format(this.minimum.method_10264()), format.format(this.minimum.method_10260()) }));
/* 665 */       ImGui.text(AxiomI18n.get("axiom.tool.ruler.maximum", new Object[] { format
/* 666 */               .format(this.maximum.method_10263()), format.format(this.maximum.method_10264()), format.format(this.maximum.method_10260()) }));
/*     */       
/* 668 */       int boundingX = this.maximum.method_10263() - this.minimum.method_10263() + 1;
/* 669 */       int boundingY = this.maximum.method_10264() - this.minimum.method_10264() + 1;
/* 670 */       int boundingZ = this.maximum.method_10260() - this.minimum.method_10260() + 1;
/* 671 */       ImGui.text(AxiomI18n.get("axiom.tool.ruler.bounding_size", new Object[] { format
/* 672 */               .format(boundingX), format.format(boundingY), format.format(boundingZ) }));
/*     */     } 
/*     */     
/* 675 */     ImGuiHelper.separatorWithText(AxiomI18n.get("axiom.tool.ruler.points"));
/*     */     
/* 677 */     if (ImGui.button("Clear (Delete)")) {
/* 678 */       clear();
/*     */     }
/*     */   }
/*     */   
/*     */   private void recalculate() {
/* 683 */     this.totalLengthEuclidean = 0.0F;
/* 684 */     this.totalLengthManhattan = 0;
/* 685 */     this.minimum = null;
/* 686 */     this.maximum = null;
/*     */     
/* 688 */     for (GizmoList line : lines) {
/* 689 */       List<Gizmo> gizmos = line.getGizmos();
/* 690 */       if (gizmos.isEmpty()) {
/*     */         continue;
/*     */       }
/*     */       
/* 694 */       for (int i = 0; i < gizmos.size() - 1; i++) {
/* 695 */         class_2338 one = ((Gizmo)gizmos.get(i)).getTargetPosition();
/* 696 */         class_2338 two = ((Gizmo)gizmos.get(i + 1)).getTargetPosition();
/*     */         
/* 698 */         this.totalLengthEuclidean = (float)(this.totalLengthEuclidean + Math.sqrt(one.method_10262((class_2382)two)));
/* 699 */         this.totalLengthManhattan += one.method_19455((class_2382)two);
/*     */       } 
/*     */       
/* 702 */       if (this.minimum == null) {
/* 703 */         this.minimum = ((Gizmo)gizmos.get(0)).getTargetPosition();
/*     */       }
/* 705 */       if (this.maximum == null) {
/* 706 */         this.maximum = ((Gizmo)gizmos.get(0)).getTargetPosition();
/*     */       }
/* 708 */       for (Gizmo gizmo : gizmos) {
/* 709 */         class_2338 point = gizmo.getTargetPosition();
/* 710 */         this
/*     */ 
/*     */           
/* 713 */           .minimum = new class_2338(Math.min(this.minimum.method_10263(), point.method_10263()), Math.min(this.minimum.method_10264(), point.method_10264()), Math.min(this.minimum.method_10260(), point.method_10260()));
/*     */         
/* 715 */         this
/*     */ 
/*     */           
/* 718 */           .maximum = new class_2338(Math.max(this.maximum.method_10263(), point.method_10263()), Math.max(this.maximum.method_10264(), point.method_10264()), Math.max(this.maximum.method_10260(), point.method_10260()));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String name() {
/* 726 */     return AxiomI18n.get("axiom.tool.ruler");
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {
/* 731 */     tag.method_10569("DisplayMode", displayMode[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {
/* 736 */     displayMode[0] = VersionUtilsNbt.helperCompoundTagGetIntOr(tag, "DisplayMode", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 741 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 746 */     return "ruler";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 751 */     return EnumSet.of(AxiomPermission.TOOL_RULER);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\ruler\RulerTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */