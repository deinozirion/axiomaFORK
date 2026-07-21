/*    */ package com.moulberry.axiom.pather;
/*    */ 
/*    */ import com.moulberry.axiom.RayCaster;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.class_241;
/*    */ import net.minecraft.class_243;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_746;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ToolPatherVec3
/*    */ {
/*    */   private class_243 lastPosition;
/* 18 */   private class_243 lastLookDirection = null;
/* 19 */   private class_241 lastMousePosition = null;
/*    */   
/*    */   public void update(Consumer<RayCaster.RaycastResult> consumer) {
/* 22 */     class_746 class_746 = (class_310.method_1551()).field_1724;
/* 23 */     if (class_746 == null || class_746 != class_310.method_1551().method_1560())
/*    */       return; 
/* 25 */     if (!EditorUI.isActive())
/* 26 */       return;  if (EditorUI.isMovingCamera())
/* 27 */       return;  class_243 currentLookDirection = EditorUI.getMouseLookVector();
/* 28 */     if (currentLookDirection == null)
/*    */       return; 
/* 30 */     class_243 start = class_746.method_33571();
/*    */     
/* 32 */     if (this.lastLookDirection == null || this.lastPosition == null) {
/* 33 */       RayCaster.RaycastResult raycastResult = RayCaster.raycast(class_746.method_37908(), start, currentLookDirection, false, true, false);
/* 34 */       if (raycastResult != null) {
/* 35 */         this.lastLookDirection = currentLookDirection;
/* 36 */         this.lastMousePosition = new class_241(EditorUI.getIO().getMousePosX(), EditorUI.getIO().getMousePosY());
/* 37 */         this.lastPosition = raycastResult.getLocation();
/*    */         
/* 39 */         consumer.accept(raycastResult);
/*    */       } 
/*    */     } else {
/* 42 */       List<class_241> mousePositions = EditorUI.imguiGlfw.getCapturedInterframeMousePositions();
/*    */       
/* 44 */       for (class_241 mousePosition : mousePositions) {
/* 45 */         float mouseDX = mousePosition.field_1343 - this.lastMousePosition.field_1343;
/* 46 */         float mouseDY = mousePosition.field_1342 - this.lastMousePosition.field_1342;
/*    */         
/* 48 */         if (mouseDX == 0.0F && mouseDY == 0.0F) {
/*    */           continue;
/*    */         }
/*    */         
/* 52 */         float distance = (float)Math.sqrt((mouseDX * mouseDX + mouseDY * mouseDY));
/* 53 */         int mouseSteps = (int)Math.max(1.0D, Math.ceil(distance));
/*    */         
/* 55 */         for (int j = 1; j <= mouseSteps; j++) {
/* 56 */           float mouseX = this.lastMousePosition.field_1343 + mouseDX * j / mouseSteps;
/* 57 */           float mouseY = this.lastMousePosition.field_1342 + mouseDY * j / mouseSteps;
/*    */           
/* 59 */           class_243 lookDirection = EditorUI.getMouseLookVector(mouseX, mouseY);
/* 60 */           if (lookDirection != null) {
/*    */             
/* 62 */             double dot = this.lastLookDirection.method_1026(lookDirection);
/* 63 */             double angleChange = Math.toDegrees(Math.acos(dot));
/*    */             
/* 65 */             int steps = 1;
/* 66 */             if (angleChange > 1.0D) steps = (int)Math.ceil(angleChange);
/*    */             
/* 68 */             for (int i = 1; i <= steps; i++) {
/* 69 */               double f = (i / steps);
/* 70 */               class_243 look = this.lastLookDirection.method_35590(lookDirection, f);
/*    */               
/* 72 */               RayCaster.RaycastResult raycastResult = RayCaster.raycast(class_746.method_37908(), start, look, false, true, false);
/* 73 */               if (raycastResult != null && !this.lastPosition.equals(raycastResult.getLocation())) {
/* 74 */                 this.lastPosition = raycastResult.getLocation();
/* 75 */                 consumer.accept(raycastResult);
/*    */               } 
/*    */             } 
/*    */             
/* 79 */             this.lastLookDirection = lookDirection;
/*    */           } 
/*    */         } 
/* 82 */         this.lastMousePosition = mousePosition;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\pather\ToolPatherVec3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */