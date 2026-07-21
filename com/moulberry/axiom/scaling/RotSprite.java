/*     */ package com.moulberry.axiom.scaling;
/*     */ 
/*     */ import com.google.common.math.DoubleMath;
/*     */ import com.moulberry.axiom.collections.Position2ObjectMap;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.utils.BlockHelper;
/*     */ import java.math.RoundingMode;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2470;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector4f;
/*     */ 
/*     */ 
/*     */ public class RotSprite
/*     */ {
/*     */   public static ChunkedBlockRegion rotate(ChunkedBlockRegion in, float rotationX, float rotationY, float rotationZ) {
/*  21 */     ChunkedBlockRegion scaled = Scale3x.scale3x(in, false);
/*  22 */     Matrix4f matrix4f = new Matrix4f();
/*  23 */     matrix4f.rotateYXZ(rotationY, rotationX, rotationZ);
/*  24 */     return rotateCached(scaled, matrix4f);
/*     */   }
/*     */   
/*     */   public static ChunkedBlockRegion rotateCached(ChunkedBlockRegion scaled, Matrix4f matrix4f) {
/*  28 */     return rotateCachedWithOutput(scaled, matrix4f, new ChunkedBlockRegion(), 0, 0, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ChunkedBlockRegion rotateCachedWithOutput(ChunkedBlockRegion scaled, Matrix4f matrix4f, ChunkedBlockRegion out, int outputX, int outputY, int outputZ) {
/*  33 */     if (scaled.isEmpty()) {
/*  34 */       return out;
/*     */     }
/*     */     
/*  37 */     int minX = scaled.min().method_10263() / 3;
/*  38 */     int minY = scaled.min().method_10264() / 3;
/*  39 */     int minZ = scaled.min().method_10260() / 3;
/*  40 */     int maxX = scaled.max().method_10263() / 3;
/*  41 */     int maxY = scaled.max().method_10264() / 3;
/*  42 */     int maxZ = scaled.max().method_10260() / 3;
/*     */     
/*  44 */     int newMinX = Integer.MAX_VALUE;
/*  45 */     int newMinY = Integer.MAX_VALUE;
/*  46 */     int newMinZ = Integer.MAX_VALUE;
/*  47 */     int newMaxX = Integer.MIN_VALUE;
/*  48 */     int newMaxY = Integer.MIN_VALUE;
/*  49 */     int newMaxZ = Integer.MIN_VALUE;
/*     */     
/*  51 */     Vector4f vector4f = new Vector4f();
/*     */     int x;
/*  53 */     for (x = minX; x <= maxX; x = maxX) {
/*  54 */       int y; for (y = minY; y <= maxY; y = maxY) {
/*  55 */         int z; for (z = minZ; z <= maxZ; z = maxZ) {
/*  56 */           vector4f.set(x, y, z, 1.0F);
/*  57 */           matrix4f.transform(vector4f);
/*     */           
/*  59 */           newMinX = Math.min(newMinX, (int)Math.floor(vector4f.x));
/*  60 */           newMinY = Math.min(newMinY, (int)Math.floor(vector4f.y));
/*  61 */           newMinZ = Math.min(newMinZ, (int)Math.floor(vector4f.z));
/*  62 */           newMaxX = Math.max(newMaxX, (int)Math.ceil(vector4f.x));
/*  63 */           newMaxY = Math.max(newMaxY, (int)Math.ceil(vector4f.y));
/*  64 */           newMaxZ = Math.max(newMaxZ, (int)Math.ceil(vector4f.z));
/*  65 */           if (z == maxZ)
/*     */             break; 
/*  67 */         }  if (y == maxY)
/*     */           break; 
/*  69 */       }  if (x == maxX)
/*     */         break; 
/*     */     } 
/*  72 */     Matrix4f inverted = matrix4f.invert(new Matrix4f());
/*     */     
/*  74 */     Quaternionf dest = new Quaternionf();
/*  75 */     matrix4f.getNormalizedRotation(dest);
/*  76 */     Vector3f euler = dest.getEulerAnglesYXZ(new Vector3f());
/*     */     
/*  78 */     int rotationCount = Math.round((float)Math.toDegrees(euler.y) / 90.0F);
/*  79 */     rotationCount %= 4;
/*  80 */     if (rotationCount < 0) rotationCount += 4; 
/*  81 */     switch (rotationCount) { default: 
/*     */       case 1: 
/*     */       case 2: 
/*     */       case 3:
/*  85 */         break; }  class_2470 rotation = class_2470.field_11463;
/*     */ 
/*     */     
/*  88 */     PositionSet filled = new PositionSet();
/*     */     
/*  90 */     for (int i = newMinX; i <= newMaxX; i++) {
/*  91 */       for (int y = newMinY; y <= newMaxY; y++) {
/*  92 */         for (int z = newMinZ; z <= newMaxZ; z++) {
/*  93 */           vector4f.set(i, y, z, 1.0F);
/*  94 */           inverted.transform(vector4f);
/*     */           
/*  96 */           int sampleX = DoubleMath.roundToInt((vector4f.x * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/*  97 */           int sampleY = DoubleMath.roundToInt((vector4f.y * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/*  98 */           int sampleZ = DoubleMath.roundToInt((vector4f.z * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/*     */           
/* 100 */           class_2680 blockState = scaled.getBlockStateOrAir(sampleX, sampleY, sampleZ);
/* 101 */           if (!blockState.method_26215()) {
/* 102 */             out.addBlockWithoutDirty(i + outputX, y + outputY, z + outputZ, BlockHelper.rotate(blockState, rotation));
/* 103 */             filled.add(i, y, z);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 109 */     class_2680 air = class_2246.field_10124.method_9564();
/* 110 */     Position2ObjectMap<class_2680> additionalBlocks = new Position2ObjectMap(k -> new class_2680[4096]);
/*     */     
/* 112 */     for (int j = newMinX; j <= newMaxX; j++) {
/* 113 */       for (int y = newMinY; y <= newMaxY; y++) {
/* 114 */         int z; label145: for (z = newMinZ; z <= newMaxZ; z++) {
/* 115 */           if (out.getBlockStateOrAir(j + outputX, y + outputY, z + outputZ).method_26215()) {
/* 116 */             vector4f.set(j, y, z, 1.0F);
/* 117 */             inverted.transform(vector4f);
/*     */             
/* 119 */             int sampleX = DoubleMath.roundToInt((vector4f.x * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/* 120 */             int sampleY = DoubleMath.roundToInt((vector4f.y * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/* 121 */             int sampleZ = DoubleMath.roundToInt((vector4f.z * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/*     */ 
/*     */             
/* 124 */             for (int xo = -1; xo <= 1; xo++) {
/* 125 */               for (int yo = -1; yo <= 1; yo++) {
/* 126 */                 for (int zo = -1; zo <= 1; zo++) {
/* 127 */                   if (xo != 0 || yo != 0 || zo != 0)
/*     */                   {
/* 129 */                     if (!filled.contains(j + xo, y + yo, z + zo)) {
/*     */                       
/* 131 */                       int sum = Math.abs(xo) + Math.abs(yo) + Math.abs(zo);
/*     */                       
/* 133 */                       if (sum != 2 || (
/* 134 */                         (xo == 0) ? (
/* 135 */                         filled.contains(j, y + yo, z) || filled.contains(j, y, z + zo)) : (
/* 136 */                         (yo == 0) ? (
/* 137 */                         filled.contains(j + xo, y, z) || filled.contains(j, y, z + zo)) : (
/*     */                         
/* 139 */                         filled.contains(j + xo, y, z) || filled.contains(j, y + yo, z)))))
/*     */                       {
/*     */                         
/* 142 */                         if (sum != 3) {
/*     */                           
/* 144 */                           vector4f.set((j + xo), (y + yo), (z + zo), 1.0F);
/* 145 */                           inverted.transform(vector4f);
/*     */                           
/* 147 */                           int sampleX2 = DoubleMath.roundToInt((vector4f.x * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/* 148 */                           int sampleY2 = DoubleMath.roundToInt((vector4f.y * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/* 149 */                           int sampleZ2 = DoubleMath.roundToInt((vector4f.z * 3.0F + 1.0F), RoundingMode.HALF_DOWN);
/*     */                           
/* 151 */                           int offsetX = (sampleX2 > sampleX) ? 1 : -1;
/* 152 */                           int offsetY = (sampleY2 > sampleY) ? 1 : -1;
/* 153 */                           int offsetZ = (sampleZ2 > sampleZ) ? 1 : -1;
/*     */                           
/* 155 */                           class_2680 block = (sampleX == sampleX2) ? air : scaled.getBlockStateOrAir(sampleX + offsetX, sampleY, sampleZ);
/* 156 */                           if (block.method_26215()) block = (sampleY == sampleY2) ? air : scaled.getBlockStateOrAir(sampleX, sampleY + offsetY, sampleZ); 
/* 157 */                           if (block.method_26215()) block = (sampleZ == sampleZ2) ? air : scaled.getBlockStateOrAir(sampleX, sampleY, sampleZ + offsetZ); 
/* 158 */                           if (!block.method_26215()) {
/*     */                             
/* 160 */                             if (sampleX != sampleX2 && !scaled.getBlockStateOrAir(sampleX2 - offsetX, sampleY2, sampleZ2).method_26215()) {
/* 161 */                               additionalBlocks.put(j, y, z, block);
/*     */                               continue label145;
/*     */                             } 
/* 164 */                             if (sampleY != sampleY2 && !scaled.getBlockStateOrAir(sampleX2, sampleY2 - offsetY, sampleZ2).method_26215()) {
/* 165 */                               additionalBlocks.put(j, y, z, block);
/*     */                               continue label145;
/*     */                             } 
/* 168 */                             if (sampleZ != sampleZ2 && !scaled.getBlockStateOrAir(sampleX2, sampleY2, sampleZ2 - offsetZ).method_26215()) {
/* 169 */                               additionalBlocks.put(j, y, z, block); continue label145;
/*     */                             } 
/*     */                           } 
/*     */                         }  } 
/*     */                     }  } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 180 */     }  additionalBlocks.forEachEntry((x, y, z, block) -> {
/*     */           if (shouldUseAdditional(x, y, z, additionalBlocks, filled)) {
/*     */             out.addBlockWithoutDirty(x + outputX, y + outputY, z + outputZ, BlockHelper.rotate(block, rotation));
/*     */           }
/*     */         });
/*     */     
/* 186 */     out.dirtyAll();
/* 187 */     return out;
/*     */   }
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
/*     */   private static boolean shouldUseAdditional(int x, int y, int z, Position2ObjectMap<class_2680> additionalBlocks, PositionSet filled) {
/* 362 */     int neighbors = 0;
/*     */     
/* 364 */     if (additionalBlocks.get(x + 1, y, z) != null) neighbors++; 
/* 365 */     if (additionalBlocks.get(x - 1, y, z) != null) neighbors++; 
/* 366 */     if (additionalBlocks.get(x, y + 1, z) != null) neighbors++; 
/* 367 */     if (additionalBlocks.get(x, y - 1, z) != null) neighbors++; 
/* 368 */     if (additionalBlocks.get(x, y, z + 1) != null) neighbors++; 
/* 369 */     if (additionalBlocks.get(x, y, z - 1) != null) neighbors++;
/*     */     
/* 371 */     if (neighbors >= 2) return true;
/*     */     
/* 373 */     boolean plusX = false;
/* 374 */     boolean plusY = false;
/* 375 */     boolean plusZ = false;
/* 376 */     boolean zeroX = false;
/* 377 */     boolean zeroY = false;
/* 378 */     boolean zeroZ = false;
/* 379 */     boolean minusX = false;
/* 380 */     boolean minusY = false;
/* 381 */     boolean minusZ = false;
/*     */     
/* 383 */     for (int xo = -1; xo <= 1; xo++) {
/* 384 */       for (int yo = -1; yo <= 1; yo++) {
/* 385 */         for (int zo = -1; zo <= 1; zo++) {
/* 386 */           if (xo != 0 || yo != 0 || zo != 0)
/* 387 */             if (filled.contains(x + xo, y + yo, z + zo)) {
/* 388 */               if (xo == -1) minusX = true; 
/* 389 */               if (yo == -1) minusY = true; 
/* 390 */               if (zo == -1) minusZ = true; 
/* 391 */               if (xo == 0) zeroX = true; 
/* 392 */               if (yo == 0) zeroY = true; 
/* 393 */               if (zo == 0) zeroZ = true; 
/* 394 */               if (xo == 1) plusX = true; 
/* 395 */               if (yo == 1) plusY = true; 
/* 396 */               if (zo == 1) plusZ = true; 
/* 397 */             } else if (additionalBlocks.get(x + xo, y + yo, z + zo) != null) {
/* 398 */               if (xo == -1) minusX = true; 
/* 399 */               if (yo == -1) minusY = true; 
/* 400 */               if (zo == -1) minusZ = true; 
/* 401 */               if (xo == 1) plusX = true; 
/* 402 */               if (yo == 1) plusY = true; 
/* 403 */               if (zo == 1) plusZ = true;
/*     */             
/*     */             }  
/*     */         } 
/*     */       } 
/*     */     } 
/* 409 */     if (plusX && !zeroX && minusX) return true; 
/* 410 */     if (plusY && !zeroY && minusY) return true; 
/* 411 */     if (plusZ && !zeroZ && minusZ) return true;
/*     */     
/* 413 */     return false;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\scaling\RotSprite.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */