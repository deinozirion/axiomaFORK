/*     */ package com.moulberry.axiom.operations.smooth;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.collections.Position2dToIntMap;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.RegionHelper;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.text.NumberFormat;
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.class_1923;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_2741;
/*     */ import net.minecraft.class_2769;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ 
/*     */ public class SmoothSnow {
/*     */   public static void smoothSnow() {
/*  24 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*     */     
/*  26 */     if (selectionBuffer instanceof SelectionBuffer.AABB) { SelectionBuffer.AABB aabb = (SelectionBuffer.AABB)selectionBuffer;
/*  27 */       smoothSnow(aabb); }
/*  28 */     else if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  29 */       smoothSnow(set); }
/*     */   
/*     */   }
/*     */   
/*     */   private static void smoothSnow(SelectionBuffer.AABB aabb) {
/*  34 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/*  35 */     if (class_638 == null)
/*     */       return; 
/*  37 */     int minX = aabb.min().method_10263();
/*  38 */     int minY = aabb.min().method_10264();
/*  39 */     int minZ = aabb.min().method_10260();
/*  40 */     int maxX = aabb.max().method_10263();
/*  41 */     int maxY = aabb.max().method_10264();
/*  42 */     int maxZ = aabb.max().method_10260();
/*     */     
/*  44 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  45 */     Position2dToIntMap heightmap = new Position2dToIntMap(-2147483648);
/*     */     
/*  47 */     ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */     
/*  49 */     for (int x = minX; x <= maxX; x++) {
/*  50 */       for (int y = minY; y <= maxY; y++) {
/*  51 */         for (int z = minZ; z <= maxZ; z++) {
/*  52 */           class_2680 blockState = class_638.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*  53 */           if (blockState.method_26204() == class_2246.field_10477) {
/*  54 */             blockRegion.addBlock(x, y, z, class_2246.field_10124.method_9564());
/*     */ 
/*     */             
/*  57 */             class_2680 below = class_638.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z));
/*  58 */             if (below.method_28498((class_2769)class_2741.field_12512)) {
/*  59 */               blockRegion.addBlock(x, y - 1, z, (class_2680)below.method_11657((class_2769)class_2741.field_12512, Boolean.valueOf(false)));
/*     */             }
/*  61 */           } else if (blockState.method_51366()) {
/*  62 */             if (y == maxY) {
/*  63 */               heightmap.put(x, z, 2147483647);
/*     */             } else {
/*  65 */               heightmap.max(x, z, y);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  72 */     doSmoothSnow(heightmap, minX, maxX, minZ, maxZ, blockRegion);
/*     */   }
/*     */   
/*     */   private static void smoothSnow(SelectionBuffer.Set set) {
/*  76 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/*  77 */     if (class_638 == null)
/*     */       return; 
/*  79 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*  80 */     Position2dToIntMap heightmap = new Position2dToIntMap(-2147483648);
/*     */     
/*  82 */     ChunkedBlockRegion blockRegion = new ChunkedBlockRegion();
/*     */     
/*  84 */     set.forEach((x, y, z) -> {
/*     */           class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y, z));
/*     */           
/*     */           if (blockState.method_26204() == class_2246.field_10477) {
/*     */             blockRegion.addBlock(x, y, z, class_2246.field_10124.method_9564());
/*     */             
/*     */             class_2680 below = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z));
/*     */             
/*     */             if (below.method_28498((class_2769)class_2741.field_12512)) {
/*     */               blockRegion.addBlock(x, y - 1, z, (class_2680)below.method_11657((class_2769)class_2741.field_12512, Boolean.valueOf(false)));
/*     */             }
/*     */             if (below.method_51366() && below.method_26204() != class_2246.field_10477) {
/*     */               heightmap.max(x, z, y - 1);
/*     */             }
/*     */           } else if (blockState.method_51366()) {
/*     */             heightmap.max(x, z, y);
/*     */           } else {
/*     */             class_2680 below = level.method_8320((class_2338)mutableBlockPos.method_10103(x, y - 1, z));
/*     */             if (below.method_51366() && below.method_26204() != class_2246.field_10477) {
/*     */               heightmap.max(x, z, y - 1);
/*     */             }
/*     */           } 
/*     */         });
/* 107 */     int minX = Integer.MAX_VALUE;
/* 108 */     int minZ = Integer.MAX_VALUE;
/* 109 */     int maxX = Integer.MIN_VALUE;
/* 110 */     int maxZ = Integer.MIN_VALUE;
/*     */     
/* 112 */     for (ObjectIterator<Long2ObjectMap.Entry<int[]>> objectIterator = heightmap.unsafeGetMap().long2ObjectEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<int[]> entry = objectIterator.next();
/* 113 */       int cx = class_1923.method_8325(entry.getLongKey()) * 16;
/* 114 */       int cz = class_1923.method_8332(entry.getLongKey()) * 16;
/*     */       
/* 116 */       int index = 0;
/* 117 */       for (int z = 0; z < 16; z++) {
/* 118 */         for (int x = 0; x < 16; x++) {
/* 119 */           int v = ((int[])entry.getValue())[index];
/* 120 */           if (v != Integer.MIN_VALUE)
/* 121 */             if (!set.contains(cx + x, v + 1, cz + z)) {
/* 122 */               ((int[])entry.getValue())[index] = Integer.MAX_VALUE;
/*     */             } else {
/* 124 */               if (cx + x < minX) minX = cx + x; 
/* 125 */               if (cz + z < minZ) minZ = cz + z; 
/* 126 */               if (cx + x > maxX) maxX = cx + x; 
/* 127 */               if (cz + z > maxZ) maxZ = cz + z;
/*     */             
/*     */             }  
/* 130 */           index++;
/*     */         } 
/*     */       }  }
/*     */ 
/*     */     
/* 135 */     if (maxX < minX || maxZ < minZ)
/* 136 */       return;  doSmoothSnow(heightmap, minX, maxX, minZ, maxZ, blockRegion);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void doSmoothSnow(Position2dToIntMap heightmap, int minX, int maxX, int minZ, int maxZ, ChunkedBlockRegion blockRegion) {
/* 141 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/* 142 */     class_638 class_638 = (class_310.method_1551()).field_1687;
/*     */     
/* 144 */     int sizeX = maxX - minX + 1;
/* 145 */     int sizeZ = maxZ - minZ + 1;
/*     */     
/* 147 */     int[] distancesUpper = new int[(sizeX + 2) * (sizeZ + 2)];
/* 148 */     Arrays.fill(distancesUpper, 2147483647);
/* 149 */     int[] distancesLower = new int[(sizeX + 2) * (sizeZ + 2)];
/* 150 */     Arrays.fill(distancesLower, 2147483647);
/*     */     
/* 152 */     int xIndexOffset = sizeZ + 2;
/* 153 */     int zIndexOffset = 1;
/*     */     
/*     */     int x;
/* 156 */     for (x = 0; x < sizeX; x++) {
/* 157 */       for (int k = 0; k < sizeZ; k++) {
/* 158 */         int index = (x + 1) * xIndexOffset + (k + 1) * zIndexOffset;
/*     */         
/* 160 */         int height = heightmap.get(minX + x, minZ + k);
/* 161 */         int heightNeighborPX = heightmap.get(minX + x + 1, minZ + k);
/* 162 */         int heightNeighborPZ = heightmap.get(minX + x, minZ + k + 1);
/* 163 */         int heightNeighborNX = heightmap.get(minX + x - 1, minZ + k);
/* 164 */         int heightNeighborNZ = heightmap.get(minX + x, minZ + k - 1);
/*     */         
/* 166 */         int minNeighborHeight = Math.min(heightNeighborPX, Math.min(heightNeighborPZ, Math.min(heightNeighborNX, heightNeighborNZ)));
/*     */         
/* 168 */         boolean hasUpperNeighbor = false;
/* 169 */         if (heightNeighborPX > height && class_638.method_8320((class_2338)mutableBlockPos.method_10103(minX + x + 1, height + 1, minZ + k)).method_51366()) {
/* 170 */           hasUpperNeighbor = true;
/* 171 */         } else if (heightNeighborPZ > height && class_638.method_8320((class_2338)mutableBlockPos.method_10103(minX + x, height + 1, minZ + k + 1)).method_51366()) {
/* 172 */           hasUpperNeighbor = true;
/* 173 */         } else if (heightNeighborNX > height && class_638.method_8320((class_2338)mutableBlockPos.method_10103(minX + x - 1, height + 1, minZ + k)).method_51366()) {
/* 174 */           hasUpperNeighbor = true;
/* 175 */         } else if (heightNeighborNZ > height && class_638.method_8320((class_2338)mutableBlockPos.method_10103(minX + x, height + 1, minZ + k - 1)).method_51366()) {
/* 176 */           hasUpperNeighbor = true;
/*     */         } 
/*     */         
/* 179 */         if (hasUpperNeighbor) {
/* 180 */           distancesUpper[index] = 1;
/*     */         } else {
/* 182 */           int least = Integer.MAX_VALUE;
/*     */           
/* 184 */           if (heightNeighborNX == height) {
/* 185 */             int neighbor = distancesUpper[index - xIndexOffset];
/* 186 */             if (neighbor != Integer.MAX_VALUE && neighbor + 1 < least) {
/* 187 */               least = neighbor + 1;
/*     */             }
/*     */           } 
/*     */           
/* 191 */           if (heightNeighborNZ == height) {
/* 192 */             int neighbor = distancesUpper[index - zIndexOffset];
/* 193 */             if (neighbor != Integer.MAX_VALUE && neighbor + 1 < least) {
/* 194 */               least = neighbor + 1;
/*     */             }
/*     */           } 
/*     */           
/* 198 */           distancesUpper[index] = least;
/*     */         } 
/*     */         
/* 201 */         if (minNeighborHeight < height) {
/* 202 */           distancesLower[index] = 1;
/*     */         } else {
/* 204 */           int least = Integer.MAX_VALUE;
/*     */           
/* 206 */           if (heightNeighborNX == height) {
/* 207 */             int neighbor = distancesLower[index - xIndexOffset];
/* 208 */             if (neighbor != Integer.MAX_VALUE && neighbor + 1 < least) {
/* 209 */               least = neighbor + 1;
/*     */             }
/*     */           } 
/*     */           
/* 213 */           if (heightNeighborNZ == height) {
/* 214 */             int neighbor = distancesLower[index - zIndexOffset];
/* 215 */             if (neighbor != Integer.MAX_VALUE && neighbor + 1 < least) {
/* 216 */               least = neighbor + 1;
/*     */             }
/*     */           } 
/*     */           
/* 220 */           distancesLower[index] = least;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 226 */     for (x = sizeX - 1; x >= 0; x--) {
/* 227 */       for (int k = sizeZ - 1; k >= 0; k--) {
/* 228 */         int index = (x + 1) * xIndexOffset + (k + 1) * zIndexOffset;
/*     */         
/* 230 */         int height = heightmap.get(minX + x, minZ + k);
/* 231 */         int heightNeighborPX = heightmap.get(minX + x + 1, minZ + k);
/* 232 */         int heightNeighborPZ = heightmap.get(minX + x, minZ + k + 1);
/*     */ 
/*     */         
/* 235 */         int least = distancesUpper[index];
/*     */         
/* 237 */         if (heightNeighborPX == height) {
/* 238 */           int neighborX = distancesUpper[index + xIndexOffset];
/* 239 */           if (neighborX != Integer.MAX_VALUE && neighborX + 1 < least) {
/* 240 */             least = neighborX + 1;
/*     */           }
/*     */         } 
/*     */         
/* 244 */         if (heightNeighborPZ == height) {
/* 245 */           int neighborZ = distancesUpper[index + zIndexOffset];
/* 246 */           if (neighborZ != Integer.MAX_VALUE && neighborZ + 1 < least) {
/* 247 */             least = neighborZ + 1;
/*     */           }
/*     */         } 
/*     */         
/* 251 */         distancesUpper[index] = least;
/*     */ 
/*     */         
/* 254 */         least = distancesLower[index];
/*     */         
/* 256 */         if (heightNeighborPX == height) {
/* 257 */           int neighborX = distancesLower[index + xIndexOffset];
/* 258 */           if (neighborX != Integer.MAX_VALUE && neighborX + 1 < least) {
/* 259 */             least = neighborX + 1;
/*     */           }
/*     */         } 
/*     */         
/* 263 */         if (heightNeighborPZ == height) {
/* 264 */           int neighborZ = distancesLower[index + zIndexOffset];
/* 265 */           if (neighborZ != Integer.MAX_VALUE && neighborZ + 1 < least) {
/* 266 */             least = neighborZ + 1;
/*     */           }
/*     */         } 
/*     */         
/* 270 */         distancesLower[index] = least;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 275 */     for (x = 0; x < sizeX; x++) {
/* 276 */       for (int k = 0; k < sizeZ; k++) {
/* 277 */         int index = (x + 1) * xIndexOffset + (k + 1) * zIndexOffset;
/*     */         
/* 279 */         int height = heightmap.get(minX + x, minZ + k);
/* 280 */         int heightNeighborNX = heightmap.get(minX + x - 1, minZ + k);
/* 281 */         int heightNeighborNZ = heightmap.get(minX + x, minZ + k - 1);
/*     */ 
/*     */         
/* 284 */         int least = distancesUpper[index];
/*     */         
/* 286 */         if (heightNeighborNX == height) {
/* 287 */           int neighborX = distancesUpper[index - xIndexOffset];
/* 288 */           if (neighborX != Integer.MAX_VALUE && neighborX + 1 < least) {
/* 289 */             least = neighborX + 1;
/*     */           }
/*     */         } 
/*     */         
/* 293 */         if (heightNeighborNZ == height) {
/* 294 */           int neighborZ = distancesUpper[index - zIndexOffset];
/* 295 */           if (neighborZ != Integer.MAX_VALUE && neighborZ + 1 < least) {
/* 296 */             least = neighborZ + 1;
/*     */           }
/*     */         } 
/*     */         
/* 300 */         distancesUpper[index] = least;
/*     */ 
/*     */         
/* 303 */         least = distancesLower[index];
/*     */         
/* 305 */         if (heightNeighborNX == height) {
/* 306 */           int neighborX = distancesLower[index - xIndexOffset];
/* 307 */           if (neighborX != Integer.MAX_VALUE && neighborX + 1 < least) {
/* 308 */             least = neighborX + 1;
/*     */           }
/*     */         } 
/*     */         
/* 312 */         if (heightNeighborNZ == height) {
/* 313 */           int neighborZ = distancesLower[index - zIndexOffset];
/* 314 */           if (neighborZ != Integer.MAX_VALUE && neighborZ + 1 < least) {
/* 315 */             least = neighborZ + 1;
/*     */           }
/*     */         } 
/*     */         
/* 319 */         distancesLower[index] = least;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 324 */     for (x = sizeX - 1; x >= 0; x--) {
/* 325 */       for (int k = sizeZ - 1; k >= 0; k--) {
/* 326 */         int index = (x + 1) * xIndexOffset + (k + 1) * zIndexOffset;
/*     */         
/* 328 */         int height = heightmap.get(minX + x, minZ + k);
/* 329 */         int heightNeighborPX = heightmap.get(minX + x + 1, minZ + k);
/* 330 */         int heightNeighborPZ = heightmap.get(minX + x, minZ + k + 1);
/*     */ 
/*     */         
/* 333 */         int least = distancesUpper[index];
/*     */         
/* 335 */         if (heightNeighborPX == height) {
/* 336 */           int neighborX = distancesUpper[index + xIndexOffset];
/* 337 */           if (neighborX != Integer.MAX_VALUE && neighborX + 1 < least) {
/* 338 */             least = neighborX + 1;
/*     */           }
/*     */         } 
/*     */         
/* 342 */         if (heightNeighborPZ == height) {
/* 343 */           int neighborZ = distancesUpper[index + zIndexOffset];
/* 344 */           if (neighborZ != Integer.MAX_VALUE && neighborZ + 1 < least) {
/* 345 */             least = neighborZ + 1;
/*     */           }
/*     */         } 
/*     */         
/* 349 */         distancesUpper[index] = least;
/*     */ 
/*     */         
/* 352 */         least = distancesLower[index];
/*     */         
/* 354 */         if (heightNeighborPX == height) {
/* 355 */           int neighborX = distancesLower[index + xIndexOffset];
/* 356 */           if (neighborX != Integer.MAX_VALUE && neighborX + 1 < least) {
/* 357 */             least = neighborX + 1;
/*     */           }
/*     */         } 
/*     */         
/* 361 */         if (heightNeighborPZ == height) {
/* 362 */           int neighborZ = distancesLower[index + zIndexOffset];
/* 363 */           if (neighborZ != Integer.MAX_VALUE && neighborZ + 1 < least) {
/* 364 */             least = neighborZ + 1;
/*     */           }
/*     */         } 
/*     */         
/* 368 */         distancesLower[index] = least;
/*     */       } 
/*     */     } 
/*     */     
/* 372 */     int[][] distanceLookup = { { 4 }, { 2, 6 }, { 1, 3, 6 }, { 1, 3, 5, 7 }, { 1, 3, 4, 5, 7 }, { 1, 2, 4, 5, 6, 7 }, { 1, 2, 3, 4, 5, 6, 7 }, { 1, 2, 3, 4, 4, 5, 6, 7 } };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 383 */     Position2dToIntMap snowHeight = new Position2dToIntMap(-2147483648);
/*     */     int j;
/* 385 */     for (j = minX; j <= maxX; j++) {
/* 386 */       for (int k = minZ; k <= maxZ; k++) {
/* 387 */         int y = heightmap.get(j, k);
/* 388 */         if (y != Integer.MIN_VALUE && y != Integer.MAX_VALUE) {
/* 389 */           y++;
/*     */           
/* 391 */           int index = (j - minX + 1) * xIndexOffset + (k - minZ + 1) * zIndexOffset;
/* 392 */           int upperDistance = distancesUpper[index];
/* 393 */           int lowerDistance = distancesLower[index];
/*     */           
/* 395 */           if (upperDistance == Integer.MAX_VALUE) {
/* 396 */             if (lowerDistance != Integer.MAX_VALUE) {
/* 397 */               snowHeight.put(j, k, Math.min(8, lowerDistance));
/*     */             }
/*     */           }
/* 400 */           else if (lowerDistance == Integer.MAX_VALUE) {
/* 401 */             snowHeight.put(j, k, 9 - Math.min(8, upperDistance));
/*     */           } else {
/*     */             float layers1;
/*     */ 
/*     */             
/* 406 */             if (lowerDistance + upperDistance >= 8) {
/* 407 */               layers1 = (lowerDistance - 1) / (lowerDistance + upperDistance - 2) * 7.0F + 1.0F;
/*     */             } else {
/* 409 */               layers1 = distanceLookup[lowerDistance + upperDistance - 2][lowerDistance - 1];
/*     */             } 
/*     */             
/* 412 */             int layers = Math.round(layers1);
/* 413 */             if (layers < 1) layers = 1; 
/* 414 */             if (layers > 8) layers = 8; 
/* 415 */             snowHeight.put(j, k, layers);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 420 */     for (j = minX; j <= maxX; j++) {
/* 421 */       int minHalfZ = Integer.MIN_VALUE;
/* 422 */       int minHalfZPosY = Integer.MIN_VALUE;
/*     */       
/* 424 */       int leftSnowHeight = 0;
/* 425 */       int leftY = Integer.MIN_VALUE;
/*     */       
/* 427 */       int currLeftSnowHeight = 0;
/* 428 */       int currLeftY = Integer.MIN_VALUE;
/*     */       
/* 430 */       for (int k = minZ;; k++);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       continue;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 530 */     for (int z = minZ; z <= maxZ; z++) {
/* 531 */       int minHalfX = Integer.MIN_VALUE;
/* 532 */       int minHalfXPosY = Integer.MIN_VALUE;
/*     */       
/* 534 */       int leftSnowHeight = 0;
/* 535 */       int leftY = Integer.MIN_VALUE;
/*     */       
/* 537 */       int currLeftSnowHeight = 0;
/* 538 */       int currLeftY = Integer.MIN_VALUE;
/*     */       
/* 540 */       for (int k = minX;; k++);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       continue;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 643 */     for (int i = minX; i <= maxX; i++) {
/* 644 */       for (int k = minZ; k <= maxZ; k++) {
/* 645 */         int y = heightmap.get(i, k);
/* 646 */         if (y != Integer.MIN_VALUE && y != Integer.MAX_VALUE) {
/* 647 */           y++;
/*     */           
/* 649 */           class_2680 replacingBlock = class_638.method_8320((class_2338)mutableBlockPos.method_10103(i, y, k));
/* 650 */           if (replacingBlock.method_26215() || replacingBlock.method_26204() == class_2246.field_10477) {
/*     */             
/* 652 */             int snowHeightValue = snowHeight.get(i, k);
/* 653 */             if (snowHeightValue >= 1 && snowHeightValue <= 8) {
/* 654 */               blockRegion.addBlock(i, y, k, (class_2680)class_2246.field_10477.method_9564()
/* 655 */                   .method_11657((class_2769)class_2741.field_12536, Integer.valueOf(snowHeightValue)));
/*     */ 
/*     */               
/* 658 */               class_2680 below = class_638.method_8320((class_2338)mutableBlockPos.method_10103(i, y - 1, k));
/* 659 */               if (below.method_28498((class_2769)class_2741.field_12512))
/* 660 */                 blockRegion.addBlock(i, y - 1, k, (class_2680)below.method_11657((class_2769)class_2741.field_12512, Boolean.valueOf(true))); 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 666 */     String blockCountString = NumberFormat.getNumberInstance().format(blockRegion.count());
/* 667 */     RegionHelper.pushBlockRegionChange(blockRegion, "Smooth Snow (" + blockCountString + " blocks)");
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\operations\smooth\SmoothSnow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */