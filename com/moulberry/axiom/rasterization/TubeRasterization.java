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
/*     */ public class TubeRasterization {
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
/*     */   public static void tube(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int height, int diameterZ, boolean hollow, int thickness, @Nullable Quaternionf quaternionf) {
/*  27 */     if (thickness * 2 >= diameterX || thickness * 2 >= diameterZ) {
/*  28 */       CylinderRasterization.cylinder(region, block, center, diameterX, height, diameterZ, false, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/*  32 */     if (diameterX <= 0 || height <= 0 || diameterZ <= 0)
/*  33 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/*  35 */     float radiusX = (diameterX - 1) / 2.0F;
/*  36 */     float radiusY = (height - 1) / 2.0F;
/*  37 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/*  39 */     int ceilRadiusX = (int)Math.ceil(radiusX);
/*  40 */     int ceilRadiusY = (int)Math.ceil(radiusY);
/*  41 */     int ceilRadiusZ = (int)Math.ceil(radiusZ);
/*     */     
/*  43 */     int maxRadiusX = 0;
/*  44 */     int maxRadiusY = 0;
/*  45 */     int maxRadiusZ = 0;
/*     */     
/*  47 */     Vector3f vector3f = new Vector3f();
/*  48 */     for (int x = -1; x <= 1; x += 2) {
/*  49 */       for (int y = -1; y <= 1; y += 2) {
/*  50 */         for (int z = -1; z <= 1; z += 2) {
/*  51 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/*  52 */           quaternionf.transformInverse(vector3f);
/*  53 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/*  54 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/*  55 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  60 */     float invRadiusSqX = RasterizationHelper.calcInvRadiusSq(radiusX);
/*  61 */     float invRadiusSqZ = RasterizationHelper.calcInvRadiusSq(radiusZ);
/*  62 */     float invInnerRadiusSqX = RasterizationHelper.calcInvRadiusSq(radiusX - thickness);
/*  63 */     float invInnerRadiusSqZ = RasterizationHelper.calcInvRadiusSq(radiusZ - thickness);
/*     */     
/*  65 */     int centerX = center.method_10263();
/*  66 */     int centerY = center.method_10264();
/*  67 */     int centerZ = center.method_10260();
/*  68 */     float offsetX = -(radiusX % 1.0F);
/*  69 */     float offsetY = -(radiusY % 1.0F);
/*  70 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  72 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/*  73 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*  74 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  75 */           vector3f.set(i, y, z);
/*  76 */           quaternionf.transform(vector3f);
/*     */           
/*  78 */           float rx = vector3f.x + offsetX;
/*  79 */           float ry = vector3f.y + offsetY;
/*  80 */           float rz = vector3f.z + offsetZ;
/*     */           
/*  82 */           if (rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ <= 1.0F && rx * rx * invInnerRadiusSqX + rz * rz * invInnerRadiusSqZ > 1.0F && 
/*     */             
/*  84 */             Math.abs(ry) <= radiusY + 0.5F) {
/*  85 */             if (!hollow) {
/*  86 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/*  88 */               for (int j = 0; j < 18; j += 3) {
/*  89 */                 int nx = i + CARDINAL_OFFSETS[j];
/*  90 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/*  91 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/*  92 */                 vector3f.set(nx, ny, nz);
/*  93 */                 quaternionf.transform(vector3f);
/*     */                 
/*  95 */                 rx = vector3f.x + offsetX;
/*  96 */                 ry = vector3f.y + offsetY;
/*  97 */                 rz = vector3f.z + offsetZ;
/*  98 */                 if (rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ > 1.0F || rx * rx * invInnerRadiusSqX + rz * rz * invInnerRadiusSqZ <= 1.0F || 
/*     */                   
/* 100 */                   Math.abs(ry) > radiusY + 0.5F) {
/* 101 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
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
/*     */   public static void tubeMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int height, int diameterZ, boolean hollow, int thickness, @Nullable Quaternionf quaternionf) {
/* 114 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 116 */     if (metaballRange <= 1 || level == null) {
/* 117 */       tube(region, block, center, diameterX, height, diameterZ, hollow, thickness, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 121 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 123 */     if (thickness * 2 >= diameterX || thickness * 2 >= diameterZ) {
/* 124 */       CylinderRasterization.cylinder(region, block, center, diameterX, height, diameterZ, false, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 128 */     if (diameterX <= 0 || height <= 0 || diameterZ <= 0)
/* 129 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/* 131 */     float radiusX = (diameterX - 1) / 2.0F;
/* 132 */     float radiusY = (height - 1) / 2.0F;
/* 133 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 135 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 136 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 137 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 139 */     int maxRadiusX = 0;
/* 140 */     int maxRadiusY = 0;
/* 141 */     int maxRadiusZ = 0;
/*     */     
/* 143 */     Vector3f vector3f = new Vector3f();
/* 144 */     for (int x = -1; x <= 1; x += 2) {
/* 145 */       for (int y = -1; y <= 1; y += 2) {
/* 146 */         for (int z = -1; z <= 1; z += 2) {
/* 147 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 148 */           quaternionf.transformInverse(vector3f);
/* 149 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 150 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 151 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 156 */     float invRadiusSqX = RasterizationHelper.calcInvRadiusSq(radiusX);
/* 157 */     float invRadiusSqZ = RasterizationHelper.calcInvRadiusSq(radiusZ);
/* 158 */     float invInnerRadiusSqX = RasterizationHelper.calcInvRadiusSq(radiusX - thickness);
/* 159 */     float invInnerRadiusSqZ = RasterizationHelper.calcInvRadiusSq(radiusZ - thickness);
/*     */     
/* 161 */     float invExpandedRadiusSqX = RasterizationHelper.calcInvRadiusSq(radiusX + extra);
/* 162 */     float invExpandedRadiusSqZ = RasterizationHelper.calcInvRadiusSq(radiusZ + extra);
/* 163 */     float invContractedInnerRadiusSqX = RasterizationHelper.calcInvRadiusSq(Math.max(0.0F, radiusX - thickness - extra));
/* 164 */     float invContractedInnerRadiusSqZ = RasterizationHelper.calcInvRadiusSq(Math.max(0.0F, radiusZ - thickness - extra));
/*     */     
/* 166 */     int centerX = center.method_10263();
/* 167 */     int centerY = center.method_10264();
/* 168 */     int centerZ = center.method_10260();
/* 169 */     float offsetX = -(radiusX % 1.0F);
/* 170 */     float offsetY = -(radiusY % 1.0F);
/* 171 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 173 */     float[] distances = TerrainDistanceField.calculateChamferEuclidean((class_1937)level, centerX - maxRadiusX, centerY - maxRadiusY, centerZ - maxRadiusZ, centerX + maxRadiusX, centerY + maxRadiusY, centerZ + maxRadiusZ);
/*     */ 
/*     */ 
/*     */     
/* 177 */     int xIndexOffset = (maxRadiusY * 2 + 3) * (maxRadiusZ * 2 + 3);
/* 178 */     int yIndexOffset = maxRadiusZ * 2 + 3;
/*     */     
/* 180 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/* 181 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/* 182 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/* 183 */           vector3f.set(i, y, z);
/* 184 */           quaternionf.transform(vector3f);
/*     */           
/* 186 */           float rx = vector3f.x + offsetX;
/* 187 */           float ry = vector3f.y + offsetY;
/* 188 */           float rz = vector3f.z + offsetZ;
/*     */           
/* 190 */           float outer = rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ;
/* 191 */           float inner = rx * rx * invInnerRadiusSqX + rz * rz * invInnerRadiusSqZ;
/* 192 */           if (outer <= 1.0F && inner > 1.0F && Math.abs(ry) <= radiusY + 0.5F) {
/* 193 */             if (!hollow) {
/* 194 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/* 196 */               for (int j = 0; j < 18; j += 3) {
/* 197 */                 int nx = i + CARDINAL_OFFSETS[j];
/* 198 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/* 199 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/* 200 */                 vector3f.set(nx, ny, nz);
/* 201 */                 quaternionf.transform(vector3f);
/*     */                 
/* 203 */                 rx = vector3f.x + offsetX;
/* 204 */                 ry = vector3f.y + offsetY;
/* 205 */                 rz = vector3f.z + offsetZ;
/* 206 */                 if (rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ > 1.0F || rx * rx * invInnerRadiusSqX + rz * rz * invInnerRadiusSqZ <= 1.0F || 
/*     */                   
/* 208 */                   Math.abs(ry) > radiusY + 0.5F) {
/* 209 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/* 214 */           } else if (rx * rx * invExpandedRadiusSqX + rz * rz * invExpandedRadiusSqZ <= 1.0F && rx * rx * invContractedInnerRadiusSqX + rz * rz * invContractedInnerRadiusSqZ > 1.0F && 
/*     */             
/* 216 */             Math.abs(ry) <= radiusY + 0.5F + extra) {
/* 217 */             int index = (i + maxRadiusX + 1) * xIndexOffset + (y + maxRadiusY + 1) * yIndexOffset + z + maxRadiusZ + 1;
/* 218 */             float distance = distances[index];
/* 219 */             if (Float.isFinite(distance) && distance != 0.0F) {
/*     */ 
/*     */ 
/*     */               
/* 223 */               float terrainAmount = metaballRange / (metaballRange + distance * distance);
/* 224 */               if (terrainAmount >= 2.0F / (1 + metaballRange)) {
/*     */                 
/* 226 */                 float surfaceDistanceSq = 0.0F;
/*     */                 
/* 228 */                 if (outer > 1.0F) {
/* 229 */                   float xzDistance = RasterizationHelper.distancePointEllipse(radiusX + 0.5F, radiusZ + 0.5F, rx, rz, null);
/*     */                   
/* 231 */                   surfaceDistanceSq += xzDistance * xzDistance;
/* 232 */                 } else if (inner <= 1.0F) {
/* 233 */                   float xzDistance = RasterizationHelper.distancePointEllipse(radiusX + 0.5F - thickness, radiusZ + 0.5F - thickness, rx, rz, null);
/*     */ 
/*     */                   
/* 236 */                   surfaceDistanceSq += xzDistance * xzDistance;
/*     */                 } 
/*     */                 
/* 239 */                 float verticalDelta = Math.abs(ry) - radiusY + 0.5F;
/* 240 */                 if (verticalDelta > 0.0F) {
/* 241 */                   surfaceDistanceSq += verticalDelta * verticalDelta;
/*     */                 }
/*     */                 
/* 244 */                 float amount = metaballRange / (metaballRange + surfaceDistanceSq);
/*     */                 
/* 246 */                 if (terrainAmount + amount >= 1.0F + 2.0F / (1 + metaballRange))
/* 247 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block); 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\TubeRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */