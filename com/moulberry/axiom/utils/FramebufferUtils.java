/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.core_rendering.AxiomBlending;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipeline;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_6367;
/*     */ import org.joml.Matrix4f;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ public class FramebufferUtils
/*     */ {
/*  39 */   private static int dynamicReadFbo = -1;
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
/*     */   public static void bindDepth(class_276 renderTarget) {
/*  61 */     renderTarget.method_1235(false);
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
/*     */   public static int bindColour(class_276 renderTarget) {
/*  76 */     renderTarget.method_1235(false);
/*  77 */     return renderTarget.field_1476;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void unbind() {
/*  82 */     GlStateManager._glBindFramebuffer(36008, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getRawColorTextureId(class_276 renderTarget) {
/*  89 */     return renderTarget.method_30277();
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
/*     */   public static CompletableFuture<class_1011> downloadAsync(class_276 renderTarget) {
/* 130 */     class_1011 nativeImage = new class_1011(renderTarget.field_1482, renderTarget.field_1481, false);
/* 131 */     RenderSystem.bindTexture(renderTarget.method_30277());
/* 132 */     nativeImage.method_4327(0, false);
/* 133 */     return CompletableFuture.completedFuture(nativeImage);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copyDepth(class_276 from, class_276 to) {
/* 139 */     int oldReadFbo = GL11.glGetInteger(36010);
/* 140 */     int oldDrawFbo = GL11.glGetInteger(36006);
/*     */     
/* 142 */     to.method_29329(from);
/*     */     
/* 144 */     GlStateManager._glBindFramebuffer(36008, oldReadFbo);
/* 145 */     GlStateManager._glBindFramebuffer(36009, oldDrawFbo);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void clear(class_276 renderTarget, int colour) {
/* 150 */     int oldReadFbo = GL11.glGetInteger(36010);
/* 151 */     int oldDrawFbo = GL11.glGetInteger(36006);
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
/* 164 */     renderTarget.method_1236((colour >> 16 & 0xFF) / 255.0F, (colour >> 8 & 0xFF) / 255.0F, (colour & 0xFF) / 255.0F, (colour >> 24 & 0xFF) / 255.0F);
/* 165 */     renderTarget.method_1230();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 171 */     GlStateManager._glBindFramebuffer(36008, oldReadFbo);
/* 172 */     GlStateManager._glBindFramebuffer(36009, oldDrawFbo);
/*     */   }
/*     */   public static class_276 resizeOrCreateFramebuffer(class_276 renderTarget, int width, int height) {
/*     */     class_6367 class_6367;
/* 176 */     if (renderTarget == null) {
/* 177 */       class_6367 = VersionUtilsClient.helperCreateNewTextureTarget(null, width, height, true);
/*     */       
/* 179 */       class_6367.method_1236(0.0F, 0.0F, 0.0F, 0.0F);
/*     */     }
/* 181 */     else if (((class_276)class_6367).field_1482 != width || ((class_276)class_6367).field_1481 != height) {
/* 182 */       class_6367.method_1234(width, height);
/*     */     } 
/*     */     
/* 185 */     return (class_276)class_6367;
/*     */   }
/*     */   
/*     */   public static void blitToMainBlend(class_276 renderTarget, int width, int height) {
/* 189 */     blitToMainBlend(new AxiomGpuTexture(renderTarget.method_30277()), width, height);
/*     */   }
/*     */   
/*     */   public static void blitToMainBlend(class_276 renderTarget, int width, int height, AxiomBlending blending) {
/* 193 */     blitToMainBlend(new AxiomGpuTexture(renderTarget.method_30277()), width, height, blending);
/*     */   }
/*     */   
/*     */   public static void blitToMainBlend(AxiomGpuTexture textureId, int width, int height) {
/* 197 */     blitToMainBlend(textureId, width, height, AxiomBlending.DEFAULT);
/*     */   }
/*     */   
/*     */   public static void blitToMainBlend(AxiomGpuTexture textureId, int width, int height, AxiomBlending blending) {
/* 201 */     blitTo(textureId, null, width, height, 0.0F, 0.0F, 1.0F, 1.0F, blending);
/*     */   }
/*     */   public static void blitTo(AxiomGpuTexture from, class_276 to, int width, int height, float x1, float y1, float x2, float y2, AxiomBlending blending) {
/*     */     AxiomRenderPipeline pipeline;
/* 205 */     RenderHelper.pushModelViewMatrix((new Matrix4f()).translation(0.0F, 0.0F, -2000.0F));
/* 206 */     ProjectionMatrixBackup backup = ProjectionMatrixBackup.create();
/* 207 */     RenderHelper.setOrthoProjectionMatrix(width, height);
/*     */     
/* 209 */     RenderSystem.setShaderTexture(0, from.glId());
/*     */     
/* 211 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 212 */     class_287 builder = provider.begin(class_293.class_5596.field_27382, class_290.field_1585);
/* 213 */     builder.method_22912(width * x1, height * y2, 0.0F).method_22913(0.0F, 0.0F);
/* 214 */     builder.method_22912(width * x2, height * y2, 0.0F).method_22913(1.0F, 0.0F);
/* 215 */     builder.method_22912(width * x2, height * y1, 0.0F).method_22913(1.0F, 1.0F);
/* 216 */     builder.method_22912(width * x1, height * y1, 0.0F).method_22913(0.0F, 1.0F);
/*     */     
/* 218 */     if (blending == null) {
/* 219 */       pipeline = AxiomRenderPipelines.BLIT_NO_BLEND;
/*     */     } else {
/* 221 */       switch (blending) { case ONE_ONE_MINUS_SRC_ALPHA: 
/*     */         default:
/* 223 */           break; }  pipeline = AxiomRenderPipelines.BLIT;
/*     */     } 
/*     */     
/* 226 */     pipeline.render(to, provider.build());
/*     */     
/* 228 */     backup.restore();
/* 229 */     RenderHelper.popModelViewStack();
/*     */   }
/*     */   
/* 232 */   private static class_276 tempRenderTarget = null;
/*     */   
/*     */   public static void blitToScreenPartial(class_276 renderTarget, int width, int height, float x1, float y1, float x2, float y2) {
/* 235 */     GlStateManager._viewport(0, 0, width, height);
/*     */     
/* 237 */     int oldReadFbo = GL11.glGetInteger(36010);
/* 238 */     int oldDrawFbo = GL11.glGetInteger(36006);
/*     */     
/* 240 */     tempRenderTarget = resizeOrCreateFramebuffer(tempRenderTarget, width, height);
/* 241 */     clear(tempRenderTarget, 0);
/*     */     
/* 243 */     blitTo(new AxiomGpuTexture(renderTarget.method_30277()), tempRenderTarget, width, height, x1, y1, x2, y2, null);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 248 */     GlStateManager._glBindFramebuffer(36009, 0);
/* 249 */     tempRenderTarget.method_1237(width, height);
/*     */ 
/*     */     
/* 252 */     GlStateManager._glBindFramebuffer(36008, oldReadFbo);
/* 253 */     GlStateManager._glBindFramebuffer(36009, oldDrawFbo);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\FramebufferUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */