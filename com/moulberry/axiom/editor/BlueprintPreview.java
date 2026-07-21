/*     */ package com.moulberry.axiom.editor;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.mortennobel.imagescaling.ResampleFilters;
/*     */ import com.mortennobel.imagescaling.ResampleOp;
/*     */ import com.moulberry.axiom.GlobalCleaner;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.render.Shapes;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.FramebufferUtils;
/*     */ import com.moulberry.axiom.utils.ProjectionMatrixBackup;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import imgui.ImGui;
/*     */ import imgui.ImVec2;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import org.joml.FrustumIntersection;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Quaternionfc;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ import org.lwjgl.opengl.GL30;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlueprintPreview
/*     */ {
/*  44 */   private ChunkedBlockRegion blockRegion = null;
/*     */   
/*     */   private static final class CleanState implements Runnable, AutoCloseable {
/*  47 */     private class_276 textureTarget = null;
/*     */ 
/*     */     
/*     */     public void run() {
/*  51 */       EditorUI.deferredClose(this);
/*     */     }
/*     */ 
/*     */     
/*     */     public void close() {
/*  56 */       this.textureTarget.method_1238();
/*     */     }
/*     */   }
/*     */   
/*  60 */   private CleanState state = null;
/*  61 */   private float yaw = 135.0F;
/*  62 */   private float pitch = 30.0F;
/*  63 */   private float snappedYaw = 135.0F;
/*  64 */   private float snappedPitch = 30.0F;
/*     */   private boolean wasSnapped = false;
/*     */   
/*     */   public int render(int size, boolean grayBackground, boolean boundingBox) {
/*  68 */     if (this.blockRegion.count() >= 16777216) {
/*  69 */       return -1;
/*     */     }
/*  71 */     if (this.blockRegion.isEmpty()) {
/*  72 */       return -1;
/*     */     }
/*     */     
/*  75 */     if (this.state == null) {
/*  76 */       this.state = new CleanState();
/*  77 */       GlobalCleaner.INSTANCE.register(this, this.state);
/*     */     } 
/*     */     
/*  80 */     this.state.textureTarget = FramebufferUtils.resizeOrCreateFramebuffer(this.state.textureTarget, size, size);
/*  81 */     class_276 textureTarget = this.state.textureTarget;
/*     */     
/*  83 */     if (grayBackground) {
/*  84 */       FramebufferUtils.clear(textureTarget, 1280068684);
/*     */     } else {
/*  86 */       FramebufferUtils.clear(textureTarget, 0);
/*     */     } 
/*     */     
/*  89 */     int sizeX = this.blockRegion.max().method_10263() + 1 - this.blockRegion.min().method_10263();
/*  90 */     int sizeY = this.blockRegion.max().method_10264() + 1 - this.blockRegion.min().method_10264();
/*  91 */     int sizeZ = this.blockRegion.max().method_10260() + 1 - this.blockRegion.min().method_10260();
/*     */     
/*  93 */     float centerX = (this.blockRegion.min().method_10263() + this.blockRegion.max().method_10263() + 1) / 2.0F;
/*  94 */     float centerY = (this.blockRegion.min().method_10264() + this.blockRegion.max().method_10264() + 1) / 2.0F;
/*  95 */     float centerZ = (this.blockRegion.min().method_10260() + this.blockRegion.max().method_10260() + 1) / 2.0F;
/*     */     
/*  97 */     Quaternionf quaternionf = new Quaternionf();
/*  98 */     quaternionf.rotateAxis((float)Math.toRadians(this.snappedPitch), (Vector3fc)new Vector3f(1.0F, 0.0F, 0.0F));
/*  99 */     quaternionf.rotateAxis((float)Math.toRadians(this.snappedYaw), (Vector3fc)new Vector3f(0.0F, 1.0F, 0.0F));
/*     */     
/* 101 */     Matrix4f projectionMatrix = (new Matrix4f()).setPerspective((float)Math.toRadians(60.0D), 1.0F, 0.1F, 1000.0F);
/*     */     
/* 103 */     FrustumIntersection intersection = new FrustumIntersection();
/* 104 */     intersection.set((Matrix4fc)projectionMatrix);
/*     */     
/* 106 */     float tanHalfFov = (float)Math.tan(Math.toRadians(60.0D) * 0.5D);
/* 107 */     float distance = 0.0F;
/* 108 */     for (int t1 = 0; t1 < 8; t1++) {
/*     */       
/* 110 */       Vector3f vec = new Vector3f(this.blockRegion.min().method_10263() - centerX + (sizeX * (t1 & 0x1)), this.blockRegion.min().method_10264() - centerY + (sizeY * (t1 & 0x2)) / 2.0F, this.blockRegion.min().method_10260() - centerZ + (sizeZ * (t1 & 0x4)) / 4.0F);
/* 111 */       vec.rotate((Quaternionfc)quaternionf);
/*     */       
/* 113 */       for (int t2 = t1 + 1; t2 < 8; t2++) {
/*     */         
/* 115 */         Vector3f vec2 = new Vector3f(this.blockRegion.min().method_10263() - centerX + (sizeX * (t2 & 0x1)), this.blockRegion.min().method_10264() - centerY + (sizeY * (t2 & 0x2)) / 2.0F, this.blockRegion.min().method_10260() - centerZ + (sizeZ * (t2 & 0x4)) / 4.0F);
/* 116 */         vec2.rotate((Quaternionfc)quaternionf);
/*     */         
/* 118 */         distance = Math.max(distance, Math.abs(vec.x - vec2.x) / 2.0F * tanHalfFov + Math.abs(vec.z + vec2.z) / 2.0F);
/* 119 */         distance = Math.max(distance, Math.abs(vec.y - vec2.y) / 2.0F * tanHalfFov + Math.abs(vec.z + vec2.z) / 2.0F);
/*     */       } 
/*     */     } 
/*     */     
/* 123 */     distance *= -1.01F;
/*     */     
/* 125 */     float diagonalMultiplier = (float)Math.sin(1.5707963267948966D - Math.toRadians(60.0D) * 0.5D);
/*     */     
/* 127 */     float[] mins = { Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE };
/* 128 */     for (int x = 0; x <= 1; x++) {
/* 129 */       for (int y = 0; y <= 1; y++) {
/* 130 */         for (int z = 0; z <= 1; z++) {
/*     */           
/* 132 */           Vector3f vec = new Vector3f(this.blockRegion.min().method_10263() - centerX + (sizeX * x), this.blockRegion.min().method_10264() - centerY + (sizeY * y), this.blockRegion.min().method_10260() - centerZ + (sizeZ * z));
/* 133 */           vec.rotate((Quaternionfc)quaternionf);
/*     */           
/* 135 */           for (int i = 0; i < 4; i++) {
/* 136 */             float to = intersection.distanceToPlane(vec.x, vec.y, vec.z + distance, vec.x, vec.y, vec.z + distance, i) / diagonalMultiplier;
/* 137 */             if (to < mins[i]) mins[i] = to;
/*     */           
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 143 */     class_4587 modelViewStack = new class_4587();
/* 144 */     float translationX = (mins[1] - mins[0]) / 2.0F;
/* 145 */     float translationY = (mins[3] - mins[2]) / 2.0F;
/* 146 */     modelViewStack.method_46416(translationX, translationY, distance);
/* 147 */     modelViewStack.method_22907(quaternionf);
/*     */     
/* 149 */     RenderHelper.pushModelViewMatrix(modelViewStack.method_23760().method_23761());
/* 150 */     ProjectionMatrixBackup backup = ProjectionMatrixBackup.create();
/* 151 */     RenderHelper.setPerspectiveProjectionMatrix(projectionMatrix);
/*     */ 
/*     */     
/* 154 */     this.blockRegion.render(null, new class_243(-centerX, -centerY, -centerZ), null, modelViewStack, projectionMatrix, 1.0F, 0.0F, false, textureTarget);
/*     */ 
/*     */     
/* 157 */     if (boundingBox) {
/* 158 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 159 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 160 */       Shapes.lineBox(new class_4587(), (class_4588)bufferBuilder, this.blockRegion
/* 161 */           .min().method_10263() - centerX, this.blockRegion.min().method_10264() - centerY, this.blockRegion.min().method_10260() - centerZ, (this.blockRegion
/* 162 */           .max().method_10263() + 1) - centerX, (this.blockRegion.max().method_10264() + 1) - centerY, (this.blockRegion.max().method_10260() + 1) - centerZ, 1.0F, 1.0F, 1.0F, 0.5F, 0.0F, 0.0F, 0.0F);
/*     */       
/* 164 */       RenderSystem.lineWidth(4.0F);
/* 165 */       AxiomRenderPipelines.LINES_IGNORE_DEPTH_WITH_CUSTOM_WIDTH.render(textureTarget, bufferBuilder.method_60794());
/* 166 */       RenderSystem.lineWidth(2.0F);
/*     */     } 
/*     */     
/* 169 */     backup.restore();
/*     */     
/* 171 */     RenderHelper.popModelViewStack();
/*     */     
/* 173 */     int textureId = FramebufferUtils.getRawColorTextureId(this.state.textureTarget);
/* 174 */     GlStateManager._bindTexture(textureId);
/* 175 */     GL30.glTexParameteri(3553, 10241, 9729);
/* 176 */     GL30.glTexParameteri(3553, 10240, 9729);
/*     */     
/* 178 */     return textureId;
/*     */   }
/*     */   
/*     */   public CompletableFuture<class_1011> toNativeImage(int size, boolean crop) {
/* 182 */     CompletableFuture<class_1011> future = FramebufferUtils.downloadAsync(this.state.textureTarget).thenApply(nativeImage -> {
/*     */           int minX = size * 10;
/*     */           int maxX = 0;
/*     */           int minY = size * 10;
/*     */           int maxY = 0;
/*     */           if (crop) {
/*     */             for (int j = 0; j < size * 10; j++) {
/*     */               for (int y = 0; y < size * 10; y++) {
/*     */                 int argb = nativeImage.method_61940(j, y);
/*     */                 int alpha = argb >> 24 & 0xFF;
/*     */                 if (alpha > 20) {
/*     */                   if (j < minX) {
/*     */                     minX = j;
/*     */                   }
/*     */                   if (y < minY) {
/*     */                     minY = y;
/*     */                   }
/*     */                   if (j + 1 > maxX) {
/*     */                     maxX = j + 1;
/*     */                   }
/*     */                   if (y + 1 > maxY) {
/*     */                     maxY = y + 1;
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }
/*     */           if (minX > maxX) {
/*     */             minX = 0;
/*     */             maxX = size * 10;
/*     */           } 
/*     */           if (minY > maxY) {
/*     */             minY = 0;
/*     */             maxY = size * 10;
/*     */           } 
/*     */           int newWidth = maxX - minX;
/*     */           int newHeight = maxY - minY;
/*     */           if (newWidth < newHeight) {
/*     */             minX -= (newHeight - newWidth) / 2;
/*     */             if (minX < 0) {
/*     */               minX = 0;
/*     */             }
/*     */             newWidth = maxX - minX;
/*     */             maxX += newHeight - newWidth;
/*     */             if (maxX > size * 10) {
/*     */               maxX = size * 10;
/*     */             }
/*     */           } else if (newWidth > newHeight) {
/*     */             minY -= (newWidth - newHeight) / 2;
/*     */             if (minY < 0) {
/*     */               minY = 0;
/*     */             }
/*     */             newHeight = maxY - minY;
/*     */             maxY += newWidth - newHeight;
/*     */             if (maxY > size * 10) {
/*     */               maxY = size * 10;
/*     */             }
/*     */           } 
/*     */           BufferedImage bufferedImage = new BufferedImage(maxX - minX, maxY - minY, 2);
/*     */           for (int x = minX; x < maxX; x++) {
/*     */             for (int y = minY; y < maxY; y++)
/*     */               bufferedImage.setRGB(x - minX, y - minY, nativeImage.method_61940(x, y)); 
/*     */           } 
/*     */           ResampleOp resampleOp = new ResampleOp(size, size);
/*     */           resampleOp.setFilter(ResampleFilters.getLanczos3Filter());
/*     */           BufferedImage scaledImage = resampleOp.filter(bufferedImage, null);
/*     */           nativeImage.close();
/*     */           nativeImage = new class_1011(size, size, false);
/*     */           for (int i = 0; i < size; i++) {
/*     */             for (int y = 0; y < size; y++) {
/*     */               int argb = scaledImage.getRGB(i, y);
/*     */               int alpha = argb >> 24 & 0xFF;
/*     */               if (alpha <= 20) {
/*     */                 nativeImage.method_61941(i, y, 0);
/*     */               } else {
/*     */                 nativeImage.method_61941(i, y, argb);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           return nativeImage;
/*     */         });
/* 263 */     return future;
/*     */   }
/*     */   
/*     */   public void mouseMoved(float dx, float dy, boolean snap) {
/* 267 */     ImVec2 size = ImGui.getMainViewport().getSize();
/* 268 */     float speed = snap ? 360.0F : 180.0F;
/* 269 */     float min = Math.min(size.x, size.y);
/*     */     
/* 271 */     if (!snap && this.wasSnapped) {
/* 272 */       this.yaw = this.snappedYaw;
/* 273 */       this.pitch = this.snappedPitch;
/* 274 */       this.wasSnapped = false;
/*     */       return;
/*     */     } 
/* 277 */     this.wasSnapped = snap;
/*     */     
/* 279 */     this.yaw = (this.yaw + dx / min * speed) % 360.0F;
/* 280 */     this.pitch = class_3532.method_15363(this.pitch + dy / min * speed, -90.0F, 90.0F);
/* 281 */     if (this.yaw < -180.0F) this.yaw += 360.0F; 
/* 282 */     if (this.yaw >= 180.0F) this.yaw -= 360.0F;
/*     */     
/* 284 */     if (snap) {
/* 285 */       this.snappedYaw = snap(this.yaw);
/* 286 */       this.snappedPitch = snap(this.pitch);
/*     */     } else {
/* 288 */       this.snappedYaw = Math.round(this.yaw / 0.01F) * 0.01F;
/* 289 */       this.snappedPitch = Math.round(this.pitch / 0.01F) * 0.01F;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static float snap(float in) {
/* 294 */     in %= 360.0F;
/* 295 */     if (in < -180.0F) in += 360.0F; 
/* 296 */     if (in > 180.0F) in -= 360.0F;
/*     */     
/* 298 */     float[] snapTo = { -180.0F, -150.0F, -135.0F, -120.0F, -90.0F, -60.0F, -45.0F, -30.0F, 0.0F, 30.0F, 45.0F, 60.0F, 90.0F, 120.0F, 135.0F, 150.0F, 180.0F };
/*     */     
/* 300 */     int closestIndex = 0;
/* 301 */     float closestDistance = 360.0F;
/* 302 */     for (int i = 0; i < snapTo.length; i++) {
/* 303 */       float distance = Math.abs(in - snapTo[i]);
/* 304 */       if (distance < closestDistance) {
/* 305 */         closestDistance = distance;
/* 306 */         closestIndex = i;
/*     */       } 
/*     */     } 
/* 309 */     return snapTo[closestIndex];
/*     */   }
/*     */   
/*     */   public void mouseReleased() {
/* 313 */     this.yaw = this.snappedYaw;
/* 314 */     this.pitch = this.snappedPitch;
/* 315 */     this.wasSnapped = false;
/*     */   }
/*     */   
/*     */   public void clear() {
/* 319 */     this.blockRegion = null;
/*     */   }
/*     */   
/*     */   public float getYaw() {
/* 323 */     return this.snappedYaw;
/*     */   }
/*     */   
/*     */   public float getPitch() {
/* 327 */     return this.snappedPitch;
/*     */   }
/*     */   
/*     */   public void setYaw(float yaw, boolean snap) {
/* 331 */     if (snap) {
/* 332 */       this.yaw = this.snappedYaw = snap(yaw);
/*     */     } else {
/* 334 */       this.yaw = this.snappedYaw = Math.round(yaw / 0.01F) * 0.01F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setPitch(float pitch, boolean snap) {
/* 339 */     if (snap) {
/* 340 */       this.pitch = this.snappedPitch = snap(pitch);
/*     */     } else {
/* 342 */       this.pitch = this.snappedPitch = Math.round(pitch / 0.01F) * 0.01F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setBlockRegion(ChunkedBlockRegion blockRegion) {
/* 347 */     this.blockRegion = blockRegion;
/* 348 */     this.yaw = 135.0F;
/* 349 */     this.pitch = 30.0F;
/* 350 */     this.snappedYaw = 135.0F;
/* 351 */     this.snappedPitch = 30.0F;
/* 352 */     this.wasSnapped = false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\editor\BlueprintPreview.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */