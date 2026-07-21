/*     */ package com.moulberry.axiom;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_1043;
/*     */ import net.minecraft.class_1044;
/*     */ import net.minecraft.class_1921;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_332;
/*     */ import net.minecraft.class_437;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import net.minecraft.class_5944;
/*     */ import net.minecraft.class_6367;
/*     */ import net.minecraft.class_8016;
/*     */ import net.minecraft.class_9801;
/*     */ import org.joml.Matrix4f;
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
/*     */ public class VersionUtilsClient
/*     */ {
/*     */   public static float getPartialTick() {
/*  45 */     return class_310.method_1551().method_61966().method_60637(true);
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
/*     */   public static void RenderPass_drawIndexed(Dummy renderPass, int baseVertex, int idk, int indexCount, int instanceCount) {
/*  58 */     legacyDrawIndexed(renderPass, baseVertex, idk, indexCount, instanceCount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void legacyDrawIndexed(Dummy renderPass, int baseVertex, int idk, int indexCount, int instanceCount) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AxiomGpuTexture GpuTextureView_texture(AxiomGpuTexture textureView) {
/*  73 */     return textureView;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AxiomGpuTexture RenderTarget_getDepthTextureView(class_276 renderTarget) {
/*  82 */     return new AxiomGpuTexture(renderTarget.method_30278());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AxiomGpuTexture RenderTarget_getColorTextureView(class_276 renderTarget) {
/*  91 */     return new AxiomGpuTexture(renderTarget.method_30277());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AxiomGpuTexture AbstractTexture_getTextureView(class_1044 abstractTexture) {
/* 102 */     return new AxiomGpuTexture(abstractTexture.method_4624());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void RenderSystem_getShaderTextureView(int binding, AxiomGpuTexture texture) {
/* 111 */     RenderSystem.setShaderTexture(binding, texture.glId());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AxiomGpuTexture RenderSystem_getShaderTextureView(int binding) {
/* 120 */     return new AxiomGpuTexture(RenderSystem.getShaderTexture(binding));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AxiomGpuTexture RenderTarget_getDepthTexture(class_276 renderTarget) {
/* 129 */     return new AxiomGpuTexture(renderTarget.method_30278());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AxiomGpuTexture RenderTarget_getColorTexture(class_276 renderTarget) {
/* 138 */     return new AxiomGpuTexture(renderTarget.method_30277());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static AxiomGpuTexture DynamicTexture_getTexture(class_1043 dynamicTexture) {
/* 147 */     return new AxiomGpuTexture(dynamicTexture.method_4624());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_1043 DynamicTexture_newFromNativeImage(Supplier<String> name, class_1011 nativeImage) {
/* 156 */     return helperCreateFromNativeImageDynamicTexture(name, nativeImage);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_1043 helperCreateFromNativeImageDynamicTexture(Supplier<String> name, class_1011 nativeImage) {
/* 164 */     return new class_1043(nativeImage);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_1043 DynamicTexture_newWithSize(String name, int width, int height, boolean clear) {
/* 173 */     return helperCreateNewWithSizeDynamicTexture(name, width, height, clear);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_1043 helperCreateNewWithSizeDynamicTexture(String name, int width, int height, boolean clear) {
/* 181 */     return new class_1043(width, height, clear);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_6367 TextureTarget_new(String name, int width, int height, boolean useDepth) {
/* 190 */     return helperCreateNewTextureTarget(name, width, height, useDepth);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_6367 helperCreateNewTextureTarget(String name, int width, int height, boolean useDepth) {
/* 198 */     return new class_6367(width, height, useDepth);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void RenderTarget_resize(class_276 renderTarget, int width, int height) {
/* 207 */     renderTarget.method_1234(width, height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int NativeImage_getPixel(class_1011 nativeImage, int x, int y) {
/* 216 */     return nativeImage.method_61940(x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void NativeImage_setPixel(class_1011 nativeImage, int x, int y, int argb) {
/* 225 */     nativeImage.method_61941(x, y, argb);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void GlStateManager_clear(int clearFlags) {
/* 234 */     GlStateManager._clear(clearFlags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int CompiledShaderProgram_getProgramId(class_5944 compiledShaderProgram) {
/* 243 */     return compiledShaderProgram.method_1270();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Function<class_2960, class_1921> pipelineToLegacyFunction(Dummy pipeline) {
/* 251 */     if (pipeline == Dummy.GUI_TEXTURED)
/* 252 */       return class_1921::method_62277; 
/* 253 */     if (Axiom.enableAssertions) {
/* 254 */       throw new RuntimeException("Missing conversion to legacy function for " + pipeline.toString());
/*     */     }
/* 256 */     return class_1921::method_62277;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void GuiGraphics_blitSprite(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, int width, int height, int colour) {
/* 267 */     genericBlitSprite(guiGraphics, pipeline, resourceLocation, x, y, width, height, colour);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void GuiGraphics_blitSprite(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, int width, int height) {
/* 277 */     genericBlitSprite(guiGraphics, pipeline, resourceLocation, x, y, width, height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void genericBlitSprite(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, int width, int height) {
/* 286 */     guiGraphics.method_52706(pipelineToLegacyFunction(pipeline), resourceLocation, x, y, width, height);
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
/*     */   public static void genericBlitSprite(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, int width, int height, int colour) {
/* 299 */     guiGraphics.method_52707(pipelineToLegacyFunction(pipeline), resourceLocation, x, y, width, height, colour);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void legacyBlitSprite(class_332 guiGraphics, class_2960 resourceLocation, int x, int y, int width, int height, int colour) {
/* 310 */     class_2960 newLocation = class_2960.method_60655(resourceLocation.method_12836(), "textures/gui/sprites/" + resourceLocation.method_12832() + ".png");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 315 */     genericInnerBlit(guiGraphics, newLocation, x, x + width, y, y + height, 0.0F, 1.0F, 0.0F, 1.0F, colour);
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
/*     */   public static void GuiGraphics_blit(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, float texX, float texY, int w, int h, int atlasW, int atlasH) {
/* 327 */     guiGraphics.method_25290(pipelineToLegacyFunction(pipeline), resourceLocation, x, y, texX, texY, w, h, atlasW, atlasH);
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
/*     */   public static void GuiGraphics_blit(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, float texX, float texY, int w, int h, int atlasW, int atlasH, int colour) {
/* 342 */     guiGraphics.method_25291(pipelineToLegacyFunction(pipeline), resourceLocation, x, y, texX, texY, w, h, atlasW, atlasH, colour);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void genericBlit(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, float texX, float texY, int w, int h, int atlasW, int atlasH, int colour) {
/* 353 */     genericBlit(guiGraphics, pipeline, resourceLocation, x, y, texX, texY, w, h, w, h, atlasW, atlasH, colour);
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
/*     */   public static void GuiGraphics_blit(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, float texX, float texY, int w, int h, int texW, int texH, int atlasW, int atlasH) {
/* 365 */     guiGraphics.method_25302(pipelineToLegacyFunction(pipeline), resourceLocation, x, y, texX, texY, w, h, texW, texH, atlasW, atlasH);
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
/*     */   public static void GuiGraphics_blit(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, float texX, float texY, int w, int h, int texW, int texH, int atlasW, int atlasH, int colour) {
/* 380 */     guiGraphics.method_25293(pipelineToLegacyFunction(pipeline), resourceLocation, x, y, texX, texY, w, h, texW, texH, atlasW, atlasH, colour);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void genericBlit(class_332 guiGraphics, Dummy pipeline, class_2960 resourceLocation, int x, int y, float texX, float texY, int w, int h, int texW, int texH, int atlasW, int atlasH, int colour) {
/* 391 */     genericInnerBlit(guiGraphics, resourceLocation, x, x + w, y, y + h, texX / atlasW, (texX + texW) / atlasW, texY / atlasH, (texY + texH) / atlasH, colour);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void genericInnerBlit(class_332 guiGraphics, class_2960 resourceLocation, int left, int right, int top, int bottom, float u0, float u1, float v0, float v1, int colour) {
/* 401 */     Matrix4f matrix = guiGraphics.method_51448().method_23760().method_23761();
/*     */ 
/*     */ 
/*     */     
/* 405 */     RenderSystem.enableBlend();
/* 406 */     RenderSystem.defaultBlendFunc();
/*     */ 
/*     */     
/* 409 */     AxiomRenderer.setTexture(0, resourceLocation);
/*     */     
/* 411 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 412 */     provider.clear();
/* 413 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27382, class_290.field_1575);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 420 */     bufferBuilder.method_22918(matrix, left, top, 0.0F).method_22913(u0, v0).method_39415(colour);
/* 421 */     bufferBuilder.method_22918(matrix, left, bottom, 0.0F).method_22913(u0, v1).method_39415(colour);
/* 422 */     bufferBuilder.method_22918(matrix, right, bottom, 0.0F).method_22913(u1, v1).method_39415(colour);
/* 423 */     bufferBuilder.method_22918(matrix, right, top, 0.0F).method_22913(u1, v0).method_39415(colour);
/*     */     
/* 425 */     AxiomRenderPipelines.POSITION_TEX_COLOR.render(bufferBuilder.method_60794());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void CompiledShaderProgram_bindSampler(class_5944 compiledShaderProgram, String name, AxiomGpuTexture textureId) {
/* 433 */     compiledShaderProgram.method_62899(name, textureId.glId());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void blit256(class_332 guiGraphics, class_2960 resourceLocation, int x, int y, int u, int v, int w, int h) {
/* 443 */     guiGraphics.method_25302(class_1921::method_62277, resourceLocation, x, y, u, v, w, h, w, h, 256, 256);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 BufferBuilder_addVertex(class_4588 bufferBuilder, class_4587.class_4665 pose, float x, float y, float z) {
/* 452 */     return bufferBuilder.method_56824(pose, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 BufferBuilder_addVertex(class_4588 bufferBuilder, Matrix4f matrix, float x, float y, float z) {
/* 461 */     return bufferBuilder.method_22918(matrix, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_4588 helperOldAddVertex(class_4588 bufferBuilder, Matrix4f pose, float x, float y, float z) {
/* 469 */     throw new AssertionError();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 BufferBuilder_addVertex(class_4588 bufferBuilder, float x, float y, float z) {
/* 480 */     return bufferBuilder.method_22912(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_4588 helperOldAddVertex(class_4588 bufferBuilder, float x, float y, float z) {
/* 488 */     throw new AssertionError();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 VertexConsumer_setUv(class_4588 bufferBuilder, float u, float v) {
/* 499 */     return bufferBuilder.method_22913(u, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 VertexConsumer_setUv1(class_4588 bufferBuilder, int u, int v) {
/* 508 */     return bufferBuilder.method_60796(u, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 VertexConsumer_setUv2(class_4588 bufferBuilder, int u, int v) {
/* 517 */     return bufferBuilder.method_22921(u, v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 VertexConsumer_setNormal(class_4588 bufferBuilder, float x, float y, float z) {
/* 526 */     return bufferBuilder.method_22914(x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 VertexConsumer_setNormal(class_4588 vertexConsumer, class_4587.class_4665 pose, float x, float y, float z) {
/* 535 */     return vertexConsumer.method_60831(pose, x, y, z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 VertexConsumer_setColor(class_4588 bufferBuilder, int color) {
/* 546 */     return bufferBuilder.method_39415(color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 VertexConsumer_setColor(class_4588 bufferBuilder, int r, int g, int b, int a) {
/* 555 */     return bufferBuilder.method_1336(r, g, b, a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_4588 VertexConsumer_setColor(class_4588 bufferBuilder, float r, float g, float b, float a) {
/* 564 */     return bufferBuilder.method_22915(r, g, b, a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_9801 BufferBuilder_build(class_287 bufferBuilder) {
/* 573 */     return bufferBuilder.method_60794();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_9801 helperOldBufferBuilderEndOrDiscard(class_287 bufferBuilder) {
/* 581 */     throw new AssertionError();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static class_9801 BufferBuilder_buildOrThrow(class_287 bufferBuilder) {
/* 591 */     return bufferBuilder.method_60800();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_9801 helperOldBufferBuilderEnd(class_287 bufferBuilder) {
/* 599 */     throw new AssertionError();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void MeshData_close(class_9801 meshData) {
/* 609 */     meshData.close();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void clearFocus(class_437 screen) {
/* 618 */     screen.method_48267();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void helperClearFocus(class_437 screen) {
/* 625 */     class_8016 componentPath = screen.method_48218();
/* 626 */     if (componentPath != null)
/* 627 */       componentPath.method_48195(false); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\VersionUtilsClient.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */