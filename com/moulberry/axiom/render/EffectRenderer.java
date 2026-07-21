/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipeline;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EffectRenderer
/*     */ {
/*     */   public static void render(EffectCallback effectCallback, long time, int effects) {
/*  24 */     if (!Effects.any(effects)) {
/*     */       return;
/*     */     }
/*  27 */     if ((effects & 0x8) != 0) {
/*  28 */       float factor = (float)Math.sin(((float)time / 5.0E8F)) * 0.5F + 0.5F;
/*  29 */       factor = (factor < 0.5D) ? (2.0F * (float)Math.pow(factor, 2.0D)) : (1.0F - (float)Math.pow((-2.0F * factor + 2.0F), 2.0D) / 2.0F);
/*     */       
/*  31 */       if (factor > 0.0F) {
/*  32 */         AxiomRenderer.setShaderColour(1.0F, 0.5F, 0.5F, 0.2F + factor * 0.2F);
/*  33 */         effectCallback.render(AxiomRenderPipelines.EFFECT_RENDERER_NORMAL_PIPELINE, null);
/*     */       } 
/*  35 */     } else if (Effects.blueOrRed(effects)) {
/*     */       float factor;
/*  37 */       if ((effects & 0x3) == 1) {
/*  38 */         factor = 1.0F;
/*  39 */       } else if ((effects & 0x3) == 2) {
/*  40 */         factor = 0.0F;
/*     */       } else {
/*  42 */         factor = (float)Math.sin(((float)time / 5.0E8F)) * 0.5F + 0.5F;
/*  43 */         factor = (factor < 0.5D) ? (2.0F * (float)Math.pow(factor, 2.0D)) : (1.0F - (float)Math.pow((-2.0F * factor + 2.0F), 2.0D) / 2.0F);
/*     */       } 
/*     */       
/*  46 */       if (factor < 1.0F) {
/*     */         
/*  48 */         AxiomRenderer.setShaderColour(1.0F, 0.5F, 0.5F, 0.3F - factor * 0.3F);
/*  49 */         effectCallback.render(AxiomRenderPipelines.EFFECT_RENDERER_RED_INVERSE_DEPTH, null);
/*     */       } 
/*     */       
/*  52 */       if (factor > 0.0F) {
/*  53 */         AxiomRenderer.setShaderColour(1.0F - factor * 0.3F, 1.0F - factor * 0.3F, 1.0F, factor * 0.5F);
/*     */ 
/*     */         
/*  56 */         effectCallback.render(AxiomRenderPipelines.EFFECT_RENDERER_BLUE_BACK, null);
/*     */ 
/*     */         
/*  59 */         effectCallback.render(AxiomRenderPipelines.EFFECT_RENDERER_NORMAL_PIPELINE, null);
/*     */       } 
/*     */     } 
/*     */     
/*  63 */     if ((effects & 0x4) != 0) {
/*  64 */       AxiomRenderer.setShaderColour(1.0F, 0.9F, 0.12F, 1.0F);
/*  65 */       effectCallback.render(AxiomRenderPipelines.EFFECT_RENDERER_OUTLINE, ShaderManager.getSelectionOutlineTarget(false));
/*     */     } 
/*     */     
/*  68 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public static void renderBoundingBox(class_4184 camera, long time, class_4587 matrices, class_243 one, class_243 two, int effects) {
/*  72 */     float minX = (float)Math.min(one.method_10216(), two.method_10216()) - 1.0E-4F;
/*  73 */     float minY = (float)Math.min(one.method_10214(), two.method_10214()) - 1.0E-4F;
/*  74 */     float minZ = (float)Math.min(one.method_10215(), two.method_10215()) - 1.0E-4F;
/*  75 */     float maxX = (float)Math.max(one.method_10216(), two.method_10216()) + 1.0E-4F;
/*  76 */     float maxY = (float)Math.max(one.method_10214(), two.method_10214()) + 1.0E-4F;
/*  77 */     float maxZ = (float)Math.max(one.method_10215(), two.method_10215()) + 1.0E-4F;
/*     */     
/*  79 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/*     */     
/*  81 */     matrices.method_22903();
/*  82 */     matrices.method_22904(minX - (camera.method_19326()).field_1352, minY - (camera.method_19326()).field_1351, minZ - (camera.method_19326()).field_1350);
/*  83 */     RenderHelper.tryApplyModelViewMatrix();
/*     */ 
/*     */     
/*  86 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*  87 */     Shapes.lineBox(matrices, (class_4588)bufferBuilder, 0.0F, 0.0F, 0.0F, maxX - minX, maxY - minY, maxZ - minZ, 1.0F, 1.0F, 1.0F, 0.5F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */     
/*  90 */     AxiomRenderPipelines.LINES_WITHOUT_WRITE_DEPTH.render(provider.build());
/*     */ 
/*     */     
/*  93 */     bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*  94 */     Shapes.lineBox(matrices, (class_4588)bufferBuilder, 0.0F, 0.0F, 0.0F, maxX - minX, maxY - minY, maxZ - minZ, 1.0F, 1.0F, 1.0F, 0.15F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */     
/*  97 */     AxiomRenderPipelines.LINES_IGNORE_DEPTH.render(provider.build());
/*     */     
/*  99 */     render((pipeline, target) -> { Shapes.shadedBox(provider, matrices.method_23760().method_23761(), maxX - minX, maxY - minY, maxZ - minZ, -1); pipeline.render(target, provider.build()); }time, effects & 0xFFFFFFFB);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 104 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface EffectCallback {
/*     */     void render(AxiomRenderPipeline param1AxiomRenderPipeline, @Nullable class_276 param1class_276);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\EffectRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */