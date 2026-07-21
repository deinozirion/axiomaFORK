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
/*     */ public class SupersphereRasterization {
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
/*     */   public static void supersphere(ChunkedBlockRegion region, class_2680 block, class_2338 center, int diameterX, int diameterY, int diameterZ, boolean hollow, float exponent, @Nullable Quaternionf quaternionf) {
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
/*  54 */     int powLutSize = Math.max(maxRadiusX, Math.max(maxRadiusY, maxRadiusZ)) * 10 + 10;
/*  55 */     double[] powLookup = new double[powLutSize];
/*     */     
/*  57 */     for (int i = 0; i < powLookup.length; i++) {
/*  58 */       powLookup[i] = Math.pow((i / 10.0F), exponent);
/*     */     }
/*     */     
/*  61 */     float invRadiusX = 1.0F / (float)Math.pow((radiusX + 0.5F), exponent);
/*  62 */     float invRadiusY = 1.0F / (float)Math.pow((radiusY + 0.5F), exponent);
/*  63 */     float invRadiusZ = 1.0F / (float)Math.pow((radiusZ + 0.5F), exponent);
/*  64 */     if (!Float.isFinite(invRadiusX)) invRadiusX = Float.MAX_VALUE; 
/*  65 */     if (!Float.isFinite(invRadiusY)) invRadiusY = Float.MAX_VALUE; 
/*  66 */     if (!Float.isFinite(invRadiusZ)) invRadiusZ = Float.MAX_VALUE;
/*     */     
/*  68 */     int centerX = center.method_10263();
/*  69 */     int centerY = center.method_10264();
/*  70 */     int centerZ = center.method_10260();
/*  71 */     float offsetX = -(radiusX % 1.0F);
/*  72 */     float offsetY = -(radiusY % 1.0F);
/*  73 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/*  75 */     for (int j = -maxRadiusX; j <= maxRadiusX; j++) {
/*  76 */       for (int y = -maxRadiusY; y <= maxRadiusY; y++) {
/*  77 */         for (int z = -maxRadiusZ; z <= maxRadiusZ; z++) {
/*  78 */           vector3f.set(j, y, z);
/*  79 */           quaternionf.transform(vector3f);
/*     */           
/*  81 */           float rx = vector3f.x + offsetX;
/*  82 */           float ry = vector3f.y + offsetY;
/*  83 */           float rz = vector3f.z + offsetZ;
/*     */           
/*  85 */           int rxPowIndex = (int)Math.abs(rx * 10.0F);
/*  86 */           int ryPowIndex = (int)Math.abs(ry * 10.0F);
/*  87 */           int rzPowIndex = (int)Math.abs(rz * 10.0F);
/*     */           
/*  89 */           if (rxPowIndex < powLutSize && 
/*  90 */             ryPowIndex < powLutSize && 
/*  91 */             rzPowIndex < powLutSize) {
/*     */             
/*  93 */             double rxPow = powLookup[rxPowIndex];
/*  94 */             double ryPow = powLookup[ryPowIndex];
/*  95 */             double rzPow = powLookup[rzPowIndex];
/*     */             
/*  97 */             if (rxPow * invRadiusX + ryPow * invRadiusY + rzPow * invRadiusZ <= 1.0D) {
/*  98 */               if (!hollow) {
/*  99 */                 region.addBlock(j + centerX, y + centerY, z + centerZ, block);
/*     */               } else {
/* 101 */                 for (int k = 0; k < 18; k += 3) {
/* 102 */                   int nx = j + CARDINAL_OFFSETS[k];
/* 103 */                   int ny = y + CARDINAL_OFFSETS[k + 1];
/* 104 */                   int nz = z + CARDINAL_OFFSETS[k + 2];
/* 105 */                   vector3f.set(nx, ny, nz);
/* 106 */                   quaternionf.transform(vector3f);
/*     */                   
/* 108 */                   rx = vector3f.x + offsetX;
/* 109 */                   ry = vector3f.y + offsetY;
/* 110 */                   rz = vector3f.z + offsetZ;
/*     */                   
/* 112 */                   rxPowIndex = (int)Math.abs(rx * 10.0F);
/* 113 */                   ryPowIndex = (int)Math.abs(ry * 10.0F);
/* 114 */                   rzPowIndex = (int)Math.abs(rz * 10.0F);
/*     */                   
/* 116 */                   if (rxPowIndex >= powLutSize || ryPowIndex >= powLutSize || rzPowIndex >= powLutSize) {
/* 117 */                     region.addBlock(j + centerX, y + centerY, z + centerZ, block);
/*     */                     
/*     */                     break;
/*     */                   } 
/* 121 */                   rxPow = powLookup[rxPowIndex];
/* 122 */                   ryPow = powLookup[ryPowIndex];
/* 123 */                   rzPow = powLookup[rzPowIndex];
/*     */                   
/* 125 */                   if (rxPow * invRadiusX + ryPow * invRadiusY + rzPow * invRadiusZ > 1.0D) {
/* 126 */                     region.addBlock(j + centerX, y + centerY, z + centerZ, block);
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
/*     */   public static void supersphereMetaball(ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int diameterX, int diameterY, int diameterZ, boolean hollow, float exponent, @Nullable Quaternionf quaternionf) {
/* 140 */     class_638 level = (class_310.method_1551()).field_1687;
/*     */     
/* 142 */     if (metaballRange <= 1 || level == null) {
/* 143 */       supersphere(region, block, center, diameterX, diameterY, diameterZ, hollow, exponent, quaternionf);
/*     */       
/*     */       return;
/*     */     } 
/* 147 */     int extra = (int)Math.ceil(Math.sqrt(((metaballRange * metaballRange - metaballRange) / 2.0F))) + 1;
/*     */     
/* 149 */     if (diameterX <= 0 || diameterY <= 0 || diameterZ <= 0)
/* 150 */       return;  if (quaternionf == null) quaternionf = EMPTY_QUATERNION; 
/* 151 */     Quaternionf quaternionFinal = quaternionf;
/*     */     
/* 153 */     float radiusX = (diameterX - 1) / 2.0F;
/* 154 */     float radiusY = (diameterY - 1) / 2.0F;
/* 155 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/* 157 */     int ceilRadiusX = (int)Math.ceil((radiusX + extra));
/* 158 */     int ceilRadiusY = (int)Math.ceil((radiusY + extra));
/* 159 */     int ceilRadiusZ = (int)Math.ceil((radiusZ + extra));
/*     */     
/* 161 */     int maxRadiusX = 0;
/* 162 */     int maxRadiusY = 0;
/* 163 */     int maxRadiusZ = 0;
/*     */     
/* 165 */     Vector3f vector3f = new Vector3f();
/* 166 */     for (int x = -1; x <= 1; x += 2) {
/* 167 */       for (int y = -1; y <= 1; y += 2) {
/* 168 */         for (int z = -1; z <= 1; z += 2) {
/* 169 */           vector3f.set((ceilRadiusX * x), (ceilRadiusY * y), (ceilRadiusZ * z));
/* 170 */           quaternionf.transformInverse(vector3f);
/* 171 */           maxRadiusX = Math.max(maxRadiusX, (int)Math.ceil(Math.abs(vector3f.x)));
/* 172 */           maxRadiusY = Math.max(maxRadiusY, (int)Math.ceil(Math.abs(vector3f.y)));
/* 173 */           maxRadiusZ = Math.max(maxRadiusZ, (int)Math.ceil(Math.abs(vector3f.z)));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 178 */     int powLutSize = Math.max(maxRadiusX, Math.max(maxRadiusY, maxRadiusZ)) * 10;
/* 179 */     float[] powLookup = new float[powLutSize];
/*     */     
/* 181 */     for (int i = 0; i < powLookup.length; i++) {
/* 182 */       powLookup[i] = (float)Math.pow((i / 10.0F), exponent);
/*     */     }
/*     */     
/* 185 */     float invRadiusX = RasterizationHelper.finiteOrMaxValue(1.0F / (float)Math.pow((radiusX + 0.5F), exponent));
/* 186 */     float invRadiusY = RasterizationHelper.finiteOrMaxValue(1.0F / (float)Math.pow((radiusY + 0.5F), exponent));
/* 187 */     float invRadiusZ = RasterizationHelper.finiteOrMaxValue(1.0F / (float)Math.pow((radiusZ + 0.5F), exponent));
/*     */     
/* 189 */     float offsetX = -(radiusX % 1.0F);
/* 190 */     float offsetY = -(radiusY % 1.0F);
/* 191 */     float offsetZ = -(radiusZ % 1.0F);
/*     */     
/* 193 */     RasterizationHelper.metaball((class_1937)level, region, metaballRange, block, center, maxRadiusX, maxRadiusY, maxRadiusZ, (x, y, z) -> {
/*     */           vector3f.set(x, y, z);
/*     */           quaternionFinal.transform(vector3f);
/*     */           float rx = vector3f.x + offsetX;
/*     */           float ry = vector3f.y + offsetY;
/*     */           float rz = vector3f.z + offsetZ;
/*     */           int rxPowIndex = (int)Math.abs(rx * 10.0F);
/*     */           int ryPowIndex = (int)Math.abs(ry * 10.0F);
/*     */           int rzPowIndex = (int)Math.abs(rz * 10.0F);
/*     */           if (rxPowIndex >= powLutSize)
/*     */             return false; 
/*     */           if (ryPowIndex >= powLutSize)
/*     */             return false; 
/*     */           if (rzPowIndex >= powLutSize)
/*     */             return false; 
/*     */           float rxPow = powLookup[rxPowIndex];
/*     */           float ryPow = powLookup[ryPowIndex];
/*     */           float rzPow = powLookup[rzPowIndex];
/*     */           if (rxPow * invRadiusX + ryPow * invRadiusY + rzPow * invRadiusZ <= 1.0F) {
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
/*     */               rxPowIndex = (int)Math.abs(rx * 10.0F);
/*     */               ryPowIndex = (int)Math.abs(ry * 10.0F);
/*     */               rzPowIndex = (int)Math.abs(rz * 10.0F);
/*     */               if (rxPowIndex < powLutSize && ryPowIndex < powLutSize && rzPowIndex < powLutSize) {
/*     */                 rxPow = powLookup[rxPowIndex];
/*     */                 ryPow = powLookup[ryPowIndex];
/*     */                 rzPow = powLookup[rzPowIndex];
/*     */                 if (rxPow * invRadiusX + ryPow * invRadiusY + rzPow * invRadiusZ > 1.0F)
/*     */                   return true; 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           return false;
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\SupersphereRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */