/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.moulberry.axiom.editor.keybinds.Keybinds;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class RotateInvert
/*     */   extends EditorMovementControls
/*     */ {
/*     */   private class_243 oldForwards;
/*     */   private float pitch;
/*     */   private float yaw;
/*     */   
/*     */   public RotateInvert(class_243 forwards, float pitch, float yaw) {
/* 141 */     this.oldForwards = forwards;
/* 142 */     this.pitch = pitch;
/* 143 */     this.yaw = yaw;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean allowGameInputWhileCaptureKeyboard() {
/* 148 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldStop(boolean isGrabbed) {
/* 153 */     return !Keybinds.ROTATE_CAMERA.isDownIgnoreMods();
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(double mouseDeltaX, double mouseDeltaY) {
/* 158 */     class_243 forwards = EditorUI.getMouseForwardsVector();
/* 159 */     class_746 player = (class_310.method_1551()).field_1724;
/* 160 */     if (forwards == null || player == null)
/*     */       return; 
/* 162 */     double differenceY = forwards.field_1351 - this.oldForwards.field_1351;
/* 163 */     double pitchDelta = Math.toDegrees(Math.asin(differenceY / 2.0D)) * 2.0D;
/* 164 */     this.pitch = class_3532.method_15393(this.pitch - (float)pitchDelta);
/* 165 */     this.pitch = class_3532.method_15363(this.pitch, -90.0F, 90.0F);
/*     */     
/* 167 */     double yaw1 = Math.toDegrees(Math.atan2(this.oldForwards.field_1352, this.oldForwards.field_1350));
/* 168 */     double yaw2 = Math.toDegrees(Math.atan2(forwards.field_1352, forwards.field_1350));
/* 169 */     double yawDelta = -class_3532.method_15338(yaw1 - yaw2);
/* 170 */     this.yaw = class_3532.method_15393(this.yaw - (float)yawDelta);
/*     */     
/* 172 */     this.oldForwards = forwards;
/*     */     
/* 174 */     player.method_36457(this.pitch);
/* 175 */     player.method_36456(this.yaw);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\EditorMovementControls$RotateInvert.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */