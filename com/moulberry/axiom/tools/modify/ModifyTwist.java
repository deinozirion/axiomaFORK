/*     */ package com.moulberry.axiom.tools.modify;
/*     */ 
/*     */ import com.moulberry.axiom.clipboard.Selection;
/*     */ import com.moulberry.axiom.clipboard.SelectionBuffer;
/*     */ import com.moulberry.axiom.funcinterfaces.TriIntPredicate;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_2680;
/*     */ import net.minecraft.class_310;
/*     */ import net.minecraft.class_638;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector4f;
/*     */ 
/*     */ public class ModifyTwist
/*     */ {
/*     */   public static ChunkedBlockRegion twist(float angleDegrees, float axisX, float axisY, float axisZ, TriIntPredicate mask) {
/*  19 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  20 */     class_2338 max = selectionBuffer.max();
/*  21 */     class_2338 min = selectionBuffer.min();
/*  22 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/*  23 */       return null;
/*     */     }
/*     */     
/*  26 */     int offsetX = Math.floorDiv(max.method_10263() + min.method_10263(), 2);
/*  27 */     int offsetY = Math.floorDiv(max.method_10264() + min.method_10264(), 2);
/*  28 */     int offsetZ = Math.floorDiv(max.method_10260() + min.method_10260(), 2);
/*     */     
/*  30 */     float minDot = Float.MAX_VALUE;
/*  31 */     float maxDot = Float.MIN_VALUE;
/*     */     
/*  33 */     int minX = min.method_10263();
/*  34 */     int minY = min.method_10264();
/*  35 */     int minZ = min.method_10260();
/*  36 */     int maxX = max.method_10263();
/*  37 */     int maxY = max.method_10264();
/*  38 */     int maxZ = max.method_10260();
/*     */     int x;
/*  40 */     for (x = minX; x <= maxX; x = maxX) {
/*  41 */       int y; for (y = minY; y <= maxY; y = maxY) {
/*  42 */         int z; for (z = minZ; z <= maxZ; z = maxZ) {
/*  43 */           float dot = (x - offsetX) * axisX + (y - offsetY) * axisY + (z - offsetZ) * axisZ;
/*     */           
/*  45 */           minDot = Math.min(minDot, dot);
/*  46 */           maxDot = Math.max(maxDot, dot);
/*     */           
/*  48 */           if (z == maxZ)
/*     */             break; 
/*  50 */         }  if (y == maxY)
/*     */           break; 
/*  52 */       }  if (x == maxX)
/*     */         break; 
/*     */     } 
/*  55 */     if ((maxDot - minDot) < 1.0E-4D) {
/*  56 */       return null;
/*     */     }
/*     */     
/*  59 */     if (selectionBuffer instanceof SelectionBuffer.AABB)
/*  60 */       return twistAABB(angleDegrees, axisX, axisY, axisZ, offsetX, offsetY, offsetZ, minDot, maxDot, mask); 
/*  61 */     if (selectionBuffer instanceof SelectionBuffer.Set) { SelectionBuffer.Set set = (SelectionBuffer.Set)selectionBuffer;
/*  62 */       return twistSet(angleDegrees, axisX, axisY, axisZ, offsetX, offsetY, offsetZ, minDot, maxDot, mask, set); }
/*     */     
/*  64 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static ChunkedBlockRegion twistAABB(float angleDegrees, float axisX, float axisY, float axisZ, int offsetX, int offsetY, int offsetZ, float minDot, float maxDot, TriIntPredicate mask) {
/*  70 */     class_638 level = (class_310.method_1551()).field_1687;
/*  71 */     if (level == null) {
/*  72 */       return null;
/*     */     }
/*     */     
/*  75 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/*  76 */     class_2338 max = selectionBuffer.max();
/*  77 */     class_2338 min = selectionBuffer.min();
/*  78 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/*  79 */       return null;
/*     */     }
/*     */     
/*  82 */     int minX = min.method_10263();
/*  83 */     int minY = min.method_10264();
/*  84 */     int minZ = min.method_10260();
/*  85 */     int maxX = max.method_10263();
/*  86 */     int maxY = max.method_10264();
/*  87 */     int maxZ = max.method_10260();
/*     */     
/*  89 */     ChunkedBlockRegion out = new ChunkedBlockRegion();
/*     */     
/*  91 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/*  93 */     int newMinX = Integer.MAX_VALUE;
/*  94 */     int newMinY = Integer.MAX_VALUE;
/*  95 */     int newMinZ = Integer.MAX_VALUE;
/*  96 */     int newMaxX = Integer.MIN_VALUE;
/*  97 */     int newMaxY = Integer.MIN_VALUE;
/*  98 */     int newMaxZ = Integer.MIN_VALUE;
/*     */     
/* 100 */     Vector4f vector4f = new Vector4f();
/* 101 */     Matrix4f matrix = new Matrix4f();
/*     */     
/* 103 */     for (int x = minX; x <= maxX; x++) {
/* 104 */       for (int y = minY; y <= maxY; y++) {
/* 105 */         for (int z = minZ; z <= maxZ; z++) {
/* 106 */           float dot = (x - offsetX) * axisX + (y - offsetY) * axisY + (z - offsetZ) * axisZ;
/* 107 */           float angle = (float)Math.toRadians(angleDegrees) * (dot - minDot) / (maxDot - minDot);
/* 108 */           matrix.rotation(angle, axisX, axisY, axisZ);
/*     */           
/* 110 */           if (mask.test(x, y, z)) {
/* 111 */             out.addBlockIfNotPresent(x, y, z, class_2246.field_10124.method_9564());
/*     */           }
/*     */           
/* 114 */           vector4f.set((x - offsetX), (y - offsetY), (z - offsetZ), 1.0F);
/* 115 */           matrix.transform(vector4f);
/*     */           
/* 117 */           newMinX = Math.min(newMinX, (int)Math.floor(vector4f.x));
/* 118 */           newMinY = Math.min(newMinY, (int)Math.floor(vector4f.y));
/* 119 */           newMinZ = Math.min(newMinZ, (int)Math.floor(vector4f.z));
/* 120 */           newMaxX = Math.max(newMaxX, (int)Math.ceil(vector4f.x));
/* 121 */           newMaxY = Math.max(newMaxY, (int)Math.ceil(vector4f.y));
/* 122 */           newMaxZ = Math.max(newMaxZ, (int)Math.ceil(vector4f.z));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 127 */     class_2350[] directions = class_2350.values();
/*     */     
/* 129 */     for (int i = newMinX; i <= newMaxX; i++) {
/* 130 */       for (int y = newMinY; y <= newMaxY; y++) {
/* 131 */         for (int z = newMinZ; z <= newMaxZ; z++) {
/* 132 */           float dot = i * axisX + y * axisY + z * axisZ;
/* 133 */           float angle = (float)Math.toRadians(angleDegrees) * (dot - minDot) / (maxDot - minDot);
/* 134 */           matrix.rotation(angle, axisX, axisY, axisZ);
/* 135 */           matrix.invert();
/*     */           
/* 137 */           vector4f.set(i, y, z, 1.0F);
/* 138 */           matrix.transform(vector4f);
/*     */           
/* 140 */           int fromX = Math.round(vector4f.x) + offsetX;
/* 141 */           int fromY = Math.round(vector4f.y) + offsetY;
/* 142 */           int fromZ = Math.round(vector4f.z) + offsetZ;
/*     */           
/* 144 */           if (fromX >= minX && fromX <= maxX && fromY >= minY && fromY <= maxY && fromZ >= minZ && fromZ <= maxZ) {
/* 145 */             class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(fromX, fromY, fromZ));
/*     */             
/* 147 */             if (!blockState.method_26215() && mask.test(i + offsetX, y + offsetY, z + offsetZ)) {
/* 148 */               out.addBlockWithoutDirty(i + offsetX, y + offsetY, z + offsetZ, blockState);
/*     */               
/*     */               continue;
/*     */             } 
/*     */           } 
/* 153 */           float currFloatX = vector4f.x;
/* 154 */           float currFloatY = vector4f.y;
/* 155 */           float currFloatZ = vector4f.z;
/*     */ 
/*     */           
/* 158 */           for (class_2350 direction : directions) {
/* 159 */             int nx = direction.method_10148();
/* 160 */             int ny = direction.method_10164();
/* 161 */             int nz = direction.method_10165();
/*     */             
/* 163 */             vector4f.set((i + nx), (y + ny), (z + nz), 1.0F);
/* 164 */             matrix.transform(vector4f);
/*     */             
/* 166 */             int neighborFromX = Math.round(vector4f.x) + offsetX;
/* 167 */             int neighborFromY = Math.round(vector4f.y) + offsetY;
/* 168 */             int neighborFromZ = Math.round(vector4f.z) + offsetZ;
/*     */ 
/*     */             
/* 171 */             int manhattanDistance = Math.abs(neighborFromX - fromX) + Math.abs(neighborFromY - fromY) + Math.abs(neighborFromZ - fromZ);
/* 172 */             if (manhattanDistance == 2) {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 177 */               float avgX = i + nx / 2.0F;
/* 178 */               float avgY = y + ny / 2.0F;
/* 179 */               float avgZ = z + nz / 2.0F;
/*     */               
/* 181 */               float dx = currFloatX - avgX;
/* 182 */               float dy = currFloatY - avgY;
/* 183 */               float dz = currFloatZ - avgZ;
/* 184 */               float currDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */               
/* 186 */               dx = vector4f.x - avgX;
/* 187 */               dy = vector4f.y - avgY;
/* 188 */               dz = vector4f.z - avgZ;
/* 189 */               if (currDistanceSq <= dx * dx + dy * dy + dz * dz) {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 194 */                 class_2680 neighborState = level.method_8320((class_2338)mutableBlockPos.method_10103(neighborFromX, neighborFromY, neighborFromZ));
/* 195 */                 if (neighborState.method_26215()) {
/*     */ 
/*     */ 
/*     */                   
/* 199 */                   int iterMinX = Math.min(fromX, neighborFromX);
/* 200 */                   int iterMaxX = Math.max(fromX, neighborFromX);
/* 201 */                   int iterMinY = Math.min(fromY, neighborFromY);
/* 202 */                   int iterMaxY = Math.max(fromY, neighborFromY);
/* 203 */                   int iterMinZ = Math.min(fromZ, neighborFromZ);
/* 204 */                   int iterMaxZ = Math.max(fromZ, neighborFromZ);
/*     */ 
/*     */                   
/* 207 */                   iterMinX = Math.max(iterMinX, minX);
/* 208 */                   iterMaxX = Math.min(iterMaxX, maxX);
/* 209 */                   iterMinY = Math.max(iterMinY, minY);
/* 210 */                   iterMaxY = Math.min(iterMaxY, maxY);
/* 211 */                   iterMinZ = Math.max(iterMinZ, minZ);
/* 212 */                   iterMaxZ = Math.min(iterMaxZ, maxZ);
/*     */                   
/* 214 */                   class_2680 closestBlock = null;
/* 215 */                   float closestDistanceSq = Float.MAX_VALUE;
/*     */                   
/* 217 */                   for (int x1 = iterMinX; x1 <= iterMaxX; x1++) {
/* 218 */                     for (int y1 = iterMinY; y1 <= iterMaxY; y1++) {
/* 219 */                       for (int z1 = iterMinZ; z1 <= iterMaxZ; z1++) {
/* 220 */                         if ((x1 != fromX || y1 != fromY || z1 != fromZ) && (
/* 221 */                           x1 != neighborFromX || y1 != neighborFromY || z1 != neighborFromZ)) {
/*     */                           
/* 223 */                           class_2680 intermediate = level.method_8320((class_2338)mutableBlockPos.method_10103(x1, y1, z1));
/* 224 */                           if (!intermediate.method_26215()) {
/* 225 */                             dx = currFloatX - x1;
/* 226 */                             dy = currFloatY - y1;
/* 227 */                             dz = currFloatZ - z1;
/* 228 */                             float intermediateDistanceSq = dx * dx + dy * dy + dz * dz;
/* 229 */                             if (closestBlock == null || intermediateDistanceSq < closestDistanceSq) {
/* 230 */                               closestBlock = intermediate;
/* 231 */                               closestDistanceSq = intermediateDistanceSq;
/*     */                             } 
/*     */                           } 
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/* 238 */                   if (closestBlock != null && !closestBlock.method_26215() && mask.test(i + offsetX, y + offsetY, z + offsetZ)) {
/* 239 */                     out.addBlockWithoutDirty(i + offsetX, y + offsetY, z + offsetZ, closestBlock); break;
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }  continue;
/*     */         } 
/*     */       } 
/* 247 */     }  return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static ChunkedBlockRegion twistSet(float angleDegrees, float axisX, float axisY, float axisZ, int offsetX, int offsetY, int offsetZ, float minDot, float maxDot, TriIntPredicate mask, SelectionBuffer.Set set) {
/* 253 */     class_638 level = (class_310.method_1551()).field_1687;
/* 254 */     if (level == null) {
/* 255 */       return null;
/*     */     }
/*     */     
/* 258 */     SelectionBuffer selectionBuffer = Selection.getSelectionBuffer();
/* 259 */     class_2338 max = selectionBuffer.max();
/* 260 */     class_2338 min = selectionBuffer.min();
/* 261 */     if (selectionBuffer.isEmpty() || max == null || min == null) {
/* 262 */       return null;
/*     */     }
/*     */     
/* 265 */     int minX = min.method_10263();
/* 266 */     int minY = min.method_10264();
/* 267 */     int minZ = min.method_10260();
/* 268 */     int maxX = max.method_10263();
/* 269 */     int maxY = max.method_10264();
/* 270 */     int maxZ = max.method_10260();
/*     */     
/* 272 */     ChunkedBlockRegion out = new ChunkedBlockRegion();
/*     */     
/* 274 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     class MinMaxWrapper
/*     */     {
/* 277 */       int newMinX = Integer.MAX_VALUE;
/* 278 */       int newMinY = Integer.MAX_VALUE;
/* 279 */       int newMinZ = Integer.MAX_VALUE;
/* 280 */       int newMaxX = Integer.MIN_VALUE;
/* 281 */       int newMaxY = Integer.MIN_VALUE;
/* 282 */       int newMaxZ = Integer.MIN_VALUE;
/*     */     };
/* 284 */     MinMaxWrapper wrapper = new MinMaxWrapper();
/*     */     
/* 286 */     Vector4f vector4f = new Vector4f();
/* 287 */     Matrix4f matrix = new Matrix4f();
/*     */     
/* 289 */     set.forEach((x, y, z) -> {
/*     */           float dot = (x - offsetX) * axisX + (y - offsetY) * axisY + (z - offsetZ) * axisZ;
/*     */           
/*     */           float angle = (float)Math.toRadians(angleDegrees) * (dot - minDot) / (maxDot - minDot);
/*     */           
/*     */           matrix.rotation(angle, axisX, axisY, axisZ);
/*     */           
/*     */           if (mask.test(x, y, z)) {
/*     */             out.addBlockIfNotPresent(x, y, z, class_2246.field_10124.method_9564());
/*     */           }
/*     */           
/*     */           vector4f.set((x - offsetX), (y - offsetY), (z - offsetZ), 1.0F);
/*     */           matrix.transform(vector4f);
/*     */           wrapper.newMinX = Math.min(wrapper.newMinX, (int)Math.floor(vector4f.x));
/*     */           wrapper.newMinY = Math.min(wrapper.newMinY, (int)Math.floor(vector4f.y));
/*     */           wrapper.newMinZ = Math.min(wrapper.newMinZ, (int)Math.floor(vector4f.z));
/*     */           wrapper.newMaxX = Math.max(wrapper.newMaxX, (int)Math.ceil(vector4f.x));
/*     */           wrapper.newMaxY = Math.max(wrapper.newMaxY, (int)Math.ceil(vector4f.y));
/*     */           wrapper.newMaxZ = Math.max(wrapper.newMaxZ, (int)Math.ceil(vector4f.z));
/*     */         });
/* 309 */     int newMinX = wrapper.newMinX;
/* 310 */     int newMinY = wrapper.newMinY;
/* 311 */     int newMinZ = wrapper.newMinZ;
/* 312 */     int newMaxX = wrapper.newMaxX;
/* 313 */     int newMaxY = wrapper.newMaxY;
/* 314 */     int newMaxZ = wrapper.newMaxZ;
/*     */     
/* 316 */     class_2350[] directions = class_2350.values();
/*     */     
/* 318 */     for (int x = newMinX; x <= newMaxX; x++) {
/* 319 */       for (int y = newMinY; y <= newMaxY; y++) {
/* 320 */         for (int z = newMinZ; z <= newMaxZ; z++) {
/* 321 */           float dot = x * axisX + y * axisY + z * axisZ;
/* 322 */           float angle = (float)Math.toRadians(angleDegrees) * (dot - minDot) / (maxDot - minDot);
/* 323 */           matrix.rotation(angle, axisX, axisY, axisZ);
/* 324 */           matrix.invert();
/*     */           
/* 326 */           vector4f.set(x, y, z, 1.0F);
/* 327 */           matrix.transform(vector4f);
/*     */           
/* 329 */           int fromX = Math.round(vector4f.x) + offsetX;
/* 330 */           int fromY = Math.round(vector4f.y) + offsetY;
/* 331 */           int fromZ = Math.round(vector4f.z) + offsetZ;
/*     */           
/* 333 */           if (set.contains(fromX, fromY, fromZ)) {
/* 334 */             class_2680 blockState = level.method_8320((class_2338)mutableBlockPos.method_10103(fromX, fromY, fromZ));
/*     */             
/* 336 */             if (!blockState.method_26215() && mask.test(x + offsetX, y + offsetY, z + offsetZ)) {
/* 337 */               out.addBlockWithoutDirty(x + offsetX, y + offsetY, z + offsetZ, blockState);
/*     */               
/*     */               continue;
/*     */             } 
/*     */           } 
/* 342 */           float currFloatX = vector4f.x;
/* 343 */           float currFloatY = vector4f.y;
/* 344 */           float currFloatZ = vector4f.z;
/*     */ 
/*     */           
/* 347 */           for (class_2350 direction : directions) {
/* 348 */             int nx = direction.method_10148();
/* 349 */             int ny = direction.method_10164();
/* 350 */             int nz = direction.method_10165();
/*     */             
/* 352 */             vector4f.set((x + nx), (y + ny), (z + nz), 1.0F);
/* 353 */             matrix.transform(vector4f);
/*     */             
/* 355 */             int neighborFromX = Math.round(vector4f.x) + offsetX;
/* 356 */             int neighborFromY = Math.round(vector4f.y) + offsetY;
/* 357 */             int neighborFromZ = Math.round(vector4f.z) + offsetZ;
/*     */ 
/*     */             
/* 360 */             int manhattanDistance = Math.abs(neighborFromX - fromX) + Math.abs(neighborFromY - fromY) + Math.abs(neighborFromZ - fromZ);
/* 361 */             if (manhattanDistance == 2) {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 366 */               float avgX = x + nx / 2.0F;
/* 367 */               float avgY = y + ny / 2.0F;
/* 368 */               float avgZ = z + nz / 2.0F;
/*     */               
/* 370 */               float dx = currFloatX - avgX;
/* 371 */               float dy = currFloatY - avgY;
/* 372 */               float dz = currFloatZ - avgZ;
/* 373 */               float currDistanceSq = dx * dx + dy * dy + dz * dz;
/*     */               
/* 375 */               dx = vector4f.x - avgX;
/* 376 */               dy = vector4f.y - avgY;
/* 377 */               dz = vector4f.z - avgZ;
/* 378 */               if (currDistanceSq <= dx * dx + dy * dy + dz * dz) {
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 383 */                 class_2680 neighborState = level.method_8320((class_2338)mutableBlockPos.method_10103(neighborFromX, neighborFromY, neighborFromZ));
/* 384 */                 if (neighborState.method_26215()) {
/*     */ 
/*     */ 
/*     */                   
/* 388 */                   int iterMinX = Math.min(fromX, neighborFromX);
/* 389 */                   int iterMaxX = Math.max(fromX, neighborFromX);
/* 390 */                   int iterMinY = Math.min(fromY, neighborFromY);
/* 391 */                   int iterMaxY = Math.max(fromY, neighborFromY);
/* 392 */                   int iterMinZ = Math.min(fromZ, neighborFromZ);
/* 393 */                   int iterMaxZ = Math.max(fromZ, neighborFromZ);
/*     */                   
/* 395 */                   class_2680 closestBlock = null;
/* 396 */                   float closestDistanceSq = Float.MAX_VALUE;
/*     */                   
/* 398 */                   for (int x1 = iterMinX; x1 <= iterMaxX; x1++) {
/* 399 */                     for (int y1 = iterMinY; y1 <= iterMaxY; y1++) {
/* 400 */                       for (int z1 = iterMinZ; z1 <= iterMaxZ; z1++) {
/* 401 */                         if ((x1 != fromX || y1 != fromY || z1 != fromZ) && (
/* 402 */                           x1 != neighborFromX || y1 != neighborFromY || z1 != neighborFromZ) && 
/* 403 */                           set.contains(x1, y1, z1)) {
/*     */                           
/* 405 */                           class_2680 intermediate = level.method_8320((class_2338)mutableBlockPos.method_10103(x1, y1, z1));
/* 406 */                           if (!intermediate.method_26215()) {
/* 407 */                             dx = currFloatX - x1;
/* 408 */                             dy = currFloatY - y1;
/* 409 */                             dz = currFloatZ - z1;
/* 410 */                             float intermediateDistanceSq = dx * dx + dy * dy + dz * dz;
/* 411 */                             if (closestBlock == null || intermediateDistanceSq < closestDistanceSq) {
/* 412 */                               closestBlock = intermediate;
/* 413 */                               closestDistanceSq = intermediateDistanceSq;
/*     */                             } 
/*     */                           } 
/*     */                         } 
/*     */                       } 
/*     */                     } 
/*     */                   } 
/* 420 */                   if (closestBlock != null && !closestBlock.method_26215() && mask.test(x + offsetX, y + offsetY, z + offsetZ)) {
/* 421 */                     out.addBlockWithoutDirty(x + offsetX, y + offsetY, z + offsetZ, closestBlock); break;
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }  continue;
/*     */         } 
/*     */       } 
/* 429 */     }  return out;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\modify\ModifyTwist.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */