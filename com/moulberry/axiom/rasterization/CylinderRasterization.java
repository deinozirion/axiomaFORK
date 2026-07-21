/*     */ package com.moulberry.axiom.rasterization;
/*     */ 
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.tools.shape.TerrainDistanceField;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class CylinderRasterization {
/*  15 */   private static final Quaternionf EMPTY_QUATERNION = new Quaternionf();
/*  16 */   private static final int[] CARDINAL_OFFSETS = new int[] { 0, 0, -1, 0, 0, 1, 0, -1, 0, 0, 1, 0, -1, 0, 0, 1, 0, 0 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void cylinder(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int height, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/*  27 */     if (diameterX <= 0 || height <= 0 || diameterZ <= 0)
/*  28 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/*  30 */     float radiusX = (diameterX - 1) / 2.0F;
/*  31 */     float radiusY = (height - 1) / 2.0F;
/*  32 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/*  34 */     int ceilRadiusX = (int)Math.ceil(radiusX);
/*  35 */     int ceilRadiusY = (int)Math.ceil(radiusY);
/*  36 */     int ceilRadiusZ = (int)Math.ceil(radiusZ);
/*     */     
/*  38 */     int maxRadiusX = 0;
/*  39 */     int maxRadiusY = 0;
/*  40 */     int maxRadiusZ = 0;
/*     */     
/*  42 */     Vector3f vector3f = new Vector3f();
/*  43 */     for (int x = -1; x <= 1; x += 2) {
/*  44 */       for (int y = -1; y <= 1; y += 2) {
/*  45 */         for (int z = -1; z <= 1; z += 2) {
/*  46 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/*  47 */           quaternionf.transformInverse(vector3f);
/*  48 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/*  49 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/*  50 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  55 */     float invRadiusSqX = 1.0F / (radiusX + 0.5F) * (radiusX + 0.5F);
/*  56 */     float invRadiusSqZ = 1.0F / (radiusZ + 0.5F) * (radiusZ + 0.5F);
/*  57 */     if (!Float.isFinite(invRadiusSqX)) invRadiusSqX = Float.MAX_VALUE; 
/*  58 */     if (!Float.isFinite(invRadiusSqZ)) invRadiusSqZ = Float.MAX_VALUE;
/*     */     
/*  60 */     int centerX = center.method_10263();
/*  61 */     int centerY = center.method_10264();
/*  62 */     int centerZ = center.method_10260();
/*  63 */     float offsetX = -(radiusX % 1.0F);
/*  64 */     float offsetY = -(radiusY % 1.0F);
/*  65 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  67 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/*  68 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*  69 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  70 */           vector3f.set(i, y, z);
/*  71 */           quaternionf.transform(vector3f);
/*     */           
/*  73 */           float rx = vector3f.x + offsetX;
/*  74 */           float ry = vector3f.y + offsetY;
/*  75 */           float rz = vector3f.z + offsetZ;
/*  76 */           if (rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ <= 1.0F && Math.abs(ry) <= radiusY + 0.5F) {
/*  77 */             if (!hollow) {
/*  78 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/*  80 */               for (int j = 0; j < 18; j += 3) {
/*  81 */                 int nx = i + CARDINAL_OFFSETS[j];
/*  82 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/*  83 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/*  84 */                 vector3f.set(nx, ny, nz);
/*  85 */                 quaternionf.transform(vector3f);
/*     */                 
/*  87 */                 rx = vector3f.x + offsetX;
/*  88 */                 ry = vector3f.y + offsetY;
/*  89 */                 rz = vector3f.z + offsetZ;
/*  90 */                 if (rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ > 1.0F || Math.abs(ry) > radiusY + 0.5F) {
/*  91 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void cylinderMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int height, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/* 105 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 107 */     if (metaballRange <= 1 || level == null) {
/* 108 */       cylinder(region, block, center, diameterX, height, diameterZ, hollow, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 112 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 114 */     if (diameterX <= 0 || height <= 0 || diameterZ <= 0)
/* 115 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/* 117 */     float radiusX = (diameterX - 1) / 2.0F;
/* 118 */     float radiusY = (height - 1) / 2.0F;
/* 119 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 121 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 122 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 123 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 125 */     int maxRadiusX = 0;
/* 126 */     int maxRadiusY = 0;
/* 127 */     int maxRadiusZ = 0;
/*     */     
/* 129 */     Vector3f vector3f = new Vector3f();
/* 130 */     for (int x = -1; x <= 1; x += 2) {
/* 131 */       for (int y = -1; y <= 1; y += 2) {
/* 132 */         for (int z = -1; z <= 1; z += 2) {
/* 133 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 134 */           quaternionf.transformInverse(vector3f);
/* 135 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 136 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 137 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     float invRadiusSqX = 1.0F / (radiusX + 0.5F) * (radiusX + 0.5F);
/* 143 */     float invRadiusSqZ = 1.0F / (radiusZ + 0.5F) * (radiusZ + 0.5F);
/* 144 */     if (!Float.isFinite(invRadiusSqX)) invRadiusSqX = Float.MAX_VALUE; 
/* 145 */     if (!Float.isFinite(invRadiusSqZ)) invRadiusSqZ = Float.MAX_VALUE;
/*     */     
/* 147 */     float invExpandedRadiusSqX = 1.0F / (radiusX + extra + 0.5F) * (radiusX + extra + 0.5F);
/* 148 */     float invExpandedRadiusSqZ = 1.0F / (radiusZ + extra + 0.5F) * (radiusZ + extra + 0.5F);
/* 149 */     if (!Float.isFinite(invExpandedRadiusSqX)) invExpandedRadiusSqX = Float.MAX_VALUE; 
/* 150 */     if (!Float.isFinite(invExpandedRadiusSqZ)) invExpandedRadiusSqZ = Float.MAX_VALUE;
/*     */     
/* 152 */     int centerX = center.method_10263();
/* 153 */     int centerY = center.method_10264();
/* 154 */     int centerZ = center.method_10260();
/* 155 */     float offsetX = -(radiusX % 1.0F);
/* 156 */     float offsetY = -(radiusY % 1.0F);
/* 157 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 159 */     float[] distances = TerrainDistanceField.calculateChamferEuclidean((class_1937)level, centerX - maxRadiusX, centerY - maxRadiusY, centerZ - maxRadiusZ, centerX + maxRadiusX, centerY + maxRadiusY, centerZ + maxRadiusZ);
/*     */ 
/*     */ 
/*     */     
/* 163 */     int xIndexOffset = (maxRadiusY * 2 + 3) * (maxRadiusZ * 2 + 3);
/* 164 */     int yIndexOffset = maxRadiusZ * 2 + 3;
/*     */     
/* 166 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/* 167 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/* 168 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/* 169 */           vector3f.set(i, y, z);
/* 170 */           quaternionf.transform(vector3f);
/*     */           
/* 172 */           float rx = vector3f.x + offsetX;
/* 173 */           float ry = vector3f.y + offsetY;
/* 174 */           float rz = vector3f.z + offsetZ;
/*     */           
/* 176 */           float surface = rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ;
/* 177 */           if (surface <= 1.0F && Math.abs(ry) <= radiusY + 0.5F) {
/* 178 */             if (!hollow) {
/* 179 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/* 181 */               for (int j = 0; j < 18; j += 3) {
/* 182 */                 int nx = i + CARDINAL_OFFSETS[j];
/* 183 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/* 184 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/* 185 */                 vector3f.set(nx, ny, nz);
/* 186 */                 quaternionf.transform(vector3f);
/*     */                 
/* 188 */                 rx = vector3f.x + offsetX;
/* 189 */                 ry = vector3f.y + offsetY;
/* 190 */                 rz = vector3f.z + offsetZ;
/* 191 */                 if (rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ > 1.0F || Math.abs(ry) > radiusY + 0.5F) {
/* 192 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/* 197 */           } else if (rx * rx * invExpandedRadiusSqX + rz * rz * invExpandedRadiusSqZ <= 1.0F && Math.abs(ry) <= radiusY + 0.5F + extra) {
/* 198 */             int index = (i + maxRadiusX + 1) * xIndexOffset + (y + maxRadiusY + 1) * yIndexOffset + z + maxRadiusZ + 1;
/* 199 */             float distance = distances[index];
/* 200 */             if (Float.isFinite(distance) && distance != 0.0F) {
/*     */ 
/*     */ 
/*     */               
/* 204 */               float terrainAmount = metaballRange / (metaballRange + distance * distance);
/* 205 */               if (terrainAmount >= 2.0F / (1 + metaballRange)) {
/*     */                 
/* 207 */                 float surfaceDistanceSq = 0.0F;
/*     */                 
/* 209 */                 if (surface > 1.0F) {
/* 210 */                   float xzDistance = RasterizationHelper.distancePointEllipse(radiusX + 0.5F, radiusZ + 0.5F, rx, rz, null);
/*     */                   
/* 212 */                   surfaceDistanceSq += xzDistance * xzDistance;
/*     */                 } 
/*     */                 
/* 215 */                 float verticalDelta = Math.abs(ry) - radiusY + 0.5F;
/* 216 */                 if (verticalDelta > 0.0F) {
/* 217 */                   surfaceDistanceSq += verticalDelta * verticalDelta;
/*     */                 }
/*     */                 
/* 220 */                 float amount = metaballRange / (metaballRange + surfaceDistanceSq);
/*     */                 
/* 222 */                 if (terrainAmount + amount >= 1.0F + 2.0F / (1 + metaballRange))
/* 223 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block); 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\CylinderRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */