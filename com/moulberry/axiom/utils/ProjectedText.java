/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.mojang.blaze3d.systems.RenderSystem;
/*    */ import com.moulberry.axiom.Axiom;
/*    */ import com.moulberry.axiom.editor.EditorUI;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.class_2561;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_327;
/*    */ import net.minecraft.class_4587;
/*    */ import net.minecraft.class_4597;
/*    */ import org.joml.Matrix4f;
/*    */ import org.joml.Matrix4fStack;
/*    */ import org.joml.Vector4f;
/*    */ 
/*    */ public class ProjectedText
/*    */ {
/* 18 */   private static ProjectionMatrixBackup projectionMatrixBackup = null;
/*    */   private static class_327 font;
/* 20 */   private static float scale = 0.0F;
/* 21 */   private static float width = 0.0F;
/* 22 */   private static float height = 0.0F;
/*    */   
/*    */   public static void setupProjectedText() {
/* 25 */     if (projectionMatrixBackup != null) {
/* 26 */       if (Axiom.enableAssertions) {
/* 27 */         throw new RuntimeException("finishProjectedText() called without setupProjectedText()");
/*    */       }
/*    */       
/*    */       return;
/*    */     } 
/* 32 */     font = (class_310.method_1551()).field_1772;
/* 33 */     scale = 2.0F * Math.max(1.0F, Math.min(EditorUI.getIO().getDisplayFramebufferScaleX(), EditorUI.getIO().getDisplayFramebufferScaleY()));
/* 34 */     width = class_310.method_1551().method_22683().method_4489() / scale;
/* 35 */     height = class_310.method_1551().method_22683().method_4506() / scale;
/*    */     
/* 37 */     projectionMatrixBackup = ProjectionMatrixBackup.create();
/* 38 */     RenderHelper.setOrthoProjectionMatrix(width, height);
/* 39 */     Matrix4fStack poseStack = RenderSystem.getModelViewStack();
/*    */     
/* 41 */     poseStack.pushMatrix();
/* 42 */     poseStack.identity();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 47 */     poseStack.translate(0.0F, 0.0F, -1001.0F);
/* 48 */     RenderHelper.tryApplyModelViewMatrix();
/*    */     
/* 50 */     RenderHelper.pushDisableFog();
/*    */   }
/*    */   
/*    */   public static void renderProjectedText(String text, class_4587 matrix, Matrix4f projection, float x, float y, float z) {
/* 54 */     if (projectionMatrixBackup == null) {
/* 55 */       if (Axiom.enableAssertions) {
/* 56 */         throw new RuntimeException("renderProjectedText() called without setupProjectedText()");
/*    */       }
/*    */       
/*    */       return;
/*    */     } 
/* 61 */     Vector4f transformed = matrix.method_23760().method_23761().transform(new Vector4f(x, y, z, 1.0F));
/* 62 */     transformed = projection.transform(transformed);
/* 63 */     int stringWidth = font.method_1727(text);
/* 64 */     if (transformed.w < 0.0F)
/* 65 */       return;  float screenX = Math.round(((transformed.x / transformed.w * 0.5F + 0.5F) * width - stringWidth / 2.0F) * scale) / scale;
/* 66 */     Objects.requireNonNull(font); float screenY = Math.round(((-transformed.y / transformed.w * 0.5F + 0.5F) * height - 9.0F / 2.0F) * scale) / scale;
/* 67 */     font.method_37296(class_2561.method_43470(text).method_30937(), screenX, screenY, -3351041, -13420737, new Matrix4f(), 
/* 68 */         (class_4597)class_310.method_1551().method_22940().method_23000(), 15728880);
/*    */   }
/*    */   
/*    */   public static void finishProjectedText() {
/* 72 */     if (projectionMatrixBackup == null) {
/* 73 */       if (Axiom.enableAssertions) {
/* 74 */         throw new RuntimeException("finishProjectedText() called without setupProjectedText()");
/*    */       }
/*    */       
/*    */       return;
/*    */     } 
/* 79 */     class_310.method_1551().method_22940().method_23000().method_22993();
/* 80 */     RenderHelper.popDisableFog();
/*    */     
/* 82 */     Matrix4fStack poseStack = RenderSystem.getModelViewStack();
/*    */     
/* 84 */     poseStack.popMatrix();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 89 */     RenderHelper.tryApplyModelViewMatrix();
/* 90 */     projectionMatrixBackup.restore();
/* 91 */     projectionMatrixBackup = null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\ProjectedText.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */