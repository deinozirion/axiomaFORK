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
/*     */ public class DodecahedronRasterization {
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
/*     */   public static void dodhecahedron(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int diameterY, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/*  26 */     if (diameterX <= 0 || diameterY <= 0 || diameterZ <= 0)
/*  27 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION;
/*     */     
/*  29 */     float radiusX = (diameterX - 1) / 2.0F;
/*  30 */     float radiusY = (diameterY - 1) / 2.0F;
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
/*  61 */     float goldenRatio = (1.0F + (float)Math.sqrt(5.0D)) / 2.0F;
/*  62 */     float[] planes = new float[18];
/*     */     
/*  64 */     for (int i = 0; i < 18; i += 3) {
/*  65 */       int coordMult = ((i / 3 & 0x1) == 0) ? 1 : -1;
/*  66 */       if (i < 6) {
/*  67 */         planes[i] = 1.0F / (radiusX + 0.5F);
/*  68 */         planes[i + 1] = coordMult * goldenRatio / (radiusY + 0.5F);
/*  69 */         planes[i + 2] = 0.0F;
/*  70 */       } else if (i < 12) {
/*  71 */         planes[i] = 0.0F;
/*  72 */         planes[i + 1] = 1.0F / (radiusY + 0.5F);
/*  73 */         planes[i + 2] = coordMult * goldenRatio / (radiusZ + 0.5F);
/*     */       } else {
/*  75 */         planes[i] = coordMult * goldenRatio / (radiusX + 0.5F);
/*  76 */         planes[i + 1] = 0.0F;
/*  77 */         planes[i + 2] = 1.0F / (radiusZ + 0.5F);
/*     */       } 
/*     */     } 
/*     */     
/*  81 */     for (int j = -maxRadiusX; j <= maxRadiusX; j++) {
/*  82 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*     */         int z;
/*  84 */         label76: for (z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  85 */           vector3f.set(j, y, z);
/*  86 */           quaternionf.transform(vector3f);
/*     */           
/*  88 */           float rx = vector3f.x + offsetX;
/*  89 */           float ry = vector3f.y + offsetY;
/*  90 */           float rz = vector3f.z + offsetZ;
/*     */           int k;
/*  92 */           for (k = 0; k < 18; k += 3) {
/*  93 */             if (Math.abs(planes[k] * rx + planes[k + 1] * ry + planes[k + 2] * rz) > goldenRatio) {
/*     */               continue label76;
/*     */             }
/*     */           } 
/*     */           
/*  98 */           if (hollow) {
/*  99 */             for (k = 0; k < 18; k += 3) {
/* 100 */               int nx = j + CARDINAL_OFFSETS[k];
/* 101 */               int ny = y + CARDINAL_OFFSETS[k + 1];
/* 102 */               int nz = z + CARDINAL_OFFSETS[k + 2];
/* 103 */               vector3f.set(nx, ny, nz);
/* 104 */               quaternionf.transform(vector3f);
/*     */               
/* 106 */               rx = vector3f.x + offsetX;
/* 107 */               ry = vector3f.y + offsetY;
/* 108 */               rz = vector3f.z + offsetZ;
/*     */               
/* 110 */               for (int m = 0; m < 18; m += 3) {
/* 111 */                 if (Math.abs(planes[m] * rx + planes[m + 1] * ry + planes[m + 2] * rz) > goldenRatio) {
/* 112 */                   region.addBlock(j + centerX, y + centerY, z + centerZ, block);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } else {
/* 118 */             region.addBlock(j + centerX, y + centerY, z + centerZ, block);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void dodhecahedronMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int diameterY, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/* 129 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 131 */     if (metaballRange <= 1 || level == null) {
/* 132 */       dodhecahedron(region, block, center, diameterX, diameterY, diameterZ, hollow, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 136 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 138 */     if (diameterX <= 0 || diameterY <= 0 || diameterZ <= 0)
/* 139 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION; 
/* 140 */     Quaternionf quaternionFinal = quaternionf;
/*     */     
/* 142 */     float radiusX = (diameterX - 1) / 2.0F;
/* 143 */     float radiusY = (diameterY - 1) / 2.0F;
/* 144 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 146 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 147 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 148 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 150 */     int maxRadiusX = 0;
/* 151 */     int maxRadiusY = 0;
/* 152 */     int maxRadiusZ = 0;
/*     */     
/* 154 */     Vector3f vector3f = new Vector3f();
/* 155 */     for (int x = -1; x <= 1; x += 2) {
/* 156 */       for (int y = -1; y <= 1; y += 2) {
/* 157 */         for (int z = -1; z <= 1; z += 2) {
/* 158 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 159 */           quaternionf.transformInverse(vector3f);
/* 160 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 161 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 162 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 167 */     float offsetX = -(radiusX % 1.0F);
/* 168 */     float offsetY = -(radiusY % 1.0F);
/* 169 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 171 */     float goldenRatio = (1.0F + (float)Math.sqrt(5.0D)) / 2.0F;
/* 172 */     float[] planes = new float[18];
/*     */     
/* 174 */     for (int i = 0; i < 18; i += 3) {
/* 175 */       int coordMult = ((i / 3 & 0x1) == 0) ? 1 : -1;
/* 176 */       if (i < 6) {
/* 177 */         planes[i] = 1.0F / (radiusX + 0.5F);
/* 178 */         planes[i + 1] = coordMult * goldenRatio / (radiusY + 0.5F);
/* 179 */         planes[i + 2] = 0.0F;
/* 180 */       } else if (i < 12) {
/* 181 */         planes[i] = 0.0F;
/* 182 */         planes[i + 1] = 1.0F / (radiusY + 0.5F);
/* 183 */         planes[i + 2] = coordMult * goldenRatio / (radiusZ + 0.5F);
/*     */       } else {
/* 185 */         planes[i] = coordMult * goldenRatio / (radiusX + 0.5F);
/* 186 */         planes[i + 1] = 0.0F;
/* 187 */         planes[i + 2] = 1.0F / (radiusZ + 0.5F);
/*     */       } 
/*     */     } 
/*     */     
/* 191 */     RasterizationHelper.metaball((class_1937)level, region, metaballRange, block, center, maxRadiusX, maxRadiusY, maxRadiusZ, (x, y, z) -> {
/*     */           vector3f.set(x, y, z);
/*     */           quaternionFinal.transform(vector3f);
/*     */           float rx = vector3f.x + offsetX;
/*     */           float ry = vector3f.y + offsetY;
/*     */           float rz = vector3f.z + offsetZ;
/*     */           int i;
/*     */           for (i = 0; i < 18; i += 3) {
/*     */             if (Math.abs(planes[i] * rx + planes[i + 1] * ry + planes[i + 2] * rz) > goldenRatio)
/*     */               return false; 
/*     */           } 
/*     */           if (hollow) {
/*     */             for (i = 0; i < 18; i += 3) {
/*     */               int nx = x + CARDINAL_OFFSETS[i];
/*     */               int ny = y + CARDINAL_OFFSETS[i + 1];
/*     */               int nz = z + CARDINAL_OFFSETS[i + 2];
/*     */               vector3f.set(nx, ny, nz);
/*     */               quaternionFinal.transform(vector3f);
/*     */               rx = vector3f.x + offsetX;
/*     */               ry = vector3f.y + offsetY;
/*     */               rz = vector3f.z + offsetZ;
/*     */               for (int j = 0; j < 18; j += 3) {
/*     */                 if (Math.abs(planes[j] * rx + planes[j + 1] * ry + planes[j + 2] * rz) > goldenRatio)
/*     */                   return true; 
/*     */               } 
/*     */             } 
/*     */             return false;
/*     */           } 
/*     */           return true;
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\DodecahedronRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */