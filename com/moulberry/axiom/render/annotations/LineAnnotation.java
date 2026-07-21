/*     */ package com.moulberry.axiom.render.annotations;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.moulberry.axiom.annotations.data.AnnotationData;
/*     */ import com.moulberry.axiom.annotations.data.LineAnnotationData;
/*     */ import com.moulberry.axiom.core_rendering.AxiomBufferUsage;
/*     */ import com.moulberry.axiom.core_rendering.AxiomDrawBuffer;
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipelines;
/*     */ import com.moulberry.axiom.gizmo.Gizmo;
/*     */ import com.moulberry.axiom.render.VertexConsumerProvider;
/*     */ import com.moulberry.axiom.tools.annotation.AnnotationByteOffset;
/*     */ import com.moulberry.axiom.utils.RenderHelper;
/*     */ import it.unimi.dsi.fastutil.bytes.ByteImmutableList;
/*     */ import it.unimi.dsi.fastutil.bytes.ByteList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_276;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_4076;
/*     */ import net.minecraft.class_4184;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_9801;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class LineAnnotation
/*     */   implements Annotation
/*     */ {
/*     */   private static final int SMOOTH_COUNT = 9;
/*     */   private final LineAnnotationData data;
/*     */   @Nullable
/*  40 */   private AxiomDrawBuffer vertexBuffer = null;
/*     */   private final class_4076 minSectionPos;
/*     */   private final class_4076 maxSectionPos;
/*     */   private boolean empty = false;
/*     */   
/*     */   public LineAnnotation(LineAnnotationData data) {
/*  46 */     this.data = data;
/*     */     
/*  48 */     int quantizedX = data.startQuantized().method_10263();
/*  49 */     int quantizedY = data.startQuantized().method_10264();
/*  50 */     int quantizedZ = data.startQuantized().method_10260();
/*     */     
/*  52 */     int minSectionX = quantizedX >> 8;
/*  53 */     int minSectionY = quantizedY >> 8;
/*  54 */     int minSectionZ = quantizedZ >> 8;
/*  55 */     int maxSectionX = quantizedX >> 8;
/*  56 */     int maxSectionY = quantizedY >> 8;
/*  57 */     int maxSectionZ = quantizedZ >> 8;
/*     */     
/*  59 */     for (int i = 0; i < (data.offsets()).length; i++) {
/*  60 */       byte offsetId = data.offsets()[i];
/*  61 */       AnnotationByteOffset offset = AnnotationByteOffset.idToOffset(offsetId);
/*     */       
/*  63 */       quantizedX += offset.dx();
/*  64 */       quantizedY += offset.dy();
/*  65 */       quantizedZ += offset.dz();
/*     */       
/*  67 */       minSectionX = Math.min(minSectionX, quantizedX >> 8);
/*  68 */       minSectionY = Math.min(minSectionY, quantizedY >> 8);
/*  69 */       minSectionZ = Math.min(minSectionZ, quantizedZ >> 8);
/*  70 */       maxSectionX = Math.max(maxSectionX, quantizedX >> 8);
/*  71 */       maxSectionY = Math.max(maxSectionY, quantizedY >> 8);
/*  72 */       maxSectionZ = Math.max(maxSectionZ, quantizedZ >> 8);
/*     */     } 
/*     */     
/*  75 */     this.minSectionPos = class_4076.method_18676(minSectionX, minSectionY, minSectionZ);
/*  76 */     this.maxSectionPos = class_4076.method_18676(maxSectionX, maxSectionY, maxSectionZ);
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotationData getData() {
/*  81 */     return (AnnotationData)this.data;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_4076 getMinSectionY() {
/*  86 */     return this.minSectionPos;
/*     */   }
/*     */ 
/*     */   
/*     */   public class_4076 getMaxSection() {
/*  91 */     return this.maxSectionPos;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Gizmo getGizmo() {
/*  96 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(UUID uuid, class_4184 camera, float tickDelta, long time, class_4587 matrices, Matrix4f projection, class_276 renderTarget) {
/* 101 */     drawPoints(camera, matrices, projection, renderTarget);
/*     */   }
/*     */   
/*     */   private void drawPoints(class_4184 camera, class_4587 matrices, Matrix4f projection, class_276 renderTarget) {
/* 105 */     if (this.data.startQuantized() == null || (this.data.offsets()).length == 0 || this.empty) {
/*     */       return;
/*     */     }
/*     */     
/* 109 */     class_243 start = class_243.method_24954(this.data.startQuantized()).method_1021(0.0625D);
/*     */     
/* 111 */     if (this.vertexBuffer == null) {
/* 112 */       VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 113 */       class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/*     */       
/* 115 */       build(camera.method_19326().method_1020(start), bufferBuilder, (ByteList)new ByteImmutableList(this.data.offsets()), this.data.colour());
/*     */       
/* 117 */       class_9801 meshData = bufferBuilder.method_60794();
/* 118 */       if (meshData == null) {
/* 119 */         this.empty = true;
/*     */         return;
/*     */       } 
/* 122 */       this.vertexBuffer = new AxiomDrawBuffer(AxiomBufferUsage.STATIC_WRITE);
/* 123 */       this.vertexBuffer.upload(meshData);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 128 */     matrices.method_22903();
/* 129 */     matrices.method_22904(start.field_1352 - (camera.method_19326()).field_1352, start.field_1351 - (camera.method_19326()).field_1351, start.field_1350 - (camera.method_19326()).field_1350);
/*     */     
/* 131 */     RenderSystem.lineWidth(this.data.lineWidth());
/*     */     
/* 133 */     RenderHelper.pushModelViewMatrix(matrices.method_23760().method_23761());
/* 134 */     AxiomRenderPipelines.LINE_ANNOTATION_PIPELINE.render(renderTarget, this.vertexBuffer);
/* 135 */     RenderHelper.popModelViewStack();
/*     */     
/* 137 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   public static void drawStatic(class_243 cameraPosition, class_4587 matrices, Matrix4f projection, class_2382 startQuantized, ByteList offsets, float lineWidth, int colour) {
/* 141 */     if (startQuantized == null || offsets.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 145 */     class_243 start = class_243.method_24954(startQuantized).method_1021(0.0625D);
/*     */     
/* 147 */     matrices.method_22903();
/* 148 */     matrices.method_22904(start.field_1352 - cameraPosition.field_1352, start.field_1351 - cameraPosition.field_1351, start.field_1350 - cameraPosition.field_1350);
/*     */     
/* 150 */     VertexConsumerProvider provider = VertexConsumerProvider.shared();
/* 151 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27377, class_290.field_29337);
/* 152 */     build(cameraPosition.method_1020(start), bufferBuilder, offsets, colour);
/*     */     
/* 154 */     class_9801 meshData = bufferBuilder.method_60794();
/* 155 */     if (meshData != null) {
/* 156 */       RenderSystem.lineWidth(lineWidth);
/*     */       
/* 158 */       RenderHelper.pushModelViewMatrix(matrices.method_23760().method_23761());
/* 159 */       AxiomRenderPipelines.LINE_ANNOTATION_PIPELINE.render(meshData);
/* 160 */       RenderHelper.popModelViewStack();
/*     */     } 
/*     */     
/* 163 */     matrices.method_22909();
/*     */   }
/*     */   
/*     */   private static void build(class_243 cameraPosition, class_287 bufferBuilder, ByteList offsets, int colour) {
/* 167 */     List<class_243> rawPositions = new ArrayList<>(9);
/*     */     
/* 169 */     class_2338.class_2339 quantizedPosition = new class_2338.class_2339();
/* 170 */     Vector3f lastPosition = null;
/*     */     
/* 172 */     class_2350.class_2351 axis = null;
/*     */     
/* 174 */     int sumOffsetX = 0;
/* 175 */     int sumOffsetY = 0;
/* 176 */     int sumOffsetZ = 0;
/* 177 */     int sumOffsetLength = 0;
/*     */     
/* 179 */     float levelOfDetail = 1.0F;
/*     */     
/* 181 */     for (int i = 0; i < offsets.size(); i++) {
/* 182 */       byte offsetId = offsets.getByte(i);
/* 183 */       AnnotationByteOffset offset = AnnotationByteOffset.idToOffset(offsetId);
/*     */       
/* 185 */       int offsetX = offset.dx();
/* 186 */       int offsetY = offset.dy();
/* 187 */       int offsetZ = offset.dz();
/*     */       
/* 189 */       int length = Math.abs(offsetX) + Math.abs(offsetY) + Math.abs(offsetZ);
/*     */       
/* 191 */       sumOffsetX += offsetX;
/* 192 */       sumOffsetY += offsetY;
/* 193 */       sumOffsetZ += offsetZ;
/* 194 */       sumOffsetLength += length;
/*     */       
/* 196 */       if (sumOffsetLength >= levelOfDetail || i >= offsets.size() - 1) {
/*     */ 
/*     */         
/* 199 */         offsetX = sumOffsetX;
/* 200 */         offsetY = sumOffsetY;
/* 201 */         offsetZ = sumOffsetZ;
/* 202 */         length = (int)Math.max(1.0D, sumOffsetLength / Math.ceil(levelOfDetail));
/*     */         
/* 204 */         sumOffsetX = 0;
/* 205 */         sumOffsetY = 0;
/* 206 */         sumOffsetZ = 0;
/* 207 */         sumOffsetLength = 0;
/*     */ 
/*     */         
/* 210 */         if (axis == null || axis != offset.axis()) {
/* 211 */           while (!rawPositions.isEmpty()) {
/* 212 */             rawPositions.remove(0);
/* 213 */             if (!rawPositions.isEmpty()) {
/* 214 */               lastPosition = drawSegment(rawPositions, lastPosition, bufferBuilder, colour, levelOfDetail);
/*     */             }
/*     */           } 
/*     */         }
/* 218 */         axis = offset.axis();
/*     */ 
/*     */         
/* 221 */         for (int j = 1; j <= length; j++) {
/* 222 */           float amount = j / length;
/*     */ 
/*     */ 
/*     */           
/* 226 */           class_243 partialOffset = new class_243((quantizedPosition.method_10263() + offsetX * amount), (quantizedPosition.method_10264() + offsetY * amount), (quantizedPosition.method_10260() + offsetZ * amount));
/*     */ 
/*     */           
/* 229 */           if (rawPositions.size() < 9) {
/* 230 */             rawPositions.add(partialOffset);
/*     */           } else {
/* 232 */             rawPositions.remove(0);
/* 233 */             rawPositions.add(partialOffset);
/*     */           } 
/*     */           
/* 236 */           lastPosition = drawSegment(rawPositions, lastPosition, bufferBuilder, colour, levelOfDetail);
/*     */         } 
/*     */ 
/*     */         
/* 240 */         int x = quantizedPosition.method_10263() + offsetX;
/* 241 */         int y = quantizedPosition.method_10264() + offsetY;
/* 242 */         int z = quantizedPosition.method_10260() + offsetZ;
/* 243 */         quantizedPosition.method_10103(x, y, z);
/*     */ 
/*     */         
/* 246 */         if (lastPosition != null && cameraPosition != null) {
/* 247 */           double distanceSq = cameraPosition.method_1028(lastPosition.x, lastPosition.y, lastPosition.z);
/* 248 */           double distance = Math.sqrt(distanceSq);
/* 249 */           levelOfDetail = (float)Math.max(1.0D, distance) / 32.0F;
/*     */         } 
/*     */       } 
/*     */     } 
/* 253 */     while (!rawPositions.isEmpty()) {
/* 254 */       rawPositions.remove(0);
/* 255 */       if (!rawPositions.isEmpty()) {
/* 256 */         lastPosition = drawSegment(rawPositions, lastPosition, bufferBuilder, colour, levelOfDetail);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Vector3f drawSegment(List<class_243> quantizedPositions, Vector3f lastPosition, class_287 bufferBuilder, int colour, float levelOfDetail) {
/* 262 */     if (quantizedPositions.isEmpty()) {
/* 263 */       return lastPosition;
/*     */     }
/*     */     
/* 266 */     double sumX = 0.0D;
/* 267 */     double sumY = 0.0D;
/* 268 */     double sumZ = 0.0D;
/* 269 */     int sumCount = 0;
/*     */     
/* 271 */     for (int j = 0; j < quantizedPositions.size(); j++) {
/* 272 */       class_243 pos = quantizedPositions.get(j);
/* 273 */       sumX += pos.field_1352;
/* 274 */       sumY += pos.field_1351;
/* 275 */       sumZ += pos.field_1350;
/* 276 */       sumCount++;
/*     */     } 
/*     */     
/* 279 */     float smoothedX = (float)(sumX / (sumCount * 16.0F));
/* 280 */     float smoothedY = (float)(sumY / (sumCount * 16.0F));
/* 281 */     float smoothedZ = (float)(sumZ / (sumCount * 16.0F));
/*     */     
/* 283 */     if (lastPosition == null) {
/* 284 */       return new Vector3f(smoothedX, smoothedY, smoothedZ);
/*     */     }
/*     */     
/* 287 */     float dx = smoothedX - lastPosition.x();
/* 288 */     float dy = smoothedY - lastPosition.y();
/* 289 */     float dz = smoothedZ - lastPosition.z();
/* 290 */     float distanceInv = 1.0F / (float)Math.sqrt((dx * dx + dy * dy + dz * dz));
/* 291 */     dx *= distanceInv;
/* 292 */     dy *= distanceInv;
/* 293 */     dz *= distanceInv;
/*     */     
/* 295 */     if (levelOfDetail > 0.5F) {
/* 296 */       bufferBuilder.method_22912(lastPosition.x() - levelOfDetail * dx / 16.0F, lastPosition.y() - levelOfDetail * dy / 16.0F, lastPosition.z() - levelOfDetail * dz / 16.0F).method_39415(colour)
/* 297 */         .method_22914(dx, dy, dz);
/* 298 */       bufferBuilder.method_22912(smoothedX + levelOfDetail * dx / 16.0F, smoothedY + levelOfDetail * dy / 16.0F, smoothedZ + levelOfDetail * dz / 16.0F).method_39415(colour)
/* 299 */         .method_22914(dx, dy, dz);
/*     */     } else {
/* 301 */       bufferBuilder.method_22912(lastPosition.x(), lastPosition.y(), lastPosition.z()).method_39415(colour)
/* 302 */         .method_22914(dx, dy, dz);
/* 303 */       bufferBuilder.method_22912(smoothedX, smoothedY, smoothedZ).method_39415(colour)
/* 304 */         .method_22914(dx, dy, dz);
/*     */     } 
/*     */     
/* 307 */     lastPosition.x = smoothedX;
/* 308 */     lastPosition.y = smoothedY;
/* 309 */     lastPosition.z = smoothedZ;
/* 310 */     return lastPosition;
/*     */   }
/*     */ 
/*     */   
/*     */   public void sectionChanged() {
/* 315 */     close();
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/* 320 */     if (this.vertexBuffer != null) {
/* 321 */       this.vertexBuffer.close();
/* 322 */       this.vertexBuffer = null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\annotations\LineAnnotation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */