/*     */ package com.moulberry.axiom.clipboard;
/*     */ 
/*     */ import com.moulberry.axiom.UserAction;
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBooleanRegion;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import com.moulberry.axiom.tools.ToolManager;
/*     */ import com.moulberry.axiom.utils.PositionUtils;
/*     */ import com.moulberry.axiom.world_modification.Dispatcher;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class ModifySelection {
/*  24 */   private static Gizmo gizmo = null;
/*  25 */   private static ChunkedBooleanRegion selectionRegion = null;
/*  26 */   private static float lastScaleX = 1.0F;
/*  27 */   private static float lastScaleY = 1.0F;
/*  28 */   private static float lastScaleZ = 1.0F;
/*  29 */   private static float appliedScaleX = 1.0F;
/*  30 */   private static float appliedScaleY = 1.0F;
/*  31 */   private static float appliedScaleZ = 1.0F;
/*  32 */   private static ChunkedBooleanRegion scaledSelectionRegion = null;
/*  33 */   private static class_243 originalSelectionCenter = class_243.field_1353; public static UserAction.ActionResult callAction(UserAction action, Object object) {
/*     */     class_243 lookDirection;
/*     */     UserAction.ScrollAmount scrollAmount;
/*     */     class_2350 direction;
/*  37 */     if (!isModifyingSelection() || !EditorUI.isActive() || ToolManager.isToolActive()) {
/*  38 */       return UserAction.ActionResult.NOT_HANDLED;
/*     */     }
/*     */     
/*  41 */     switch (action) {
/*     */       case field_11048:
/*  43 */         rotateY();
/*     */         break;
/*     */       case field_11052:
/*  46 */         lookDirection = Tool.getLookDirection();
/*  47 */         if (lookDirection == null) {
/*  48 */           lookDirection = class_310.method_1551().method_1560().method_5720();
/*     */         }
/*  50 */         direction = PositionUtils.orderedByNearest(lookDirection)[0];
/*  51 */         flip(direction.method_10166());
/*     */         break;
/*     */       
/*     */       case field_11051:
/*  55 */         if (!leftClick()) {
/*  56 */           return UserAction.ActionResult.NOT_HANDLED;
/*     */         }
/*     */         break;
/*     */       case null:
/*  60 */         scrollAmount = (UserAction.ScrollAmount)object;
/*  61 */         if (!handleScroll(scrollAmount.scrollX(), scrollAmount.scrollY())) {
/*  62 */           return UserAction.ActionResult.NOT_HANDLED;
/*     */         }
/*     */         break;
/*     */       case null:
/*  66 */         gizmo = null;
/*  67 */         selectionRegion = null;
/*     */         break;
/*     */       case null:
/*  70 */         gizmo = null;
/*  71 */         selectionRegion = null;
/*  72 */         return Dispatcher.callAction(action, object);
/*     */       case null:
/*     */       case null:
/*  75 */         return UserAction.ActionResult.NOT_HANDLED;
/*     */       case null:
/*  77 */         cancelAndClearSelection(); break;
/*  78 */       case null: case null: finish(); break;
/*     */     } 
/*  80 */     return UserAction.ActionResult.USED_STOP;
/*     */   }
/*     */   private static boolean hasMutatedSelectionRegion = false;
/*     */   private static boolean leftClick() {
/*  84 */     if (gizmo == null || (EditorUI.isCtrlOrCmdDown() && !gizmo.isGrabbed())) return false; 
/*  85 */     return gizmo.leftClick();
/*     */   }
/*     */   
/*     */   public static boolean handleScroll(int xScroll, int yScroll) {
/*  89 */     if (gizmo == null || (EditorUI.isCtrlOrCmdDown() && !gizmo.isGrabbed())) return false;
/*     */     
/*  91 */     class_243 look = Tool.getLookDirection();
/*  92 */     if (look != null) {
/*  93 */       gizmo.handleScroll(xScroll, yScroll, EditorUI.isCtrlOrCmdDown(), look);
/*  94 */       return true;
/*     */     } 
/*  96 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void start() {
/* 101 */     if (isModifyingSelection()) {
/*     */       return;
/*     */     }
/*     */     
/* 105 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*     */     
/* 107 */     class_2338 max = selectionBuffer.max();
/* 108 */     class_2338 min = selectionBuffer.min();
/* 109 */     if (selectionBuffer.isEmpty() || min == null || max == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     class_243 center = new class_243((max.method_10263() + min.method_10263() + 1) * 0.5D, (max.method_10264() + min.method_10264() + 1) * 0.5D, (max.method_10260() + min.method_10260() + 1) * 0.5D);
/*     */ 
/*     */     
/* 119 */     class_2338 centerBlockPos = class_2338.method_49638((class_2374)center);
/*     */ 
/*     */ 
/*     */     
/* 123 */     class_243 offsetFromCenter = new class_243(center.field_1352 - centerBlockPos.method_10263() + 0.5D, center.field_1351 - centerBlockPos.method_10264() + 0.5D, center.field_1350 - centerBlockPos.method_10260() + 0.5D);
/*     */ 
/*     */     
/* 126 */     ToolManager.setToolSelected(false);
/* 127 */     gizmo = new Gizmo(centerBlockPos, offsetFromCenter);
/* 128 */     gizmo.enableScale = true;
/*     */     
/* 130 */     hasMutatedSelectionRegion = false;
/* 131 */     originalSelectionCenter = center;
/*     */     
/* 133 */     if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/* 134 */       selectionRegion = new ChunkedBooleanRegion(set.selectionRegion.unsafeGetPositionSet()); }
/* 135 */     else if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/* 136 */       int minX = aabb.min().method_10263();
/* 137 */       int minY = aabb.min().method_10264();
/* 138 */       int minZ = aabb.min().method_10260();
/* 139 */       int maxX = aabb.max().method_10263();
/* 140 */       int maxY = aabb.max().method_10264();
/* 141 */       int maxZ = aabb.max().method_10260();
/*     */       
/* 143 */       ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/* 144 */       for (int x = minX; x <= maxX; x++) {
/* 145 */         for (int y = minY; y <= maxY; y++) {
/* 146 */           for (int z = minZ; z <= maxZ; z++) {
/* 147 */             region.add(x, y, z);
/*     */           }
/*     */         } 
/*     */       } 
/* 151 */       selectionRegion = region; }
/*     */     else
/* 153 */     { ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/* 154 */       Objects.requireNonNull(region); selectionBuffer.forEach(region::add);
/* 155 */       selectionRegion = region; }
/*     */ 
/*     */     
/* 158 */     class_1297 camera = class_310.method_1551().method_1560();
/* 159 */     if (camera != null) {
/* 160 */       gizmo.setAxisDirections(((camera.method_19538()).field_1352 > gizmo.getTargetPosition().method_10263()), 
/* 161 */           ((camera.method_19538()).field_1351 > gizmo.getTargetPosition().method_10264()), 
/* 162 */           ((camera.method_19538()).field_1350 > gizmo.getTargetPosition().method_10260()));
/*     */     }
/*     */   }
/*     */   
/*     */   public static void cancelAndClearSelection() {
/* 167 */     if (gizmo != null) {
/* 168 */       gizmo = null;
/* 169 */       selectionRegion = null;
/* 170 */       scaledSelectionRegion = null;
/* 171 */       Selection.clearSelection();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void finish() {
/* 176 */     if (gizmo != null) {
/* 177 */       applyIfScaled();
/*     */       
/* 179 */       class_2338 offset = gizmo.getTargetPosition().method_10059((class_2382)class_2338.method_49638((class_2374)originalSelectionCenter));
/*     */       
/* 181 */       if (offset.equals(class_2338.field_10980)) {
/* 182 */         if (hasMutatedSelectionRegion) {
/* 183 */           Selection.set(selectionRegion);
/*     */         }
/*     */       } else {
/* 186 */         ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/* 187 */         int xo = offset.method_10263();
/* 188 */         int yo = offset.method_10264();
/* 189 */         int zo = offset.method_10260();
/* 190 */         selectionRegion.forEach((x, y, z) -> region.add(x + xo, y + yo, z + zo));
/*     */ 
/*     */         
/* 193 */         Selection.set(region);
/*     */       } 
/*     */       
/* 196 */       selectionRegion = null;
/* 197 */       scaledSelectionRegion = null;
/* 198 */       gizmo = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void applyIfScaled() {
/* 203 */     if (scaledSelectionRegion != null) {
/* 204 */       selectionRegion = scaledSelectionRegion;
/* 205 */       scaledSelectionRegion = null;
/*     */       
/* 207 */       appliedScaleX = 1.0F;
/* 208 */       appliedScaleY = 1.0F;
/* 209 */       appliedScaleZ = 1.0F;
/* 210 */       lastScaleX = 1.0F;
/* 211 */       lastScaleY = 1.0F;
/* 212 */       lastScaleZ = 1.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void rotateY() {
/* 217 */     applyIfScaled();
/*     */     
/* 219 */     class_2338 offsetCurrent = gizmo.getTargetPosition();
/*     */     
/* 221 */     double negateOriginalX = originalSelectionCenter.field_1352;
/* 222 */     double negateOriginalY = originalSelectionCenter.field_1351;
/* 223 */     double negateOriginalZ = originalSelectionCenter.field_1350;
/* 224 */     int offsetCurrentX = offsetCurrent.method_10263();
/* 225 */     int offsetCurrentY = offsetCurrent.method_10264();
/* 226 */     int offsetCurrentZ = offsetCurrent.method_10260();
/*     */     
/* 228 */     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*     */     
/* 230 */     selectionRegion.forEach((x, y, z) -> region.add((int)Math.floor(offsetCurrentX - z + 0.5D - negateOriginalZ), (int)Math.floor((offsetCurrentY + y) + 0.5D - negateOriginalY), (int)Math.floor((offsetCurrentZ + x) + 0.5D - negateOriginalX)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 236 */     selectionRegion = region;
/* 237 */     originalSelectionCenter = originalSelectionCenter.method_1031(
/* 238 */         (int)Math.floor(offsetCurrentX + 0.5D - negateOriginalX), 
/* 239 */         (int)Math.floor(offsetCurrentY + 0.5D - negateOriginalY), 
/* 240 */         (int)Math.floor(offsetCurrentZ + 0.5D - negateOriginalZ));
/*     */     
/* 242 */     hasMutatedSelectionRegion = true;
/*     */     
/* 244 */     class_243 offsetFromCenter = new class_243(originalSelectionCenter.field_1352 - offsetCurrentX + 0.5D, originalSelectionCenter.field_1351 - offsetCurrentY + 0.5D, originalSelectionCenter.field_1350 - offsetCurrentZ + 0.5D);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 249 */     gizmo.setOffsetInstantly(offsetFromCenter);
/*     */   }
/*     */   
/*     */   public static void flip(class_2350.class_2351 axis) {
/* 253 */     applyIfScaled();
/*     */     
/* 255 */     class_2338 offsetCurrent = gizmo.getTargetPosition();
/*     */     
/* 257 */     double negateOriginalX = originalSelectionCenter.field_1352;
/* 258 */     double negateOriginalY = originalSelectionCenter.field_1351;
/* 259 */     double negateOriginalZ = originalSelectionCenter.field_1350;
/* 260 */     int offsetCurrentX = offsetCurrent.method_10263();
/* 261 */     int offsetCurrentY = offsetCurrent.method_10264();
/* 262 */     int offsetCurrentZ = offsetCurrent.method_10260();
/*     */     
/* 264 */     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/*     */     
/* 266 */     switch (axis) { case field_11048:
/* 267 */         selectionRegion.forEach((x, y, z) -> region.add((int)Math.floor(offsetCurrentX - x + 0.5D - negateOriginalX), (int)Math.floor(offsetCurrentY + y + 0.5D - negateOriginalY), (int)Math.floor(offsetCurrentZ + z + 0.5D - negateOriginalZ)));
/*     */         break;
/*     */ 
/*     */       
/*     */       case field_11052:
/* 272 */         selectionRegion.forEach((x, y, z) -> region.add((int)Math.floor(offsetCurrentX + x + 0.5D - negateOriginalX), (int)Math.floor(offsetCurrentY - y + 0.5D - negateOriginalY), (int)Math.floor(offsetCurrentZ + z + 0.5D - negateOriginalZ)));
/*     */         break;
/*     */ 
/*     */       
/*     */       case field_11051:
/* 277 */         selectionRegion.forEach((x, y, z) -> region.add((int)Math.floor(offsetCurrentX + x + 0.5D - negateOriginalX), (int)Math.floor(offsetCurrentY + y + 0.5D - negateOriginalY), (int)Math.floor(offsetCurrentZ - z + 0.5D - negateOriginalZ)));
/*     */         break; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 284 */     selectionRegion = region;
/* 285 */     originalSelectionCenter = originalSelectionCenter.method_1031(
/* 286 */         (int)Math.floor(offsetCurrentX + 0.5D - negateOriginalX), 
/* 287 */         (int)Math.floor(offsetCurrentY + 0.5D - negateOriginalY), 
/* 288 */         (int)Math.floor(offsetCurrentZ + 0.5D - negateOriginalZ));
/*     */     
/* 290 */     hasMutatedSelectionRegion = true;
/*     */     
/* 292 */     class_243 offsetFromCenter = new class_243(originalSelectionCenter.field_1352 - offsetCurrentX + 0.5D, originalSelectionCenter.field_1351 - offsetCurrentY + 0.5D, originalSelectionCenter.field_1350 - offsetCurrentZ + 0.5D);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 297 */     gizmo.setOffsetInstantly(offsetFromCenter);
/*     */   }
/*     */   
/*     */   public static void render(class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection) {
/* 301 */     if (gizmo == null) {
/*     */       return;
/*     */     }
/* 304 */     if (!EditorUI.isActive() || ToolManager.isToolActive()) {
/* 305 */       finish();
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 310 */     class_243 lookDirection = Tool.getLookDirection();
/* 311 */     boolean isLeftDown = Tool.isMouseDown(0);
/* 312 */     boolean isCtrlDown = EditorUI.isCtrlOrCmdDown();
/* 313 */     boolean showGizmo = !isCtrlDown;
/*     */     
/* 315 */     if (lookDirection != null) {
/* 316 */       gizmo.update(time, lookDirection, isLeftDown, isCtrlDown, showGizmo);
/*     */       
/* 318 */       gizmo.setAxisDirections(((camera.method_19326()).field_1352 > gizmo.getTargetPosition().method_10263()), 
/* 319 */           ((camera.method_19326()).field_1351 > gizmo.getTargetPosition().method_10264()), 
/* 320 */           ((camera.method_19326()).field_1350 > gizmo.getTargetPosition().method_10260()));
/*     */     } 
/*     */     
/* 323 */     Gizmo.GizmoScale poppedScale = gizmo.popScale();
/* 324 */     if (poppedScale != null) {
/* 325 */       float scaleX = poppedScale.getScaleX();
/* 326 */       float scaleY = poppedScale.getScaleY();
/* 327 */       float scaleZ = poppedScale.getScaleZ();
/*     */       
/* 329 */       appliedScaleX *= scaleX;
/* 330 */       appliedScaleY *= scaleY;
/* 331 */       appliedScaleZ *= scaleZ;
/* 332 */       lastScaleX = appliedScaleX;
/* 333 */       lastScaleY = appliedScaleY;
/* 334 */       lastScaleZ = appliedScaleZ;
/*     */       
/* 336 */       scaledSelectionRegion = createScaled(appliedScaleX, appliedScaleY, appliedScaleZ);
/*     */     } 
/*     */     
/* 339 */     Gizmo.GizmoScale peekedScale = gizmo.peekScale();
/* 340 */     if (peekedScale != null) {
/* 341 */       float scaleX = peekedScale.getScaleX() * appliedScaleX;
/* 342 */       float scaleY = peekedScale.getScaleY() * appliedScaleY;
/* 343 */       float scaleZ = peekedScale.getScaleZ() * appliedScaleZ;
/*     */       
/* 345 */       if (scaleX != lastScaleX || scaleY != lastScaleY || scaleZ != lastScaleZ) {
/* 346 */         lastScaleX = scaleX;
/* 347 */         lastScaleY = scaleY;
/* 348 */         lastScaleZ = scaleZ;
/* 349 */         scaledSelectionRegion = createScaled(scaleX, scaleY, scaleZ);
/*     */       } 
/*     */     } 
/*     */     
/* 353 */     if (scaledSelectionRegion != null) {
/* 354 */       class_243 translation = gizmo.getInterpPosition();
/* 355 */       translation = translation.method_1020(originalSelectionCenter);
/* 356 */       scaledSelectionRegion.render(camera, translation, matrices, projection, time, 7);
/*     */     } else {
/* 358 */       class_243 translation = gizmo.getInterpPosition();
/* 359 */       translation = translation.method_1020(originalSelectionCenter);
/* 360 */       selectionRegion.render(camera, translation, matrices, projection, time, 7);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 365 */     if (gizmo.isGrabbed() || showGizmo) {
/* 366 */       gizmo.render(matrices, camera, isCtrlDown);
/*     */     }
/*     */   }
/*     */   
/*     */   public static ChunkedBooleanRegion createScaled(float scaleX, float scaleY, float scaleZ) {
/* 371 */     if (Math.abs(scaleX) < 1.0E-7D || Math.abs(scaleY) < 1.0E-7D || Math.abs(scaleZ) < 1.0E-7D) {
/* 372 */       return new ChunkedBooleanRegion();
/*     */     }
/*     */     
/* 375 */     class_2338 min = selectionRegion.min();
/* 376 */     class_2338 max = selectionRegion.max();
/*     */     
/* 378 */     double centerX = originalSelectionCenter.field_1352;
/* 379 */     double centerY = originalSelectionCenter.field_1351;
/* 380 */     double centerZ = originalSelectionCenter.field_1350;
/*     */     
/* 382 */     int minX = (int)Math.floor((min.method_10263() - centerX) * scaleX + centerX) - 1;
/* 383 */     int minY = (int)Math.floor((min.method_10264() - centerY) * scaleY + centerY) - 1;
/* 384 */     int minZ = (int)Math.floor((min.method_10260() - centerZ) * scaleZ + centerZ) - 1;
/* 385 */     int maxX = (int)Math.ceil(((max.method_10263() + 1) - centerX) * scaleX + centerX) + 1;
/* 386 */     int maxY = (int)Math.ceil(((max.method_10264() + 1) - centerY) * scaleY + centerY) + 1;
/* 387 */     int maxZ = (int)Math.ceil(((max.method_10260() + 1) - centerZ) * scaleZ + centerZ) + 1;
/*     */     
/* 389 */     ChunkedBooleanRegion region = new ChunkedBooleanRegion();
/* 390 */     for (int x = minX; x <= maxX; x++) {
/* 391 */       for (int y = minY; y <= maxY; y++) {
/* 392 */         for (int z = minZ; z <= maxZ; z++) {
/* 393 */           int newX = (int)Math.floor(((x + 0.5F) - centerX) / scaleX + centerX);
/* 394 */           int newY = (int)Math.floor(((y + 0.5F) - centerY) / scaleY + centerY);
/* 395 */           int newZ = (int)Math.floor(((z + 0.5F) - centerZ) / scaleZ + centerZ);
/*     */           
/* 397 */           if (selectionRegion.contains(newX, newY, newZ)) {
/* 398 */             region.add(x, y, z);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/* 403 */     return region;
/*     */   }
/*     */   
/*     */   public static boolean isModifyingSelection() {
/* 407 */     return (gizmo != null);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\clipboard\ModifySelection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */