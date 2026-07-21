/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.mojang.blaze3d.systems.RenderSystem;
/*    */ import net.minecraft.class_10366;
/*    */ import org.joml.Matrix4f;
/*    */ import org.joml.Matrix4fc;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProjectionMatrixBackup
/*    */ {
/*    */   private Matrix4f projection;
/*    */   private class_10366 projectionType;
/*    */   
/*    */   public static ProjectionMatrixBackup create() {
/* 23 */     ProjectionMatrixBackup backup = new ProjectionMatrixBackup();
/*    */ 
/*    */ 
/*    */     
/* 27 */     backup.projection = new Matrix4f((Matrix4fc)RenderSystem.getProjectionMatrix());
/*    */ 
/*    */ 
/*    */     
/* 31 */     backup.projectionType = RenderSystem.getProjectionType();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     return backup;
/*    */   }
/*    */   
/*    */   public void restore() {
/* 40 */     RenderSystem.setProjectionMatrix(this.projection, this.projectionType);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\ProjectionMatrixBackup.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */