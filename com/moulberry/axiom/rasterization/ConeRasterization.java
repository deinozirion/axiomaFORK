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
/*     */ import org.joml.Intersectionf;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector2f;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class ConeRasterization {
/*  17 */   private static final Quaternionf EMPTY_QUATERNION = new Quaternionf();
/*  18 */   private static final int[] CARDINAL_OFFSETS = new int[] { 0, 0, -1, 0, 0, 1, 0, -1, 0, 0, 1, 0, -1, 0, 0, 1, 0, 0 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void cone(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int height, int diameterZ, boolean hollow, float rounding, @Nullable Quaternionf quaternionf) {
/*  29 */     if (diameterX <= 0 || height <= 0 || diameterZ <= 0)
/*  30 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/*  32 */     int centerX = center.method_10263();
/*  33 */     int centerY = center.method_10264();
/*  34 */     int centerZ = center.method_10260();
/*     */     
/*  36 */     float radiusX = (diameterX - 1) / 2.0F;
/*  37 */     float radiusY = (height - 1) / 2.0F;
/*  38 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/*  40 */     int ceilRadiusX = (int)Math.ceil(radiusX);
/*  41 */     int ceilRadiusY = (int)Math.ceil(radiusY);
/*  42 */     int ceilRadiusZ = (int)Math.ceil(radiusZ);
/*     */     
/*  44 */     int maxRadiusX = 0;
/*  45 */     int maxRadiusY = 0;
/*  46 */     int maxRadiusZ = 0;
/*     */     
/*  48 */     Vector3f vector3f = new Vector3f();
/*  49 */     for (int x = -1; x <= 1; x += 2) {
/*  50 */       for (int y = -1; y <= 1; y += 2) {
/*  51 */         for (int z = -1; z <= 1; z += 2) {
/*  52 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/*  53 */           quaternionf.transformInverse(vector3f);
/*  54 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/*  55 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/*  56 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  61 */     float invRadiusSqX = 1.0F / (radiusX + 0.5F) * (radiusX + 0.5F);
/*  62 */     float invRadiusSqZ = 1.0F / (radiusZ + 0.5F) * (radiusZ + 0.5F);
/*  63 */     if (!Float.isFinite(invRadiusSqX)) invRadiusSqX = Float.MAX_VALUE; 
/*  64 */     if (!Float.isFinite(invRadiusSqZ)) invRadiusSqZ = Float.MAX_VALUE;
/*     */     
/*  66 */     float offsetX = -(radiusX % 1.0F);
/*  67 */     float offsetY = -(radiusY % 1.0F);
/*  68 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  70 */     float s = 2.0F;
/*  71 */     float mNumer = rounding * rounding * 12.0F;
/*  72 */     float mDenom = 8.0F;
/*  73 */     float m = (float)Math.sqrt((mNumer / mDenom));
/*  74 */     float v = rounding * 2.0F - 2.0F + (float)Math.sqrt((2.0F * m * m - 2.0F * rounding * rounding));
/*  75 */     v = v * (radiusY + 0.5F) + radiusY + 0.5F;
/*  76 */     float ellipsoidRadiusY = height / 2.0F * (float)Math.sqrt(2.0D) - 0.5F;
/*  77 */     float ellipsoidInvRadiusSqY = RasterizationHelper.calcInvRadiusSq(ellipsoidRadiusY);
/*     */     
/*  79 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/*  80 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*  81 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  82 */           vector3f.set(i, y, z);
/*  83 */           quaternionf.transform(vector3f);
/*     */           
/*  85 */           float rx = vector3f.x + offsetX;
/*  86 */           float ry = vector3f.y + offsetY;
/*  87 */           float rz = vector3f.z + offsetZ;
/*  88 */           float h2 = radiusY - ry + 1.0F;
/*     */           
/*  90 */           if ((rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ) * height * height <= h2 * h2 && Math.abs(ry) <= radiusY)
/*     */           {
/*  92 */             if (rounding * height <= h2 || 
/*  93 */               rx * rx * invRadiusSqX + (ry + v) * (ry + v) * ellipsoidInvRadiusSqY + rz * rz * invRadiusSqZ <= m * m)
/*     */             {
/*     */ 
/*     */ 
/*     */               
/*  98 */               if (!hollow) {
/*  99 */                 region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */               } else {
/* 101 */                 for (int j = 0; j < 18; j += 3) {
/* 102 */                   int nx = i + CARDINAL_OFFSETS[j];
/* 103 */                   int ny = y + CARDINAL_OFFSETS[j + 1];
/* 104 */                   int nz = z + CARDINAL_OFFSETS[j + 2];
/* 105 */                   vector3f.set(nx, ny, nz);
/* 106 */                   quaternionf.transform(vector3f);
/*     */                   
/* 108 */                   rx = vector3f.x + offsetX;
/* 109 */                   ry = vector3f.y + offsetY;
/* 110 */                   rz = vector3f.z + offsetZ;
/* 111 */                   h2 = radiusY - ry + 1.0F;
/*     */                   
/* 113 */                   if ((rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ) * height * height > h2 * h2 || Math.abs(ry) > radiusY) {
/* 114 */                     region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                   
/* 119 */                   if (rounding * height > h2 && 
/* 120 */                     rx * rx * invRadiusSqX + (ry + v) * (ry + v) * ellipsoidInvRadiusSqY + rz * rz * invRadiusSqZ > m * m) {
/* 121 */                     region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                     break;
/*     */                   } 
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
/*     */   public static void coneMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int height, int diameterZ, boolean hollow, float rounding, @Nullable Quaternionf quaternionf) {
/* 136 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 138 */     if (metaballRange <= 1 || level == null) {
/* 139 */       cone(region, block, center, diameterX, height, diameterZ, hollow, 0.0F, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 143 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 145 */     if (diameterX <= 0 || height <= 0 || diameterZ <= 0)
/* 146 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/* 148 */     float radiusX = (diameterX - 1) / 2.0F;
/* 149 */     float radiusY = (height - 1) / 2.0F;
/* 150 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 152 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 153 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 154 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 156 */     int maxRadiusX = 0;
/* 157 */     int maxRadiusY = 0;
/* 158 */     int maxRadiusZ = 0;
/*     */     
/* 160 */     Vector3f vector3f = new Vector3f();
/* 161 */     for (int x = -1; x <= 1; x += 2) {
/* 162 */       for (int y = -1; y <= 1; y += 2) {
/* 163 */         for (int z = -1; z <= 1; z += 2) {
/* 164 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 165 */           quaternionf.transformInverse(vector3f);
/* 166 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 167 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 168 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 173 */     float invRadiusSqX = RasterizationHelper.calcInvRadiusSq(radiusX);
/* 174 */     float invRadiusSqZ = RasterizationHelper.calcInvRadiusSq(radiusZ);
/*     */     
/* 176 */     float invExpandedRadiusSqX = 1.0F / (radiusX + extra + 0.5F) * (radiusX + extra + 0.5F);
/* 177 */     float invExpandedRadiusSqZ = 1.0F / (radiusZ + extra + 0.5F) * (radiusZ + extra + 0.5F);
/* 178 */     if (!Float.isFinite(invExpandedRadiusSqX)) invExpandedRadiusSqX = Float.MAX_VALUE; 
/* 179 */     if (!Float.isFinite(invExpandedRadiusSqZ)) invExpandedRadiusSqZ = Float.MAX_VALUE;
/*     */     
/* 181 */     int centerX = center.method_10263();
/* 182 */     int centerY = center.method_10264();
/* 183 */     int centerZ = center.method_10260();
/* 184 */     float offsetX = -(radiusX % 1.0F);
/* 185 */     float offsetY = -(radiusY % 1.0F);
/* 186 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 188 */     float s = 2.0F;
/* 189 */     float mNumer = rounding * rounding * 12.0F;
/* 190 */     float mDenom = 8.0F;
/* 191 */     float m = (float)Math.sqrt((mNumer / mDenom));
/* 192 */     float v = rounding * 2.0F - 2.0F + (float)Math.sqrt((2.0F * m * m - 2.0F * rounding * rounding));
/* 193 */     v = v * (radiusY + 0.5F) + radiusY + 0.5F;
/* 194 */     float ellipsoidRadiusY = height / 2.0F * (float)Math.sqrt(2.0D) - 0.5F;
/* 195 */     float ellipsoidInvRadiusSqY = RasterizationHelper.calcInvRadiusSq(ellipsoidRadiusY);
/*     */     
/* 197 */     float[] distances = TerrainDistanceField.calculateChamferEuclidean((class_1937)level, centerX - maxRadiusX, centerY - maxRadiusY, centerZ - maxRadiusZ, centerX + maxRadiusX, centerY + maxRadiusY, centerZ + maxRadiusZ);
/*     */ 
/*     */ 
/*     */     
/* 201 */     int xIndexOffset = (maxRadiusY * 2 + 3) * (maxRadiusZ * 2 + 3);
/* 202 */     int yIndexOffset = maxRadiusZ * 2 + 3;
/*     */     
/* 204 */     Vector2f intersectionPos = new Vector2f();
/*     */     
/* 206 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/* 207 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/* 208 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/* 209 */           vector3f.set(i, y, z);
/* 210 */           quaternionf.transform(vector3f);
/*     */           
/* 212 */           float rx = vector3f.x + offsetX;
/* 213 */           float ry = vector3f.y + offsetY;
/* 214 */           float rz = vector3f.z + offsetZ;
/* 215 */           float h2 = radiusY - ry + 1.0F;
/*     */           
/* 217 */           float surface = rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ;
/*     */           
/* 219 */           boolean insideShape = (surface * height * height <= h2 * h2 && Math.abs(ry) <= radiusY + 0.5F);
/*     */ 
/*     */           
/* 222 */           if (insideShape && rounding * height > h2 && 
/* 223 */             rx * rx * invRadiusSqX + (ry + v) * (ry + v) * ellipsoidInvRadiusSqY + rz * rz * invRadiusSqZ > m * m) {
/* 224 */             insideShape = false;
/*     */           }
/*     */ 
/*     */           
/* 228 */           if (insideShape) {
/* 229 */             if (!hollow) {
/* 230 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/* 232 */               for (int j = 0; j < 18; j += 3) {
/* 233 */                 int nx = i + CARDINAL_OFFSETS[j];
/* 234 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/* 235 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/* 236 */                 vector3f.set(nx, ny, nz);
/* 237 */                 quaternionf.transform(vector3f);
/*     */                 
/* 239 */                 rx = vector3f.x + offsetX;
/* 240 */                 ry = vector3f.y + offsetY;
/* 241 */                 rz = vector3f.z + offsetZ;
/* 242 */                 h2 = radiusY - ry + 1.0F;
/* 243 */                 if ((rx * rx * invRadiusSqX + rz * rz * invRadiusSqZ) * height * height > h2 * h2 || Math.abs(ry) > radiusY + 0.5F) {
/* 244 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */                 
/* 249 */                 if (rounding * height > h2 && 
/* 250 */                   rx * rx * invRadiusSqX + (ry + v) * (ry + v) * ellipsoidInvRadiusSqY + rz * rz * invRadiusSqZ > m * m) {
/* 251 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/* 257 */           } else if (rx * rx * invExpandedRadiusSqX + rz * rz * invExpandedRadiusSqZ <= 1.0F && Math.abs(ry) <= radiusY + 0.5F + extra) {
/* 258 */             int index = (i + maxRadiusX + 1) * xIndexOffset + (y + maxRadiusY + 1) * yIndexOffset + z + maxRadiusZ + 1;
/* 259 */             float distance = distances[index];
/* 260 */             if (Float.isFinite(distance) && distance != 0.0F) {
/*     */ 
/*     */ 
/*     */               
/* 264 */               float surfaceDistanceSq, terrainAmount = metaballRange / (metaballRange + distance * distance) - 1.0F / (1 + metaballRange);
/*     */ 
/*     */               
/* 267 */               if (surface < 1.0E-5D) {
/* 268 */                 if (ry < -radiusY - 0.5F) {
/* 269 */                   float verticalDelta = -radiusY - 0.5F - ry;
/* 270 */                   surfaceDistanceSq = verticalDelta * verticalDelta;
/*     */                 } else {
/* 272 */                   float surfaceDistance = RasterizationHelper.distancePointEllipsoid((radiusX + 0.5F) * m, (ellipsoidRadiusY + 0.5F) * m, (radiusZ + 0.5F) * m, rx, ry + v, rz, null);
/*     */ 
/*     */                   
/* 275 */                   surfaceDistanceSq = surfaceDistance * surfaceDistance;
/*     */                 } 
/* 277 */               } else if (ry < -(radiusY + 0.5F)) {
/* 278 */                 surfaceDistanceSq = 0.0F;
/*     */                 
/* 280 */                 if (surface > 1.0F) {
/* 281 */                   float edgeDistance = RasterizationHelper.distancePointEllipse(radiusX + 0.5F, radiusZ + 0.5F, rx, rz, null);
/*     */                   
/* 283 */                   surfaceDistanceSq += edgeDistance * edgeDistance;
/*     */                 } 
/*     */                 
/* 286 */                 float verticalDelta = Math.abs(ry) - radiusY + 0.5F;
/* 287 */                 surfaceDistanceSq += verticalDelta * verticalDelta;
/*     */               } else {
/* 289 */                 float factor = h2 / height;
/* 290 */                 if (factor > 1.0F) factor = 1.0F; 
/* 291 */                 if (factor < 0.01F) factor = 0.01F;
/*     */                 
/* 293 */                 RasterizationHelper.distancePointEllipse((radiusX + 0.5F) * factor, (radiusZ + 0.5F) * factor, rx, rz, intersectionPos);
/*     */ 
/*     */                 
/* 296 */                 Vector3f point = Intersectionf.findClosestPointOnLineSegment(0.0F, radiusY + 0.5F, 0.0F, intersectionPos.x / factor, -radiusY - 0.5F, intersectionPos.y / factor, rx, ry, rz, new Vector3f());
/*     */ 
/*     */ 
/*     */                 
/* 300 */                 if (rounding * height > radiusY - point.y + 1.0F) {
/*     */                   
/* 302 */                   float surfaceDistance = RasterizationHelper.distancePointEllipsoid((radiusX + 0.5F) * m, (ellipsoidRadiusY + 0.5F) * m, (radiusZ + 0.5F) * m, rx, ry + v, rz, null);
/*     */ 
/*     */ 
/*     */                   
/* 306 */                   surfaceDistanceSq = surfaceDistance * surfaceDistance;
/*     */                 } else {
/* 308 */                   float dx = rx - point.x;
/* 309 */                   float dy = ry - point.y;
/* 310 */                   float dz = rz - point.z;
/* 311 */                   surfaceDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */                 } 
/*     */               } 
/*     */               
/* 315 */               float amount = metaballRange / (metaballRange + surfaceDistanceSq) - 1.0F / (1 + metaballRange);
/*     */               
/* 317 */               if (terrainAmount + amount >= 1.0F)
/* 318 */                 region.addBlock(i + centerX, y + centerY, z + centerZ, block); 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\ConeRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */