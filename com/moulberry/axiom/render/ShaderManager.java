/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.utils.AxiomVertexFormats;
/*     */ import com.moulberry.axiom.utils.FramebufferUtils;
/*     */ import java.util.Objects;
/*     */ import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
/*     */ import net.minecraft.class_10142;
/*     */ import net.minecraft.class_10149;
/*     */ import net.minecraft.class_10156;
/*     */ import net.minecraft.class_10366;
/*     */ import net.minecraft.class_1041;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_286;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_2960;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_3300;
/*     */ import net.minecraft.class_5944;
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
/*     */ public class ShaderManager
/*     */   implements SimpleSynchronousResourceReloadListener
/*     */ {
/*  39 */   public static final ShaderManager INSTANCE = new ShaderManager();
/*     */   
/*  41 */   private static Object blockShader = null;
/*  42 */   private static Object borderShader = null;
/*  43 */   private static Object brightenLightmapShader = null;
/*  44 */   private static Object selectionOutlineShader = null;
/*  45 */   private static Object collisionMeshShader = null;
/*  46 */   private static Object positionColorNoVertexColorShader = null;
/*  47 */   private static Object instancedBlockShader = null;
/*  48 */   private static Object instancedLineShader = null;
/*  49 */   private static Object blitScreenOldShader = null;
/*     */   
/*     */   private static boolean selectionOutlineCleared = false;
/*     */   
/*     */   private static boolean selectionOutlineRenderedTo = false;
/*     */   private static boolean selectionOutlineCopiedDepth = false;
/*     */   private static class_276 selectionOutlineTarget;
/*     */   
/*     */   public class_2960 getFabricId() {
/*  58 */     return class_2960.method_60654("axiom:shaders");
/*     */   }
/*     */   
/*     */   public static void preCopySelectionOutlineTarget() {
/*  62 */     if (!selectionOutlineCleared) {
/*  63 */       FramebufferUtils.clear(selectionOutlineTarget, 0);
/*  64 */       selectionOutlineCleared = true;
/*     */     } 
/*  66 */     if (!selectionOutlineCopiedDepth) {
/*  67 */       FramebufferUtils.copyDepth(class_310.method_1551().method_1522(), selectionOutlineTarget);
/*  68 */       selectionOutlineCopiedDepth = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class_276 getSelectionOutlineTarget(boolean copyDepth) {
/*  73 */     if (!selectionOutlineCleared) {
/*  74 */       selectionOutlineCleared = true;
/*  75 */       FramebufferUtils.clear(selectionOutlineTarget, 0);
/*     */     } 
/*  77 */     if (copyDepth && !selectionOutlineCopiedDepth) {
/*  78 */       FramebufferUtils.copyDepth(class_310.method_1551().method_1522(), selectionOutlineTarget);
/*  79 */       selectionOutlineCopiedDepth = true;
/*     */     } 
/*  81 */     selectionOutlineRenderedTo = true;
/*  82 */     return selectionOutlineTarget;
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
/*     */   public static void blitSelectionOutlineTarget() {
/* 118 */     if (selectionOutlineRenderedTo) {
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
/* 187 */       RenderSystem.enableBlend();
/* 188 */       RenderSystem.defaultBlendFunc();
/*     */       
/* 190 */       class_276 outTarget = class_310.method_1551().method_1522();
/* 191 */       outTarget.method_1235(true);
/*     */       
/* 193 */       RenderSystem.assertOnRenderThread();
/* 194 */       GlStateManager._colorMask(true, true, true, false);
/* 195 */       GlStateManager._disableDepthTest();
/* 196 */       GlStateManager._depthMask(false);
/*     */       
/* 198 */       class_5944 shader = enableSelectionOutlineShader();
/* 199 */       RenderSystem.backupProjectionMatrix();
/*     */       
/* 201 */       Matrix4f matrix4f = (new Matrix4f()).setOrtho(0.0F, outTarget.field_1482, outTarget.field_1481, 0.0F, 0.1F, 1000.0F);
/*     */       
/* 203 */       RenderSystem.setProjectionMatrix(matrix4f, class_10366.field_54954);
/* 204 */       shader.method_62899("InSampler", selectionOutlineTarget.method_30277());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 210 */       shader.method_35785("InSize").method_1255(selectionOutlineTarget.field_1482, selectionOutlineTarget.field_1481);
/* 211 */       shader.method_35785("OutSize").method_1255(outTarget.field_1482, outTarget.field_1481);
/*     */       
/* 213 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 214 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27382, class_290.field_1592);
/* 215 */       bufferBuilder.method_22912(0.0F, 0.0F, 500.0F);
/* 216 */       bufferBuilder.method_22912(0.0F, outTarget.field_1481, 500.0F);
/* 217 */       bufferBuilder.method_22912(outTarget.field_1482, outTarget.field_1481, 500.0F);
/* 218 */       bufferBuilder.method_22912(outTarget.field_1482, 0.0F, 500.0F);
/* 219 */       class_286.method_43433(Objects.<class_9801>requireNonNull(provider.build()));
/*     */       
/* 221 */       RenderSystem.restoreProjectionMatrix();
/*     */       
/* 223 */       GlStateManager._depthMask(true);
/* 224 */       RenderSystem.enableDepthTest();
/* 225 */       GlStateManager._colorMask(true, true, true, true);
/*     */ 
/*     */       
/* 228 */       selectionOutlineTarget.method_1230();
/*     */ 
/*     */ 
/*     */       
/* 232 */       outTarget.method_1235(true);
/*     */     } 
/*     */ 
/*     */     
/* 236 */     selectionOutlineCleared = false;
/* 237 */     selectionOutlineRenderedTo = false;
/* 238 */     selectionOutlineCopiedDepth = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void register() {
/* 244 */     blockShader = new class_10156(class_2960.method_60654("axiom:core/block"), AxiomVertexFormats.AXIOM_BLOCK, class_10149.field_53930);
/* 245 */     borderShader = new class_10156(class_2960.method_60654("axiom:core/border"), class_290.field_1576, class_10149.field_53930);
/* 246 */     brightenLightmapShader = new class_10156(class_2960.method_60654("axiom:core/brighten_lightmap"), class_290.field_29336, class_10149.field_53930);
/* 247 */     selectionOutlineShader = new class_10156(class_2960.method_60654("axiom:core/selection_outline"), class_290.field_1592, class_10149.field_53930);
/* 248 */     collisionMeshShader = new class_10156(class_2960.method_60654("axiom:core/collision_mesh"), class_290.field_1576, class_10149.field_53930);
/* 249 */     positionColorNoVertexColorShader = new class_10156(class_2960.method_60654("axiom:core/position_color_no_vertex_color"), class_290.field_1576, class_10149.field_53930);
/* 250 */     instancedBlockShader = new class_10156(class_2960.method_60654("axiom:core/instanced_block"), class_290.field_20888, class_10149.field_53930);
/* 251 */     instancedLineShader = new class_10156(class_2960.method_60654("axiom:core/instanced_lines"), class_290.field_29337, class_10149.field_53930);
/* 252 */     blitScreenOldShader = new class_10156(class_2960.method_60654("axiom:core/blit_screen_old"), class_290.field_1575, class_10149.field_53930);
/* 253 */     class_10142.method_62901().add((class_10156)borderShader);
/* 254 */     class_10142.method_62901().add((class_10156)brightenLightmapShader);
/* 255 */     class_10142.method_62901().add((class_10156)selectionOutlineShader);
/* 256 */     class_10142.method_62901().add((class_10156)collisionMeshShader);
/* 257 */     class_10142.method_62901().add((class_10156)positionColorNoVertexColorShader);
/* 258 */     class_10142.method_62901().add((class_10156)instancedBlockShader);
/* 259 */     class_10142.method_62901().add((class_10156)instancedLineShader);
/* 260 */     class_10142.method_62901().add((class_10156)blitScreenOldShader);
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
/*     */   public void method_14491(class_3300 resourceManager) {
/* 293 */     if (selectionOutlineTarget != null) {
/* 294 */       selectionOutlineTarget.method_1238();
/*     */     }
/*     */     
/* 297 */     class_1041 window = class_310.method_1551().method_22683();
/* 298 */     selectionOutlineTarget = (class_276)VersionUtilsClient.helperCreateNewTextureTarget(null, window.method_4489(), window.method_4506(), true);
/*     */   }
/*     */   
/*     */   public void onResolutionChanged(int width, int height) {
/* 302 */     if (selectionOutlineTarget != null) {
/* 303 */       selectionOutlineTarget.method_1234(width, height);
/*     */     }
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
/*     */   public static class_5944 enableLinesShader() {
/* 318 */     return RenderSystem.setShader(class_10142.field_53864);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enablePositionColorShader() {
/* 327 */     return RenderSystem.setShader(class_10142.field_53876);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enablePositionTexShader() {
/* 336 */     return RenderSystem.setShader(class_10142.field_53879);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enablePositionTexColorShader() {
/* 345 */     return RenderSystem.setShader(class_10142.field_53880);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableRendertypeSolidShader() {
/* 354 */     return RenderSystem.setShader(class_10142.field_53881);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableRendertypeCutoutShader() {
/* 363 */     return RenderSystem.setShader(class_10142.field_53883);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableRendertypeCutoutMippedShader() {
/* 372 */     return RenderSystem.setShader(class_10142.field_53882);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableRendertypeTranslucentShader() {
/* 381 */     return RenderSystem.setShader(class_10142.field_53884);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableRendertypeTripwireShader() {
/* 390 */     return RenderSystem.setShader(class_10142.field_53860);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableAxiomBlockShader() {
/* 399 */     return RenderSystem.setShader((class_10156)blockShader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableBorderShader() {
/* 408 */     return RenderSystem.setShader((class_10156)borderShader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableBrightenLightmapShader() {
/* 417 */     return RenderSystem.setShader((class_10156)brightenLightmapShader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableSelectionOutlineShader() {
/* 426 */     return RenderSystem.setShader((class_10156)selectionOutlineShader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableCollisionMeshShader() {
/* 435 */     return RenderSystem.setShader((class_10156)collisionMeshShader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enablePositionColorNoVertexColorShader() {
/* 444 */     return RenderSystem.setShader((class_10156)positionColorNoVertexColorShader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class_5944 enableBlitScreenOldShader() {
/* 453 */     return RenderSystem.setShader((class_10156)blitScreenOldShader);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\ShaderManager.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */