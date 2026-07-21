/*    */ package com.moulberry.axiom.capabilities;
/*    */ 
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.configuration.AxiomConfig;
/*    */ import com.moulberry.axiom.configuration.FlightDirection;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.class_1313;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3532;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EnhancedFlight
/*    */ {
/*    */   public static float getFlightSpeed(class_746 player) {
/* 19 */     AxiomConfig.SubcategoryMovement config = Axiom.configuration.movement;
/* 20 */     float momentum = (EditorUI.isActive() && !config.syncIngameMovementWithEditorUI) ? 0.0F : (float)Math.sqrt((config.flightMomentum / 100.0F));
/* 21 */     float sprintMult = class_3532.method_16439(momentum, 2.5F, 2.0F);
/* 22 */     float baseMult = class_3532.method_16439(momentum, 10.0F, 1.0F);
/*    */     
/* 24 */     float sprintMultiplier = ((class_310.method_1551()).field_1690.field_1867.method_1434() || player.method_5624()) ? sprintMult : 1.0F;
/* 25 */     return player.method_31549().method_7252() * sprintMultiplier * baseMult;
/*    */   }
/*    */   
/*    */   public static void doFlight(class_746 player, class_243 movementInput, float flyingSpeed, Consumer<class_243> superTravel) {
/* 29 */     AxiomConfig.SubcategoryMovement config = Axiom.configuration.movement;
/* 30 */     boolean cameraDirection = ((EditorUI.isActive() && !config.syncIngameMovementWithEditorUI) || config.flightDirection == FlightDirection.CAMERA);
/*    */     
/* 32 */     boolean originalHasNoGravity = player.method_5740();
/* 33 */     double oldX = player.method_23317();
/* 34 */     double oldY = player.method_23318();
/* 35 */     double oldZ = player.method_23321();
/*    */     
/* 37 */     if (cameraDirection) {
/* 38 */       double sin = -Math.sin(Math.toRadians(player.method_36455()));
/* 39 */       double cos = Math.cos(Math.toRadians(player.method_36455()));
/*    */       
/* 41 */       movementInput = new class_243(movementInput.field_1352, sin * movementInput.field_1350, cos * movementInput.field_1350);
/*    */       
/* 43 */       player.method_5875(true);
/*    */     } 
/*    */     
/* 46 */     float movementY = 0.0F;
/*    */     
/* 48 */     if (player.field_3913.field_54155.comp_3164()) movementY--; 
/* 49 */     if (player.field_3913.field_54155.comp_3163()) movementY++;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 54 */     if (movementY != 0.0F) {
/* 55 */       player.method_5784(class_1313.field_6308, new class_243(0.0D, (flyingSpeed * movementY) * 0.98D, 0.0D));
/*    */       
/* 57 */       if (movementY < 0.0F && !(class_310.method_1551()).field_1761.method_2928()) {
/* 58 */         double expectedY = oldY + (flyingSpeed * movementY) * 0.98D;
/* 59 */         if (Math.abs(player.method_23318() - expectedY) > 1.0E-5D) {
/* 60 */           player.method_24830(true);
/* 61 */           (player.method_31549()).field_7479 = false;
/* 62 */           player.method_7355();
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 67 */     double beforeY = (player.method_18798()).field_1351;
/* 68 */     superTravel.accept(movementInput);
/*    */     
/* 70 */     double momentum = EditorUI.isActive() ? 0.0D : Math.cbrt((config.flightMomentum / 100.0F));
/* 71 */     class_243 deltaMovement = player.method_18798();
/* 72 */     if (cameraDirection) {
/* 73 */       player.method_18800(deltaMovement.field_1352 * momentum, deltaMovement.field_1351 * 0.92857D * momentum, deltaMovement.field_1350 * momentum);
/*    */     } else {
/* 75 */       player.method_18800(deltaMovement.field_1352 * momentum, beforeY * 0.6D * momentum, deltaMovement.field_1350 * momentum);
/*    */     } 
/*    */     
/* 78 */     if (cameraDirection && movementY >= 0.0F) {
/* 79 */       player.method_24830(false);
/*    */     }
/*    */     
/* 82 */     player.method_5875(originalHasNoGravity);
/* 83 */     player.method_38785();
/* 84 */     if (player.method_6128()) player.method_23670(); 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\capabilities\EnhancedFlight.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */