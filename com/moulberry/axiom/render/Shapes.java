/*     */ package com.moulberry.axiom.render;
/*     */ 
/*     */ import com.moulberry.axiom.core_rendering.AxiomRenderPipeline;
/*     */ import net.minecraft.class_243;
/*     */ import net.minecraft.class_259;
/*     */ import net.minecraft.class_265;
/*     */ import net.minecraft.class_287;
/*     */ import net.minecraft.class_290;
/*     */ import net.minecraft.class_293;
/*     */ import net.minecraft.class_3532;
/*     */ import net.minecraft.class_4587;
/*     */ import net.minecraft.class_4588;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ public class Shapes {
/*     */   public static void blockOutline(class_287 bufferBuilder, class_4587.class_4665 pose, class_265 voxelShape, int colour) {
/*  17 */     if (voxelShape.method_1110()) {
/*  18 */       voxelShape = class_259.method_1077();
/*     */     }
/*     */     
/*  21 */     voxelShape.method_1104((x1, y1, z1, x2, y2, z2) -> {
/*     */           float dx = (float)(x2 - x1);
/*     */           float dy = (float)(y2 - y1);
/*     */           float dz = (float)(z2 - z1);
/*     */           float length = (float)Math.sqrt((dx * dx + dy * dy + dz * dz));
/*     */           bufferBuilder.method_56824(pose, (float)x1, (float)y1, (float)z1).method_39415(colour).method_60831(pose, dx /= length, dy /= length, dz /= length);
/*     */           bufferBuilder.method_56824(pose, (float)x2, (float)y2, (float)z2).method_39415(colour).method_60831(pose, dx, dy, dz);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void shadedBox(VertexConsumerProvider provider, Matrix4f matrix4f, float sizeX, float sizeY, float sizeZ, int colour) {
/*  34 */     float alpha = (colour >> 24 & 0xFF) / 255.0F;
/*  35 */     float red = (colour >> 16 & 0xFF) / 255.0F;
/*  36 */     float green = (colour >> 8 & 0xFF) / 255.0F;
/*  37 */     float blue = (colour & 0xFF) / 255.0F;
/*     */     
/*  39 */     float XF = 0.7F;
/*  40 */     float YPF = 1.0F;
/*  41 */     float YNF = 0.6F;
/*  42 */     float ZF = 0.87F;
/*     */     
/*  44 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27380, class_290.field_1576);
/*     */     
/*  46 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*  47 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*  48 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*  49 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*     */ 
/*     */     
/*  52 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*  53 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*  54 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*  55 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*     */ 
/*     */     
/*  58 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*  59 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*  60 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*  61 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*     */ 
/*     */     
/*  64 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*  65 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*  66 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*  67 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*     */ 
/*     */     
/*  70 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/*  71 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/*  72 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/*  73 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, sizeZ).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/*     */ 
/*     */     
/*  76 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, sizeZ).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*  77 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*  78 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*  79 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, sizeZ).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*  80 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, 0.0F).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*  81 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, sizeZ).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*     */   }
/*     */   
/*     */   public static void shadedBoxTriangles(class_287 bufferBuilder, Matrix4f matrix4f, float sizeX, float sizeY, float sizeZ, int colour) {
/*  85 */     float alpha = (colour >> 24 & 0xFF) / 255.0F;
/*  86 */     float red = (colour >> 16 & 0xFF) / 255.0F;
/*  87 */     float green = (colour >> 8 & 0xFF) / 255.0F;
/*  88 */     float blue = (colour & 0xFF) / 255.0F;
/*     */     
/*  90 */     float XF = 0.7F;
/*  91 */     float YPF = 1.0F;
/*  92 */     float YNF = 0.6F;
/*  93 */     float ZF = 0.87F;
/*     */ 
/*     */     
/*  96 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*  97 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*  98 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*     */     
/* 100 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 101 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 102 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*     */ 
/*     */     
/* 105 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 106 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 107 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*     */     
/* 109 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 110 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 111 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*     */ 
/*     */     
/* 114 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 115 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 116 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*     */     
/* 118 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 119 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, sizeZ).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/* 120 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.7F, green * 0.7F, blue * 0.7F, alpha);
/*     */ 
/*     */     
/* 123 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 124 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 125 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*     */     
/* 127 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 128 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/* 129 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.87F, green * 0.87F, blue * 0.87F, alpha);
/*     */ 
/*     */     
/* 132 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/* 133 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/* 134 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/*     */     
/* 136 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, sizeZ).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/* 137 */     bufferBuilder.method_22918(matrix4f, 0.0F, 0.0F, sizeZ).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/* 138 */     bufferBuilder.method_22918(matrix4f, sizeX, 0.0F, 0.0F).method_22915(red * 0.6F, green * 0.6F, blue * 0.6F, alpha);
/*     */ 
/*     */     
/* 141 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, 0.0F).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/* 142 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, sizeZ).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/* 143 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, 0.0F).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*     */     
/* 145 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, sizeZ).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/* 146 */     bufferBuilder.method_22918(matrix4f, sizeX, sizeY, 0.0F).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/* 147 */     bufferBuilder.method_22918(matrix4f, 0.0F, sizeY, sizeZ).method_22915(red * 1.0F, green * 1.0F, blue * 1.0F, alpha);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void lineBox(class_4587 poseStack, class_4588 vertexConsumer, float minX, float minY, float minZ, float maxX, float maxY, float maxZ, float red, float green, float blue, float alpha, float xAxisRed, float yAxisGreen, float zAxisBlue) {
/* 153 */     class_4587.class_4665 pose = poseStack.method_23760();
/* 154 */     Matrix4f matrix4f = pose.method_23761();
/* 155 */     vertexConsumer.method_22918(matrix4f, minX, minY, minZ).method_22915(red, yAxisGreen, zAxisBlue, alpha).method_60831(pose, 1.0F, 0.0F, 0.0F);
/* 156 */     vertexConsumer.method_22918(matrix4f, maxX, minY, minZ).method_22915(red, yAxisGreen, zAxisBlue, alpha).method_60831(pose, 1.0F, 0.0F, 0.0F);
/* 157 */     vertexConsumer.method_22918(matrix4f, minX, minY, minZ).method_22915(xAxisRed, green, zAxisBlue, alpha).method_60831(pose, 0.0F, 1.0F, 0.0F);
/* 158 */     vertexConsumer.method_22918(matrix4f, minX, maxY, minZ).method_22915(xAxisRed, green, zAxisBlue, alpha).method_60831(pose, 0.0F, 1.0F, 0.0F);
/* 159 */     vertexConsumer.method_22918(matrix4f, minX, minY, minZ).method_22915(xAxisRed, yAxisGreen, blue, alpha).method_60831(pose, 0.0F, 0.0F, 1.0F);
/* 160 */     vertexConsumer.method_22918(matrix4f, minX, minY, maxZ).method_22915(xAxisRed, yAxisGreen, blue, alpha).method_60831(pose, 0.0F, 0.0F, 1.0F);
/* 161 */     vertexConsumer.method_22918(matrix4f, maxX, minY, minZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 1.0F, 0.0F);
/* 162 */     vertexConsumer.method_22918(matrix4f, maxX, maxY, minZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 1.0F, 0.0F);
/* 163 */     vertexConsumer.method_22918(matrix4f, maxX, maxY, minZ).method_22915(red, green, blue, alpha).method_60831(pose, -1.0F, 0.0F, 0.0F);
/* 164 */     vertexConsumer.method_22918(matrix4f, minX, maxY, minZ).method_22915(red, green, blue, alpha).method_60831(pose, -1.0F, 0.0F, 0.0F);
/* 165 */     vertexConsumer.method_22918(matrix4f, minX, maxY, minZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 0.0F, 1.0F);
/* 166 */     vertexConsumer.method_22918(matrix4f, minX, maxY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 0.0F, 1.0F);
/* 167 */     vertexConsumer.method_22918(matrix4f, minX, maxY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, -1.0F, 0.0F);
/* 168 */     vertexConsumer.method_22918(matrix4f, minX, minY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, -1.0F, 0.0F);
/* 169 */     vertexConsumer.method_22918(matrix4f, minX, minY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 1.0F, 0.0F, 0.0F);
/* 170 */     vertexConsumer.method_22918(matrix4f, maxX, minY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 1.0F, 0.0F, 0.0F);
/* 171 */     vertexConsumer.method_22918(matrix4f, maxX, minY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 0.0F, -1.0F);
/* 172 */     vertexConsumer.method_22918(matrix4f, maxX, minY, minZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 0.0F, -1.0F);
/* 173 */     vertexConsumer.method_22918(matrix4f, minX, maxY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 1.0F, 0.0F, 0.0F);
/* 174 */     vertexConsumer.method_22918(matrix4f, maxX, maxY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 1.0F, 0.0F, 0.0F);
/* 175 */     vertexConsumer.method_22918(matrix4f, maxX, minY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 1.0F, 0.0F);
/* 176 */     vertexConsumer.method_22918(matrix4f, maxX, maxY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 1.0F, 0.0F);
/* 177 */     vertexConsumer.method_22918(matrix4f, maxX, maxY, minZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 0.0F, 1.0F);
/* 178 */     vertexConsumer.method_22918(matrix4f, maxX, maxY, maxZ).method_22915(red, green, blue, alpha).method_60831(pose, 0.0F, 0.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public static void line(class_287 bufferBuilder, class_4587.class_4665 pose, class_243 from, class_243 to) {
/* 182 */     line(bufferBuilder, pose, 1.0F, 1.0F, 1.0F, (float)from.field_1352, (float)from.field_1351, (float)from.field_1350, (float)to.field_1352, (float)to.field_1351, (float)to.field_1350);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void line(class_287 bufferBuilder, class_4587.class_4665 pose, float red, float green, float blue, class_243 from, class_243 to) {
/* 187 */     line(bufferBuilder, pose, red, green, blue, (float)from.field_1352, (float)from.field_1351, (float)from.field_1350, (float)to.field_1352, (float)to.field_1351, (float)to.field_1350);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void line(class_287 bufferBuilder, class_4587.class_4665 pose, float red, float green, float blue, float fromX, float fromY, float fromZ, float toX, float toY, float toZ) {
/* 195 */     float dx = toX - fromX;
/* 196 */     float dy = toY - fromY;
/* 197 */     float dz = toZ - fromZ;
/* 198 */     float distanceInv = 1.0F / (float)Math.sqrt((dx * dx + dy * dy + dz * dz));
/* 199 */     dx *= distanceInv;
/* 200 */     dy *= distanceInv;
/* 201 */     dz *= distanceInv;
/*     */     
/* 203 */     Matrix4f transform = pose.method_23761();
/* 204 */     bufferBuilder.method_22918(transform, fromX, fromY, fromZ).method_22915(red, green, blue, 1.0F)
/* 205 */       .method_60831(pose, dx, dy, dz);
/* 206 */     bufferBuilder.method_22918(transform, toX, toY, toZ).method_22915(red, green, blue, 1.0F)
/* 207 */       .method_60831(pose, dx, dy, dz);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void drawCone(VertexConsumerProvider provider, Matrix4f matrix4f, class_243 base, class_243 tip, int dir, float radius, int colour, AxiomRenderPipeline pipeline) {
/* 212 */     fan(provider, matrix4f, base, tip, dir, false, radius, colour);
/* 213 */     pipeline.render(provider.build());
/* 214 */     fan(provider, matrix4f, base, base, dir, true, radius, colour);
/* 215 */     pipeline.render(provider.build());
/*     */   }
/*     */ 
/*     */   
/*     */   public static void fan(VertexConsumerProvider provider, Matrix4f matrix4f, class_243 base, class_243 tip, int dir, boolean invert, float radius, int colour) {
/* 220 */     class_287 bufferBuilder = provider.begin(class_293.class_5596.field_27381, class_290.field_1576);
/* 221 */     bufferBuilder.method_22918(matrix4f, (float)tip.field_1352, (float)tip.field_1351, (float)tip.field_1350).method_39415(colour | 0xFF000000);
/* 222 */     for (int i = 0; i <= 30; i++) {
/* 223 */       float angle = (invert ? -1 : true) * (float)Math.toRadians((i * 12));
/* 224 */       float x = class_3532.method_15374(angle) * radius;
/* 225 */       float z = class_3532.method_15362(angle) * radius;
/* 226 */       if (dir == 0) {
/* 227 */         bufferBuilder.method_22918(matrix4f, (float)base.field_1352, (float)base.field_1351 + z, (float)base.field_1350 + x).method_39415(colour);
/* 228 */       } else if (dir == 1) {
/* 229 */         bufferBuilder.method_22918(matrix4f, (float)base.field_1352 + x, (float)base.field_1351, (float)base.field_1350 + z).method_39415(colour);
/*     */       } else {
/* 231 */         bufferBuilder.method_22918(matrix4f, (float)base.field_1352 + z, (float)base.field_1351 + x, (float)base.field_1350).method_39415(colour);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void shadedCone(class_287 bufferBuilder, Matrix4f matrix4f, class_243 base, class_243 tip, int dir, float radius, int colour) {
/*     */     boolean invert;
/* 239 */     if (dir == 0) {
/* 240 */       invert = (base.field_1352 < tip.field_1352);
/* 241 */     } else if (dir == 1) {
/* 242 */       invert = (base.field_1351 < tip.field_1351);
/*     */     } else {
/* 244 */       invert = (base.field_1350 < tip.field_1350);
/*     */     } 
/*     */     
/* 247 */     shadedFan(bufferBuilder, matrix4f, base, tip, dir, invert, radius, colour);
/* 248 */     shadedFan(bufferBuilder, matrix4f, base, base, dir, !invert, radius, colour);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void shadedFan(class_287 bufferBuilder, Matrix4f matrix4f, class_243 base, class_243 tip, int dir, boolean invert, float radius, int colour) {
/* 253 */     float alpha = (colour >> 24 & 0xFF) / 255.0F;
/* 254 */     float red = (colour >> 16 & 0xFF) / 255.0F;
/* 255 */     float green = (colour >> 8 & 0xFF) / 255.0F;
/* 256 */     float blue = (colour & 0xFF) / 255.0F;
/*     */     
/* 258 */     float XF = 0.7F;
/* 259 */     float YPF = 1.0F;
/* 260 */     float YNF = 0.6F;
/* 261 */     float ZF = 0.87F;
/*     */     
/* 263 */     float lastX = 0.0F * radius;
/* 264 */     float lastZ = 1.0F * radius;
/* 265 */     float lastShade = 1.0F;
/* 266 */     for (int i = 1; i <= 31; i++) {
/* 267 */       class_243 normal; float angle = (invert ? -1 : true) * (float)Math.toRadians((i * 12));
/* 268 */       float x = class_3532.method_15374(angle) * radius;
/* 269 */       float z = class_3532.method_15362(angle) * radius;
/*     */ 
/*     */       
/* 272 */       if (dir == 0) {
/* 273 */         class_243 one = new class_243((float)base.field_1352 - tip.field_1352, ((float)base.field_1351 + z) - tip.field_1351, ((float)base.field_1350 + x) - tip.field_1350);
/* 274 */         class_243 two = new class_243((float)base.field_1352 - tip.field_1352, ((float)base.field_1351 + lastZ) - tip.field_1351, ((float)base.field_1350 + lastX) - tip.field_1350);
/* 275 */         normal = one.method_1036(two).method_1029();
/* 276 */       } else if (dir == 1) {
/* 277 */         class_243 one = new class_243(((float)base.field_1352 + x) - tip.field_1352, (float)base.field_1351 - tip.field_1351, ((float)base.field_1350 + z) - tip.field_1350);
/* 278 */         class_243 two = new class_243(((float)base.field_1352 + lastX) - tip.field_1352, (float)base.field_1351 - tip.field_1351, ((float)base.field_1350 + lastZ) - tip.field_1350);
/* 279 */         normal = one.method_1036(two).method_1029();
/*     */       } else {
/* 281 */         class_243 one = new class_243(((float)base.field_1352 + z) - tip.field_1352, ((float)base.field_1351 + x) - tip.field_1351, (float)base.field_1350 - tip.field_1350);
/* 282 */         class_243 two = new class_243(((float)base.field_1352 + lastZ) - tip.field_1352, ((float)base.field_1351 + lastX) - tip.field_1351, (float)base.field_1350 - tip.field_1350);
/* 283 */         normal = one.method_1036(two).method_1029();
/*     */       } 
/*     */       
/* 286 */       float shade = (float)(normal.field_1352 * normal.field_1352) * 0.7F;
/* 287 */       if (normal.field_1351 > 0.0D) {
/* 288 */         shade += (float)(normal.field_1351 * normal.field_1351) * 1.0F;
/*     */       } else {
/* 290 */         shade += (float)(normal.field_1351 * normal.field_1351) * 0.6F;
/*     */       } 
/* 292 */       shade += (float)(normal.field_1350 * normal.field_1350) * 0.87F;
/*     */       
/* 294 */       if (i > 1) {
/* 295 */         float avgShade = (lastShade + shade) / 2.0F;
/* 296 */         bufferBuilder.method_22918(matrix4f, (float)tip.field_1352, (float)tip.field_1351, (float)tip.field_1350)
/* 297 */           .method_22915(red * avgShade, green * avgShade, blue * avgShade, alpha);
/*     */         
/* 299 */         if (dir == 0) {
/* 300 */           bufferBuilder.method_22918(matrix4f, (float)base.field_1352, (float)base.field_1351 + z, (float)base.field_1350 + x)
/* 301 */             .method_22915(red * shade, green * shade, blue * shade, alpha);
/* 302 */           bufferBuilder.method_22918(matrix4f, (float)base.field_1352, (float)base.field_1351 + lastZ, (float)base.field_1350 + lastX)
/* 303 */             .method_22915(red * lastShade, green * lastShade, blue * lastShade, alpha);
/* 304 */         } else if (dir == 1) {
/* 305 */           bufferBuilder.method_22918(matrix4f, (float)base.field_1352 + x, (float)base.field_1351, (float)base.field_1350 + z)
/* 306 */             .method_22915(red * shade, green * shade, blue * shade, alpha);
/* 307 */           bufferBuilder.method_22918(matrix4f, (float)base.field_1352 + lastX, (float)base.field_1351, (float)base.field_1350 + lastZ)
/* 308 */             .method_22915(red * lastShade, green * lastShade, blue * lastShade, alpha);
/*     */         } else {
/* 310 */           bufferBuilder.method_22918(matrix4f, (float)base.field_1352 + z, (float)base.field_1351 + x, (float)base.field_1350)
/* 311 */             .method_22915(red * shade, green * shade, blue * shade, alpha);
/* 312 */           bufferBuilder.method_22918(matrix4f, (float)base.field_1352 + lastZ, (float)base.field_1351 + lastX, (float)base.field_1350)
/* 313 */             .method_22915(red * lastShade, green * lastShade, blue * lastShade, alpha);
/*     */         } 
/*     */       } 
/*     */       
/* 317 */       lastShade = shade;
/* 318 */       lastX = x;
/* 319 */       lastZ = z;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\Shapes.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */