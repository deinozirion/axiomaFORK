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
/*     */ public class CuboidRasterization {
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
/*     */   public static void cuboid(ChunkedBlockRegion region, class_2680 block, class_2338 center, int widthX, int widthY, int widthZ, boolean hollow, @Nullable Quaternionf quaternionf) {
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
/*  71 */           if (Math.abs(rx) <= radiusX && Math.abs(ry) <= radiusY && Math.abs(rz) <= radiusZ) {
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
/*  85 */                 if (Math.abs(rx) > radiusX || Math.abs(ry) > radiusY || Math.abs(rz) > radiusZ) {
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
/*     */   public static void cuboidMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int widthX, int widthY, int widthZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/* 100 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 102 */     if (metaballRange <= 1 || level == null) {
/* 103 */       cuboid(region, block, center, widthX, widthY, widthZ, hollow, quaternionf);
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
/* 137 */     int centerX = center.method_10263();
/* 138 */     int centerY = center.method_10264();
/* 139 */     int centerZ = center.method_10260();
/* 140 */     float offsetX = -(radiusX % 1.0F);
/* 141 */     float offsetY = -(radiusY % 1.0F);
/* 142 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 144 */     float[] distances = TerrainDistanceField.calculateChamferEuclidean((class_1937)level, centerX - maxRadiusX, centerY - maxRadiusY, centerZ - maxRadiusZ, centerX + maxRadiusX, centerY + maxRadiusY, centerZ + maxRadiusZ);
/*     */ 
/*     */ 
/*     */     
/* 148 */     int xIndexOffset = (maxRadiusY * 2 + 3) * (maxRadiusZ * 2 + 3);
/* 149 */     int yIndexOffset = maxRadiusZ * 2 + 3;
/*     */     
/* 151 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/* 152 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/* 153 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/* 154 */           vector3f.set(i, y, z);
/* 155 */           quaternionf.transform(vector3f);
/*     */           
/* 157 */           float rx = vector3f.x + offsetX;
/* 158 */           float ry = vector3f.y + offsetY;
/* 159 */           float rz = vector3f.z + offsetZ;
/*     */           
/* 161 */           if (Math.abs(rx) <= radiusX && Math.abs(ry) <= radiusY && Math.abs(rz) <= radiusZ) {
/* 162 */             if (!hollow) {
/* 163 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/* 165 */               for (int j = 0; j < 18; j += 3) {
/* 166 */                 int nx = i + CARDINAL_OFFSETS[j];
/* 167 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/* 168 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/* 169 */                 vector3f.set(nx, ny, nz);
/* 170 */                 quaternionf.transform(vector3f);
/*     */                 
/* 172 */                 rx = vector3f.x + offsetX;
/* 173 */                 ry = vector3f.y + offsetY;
/* 174 */                 rz = vector3f.z + offsetZ;
/* 175 */                 if (Math.abs(rx) > radiusX || Math.abs(ry) > radiusY || Math.abs(rz) > radiusZ) {
/* 176 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } else {
/* 182 */             int index = (i + maxRadiusX + 1) * xIndexOffset + (y + maxRadiusY + 1) * yIndexOffset + z + maxRadiusZ + 1;
/* 183 */             float distance = distances[index];
/* 184 */             if (Float.isFinite(distance) && distance != 0.0F) {
/*     */ 
/*     */ 
/*     */               
/* 188 */               float terrainAmount = metaballRange / (metaballRange + distance * distance) - 1.0F / (1 + metaballRange);
/*     */               
/* 190 */               float sx = Math.min(radiusX, Math.max(-radiusX, rx)) - rx;
/* 191 */               float sy = Math.min(radiusY, Math.max(-radiusY, ry)) - ry;
/* 192 */               float sz = Math.min(radiusZ, Math.max(-radiusZ, rz)) - rz;
/*     */               
/* 194 */               float surfaceDistanceSq = sx * sx + sy * sy + sz * sz;
/*     */               
/* 196 */               float amount = metaballRange / (metaballRange + surfaceDistanceSq) - 1.0F / (1 + metaballRange);
/*     */               
/* 198 */               if (terrainAmount + amount >= 1.0F)
/* 199 */                 region.addBlock(i + centerX, y + centerY, z + centerZ, block); 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\CuboidRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */