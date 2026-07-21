/*     */ package com.moulberry.axiom.rasterization;
/*     */ 
/*     */ import com.moulberry.axiom.funcinterfaces.BiFloatPredicate;
/*     */ import com.moulberry.axiom.funcinterfaces.TriIntPredicate;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import com.moulberry.axiom.tools.shape.TerrainDistanceField;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import net.minecraft.class_1937;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector2f;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ import org.joml.Vector3i;
/*     */ 
/*     */ public class RasterizationHelper {
/*     */   public static float finiteOrMaxValue(float input) {
/*  20 */     if (!Float.isFinite(input)) return Float.MAX_VALUE; 
/*  21 */     return input;
/*     */   }
/*     */   
/*     */   public static float calcInvRadiusSq(float radius) {
/*  25 */     float invRadiusSq = 1.0F / (radius + 0.5F) * (radius + 0.5F);
/*  26 */     if (!Float.isFinite(invRadiusSq)) invRadiusSq = Float.MAX_VALUE; 
/*  27 */     return invRadiusSq;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void planeCondition(Vector3i center, int diameterX, int diameterZ, Quaternionf quaternionf, BiFloatPredicate condition, TriIntConsumer accept) {
/*  33 */     Vector3f normal = new Vector3f(0.0F, 1.0F, 0.0F);
/*  34 */     Vector3f side = new Vector3f(1.0F, 0.0F, 0.0F);
/*  35 */     Vector3f up = new Vector3f(0.0F, 0.0F, 1.0F);
/*  36 */     quaternionf.transformInverse(normal);
/*  37 */     quaternionf.transformInverse(side);
/*  38 */     quaternionf.transformInverse(up);
/*     */     
/*  40 */     int centerX = center.x;
/*  41 */     int centerY = center.y;
/*  42 */     int centerZ = center.z;
/*  43 */     double normalX = Math.abs(normal.x());
/*  44 */     double normalY = Math.abs(normal.y());
/*  45 */     double normalZ = Math.abs(normal.z());
/*     */     
/*  47 */     float radiusX = (diameterX - 1) / 2.0F;
/*  48 */     float radiusZ = (diameterZ - 1) / 2.0F;
/*     */     
/*  50 */     float offsetX = -(radiusX % 1.0F) * side.x - radiusZ % 1.0F * up.x;
/*  51 */     float offsetY = -(radiusX % 1.0F) * side.y - radiusZ % 1.0F * up.y;
/*  52 */     float offsetZ = -(radiusX % 1.0F) * side.z - radiusZ % 1.0F * up.z;
/*     */     
/*  54 */     float planarK = -(offsetX * normal.x + offsetY * normal.y + offsetZ * normal.z);
/*     */     
/*  56 */     Vector3f minimum = new Vector3f();
/*  57 */     Vector3f maximum = new Vector3f();
/*     */     
/*  59 */     for (int x = -1; x <= 1; x += 2) {
/*  60 */       for (int z = -1; z <= 1; z += 2) {
/*  61 */         Vector3f pos = new Vector3f(radiusX * x, 0.0F, radiusZ * z);
/*  62 */         quaternionf.transformInverse(pos);
/*  63 */         if (pos.x < minimum.x) minimum.x = pos.x; 
/*  64 */         if (pos.y < minimum.y) minimum.y = pos.y; 
/*  65 */         if (pos.z < minimum.z) minimum.z = pos.z; 
/*  66 */         if (pos.x > maximum.x) maximum.x = pos.x; 
/*  67 */         if (pos.y > maximum.y) maximum.y = pos.y; 
/*  68 */         if (pos.z > maximum.z) maximum.z = pos.z;
/*     */       
/*     */       } 
/*     */     } 
/*  72 */     if (normalX > normalY && normalX > normalZ) {
/*  73 */       int minY = (int)Math.floor(minimum.y);
/*  74 */       int maxY = (int)Math.ceil(maximum.y);
/*  75 */       int minZ = (int)Math.floor(minimum.z);
/*  76 */       int maxZ = (int)Math.ceil(maximum.z);
/*     */       
/*  78 */       Vector3f vec = new Vector3f();
/*  79 */       for (int y = minY; y <= maxY; y++) {
/*  80 */         for (int z = minZ; z <= maxZ; z++) {
/*  81 */           float f1 = -((y + offsetY) * normal.y + (z + offsetZ) * normal.z + planarK) / normal.x;
/*     */           
/*  83 */           vec.set(f1, y + offsetY, z + offsetZ);
/*     */           
/*  85 */           float rx = side.dot((Vector3fc)vec);
/*  86 */           float rz = up.dot((Vector3fc)vec);
/*     */           
/*  88 */           if (condition.test(rx, rz)) {
/*  89 */             int roundedX = Math.round(f1);
/*  90 */             accept.accept(roundedX + centerX, y + centerY, z + centerZ);
/*     */           } 
/*     */         } 
/*     */       } 
/*  94 */     } else if (normalY > normalZ) {
/*  95 */       int minX = (int)Math.floor(minimum.x);
/*  96 */       int maxX = (int)Math.ceil(maximum.x);
/*  97 */       int minZ = (int)Math.floor(minimum.z);
/*  98 */       int maxZ = (int)Math.ceil(maximum.z);
/*     */       
/* 100 */       Vector3f vec = new Vector3f();
/* 101 */       for (int i = minX; i <= maxX; i++) {
/* 102 */         for (int z = minZ; z <= maxZ; z++) {
/* 103 */           float y = -((i + offsetX) * normal.x + (z + offsetZ) * normal.z + planarK) / normal.y;
/*     */           
/* 105 */           vec.set(i + offsetX, y, z + offsetZ);
/*     */           
/* 107 */           float rx = side.dot((Vector3fc)vec);
/* 108 */           float rz = up.dot((Vector3fc)vec);
/*     */           
/* 110 */           if (condition.test(rx, rz)) {
/* 111 */             int roundedY = Math.round(y);
/* 112 */             accept.accept(i + centerX, roundedY + centerY, z + centerZ);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/* 117 */       int minX = (int)Math.floor(minimum.x);
/* 118 */       int maxX = (int)Math.ceil(maximum.x);
/* 119 */       int minY = (int)Math.floor(minimum.y);
/* 120 */       int maxY = (int)Math.ceil(maximum.y);
/*     */       
/* 122 */       Vector3f vec = new Vector3f();
/* 123 */       for (int i = minX; i <= maxX; i++) {
/* 124 */         for (int y = minY; y <= maxY; y++) {
/* 125 */           float z = -((i + offsetX) * normal.x + (y + offsetY) * normal.y + planarK) / normal.z;
/*     */           
/* 127 */           vec.set(i + offsetX, y + offsetY, z);
/*     */           
/* 129 */           float rx = side.dot((Vector3fc)vec);
/* 130 */           float rz = up.dot((Vector3fc)vec);
/*     */           
/* 132 */           if (condition.test(rx, rz)) {
/* 133 */             int roundedZ = Math.round(z);
/* 134 */             accept.accept(i + centerX, y + centerY, roundedZ + centerZ);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void metaball(class_1937 level, ChunkedBlockRegion region, int metaballRange, class_2680 block, class_2338 center, int maxRadiusX, int maxRadiusY, int maxRadiusZ, TriIntPredicate insideShape) {
/* 143 */     class_2338.class_2339 mutableBlockPos = new class_2338.class_2339();
/*     */     
/* 145 */     int centerX = center.method_10263();
/* 146 */     int centerY = center.method_10264();
/* 147 */     int centerZ = center.method_10260();
/*     */     
/* 149 */     TerrainDistanceField.calculateChamferEuclideanTwo((x, y, z) -> level.method_8320((class_2338)mutableBlockPos.method_10103(x + centerX, y + centerY, z + centerZ)).method_51366(), insideShape, -maxRadiusX, -maxRadiusY, -maxRadiusZ, maxRadiusX, maxRadiusY, maxRadiusZ, (x, y, z, terrainDistance, shapeDistance) -> {
/*     */           if (shapeDistance <= 0.0F) {
/*     */             region.addBlock(x + centerX, y + centerY, z + centerZ, block);
/*     */             return;
/*     */           } 
/*     */           if (terrainDistance <= 0.0F) {
/*     */             return;
/*     */           }
/*     */           float terrainAmount = metaballRange / (metaballRange + terrainDistance * terrainDistance) - 1.0F / (1 + metaballRange);
/*     */           float shapeAmount = metaballRange / (metaballRange + shapeDistance * shapeDistance) - 1.0F / (1 + metaballRange);
/*     */           if (terrainAmount + shapeAmount >= 1.0F) {
/*     */             region.addBlock(x + centerX, y + centerY, z + centerZ, block);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static float sqr(float x) {
/* 172 */     return x * x;
/*     */   }
/*     */   
/*     */   private static float getRootEllipse(float r0, float z0, float z1, float g) {
/* 176 */     float n0 = r0 * z0;
/* 177 */     float s0 = z1 - 1.0F;
/* 178 */     float s1 = (g < 0.0F) ? 0.0F : ((float)Math.sqrt((n0 * n0 + z1 * z1)) - 1.0F);
/* 179 */     float s = 0.0F;
/* 180 */     for (int i = 0; i < 100; i++) {
/* 181 */       s = (s0 + s1) / 2.0F;
/* 182 */       if (s1 - s0 < 0.01F) {
/*     */         break;
/*     */       }
/* 185 */       float ratio0 = n0 / (s + r0);
/* 186 */       float ratio1 = z1 / (s + 1.0F);
/* 187 */       g = sqr(ratio0) + sqr(ratio1) - 1.0F;
/* 188 */       if (g > 0.0F) {
/* 189 */         s0 = s;
/* 190 */       } else if (g < 0.0F) {
/* 191 */         s1 = s;
/*     */       } else {
/*     */         break;
/*     */       } 
/*     */     } 
/* 196 */     return s;
/*     */   }
/*     */   
/*     */   public static float distancePointEllipse(float e0, float e1, float y0, float y1, @Nullable Vector2f intersection) {
/* 200 */     boolean swapped = false;
/* 201 */     if (e0 < e1) {
/* 202 */       float temp = e1;
/* 203 */       e1 = e0;
/* 204 */       e0 = temp;
/*     */       
/* 206 */       temp = y1;
/* 207 */       y1 = y0;
/* 208 */       y0 = temp;
/*     */       
/* 210 */       swapped = true;
/*     */     } 
/*     */     
/* 213 */     boolean negate0 = false;
/* 214 */     if (y0 < 0.0F) {
/* 215 */       y0 = -y0;
/* 216 */       negate0 = true;
/*     */     } 
/*     */     
/* 219 */     boolean negate1 = false;
/* 220 */     if (y1 < 0.0F) {
/* 221 */       y1 = -y1;
/* 222 */       negate1 = true;
/*     */     } 
/*     */     
/* 225 */     float distance = distancePointEllipseInner(e0, e1, y0, y1, intersection);
/*     */     
/* 227 */     if (intersection != null) {
/* 228 */       if (negate1) {
/* 229 */         intersection.y *= -1.0F;
/*     */       }
/* 231 */       if (negate0) {
/* 232 */         intersection.x *= -1.0F;
/*     */       }
/* 234 */       if (swapped) {
/* 235 */         float temp = intersection.x;
/* 236 */         intersection.x = intersection.y;
/* 237 */         intersection.y = temp;
/*     */       } 
/*     */     } 
/*     */     
/* 241 */     return distance;
/*     */   }
/*     */   
/*     */   private static float distancePointEllipseInner(float e0, float e1, float p0, float p1, @Nullable Vector2f intersection) {
/* 245 */     if (p1 > 0.0F) {
/* 246 */       if (p0 > 0.0F) {
/* 247 */         float z0 = p0 / e0;
/* 248 */         float z1 = p1 / e1;
/* 249 */         float g = sqr(z0) + sqr(z1) - 1.0F;
/* 250 */         if (g != 0.0F) {
/* 251 */           float r0 = sqr(e0 / e1);
/* 252 */           float sbar = getRootEllipse(r0, z0, z1, g);
/*     */           
/* 254 */           float c0 = r0 * p0 / (sbar + r0);
/* 255 */           float c1 = p1 / (sbar + 1.0F);
/*     */           
/* 257 */           if (intersection != null) intersection.set(c0, c1); 
/* 258 */           return (float)Math.sqrt((sqr(c0 - p0) + sqr(c1 - p1)));
/*     */         } 
/* 260 */         if (intersection != null) intersection.set(p0, p1); 
/* 261 */         return 0.0F;
/*     */       } 
/*     */       
/* 264 */       if (intersection != null) intersection.set(0.0F, e1); 
/* 265 */       return Math.abs(p1 - e1);
/*     */     } 
/*     */     
/* 268 */     float numer0 = e0 * p0;
/* 269 */     float denom0 = sqr(e0) - sqr(e1);
/* 270 */     if (numer0 < denom0) {
/* 271 */       float xde0 = numer0 / denom0;
/* 272 */       float c0 = e0 * xde0;
/* 273 */       float c1 = e1 * (float)Math.sqrt((1.0F - xde0 * xde0));
/* 274 */       if (intersection != null) intersection.set(c0, c1); 
/* 275 */       return (float)Math.sqrt((sqr(c0 - p0) + sqr(c1)));
/*     */     } 
/* 277 */     if (intersection != null) intersection.set(e0, 0.0F); 
/* 278 */     return Math.abs(p0 - e0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static float getRootEllipsoid(float r0, float r1, float z0, float z1, float z2, float g) {
/* 284 */     float n0 = r0 * z0;
/* 285 */     float n1 = r1 * z1;
/* 286 */     float s0 = z2 - 1.0F;
/* 287 */     float s1 = (g < 0.0F) ? 0.0F : ((float)Math.sqrt((n0 * n0 + n1 * n1 + z2 * z2)) - 1.0F);
/* 288 */     float s = 0.0F;
/* 289 */     for (int i = 0; i < 100; i++) {
/* 290 */       s = (s0 + s1) / 2.0F;
/* 291 */       if (s1 - s0 < 0.01F) {
/*     */         break;
/*     */       }
/* 294 */       float ratio0 = n0 / (s + r0);
/* 295 */       float ratio1 = n1 / (s + r1);
/* 296 */       float ratio2 = z2 / (s + 1.0F);
/* 297 */       g = sqr(ratio0) + sqr(ratio1) + sqr(ratio2) - 1.0F;
/* 298 */       if (g > 0.0F) {
/* 299 */         s0 = s;
/* 300 */       } else if (g < 0.0F) {
/* 301 */         s1 = s;
/*     */       } else {
/*     */         break;
/*     */       } 
/*     */     } 
/* 306 */     return s;
/*     */   }
/*     */   
/*     */   public static float distancePointEllipsoid(float e0, float e1, float e2, float y0, float y1, float y2, @Nullable Vector3f intersection) {
/* 310 */     boolean swapped01 = false;
/* 311 */     if (e0 < e1) {
/*     */       
/* 313 */       float temp = e1;
/* 314 */       e1 = e0;
/* 315 */       e0 = temp;
/*     */ 
/*     */       
/* 318 */       temp = y1;
/* 319 */       y1 = y0;
/* 320 */       y0 = temp;
/*     */       
/* 322 */       swapped01 = true;
/*     */     } 
/*     */     
/* 325 */     boolean swapped02 = false;
/* 326 */     if (e0 < e2) {
/*     */       
/* 328 */       float temp = e2;
/* 329 */       e2 = e0;
/* 330 */       e0 = temp;
/*     */ 
/*     */       
/* 333 */       temp = y2;
/* 334 */       y2 = y0;
/* 335 */       y0 = temp;
/*     */       
/* 337 */       swapped02 = true;
/*     */     } 
/*     */     
/* 340 */     boolean swapped12 = false;
/* 341 */     if (e1 < e2) {
/*     */       
/* 343 */       float temp = e2;
/* 344 */       e2 = e1;
/* 345 */       e1 = temp;
/*     */ 
/*     */       
/* 348 */       temp = y2;
/* 349 */       y2 = y1;
/* 350 */       y1 = temp;
/*     */       
/* 352 */       swapped12 = true;
/*     */     } 
/*     */     
/* 355 */     boolean negate0 = false;
/* 356 */     if (y0 < 0.0F) {
/* 357 */       y0 = -y0;
/* 358 */       negate0 = true;
/*     */     } 
/*     */     
/* 361 */     boolean negate1 = false;
/* 362 */     if (y1 < 0.0F) {
/* 363 */       y1 = -y1;
/* 364 */       negate1 = true;
/*     */     } 
/*     */     
/* 367 */     boolean negate2 = false;
/* 368 */     if (y2 < 0.0F) {
/* 369 */       y2 = -y2;
/* 370 */       negate2 = true;
/*     */     } 
/*     */     
/* 373 */     float distance = distancePointEllipsoidInner(e0, e1, e2, y0, y1, y2, intersection);
/*     */     
/* 375 */     if (intersection != null) {
/* 376 */       if (negate2) {
/* 377 */         intersection.z *= -1.0F;
/*     */       }
/* 379 */       if (negate1) {
/* 380 */         intersection.y *= -1.0F;
/*     */       }
/* 382 */       if (negate0) {
/* 383 */         intersection.x *= -1.0F;
/*     */       }
/* 385 */       if (swapped12) {
/* 386 */         float temp = intersection.y;
/* 387 */         intersection.y = intersection.z;
/* 388 */         intersection.z = temp;
/*     */       } 
/* 390 */       if (swapped02) {
/* 391 */         float temp = intersection.x;
/* 392 */         intersection.x = intersection.z;
/* 393 */         intersection.z = temp;
/*     */       } 
/* 395 */       if (swapped01) {
/* 396 */         float temp = intersection.x;
/* 397 */         intersection.x = intersection.y;
/* 398 */         intersection.y = temp;
/*     */       } 
/*     */     } 
/*     */     
/* 402 */     return distance;
/*     */   }
/*     */   
/*     */   private static float distancePointEllipsoidInner(float e0, float e1, float e2, float y0, float y1, float y2, @Nullable Vector3f intersection) {
/* 406 */     if (y2 > 0.0F) {
/* 407 */       if (y1 > 0.0F) {
/* 408 */         if (y0 > 0.0F) {
/* 409 */           float z0 = y0 / e0;
/* 410 */           float z1 = y1 / e1;
/* 411 */           float z2 = y2 / e2;
/* 412 */           float g = sqr(z0) + sqr(z1) + sqr(z2) - 1.0F;
/* 413 */           if (g != 0.0F) {
/* 414 */             float r0 = sqr(e0 / e2), r1 = sqr(e1 / e2);
/* 415 */             float sbar = getRootEllipsoid(r0, r1, z0, z1, z2, g);
/* 416 */             float x0 = r0 * y0 / (sbar + r0);
/* 417 */             float x1 = r1 * y1 / (sbar + r1);
/* 418 */             float x2 = y2 / (sbar + 1.0F);
/* 419 */             if (intersection != null) intersection.set(x0, x1, x2); 
/* 420 */             return (float)Math.sqrt((sqr(x0 - y0) + sqr(x1 - y1) + sqr(x2 - y2)));
/*     */           } 
/* 422 */           if (intersection != null) intersection.set(y0, y1, y2); 
/* 423 */           return 0.0F;
/*     */         } 
/*     */         
/* 426 */         if (intersection == null) {
/* 427 */           return distancePointEllipse(e1, e2, y1, y2, null);
/*     */         }
/* 429 */         Vector2f vector2f1 = new Vector2f();
/* 430 */         float f = distancePointEllipse(e1, e2, y1, y2, vector2f1);
/* 431 */         intersection.set(0.0F, vector2f1.x, vector2f1.y);
/* 432 */         return f;
/*     */       } 
/*     */ 
/*     */       
/* 436 */       if (y0 > 0.0F) {
/* 437 */         if (intersection == null) {
/* 438 */           return distancePointEllipse(e0, e2, y0, y2, null);
/*     */         }
/* 440 */         Vector2f vector2f1 = new Vector2f();
/* 441 */         float f = distancePointEllipse(e0, e2, y0, y2, vector2f1);
/* 442 */         intersection.set(vector2f1.x, 0.0F, vector2f1.y);
/* 443 */         return f;
/*     */       } 
/*     */       
/* 446 */       if (intersection != null) intersection.set(0.0F, 0.0F, e2); 
/* 447 */       return Math.abs(y2 - e2);
/*     */     } 
/*     */ 
/*     */     
/* 451 */     float denom0 = e0 * 0.0F - e2 * e2, denom1 = e1 * e1 - e2 * e2, numer0 = e0 * y0, numer1 = e1 * y1;
/*     */     
/* 453 */     if (numer0 < denom0 && numer1 < denom1) {
/* 454 */       float xde0 = numer0 / denom0, xde1 = numer1 / denom1;
/* 455 */       float xde0sqr = xde0 * xde0, xde1sqr = xde1 * xde1;
/* 456 */       float discr = 1.0F - xde0sqr - xde1sqr;
/* 457 */       if (discr > 0.0F) {
/* 458 */         float x0 = e0 * xde0;
/* 459 */         float x1 = e1 * xde1;
/* 460 */         float x2 = e2 * (float)Math.sqrt(discr);
/* 461 */         float f1 = (float)Math.sqrt(((x0 - y0) * (x0 - y0) + (x1 - y1) * (x1 - y1) + x2 * x2));
/* 462 */         if (intersection != null) intersection.set(x0, x1, x2); 
/* 463 */         return f1;
/*     */       } 
/*     */     } 
/*     */     
/* 467 */     if (intersection == null) {
/* 468 */       return distancePointEllipse(e0, e1, y0, y1, null);
/*     */     }
/* 470 */     Vector2f vector2f = new Vector2f();
/* 471 */     float distance = distancePointEllipse(e0, e1, y0, y1, vector2f);
/* 472 */     intersection.set(vector2f.x, vector2f.y, 0.0F);
/* 473 */     return distance;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\RasterizationHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */