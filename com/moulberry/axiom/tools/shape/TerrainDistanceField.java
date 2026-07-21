/*     */ package com.moulberry.axiom.tools.shape;
/*     */ 
/*     */ import com.moulberry.axiom.funcinterfaces.TriIntPredicate;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ 
/*     */ 
/*     */ public class TerrainDistanceField
/*     */ {
/*  12 */   private static final float SQRT_2 = (float)Math.sqrt(2.0D);
/*  13 */   private static final float SQRT_3 = (float)Math.sqrt(3.0D);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void calculateChamferEuclideanTwo(TriIntPredicate first, TriIntPredicate second, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, TwoDistanceConsumer consumer) {
/*  23 */     int sizeX = maxX - minX + 1;
/*  24 */     int sizeY = maxY - minY + 1;
/*  25 */     int sizeZ = maxZ - minZ + 1;
/*     */     
/*  27 */     float[] distancesOne = new float[(sizeX + 2) * (sizeY + 2) * (sizeZ + 2)];
/*  28 */     Arrays.fill(distancesOne, Float.POSITIVE_INFINITY);
/*  29 */     float[] distancesTwo = new float[(sizeX + 2) * (sizeY + 2) * (sizeZ + 2)];
/*  30 */     Arrays.fill(distancesTwo, Float.POSITIVE_INFINITY);
/*     */     
/*  32 */     int xIndexOffset = (sizeY + 2) * (sizeZ + 2);
/*  33 */     int yIndexOffset = sizeZ + 2;
/*  34 */     int zIndexOffset = 1;
/*     */     
/*     */     int x;
/*  37 */     for (x = 0; x < sizeX; x++) {
/*  38 */       for (int y = 0; y < sizeY; y++) {
/*  39 */         for (int z = 0; z < sizeZ; z++) {
/*  40 */           int index = (x + 1) * xIndexOffset + (y + 1) * yIndexOffset + (z + 1) * zIndexOffset;
/*     */           
/*  42 */           if (first.test(minX + x, minY + y, minZ + z)) {
/*  43 */             distancesOne[index] = 0.0F;
/*     */           } else {
/*  45 */             float least = Float.POSITIVE_INFINITY;
/*     */             
/*  47 */             least = Math.min(least, distancesOne[index - xIndexOffset - yIndexOffset - zIndexOffset] + SQRT_3);
/*  48 */             least = Math.min(least, distancesOne[index - xIndexOffset - yIndexOffset] + SQRT_2);
/*  49 */             least = Math.min(least, distancesOne[index - xIndexOffset - yIndexOffset + zIndexOffset] + SQRT_3);
/*     */             
/*  51 */             least = Math.min(least, distancesOne[index - xIndexOffset - zIndexOffset] + SQRT_2);
/*  52 */             least = Math.min(least, distancesOne[index - xIndexOffset] + 1.0F);
/*  53 */             least = Math.min(least, distancesOne[index - xIndexOffset + zIndexOffset] + SQRT_2);
/*     */             
/*  55 */             least = Math.min(least, distancesOne[index - xIndexOffset + yIndexOffset - zIndexOffset] + SQRT_3);
/*  56 */             least = Math.min(least, distancesOne[index - xIndexOffset + yIndexOffset] + SQRT_2);
/*  57 */             least = Math.min(least, distancesOne[index - xIndexOffset + yIndexOffset + zIndexOffset] + SQRT_3);
/*     */             
/*  59 */             least = Math.min(least, distancesOne[index - yIndexOffset - zIndexOffset] + SQRT_2);
/*  60 */             least = Math.min(least, distancesOne[index - yIndexOffset] + 1.0F);
/*  61 */             least = Math.min(least, distancesOne[index - yIndexOffset + zIndexOffset] + SQRT_2);
/*     */             
/*  63 */             least = Math.min(least, distancesOne[index - zIndexOffset] + 1.0F);
/*     */             
/*  65 */             distancesOne[index] = least;
/*     */           } 
/*     */           
/*  68 */           if (second.test(minX + x, minY + y, minZ + z)) {
/*  69 */             distancesTwo[index] = 0.0F;
/*     */           } else {
/*  71 */             float least = Float.POSITIVE_INFINITY;
/*     */             
/*  73 */             least = Math.min(least, distancesTwo[index - xIndexOffset - yIndexOffset - zIndexOffset] + SQRT_3);
/*  74 */             least = Math.min(least, distancesTwo[index - xIndexOffset - yIndexOffset] + SQRT_2);
/*  75 */             least = Math.min(least, distancesTwo[index - xIndexOffset - yIndexOffset + zIndexOffset] + SQRT_3);
/*     */             
/*  77 */             least = Math.min(least, distancesTwo[index - xIndexOffset - zIndexOffset] + SQRT_2);
/*  78 */             least = Math.min(least, distancesTwo[index - xIndexOffset] + 1.0F);
/*  79 */             least = Math.min(least, distancesTwo[index - xIndexOffset + zIndexOffset] + SQRT_2);
/*     */             
/*  81 */             least = Math.min(least, distancesTwo[index - xIndexOffset + yIndexOffset - zIndexOffset] + SQRT_3);
/*  82 */             least = Math.min(least, distancesTwo[index - xIndexOffset + yIndexOffset] + SQRT_2);
/*  83 */             least = Math.min(least, distancesTwo[index - xIndexOffset + yIndexOffset + zIndexOffset] + SQRT_3);
/*     */             
/*  85 */             least = Math.min(least, distancesTwo[index - yIndexOffset - zIndexOffset] + SQRT_2);
/*  86 */             least = Math.min(least, distancesTwo[index - yIndexOffset] + 1.0F);
/*  87 */             least = Math.min(least, distancesTwo[index - yIndexOffset + zIndexOffset] + SQRT_2);
/*     */             
/*  89 */             least = Math.min(least, distancesTwo[index - zIndexOffset] + 1.0F);
/*     */             
/*  91 */             distancesTwo[index] = least;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  98 */     for (x = sizeX - 1; x >= 0; x--) {
/*  99 */       for (int y = sizeY - 1; y >= 0; y--) {
/* 100 */         for (int z = sizeZ - 1; z >= 0; z--) {
/* 101 */           int index = (x + 1) * xIndexOffset + (y + 1) * yIndexOffset + (z + 1) * zIndexOffset;
/*     */           
/* 103 */           float leastOne = distancesOne[index];
/*     */           
/* 105 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset + yIndexOffset + zIndexOffset] + SQRT_3);
/* 106 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset + yIndexOffset] + SQRT_2);
/* 107 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset + yIndexOffset - zIndexOffset] + SQRT_3);
/*     */           
/* 109 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset + zIndexOffset] + SQRT_2);
/* 110 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset] + 1.0F);
/* 111 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset - zIndexOffset] + SQRT_2);
/*     */           
/* 113 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset - yIndexOffset + zIndexOffset] + SQRT_3);
/* 114 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset - yIndexOffset] + SQRT_2);
/* 115 */           leastOne = Math.min(leastOne, distancesOne[index + xIndexOffset - yIndexOffset - zIndexOffset] + SQRT_3);
/*     */           
/* 117 */           leastOne = Math.min(leastOne, distancesOne[index + yIndexOffset + zIndexOffset] + SQRT_2);
/* 118 */           leastOne = Math.min(leastOne, distancesOne[index + yIndexOffset] + 1.0F);
/* 119 */           leastOne = Math.min(leastOne, distancesOne[index + yIndexOffset - zIndexOffset] + SQRT_2);
/*     */           
/* 121 */           leastOne = Math.min(leastOne, distancesOne[index + zIndexOffset] + 1.0F);
/*     */           
/* 123 */           float leastTwo = distancesTwo[index];
/*     */           
/* 125 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset + yIndexOffset + zIndexOffset] + SQRT_3);
/* 126 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset + yIndexOffset] + SQRT_2);
/* 127 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset + yIndexOffset - zIndexOffset] + SQRT_3);
/*     */           
/* 129 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset + zIndexOffset] + SQRT_2);
/* 130 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset] + 1.0F);
/* 131 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset - zIndexOffset] + SQRT_2);
/*     */           
/* 133 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset - yIndexOffset + zIndexOffset] + SQRT_3);
/* 134 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset - yIndexOffset] + SQRT_2);
/* 135 */           leastTwo = Math.min(leastTwo, distancesTwo[index + xIndexOffset - yIndexOffset - zIndexOffset] + SQRT_3);
/*     */           
/* 137 */           leastTwo = Math.min(leastTwo, distancesTwo[index + yIndexOffset + zIndexOffset] + SQRT_2);
/* 138 */           leastTwo = Math.min(leastTwo, distancesTwo[index + yIndexOffset] + 1.0F);
/* 139 */           leastTwo = Math.min(leastTwo, distancesTwo[index + yIndexOffset - zIndexOffset] + SQRT_2);
/*     */           
/* 141 */           leastTwo = Math.min(leastTwo, distancesTwo[index + zIndexOffset] + 1.0F);
/*     */           
/* 143 */           consumer.accept(minX + x, minY + y, minZ + z, leastOne, leastTwo);
/*     */           
/* 145 */           distancesOne[index] = leastOne;
/* 146 */           distancesTwo[index] = leastTwo;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static float[] calculateChamferEuclidean(class_1937 level, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/* 153 */     int sizeX = maxX - minX + 1;
/* 154 */     int sizeY = maxY - minY + 1;
/* 155 */     int sizeZ = maxZ - minZ + 1;
/*     */     
/* 157 */     float[] distances = new float[(sizeX + 2) * (sizeY + 2) * (sizeZ + 2)];
/* 158 */     Arrays.fill(distances, Float.POSITIVE_INFINITY);
/*     */     
/* 160 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 162 */     int xIndexOffset = (sizeY + 2) * (sizeZ + 2);
/* 163 */     int yIndexOffset = sizeZ + 2;
/* 164 */     int zIndexOffset = 1;
/*     */     
/*     */     int x;
/* 167 */     for (x = 0; x < sizeX; x++) {
/* 168 */       for (int y = 0; y < sizeY; y++) {
/* 169 */         for (int z = 0; z < sizeZ; z++) {
/* 170 */           int index = (x + 1) * xIndexOffset + (y + 1) * yIndexOffset + (z + 1) * zIndexOffset;
/*     */           
/* 172 */           mutableBlockPos.method_10103(minX + x, minY + y, minZ + z);
/* 173 */           class_2680 blockState = level.method_8320((class_2338)mutableBlockPos);
/*     */           
/* 175 */           if (blockState.method_51366()) {
/* 176 */             distances[index] = 0.0F;
/*     */           } else {
/* 178 */             float least = Float.POSITIVE_INFINITY;
/*     */             
/* 180 */             least = Math.min(least, distances[index - xIndexOffset - yIndexOffset - zIndexOffset] + SQRT_3);
/* 181 */             least = Math.min(least, distances[index - xIndexOffset - yIndexOffset] + SQRT_2);
/* 182 */             least = Math.min(least, distances[index - xIndexOffset - yIndexOffset + zIndexOffset] + SQRT_3);
/*     */             
/* 184 */             least = Math.min(least, distances[index - xIndexOffset - zIndexOffset] + SQRT_2);
/* 185 */             least = Math.min(least, distances[index - xIndexOffset] + 1.0F);
/* 186 */             least = Math.min(least, distances[index - xIndexOffset + zIndexOffset] + SQRT_2);
/*     */             
/* 188 */             least = Math.min(least, distances[index - xIndexOffset + yIndexOffset - zIndexOffset] + SQRT_3);
/* 189 */             least = Math.min(least, distances[index - xIndexOffset + yIndexOffset] + SQRT_2);
/* 190 */             least = Math.min(least, distances[index - xIndexOffset + yIndexOffset + zIndexOffset] + SQRT_3);
/*     */             
/* 192 */             least = Math.min(least, distances[index - yIndexOffset - zIndexOffset] + SQRT_2);
/* 193 */             least = Math.min(least, distances[index - yIndexOffset] + 1.0F);
/* 194 */             least = Math.min(least, distances[index - yIndexOffset + zIndexOffset] + SQRT_2);
/*     */             
/* 196 */             least = Math.min(least, distances[index - zIndexOffset] + 1.0F);
/*     */             
/* 198 */             distances[index] = least;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 205 */     for (x = sizeX - 1; x >= 0; x--) {
/* 206 */       for (int y = sizeY - 1; y >= 0; y--) {
/* 207 */         for (int z = sizeZ - 1; z >= 0; z--) {
/* 208 */           int index = (x + 1) * xIndexOffset + (y + 1) * yIndexOffset + (z + 1) * zIndexOffset;
/*     */           
/* 210 */           float least = distances[index];
/*     */           
/* 212 */           least = Math.min(least, distances[index + xIndexOffset + yIndexOffset + zIndexOffset] + SQRT_3);
/* 213 */           least = Math.min(least, distances[index + xIndexOffset + yIndexOffset] + SQRT_2);
/* 214 */           least = Math.min(least, distances[index + xIndexOffset + yIndexOffset - zIndexOffset] + SQRT_3);
/*     */           
/* 216 */           least = Math.min(least, distances[index + xIndexOffset + zIndexOffset] + SQRT_2);
/* 217 */           least = Math.min(least, distances[index + xIndexOffset] + 1.0F);
/* 218 */           least = Math.min(least, distances[index + xIndexOffset - zIndexOffset] + SQRT_2);
/*     */           
/* 220 */           least = Math.min(least, distances[index + xIndexOffset - yIndexOffset + zIndexOffset] + SQRT_3);
/* 221 */           least = Math.min(least, distances[index + xIndexOffset - yIndexOffset] + SQRT_2);
/* 222 */           least = Math.min(least, distances[index + xIndexOffset - yIndexOffset - zIndexOffset] + SQRT_3);
/*     */           
/* 224 */           least = Math.min(least, distances[index + yIndexOffset + zIndexOffset] + SQRT_2);
/* 225 */           least = Math.min(least, distances[index + yIndexOffset] + 1.0F);
/* 226 */           least = Math.min(least, distances[index + yIndexOffset - zIndexOffset] + SQRT_2);
/*     */           
/* 228 */           least = Math.min(least, distances[index + zIndexOffset] + 1.0F);
/*     */           
/* 230 */           distances[index] = least;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 235 */     return distances;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface TwoDistanceConsumer {
/*     */     void accept(int param1Int1, int param1Int2, int param1Int3, float param1Float1, float param1Float2);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\shape\TerrainDistanceField.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */