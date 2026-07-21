/*     */ package com.moulberry.axiom.rasterization;
/*     */ 
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class TorusRasterization {
/*  14 */   private static final Quaternionf EMPTY_QUATERNION = new Quaternionf();
/*  15 */   private static final int[] CARDINAL_OFFSETS = new int[] { 0, 0, -1, 0, 0, 1, 0, -1, 0, 0, 1, 0, -1, 0, 0, 1, 0, 0 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void torus(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int diameterZ, boolean hollow, int ringHorizontal, int ringVertical, @Nullable Quaternionf quaternionf) {
/*  26 */     if (diameterX <= 0 || diameterZ <= 0)
/*  27 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/*  29 */     if (diameterX < ringHorizontal) diameterX = ringHorizontal; 
/*  30 */     if (diameterZ < ringHorizontal) diameterZ = ringHorizontal;
/*     */     
/*  32 */     float radiusX = (diameterX - 1) / 2.0F;
/*  33 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/*  35 */     float ringRadiusV = (ringVertical - 1) / 2.0F;
/*     */     
/*  37 */     int ceilRadiusX = (int)Math.ceil(radiusX);
/*  38 */     int ceilRingRadiusV = (int)Math.ceil(ringRadiusV);
/*  39 */     int ceilRadiusZ = (int)Math.ceil(radiusZ);
/*     */     
/*  41 */     int maxRadiusX = 0;
/*  42 */     int maxRadiusY = 0;
/*  43 */     int maxRadiusZ = 0;
/*     */     
/*  45 */     Vector3f vector3f = new Vector3f();
/*  46 */     for (int x = -1; x <= 1; x += 2) {
/*  47 */       for (int y = -1; y <= 1; y += 2) {
/*  48 */         for (int z = -1; z <= 1; z += 2) {
/*  49 */           vector3f.set((ceilRadiusX * x), (ceilRingRadiusV * y), (ceilRadiusZ * z));
/*  50 */           quaternionf.transformInverse(vector3f);
/*  51 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/*  52 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/*  53 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  58 */     float majorRadius = Math.min(radiusX, radiusZ) + 0.5F - ringHorizontal / 2.0F;
/*  59 */     float invRingVerticalSq = RasterizationHelper.calcInvRadiusSq(ringRadiusV);
/*     */     
/*  61 */     int centerX = center.method_10263();
/*  62 */     int centerY = center.method_10264();
/*  63 */     int centerZ = center.method_10260();
/*  64 */     float offsetX = -(radiusX % 1.0F);
/*  65 */     float offsetY = -(ringRadiusV % 1.0F);
/*  66 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  68 */     float subX = radiusX - radiusZ;
/*  69 */     float subZ = radiusZ - radiusX;
/*     */     
/*  71 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/*  72 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*  73 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  74 */           vector3f.set(i, y, z);
/*  75 */           quaternionf.transform(vector3f);
/*     */           
/*  77 */           float rx = vector3f.x + offsetX;
/*  78 */           float ry = vector3f.y + offsetY;
/*  79 */           float rz = vector3f.z + offsetZ;
/*     */           
/*  81 */           if (Math.abs(rx) < subX) {
/*  82 */             rx = 0.0F;
/*  83 */           } else if (subX > 0.0F) {
/*  84 */             rx -= Math.copySign(subX, rx);
/*     */           } 
/*  86 */           if (Math.abs(rz) < subZ) {
/*  87 */             rz = 0.0F;
/*  88 */           } else if (subZ > 0.0F) {
/*  89 */             rz -= Math.copySign(subZ, rz);
/*     */           } 
/*     */           
/*  92 */           float majorDistance = (float)Math.sqrt((rx * rx + rz * rz)) - majorRadius;
/*  93 */           float majorDistanceSq = majorDistance * majorDistance;
/*     */           
/*  95 */           if (majorDistanceSq / (ringHorizontal * ringHorizontal) / 4.0F + ry * ry * invRingVerticalSq <= 1.0F)
/*     */           {
/*  97 */             if (!hollow) {
/*  98 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/* 100 */               for (int j = 0; j < 18; j += 3) {
/* 101 */                 int nx = i + CARDINAL_OFFSETS[j];
/* 102 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/* 103 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/* 104 */                 vector3f.set(nx, ny, nz);
/* 105 */                 quaternionf.transform(vector3f);
/*     */                 
/* 107 */                 rx = vector3f.x + offsetX;
/* 108 */                 ry = vector3f.y + offsetY;
/* 109 */                 rz = vector3f.z + offsetZ;
/*     */                 
/* 111 */                 if (Math.abs(rx) < subX) {
/* 112 */                   rx = 0.0F;
/* 113 */                 } else if (subX > 0.0F) {
/* 114 */                   rx -= Math.copySign(subX, rx);
/*     */                 } 
/* 116 */                 if (Math.abs(rz) < subZ) {
/* 117 */                   rz = 0.0F;
/* 118 */                 } else if (subZ > 0.0F) {
/* 119 */                   rz -= Math.copySign(subZ, rz);
/*     */                 } 
/*     */                 
/* 122 */                 majorDistance = (float)Math.sqrt((rx * rx + rz * rz)) - majorRadius;
/* 123 */                 majorDistanceSq = majorDistance * majorDistance;
/*     */                 
/* 125 */                 if (majorDistanceSq / (ringHorizontal * ringHorizontal) / 4.0F + ry * ry * invRingVerticalSq > 1.0F) {
/* 126 */                   region.addBlock(i + centerX, y + centerY, z + centerZ, block);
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
/*     */   public static void torusMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int diameterZ, boolean hollow, int ringHorizontal, int ringVertical, @Nullable Quaternionf quaternionf) {
/* 139 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 141 */     if (metaballRange <= 1 || level == null) {
/* 142 */       torus(region, block, center, diameterX, diameterZ, hollow, ringHorizontal, ringVertical, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 146 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 148 */     if (quaternionf == null) quaternionf = EMPTY_QUATERNION; 
/* 149 */     Quaternionf quaternionFinal = quaternionf;
/*     */     
/* 151 */     if (diameterX < ringHorizontal) diameterX = ringHorizontal; 
/* 152 */     if (diameterZ < ringHorizontal) diameterZ = ringHorizontal;
/*     */     
/* 154 */     float radiusX = (diameterX - 1) / 2.0F;
/* 155 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 157 */     float ringRadiusV = (ringVertical - 1) / 2.0F;
/*     */     
/* 159 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 160 */     int ceilRingRadiusV = (int)Math.ceil((ringRadiusV + extra));
/* 161 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 163 */     int maxRadiusX = 0;
/* 164 */     int maxRadiusY = 0;
/* 165 */     int maxRadiusZ = 0;
/*     */     
/* 167 */     Vector3f vector3f = new Vector3f();
/* 168 */     for (int x = -1; x <= 1; x += 2) {
/* 169 */       for (int y = -1; y <= 1; y += 2) {
/* 170 */         for (int z = -1; z <= 1; z += 2) {
/* 171 */           vector3f.set((ceilRadiusX * x), (ceilRingRadiusV * y), (ceilRadiusZ * z));
/* 172 */           quaternionf.transformInverse(vector3f);
/* 173 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 174 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 175 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 180 */     float majorRadius = Math.min(radiusX, radiusZ) + 0.5F - ringHorizontal / 2.0F;
/* 181 */     float invRingVerticalSq = RasterizationHelper.calcInvRadiusSq(ringRadiusV);
/*     */     
/* 183 */     float offsetX = -(radiusX % 1.0F);
/* 184 */     float offsetY = -(ringRadiusV % 1.0F);
/* 185 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 187 */     float subX = radiusX - radiusZ;
/* 188 */     float subZ = radiusZ - radiusX;
/*     */     
/* 190 */     RasterizationHelper.metaball((class_1937)level, region, metaballRange, block, center, maxRadiusX, maxRadiusY, maxRadiusZ, (x, y, z) -> {
/*     */           vector3f.set(x, y, z);
/*     */           quaternionFinal.transform(vector3f);
/*     */           float rx = vector3f.x + offsetX;
/*     */           float ry = vector3f.y + offsetY;
/*     */           float rz = vector3f.z + offsetZ;
/*     */           if (Math.abs(rx) < subX) {
/*     */             rx = 0.0F;
/*     */           } else if (subX > 0.0F) {
/*     */             rx -= Math.copySign(subX, rx);
/*     */           } 
/*     */           if (Math.abs(rz) < subZ) {
/*     */             rz = 0.0F;
/*     */           } else if (subZ > 0.0F) {
/*     */             rz -= Math.copySign(subZ, rz);
/*     */           } 
/*     */           float majorDistance = (float)Math.sqrt((rx * rx + rz * rz)) - majorRadius;
/*     */           float majorDistanceSq = majorDistance * majorDistance;
/*     */           if (majorDistanceSq / (ringHorizontal * ringHorizontal) / 4.0F + ry * ry * invRingVerticalSq > 1.0F)
/*     */             return false; 
/*     */           if (!hollow)
/*     */             return true; 
/*     */           for (int i = 0; i < 18; i += 3) {
/*     */             int nx = x + CARDINAL_OFFSETS[i];
/*     */             int ny = y + CARDINAL_OFFSETS[i + 1];
/*     */             int nz = z + CARDINAL_OFFSETS[i + 2];
/*     */             vector3f.set(nx, ny, nz);
/*     */             quaternionFinal.transform(vector3f);
/*     */             rx = vector3f.x + offsetX;
/*     */             ry = vector3f.y + offsetY;
/*     */             rz = vector3f.z + offsetZ;
/*     */             if (Math.abs(rx) < subX) {
/*     */               rx = 0.0F;
/*     */             } else if (subX > 0.0F) {
/*     */               rx -= Math.copySign(subX, rx);
/*     */             } 
/*     */             if (Math.abs(rz) < subZ) {
/*     */               rz = 0.0F;
/*     */             } else if (subZ > 0.0F) {
/*     */               rz -= Math.copySign(subZ, rz);
/*     */             } 
/*     */             majorDistance = (float)Math.sqrt((rx * rx + rz * rz)) - majorRadius;
/*     */             majorDistanceSq = majorDistance * majorDistance;
/*     */             if (majorDistanceSq / (ringHorizontal * ringHorizontal) / 4.0F + ry * ry * invRingVerticalSq > 1.0F)
/*     */               return true; 
/*     */           } 
/*     */           return false;
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\TorusRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */