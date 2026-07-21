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
/*     */ public class OctahedronRasterization {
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
/*     */   public static void octahedron(ChunkedBlockRegion region, class_2680 block, class_2338 center, int widthX, int widthY, int widthZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/*  27 */     if (widthX <= 0 || widthY <= 0 || widthZ <= 0)
/*  28 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/*  30 */     float radiusX = (widthX - 1) / 2.0F;
/*  31 */     float radiusY = (widthY - 1) / 2.0F;
/*  32 */     float radiusZ = (widthZ - 1) / 2.0F;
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
/*  55 */     int centerX = center.method_10263();
/*  56 */     int centerY = center.method_10264();
/*  57 */     int centerZ = center.method_10260();
/*  58 */     float offsetX = -(radiusX % 1.0F);
/*  59 */     float offsetY = -(radiusY % 1.0F);
/*  60 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  62 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/*  63 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*  64 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  65 */           vector3f.set(i, y, z);
/*  66 */           quaternionf.transform(vector3f);
/*     */           
/*  68 */           float rx = vector3f.x + offsetX;
/*  69 */           float ry = vector3f.y + offsetY;
/*  70 */           float rz = vector3f.z + offsetZ;
/*  71 */           if (Math.abs(rx) * radiusY * radiusZ + Math.abs(ry) * radiusX * radiusZ + Math.abs(rz) * radiusX * radiusY <= radiusX * radiusY * radiusZ) {
/*  72 */             if (!hollow) {
/*  73 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/*  75 */               for (int j = 0; j < 18; j += 3) {
/*  76 */                 int nx = i + CARDINAL_OFFSETS[j];
/*  77 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/*  78 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/*  79 */                 vector3f.set(nx, ny, nz);
/*  80 */                 quaternionf.transform(vector3f);
/*     */                 
/*  82 */                 rx = vector3f.x + offsetX;
/*  83 */                 ry = vector3f.y + offsetY;
/*  84 */                 rz = vector3f.z + offsetZ;
/*  85 */                 if (Math.abs(rx) * radiusY * radiusZ + Math.abs(ry) * radiusX * radiusZ + Math.abs(rz) * radiusX * radiusY > radiusX * radiusY * radiusZ) {
/*  86 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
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
/*     */   public static void octahedronMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int widthX, int widthY, int widthZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/* 100 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 102 */     if (metaballRange <= 1 || level == null) {
/* 103 */       octahedron(region, block, center, widthX, widthY, widthZ, hollow, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 107 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 109 */     if (widthX <= 0 || widthY <= 0 || widthZ <= 0)
/* 110 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/* 112 */     float radiusX = (widthX - 1) / 2.0F;
/* 113 */     float radiusY = (widthY - 1) / 2.0F;
/* 114 */     float radiusZ = (widthZ - 1) / 2.0F;
/*     */     
/* 116 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 117 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 118 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 120 */     int maxRadiusX = 0;
/* 121 */     int maxRadiusY = 0;
/* 122 */     int maxRadiusZ = 0;
/*     */     
/* 124 */     Vector3f vector3f = new Vector3f();
/* 125 */     for (int x = -1; x <= 1; x += 2) {
/* 126 */       for (int y = -1; y <= 1; y += 2) {
/* 127 */         for (int z = -1; z <= 1; z += 2) {
/* 128 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 129 */           quaternionf.transformInverse(vector3f);
/* 130 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 131 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 132 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 137 */     float invRadiusX = 1.0F / radiusX;
/* 138 */     float invRadiusY = 1.0F / radiusY;
/* 139 */     float invRadiusZ = 1.0F / radiusZ;
/*     */     
/* 141 */     float expandedRadiusX = radiusX + extra;
/* 142 */     float expandedRadiusY = radiusY + extra;
/* 143 */     float expandedRadiusZ = radiusZ + extra;
/*     */     
/* 145 */     int centerX = center.method_10263();
/* 146 */     int centerY = center.method_10264();
/* 147 */     int centerZ = center.method_10260();
/* 148 */     float offsetX = -(radiusX % 1.0F);
/* 149 */     float offsetY = -(radiusY % 1.0F);
/* 150 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 152 */     float[] distances = TerrainDistanceField.calculateChamferEuclidean((class_1937)level, centerX - maxRadiusX, centerY - maxRadiusY, centerZ - maxRadiusZ, centerX + maxRadiusX, centerY + maxRadiusY, centerZ + maxRadiusZ);
/*     */ 
/*     */ 
/*     */     
/* 156 */     int xIndexOffset = (maxRadiusY * 2 + 3) * (maxRadiusZ * 2 + 3);
/* 157 */     int yIndexOffset = maxRadiusZ * 2 + 3;
/*     */     
/* 159 */     float normalLength = (float)Math.sqrt((invRadiusX * invRadiusX + invRadiusY * invRadiusY + invRadiusZ * invRadiusZ));
/* 160 */     float normalX = invRadiusX / normalLength;
/* 161 */     float normalY = invRadiusY / normalLength;
/* 162 */     float normalZ = invRadiusZ / normalLength;
/*     */     
/* 164 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/* 165 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/* 166 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/* 167 */           vector3f.set(i, y, z);
/* 168 */           quaternionf.transform(vector3f);
/*     */           
/* 170 */           float rx = vector3f.x + offsetX;
/* 171 */           float ry = vector3f.y + offsetY;
/* 172 */           float rz = vector3f.z + offsetZ;
/*     */           
/* 174 */           if (Math.abs(rx) * radiusY * radiusZ + Math.abs(ry) * radiusX * radiusZ + Math.abs(rz) * radiusX * radiusY <= radiusX * radiusY * radiusZ) {
/* 175 */             if (!hollow) {
/* 176 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/* 178 */               for (int j = 0; j < 18; j += 3) {
/* 179 */                 int nx = i + CARDINAL_OFFSETS[j];
/* 180 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/* 181 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/* 182 */                 vector3f.set(nx, ny, nz);
/* 183 */                 quaternionf.transform(vector3f);
/*     */                 
/* 185 */                 rx = vector3f.x + offsetX;
/* 186 */                 ry = vector3f.y + offsetY;
/* 187 */                 rz = vector3f.z + offsetZ;
/* 188 */                 if (Math.abs(rx) * radiusY * radiusZ + Math.abs(ry) * radiusX * radiusZ + Math.abs(rz) * radiusX * radiusY > radiusX * radiusY * radiusZ) {
/* 189 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/* 194 */           } else if (Math.abs(rx) * expandedRadiusY * expandedRadiusZ + Math.abs(ry) * expandedRadiusX * expandedRadiusZ + 
/* 195 */             Math.abs(rz) * expandedRadiusX * expandedRadiusY <= expandedRadiusX * expandedRadiusY * expandedRadiusZ) {
/* 196 */             int index = (i + maxRadiusX + 1) * xIndexOffset + (y + maxRadiusY + 1) * yIndexOffset + z + maxRadiusZ + 1;
/* 197 */             float distance = distances[index];
/* 198 */             if (Float.isFinite(distance) && distance != 0.0F) {
/*     */ 
/*     */ 
/*     */               
/* 202 */               float terrainAmount = metaballRange / (metaballRange + distance * distance) - 1.0F / (1 + metaballRange);
/*     */               
/* 204 */               float top = invRadiusX * Math.abs(rx) + invRadiusY * Math.abs(ry) + invRadiusZ * Math.abs(rz) - 1.0F;
/* 205 */               float planeDistance = top / normalLength;
/*     */               
/* 207 */               float planeX = Math.abs(rx) - normalX * planeDistance;
/* 208 */               float planeY = Math.abs(ry) - normalY * planeDistance;
/* 209 */               float planeZ = Math.abs(rz) - normalZ * planeDistance;
/*     */ 
/*     */               
/* 212 */               if (planeX < 0.0F) {
/* 213 */                 planeY += planeX * 0.5F * radiusY / radiusX;
/* 214 */                 if (planeY < 0.0F) {
/* 215 */                   planeZ = radiusZ;
/* 216 */                   planeY = 0.0F;
/*     */                 } else {
/* 218 */                   planeZ += planeX * 0.5F * radiusZ / radiusX;
/* 219 */                   if (planeZ < 0.0F) {
/* 220 */                     planeY = radiusY;
/* 221 */                     planeZ = 0.0F;
/*     */                   } 
/*     */                 } 
/* 224 */                 planeX = 0.0F;
/* 225 */               } else if (planeY < 0.0F) {
/* 226 */                 planeX += planeY * 0.5F * radiusX / radiusY;
/* 227 */                 if (planeX < 0.0F) {
/* 228 */                   planeZ = radiusZ;
/* 229 */                   planeX = 0.0F;
/*     */                 } else {
/* 231 */                   planeZ += planeY * 0.5F * radiusZ / radiusY;
/* 232 */                   if (planeZ < 0.0F) {
/* 233 */                     planeX = radiusX;
/* 234 */                     planeZ = 0.0F;
/*     */                   } 
/*     */                 } 
/* 237 */                 planeY = 0.0F;
/* 238 */               } else if (planeZ < 0.0F) {
/* 239 */                 planeX += planeZ * 0.5F * radiusX / radiusZ;
/* 240 */                 if (planeX < 0.0F) {
/* 241 */                   planeY = radiusY;
/* 242 */                   planeX = 0.0F;
/*     */                 } else {
/* 244 */                   planeY += planeZ * 0.5F * radiusY / radiusZ;
/* 245 */                   if (planeY < 0.0F) {
/* 246 */                     planeX = radiusX;
/* 247 */                     planeY = 0.0F;
/*     */                   } 
/*     */                 } 
/* 250 */                 planeZ = 0.0F;
/*     */               } 
/*     */               
/* 253 */               float dx = planeX - Math.abs(rx);
/* 254 */               float dy = planeY - Math.abs(ry);
/* 255 */               float dz = planeZ - Math.abs(rz);
/*     */               
/* 257 */               float surfaceDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */               
/* 259 */               float amount = metaballRange / (metaballRange + surfaceDistanceSq) - 1.0F / (1 + metaballRange);
/*     */               
/* 261 */               if (terrainAmount + amount >= 1.0F)
/* 262 */                 region.addBlock(i + centerX, y + centerY, z + centerZ, block); 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\OctahedronRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */