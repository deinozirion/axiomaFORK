/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import net.fabricmc.loader.api.FabricLoader;
/*     */ import net.minecraft.class_10366;
/*     */ import net.minecraft.class_1041;
/*     */ import net.minecraft.class_308;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_5944;
/*     */ import net.minecraft.class_9958;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fStack;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RenderHelper
/*     */ {
/*     */   public static void tryApplyModelViewMatrix() {
/*  42 */     AxiomRenderer.dirtyDynamicUniforms();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void tryFlush(class_332 guiGraphics) {
/*  47 */     guiGraphics.method_51452();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setOrthoProjectionMatrix(float width, float height) {
/*  58 */     RenderSystem.setProjectionMatrix((new Matrix4f()).setOrtho(0.0F, width, height, 0.0F, 1000.0F, 3000.0F), class_10366.field_54954);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setPerspectiveProjectionMatrix(Matrix4f matrix4f) {
/*  71 */     RenderSystem.setProjectionMatrix(matrix4f, class_10366.field_54953);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setupShader(class_5944 shaderInstance, Matrix4f modelViewMatrix, Matrix4f projectionMatrix) {
/*  79 */     class_1041 window = class_310.method_1551().method_22683();
/*  80 */     setupShader(shaderInstance, modelViewMatrix, projectionMatrix, window.method_4489(), window.method_4506());
/*     */   }
/*     */   
/*     */   public static void setupShader(class_5944 shaderInstance, Matrix4f modelViewMatrix, Matrix4f projectionMatrix, float screenWidth, float screenHeight) {
/*  84 */     RenderSystem.assertOnRenderThread();
/*     */     
/*  86 */     for (int index = 0; index < 12; index++) {
/*  87 */       AxiomGpuTexture texture = new AxiomGpuTexture(RenderSystem.getShaderTexture(index));
/*  88 */       shaderInstance.method_62899("Sampler" + index, texture.glId());
/*     */     } 
/*  90 */     if (shaderInstance.field_29470 != null) {
/*  91 */       shaderInstance.field_29470.method_1250(modelViewMatrix);
/*     */     }
/*  93 */     if (shaderInstance.field_29471 != null) {
/*  94 */       shaderInstance.field_29471.method_1250(projectionMatrix);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     if (shaderInstance.field_29474 != null) {
/* 102 */       shaderInstance.field_29474.method_1253(RenderSystem.getShaderColor());
/*     */     }
/* 104 */     if (shaderInstance.field_42231 != null) {
/* 105 */       shaderInstance.field_42231.method_1251(RenderSystem.getShaderGlintAlpha());
/*     */     }
/*     */     
/* 108 */     class_9958 fogParameters = RenderSystem.getShaderFog();
/* 109 */     if (shaderInstance.field_29477 != null) {
/* 110 */       shaderInstance.field_29477.method_1251(fogParameters.comp_3009());
/*     */     }
/* 112 */     if (shaderInstance.field_29478 != null) {
/* 113 */       shaderInstance.field_29478.method_1251(fogParameters.comp_3010());
/*     */     }
/* 115 */     if (shaderInstance.field_29479 != null) {
/* 116 */       shaderInstance.field_29479.method_1254(fogParameters.comp_3012(), fogParameters.comp_3013(), fogParameters.comp_3014(), fogParameters.comp_3015());
/*     */     }
/* 118 */     if (shaderInstance.field_36373 != null) {
/* 119 */       shaderInstance.field_36373.method_35649(fogParameters.comp_3011().method_40036());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 135 */     if (shaderInstance.field_29472 != null) {
/* 136 */       shaderInstance.field_29472.method_1250(RenderSystem.getTextureMatrix());
/*     */     }
/* 138 */     if (shaderInstance.field_29481 != null) {
/* 139 */       shaderInstance.field_29481.method_1251(RenderSystem.getShaderGameTime());
/*     */     }
/* 141 */     if (shaderInstance.field_29473 != null) {
/* 142 */       shaderInstance.field_29473.method_1255(screenWidth, screenHeight);
/*     */     }
/* 144 */     if (shaderInstance.field_29480 != null) {
/* 145 */       shaderInstance.field_29480.method_1251(RenderSystem.getShaderLineWidth());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     RenderSystem.setupShaderLights(shaderInstance);
/* 158 */     shaderInstance.method_34586();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void finishShader(class_5944 shaderInstance) {
/* 163 */     shaderInstance.method_34585();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 187 */   private static class_9958 previousFogParameters = null;
/*     */   public static void pushDisableFog() {
/* 189 */     if (previousFogParameters != null && FabricLoader.getInstance().isDevelopmentEnvironment()) {
/* 190 */       throw new IllegalStateException("Fog disable was pushed twice");
/*     */     }
/* 192 */     previousFogParameters = RenderSystem.getShaderFog();
/* 193 */     RenderSystem.setShaderFog(class_9958.field_53065);
/*     */   }
/*     */   public static void popDisableFog() {
/* 196 */     if (previousFogParameters == null) {
/* 197 */       if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
/* 198 */         throw new IllegalStateException("Fog disable was popped without being pushed");
/*     */       }
/*     */       return;
/*     */     } 
/* 202 */     RenderSystem.setShaderFog(previousFogParameters);
/* 203 */     previousFogParameters = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pushModelViewMatrix(Matrix4f matrix4f) {
/* 217 */     Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
/*     */     
/* 219 */     modelViewStack.pushMatrix();
/* 220 */     modelViewStack.set((Matrix4fc)matrix4f);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 226 */     tryApplyModelViewMatrix();
/*     */   }
/*     */   
/*     */   public static void pushModelViewStackWithIdentity() {
/* 230 */     Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
/*     */     
/* 232 */     modelViewStack.pushMatrix();
/* 233 */     modelViewStack.identity();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 238 */     tryApplyModelViewMatrix();
/*     */   }
/*     */   
/*     */   public static void popModelViewStack() {
/* 242 */     Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
/*     */     
/* 244 */     modelViewStack.popMatrix();
/*     */ 
/*     */ 
/*     */     
/* 248 */     tryApplyModelViewMatrix();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setupFlatLighting() {
/* 255 */     RenderSystem.setShaderLights(new Vector3f(0.0F, 0.0F, 1.0F), new Vector3f(0.0F, 0.0F, 1.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setup3DLighting() {
/* 263 */     class_308.method_24211();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\RenderHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */