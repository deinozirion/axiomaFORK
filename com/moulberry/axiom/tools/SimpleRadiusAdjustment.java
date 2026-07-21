/*    */ package com.moulberry.axiom.tools;
/*    */ 
/*    */ import com.moulberry.axiom.RayCaster;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import imgui.ImDrawList;
/*    */ import imgui.ImGui;
/*    */ import net.minecraft.class_241;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_3532;
/*    */ 
/*    */ public class SimpleRadiusAdjustment
/*    */ {
/*    */   public static boolean initiateAdjustment(int[] radius, float[] baseRadiusAdjustment) {
/* 14 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/* 15 */     if (result == null) return false;
/*    */     
/* 17 */     float raycastDistance = (float)result.getLocation().method_1022((class_310.method_1551()).field_1724.method_33571());
/*    */     
/* 19 */     float m11 = EditorUI.lastProjectionMatrix.m11();
/* 20 */     baseRadiusAdjustment[0] = radius[0] / raycastDistance / 2.0F * m11 * ImGui.getMainViewport().getSizeY();
/* 21 */     return true;
/*    */   }
/*    */   
/*    */   public static class_241 renderAdjustment(float mouseX, float mouseY, class_241 mouseDelta, int maxRadius, int[] radius, float[] baseRadiusAdjustment) {
/* 25 */     ImDrawList drawList = ImGui.getForegroundDrawList();
/*    */     
/* 27 */     RayCaster.RaycastResult result = Tool.raycastBlock();
/* 28 */     if (result == null) return mouseDelta;
/*    */     
/* 30 */     float deltaX = mouseDelta.field_1343 + baseRadiusAdjustment[0];
/* 31 */     float deltaY = mouseDelta.field_1342;
/*    */     
/* 33 */     double raycastDistance = result.getLocation().method_1022((class_310.method_1551()).field_1724.method_33571());
/* 34 */     float actualLength = (float)Math.sqrt((deltaX * deltaX + deltaY * deltaY));
/*    */     
/* 36 */     float m11 = EditorUI.lastProjectionMatrix.m11();
/*    */     
/* 38 */     int newRadius = (int)Math.round((actualLength / ImGui.getMainViewport().getSizeY()) * raycastDistance * 2.0D / m11);
/* 39 */     if (newRadius < 0) newRadius = 0; 
/* 40 */     if (newRadius > maxRadius) newRadius = maxRadius; 
/* 41 */     radius[0] = newRadius;
/*    */     
/* 43 */     if (deltaX != 0.0F || deltaY != 0.0F) {
/* 44 */       float targetLength = 6.0F;
/* 45 */       float divisions = actualLength / targetLength;
/*    */       
/* 47 */       if (divisions < 1.0F) divisions = 1.0F; 
/* 48 */       if (divisions > 100.0F) divisions = 100.0F;
/*    */       
/* 50 */       for (int i = 1; i < divisions; i += 2) {
/* 51 */         float x1 = deltaX - deltaX * i / divisions;
/* 52 */         float y1 = deltaY - deltaY * i / divisions;
/* 53 */         float x2 = deltaX - deltaX * Math.min(1.0F, (i + 1) / divisions);
/* 54 */         float y2 = deltaY - deltaY * Math.min(1.0F, (i + 1) / divisions);
/*    */         
/* 56 */         drawList.addLine(mouseX + x1, mouseY + y1, mouseX + x2, mouseY + y2, -16777216, 1.0F);
/*    */       } 
/*    */       
/* 59 */       float angle = (float)Math.atan2(deltaX, deltaY);
/* 60 */       float arrowMainX = class_3532.method_15374(angle);
/* 61 */       float arrowMainY = class_3532.method_15362(angle);
/* 62 */       float arrowLeftX = class_3532.method_15374(angle + 2.3561945F);
/* 63 */       float arrowLeftY = class_3532.method_15362(angle + 2.3561945F);
/* 64 */       float arrowRightX = class_3532.method_15374(angle - 2.3561945F);
/* 65 */       float arrowRightY = class_3532.method_15362(angle - 2.3561945F);
/*    */       
/* 67 */       drawList.addLine(mouseX + deltaX + arrowMainX * 4.0F, mouseY + deltaY + arrowMainY * 4.0F, mouseX + deltaX + arrowMainX * 15.0F, mouseY + deltaY + arrowMainY * 15.0F, -16777216, 2.0F);
/*    */ 
/*    */       
/* 70 */       drawList.addLine(mouseX + deltaX + arrowMainX * 15.0F - arrowLeftX, mouseY + deltaY + arrowMainY * 15.0F - arrowLeftY, mouseX + deltaX + arrowMainX * 15.0F + arrowLeftX * 7.0F, mouseY + deltaY + arrowMainY * 15.0F + arrowLeftY * 7.0F, -16777216, 2.0F);
/*    */ 
/*    */       
/* 73 */       drawList.addLine(mouseX + deltaX + arrowMainX * 15.0F - arrowRightX, mouseY + deltaY + arrowMainY * 15.0F - arrowRightY, mouseX + deltaX + arrowMainX * 15.0F + arrowRightX * 7.0F, mouseY + deltaY + arrowMainY * 15.0F + arrowRightY * 7.0F, -16777216, 2.0F);
/*    */ 
/*    */ 
/*    */       
/* 77 */       drawList.addLine(mouseX + deltaX - arrowMainX * 4.0F, mouseY + deltaY - arrowMainY * 4.0F, mouseX + deltaX - arrowMainX * 15.0F, mouseY + deltaY - arrowMainY * 15.0F, -16777216, 2.0F);
/*    */ 
/*    */       
/* 80 */       drawList.addLine(mouseX + deltaX - arrowMainX * 15.0F + arrowLeftX, mouseY + deltaY - arrowMainY * 15.0F + arrowLeftY, mouseX + deltaX - arrowMainX * 15.0F - arrowLeftX * 7.0F, mouseY + deltaY - arrowMainY * 15.0F - arrowLeftY * 7.0F, -16777216, 2.0F);
/*    */ 
/*    */       
/* 83 */       drawList.addLine(mouseX + deltaX - arrowMainX * 15.0F + arrowRightX, mouseY + deltaY - arrowMainY * 15.0F + arrowRightY, mouseX + deltaX - arrowMainX * 15.0F - arrowRightX * 7.0F, mouseY + deltaY - arrowMainY * 15.0F - arrowRightY * 7.0F, -16777216, 2.0F);
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 88 */     return mouseDelta;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\SimpleRadiusAdjustment.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */