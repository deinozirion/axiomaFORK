/*     */ package com.moulberry.axiom.render.annotations;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.Axiom;
/*     */ import com.moulberry.axiom.MissingTextureImage;
/*     */ import com.moulberry.axiom.VersionUtilsClient;
/*     */ import com.moulberry.axiom.annotations.AnnotationHistoryElement;
/*     */ import com.moulberry.axiom.annotations.AnnotationUpdateAction;
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.annotations.data.ImageAnnotationData;
/*     */ import com.moulberry.axiom.core_rendering.AxiomGpuTexture;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderer;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.utils.Authorization;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.URL;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import javax.imageio.ImageIO;
/*     */ import net.minecraft.class_1011;
/*     */ import net.minecraft.class_1043;
/*     */ import net.minecraft.class_156;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2374;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_4076;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Quaternionfc;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class ImageAnnotation implements Annotation {
/*     */   private final ImageAnnotationData data;
/*     */   private final Gizmo gizmo;
/*  46 */   private final Quaternionf additionalRotation = new Quaternionf();
/*     */   
/*  48 */   private class_1043 dynamicTexture = null;
/*     */   private CompletableFuture<BufferedImage> future;
/*     */   private boolean error = false;
/*     */   
/*     */   public ImageAnnotation(ImageAnnotationData data) {
/*  53 */     this.data = data;
/*  54 */     this.gizmo = new Gizmo(new class_243(data.position()));
/*  55 */     this.gizmo.translationSnapping = 16;
/*  56 */     this.gizmo.enableRotation = true;
/*  57 */     this.gizmo.rotationSnapRadians = 0.017453292F;
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotationData getData() {
/*  62 */     return (AnnotationData)this.data;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_4076 getMinSectionY() {
/*  67 */     return class_4076.method_18680((class_2374)new class_243(this.data.position()));
/*     */   }
/*     */ 
/*     */   
/*     */   public class_4076 getMaxSection() {
/*  72 */     return class_4076.method_18680((class_2374)new class_243(this.data.position()));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Gizmo getGizmo() {
/*  77 */     return this.gizmo;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(UUID uuid, class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection, class_276 renderTarget) {
/*  82 */     if (this.error) {
/*  83 */       renderImage(uuid, camera, matrices, this.data.width(), this.data.width(), MissingTextureImage.getTextureId(), renderTarget);
/*     */       
/*     */       return;
/*     */     } 
/*  87 */     if (this.dynamicTexture == null) {
/*  88 */       createTexture();
/*  89 */       renderImage(uuid, camera, matrices, this.data.width(), this.data.width(), MissingTextureImage.getTextureId(), renderTarget);
/*     */       
/*     */       return;
/*     */     } 
/*  93 */     if (this.dynamicTexture.method_4525() == null) {
/*     */       return;
/*     */     }
/*     */     
/*  97 */     float height = this.data.width() * this.dynamicTexture.method_4525().method_4323() / this.dynamicTexture.method_4525().method_4307();
/*  98 */     renderImage(uuid, camera, matrices, this.data.width(), height, new AxiomGpuTexture(this.dynamicTexture.method_4624()), renderTarget);
/*     */   }
/*     */   
/*     */   private void createTexture() {
/* 102 */     if (this.future != null) {
/* 103 */       if (this.future.isDone()) {
/* 104 */         tryUploadtexture();
/*     */       }
/*     */     } else {
/* 107 */       this.future = downloadTexture(this.data.imageUrl());
/*     */     } 
/*     */   }
/*     */   
/*     */   private void tryUploadtexture() {
/*     */     BufferedImage image;
/*     */     try {
/* 114 */       image = this.future.join();
/* 115 */     } catch (Exception e) {
/* 116 */       Axiom.LOGGER.error("Failed to download annotation image", e);
/* 117 */       this.error = true;
/*     */       
/*     */       return;
/*     */     } 
/* 121 */     if (image == null) {
/* 122 */       this.error = true;
/*     */       
/*     */       return;
/*     */     } 
/* 126 */     int width = image.getWidth();
/* 127 */     int height = image.getHeight();
/* 128 */     class_1011 nativeImage = new class_1011(width, height, true);
/*     */     
/* 130 */     for (int y = 0; y < height; y++) {
/* 131 */       for (int x = 0; x < width; x++) {
/* 132 */         int argb = image.getRGB(x, y);
/* 133 */         nativeImage.method_61941(x, y, argb);
/*     */       } 
/*     */     } 
/*     */     
/* 137 */     this.dynamicTexture = VersionUtilsClient.helperCreateFromNativeImageDynamicTexture(null, nativeImage);
/*     */   }
/*     */   
/*     */   private static CompletableFuture<BufferedImage> downloadTexture(String imageUrl) {
/* 141 */     CompletableFuture<BufferedImage> future = new CompletableFuture<>();
/* 142 */     class_156.method_18349().execute(() -> {
/*     */           HttpURLConnection connection = null;
/*     */           
/*     */           Axiom.LOGGER.info("Downloading image annotation from: {}", imageUrl);
/*     */           
/*     */           try {
/*     */             connection = (HttpURLConnection)(new URL(imageUrl)).openConnection();
/*     */             
/*     */             connection.setRequestProperty("User-Agent", Authorization.getUserAgent());
/*     */             
/*     */             connection.setDoInput(true);
/*     */             connection.setDoOutput(false);
/*     */             connection.setConnectTimeout(30000);
/*     */             connection.setReadTimeout(30000);
/*     */             if (connection.getResponseCode() / 100 != 2) {
/*     */               future.completeExceptionally(new RuntimeException("Unable to download image: " + connection.getResponseCode()));
/*     */               return;
/*     */             } 
/*     */             future.complete(ImageIO.read(connection.getInputStream()));
/*     */             connection = null;
/* 162 */           } catch (Throwable t) {
/*     */             future.completeExceptionally(t);
/*     */           } finally {
/*     */             if (connection != null) {
/*     */               connection.disconnect();
/*     */             }
/*     */           } 
/*     */         });
/* 170 */     return future;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderImage(UUID uuid, class_4184 camera, class_4587 matrices, float width, float height, AxiomGpuTexture texture, class_276 renderTarget) {
/*     */     float directionXRot, directionYRot;
/* 177 */     switch (this.data.direction()) {
/*     */       case field_11036:
/* 179 */         directionXRot = -90.0F;
/* 180 */         directionYRot = this.data.fallbackYaw() - 180.0F;
/*     */         break;
/*     */       case field_11033:
/* 183 */         directionXRot = 90.0F;
/* 184 */         directionYRot = this.data.fallbackYaw() - 180.0F;
/*     */         break;
/*     */       default:
/* 187 */         directionXRot = 0.0F;
/* 188 */         directionYRot = this.data.direction().method_10144();
/*     */         break;
/*     */     } 
/*     */     
/* 192 */     Quaternionf quaternionf = new Quaternionf();
/* 193 */     switch (this.data.billboardMode()) { case 0:
/* 194 */         quaternionf.rotationYXZ(-0.017453292F * directionYRot, 0.017453292F * directionXRot, 0.0F); break;
/* 195 */       case 1: quaternionf.rotationYXZ(-0.017453292F * directionYRot, 0.017453292F * -camera.method_19329(), 0.0F); break;
/* 196 */       case 2: quaternionf.rotationYXZ(-0.017453292F * (camera.method_19330() - 180.0F), 0.017453292F * directionXRot, 0.0F); break;
/* 197 */       default: quaternionf.rotationYXZ(-0.017453292F * (camera.method_19330() - 180.0F), 0.017453292F * -camera.method_19329(), 0.0F);
/*     */         break; }
/*     */     
/* 200 */     Gizmo.GizmoRotation gizmoRotation = this.gizmo.popRotation();
/* 201 */     if (gizmoRotation != null && gizmoRotation.radians() != 0.0F) {
/* 202 */       Quaternionf inverse = (new Quaternionf((Quaternionfc)quaternionf)).invert();
/* 203 */       quaternionf.premul((Quaternionfc)this.additionalRotation);
/* 204 */       quaternionf.premul((Quaternionfc)gizmoRotation.toQuaternion());
/*     */       
/* 206 */       Quaternionf previousRotation = new Quaternionf((Quaternionfc)this.additionalRotation);
/* 207 */       quaternionf.mul((Quaternionfc)inverse, this.additionalRotation);
/*     */       
/* 209 */       if (!Objects.equals(previousRotation, this.additionalRotation)) {
/* 210 */         Annotations.push(new AnnotationHistoryElement((AnnotationUpdateAction)new AnnotationUpdateAction.RotateAnnotation(uuid, previousRotation), (AnnotationUpdateAction)new AnnotationUpdateAction.RotateAnnotation(uuid, new Quaternionf((Quaternionfc)this.additionalRotation))));
/*     */       
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 216 */       quaternionf.premul((Quaternionfc)this.additionalRotation);
/*     */       
/* 218 */       Gizmo.GizmoRotation peeked = this.gizmo.peekGizmoRotation();
/* 219 */       if (peeked != null) {
/* 220 */         quaternionf.premul((Quaternionfc)peeked.toQuaternion());
/*     */       }
/*     */     } 
/*     */     
/* 224 */     if (!this.gizmo.isGrabbed()) {
/* 225 */       this.gizmo.moveToVecInstantly(new class_243(this.data.position()));
/* 226 */       this.additionalRotation.set((Quaternionfc)this.data.rotation());
/*     */     } 
/*     */ 
/*     */     
/* 230 */     float halfWidth = width / 2.0F;
/* 231 */     float halfHeight = height / 2.0F;
/*     */     
/* 233 */     Vector3f a = quaternionf.transform(new Vector3f(-halfWidth, halfHeight, 0.0F));
/* 234 */     Vector3f b = quaternionf.transform(new Vector3f(halfWidth, halfHeight, 0.0F));
/* 235 */     Vector3f c = quaternionf.transform(new Vector3f(halfWidth, -halfHeight, 0.0F));
/* 236 */     Vector3f d = quaternionf.transform(new Vector3f(-halfWidth, -halfHeight, 0.0F));
/*     */     
/* 238 */     matrices.method_22903();
/* 239 */     class_243 position = this.gizmo.getInterpPosition();
/* 240 */     matrices.method_22904(position.field_1352 - (camera.method_19326()).field_1352, position.field_1351 - (camera.method_19326()).field_1351, position.field_1350 - (camera.method_19326()).field_1350);
/*     */     
/* 242 */     Matrix4f pose = matrices.method_23760().method_23761();
/*     */     
/* 244 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 245 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27382, class_290.field_1585);
/* 246 */     bufferBuilder.method_22918(pose, a.x, a.y, a.z).method_22913(0.0F, 0.0F);
/* 247 */     bufferBuilder.method_22918(pose, b.x, b.y, b.z).method_22913(1.0F, 0.0F);
/* 248 */     bufferBuilder.method_22918(pose, c.x, c.y, c.z).method_22913(1.0F, 1.0F);
/* 249 */     bufferBuilder.method_22918(pose, d.x, d.y, d.z).method_22913(0.0F, 1.0F);
/*     */     
/* 251 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, this.data.opacity());
/* 252 */     RenderSystem.setShaderTexture(0, texture.glId());
/* 253 */     AxiomRenderPipelines.IMAGE_ANNOTATION_PIPELINE.render(renderTarget, provider.build());
/* 254 */     AxiomRenderer.setShaderColour(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/* 256 */     matrices.method_22909();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void sectionChanged() {}
/*     */ 
/*     */   
/*     */   public void close() {
/* 265 */     if (this.dynamicTexture != null) {
/* 266 */       this.dynamicTexture.close();
/* 267 */       this.dynamicTexture = null;
/*     */     } 
/* 269 */     this.future = null;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\annotations\ImageAnnotation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */