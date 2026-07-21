/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.RayCaster;
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import com.moulberry.axiom.hooks.WorldRenderHook;
/*     */ import com.moulberry.axiom.tools.Tool;
/*     */ import net.minecraft.class_1297;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_239;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_3959;
/*     */ import net.minecraft.class_3965;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Intersectionf;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ 
/*     */ 
/*     */ public abstract class EditorMovementControls
/*     */ {
/*     */   public abstract boolean allowGameInputWhileCaptureKeyboard();
/*     */   
/*     */   public static EditorMovementControls none() {
/*  28 */     return None.INSTANCE;
/*     */   } public abstract boolean shouldStop(boolean paramBoolean);
/*     */   public abstract void update(double paramDouble1, double paramDouble2);
/*     */   public static EditorMovementControls rotate() {
/*  32 */     class_746 player = (class_310.method_1551()).field_1724;
/*  33 */     if (player == null) return None.INSTANCE;
/*     */     
/*  35 */     if (Axiom.configuration.internal.invertCameraRotate) {
/*  36 */       return new RotateInvert(EditorUI.getMouseForwardsVector(), (class_310.method_1551()).field_1724.method_36455(), 
/*  37 */           (class_310.method_1551()).field_1724.method_36454());
/*     */     }
/*  39 */     return new Rotate(EditorUI.getMouseForwardsVector(), new class_241(
/*  40 */           (class_310.method_1551()).field_1724.method_36455(), 
/*  41 */           (class_310.method_1551()).field_1724.method_36454()));
/*     */   }
/*     */ 
/*     */   
/*     */   public static EditorMovementControls pan() {
/*     */     class_243 planePoint;
/*  47 */     class_746 player = (class_310.method_1551()).field_1724;
/*  48 */     if (player == null) return None.INSTANCE;
/*     */ 
/*     */     
/*  51 */     if (WorldRenderHook.hasDistance) {
/*  52 */       class_243 lookDelta = EditorUI.getMouseLookVector().method_1021(WorldRenderHook.distance);
/*  53 */       planePoint = player.method_33571().method_1019(lookDelta);
/*     */     } else {
/*  55 */       RayCaster.RaycastResult result = Tool.raycastBlock();
/*  56 */       if (result == null) return None.INSTANCE;
/*     */       
/*  58 */       planePoint = result.getLocation();
/*     */     } 
/*     */     
/*  61 */     return new Pan(player.method_19538(), planePoint.method_46409(), player.method_5720().method_46409().negate());
/*     */   }
/*     */   
/*     */   public static EditorMovementControls arcballFromDepth() {
/*  65 */     class_746 player = (class_310.method_1551()).field_1724;
/*  66 */     if (player == null) return None.INSTANCE;
/*     */     
/*  68 */     class_243 look = EditorUI.getMouseLookVector();
/*  69 */     if (look == null) return None.INSTANCE;
/*     */     
/*  71 */     class_243 point = player.method_33571().method_1019(look.method_1021(WorldRenderHook.distance));
/*     */     
/*  73 */     int minBuildHeight = player.method_37908().method_31607();
/*  74 */     if (point.field_1351 < minBuildHeight) {
/*  75 */       double yDelta = minBuildHeight - point.field_1351;
/*     */       
/*  77 */       if (Math.abs(look.field_1351) > 1.0E-4D) {
/*  78 */         double scale = yDelta / look.field_1351;
/*  79 */         point = point.method_1019(look.method_1021(scale));
/*     */       } 
/*     */     } 
/*     */     
/*  83 */     class_243 raycastStart = point.method_1019(look.method_1021(-1.0D));
/*  84 */     class_243 raycastEnd = point.method_1019(look.method_1021(1.0D));
/*  85 */     class_3965 result = player.method_37908().method_17742(new class_3959(raycastStart, raycastEnd, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)player));
/*     */     
/*  87 */     if (!result.method_17781() && result.method_17783() == class_239.class_240.field_1332) {
/*  88 */       point = result.method_17784();
/*     */     }
/*     */     
/*  91 */     float distance = (float)point.method_1022(player.method_33571());
/*  92 */     return new Arcball(point, distance, true);
/*     */   }
/*     */   public static EditorMovementControls arcballFromRaycast() {
/*     */     class_243 point;
/*  96 */     class_746 player = (class_310.method_1551()).field_1724;
/*  97 */     if (player == null) return None.INSTANCE;
/*     */     
/*  99 */     class_243 look = Axiom.configuration.internal.useCenterOfScreenForArcball ? player.method_5720() : EditorUI.getMouseLookVector();
/* 100 */     if (look == null) return None.INSTANCE;
/*     */     
/* 102 */     RayCaster.RaycastResult result = RayCaster.raycast((class_1937)(class_310.method_1551()).field_1687, player
/* 103 */         .method_33571(), look, false, false);
/*     */ 
/*     */     
/* 106 */     if (result != null) {
/* 107 */       point = result.getLocation();
/*     */     } else {
/* 109 */       return None.INSTANCE;
/*     */     } 
/*     */     
/* 112 */     float distance = (float)point.method_1022(player.method_33571());
/* 113 */     return new Arcball(point, distance, !Axiom.configuration.internal.useCenterOfScreenForArcball);
/*     */   }
/*     */   
/*     */   protected static final class None
/*     */     extends EditorMovementControls {
/* 118 */     private static final None INSTANCE = new None();
/*     */ 
/*     */     
/*     */     public boolean allowGameInputWhileCaptureKeyboard() {
/* 122 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldStop(boolean isGrabbed) {
/* 127 */       return false;
/*     */     }
/*     */     
/*     */     public void update(double mouseDeltaX, double mouseDeltaY) {}
/*     */   }
/*     */   
/*     */   protected static final class RotateInvert
/*     */     extends EditorMovementControls
/*     */   {
/*     */     private class_243 oldForwards;
/*     */     private float pitch;
/*     */     private float yaw;
/*     */     
/*     */     public RotateInvert(class_243 forwards, float pitch, float yaw) {
/* 141 */       this.oldForwards = forwards;
/* 142 */       this.pitch = pitch;
/* 143 */       this.yaw = yaw;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean allowGameInputWhileCaptureKeyboard() {
/* 148 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldStop(boolean isGrabbed) {
/* 153 */       return !Keybinds.ROTATE_CAMERA.isDownIgnoreMods();
/*     */     }
/*     */ 
/*     */     
/*     */     public void update(double mouseDeltaX, double mouseDeltaY) {
/* 158 */       class_243 forwards = EditorUI.getMouseForwardsVector();
/* 159 */       class_746 player = (class_310.method_1551()).field_1724;
/* 160 */       if (forwards == null || player == null)
/*     */         return; 
/* 162 */       double differenceY = forwards.field_1351 - this.oldForwards.field_1351;
/* 163 */       double pitchDelta = Math.toDegrees(Math.asin(differenceY / 2.0D)) * 2.0D;
/* 164 */       this.pitch = class_3532.method_15393(this.pitch - (float)pitchDelta);
/* 165 */       this.pitch = class_3532.method_15363(this.pitch, -90.0F, 90.0F);
/*     */       
/* 167 */       double yaw1 = Math.toDegrees(Math.atan2(this.oldForwards.field_1352, this.oldForwards.field_1350));
/* 168 */       double yaw2 = Math.toDegrees(Math.atan2(forwards.field_1352, forwards.field_1350));
/* 169 */       double yawDelta = -class_3532.method_15338(yaw1 - yaw2);
/* 170 */       this.yaw = class_3532.method_15393(this.yaw - (float)yawDelta);
/*     */       
/* 172 */       this.oldForwards = forwards;
/*     */       
/* 174 */       player.method_36457(this.pitch);
/* 175 */       player.method_36456(this.yaw);
/*     */     }
/*     */   }
/*     */   
/*     */   protected static final class Rotate extends EditorMovementControls {
/*     */     private final class_243 originalForwards;
/*     */     private final class_241 originalAngles;
/*     */     
/*     */     public Rotate(class_243 originalForwards, class_241 originalAngles) {
/* 184 */       this.originalForwards = originalForwards;
/* 185 */       this.originalAngles = originalAngles;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean allowGameInputWhileCaptureKeyboard() {
/* 190 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldStop(boolean isGrabbed) {
/* 195 */       return !Keybinds.ROTATE_CAMERA.isDownIgnoreMods();
/*     */     }
/*     */ 
/*     */     
/*     */     public void update(double mouseDeltaX, double mouseDeltaY) {
/* 200 */       class_243 forwards = EditorUI.getMouseForwardsVector();
/* 201 */       class_746 player = (class_310.method_1551()).field_1724;
/* 202 */       if (forwards == null || player == null)
/*     */         return; 
/* 204 */       float pitch = this.originalAngles.field_1343;
/* 205 */       float yaw = this.originalAngles.field_1342;
/* 206 */       class_243 lastVector = this.originalForwards;
/* 207 */       for (int i = 1; i <= 10; i++) {
/* 208 */         class_243 thisVector = this.originalForwards.method_35590(forwards, (i / 10.0F));
/*     */ 
/*     */         
/* 211 */         double differenceY = lastVector.field_1351 - thisVector.field_1351;
/* 212 */         double pitchDelta = Math.toDegrees(Math.asin(differenceY / 2.0D)) * 2.0D;
/* 213 */         pitch = class_3532.method_15393(pitch - (float)pitchDelta);
/* 214 */         pitch = class_3532.method_15363(pitch, -90.0F, 90.0F);
/*     */ 
/*     */         
/* 217 */         double yaw1 = Math.toDegrees(Math.atan2(lastVector.field_1352, lastVector.field_1350));
/* 218 */         double yaw2 = Math.toDegrees(Math.atan2(thisVector.field_1352, thisVector.field_1350));
/* 219 */         double yawDelta = class_3532.method_15338(yaw1 - yaw2);
/*     */ 
/*     */         
/* 222 */         Vector3f forwards3f = lastVector.method_35590(thisVector, 0.5D).method_46409();
/*     */         
/* 224 */         forwards3f.x = -forwards3f.x;
/* 225 */         forwards3f.z = -forwards3f.z;
/*     */         
/* 227 */         forwards3f.rotateX((float)Math.toRadians(pitch));
/* 228 */         forwards3f.normalize();
/* 229 */         float radius = (float)Math.sqrt((1.0F - forwards3f.y() * forwards3f.y())) * 1.08F;
/* 230 */         if (radius < 0.2F) radius = 0.2F;
/*     */         
/* 232 */         yaw = class_3532.method_15393(yaw - (float)yawDelta / radius);
/*     */         
/* 234 */         lastVector = thisVector;
/*     */       } 
/*     */ 
/*     */       
/* 238 */       player.method_36457(pitch);
/* 239 */       player.method_36456(yaw);
/*     */     }
/*     */   }
/*     */   
/*     */   protected static final class Pan extends EditorMovementControls {
/*     */     private final class_243 originalPos;
/*     */     private final Vector3f planePoint;
/*     */     private final Vector3f planeNormal;
/*     */     
/*     */     public Pan(class_243 originalPos, Vector3f planePoint, Vector3f planeNormal) {
/* 249 */       this.originalPos = originalPos;
/* 250 */       this.planePoint = planePoint;
/* 251 */       this.planeNormal = planeNormal;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean allowGameInputWhileCaptureKeyboard() {
/* 256 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldStop(boolean isGrabbed) {
/* 261 */       return !Keybinds.PAN_CAMERA.isDownIgnoreMods();
/*     */     }
/*     */ 
/*     */     
/*     */     public void update(double mouseDeltaX, double mouseDeltaY) {
/* 266 */       class_243 forwards = EditorUI.getMouseForwardsVector();
/* 267 */       class_746 player = (class_310.method_1551()).field_1724;
/* 268 */       if (forwards == null || player == null)
/*     */         return; 
/* 270 */       Vector3f origin = this.originalPos.method_1031(0.0D, player.method_5751(), 0.0D).method_46409();
/* 271 */       Vector3f view = EditorUI.getMouseLookVectorFromForwards(forwards).method_46409();
/*     */       
/* 273 */       float distance = Intersectionf.intersectRayPlane((Vector3fc)origin, (Vector3fc)view, (Vector3fc)this.planePoint, (Vector3fc)this.planeNormal, 1.0E-5F);
/* 274 */       if (distance < 0.0F)
/*     */         return; 
/* 276 */       Vector3f targetPoint = origin.add((Vector3fc)(new Vector3f((Vector3fc)view)).mul(distance));
/* 277 */       Vector3f targetDelta = (new Vector3f((Vector3fc)targetPoint)).sub((Vector3fc)this.planePoint);
/*     */       
/* 279 */       class_243 finalPos = this.originalPos.method_1023(targetDelta.x, targetDelta.y, targetDelta.z);
/* 280 */       player.method_33574(finalPos);
/* 281 */       player.method_22862();
/*     */     }
/*     */   }
/*     */   
/*     */   protected static final class Arcball
/*     */     extends EditorMovementControls {
/*     */     private final class_243 point;
/*     */     private float distance;
/*     */     private boolean snapLook;
/* 290 */     private float realXRot = 0.0F;
/* 291 */     private float realYRot = 0.0F;
/*     */     
/*     */     public Arcball(class_243 point, float distance, boolean snapLook) {
/* 294 */       this.point = point;
/* 295 */       this.distance = Math.max(1.0F, distance);
/* 296 */       this.snapLook = snapLook;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean allowGameInputWhileCaptureKeyboard() {
/* 301 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldStop(boolean isGrabbed) {
/* 306 */       return !isGrabbed;
/*     */     }
/*     */ 
/*     */     
/*     */     public void update(double mouseDeltaX, double mouseDeltaY) {
/* 311 */       class_746 player = (class_310.method_1551()).field_1724;
/* 312 */       if (player == null)
/*     */         return; 
/* 314 */       if (this.snapLook) {
/* 315 */         this.snapLook = false;
/*     */         
/* 317 */         class_243 look = EditorUI.getMouseLookVector();
/* 318 */         double horizontal = Math.sqrt(look.field_1352 * look.field_1352 + look.field_1350 * look.field_1350);
/*     */         
/* 320 */         float newXRot = class_3532.method_15393((float)Math.toDegrees(-class_3532.method_15349(look.field_1351, horizontal)));
/* 321 */         float newYRot = class_3532.method_15393((float)Math.toDegrees(class_3532.method_15349(look.field_1350, look.field_1352)) - 90.0F);
/*     */         
/* 323 */         player.method_36457(newXRot);
/* 324 */         player.method_36456(newYRot);
/*     */         
/* 326 */         this.realXRot = newXRot;
/* 327 */         this.realYRot = newYRot;
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 332 */       double baseSensitivity = ((Double)(class_310.method_1551()).field_1690.method_42495().method_41753()).doubleValue() * 0.6000000238418579D + 0.20000000298023224D;
/* 333 */       double sensitivity = baseSensitivity * baseSensitivity * baseSensitivity * 8.0D;
/* 334 */       int invert = ((Boolean)(class_310.method_1551()).field_1690.method_42438().method_41753()).booleanValue() ? -1 : 1;
/*     */       
/* 336 */       if (Keybinds.ARCBALL_CARDINAL_SNAP.isDown()) {
/* 337 */         player.method_36456(this.realYRot);
/* 338 */         player.method_36457(this.realXRot);
/* 339 */         player.method_5872(mouseDeltaX * sensitivity, mouseDeltaY * sensitivity * invert);
/* 340 */         this.realXRot = player.method_36455();
/* 341 */         this.realYRot = player.method_36454();
/*     */         
/* 343 */         class_243 look = player.method_5720();
/* 344 */         if (look.field_1351 < -0.5D) {
/* 345 */           player.method_36457(90.0F);
/* 346 */         } else if (look.field_1351 > 0.5D) {
/* 347 */           player.method_36457(-90.0F);
/*     */         } else {
/* 349 */           player.method_36457(0.0F);
/* 350 */           player.method_36456(Math.round(player.method_36454() / 90.0F) * 90.0F);
/*     */         } 
/*     */       } else {
/* 353 */         player.method_5872(mouseDeltaX * sensitivity, mouseDeltaY * sensitivity * invert);
/* 354 */         this.realXRot = player.method_36455();
/* 355 */         this.realYRot = player.method_36454();
/*     */       } 
/*     */       
/* 358 */       if (EditorUI.getIO().getMouseWheel() != 0.0F) {
/* 359 */         float wheel = Math.signum(EditorUI.getIO().getMouseWheel());
/*     */         
/* 361 */         float move = this.distance * 0.05F;
/* 362 */         if (move > 4.0F) move = 4.0F + (float)Math.sqrt((move - 4.0F)); 
/* 363 */         move *= wheel;
/* 364 */         if (EditorUI.isMoveQuickDown()) move *= 2.0F;
/*     */         
/* 366 */         this.distance = Math.max(1.0F, this.distance - move);
/*     */       } 
/*     */       
/* 369 */       class_243 position = this.point.method_1020(player.method_5720().method_1021(this.distance));
/*     */       
/* 371 */       (class_310.method_1551()).field_1724.method_33574(position.method_1023(0.0D, player.method_5751(), 0.0D));
/* 372 */       (class_310.method_1551()).field_1724.method_22862();
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\EditorMovementControls.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */