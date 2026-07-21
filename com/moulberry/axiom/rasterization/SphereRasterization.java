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
/*     */ public class SphereRasterization {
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
/*     */   public static void sphere(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int diameterY, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/*  27 */     if (diameterX <= 0 || diameterY <= 0 || diameterZ <= 0)
/*  28 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/*  30 */     float radiusX = (diameterX - 1) / 2.0F;
/*  31 */     float radiusY = (diameterY - 1) / 2.0F;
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
/*  56 */     float invRadiusSqY = 1.0F / (radiusY + 0.5F) * (radiusY + 0.5F);
/*  57 */     float invRadiusSqZ = 1.0F / (radiusZ + 0.5F) * (radiusZ + 0.5F);
/*  58 */     if (!Float.isFinite(invRadiusSqX)) invRadiusSqX = Float.MAX_VALUE; 
/*  59 */     if (!Float.isFinite(invRadiusSqY)) invRadiusSqY = Float.MAX_VALUE; 
/*  60 */     if (!Float.isFinite(invRadiusSqZ)) invRadiusSqZ = Float.MAX_VALUE;
/*     */     
/*  62 */     int centerX = center.method_10263();
/*  63 */     int centerY = center.method_10264();
/*  64 */     int centerZ = center.method_10260();
/*  65 */     float offsetX = -(radiusX % 1.0F);
/*  66 */     float offsetY = -(radiusY % 1.0F);
/*  67 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  69 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/*  70 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*  71 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  72 */           vector3f.set(i, y, z);
/*  73 */           quaternionf.transform(vector3f);
/*     */           
/*  75 */           float rx = vector3f.x + offsetX;
/*  76 */           float ry = vector3f.y + offsetY;
/*  77 */           float rz = vector3f.z + offsetZ;
/*  78 */           if (rx * rx * invRadiusSqX + ry * ry * invRadiusSqY + rz * rz * invRadiusSqZ <= 1.0F) {
/*  79 */             if (!hollow) {
/*  80 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/*  82 */               for (int j = 0; j < 18; j += 3) {
/*  83 */                 int nx = i + CARDINAL_OFFSETS[j];
/*  84 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/*  85 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/*  86 */                 vector3f.set(nx, ny, nz);
/*  87 */                 quaternionf.transform(vector3f);
/*     */                 
/*  89 */                 rx = vector3f.x + offsetX;
/*  90 */                 ry = vector3f.y + offsetY;
/*  91 */                 rz = vector3f.z + offsetZ;
/*  92 */                 if (rx * rx * invRadiusSqX + ry * ry * invRadiusSqY + rz * rz * invRadiusSqZ > 1.0F) {
/*  93 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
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
/*     */   public static void sphereMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int diameterY, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/* 107 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 109 */     if (metaballRange <= 1 || level == null) {
/* 110 */       sphere(region, block, center, diameterX, diameterY, diameterZ, hollow, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 114 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 116 */     if (diameterX <= 0 || diameterY <= 0 || diameterZ <= 0)
/* 117 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION; 
/* 118 */     Quaternionf quaternionFinal = quaternionf;
/*     */     
/* 120 */     float radiusX = (diameterX - 1) / 2.0F;
/* 121 */     float radiusY = (diameterY - 1) / 2.0F;
/* 122 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 124 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 125 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 126 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 128 */     int maxRadiusX = 0;
/* 129 */     int maxRadiusY = 0;
/* 130 */     int maxRadiusZ = 0;
/*     */     
/* 132 */     Vector3f vector3f = new Vector3f();
/* 133 */     for (int x = -1; x <= 1; x += 2) {
/* 134 */       for (int y = -1; y <= 1; y += 2) {
/* 135 */         for (int z = -1; z <= 1; z += 2) {
/* 136 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 137 */           quaternionf.transformInverse(vector3f);
/* 138 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 139 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 140 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 145 */     float invRadiusSqX = RasterizationHelper.calcInvRadiusSq(radiusX);
/* 146 */     float invRadiusSqY = RasterizationHelper.calcInvRadiusSq(radiusY);
/* 147 */     float invRadiusSqZ = RasterizationHelper.calcInvRadiusSq(radiusZ);
/*     */     
/* 149 */     float invExpandedRadiusSqX = 1.0F / (radiusX + extra + 0.5F) * (radiusX + extra + 0.5F);
/* 150 */     float invExpandedRadiusSqY = 1.0F / (radiusY + extra + 0.5F) * (radiusY + extra + 0.5F);
/* 151 */     float invExpandedRadiusSqZ = 1.0F / (radiusZ + extra + 0.5F) * (radiusZ + extra + 0.5F);
/* 152 */     if (!Float.isFinite(invExpandedRadiusSqX)) invExpandedRadiusSqX = Float.MAX_VALUE; 
/* 153 */     if (!Float.isFinite(invExpandedRadiusSqY)) invExpandedRadiusSqY = Float.MAX_VALUE; 
/* 154 */     if (!Float.isFinite(invExpandedRadiusSqZ)) invExpandedRadiusSqZ = Float.MAX_VALUE;
/*     */     
/* 156 */     int centerX = center.method_10263();
/* 157 */     int centerY = center.method_10264();
/* 158 */     int centerZ = center.method_10260();
/* 159 */     float offsetX = -(radiusX % 1.0F);
/* 160 */     float offsetY = -(radiusY % 1.0F);
/* 161 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 163 */     float[] distances = TerrainDistanceField.calculateChamferEuclidean((class_1937)level, centerX - maxRadiusX, centerY - maxRadiusY, centerZ - maxRadiusZ, centerX + maxRadiusX, centerY + maxRadiusY, centerZ + maxRadiusZ);
/*     */ 
/*     */ 
/*     */     
/* 167 */     int xIndexOffset = (maxRadiusY * 2 + 3) * (maxRadiusZ * 2 + 3);
/* 168 */     int yIndexOffset = maxRadiusZ * 2 + 3;
/*     */     
/* 170 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/* 171 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/* 172 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/* 173 */           vector3f.set(i, y, z);
/* 174 */           quaternionf.transform(vector3f);
/*     */           
/* 176 */           float rx = vector3f.x + offsetX;
/* 177 */           float ry = vector3f.y + offsetY;
/* 178 */           float rz = vector3f.z + offsetZ;
/*     */           
/* 180 */           float surface = rx * rx * invRadiusSqX + ry * ry * invRadiusSqY + rz * rz * invRadiusSqZ;
/* 181 */           if (surface <= 1.0F) {
/* 182 */             if (!hollow) {
/* 183 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/* 185 */               for (int j = 0; j < 18; j += 3) {
/* 186 */                 int nx = i + CARDINAL_OFFSETS[j];
/* 187 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/* 188 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/* 189 */                 vector3f.set(nx, ny, nz);
/* 190 */                 quaternionf.transform(vector3f);
/*     */                 
/* 192 */                 rx = vector3f.x + offsetX;
/* 193 */                 ry = vector3f.y + offsetY;
/* 194 */                 rz = vector3f.z + offsetZ;
/* 195 */                 if (rx * rx * invRadiusSqX + ry * ry * invRadiusSqY + rz * rz * invRadiusSqZ > 1.0F) {
/* 196 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/* 201 */           } else if (rx * rx * invExpandedRadiusSqX + ry * ry * invExpandedRadiusSqY + rz * rz * invExpandedRadiusSqZ <= 1.0F) {
/* 202 */             int index = (i + maxRadiusX + 1) * xIndexOffset + (y + maxRadiusY + 1) * yIndexOffset + z + maxRadiusZ + 1;
/* 203 */             float distance = distances[index];
/* 204 */             if (Float.isFinite(distance) && distance != 0.0F) {
/*     */ 
/*     */ 
/*     */               
/* 208 */               float terrainAmount = metaballRange / (metaballRange + distance * distance);
/* 209 */               if (terrainAmount >= 2.0F / (1 + metaballRange)) {
/*     */                 
/* 211 */                 float surfaceDistance = RasterizationHelper.distancePointEllipsoid(radiusX + 0.5F, radiusY + 0.5F, radiusZ + 0.5F, rx, ry, rz, null);
/*     */ 
/*     */ 
/*     */                 
/* 215 */                 float amount = metaballRange / (metaballRange + surfaceDistance * surfaceDistance);
/*     */                 
/* 217 */                 if (terrainAmount + amount >= 1.0F + 2.0F / (1 + metaballRange))
/* 218 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block); 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\SphereRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */