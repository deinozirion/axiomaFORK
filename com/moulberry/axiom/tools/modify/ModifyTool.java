/*     */ package com.moulberry.axiom.tools.modify;
/*     */ 
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.clipboard.SelectionHistoryElement;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.editor.ImGuiHelper;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.funcinterfaces.TriIntPredicate;
/*     */ import com.moulberry.axiom.hooks.ScreenRenderHook;
/*     */ import com.moulberry.axiom.i18n.AxiomI18n;
/*     */ import com.moulberry.axiom.mask.MaskContext;
/*     */ import com.moulberry.axiom.mask.MaskElement;
/*     */ import com.moulberry.axiom.mask.MaskManager;
/*     */ import com.moulberry.axiom.mask.elements.ConstantMaskElement;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.restrictions.AxiomPermission;
/*     */ import com.moulberry.axiom.scaling.RotSprite;
/*     */ import com.moulberry.axiom.scaling.Scale3x;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import com.moulberry.axiom.utils.ProjectedText;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import com.moulberry.axiom.world_modification.undo.AdditionalUndoOperation;
/*     */ import imgui.ImGui;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.Arrays;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_124;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_2487;
/*     */ import net.minecraft.class_2561;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector4f;
/*     */ 
/*     */ public class ModifyTool implements Tool {
/*  59 */   private final int[] mode = new int[] { 0 };
/*     */ 
/*     */   
/*  62 */   private final int[] revolveAngle = new int[] { 360 };
/*  63 */   private final int[] axis = new int[] { 1 };
/*     */ 
/*     */   
/*  66 */   private final int[] count = new int[] { 1 };
/*  67 */   private final int[] translationType = new int[] { 0 };
/*  68 */   private final int[] translationX = new int[] { 1 };
/*  69 */   private final int[] translationY = new int[] { 0 };
/*  70 */   private final int[] translationZ = new int[] { 0 };
/*     */ 
/*     */   
/*  73 */   private final int[] rotationCount = new int[] { 7 };
/*  74 */   private final int[] rotationType = new int[] { 0 };
/*  75 */   private final int[] rotationX = new int[] { 0 };
/*  76 */   private final int[] rotationY = new int[] { 45 };
/*  77 */   private final int[] rotationZ = new int[] { 0 };
/*     */   private boolean arrayRotateAddTranslation = false;
/*  79 */   private final int[] arrayRotateTranslationX = new int[] { 0 };
/*  80 */   private final int[] arrayRotateTranslationY = new int[] { 7 };
/*  81 */   private final int[] arrayRotateTranslationZ = new int[] { 0 };
/*     */ 
/*     */   
/*  84 */   private final int[] twistDegrees = new int[] { 45 };
/*  85 */   private final float[] twistAxis = new float[] { 0.0F, 1.0F, 0.0F };
/*     */ 
/*     */   
/*     */   public void reset() {}
/*     */ 
/*     */   
/*     */   public UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     int mode;
/*  93 */     switch (action) {
/*     */       case field_11048:
/*  95 */         mode = this.mode[0];
/*  96 */         if (mode == 0) {
/*  97 */           rightClickRevolve();
/*  98 */         } else if (mode == 1) {
/*  99 */           rightClickArrayTranslate();
/* 100 */         } else if (mode == 2) {
/* 101 */           rightClickArrayRotate();
/* 102 */         } else if (mode == 3) {
/* 103 */           rightClickTwist();
/*     */         } 
/* 105 */         return UserAction.ActionResult.USED_STOP;
/*     */     } 
/*     */     
/* 108 */     return UserAction.ActionResult.NOT_HANDLED;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static TriIntPredicate createMaskPredicate() {
/* 114 */     MaskElement maskElement = MaskManager.getDestMaskWithoutDefaultSelection();
/* 115 */     if (maskElement instanceof ConstantMaskElement) { ConstantMaskElement constantMaskElement = (ConstantMaskElement)maskElement;
/* 116 */       if (constantMaskElement.getConstant()) {
/* 117 */         return (x, y, z) -> true;
/*     */       }
/* 119 */       return null; }
/*     */ 
/*     */     
/* 122 */     MaskContext maskContext = new MaskContext((class_1937)Objects.requireNonNull((class_310.method_1551()).field_1687));
/* 123 */     return (x, y, z) -> {
/*     */         maskContext.reset();
/*     */         return maskElement.test(maskContext, x, y, z);
/*     */       };
/*     */   }
/*     */   
/*     */   public void rightClickRevolve() {
/* 130 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/* 131 */     if (result == null) {
/*     */       return;
/*     */     }
/*     */     
/* 135 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/* 136 */     if (selectionBuffer.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 140 */     class_638 level = (class_310.method_1551()).field_1687;
/* 141 */     if (level == null) {
/*     */       return;
/*     */     }
/*     */     
/* 145 */     class_2338 translation = class_2338.field_10980;
/* 146 */     if (this.arrayRotateAddTranslation) {
/* 147 */       translation = new class_2338(this.arrayRotateTranslationX[0], this.arrayRotateTranslationY[0], this.arrayRotateTranslationZ[0]);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 154 */     TriIntPredicate mask = createMaskPredicate();
/* 155 */     if (mask == null) {
/*     */       return;
/*     */     }
/*     */     
/* 159 */     double angle = Math.toRadians(this.revolveAngle[0]);
/* 160 */     int axis = this.axis[0];
/* 161 */     ChunkedBlockRegion chunkedBlockRegion = ModifyRevolve.revolve((class_1937)level, selectionBuffer, result.blockPos(), angle, axis, translation, mask);
/* 162 */     if (chunkedBlockRegion.isEmpty())
/*     */       return; 
/* 164 */     SelectionHistoryElement historyElement = Selection.getSelectionBuffer().createHistoryElement();
/*     */     
/* 166 */     Selection.clearSelection();
/*     */     
/* 168 */     String countString = NumberFormat.getInstance().format(chunkedBlockRegion.count());
/* 169 */     String historyDescription = AxiomI18n.get("axiom.history_description.modified", new Object[] { countString });
/* 170 */     RegionHelper.pushBlockRegionChange(chunkedBlockRegion, null, historyDescription, 0, (AdditionalUndoOperation)historyElement);
/*     */   }
/*     */   public void rightClickArrayTranslate() {
/*     */     int deltaX, deltaY, deltaZ;
/* 174 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/* 175 */     if (result == null) {
/*     */       return;
/*     */     }
/*     */     
/* 179 */     class_638 level = (class_310.method_1551()).field_1687;
/* 180 */     if (level == null) {
/*     */       return;
/*     */     }
/*     */     
/* 184 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/* 185 */     class_2338 max = selectionBuffer.max();
/* 186 */     class_2338 min = selectionBuffer.min();
/* 187 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/*     */       return;
/*     */     }
/*     */     
/* 191 */     TriIntPredicate mask = createMaskPredicate();
/* 192 */     if (mask == null) {
/*     */       return;
/*     */     }
/*     */     
/* 196 */     ChunkedBlockRegion chunkedBlockRegion = new ChunkedBlockRegion();
/*     */     
/* 198 */     int count = this.count[0];
/*     */     
/* 200 */     if (this.translationType[0] == 0) {
/* 201 */       deltaX = this.translationX[0] * (max.method_10263() - min.method_10263() + 1);
/* 202 */       deltaY = this.translationY[0] * (max.method_10264() - min.method_10264() + 1);
/* 203 */       deltaZ = this.translationZ[0] * (max.method_10260() - min.method_10260() + 1);
/*     */     } else {
/* 205 */       deltaX = this.translationX[0];
/* 206 */       deltaY = this.translationY[0];
/* 207 */       deltaZ = this.translationZ[0];
/*     */     } 
/*     */     
/* 210 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 211 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/* 212 */       int minX = aabb.min().method_10263();
/* 213 */       int minY = aabb.min().method_10264();
/* 214 */       int minZ = aabb.min().method_10260();
/* 215 */       int maxX = aabb.max().method_10263();
/* 216 */       int maxY = aabb.max().method_10264();
/* 217 */       int maxZ = aabb.max().method_10260();
/*     */       
/* 219 */       for (int x = minX; x <= maxX; x++) {
/* 220 */         for (int y = minY; y <= maxY; y++) {
/* 221 */           for (int z = minZ; z <= maxZ; z++) {
/* 222 */             class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */             
/* 224 */             for (int i = 1; i < count + 1; i++) {
/* 225 */               if (mask.test(x + deltaX * i, y + deltaY * i, z + deltaZ * i))
/*     */               {
/*     */                 
/* 228 */                 chunkedBlockRegion.addBlockWithoutDirty(x + deltaX * i, y + deltaY * i, z + deltaZ * i, blockState); } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }  }
/* 233 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/* 234 */       set.forEach((x, y, z) -> {
/*     */             class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */             
/*     */             for (int i = 1; i < count + 1; i++) {
/*     */               if (mask.test(x + deltaX * i, y + deltaY * i, z + deltaZ * i)) {
/*     */                 chunkedBlockRegion.addBlockWithoutDirty(x + deltaX * i, y + deltaY * i, z + deltaZ * i, blockState);
/*     */               }
/*     */             } 
/*     */           }); }
/*     */ 
/*     */     
/* 245 */     SelectionHistoryElement historyElement = Selection.getSelectionBuffer().createHistoryElement();
/*     */     
/* 247 */     Selection.move(deltaX * count, deltaY * count, deltaZ * count, false);
/*     */     
/* 249 */     String countString = NumberFormat.getInstance().format(chunkedBlockRegion.count());
/* 250 */     String historyDescription = AxiomI18n.get("axiom.history_description.modified", new Object[] { countString });
/* 251 */     RegionHelper.pushBlockRegionChange(chunkedBlockRegion, null, historyDescription, 0, (AdditionalUndoOperation)historyElement);
/*     */   }
/*     */   public void rightClickArrayRotate() {
/*     */     float rotationX, rotationY, rotationZ;
/* 255 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/* 256 */     if (result == null) {
/*     */       return;
/*     */     }
/*     */     
/* 260 */     class_638 level = (class_310.method_1551()).field_1687;
/* 261 */     if (level == null) {
/*     */       return;
/*     */     }
/*     */     
/* 265 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/* 266 */     class_2338 max = selectionBuffer.max();
/* 267 */     class_2338 min = selectionBuffer.min();
/* 268 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/*     */       return;
/*     */     }
/*     */     
/* 272 */     int offsetX = Math.floorDiv(max.method_10263() + min.method_10263(), 2);
/* 273 */     int offsetY = Math.floorDiv(max.method_10264() + min.method_10264(), 2);
/* 274 */     int offsetZ = Math.floorDiv(max.method_10260() + min.method_10260(), 2);
/*     */     
/* 276 */     ChunkedBlockRegion in = new ChunkedBlockRegion();
/*     */     
/* 278 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 279 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/* 280 */       int minX = aabb.min().method_10263();
/* 281 */       int minY = aabb.min().method_10264();
/* 282 */       int minZ = aabb.min().method_10260();
/* 283 */       int maxX = aabb.max().method_10263();
/* 284 */       int maxY = aabb.max().method_10264();
/* 285 */       int maxZ = aabb.max().method_10260();
/*     */       
/* 287 */       for (int x = minX; x <= maxX; x++) {
/* 288 */         for (int y = minY; y <= maxY; y++) {
/* 289 */           for (int z = minZ; z <= maxZ; z++) {
/* 290 */             class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */             
/* 292 */             if (!blockState.method_26215()) {
/* 293 */               in.addBlockWithoutDirty(x - offsetX, y - offsetY, z - offsetZ, blockState);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }  }
/* 298 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/* 299 */       set.forEach((x, y, z) -> {
/*     */             class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */             
/*     */             if (!blockState.method_26215()) {
/*     */               in.addBlockWithoutDirty(x - offsetX, y - offsetY, z - offsetZ, blockState);
/*     */             }
/*     */           }); }
/*     */     
/* 307 */     ChunkedBlockRegion scaled = Scale3x.scale3x(in, false);
/*     */     
/* 309 */     int deltaX = result.blockPos().method_10263() - offsetX;
/* 310 */     int deltaY = result.blockPos().method_10264() - offsetY;
/* 311 */     int deltaZ = result.blockPos().method_10260() - offsetZ;
/*     */     
/* 313 */     ChunkedBlockRegion out = new ChunkedBlockRegion();
/*     */     
/* 315 */     int rotationCount = this.rotationCount[0];
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 320 */     if (this.rotationType[0] == 0) {
/* 321 */       rotationX = 0.0F;
/* 322 */       rotationY = 6.2831855F / (rotationCount + 1);
/* 323 */       rotationZ = 0.0F;
/*     */     } else {
/* 325 */       rotationX = (float)Math.toRadians(this.rotationX[0]);
/* 326 */       rotationY = (float)Math.toRadians(this.rotationY[0]);
/* 327 */       rotationZ = (float)Math.toRadians(this.rotationZ[0]);
/*     */     } 
/*     */     
/* 330 */     for (int i = 1; i <= rotationCount; i++) {
/* 331 */       Matrix4f matrix4f = new Matrix4f();
/* 332 */       matrix4f.rotateYXZ(rotationY * i, rotationX * i, rotationZ * i);
/*     */       
/* 334 */       Vector4f offset = new Vector4f(deltaX, deltaY, deltaZ, 1.0F);
/* 335 */       matrix4f.transform(offset);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 340 */       class_2338 position = new class_2338(result.blockPos().method_10263() - Math.round(offset.x), result.blockPos().method_10264() - Math.round(offset.y), result.blockPos().method_10260() - Math.round(offset.z));
/*     */ 
/*     */       
/* 343 */       if (this.arrayRotateAddTranslation) {
/* 344 */         position = position.method_10069(
/* 345 */             Math.round((this.arrayRotateTranslationX[0] * i) / rotationCount), 
/* 346 */             Math.round((this.arrayRotateTranslationY[0] * i) / rotationCount), 
/* 347 */             Math.round((this.arrayRotateTranslationZ[0] * i) / rotationCount));
/*     */       }
/*     */ 
/*     */       
/* 351 */       RotSprite.rotateCachedWithOutput(scaled, matrix4f, out, position.method_10263(), position.method_10264(), position.method_10260());
/*     */     } 
/*     */     
/* 354 */     MaskElement maskElement = MaskManager.getDestMaskWithoutDefaultSelection();
/* 355 */     if (maskElement instanceof ConstantMaskElement) { ConstantMaskElement constantMaskElement = (ConstantMaskElement)maskElement;
/* 356 */       if (!constantMaskElement.getConstant()) {
/*     */         return;
/*     */       } }
/*     */     else
/* 360 */     { MaskContext maskContext = new MaskContext((class_1937)Objects.requireNonNull((class_310.method_1551()).field_1687));
/* 361 */       ChunkedBlockRegion checkMaskIn = out;
/* 362 */       ChunkedBlockRegion checkMaskOut = new ChunkedBlockRegion();
/*     */       
/* 364 */       checkMaskIn.forEachEntry((x, y, z, blockState) -> {
/*     */             if (maskElement.test(maskContext.reset(), x, y, z)) {
/*     */               checkMaskOut.addBlockWithoutDirty(x, y, z, blockState);
/*     */             }
/*     */           });
/*     */       
/* 370 */       out = checkMaskOut; }
/*     */ 
/*     */     
/* 373 */     SelectionHistoryElement historyElement = Selection.getSelectionBuffer().createHistoryElement();
/*     */     
/* 375 */     Selection.clearSelection();
/*     */     
/* 377 */     String countString = NumberFormat.getInstance().format(out.count());
/* 378 */     String historyDescription = AxiomI18n.get("axiom.history_description.modified", new Object[] { countString });
/* 379 */     RegionHelper.pushBlockRegionChange(out, null, historyDescription, 0, (AdditionalUndoOperation)historyElement);
/*     */   }
/*     */   
/*     */   public void rightClickTwist() {
/* 383 */     class_638 level = (class_310.method_1551()).field_1687;
/* 384 */     if (level == null) {
/*     */       return;
/*     */     }
/*     */     
/* 388 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/* 389 */     class_2338 max = selectionBuffer.max();
/* 390 */     class_2338 min = selectionBuffer.min();
/* 391 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/*     */       return;
/*     */     }
/*     */     
/* 395 */     float angleDegrees = this.twistDegrees[0];
/* 396 */     float axisX = this.twistAxis[0];
/* 397 */     float axisY = this.twistAxis[1];
/* 398 */     float axisZ = this.twistAxis[2];
/* 399 */     float invLength = 1.0F / (float)Math.sqrt((axisX * axisX + axisY * axisY + axisZ * axisZ));
/* 400 */     if (!Float.isFinite(invLength)) {
/*     */       return;
/*     */     }
/*     */     
/* 404 */     axisX *= invLength;
/* 405 */     axisY *= invLength;
/* 406 */     axisZ *= invLength;
/*     */     
/* 408 */     TriIntPredicate mask = createMaskPredicate();
/* 409 */     if (mask == null) {
/*     */       return;
/*     */     }
/*     */     
/* 413 */     ChunkedBlockRegion out = ModifyTwist.twist(angleDegrees, axisX, axisY, axisZ, mask);
/* 414 */     if (out == null) {
/*     */       return;
/*     */     }
/*     */     
/* 418 */     SelectionHistoryElement historyElement = Selection.getSelectionBuffer().createHistoryElement();
/*     */     
/* 420 */     Selection.clearSelection();
/*     */     
/* 422 */     String countString = NumberFormat.getInstance().format(out.count());
/* 423 */     String historyDescription = AxiomI18n.get("axiom.history_description.modified", new Object[] { countString });
/* 424 */     RegionHelper.pushBlockRegionChange(out, null, historyDescription, 0, (AdditionalUndoOperation)historyElement);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 429 */     Selection.render(camera, time, matrices, projection, 7);
/*     */     
/* 431 */     int mode = this.mode[0];
/* 432 */     if (mode == 0) {
/* 433 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/* 434 */       if (result == null) {
/*     */         return;
/*     */       }
/* 437 */       renderRevolveOverlay(camera, matrices, projection, result, this.axis[0]);
/* 438 */     } else if (mode == 1) {
/* 439 */       renderArrayTranslateOverlay(camera, matrices, projection);
/* 440 */     } else if (mode == 2) {
/* 441 */       int axis; RayCaster.RaycastResult result = Tool.raycastBlock();
/* 442 */       if (result == null) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 447 */       if (this.rotationType[0] == 0) {
/* 448 */         axis = 1;
/* 449 */       } else if (this.rotationX[0] != 0 && this.rotationY[0] == 0 && this.rotationZ[0] == 0) {
/* 450 */         axis = 0;
/* 451 */       } else if (this.rotationX[0] == 0 && this.rotationY[0] != 0 && this.rotationZ[0] == 0) {
/* 452 */         axis = 1;
/* 453 */       } else if (this.rotationX[0] == 0 && this.rotationY[0] == 0 && this.rotationZ[0] != 0) {
/* 454 */         axis = 2;
/*     */       } else {
/* 456 */         axis = -1;
/*     */       } 
/*     */       
/* 459 */       if (axis >= 0) {
/* 460 */         renderRevolveOverlay(camera, matrices, projection, result, axis);
/*     */       }
/* 462 */       renderArrayRotateOverlay(camera, matrices, projection, result);
/* 463 */     } else if (mode == 3) {
/* 464 */       renderTwistOverlay(camera, matrices, projection);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void renderRevolveOverlay(class_4184 camera, class_4587 matrices, Matrix4f projection, RayCaster.RaycastResult result, int axis) {
/* 469 */     class_2338 offsetTarget = result.blockPos().method_10093(result.direction());
/*     */     
/* 471 */     class_2338 center = Selection.getSelectionBuffer().center();
/* 472 */     class_2338 min = Selection.getSelectionBuffer().min();
/* 473 */     class_2338 max = Selection.getSelectionBuffer().max();
/* 474 */     if (center != null && min != null && max != null) {
/*     */       class_2338 target;
/* 476 */       if (axis == 0) {
/* 477 */         int x = Math.max(min.method_10263(), Math.min(max.method_10263(), offsetTarget.method_10263()));
/* 478 */         target = new class_2338(x, result.blockPos().method_10264(), result.blockPos().method_10260());
/* 479 */       } else if (axis == 1) {
/* 480 */         int y = Math.max(min.method_10264(), Math.min(max.method_10264(), offsetTarget.method_10264()));
/* 481 */         target = new class_2338(result.blockPos().method_10263(), y, result.blockPos().method_10260());
/*     */       } else {
/* 483 */         int z = Math.max(min.method_10260(), Math.min(max.method_10260(), offsetTarget.method_10260()));
/* 484 */         target = new class_2338(result.blockPos().method_10263(), result.blockPos().method_10264(), z);
/*     */       } 
/*     */       
/* 487 */       class_2338 furthest = PositionUtils.findFurthestPoint(min, max, target);
/* 488 */       class_2338 furthestDelta = furthest.method_10059((class_2382)target);
/* 489 */       class_2338 opposite = target.method_10059((class_2382)furthestDelta);
/*     */       
/* 491 */       if (axis == 0) {
/* 492 */         opposite = new class_2338(target.method_10263(), opposite.method_10264(), opposite.method_10260());
/* 493 */       } else if (axis == 1) {
/* 494 */         opposite = new class_2338(opposite.method_10263(), target.method_10264(), opposite.method_10260());
/* 495 */       } else if (axis == 2) {
/* 496 */         opposite = new class_2338(opposite.method_10263(), opposite.method_10264(), target.method_10260());
/*     */       } 
/*     */       
/* 499 */       class_2338 closest = PositionUtils.findClosestPoint(min, max, target);
/*     */ 
/*     */       
/* 502 */       matrices.method_22903();
/* 503 */       matrices.method_22904(target.method_10263() - (camera.method_19326()).field_1352, target.method_10264() - (camera.method_19326()).field_1351, target.method_10260() - (camera.method_19326()).field_1350);
/*     */       
/* 505 */       class_243 inner = class_243.method_24954((class_2382)closest.method_10059((class_2382)target));
/* 506 */       float innerLength = (float)inner.method_1033();
/* 507 */       class_243 delta = inner.method_1029();
/* 508 */       inner = inner.method_1031(0.5D - delta.field_1352 * 0.5D, 0.5D - delta.field_1351 * 0.5D, 0.5D - delta.field_1350 * 0.5D);
/*     */       
/* 510 */       class_243 outer = class_243.method_24954((class_2382)opposite.method_10059((class_2382)target));
/* 511 */       float outerLength = (float)outer.method_1033();
/* 512 */       delta = outer.method_1029();
/* 513 */       outer = outer.method_1031(0.5D + delta.field_1352 * 0.5D, 0.5D + delta.field_1351 * 0.5D, 0.5D + delta.field_1350 * 0.5D);
/*     */       
/* 515 */       AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */       
/* 517 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 518 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 519 */       class_4587.class_4665 pose = matrices.method_23760();
/*     */ 
/*     */       
/* 522 */       drawLine(bufferBuilder, pose, 0.5F, 0.5F, 0.5F, (float)outer.field_1352, (float)outer.field_1351, (float)outer.field_1350, true);
/*     */ 
/*     */ 
/*     */       
/* 526 */       drawLine(bufferBuilder, pose, 0.5F, 0.5F, 0.5F, (float)inner.field_1352, (float)inner.field_1351, (float)inner.field_1350, false);
/*     */ 
/*     */ 
/*     */       
/* 530 */       float centerX = 0.5F;
/* 531 */       float centerY = 0.5F;
/* 532 */       float centerZ = 0.5F;
/* 533 */       float lastX = 0.0F;
/* 534 */       float lastZ = 1.0F;
/* 535 */       for (int i = 1; i <= 360; i++) {
/* 536 */         float x = (float)Math.sin(Math.toRadians(i));
/* 537 */         float z = (float)Math.cos(Math.toRadians(i));
/*     */         
/* 539 */         if (axis == 0) {
/* 540 */           drawLine(bufferBuilder, pose, centerX, centerY + lastX * outerLength, centerZ + lastZ * outerLength, centerX, centerY + x * outerLength, centerZ + z * outerLength, true);
/*     */ 
/*     */           
/* 543 */           drawLine(bufferBuilder, pose, centerX, centerY + lastX * innerLength, centerZ + lastZ * innerLength, centerX, centerY + x * innerLength, centerZ + z * innerLength, false);
/*     */         
/*     */         }
/* 546 */         else if (axis == 1) {
/* 547 */           drawLine(bufferBuilder, pose, centerX + lastX * outerLength, centerY, centerZ + lastZ * outerLength, centerX + x * outerLength, centerY, centerZ + z * outerLength, true);
/*     */ 
/*     */           
/* 550 */           drawLine(bufferBuilder, pose, centerX + lastX * innerLength, centerY, centerZ + lastZ * innerLength, centerX + x * innerLength, centerY, centerZ + z * innerLength, false);
/*     */         
/*     */         }
/* 553 */         else if (axis == 2) {
/* 554 */           drawLine(bufferBuilder, pose, centerX + lastX * outerLength, centerY + lastZ * outerLength, centerZ, centerX + x * outerLength, centerY + z * outerLength, centerZ, true);
/*     */ 
/*     */           
/* 557 */           drawLine(bufferBuilder, pose, centerX + lastX * innerLength, centerY + lastZ * innerLength, centerZ, centerX + x * innerLength, centerY + z * innerLength, centerZ, false);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 562 */         lastX = x;
/* 563 */         lastZ = z;
/*     */       } 
/*     */       
/* 566 */       AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*     */ 
/*     */       
/* 569 */       ProjectedText.setupProjectedText();
/* 570 */       ProjectedText.renderProjectedText(String.format("%.1f", new Object[] { Float.valueOf(outerLength) }), matrices, projection, (opposite
/* 571 */           .method_10263() - target.method_10263()) / 2.0F + 0.5F, (opposite.method_10264() - target.method_10264()) / 2.0F + 0.5F, (opposite
/* 572 */           .method_10260() - target.method_10260()) / 2.0F + 0.5F);
/* 573 */       if (innerLength >= 0.25D) {
/* 574 */         ProjectedText.renderProjectedText(String.format("%.1f", new Object[] { Float.valueOf(innerLength) }), matrices, projection, (closest
/* 575 */             .method_10263() - target.method_10263()) / 2.0F + 0.5F, (closest.method_10264() - target.method_10264()) / 2.0F + 0.5F, (closest
/* 576 */             .method_10260() - target.method_10260()) / 2.0F + 0.5F);
/*     */       }
/* 578 */       ProjectedText.finishProjectedText();
/*     */       
/* 580 */       matrices.method_22909();
/*     */ 
/*     */       
/* 583 */       if (axis == 0) {
/* 584 */         ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Offset: ").method_27692(class_124.field_1054)
/* 585 */             .method_10852((class_2561)class_2561.method_43470("" + result.blockPos().method_10264() - center.method_10264() + " ").method_27692(class_124.field_1060))
/* 586 */             .method_10852((class_2561)class_2561.method_43470("" + result.blockPos().method_10260() - center.method_10260()).method_27692(class_124.field_1075)));
/* 587 */       } else if (axis == 1) {
/* 588 */         ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Offset: ").method_27692(class_124.field_1054)
/* 589 */             .method_10852((class_2561)class_2561.method_43470("" + result.blockPos().method_10263() - center.method_10263() + " ").method_27692(class_124.field_1061))
/* 590 */             .method_10852((class_2561)class_2561.method_43470("" + result.blockPos().method_10260() - center.method_10260()).method_27692(class_124.field_1075)));
/* 591 */       } else if (axis == 2) {
/* 592 */         ScreenRenderHook.setOverlayText((class_2561)class_2561.method_43470("Offset: ").method_27692(class_124.field_1054)
/* 593 */             .method_10852((class_2561)class_2561.method_43470("" + result.blockPos().method_10263() - center.method_10263() + " ").method_27692(class_124.field_1061))
/* 594 */             .method_10852((class_2561)class_2561.method_43470("" + result.blockPos().method_10264() - center.method_10264()).method_27692(class_124.field_1060)));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderArrayTranslateOverlay(class_4184 camera, class_4587 matrices, Matrix4f projection) {
/* 601 */     int deltaX, deltaY, deltaZ, count = this.count[0];
/*     */     
/* 603 */     if (count > 100) {
/*     */       return;
/*     */     }
/*     */     
/* 607 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/* 608 */     class_2338 max = selectionBuffer.max();
/* 609 */     class_2338 min = selectionBuffer.min();
/* 610 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 615 */     if (this.translationType[0] == 0) {
/* 616 */       deltaX = this.translationX[0] * (max.method_10263() - min.method_10263() + 1);
/* 617 */       deltaY = this.translationY[0] * (max.method_10264() - min.method_10264() + 1);
/* 618 */       deltaZ = this.translationZ[0] * (max.method_10260() - min.method_10260() + 1);
/*     */     } else {
/* 620 */       deltaX = this.translationX[0];
/* 621 */       deltaY = this.translationY[0];
/* 622 */       deltaZ = this.translationZ[0];
/*     */     } 
/*     */ 
/*     */     
/* 626 */     matrices.method_22903();
/* 627 */     matrices.method_22904(min.method_10263() - (camera.method_19326()).field_1352, min.method_10264() - (camera.method_19326()).field_1351, min.method_10260() - (camera.method_19326()).field_1350);
/*     */     
/* 629 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 630 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 631 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*     */     
/* 633 */     float sizeX = (max.method_10263() + 1 - min.method_10263());
/* 634 */     float sizeY = (max.method_10264() + 1 - min.method_10264());
/* 635 */     float sizeZ = (max.method_10260() + 1 - min.method_10260());
/* 636 */     for (int i = 1; i < count + 1; i++) {
/* 637 */       float red = 0.33333334F;
/* 638 */       float green = 1.0F;
/* 639 */       float blue = 1.0F;
/* 640 */       Shapes.lineBox(matrices, (class_4588)bufferBuilder, (deltaX * i), (deltaY * i), (deltaZ * i), sizeX + (deltaX * i), sizeY + (deltaY * i), sizeZ + (deltaZ * i), red, green, blue, 1.0F, red, green, blue);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 645 */     AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*     */     
/* 647 */     matrices.method_22909();
/*     */   }
/*     */   private void renderArrayRotateOverlay(class_4184 camera, class_4587 matrices, Matrix4f projection, RayCaster.RaycastResult result) {
/*     */     float rotationX, rotationY, rotationZ;
/* 651 */     int count = this.rotationCount[0];
/*     */     
/* 653 */     if (count > 100) {
/*     */       return;
/*     */     }
/*     */     
/* 657 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/* 658 */     class_2338 max = selectionBuffer.max();
/* 659 */     class_2338 min = selectionBuffer.min();
/* 660 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/*     */       return;
/*     */     }
/*     */     
/* 664 */     int offsetX = Math.floorDiv(max.method_10263() + min.method_10263(), 2);
/* 665 */     int offsetY = Math.floorDiv(max.method_10264() + min.method_10264(), 2);
/* 666 */     int offsetZ = Math.floorDiv(max.method_10260() + min.method_10260(), 2);
/*     */     
/* 668 */     int deltaX = result.blockPos().method_10263() - offsetX;
/* 669 */     int deltaY = result.blockPos().method_10264() - offsetY;
/* 670 */     int deltaZ = result.blockPos().method_10260() - offsetZ;
/*     */ 
/*     */     
/* 673 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 674 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 675 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 680 */     if (this.rotationType[0] == 0) {
/* 681 */       rotationX = 0.0F;
/* 682 */       rotationY = 6.2831855F / (count + 1);
/* 683 */       rotationZ = 0.0F;
/*     */     } else {
/* 685 */       rotationX = (float)Math.toRadians(this.rotationX[0]);
/* 686 */       rotationY = (float)Math.toRadians(this.rotationY[0]);
/* 687 */       rotationZ = (float)Math.toRadians(this.rotationZ[0]);
/*     */     } 
/*     */     
/* 690 */     for (int i = 1; i <= count; i++) {
/* 691 */       float red = 0.33333334F;
/* 692 */       float green = 1.0F;
/* 693 */       float blue = 1.0F;
/*     */ 
/*     */       
/* 696 */       Matrix4f matrix4f = new Matrix4f();
/* 697 */       matrix4f.rotateYXZ(rotationY * i, rotationX * i, rotationZ * i);
/*     */       
/* 699 */       Vector4f offset = new Vector4f(deltaX, deltaY, deltaZ, 1.0F);
/* 700 */       matrix4f.transform(offset);
/*     */ 
/*     */       
/* 703 */       matrices.method_22903();
/* 704 */       matrices.method_22904((result
/* 705 */           .blockPos().method_10263() - Math.round(offset.x)) + 0.5D - (camera.method_19326()).field_1352, (result
/* 706 */           .blockPos().method_10264() - Math.round(offset.y)) + 0.5D - (camera.method_19326()).field_1351, (result
/* 707 */           .blockPos().method_10260() - Math.round(offset.z)) + 0.5D - (camera.method_19326()).field_1350);
/*     */ 
/*     */       
/* 710 */       if (this.arrayRotateAddTranslation) {
/* 711 */         matrices.method_46416(
/* 712 */             Math.round((this.arrayRotateTranslationX[0] * i) / count), 
/* 713 */             Math.round((this.arrayRotateTranslationY[0] * i) / count), 
/* 714 */             Math.round((this.arrayRotateTranslationZ[0] * i) / count));
/*     */       }
/*     */ 
/*     */       
/* 718 */       class_4587.class_4665 pose = matrices.method_23760();
/* 719 */       pose.method_23761().rotateYXZ(rotationY * i, rotationX * i, rotationZ * i);
/* 720 */       pose.method_23762().rotateYXZ(rotationY * i, rotationX * i, rotationZ * i);
/*     */       
/* 722 */       Shapes.lineBox(matrices, (class_4588)bufferBuilder, min.method_10263() - 0.5F - offsetX, min.method_10264() - 0.5F - offsetY, min.method_10260() - 0.5F - offsetZ, max
/* 723 */           .method_10263() + 0.5F - offsetX, max.method_10264() + 0.5F - offsetY, max.method_10260() + 0.5F - offsetZ, red, green, blue, 1.0F, red, green, blue);
/*     */       
/* 725 */       matrices.method_22909();
/*     */     } 
/*     */     
/* 728 */     AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*     */   }
/*     */   
/*     */   private void renderTwistOverlay(class_4184 camera, class_4587 matrices, Matrix4f projection) {
/* 732 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/* 733 */     class_2338 max = selectionBuffer.max();
/* 734 */     class_2338 min = selectionBuffer.min();
/* 735 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/*     */       return;
/*     */     }
/*     */     
/* 739 */     float angleDegrees = this.twistDegrees[0];
/* 740 */     float axisX = this.twistAxis[0];
/* 741 */     float axisY = this.twistAxis[1];
/* 742 */     float axisZ = this.twistAxis[2];
/* 743 */     float invLength = 1.0F / (float)Math.sqrt((axisX * axisX + axisY * axisY + axisZ * axisZ));
/* 744 */     if (!Float.isFinite(invLength)) {
/*     */       return;
/*     */     }
/*     */     
/* 748 */     axisX *= invLength;
/* 749 */     axisY *= invLength;
/* 750 */     axisZ *= invLength;
/*     */     
/* 752 */     int offsetX = Math.floorDiv(max.method_10263() + min.method_10263(), 2);
/* 753 */     int offsetY = Math.floorDiv(max.method_10264() + min.method_10264(), 2);
/* 754 */     int offsetZ = Math.floorDiv(max.method_10260() + min.method_10260(), 2);
/*     */     
/* 756 */     float minDot = Float.MAX_VALUE;
/* 757 */     float maxDot = Float.MIN_VALUE;
/*     */     
/* 759 */     int minX = min.method_10263();
/* 760 */     int minY = min.method_10264();
/* 761 */     int minZ = min.method_10260();
/* 762 */     int maxX = max.method_10263();
/* 763 */     int maxY = max.method_10264();
/* 764 */     int maxZ = max.method_10260();
/*     */     int x;
/* 766 */     for (x = minX; x <= maxX + 1; x = maxX + 1) {
/* 767 */       int y; for (y = minY; y <= maxY + 1; y = maxY + 1) {
/* 768 */         int z; for (z = minZ; z <= maxZ + 1; z = maxZ + 1) {
/* 769 */           float dot = (x - offsetX) * axisX + (y - offsetY) * axisY + (z - offsetZ) * axisZ;
/*     */           
/* 771 */           minDot = Math.min(minDot, dot);
/* 772 */           maxDot = Math.max(maxDot, dot);
/*     */           
/* 774 */           if (z == maxZ + 1)
/*     */             break; 
/* 776 */         }  if (y == maxY + 1)
/*     */           break; 
/* 778 */       }  if (x == maxX + 1)
/*     */         break; 
/*     */     } 
/* 781 */     if ((maxDot - minDot) < 1.0E-4D) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 786 */     matrices.method_22903();
/* 787 */     matrices.method_22904(offsetX - (camera.method_19326()).field_1352, offsetY - (camera.method_19326()).field_1351, offsetZ - (camera.method_19326()).field_1350);
/*     */     
/* 789 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/* 790 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 791 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*     */     
/* 793 */     float red = 0.33333334F;
/* 794 */     float green = 1.0F;
/* 795 */     float blue = 1.0F;
/*     */     
/* 797 */     Matrix4f matrix = new Matrix4f();
/* 798 */     Vector4f vector4f = new Vector4f();
/*     */     
/* 800 */     class_4587.class_4665 pose = matrices.method_23760();
/*     */     
/* 802 */     Vector3f[] last = new Vector3f[4];
/*     */     
/* 804 */     for (class_2350.class_2351 axis : class_2350.class_2351.values()) {
/* 805 */       Arrays.fill((Object[])last, (Object)null);
/*     */       
/* 807 */       for (int v = min.method_30558(axis); v <= max.method_30558(axis) + 1; v++) {
/* 808 */         for (int i = 0; i < 4; i++) {
/*     */           int j, y, z;
/* 810 */           switch (axis) {
/*     */             case field_11048:
/* 812 */               j = v;
/* 813 */               y = ((i & 0x1) != 0) ? (max.method_10264() + 1) : min.method_10264();
/* 814 */               z = ((i & 0x2) != 0) ? (max.method_10260() + 1) : min.method_10260();
/*     */               break;
/*     */             case field_11052:
/* 817 */               j = ((i & 0x1) != 0) ? (max.method_10263() + 1) : min.method_10263();
/* 818 */               y = v;
/* 819 */               z = ((i & 0x2) != 0) ? (max.method_10260() + 1) : min.method_10260();
/*     */               break;
/*     */             case field_11051:
/* 822 */               j = ((i & 0x1) != 0) ? (max.method_10263() + 1) : min.method_10263();
/* 823 */               y = ((i & 0x2) != 0) ? (max.method_10264() + 1) : min.method_10264();
/* 824 */               z = v; break;
/*     */             default:
/* 826 */               throw new FaultyImplementationError();
/*     */           } 
/*     */           
/* 829 */           float dot = (j - offsetX) * axisX + (y - offsetY) * axisY + (z - offsetZ) * axisZ;
/* 830 */           float angle = (float)Math.toRadians(angleDegrees) * (dot - minDot) / (maxDot - minDot);
/* 831 */           matrix.rotation(angle, axisX, axisY, axisZ);
/*     */           
/* 833 */           vector4f.set((j - offsetX) - 0.5D, (y - offsetY) - 0.5D, (z - offsetZ) - 0.5D, 1.0D);
/* 834 */           matrix.transform(vector4f);
/*     */           
/* 836 */           float currX = vector4f.x + 0.5F;
/* 837 */           float currY = vector4f.y + 0.5F;
/* 838 */           float currZ = vector4f.z + 0.5F;
/*     */           
/* 840 */           if (last[i] == null) {
/* 841 */             last[i] = new Vector3f(currX, currY, currZ);
/*     */           } else {
/* 843 */             Shapes.line(bufferBuilder, pose, red, green, blue, currX, currY, currZ, (last[i]).x, (last[i]).y, (last[i]).z);
/* 844 */             last[i].set(currX, currY, currZ);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 850 */     AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/* 851 */     matrices.method_22909();
/*     */   }
/*     */ 
/*     */   
/*     */   private static void drawLine(class_287 bufferBuilder, class_4587.class_4665 pose, float fromX, float fromY, float fromZ, float toX, float toY, float toZ, boolean green) {
/* 856 */     Shapes.line(bufferBuilder, pose, green ? 0.1F : 1.0F, green ? 1.0F : 0.1F, 0.1F, fromX, fromY, fromZ, toX, toY, toZ);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void displayImguiOptions() {
/* 862 */     ImGuiHelper.combo("Mode", this.mode, new String[] { "Revolve", "Translate Copies", "Rotate Copies", "Twist" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 869 */     String action = Keybinds.USE_TOOL.longKeyIdentifier();
/*     */     
/* 871 */     int mode = this.mode[0];
/* 872 */     if (mode == 0) {
/* 873 */       ImGui.sliderInt("Angle", this.revolveAngle, 0, 360);
/*     */       
/* 875 */       ImGuiHelper.combo("Axis", this.axis, new String[] { "X", "Y", "Z" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 881 */       if (ImGui.checkbox("Add Translation", this.arrayRotateAddTranslation)) {
/* 882 */         this.arrayRotateAddTranslation = !this.arrayRotateAddTranslation;
/*     */       }
/*     */       
/* 885 */       if (this.arrayRotateAddTranslation) {
/* 886 */         ImGuiHelper.inputInt("Total X", this.arrayRotateTranslationX);
/* 887 */         ImGuiHelper.inputInt("Total Y", this.arrayRotateTranslationY);
/* 888 */         ImGuiHelper.inputInt("Total Z", this.arrayRotateTranslationZ);
/*     */       } 
/*     */       
/* 891 */       if (Selection.getSelectionBuffer().isEmpty()) {
/* 892 */         ImGui.text("⚠ Missing selection");
/*     */       } else {
/* 894 */         ImGui.text(action + " to revolve around point");
/*     */       } 
/* 896 */     } else if (mode == 1) {
/* 897 */       ImGui.sliderInt("Count", this.count, 1, 100);
/*     */       
/* 899 */       ImGuiHelper.combo("Type", this.translationType, new String[] { "Relative", "Absolute" });
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 904 */       ImGuiHelper.tooltip("Relative - Offsets blocks by multiples of the selection size\nAbsolute - Offsets blocks by exact coordinates");
/*     */       
/* 906 */       String text = (this.translationType[0] == 0) ? "Factor" : "Offset";
/* 907 */       ImGuiHelper.inputInt(text + " X", this.translationX);
/* 908 */       ImGuiHelper.inputInt(text + " Y", this.translationY);
/* 909 */       ImGuiHelper.inputInt(text + " Z", this.translationZ);
/*     */       
/* 911 */       if (Selection.getSelectionBuffer().isEmpty()) {
/* 912 */         ImGui.text("⚠ Missing selection");
/*     */       } else {
/* 914 */         ImGui.text(action + " to translate");
/*     */       } 
/* 916 */     } else if (mode == 2) {
/* 917 */       ImGui.sliderInt("Count", this.rotationCount, 1, 100);
/*     */       
/* 919 */       ImGuiHelper.combo("Type", this.rotationType, new String[] { "Equidistant", "Custom Angle" });
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 924 */       if (this.rotationType[0] == 1) {
/* 925 */         ImGuiHelper.inputInt("Degrees X", this.rotationX);
/* 926 */         ImGuiHelper.inputInt("Degrees Y", this.rotationY);
/* 927 */         ImGuiHelper.inputInt("Degrees Z", this.rotationZ);
/*     */       } 
/*     */       
/* 930 */       if (ImGui.checkbox("Add Translation", this.arrayRotateAddTranslation)) {
/* 931 */         this.arrayRotateAddTranslation = !this.arrayRotateAddTranslation;
/*     */       }
/*     */       
/* 934 */       if (this.arrayRotateAddTranslation) {
/* 935 */         ImGuiHelper.inputInt("Total X", this.arrayRotateTranslationX);
/* 936 */         ImGuiHelper.inputInt("Total Y", this.arrayRotateTranslationY);
/* 937 */         ImGuiHelper.inputInt("Total Z", this.arrayRotateTranslationZ);
/*     */       } 
/*     */       
/* 940 */       if (Selection.getSelectionBuffer().isEmpty()) {
/* 941 */         ImGui.text("⚠ Missing selection");
/*     */       } else {
/* 943 */         ImGui.text(action + " to array rotate around point");
/*     */       } 
/* 945 */     } else if (mode == 3) {
/* 946 */       ImGuiHelper.inputInt("Degrees", this.twistDegrees);
/* 947 */       ImGuiHelper.inputFloat("Axis", this.twistAxis);
/*     */       
/* 949 */       if (Selection.getSelectionBuffer().isEmpty()) {
/* 950 */         ImGui.text("⚠ Missing selection");
/*     */       } else {
/* 952 */         ImGui.text(action + " to twist selection");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String name() {
/* 959 */     return "Modify";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeSettings(class_2487 tag) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadSettings(class_2487 tag) {}
/*     */ 
/*     */   
/*     */   public char iconChar() {
/* 972 */     return '';
/*     */   }
/*     */ 
/*     */   
/*     */   public String keybindId() {
/* 977 */     return "modify";
/*     */   }
/*     */ 
/*     */   
/*     */   public EnumSet<AxiomPermission> requiredPermissions() {
/* 982 */     return EnumSet.of(AxiomPermission.TOOL_MODIFY, AxiomPermission.BUILD_SECTION);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\modify\ModifyTool.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */