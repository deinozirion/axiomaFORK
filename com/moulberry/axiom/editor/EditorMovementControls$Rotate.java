/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import net.minecraft.class_241;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_746;
/*     */ import org.joml.Vector3f;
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
/*     */ public final class Rotate
/*     */   extends EditorMovementControls
/*     */ {
/*     */   private final class_243 originalForwards;
/*     */   private final class_241 originalAngles;
/*     */   
/*     */   public Rotate(class_243 originalForwards, class_241 originalAngles) {
/* 184 */     this.originalForwards = originalForwards;
/* 185 */     this.originalAngles = originalAngles;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean allowGameInputWhileCaptureKeyboard() {
/* 190 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldStop(boolean isGrabbed) {
/* 195 */     return !Keybinds.ROTATE_CAMERA.isDownIgnoreMods();
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(double mouseDeltaX, double mouseDeltaY) {
/* 200 */     class_243 forwards = EditorUI.getMouseForwardsVector();
/* 201 */     class_746 player = (class_310.method_1551()).field_1724;
/* 202 */     if (forwards == null || player == null)
/*     */       return; 
/* 204 */     float pitch = this.originalAngles.field_1343;
/* 205 */     float yaw = this.originalAngles.field_1342;
/* 206 */     class_243 lastVector = this.originalForwards;
/* 207 */     for (int i = 1; i <= 10; i++) {
/* 208 */       class_243 thisVector = this.originalForwards.method_35590(forwards, (i / 10.0F));
/*     */ 
/*     */       
/* 211 */       double differenceY = lastVector.field_1351 - thisVector.field_1351;
/* 212 */       double pitchDelta = Math.toDegrees(Math.asin(differenceY / 2.0D)) * 2.0D;
/* 213 */       pitch = class_3532.method_15393(pitch - (float)pitchDelta);
/* 214 */       pitch = class_3532.method_15363(pitch, -90.0F, 90.0F);
/*     */ 
/*     */       
/* 217 */       double yaw1 = Math.toDegrees(Math.atan2(lastVector.field_1352, lastVector.field_1350));
/* 218 */       double yaw2 = Math.toDegrees(Math.atan2(thisVector.field_1352, thisVector.field_1350));
/* 219 */       double yawDelta = class_3532.method_15338(yaw1 - yaw2);
/*     */ 
/*     */       
/* 222 */       Vector3f forwards3f = lastVector.method_35590(thisVector, 0.5D).method_46409();
/*     */       
/* 224 */       forwards3f.x = -forwards3f.x;
/* 225 */       forwards3f.z = -forwards3f.z;
/*     */       
/* 227 */       forwards3f.rotateX((float)Math.toRadians(pitch));
/* 228 */       forwards3f.normalize();
/* 229 */       float radius = (float)Math.sqrt((1.0F - forwards3f.y() * forwards3f.y())) * 1.08F;
/* 230 */       if (radius < 0.2F) radius = 0.2F;
/*     */       
/* 232 */       yaw = class_3532.method_15393(yaw - (float)yawDelta / radius);
/*     */       
/* 234 */       lastVector = thisVector;
/*     */     } 
/*     */ 
/*     */     
/* 238 */     player.method_36457(pitch);
/* 239 */     player.method_36456(yaw);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\EditorMovementControls$Rotate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */