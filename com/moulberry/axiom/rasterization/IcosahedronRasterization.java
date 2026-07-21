/*     */ package com.moulberry.axiom.rasterization;
/*     */ 
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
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
/*     */ public class IcosahedronRasterization {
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
/*     */   public static void icosahedron(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int diameterY, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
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
/*  55 */     int centerX = center.method_10263();
/*  56 */     int centerY = center.method_10264();
/*  57 */     int centerZ = center.method_10260();
/*  58 */     float offsetX = -(radiusX % 1.0F);
/*  59 */     float offsetY = -(radiusY % 1.0F);
/*  60 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  62 */     float goldenRatio = (1.0F + (float)Math.sqrt(5.0D)) / 2.0F;
/*  63 */     float goldenRatioInc = 1.0F + goldenRatio;
/*  64 */     float[] planes = new float[30];
/*     */     
/*  66 */     for (int i = 0; i < 30; i += 3) {
/*  67 */       if (i < 12) {
/*  68 */         planes[i] = goldenRatio / (radiusX + 0.5F);
/*  69 */         planes[i + 1] = goldenRatio / (radiusY + 0.5F);
/*  70 */         planes[i + 2] = goldenRatio / (radiusZ + 0.5F);
/*     */         
/*  72 */         if (i != 0)
/*  73 */           if (i == 3) {
/*  74 */             planes[i] = planes[i] * -1.0F;
/*  75 */           } else if (i == 6) {
/*  76 */             planes[i + 1] = planes[i + 1] * -1.0F;
/*  77 */           } else if (i == 9) {
/*  78 */             planes[i + 2] = planes[i + 2] * -1.0F;
/*     */           } else {
/*  80 */             throw new FaultyImplementationError();
/*     */           }  
/*     */       } else {
/*  83 */         int coordMult = ((i / 3 & 0x1) == 0) ? 1 : -1;
/*  84 */         if (i < 18) {
/*  85 */           planes[i] = 1.0F / (radiusX + 0.5F);
/*  86 */           planes[i + 1] = coordMult * goldenRatioInc / (radiusY + 0.5F);
/*  87 */           planes[i + 2] = 0.0F;
/*  88 */         } else if (i < 24) {
/*  89 */           planes[i] = 0.0F;
/*  90 */           planes[i + 1] = 1.0F / (radiusY + 0.5F);
/*  91 */           planes[i + 2] = coordMult * goldenRatioInc / (radiusZ + 0.5F);
/*     */         } else {
/*  93 */           planes[i] = coordMult * goldenRatioInc / (radiusX + 0.5F);
/*  94 */           planes[i + 1] = 0.0F;
/*  95 */           planes[i + 2] = 1.0F / (radiusZ + 0.5F);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 100 */     for (int j = -maxRadiusX; j <= maxRadiusX; j++) {
/* 101 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*     */         int z;
/* 103 */         label89: for (z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/* 104 */           vector3f.set(j, y, z);
/* 105 */           quaternionf.transform(vector3f);
/*     */           
/* 107 */           float rx = vector3f.x + offsetX;
/* 108 */           float ry = vector3f.y + offsetY;
/* 109 */           float rz = vector3f.z + offsetZ;
/*     */           int k;
/* 111 */           for (k = 0; k < 30; k += 3) {
/* 112 */             if (Math.abs(planes[k] * rx + planes[k + 1] * ry + planes[k + 2] * rz) > goldenRatioInc) {
/*     */               continue label89;
/*     */             }
/*     */           } 
/*     */           
/* 117 */           if (hollow) {
/* 118 */             for (k = 0; k < 18; k += 3) {
/* 119 */               int nx = j + CARDINAL_OFFSETS[k];
/* 120 */               int ny = y + CARDINAL_OFFSETS[k + 1];
/* 121 */               int nz = z + CARDINAL_OFFSETS[k + 2];
/* 122 */               vector3f.set(nx, ny, nz);
/* 123 */               quaternionf.transform(vector3f);
/*     */               
/* 125 */               rx = vector3f.x + offsetX;
/* 126 */               ry = vector3f.y + offsetY;
/* 127 */               rz = vector3f.z + offsetZ;
/*     */               
/* 129 */               for (int m = 0; m < 30; m += 3) {
/* 130 */                 if (Math.abs(planes[m] * rx + planes[m + 1] * ry + planes[m + 2] * rz) > goldenRatioInc) {
/* 131 */                   region.addBlock(j + centerX, y + centerY, z + centerZ, block);
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } else {
/* 137 */             region.addBlock(j + centerX, y + centerY, z + centerZ, block);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void icosahedronMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int diameterY, int diameterZ, boolean hollow, @Nullable Quaternionf quaternionf) {
/* 148 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 150 */     if (metaballRange <= 1 || level == null) {
/* 151 */       icosahedron(region, block, center, diameterX, diameterY, diameterZ, hollow, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 155 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 157 */     if (diameterX <= 0 || diameterY <= 0 || diameterZ <= 0)
/* 158 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION; 
/* 159 */     Quaternionf quaternionFinal = quaternionf;
/*     */     
/* 161 */     float radiusX = (diameterX - 1) / 2.0F;
/* 162 */     float radiusY = (diameterY - 1) / 2.0F;
/* 163 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 165 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 166 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 167 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 169 */     int maxRadiusX = 0;
/* 170 */     int maxRadiusY = 0;
/* 171 */     int maxRadiusZ = 0;
/*     */     
/* 173 */     Vector3f vector3f = new Vector3f();
/* 174 */     for (int x = -1; x <= 1; x += 2) {
/* 175 */       for (int y = -1; y <= 1; y += 2) {
/* 176 */         for (int z = -1; z <= 1; z += 2) {
/* 177 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 178 */           quaternionf.transformInverse(vector3f);
/* 179 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 180 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 181 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 186 */     float offsetX = -(radiusX % 1.0F);
/* 187 */     float offsetY = -(radiusY % 1.0F);
/* 188 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 190 */     float goldenRatio = (1.0F + (float)Math.sqrt(5.0D)) / 2.0F;
/* 191 */     float goldenRatioInc = 1.0F + goldenRatio;
/* 192 */     float[] planes = new float[30];
/*     */     
/* 194 */     for (int i = 0; i < 30; i += 3) {
/* 195 */       if (i < 12) {
/* 196 */         planes[i] = goldenRatio / (radiusX + 0.5F);
/* 197 */         planes[i + 1] = goldenRatio / (radiusY + 0.5F);
/* 198 */         planes[i + 2] = goldenRatio / (radiusZ + 0.5F);
/*     */         
/* 200 */         if (i != 0)
/* 201 */           if (i == 3) {
/* 202 */             planes[i] = planes[i] * -1.0F;
/* 203 */           } else if (i == 6) {
/* 204 */             planes[i + 1] = planes[i + 1] * -1.0F;
/* 205 */           } else if (i == 9) {
/* 206 */             planes[i + 2] = planes[i + 2] * -1.0F;
/*     */           } else {
/* 208 */             throw new FaultyImplementationError();
/*     */           }  
/*     */       } else {
/* 211 */         int coordMult = ((i / 3 & 0x1) == 0) ? 1 : -1;
/* 212 */         if (i < 18) {
/* 213 */           planes[i] = 1.0F / (radiusX + 0.5F);
/* 214 */           planes[i + 1] = coordMult * goldenRatioInc / (radiusY + 0.5F);
/* 215 */           planes[i + 2] = 0.0F;
/* 216 */         } else if (i < 24) {
/* 217 */           planes[i] = 0.0F;
/* 218 */           planes[i + 1] = 1.0F / (radiusY + 0.5F);
/* 219 */           planes[i + 2] = coordMult * goldenRatioInc / (radiusZ + 0.5F);
/*     */         } else {
/* 221 */           planes[i] = coordMult * goldenRatioInc / (radiusX + 0.5F);
/* 222 */           planes[i + 1] = 0.0F;
/* 223 */           planes[i + 2] = 1.0F / (radiusZ + 0.5F);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 228 */     RasterizationHelper.metaball((class_1937)level, region, metaballRange, block, center, maxRadiusX, maxRadiusY, maxRadiusZ, (x, y, z) -> {
/*     */           vector3f.set(x, y, z);
/*     */           quaternionFinal.transform(vector3f);
/*     */           float rx = vector3f.x + offsetX;
/*     */           float ry = vector3f.y + offsetY;
/*     */           float rz = vector3f.z + offsetZ;
/*     */           int i;
/*     */           for (i = 0; i < 30; i += 3) {
/*     */             if (Math.abs(planes[i] * rx + planes[i + 1] * ry + planes[i + 2] * rz) > goldenRatioInc)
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
/*     */               for (int j = 0; j < 30; j += 3) {
/*     */                 if (Math.abs(planes[j] * rx + planes[j + 1] * ry + planes[j + 2] * rz) > goldenRatioInc)
/*     */                   return true; 
/*     */               } 
/*     */             } 
/*     */             return false;
/*     */           } 
/*     */           return true;
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\IcosahedronRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */