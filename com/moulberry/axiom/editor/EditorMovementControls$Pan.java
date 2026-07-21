/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Intersectionf;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Pan
/*     */   extends EditorMovementControls
/*     */ {
/*     */   private final class_243 originalPos;
/*     */   private final Vector3f planePoint;
/*     */   private final Vector3f planeNormal;
/*     */   
/*     */   public Pan(class_243 originalPos, Vector3f planePoint, Vector3f planeNormal) {
/* 249 */     this.originalPos = originalPos;
/* 250 */     this.planePoint = planePoint;
/* 251 */     this.planeNormal = planeNormal;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean allowGameInputWhileCaptureKeyboard() {
/* 256 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldStop(boolean isGrabbed) {
/* 261 */     return !Keybinds.PAN_CAMERA.isDownIgnoreMods();
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(double mouseDeltaX, double mouseDeltaY) {
/* 266 */     class_243 forwards = EditorUI.getMouseForwardsVector();
/* 267 */     class_746 player = (class_310.method_1551()).field_1724;
/* 268 */     if (forwards == null || player == null)
/*     */       return; 
/* 270 */     Vector3f origin = this.originalPos.method_1031(0.0D, player.method_5751(), 0.0D).method_46409();
/* 271 */     Vector3f view = EditorUI.getMouseLookVectorFromForwards(forwards).method_46409();
/*     */     
/* 273 */     float distance = Intersectionf.intersectRayPlane((Vector3fc)origin, (Vector3fc)view, (Vector3fc)this.planePoint, (Vector3fc)this.planeNormal, 1.0E-5F);
/* 274 */     if (distance < 0.0F)
/*     */       return; 
/* 276 */     Vector3f targetPoint = origin.add((Vector3fc)(new Vector3f((Vector3fc)view)).mul(distance));
/* 277 */     Vector3f targetDelta = (new Vector3f((Vector3fc)targetPoint)).sub((Vector3fc)this.planePoint);
/*     */     
/* 279 */     class_243 finalPos = this.originalPos.method_1023(targetDelta.x, targetDelta.y, targetDelta.z);
/* 280 */     player.method_33574(finalPos);
/* 281 */     player.method_22862();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\EditorMovementControls$Pan.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */