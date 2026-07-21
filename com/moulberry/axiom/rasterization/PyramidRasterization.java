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
/*     */ public class PyramidRasterization {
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
/*     */   public static void pyramid(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int height, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/*  26 */     if (diameterX <= 0 || height <= 0 || diameterZ <= 0)
/*  27 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/*  29 */     float radiusX = (diameterX - 1) / 2.0F;
/*  30 */     float radiusY = (height - 1) / 2.0F;
/*  31 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/*  33 */     int ceilRadiusX = (int)Math.ceil(radiusX);
/*  34 */     int ceilRadiusY = (int)Math.ceil(radiusY);
/*  35 */     int ceilRadiusZ = (int)Math.ceil(radiusZ);
/*     */     
/*  37 */     int maxRadiusX = 0;
/*  38 */     int maxRadiusY = 0;
/*  39 */     int maxRadiusZ = 0;
/*     */     
/*  41 */     Vector3f vector3f = new Vector3f();
/*  42 */     for (int x = -1; x <= 1; x += 2) {
/*  43 */       for (int y = -1; y <= 1; y += 2) {
/*  44 */         for (int z = -1; z <= 1; z += 2) {
/*  45 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/*  46 */           quaternionf.transformInverse(vector3f);
/*  47 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/*  48 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/*  49 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  54 */     int centerX = center.method_10263();
/*  55 */     int centerY = center.method_10264();
/*  56 */     int centerZ = center.method_10260();
/*  57 */     float offsetX = -(radiusX % 1.0F);
/*  58 */     float offsetY = -(radiusY % 1.0F);
/*  59 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  61 */     for (int i = -maxRadiusX; i <= maxRadiusX; i++) {
/*  62 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*  63 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  64 */           vector3f.set(i, y, z);
/*  65 */           quaternionf.transform(vector3f);
/*     */           
/*  67 */           float rx = vector3f.x + offsetX;
/*  68 */           float ry = vector3f.y + offsetY;
/*  69 */           float rz = vector3f.z + offsetZ;
/*  70 */           float h2 = radiusY - ry + 1.0F;
/*  71 */           float r = Math.max(Math.abs(rx) * radiusZ, Math.abs(rz) * radiusX) * height;
/*     */           
/*  73 */           if (r <= h2 * radiusX * radiusZ && Math.abs(ry) <= radiusY + 0.5F) {
/*  74 */             if (!hollow) {
/*  75 */               region.addBlock(i + centerX, y + centerY, z + centerZ, block);
/*     */             } else {
/*  77 */               for (int j = 0; j < 18; j += 3) {
/*  78 */                 int nx = i + CARDINAL_OFFSETS[j];
/*  79 */                 int ny = y + CARDINAL_OFFSETS[j + 1];
/*  80 */                 int nz = z + CARDINAL_OFFSETS[j + 2];
/*  81 */                 vector3f.set(nx, ny, nz);
/*  82 */                 quaternionf.transform(vector3f);
/*     */                 
/*  84 */                 rx = vector3f.x + offsetX;
/*  85 */                 ry = vector3f.y + offsetY;
/*  86 */                 rz = vector3f.z + offsetZ;
/*  87 */                 h2 = radiusY - ry + 1.0F;
/*  88 */                 r = Math.max(Math.abs(rx) * radiusZ, Math.abs(rz) * radiusX) * height;
/*     */                 
/*  90 */                 if (r > h2 * radiusX * radiusZ || Math.abs(ry) > radiusY + 0.5F) {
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
/*     */   
/*     */   public static void pyramidMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int height, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/* 106 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 108 */     if (metaballRange <= 1 || level == null) {
/* 109 */       pyramid(region, block, center, diameterX, height, diameterZ, hollow, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 113 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 115 */     if (diameterX <= 0 || height <= 0 || diameterZ <= 0)
/* 116 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION; 
/* 117 */     Quaternionf quaternionFinal = quaternionf;
/*     */     
/* 119 */     float radiusX = (diameterX - 1) / 2.0F;
/* 120 */     float radiusY = (height - 1) / 2.0F;
/* 121 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 123 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 124 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 125 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 127 */     int maxRadiusX = 0;
/* 128 */     int maxRadiusY = 0;
/* 129 */     int maxRadiusZ = 0;
/*     */     
/* 131 */     Vector3f vector3f = new Vector3f();
/* 132 */     for (int x = -1; x <= 1; x += 2) {
/* 133 */       for (int y = -1; y <= 1; y += 2) {
/* 134 */         for (int z = -1; z <= 1; z += 2) {
/* 135 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 136 */           quaternionf.transformInverse(vector3f);
/* 137 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 138 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 139 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 144 */     float offsetX = -(radiusX % 1.0F);
/* 145 */     float offsetY = -(radiusY % 1.0F);
/* 146 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 148 */     RasterizationHelper.metaball((class_1937)level, region, metaballRange, block, center, maxRadiusX, maxRadiusY, maxRadiusZ, (x, y, z) -> {
/*     */           vector3f.set(x, y, z);
/*     */           quaternionFinal.transform(vector3f);
/*     */           float rx = vector3f.x + offsetX;
/*     */           float ry = vector3f.y + offsetY;
/*     */           float rz = vector3f.z + offsetZ;
/*     */           float h2 = radiusY - ry + 1.0F;
/*     */           float r = Math.max(Math.abs(rx) * radiusZ, Math.abs(rz) * radiusX) * height;
/*     */           if (r <= h2 * radiusX * radiusZ && Math.abs(ry) <= radiusY + 0.5F) {
/*     */             if (!hollow)
/*     */               return true; 
/*     */             for (int i = 0; i < 18; i += 3) {
/*     */               int nx = x + CARDINAL_OFFSETS[i];
/*     */               int ny = y + CARDINAL_OFFSETS[i + 1];
/*     */               int nz = z + CARDINAL_OFFSETS[i + 2];
/*     */               vector3f.set(nx, ny, nz);
/*     */               quaternionFinal.transform(vector3f);
/*     */               rx = vector3f.x + offsetX;
/*     */               ry = vector3f.y + offsetY;
/*     */               rz = vector3f.z + offsetZ;
/*     */               h2 = radiusY - ry + 1.0F;
/*     */               r = Math.max(Math.abs(rx) * radiusZ, Math.abs(rz) * radiusX) * height;
/*     */               if (r > h2 * radiusX * radiusZ || Math.abs(ry) > radiusY + 0.5F)
/*     */                 return true; 
/*     */             } 
/*     */           } 
/*     */           return false;
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\PyramidRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */