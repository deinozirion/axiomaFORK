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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Arcball
/*     */   extends EditorMovementControls
/*     */ {
/*     */   private final class_243 point;
/*     */   private float distance;
/*     */   private boolean snapLook;
/* 290 */   private float realXRot = 0.0F;
/* 291 */   private float realYRot = 0.0F;
/*     */   
/*     */   public Arcball(class_243 point, float distance, boolean snapLook) {
/* 294 */     this.point = point;
/* 295 */     this.distance = Math.max(1.0F, distance);
/* 296 */     this.snapLook = snapLook;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean allowGameInputWhileCaptureKeyboard() {
/* 301 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldStop(boolean isGrabbed) {
/* 306 */     return !isGrabbed;
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(double mouseDeltaX, double mouseDeltaY) {
/* 311 */     class_746 player = (class_310.method_1551()).field_1724;
/* 312 */     if (player == null)
/*     */       return; 
/* 314 */     if (this.snapLook) {
/* 315 */       this.snapLook = false;
/*     */       
/* 317 */       class_243 look = EditorUI.getMouseLookVector();
/* 318 */       double horizontal = Math.sqrt(look.field_1352 * look.field_1352 + look.field_1350 * look.field_1350);
/*     */       
/* 320 */       float newXRot = class_3532.method_15393((float)Math.toDegrees(-class_3532.method_15349(look.field_1351, horizontal)));
/* 321 */       float newYRot = class_3532.method_15393((float)Math.toDegrees(class_3532.method_15349(look.field_1350, look.field_1352)) - 90.0F);
/*     */       
/* 323 */       player.method_36457(newXRot);
/* 324 */       player.method_36456(newYRot);
/*     */       
/* 326 */       this.realXRot = newXRot;
/* 327 */       this.realYRot = newYRot;
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 332 */     double baseSensitivity = ((Double)(class_310.method_1551()).field_1690.method_42495().method_41753()).doubleValue() * 0.6000000238418579D + 0.20000000298023224D;
/* 333 */     double sensitivity = baseSensitivity * baseSensitivity * baseSensitivity * 8.0D;
/* 334 */     int invert = ((Boolean)(class_310.method_1551()).field_1690.method_42438().method_41753()).booleanValue() ? -1 : 1;
/*     */     
/* 336 */     if (Keybinds.ARCBALL_CARDINAL_SNAP.isDown()) {
/* 337 */       player.method_36456(this.realYRot);
/* 338 */       player.method_36457(this.realXRot);
/* 339 */       player.method_5872(mouseDeltaX * sensitivity, mouseDeltaY * sensitivity * invert);
/* 340 */       this.realXRot = player.method_36455();
/* 341 */       this.realYRot = player.method_36454();
/*     */       
/* 343 */       class_243 look = player.method_5720();
/* 344 */       if (look.field_1351 < -0.5D) {
/* 345 */         player.method_36457(90.0F);
/* 346 */       } else if (look.field_1351 > 0.5D) {
/* 347 */         player.method_36457(-90.0F);
/*     */       } else {
/* 349 */         player.method_36457(0.0F);
/* 350 */         player.method_36456(Math.round(player.method_36454() / 90.0F) * 90.0F);
/*     */       } 
/*     */     } else {
/* 353 */       player.method_5872(mouseDeltaX * sensitivity, mouseDeltaY * sensitivity * invert);
/* 354 */       this.realXRot = player.method_36455();
/* 355 */       this.realYRot = player.method_36454();
/*     */     } 
/*     */     
/* 358 */     if (EditorUI.getIO().getMouseWheel() != 0.0F) {
/* 359 */       float wheel = Math.signum(EditorUI.getIO().getMouseWheel());
/*     */       
/* 361 */       float move = this.distance * 0.05F;
/* 362 */       if (move > 4.0F) move = 4.0F + (float)Math.sqrt((move - 4.0F)); 
/* 363 */       move *= wheel;
/* 364 */       if (EditorUI.isMoveQuickDown()) move *= 2.0F;
/*     */       
/* 366 */       this.distance = Math.max(1.0F, this.distance - move);
/*     */     } 
/*     */     
/* 369 */     class_243 position = this.point.method_1020(player.method_5720().method_1021(this.distance));
/*     */     
/* 371 */     (class_310.method_1551()).field_1724.method_33574(position.method_1023(0.0D, player.method_5751(), 0.0D));
/* 372 */     (class_310.method_1551()).field_1724.method_22862();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\EditorMovementControls$Arcball.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */