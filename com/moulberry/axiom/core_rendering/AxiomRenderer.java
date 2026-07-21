/*     */ package com.moulberry.axiom.core_rendering;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.render.ShaderManager;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.class_1041;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_291;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_5944;
/*     */ import net.minecraft.class_9801;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AxiomRenderer
/*     */ {
/*  26 */   private static final Map<class_293, class_291> availableImmediateBuffers = new HashMap<>();
/*  27 */   private static final Map<class_9801, class_291> rememberedVertexBuffers = new HashMap<>();
/*     */   
/*     */   public static void setTexture(int binding, class_2960 resourceLocation) {
/*  30 */     RenderSystem.setShaderTexture(binding, resourceLocation);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void dirtyDynamicUniforms() {}
/*     */   
/*     */   public static void setShaderColour(float r, float g, float b, float a) {
/*  37 */     RenderSystem.setShaderColor(r, g, b, a);
/*     */   }
/*     */   
/*     */   public static void enableScissor(int x, int y, int width, int height) {
/*  41 */     RenderSystem.enableScissor(x, y, width, height);
/*     */   }
/*     */   
/*     */   public static void disableScissor() {
/*  45 */     RenderSystem.disableScissor();
/*     */   }
/*     */   
/*     */   public static void forgetRememberedVertexBuffers() {
/*  49 */     for (Map.Entry<class_9801, class_291> entry : rememberedVertexBuffers.entrySet()) {
/*  50 */       class_293 format = ((class_9801)entry.getKey()).method_60822().comp_749();
/*  51 */       if (!availableImmediateBuffers.containsKey(format)) {
/*  52 */         availableImmediateBuffers.put(format, entry.getValue()); continue;
/*     */       } 
/*  54 */       ((class_291)entry.getValue()).close();
/*     */     } 
/*     */     
/*  57 */     rememberedVertexBuffers.clear();
/*     */   }
/*     */   public static void renderPipeline(AxiomRenderPipeline pipeline, class_276 target, class_9801 meshData, boolean closeMeshData) {
/*     */     class_291 vertexBuffer;
/*  61 */     if (meshData == null) {
/*     */       return;
/*     */     }
/*  64 */     boolean rememberMeshData = !closeMeshData;
/*  65 */     class_293 format = meshData.method_60822().comp_749();
/*     */     
/*  67 */     int lastFbo = GL11.glGetInteger(36006);
/*  68 */     class_5944 shader = setupPipeline(pipeline);
/*  69 */     if (target != null && target != class_310.method_1551().method_1522()) {
/*  70 */       target.method_1235(true);
/*     */     }
/*     */     
/*  73 */     boolean usingImmediate = false;
/*  74 */     boolean usingRemembered = false;
/*     */ 
/*     */     
/*  77 */     if (rememberedVertexBuffers.containsKey(meshData)) {
/*  78 */       vertexBuffer = rememberedVertexBuffers.remove(meshData);
/*  79 */       usingRemembered = true;
/*  80 */     } else if (!rememberMeshData) {
/*  81 */       vertexBuffer = format.method_43446();
/*  82 */       usingImmediate = true;
/*  83 */     } else if (availableImmediateBuffers.containsKey(format)) {
/*  84 */       vertexBuffer = availableImmediateBuffers.remove(format);
/*     */     } else {
/*  86 */       vertexBuffer = new class_291(AxiomBufferUsage.STREAM_WRITE.bufferUsage());
/*     */     } 
/*     */     
/*  89 */     vertexBuffer.method_1353();
/*  90 */     if (!usingRemembered) {
/*  91 */       vertexBuffer.method_1352(meshData);
/*     */     }
/*  93 */     vertexBuffer.method_35665();
/*  94 */     class_291.method_1354();
/*     */     
/*  96 */     finish(pipeline, shader);
/*     */     
/*  98 */     if (!usingImmediate) {
/*  99 */       if (rememberMeshData) {
/* 100 */         rememberedVertexBuffers.put(meshData, vertexBuffer);
/* 101 */       } else if (!availableImmediateBuffers.containsKey(format)) {
/* 102 */         availableImmediateBuffers.put(format, vertexBuffer);
/*     */       } else {
/* 104 */         vertexBuffer.close();
/*     */       } 
/*     */     }
/*     */     
/* 108 */     GlStateManager._glBindFramebuffer(36160, lastFbo);
/*     */   }
/*     */   
/*     */   public static void renderPipeline(AxiomRenderPipeline pipeline, class_276 target, AxiomDrawBuffer axiomDrawBuffer) {
/* 112 */     if (axiomDrawBuffer.vertexBuffer == null) {
/*     */       return;
/*     */     }
/*     */     
/* 116 */     int lastFbo = GL11.glGetInteger(36006);
/* 117 */     class_5944 shader = setupPipeline(pipeline);
/* 118 */     if (target != null && target != class_310.method_1551().method_1522()) {
/* 119 */       target.method_1235(true);
/*     */     }
/*     */     
/* 122 */     axiomDrawBuffer.draw();
/*     */     
/* 124 */     finish(pipeline, shader);
/*     */     
/* 126 */     GlStateManager._glBindFramebuffer(36160, lastFbo);
/*     */   }
/*     */   
/*     */   public static void renderPipeline(AxiomRenderPipeline pipeline, class_276 target, List<AxiomDraw> axiomDraws) {
/* 130 */     if (axiomDraws.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 134 */     int lastFbo = GL11.glGetInteger(36006);
/* 135 */     class_5944 shader = setupPipeline(pipeline);
/* 136 */     if (target != null && target != class_310.method_1551().method_1522()) {
/* 137 */       target.method_1235(true);
/*     */     }
/*     */     
/* 140 */     for (AxiomDraw axiomDraw : axiomDraws) {
/* 141 */       if (axiomDraw.modelViewMatrix() != null && shader.field_29470 != null) {
/* 142 */         shader.field_29470.method_1250(axiomDraw.modelViewMatrix());
/* 143 */         shader.field_29470.method_1300();
/*     */       } 
/*     */       
/* 146 */       if (axiomDraw.modelOffset() != null && shader.field_53139 != null) {
/* 147 */         shader.field_53139.method_34413(axiomDraw.modelOffset());
/* 148 */         shader.field_53139.method_1300();
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 156 */       axiomDraw.drawBuffer().draw();
/*     */     } 
/*     */     
/* 159 */     finish(pipeline, shader);
/*     */ 
/*     */     
/* 162 */     if (shader.field_53139 != null) shader.field_53139.method_1249(0.0F, 0.0F, 0.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 167 */     GlStateManager._glBindFramebuffer(36160, lastFbo);
/*     */   }
/*     */   private static class_5944 setupPipeline(AxiomRenderPipeline pipeline) {
/*     */     class_5944 shader;
/* 171 */     pipeline.shader.setupRenderState();
/*     */     
/* 173 */     switch (pipeline.shader) { default: throw new IncompatibleClassChangeError();
/*     */       case DEFAULT:
/* 175 */         shader = ShaderManager.enableBlitScreenOldShader();
/* 176 */         GlStateManager._colorMask(true, true, true, false);
/*     */       case ONE_ZERO: 
/*     */       case ONE_ONE_MINUS_SRC_ALPHA: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null: 
/*     */       case null:
/*     */       
/*     */       case null:
/* 192 */         break; }  class_5944 shaderProgram = ShaderManager.enableBrightenLightmapShader();
/*     */ 
/*     */     
/* 195 */     if (pipeline.polygonOffset != 0.0F) {
/* 196 */       RenderSystem.enablePolygonOffset();
/* 197 */       RenderSystem.polygonOffset(pipeline.polygonOffset, pipeline.polygonOffset);
/*     */     } 
/* 199 */     if (pipeline.blend) {
/* 200 */       RenderSystem.enableBlend();
/* 201 */       switch (pipeline.blendFunction) { case DEFAULT:
/* 202 */           RenderSystem.defaultBlendFunc(); break;
/* 203 */         case ONE_ZERO: RenderSystem.blendFuncSeparate(1, 0, 1, 0); break;
/* 204 */         case ONE_ONE_MINUS_SRC_ALPHA: RenderSystem.blendFuncSeparate(1, 771, 1, 771); break; }
/*     */     
/*     */     } else {
/* 207 */       RenderSystem.disableBlend();
/*     */     } 
/* 209 */     if (pipeline.depthTest) {
/* 210 */       RenderSystem.enableDepthTest();
/* 211 */       RenderSystem.depthFunc(pipeline.depthFunc);
/*     */     } else {
/* 213 */       RenderSystem.disableDepthTest();
/*     */     } 
/* 215 */     RenderSystem.depthMask(pipeline.depthWrite);
/* 216 */     if (pipeline.cull) {
/* 217 */       RenderSystem.enableCull();
/*     */     } else {
/* 219 */       RenderSystem.disableCull();
/*     */     } 
/* 221 */     if (pipeline.lineWidth != 0.0D) {
/* 222 */       RenderSystem.lineWidth(pipeline.lineWidth);
/*     */     }
/* 224 */     if (pipeline.disableFog) {
/* 225 */       RenderHelper.pushDisableFog();
/*     */     }
/* 227 */     if (pipeline.useLightLayer) {
/* 228 */       (class_310.method_1551()).field_1773.method_22974().method_3316();
/*     */     }
/* 230 */     GL11.glCullFace(pipeline.cullFace);
/*     */     
/* 232 */     class_1041 window = class_310.method_1551().method_22683();
/* 233 */     RenderHelper.setupShader(shaderProgram, RenderSystem.getModelViewMatrix(), RenderSystem.getProjectionMatrix(), window.method_4489(), window.method_4506());
/*     */     
/* 235 */     return shaderProgram;
/*     */   }
/*     */   
/*     */   private static void finish(AxiomRenderPipeline pipeline, class_5944 shader) {
/* 239 */     RenderHelper.finishShader(shader);
/*     */     
/* 241 */     pipeline.shader.clearRenderState();
/*     */     
/* 243 */     if (pipeline.disableFog) {
/* 244 */       RenderHelper.popDisableFog();
/*     */     }
/* 246 */     if (pipeline.useLightLayer) {
/* 247 */       (class_310.method_1551()).field_1773.method_22974().method_3315();
/*     */     }
/* 249 */     if (pipeline.polygonOffset != 0.0D) {
/* 250 */       RenderSystem.disablePolygonOffset();
/*     */     }
/* 252 */     if (!pipeline.blend) {
/* 253 */       RenderSystem.enableBlend();
/*     */     }
/* 255 */     if (!pipeline.depthTest) {
/* 256 */       RenderSystem.enableDepthTest();
/*     */     }
/* 258 */     if (!pipeline.cull) {
/* 259 */       RenderSystem.enableCull();
/*     */     }
/* 261 */     RenderSystem.defaultBlendFunc();
/* 262 */     RenderSystem.depthMask(true);
/* 263 */     RenderSystem.depthFunc(515);
/* 264 */     RenderSystem.colorMask(true, true, true, true);
/* 265 */     GL11.glCullFace(1029);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\core_rendering\AxiomRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */