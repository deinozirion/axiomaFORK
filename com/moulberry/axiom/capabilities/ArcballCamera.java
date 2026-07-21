/*     */ package com.moulberry.axiom.capabilities;
/*     */ 
/*     */ import com.moulberry.axiom.editor.EditorUI;
/*     */ import com.moulberry.axiom.integration.ServerIntegration;
/*     */ import net.minecraft.class_1313;
/*     */ import net.minecraft.class_2183;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_746;
/*     */ 
/*     */ public class ArcballCamera
/*     */ {
/*  14 */   private static class_243 target = null;
/*  15 */   private static float targetDistance = 0.0F;
/*     */ 
/*     */   
/*     */   public static void handlePlayerTravel(class_746 localPlayer) {
/*  19 */     if (isLocked()) {
/*  20 */       if (!allowCameraLock(localPlayer)) {
/*  21 */         target = null;
/*     */         
/*     */         return;
/*     */       } 
/*  25 */       targetDistance = (float)target.method_1022(localPlayer.method_33571());
/*     */       
/*  27 */       lookAt(localPlayer, target);
/*  28 */       localPlayer.method_22862();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void handlePlayerTurn(class_746 localPlayer) {
/*  33 */     if (isLocked()) {
/*  34 */       if (!allowCameraLock(localPlayer)) {
/*  35 */         target = null;
/*     */         
/*     */         return;
/*     */       } 
/*  39 */       updatePosition(localPlayer);
/*  40 */       localPlayer.method_22862();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addTargetDistance(int delta) {
/*  45 */     if (isLocked()) {
/*  46 */       if (!allowCameraLock((class_310.method_1551()).field_1724)) {
/*  47 */         target = null;
/*     */         
/*     */         return;
/*     */       } 
/*  51 */       if (delta != 0) {
/*  52 */         float wheel = Math.signum(delta);
/*     */         
/*  54 */         float move = targetDistance * 0.05F;
/*  55 */         if (move > 4.0F) move = 4.0F + (float)Math.sqrt((move - 4.0F)); 
/*  56 */         move *= wheel;
/*  57 */         if (EditorUI.isMoveQuickDown()) move *= 2.0F;
/*     */         
/*  59 */         targetDistance = Math.max(1.0F, targetDistance - move);
/*     */       } 
/*     */ 
/*     */       
/*  63 */       updatePosition((class_310.method_1551()).field_1724);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void updatePosition(class_746 localPlayer) {
/*  68 */     class_243 look = localPlayer.method_5720();
/*  69 */     class_243 position = target.method_1020(look.method_1021(targetDistance));
/*  70 */     class_243 delta = position.method_1020(localPlayer.method_33571());
/*     */     
/*  72 */     localPlayer.method_5784(class_1313.field_6308, delta);
/*     */     
/*  74 */     lookAt(localPlayer, target);
/*  75 */     localPlayer.method_18799(class_243.field_1353);
/*     */   }
/*     */   
/*     */   public static void lock(class_243 target, float distance) {
/*  79 */     class_746 localPlayer = (class_310.method_1551()).field_1724;
/*  80 */     if (!isLocked() && allowCameraLock(localPlayer)) {
/*  81 */       ArcballCamera.target = target;
/*  82 */       targetDistance = distance;
/*     */       
/*  84 */       lookAt(localPlayer, target);
/*  85 */       ServerIntegration.syncFlySpeed();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void lookAt(class_746 localPlayer, class_243 target) {
/*  90 */     float yRot = localPlayer.method_36454();
/*  91 */     localPlayer.method_5702(class_2183.class_2184.field_9851, target);
/*     */     
/*  93 */     if (Math.cos(Math.toRadians(localPlayer.method_36455())) < 1.0E-5D) {
/*  94 */       localPlayer.method_36456(yRot);
/*     */     }
/*     */     else {
/*     */       
/*  98 */       float clampedDelta = class_3532.method_15393(localPlayer.method_36454() - yRot);
/*  99 */       localPlayer.method_36456(yRot + clampedDelta);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void unlock() {
/* 104 */     target = null;
/*     */   }
/*     */   
/*     */   public static boolean isLocked() {
/* 108 */     return (target != null);
/*     */   }
/*     */   
/*     */   private static boolean allowCameraLock(class_746 localPlayer) {
/* 112 */     return (localPlayer != null && (localPlayer.method_31549()).field_7478);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\ArcballCamera.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */