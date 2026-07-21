/*    */ package com.moulberry.axiom.core_rendering;
/*    */ 
/*    */ import net.minecraft.class_276;
/*    */ import net.minecraft.class_310;
/*    */ import net.minecraft.class_9801;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AxiomRenderPipeline
/*    */ {
/*    */   String name;
/*    */   AxiomShader shader;
/*    */   boolean blend = true;
/* 18 */   AxiomBlending blendFunction = AxiomBlending.DEFAULT;
/*    */   boolean depthTest = true;
/*    */   boolean depthWrite = true;
/* 21 */   float lineWidth = 0.0F;
/*    */   boolean cull = true;
/* 23 */   float polygonOffset = 0.0F;
/*    */   boolean disableFog = false;
/* 25 */   float alphaCutout = 0.0F;
/* 26 */   int cullFace = 1029;
/* 27 */   int depthFunc = 515;
/*    */ 
/*    */   
/*    */   boolean useLightLayer = false;
/*    */ 
/*    */ 
/*    */   
/*    */   public AxiomRenderPipeline(String name, AxiomShader shader) {
/* 35 */     this.name = name;
/* 36 */     this.shader = shader;
/*    */   }
/*    */   
/*    */   public void render(class_9801 meshData) {
/* 40 */     render(class_310.method_1551().method_1522(), meshData);
/*    */   }
/*    */   
/*    */   public void render(AxiomDrawBuffer drawBuffer) {
/* 44 */     render(class_310.method_1551().method_1522(), drawBuffer);
/*    */   }
/*    */   
/*    */   public void render(class_276 target, class_9801 meshData) {
/* 48 */     if (target == null) {
/* 49 */       target = class_310.method_1551().method_1522();
/*    */     }
/* 51 */     AxiomRenderer.renderPipeline(this, target, meshData, true);
/*    */   }
/*    */   
/*    */   public void render(class_276 target, AxiomDrawBuffer drawBuffer) {
/* 55 */     if (target == null) {
/* 56 */       target = class_310.method_1551().method_1522();
/*    */     }
/* 58 */     AxiomRenderer.renderPipeline(this, target, drawBuffer);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\core_rendering\AxiomRenderPipeline.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */