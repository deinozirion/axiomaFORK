/*     */ package com.moulberry.axiom.rasterization;
/*     */ 
/*     */ import com.google.common.math.DoubleMath;
/*     */ import com.moulberry.axiom.funcinterfaces.IntIntIntFloatConsumer;
/*     */ import com.moulberry.axiomclientapi.funcinterfaces.TriIntConsumer;
/*     */ import java.math.RoundingMode;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_243;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector3dc;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Rasterization3D
/*     */ {
/*     */   public static void triangle(class_2338 one, class_2338 two, class_2338 three, TriIntConsumer consumer) {
/*  24 */     one = one.method_10062();
/*  25 */     two = two.method_10062();
/*  26 */     three = three.method_10062();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  33 */     if (one.equals(two)) {
/*  34 */       if (two.equals(three)) {
/*  35 */         consumer.accept(one.method_10263(), one.method_10264(), one.method_10260());
/*     */         return;
/*     */       } 
/*  38 */       bresenham((class_2382)one, (class_2382)three, consumer); return;
/*     */     } 
/*  40 */     if (one.equals(three)) {
/*  41 */       bresenham((class_2382)one, (class_2382)two, consumer); return;
/*     */     } 
/*  43 */     if (two.equals(three)) {
/*  44 */       bresenham((class_2382)one, (class_2382)three, consumer);
/*     */       
/*     */       return;
/*     */     } 
/*  48 */     class_243 normal = class_243.method_24953((class_2382)one).method_1020(class_243.method_24953((class_2382)two)).method_1036(class_243.method_24953((class_2382)one).method_1020(class_243.method_24953((class_2382)three)));
/*  49 */     double normalLength = Math.sqrt(normal.method_1027());
/*  50 */     if (normalLength < 1.0E-5D) {
/*     */       
/*  52 */       bresenham((class_2382)one, (class_2382)two, consumer);
/*  53 */       bresenham((class_2382)two, (class_2382)three, consumer);
/*  54 */       bresenham((class_2382)three, (class_2382)one, consumer);
/*     */       
/*     */       return;
/*     */     } 
/*  58 */     double normalX = Math.abs(normal.method_10216());
/*  59 */     double normalY = Math.abs(normal.method_10214());
/*  60 */     double normalZ = Math.abs(normal.method_10215());
/*     */     
/*  62 */     double planarK = -(one.method_10263() * normal.field_1352 + one.method_10264() * normal.field_1351 + one.method_10260() * normal.field_1350);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  70 */     if (normalX > normalY && normalX > normalZ) {
/*     */       
/*  72 */       Rasterization2D.triangle(one.method_10264(), one.method_10260(), two.method_10264(), two.method_10260(), three.method_10264(), three.method_10260(), (y, z) -> {
/*     */             int x = DoubleMath.roundToInt(-(y * normal.field_1351 + z * normal.field_1350 + planarK) / normal.field_1352, RoundingMode.HALF_DOWN);
/*     */             consumer.accept(x, y, z);
/*     */           });
/*  76 */     } else if (normalY > normalZ) {
/*     */       
/*  78 */       Rasterization2D.triangle(one.method_10263(), one.method_10260(), two.method_10263(), two.method_10260(), three.method_10263(), three.method_10260(), (x, z) -> {
/*     */             int y = DoubleMath.roundToInt(-(x * normal.field_1352 + z * normal.field_1350 + planarK) / normal.field_1351, RoundingMode.HALF_DOWN);
/*     */             
/*     */             consumer.accept(x, y, z);
/*     */           });
/*     */     } else {
/*  84 */       Rasterization2D.triangle(one.method_10263(), one.method_10264(), two.method_10263(), two.method_10264(), three.method_10263(), three.method_10264(), (x, y) -> {
/*     */             int z = DoubleMath.roundToInt(-(x * normal.field_1352 + y * normal.field_1351 + planarK) / normal.field_1350, RoundingMode.HALF_DOWN);
/*     */             consumer.accept(x, y, z);
/*     */           });
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void bresenham(class_2382 from, class_2382 to, TriIntConsumer consumer) {
/*  92 */     consumer.accept(from.method_10263(), from.method_10264(), from.method_10260());
/*  93 */     bresenhamSkipFrom(from, to, consumer);
/*     */   }
/*     */   
/*     */   public static void bresenhamSkipFrom(class_2382 from, class_2382 to, TriIntConsumer consumer) {
/*  97 */     if (to.equals(from)) {
/*     */       return;
/*     */     }
/*     */     
/* 101 */     from = new class_2382(from.method_10263(), from.method_10264(), from.method_10260());
/* 102 */     to = new class_2382(to.method_10263(), to.method_10264(), to.method_10260());
/*     */     
/* 104 */     int x = from.method_10263();
/* 105 */     int y = from.method_10264();
/* 106 */     int z = from.method_10260();
/*     */     
/* 108 */     int dx = Math.abs(to.method_10263() - x);
/* 109 */     int dy = Math.abs(to.method_10264() - y);
/* 110 */     int dz = Math.abs(to.method_10260() - z);
/*     */     
/* 112 */     int xs = (to.method_10263() > x) ? 1 : -1;
/* 113 */     int ys = (to.method_10264() > y) ? 1 : -1;
/* 114 */     int zs = (to.method_10260() > z) ? 1 : -1;
/*     */     
/* 116 */     if (dx >= dy && dx >= dz) {
/*     */       
/* 118 */       int p1 = 2 * dy - dx;
/* 119 */       int p2 = 2 * dz - dx;
/* 120 */       while (x != to.method_10263()) {
/* 121 */         x += xs;
/* 122 */         if (p1 >= 0) {
/* 123 */           y += ys;
/* 124 */           p1 -= 2 * dx;
/*     */         } 
/* 126 */         if (p2 >= 0) {
/* 127 */           z += zs;
/* 128 */           p2 -= 2 * dx;
/*     */         } 
/* 130 */         p1 += 2 * dy;
/* 131 */         p2 += 2 * dz;
/* 132 */         consumer.accept(x, y, z);
/*     */       } 
/* 134 */     } else if (dy >= dz) {
/*     */       
/* 136 */       int p1 = 2 * dx - dy;
/* 137 */       int p2 = 2 * dz - dy;
/* 138 */       while (y != to.method_10264()) {
/* 139 */         y += ys;
/* 140 */         if (p1 >= 0) {
/* 141 */           x += xs;
/* 142 */           p1 -= 2 * dy;
/*     */         } 
/* 144 */         if (p2 >= 0) {
/* 145 */           z += zs;
/* 146 */           p2 -= 2 * dy;
/*     */         } 
/* 148 */         p1 += 2 * dx;
/* 149 */         p2 += 2 * dz;
/* 150 */         consumer.accept(x, y, z);
/*     */       } 
/*     */     } else {
/*     */       
/* 154 */       int p1 = 2 * dy - dz;
/* 155 */       int p2 = 2 * dx - dz;
/* 156 */       while (z != to.method_10260()) {
/* 157 */         z += zs;
/* 158 */         if (p1 >= 0) {
/* 159 */           y += ys;
/* 160 */           p1 -= 2 * dz;
/*     */         } 
/* 162 */         if (p2 >= 0) {
/* 163 */           x += xs;
/* 164 */           p2 -= 2 * dz;
/*     */         } 
/* 166 */         p1 += 2 * dy;
/* 167 */         p2 += 2 * dx;
/* 168 */         consumer.accept(x, y, z);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void dda(class_2338 from, class_2338 to, TriIntConsumer consumer) {
/* 175 */     consumer.accept(from.method_10263(), from.method_10264(), from.method_10260());
/* 176 */     ddaSkipFrom(from, to, consumer);
/*     */   }
/*     */   
/*     */   public static void ddaSkipFrom(class_2338 from, class_2338 to, TriIntConsumer consumer) {
/* 180 */     if (to.equals(from)) {
/*     */       return;
/*     */     }
/*     */     
/* 184 */     from = from.method_10062();
/* 185 */     to = to.method_10062();
/*     */     
/* 187 */     class_243 ray = class_243.method_24954((class_2382)to.method_10059((class_2382)from)).method_1029();
/*     */ 
/*     */     
/* 190 */     int mapX = from.method_10263();
/* 191 */     int mapY = from.method_10264();
/* 192 */     int mapZ = from.method_10260();
/*     */ 
/*     */     
/* 195 */     double deltaDistX = Math.abs(1.0D / ray.method_10216());
/* 196 */     double deltaDistY = Math.abs(1.0D / ray.method_10214());
/* 197 */     double deltaDistZ = Math.abs(1.0D / ray.method_10215());
/*     */ 
/*     */     
/* 200 */     int stepX = (ray.method_10216() < 0.0D) ? -1 : 1;
/* 201 */     int stepY = (ray.method_10214() < 0.0D) ? -1 : 1;
/* 202 */     int stepZ = (ray.method_10215() < 0.0D) ? -1 : 1;
/*     */ 
/*     */     
/* 205 */     double sideDistX = 0.5D * deltaDistX;
/* 206 */     double sideDistY = 0.5D * deltaDistY;
/* 207 */     double sideDistZ = 0.5D * deltaDistZ;
/*     */     
/* 209 */     int limit = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     do {
/* 220 */       if (sideDistZ < sideDistX && sideDistZ < sideDistY) {
/* 221 */         sideDistZ += deltaDistZ;
/* 222 */         mapZ += stepZ;
/* 223 */       } else if (sideDistX < sideDistY) {
/* 224 */         sideDistX += deltaDistX;
/* 225 */         mapX += stepX;
/*     */       } else {
/* 227 */         sideDistY += deltaDistY;
/* 228 */         mapY += stepY;
/*     */       } 
/*     */       
/* 231 */       consumer.accept(mapX, mapY, mapZ);
/*     */     }
/* 233 */     while (mapX != to.method_10263() || mapY != to.method_10264() || mapZ != to.method_10260());
/*     */   }
/*     */ 
/*     */   
/*     */   public static void dda(Vector3d from, Vector3d to, TriIntConsumer consumer) {
/* 238 */     dda(new class_243(from.x, from.y, from.z), new class_243(to.x, to.y, to.z), consumer);
/*     */   }
/*     */   
/*     */   public static void dda(class_243 from, class_243 to, TriIntConsumer consumer) {
/* 242 */     int fromMapX = (int)Math.floor(from.field_1352);
/* 243 */     int fromMapY = (int)Math.floor(from.field_1351);
/* 244 */     int fromMapZ = (int)Math.floor(from.field_1350);
/* 245 */     consumer.accept(fromMapX, fromMapY, fromMapZ);
/*     */     
/* 247 */     ddaSkipFrom(from, to, consumer);
/*     */   }
/*     */   
/*     */   public static void ddaSkipFrom(class_243 from, class_243 to, TriIntConsumer consumer) {
/* 251 */     int fromMapX = (int)Math.floor(from.field_1352);
/* 252 */     int fromMapY = (int)Math.floor(from.field_1351);
/* 253 */     int fromMapZ = (int)Math.floor(from.field_1350);
/* 254 */     int toMapX = (int)Math.floor(to.field_1352);
/* 255 */     int toMapY = (int)Math.floor(to.field_1351);
/* 256 */     int toMapZ = (int)Math.floor(to.field_1350);
/*     */     
/* 258 */     if (toMapX == fromMapX && toMapY == fromMapY && toMapZ == fromMapZ) {
/*     */       return;
/*     */     }
/*     */     
/* 262 */     class_243 ray = to.method_1020(from).method_1029();
/* 263 */     if (ray.equals(class_243.field_1353)) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 268 */     int mapX = fromMapX;
/* 269 */     int mapY = fromMapY;
/* 270 */     int mapZ = fromMapZ;
/*     */ 
/*     */     
/* 273 */     double deltaDistX = Math.abs(1.0D / ray.field_1352);
/* 274 */     double deltaDistY = Math.abs(1.0D / ray.field_1351);
/* 275 */     double deltaDistZ = Math.abs(1.0D / ray.field_1350);
/*     */ 
/*     */     
/* 278 */     int stepX = (ray.method_10216() < 0.0D) ? -1 : 1;
/* 279 */     int stepY = (ray.method_10214() < 0.0D) ? -1 : 1;
/* 280 */     int stepZ = (ray.method_10215() < 0.0D) ? -1 : 1;
/*     */ 
/*     */     
/* 283 */     double sideDistX = ((ray.field_1352 > 0.0D) ? (1.0D - from.field_1352 + mapX) : (from.field_1352 - mapX)) * deltaDistX;
/* 284 */     double sideDistY = ((ray.field_1351 > 0.0D) ? (1.0D - from.field_1351 + mapY) : (from.field_1351 - mapY)) * deltaDistY;
/* 285 */     double sideDistZ = ((ray.field_1350 > 0.0D) ? (1.0D - from.field_1350 + mapZ) : (from.field_1350 - mapZ)) * deltaDistZ;
/*     */     
/* 287 */     if (Double.isNaN(sideDistX)) sideDistX = Double.POSITIVE_INFINITY; 
/* 288 */     if (Double.isNaN(sideDistY)) sideDistY = Double.POSITIVE_INFINITY; 
/* 289 */     if (Double.isNaN(sideDistZ)) sideDistZ = Double.POSITIVE_INFINITY;
/*     */     
/* 291 */     int limit = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     while (true) {
/* 302 */       if (sideDistZ < sideDistX && sideDistZ < sideDistY) {
/* 303 */         sideDistZ += deltaDistZ;
/* 304 */         mapZ += stepZ;
/* 305 */       } else if (sideDistX < sideDistY) {
/* 306 */         sideDistX += deltaDistX;
/* 307 */         mapX += stepX;
/*     */       } else {
/* 309 */         sideDistY += deltaDistY;
/* 310 */         mapY += stepY;
/*     */       } 
/*     */       
/* 313 */       if (mapX * stepX > toMapX * stepX || mapY * stepY > toMapY * stepY || mapZ * stepZ > toMapZ * stepZ)
/* 314 */         return;  consumer.accept(mapX, mapY, mapZ);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void ddaPartial(Vector3d from, Vector3d to, IntIntIntFloatConsumer consumer) {
/* 319 */     int fromMapX = (int)Math.floor(from.x);
/* 320 */     int fromMapY = (int)Math.floor(from.y);
/* 321 */     int fromMapZ = (int)Math.floor(from.z);
/* 322 */     int toMapX = (int)Math.floor(to.x);
/* 323 */     int toMapY = (int)Math.floor(to.y);
/* 324 */     int toMapZ = (int)Math.floor(to.z);
/*     */     
/* 326 */     double invDistance = 1.0D / to.distance((Vector3dc)from);
/* 327 */     Vector3d ray = to.sub((Vector3dc)from, new Vector3d()).normalize();
/*     */     
/* 329 */     double delta = (fromMapX + 0.5D - from.x) * ray.x + (fromMapY + 0.5D - from.y) * ray.y + (fromMapZ + 0.5D - from.z) * ray.z;
/*     */ 
/*     */     
/* 332 */     delta *= invDistance;
/* 333 */     if (delta < 0.0D) { delta = 0.0D; }
/* 334 */     else if (delta > 1.0D) { delta = 1.0D; }
/* 335 */      consumer.accept(fromMapX, fromMapY, fromMapZ, (float)delta);
/*     */     
/* 337 */     if (toMapX == fromMapX && toMapY == fromMapY && toMapZ == fromMapZ) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 342 */     int mapX = fromMapX;
/* 343 */     int mapY = fromMapY;
/* 344 */     int mapZ = fromMapZ;
/*     */ 
/*     */     
/* 347 */     double deltaDistX = Math.abs(1.0D / ray.x);
/* 348 */     double deltaDistY = Math.abs(1.0D / ray.y);
/* 349 */     double deltaDistZ = Math.abs(1.0D / ray.z);
/*     */ 
/*     */     
/* 352 */     int stepX = (ray.x() < 0.0D) ? -1 : 1;
/* 353 */     int stepY = (ray.y() < 0.0D) ? -1 : 1;
/* 354 */     int stepZ = (ray.z() < 0.0D) ? -1 : 1;
/*     */ 
/*     */     
/* 357 */     double sideDistX = ((ray.x > 0.0D) ? (1.0D - from.x + mapX) : (from.x - mapX)) * deltaDistX;
/* 358 */     double sideDistY = ((ray.y > 0.0D) ? (1.0D - from.y + mapY) : (from.y - mapY)) * deltaDistY;
/* 359 */     double sideDistZ = ((ray.z > 0.0D) ? (1.0D - from.z + mapZ) : (from.z - mapZ)) * deltaDistZ;
/*     */     
/* 361 */     int limit = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     while (true) {
/* 372 */       if (sideDistZ < sideDistX && sideDistZ < sideDistY) {
/* 373 */         sideDistZ += deltaDistZ;
/* 374 */         mapZ += stepZ;
/* 375 */       } else if (sideDistX < sideDistY) {
/* 376 */         sideDistX += deltaDistX;
/* 377 */         mapX += stepX;
/*     */       } else {
/* 379 */         sideDistY += deltaDistY;
/* 380 */         mapY += stepY;
/*     */       } 
/*     */       
/* 383 */       if (mapX * stepX > toMapX * stepX || mapY * stepY > toMapY * stepY || mapZ * stepZ > toMapZ * stepZ)
/*     */         return; 
/* 385 */       delta = (mapX + 0.5D - from.x) * ray.x + (mapY + 0.5D - from.y) * ray.y + (mapZ + 0.5D - from.z) * ray.z;
/*     */ 
/*     */       
/* 388 */       delta *= invDistance;
/* 389 */       if (delta < 0.0D) { delta = 0.0D; }
/* 390 */       else if (delta > 1.0D) { delta = 1.0D; }
/* 391 */        consumer.accept(mapX, mapY, mapZ, (float)delta);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static float fpart(float f) {
/* 396 */     return f - (float)Math.floor(f);
/*     */   }
/*     */   
/*     */   private static float rfpart(float f) {
/* 400 */     return 1.0F - fpart(f);
/*     */   }
/*     */   
/*     */   public static void xiaolinWu(Vector3f from, Vector3f to, IntIntIntFloatConsumer consumer) {
/* 404 */     float x0 = from.x - 0.5F;
/* 405 */     float y0 = from.y - 0.5F;
/* 406 */     float z0 = from.z - 0.5F;
/* 407 */     float x1 = to.x - 0.5F;
/* 408 */     float y1 = to.y - 0.5F;
/* 409 */     float z1 = to.z - 0.5F;
/*     */     
/* 411 */     int bx0 = Math.round(x0);
/* 412 */     int by0 = Math.round(y0);
/* 413 */     int bz0 = Math.round(z0);
/* 414 */     int bx1 = Math.round(x1);
/* 415 */     int by1 = Math.round(y1);
/* 416 */     int bz1 = Math.round(z1);
/*     */     
/* 418 */     if (bx0 == bx1 && by0 == by1 && bz0 == bz1) {
/* 419 */       consumer.accept(bx0, by0, bz0, Math.max(Math.abs(x0 - x1), Math.max(Math.abs(y0 - y1), Math.abs(z0 - z1))));
/*     */       return;
/*     */     } 
/* 422 */     boolean steepY = (Math.abs(y0 - y1) > Math.abs(x0 - x1) && Math.abs(y0 - y1) > Math.abs(z0 - z1));
/* 423 */     boolean steepZ = (!steepY && Math.abs(z0 - z1) > Math.abs(x0 - x1));
/*     */     
/* 425 */     if (steepY) {
/*     */       
/* 427 */       float temp = x0;
/* 428 */       x0 = y0;
/* 429 */       y0 = temp;
/* 430 */       temp = x1;
/* 431 */       x1 = y1;
/* 432 */       y1 = temp;
/* 433 */     } else if (steepZ) {
/*     */       
/* 435 */       float temp = x0;
/* 436 */       x0 = z0;
/* 437 */       z0 = temp;
/* 438 */       temp = x1;
/* 439 */       x1 = z1;
/* 440 */       z1 = temp;
/*     */     } 
/*     */     
/* 443 */     if (x0 > x1) {
/*     */       
/* 445 */       float temp = x0;
/* 446 */       x0 = x1;
/* 447 */       x1 = temp;
/* 448 */       temp = y0;
/* 449 */       y0 = y1;
/* 450 */       y1 = temp;
/* 451 */       temp = z0;
/* 452 */       z0 = z1;
/* 453 */       z1 = temp;
/*     */     } 
/*     */     
/* 456 */     bx0 = Math.round(x0);
/* 457 */     bx1 = Math.round(x1);
/*     */     
/* 459 */     if (bx0 == bx1) {
/* 460 */       by0 = Math.round(y0);
/* 461 */       bz0 = Math.round(z0);
/* 462 */       if (steepY) {
/* 463 */         consumer.accept(by0, bx0, bz0, Math.abs(x0 - x1));
/* 464 */       } else if (steepZ) {
/* 465 */         consumer.accept(bz0, by0, bx0, Math.abs(x0 - x1));
/*     */       } else {
/* 467 */         consumer.accept(bx0, by0, bz0, Math.abs(x0 - x1));
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/* 472 */     float dx = x1 - x0;
/* 473 */     float dy = y1 - y0;
/* 474 */     float dz = z1 - z0;
/*     */     
/* 476 */     float gradientY = 1.0F;
/* 477 */     float gradientZ = 1.0F;
/* 478 */     if (dx != 0.0D) {
/* 479 */       gradientY = dy / dx;
/* 480 */       gradientZ = dz / dx;
/*     */     } 
/*     */ 
/*     */     
/* 484 */     float xgap = rfpart(x0 + 0.5F);
/* 485 */     float yend = y0 + gradientY * (bx0 - x0);
/* 486 */     float zend = z0 + gradientZ * (bx0 - x0);
/* 487 */     int ypxl = (int)Math.floor(yend);
/* 488 */     int zpxl = (int)Math.floor(zend);
/* 489 */     float fy = fpart(yend);
/* 490 */     float rfy = 1.0F - fy;
/* 491 */     float fz = fpart(zend);
/* 492 */     float rfz = 1.0F - fz;
/* 493 */     if (steepY) {
/* 494 */       consumer.accept(ypxl, bx0, zpxl, rfy * rfz * xgap);
/* 495 */       consumer.accept(ypxl + 1, bx0, zpxl, fy * rfz * xgap);
/* 496 */       consumer.accept(ypxl, bx0, zpxl + 1, rfy * fz * xgap);
/* 497 */       consumer.accept(ypxl + 1, bx0, zpxl + 1, fy * fz * xgap);
/* 498 */     } else if (steepZ) {
/* 499 */       consumer.accept(zpxl, ypxl, bx0, rfy * rfz * xgap);
/* 500 */       consumer.accept(zpxl, ypxl + 1, bx0, fy * rfz * xgap);
/* 501 */       consumer.accept(zpxl + 1, ypxl, bx0, rfy * fz * xgap);
/* 502 */       consumer.accept(zpxl + 1, ypxl + 1, bx0, fy * fz * xgap);
/*     */     } else {
/* 504 */       consumer.accept(bx0, ypxl, zpxl, rfy * rfz * xgap);
/* 505 */       consumer.accept(bx0, ypxl + 1, zpxl, fy * rfz * xgap);
/* 506 */       consumer.accept(bx0, ypxl, zpxl + 1, rfy * fz * xgap);
/* 507 */       consumer.accept(bx0, ypxl + 1, zpxl + 1, fy * fz * xgap);
/*     */     } 
/* 509 */     float intery = yend + gradientY;
/* 510 */     float interz = zend + gradientZ;
/*     */ 
/*     */     
/* 513 */     xgap = fpart(x1 + 0.5F);
/* 514 */     yend = y1 + gradientY * (bx1 - x1);
/* 515 */     zend = z1 + gradientZ * (bx1 - x1);
/* 516 */     ypxl = (int)Math.floor(yend);
/* 517 */     zpxl = (int)Math.floor(zend);
/* 518 */     fy = fpart(yend);
/* 519 */     rfy = 1.0F - fy;
/* 520 */     fz = fpart(zend);
/* 521 */     rfz = 1.0F - fz;
/* 522 */     if (steepY) {
/* 523 */       consumer.accept(ypxl, bx1, zpxl, rfy * rfz * xgap);
/* 524 */       consumer.accept(ypxl + 1, bx1, zpxl, fy * rfz * xgap);
/* 525 */       consumer.accept(ypxl, bx1, zpxl + 1, rfy * fz * xgap);
/* 526 */       consumer.accept(ypxl + 1, bx1, zpxl + 1, fy * fz * xgap);
/* 527 */     } else if (steepZ) {
/* 528 */       consumer.accept(zpxl, ypxl, bx1, rfy * rfz * xgap);
/* 529 */       consumer.accept(zpxl, ypxl + 1, bx1, fy * rfz * xgap);
/* 530 */       consumer.accept(zpxl + 1, ypxl, bx1, rfy * fz * xgap);
/* 531 */       consumer.accept(zpxl + 1, ypxl + 1, bx1, fy * fz * xgap);
/*     */     } else {
/* 533 */       consumer.accept(bx1, ypxl, zpxl, rfy * rfz * xgap);
/* 534 */       consumer.accept(bx1, ypxl + 1, zpxl, fy * rfz * xgap);
/* 535 */       consumer.accept(bx1, ypxl, zpxl + 1, rfy * fz * xgap);
/* 536 */       consumer.accept(bx1, ypxl + 1, zpxl + 1, fy * fz * xgap);
/*     */     } 
/*     */ 
/*     */     
/* 540 */     if (steepY) {
/* 541 */       for (int x = bx0 + 1; x <= bx1 - 1; x++) {
/* 542 */         fy = fpart(intery);
/* 543 */         rfy = 1.0F - fy;
/* 544 */         fz = fpart(interz);
/* 545 */         rfz = 1.0F - fz;
/*     */         
/* 547 */         int y = (int)Math.floor(intery);
/* 548 */         int z = (int)Math.floor(interz);
/* 549 */         consumer.accept(y, x, z, rfy * rfz);
/* 550 */         consumer.accept(y + 1, x, z, fy * rfz);
/* 551 */         consumer.accept(y, x, z + 1, rfy * fz);
/* 552 */         consumer.accept(y + 1, x, z + 1, fy * fz);
/* 553 */         intery += gradientY;
/* 554 */         interz += gradientZ;
/*     */       } 
/* 556 */     } else if (steepZ) {
/* 557 */       for (int x = bx0 + 1; x <= bx1 - 1; x++) {
/* 558 */         fy = fpart(intery);
/* 559 */         rfy = 1.0F - fy;
/* 560 */         fz = fpart(interz);
/* 561 */         rfz = 1.0F - fz;
/*     */         
/* 563 */         int y = (int)Math.floor(intery);
/* 564 */         int z = (int)Math.floor(interz);
/* 565 */         consumer.accept(z, y, x, rfy * rfz);
/* 566 */         consumer.accept(z, y + 1, x, fy * rfz);
/* 567 */         consumer.accept(z + 1, y, x, rfy * fz);
/* 568 */         consumer.accept(z + 1, y + 1, x, fy * fz);
/* 569 */         intery += gradientY;
/* 570 */         interz += gradientZ;
/*     */       } 
/*     */     } else {
/* 573 */       for (int x = bx0 + 1; x <= bx1 - 1; x++) {
/* 574 */         fy = fpart(intery);
/* 575 */         rfy = 1.0F - fy;
/* 576 */         fz = fpart(interz);
/* 577 */         rfz = 1.0F - fz;
/*     */         
/* 579 */         int y = (int)Math.floor(intery);
/* 580 */         int z = (int)Math.floor(interz);
/* 581 */         consumer.accept(x, y, z, rfy * rfz);
/* 582 */         consumer.accept(x, y + 1, z, fy * rfz);
/* 583 */         consumer.accept(x, y, z + 1, rfy * fz);
/* 584 */         consumer.accept(x, y + 1, z + 1, fy * fz);
/* 585 */         intery += gradientY;
/* 586 */         interz += gradientZ;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\Rasterization3D.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */