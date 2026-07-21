/*     */ package com.moulberry.axiom.rasterization;
/*     */ import com.github.quickhull3d.QuickHull3D;
/*     */ import com.moulberry.axiom.collections.PositionSet;
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2382;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Vector2d;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector3dc;
/*     */ 
/*     */ public class HullRasterization {
/*     */   public static void quickHullBlockRegion(ChunkedBlockRegion region, class_2680 block, double[] points) {
/*  17 */     if (points.length % 3 != 0) {
/*  18 */       throw new IllegalArgumentException();
/*     */     }
/*  20 */     if (points.length == 0)
/*     */       return; 
/*  22 */     if (points.length == 3) {
/*     */       
/*  24 */       region.addBlockWithoutDirty((int)Math.round(points[0]), (int)Math.round(points[1]), (int)Math.round(points[2]), block); return;
/*     */     } 
/*  26 */     if (points.length == 6) {
/*     */       
/*  28 */       class_2338 from = new class_2338((int)Math.round(points[0]), (int)Math.round(points[1]), (int)Math.round(points[2]));
/*  29 */       class_2338 to = new class_2338((int)Math.round(points[3]), (int)Math.round(points[4]), (int)Math.round(points[5]));
/*  30 */       Rasterization3D.bresenham((class_2382)from, (class_2382)to, (x, y, z) -> region.addBlockWithoutDirty(x, y, z, block)); return;
/*     */     } 
/*  32 */     if (points.length == 9) {
/*  33 */       if (coplanarBlockRegion(region, block, points)) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/*  38 */       class_2338 from = new class_2338((int)Math.round(points[0]), (int)Math.round(points[1]), (int)Math.round(points[2]));
/*  39 */       for (int m = 3; m < points.length; m += 3) {
/*  40 */         class_2338 to = new class_2338((int)Math.round(points[m]), (int)Math.round(points[m + 1]), (int)Math.round(points[m + 2]));
/*  41 */         Rasterization3D.bresenham((class_2382)from, (class_2382)to, (x, y, z) -> region.addBlockWithoutDirty(x, y, z, block));
/*  42 */         from = to;
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/*  47 */     QuickHull3D hull = new QuickHull3D();
/*     */     try {
/*  49 */       hull.build(points);
/*  50 */     } catch (IllegalArgumentException exception) {
/*  51 */       if (exception.getMessage().contains("coplanar") && 
/*  52 */         coplanarBlockRegion(region, block, points)) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  58 */       class_2338 from = new class_2338((int)Math.round(points[0]), (int)Math.round(points[1]), (int)Math.round(points[2]));
/*  59 */       for (int m = 3; m < points.length; m += 3) {
/*  60 */         class_2338 to = new class_2338((int)Math.round(points[m]), (int)Math.round(points[m + 1]), (int)Math.round(points[m + 2]));
/*  61 */         Rasterization3D.bresenham((class_2382)from, (class_2382)to, (x, y, z) -> region.addBlockWithoutDirty(x, y, z, block));
/*  62 */         from = to;
/*     */       } 
/*     */       return;
/*  65 */     } catch (Exception e) {
/*     */       return;
/*     */     } 
/*     */     
/*  69 */     int numVertices = hull.getNumVertices();
/*     */     
/*  71 */     double[] vertices = new double[numVertices * 3];
/*  72 */     hull.getVertices(vertices);
/*     */     
/*  74 */     int[][] faceIndices = hull.getFaces();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  83 */     int minX = Integer.MAX_VALUE;
/*  84 */     int minY = Integer.MAX_VALUE;
/*  85 */     int minZ = Integer.MAX_VALUE;
/*  86 */     int maxX = Integer.MIN_VALUE;
/*  87 */     int maxY = Integer.MIN_VALUE;
/*  88 */     int maxZ = Integer.MIN_VALUE;
/*     */     
/*  90 */     for (int i = 0; i < numVertices; i++) {
/*  91 */       int m = (int)vertices[i * 3];
/*  92 */       int y = (int)vertices[i * 3 + 1];
/*  93 */       int z = (int)vertices[i * 3 + 2];
/*     */       
/*  95 */       minX = Math.min(minX, m);
/*  96 */       minY = Math.min(minY, y);
/*  97 */       minZ = Math.min(minZ, z);
/*  98 */       maxX = Math.max(maxX, m);
/*  99 */       maxY = Math.max(maxY, y);
/* 100 */       maxZ = Math.max(maxZ, z);
/*     */     } 
/*     */     
/* 103 */     if (minX > maxX || minY > maxY || minZ > maxZ) {
/*     */       return;
/*     */     }
/* 106 */     int offsetX = (maxX + minX) / 2;
/* 107 */     int offsetY = (maxY + minY) / 2;
/* 108 */     int offsetZ = (maxZ + minZ) / 2;
/*     */     
/* 110 */     minX -= offsetX;
/* 111 */     minY -= offsetY;
/* 112 */     minZ -= offsetZ;
/* 113 */     maxX -= offsetX;
/* 114 */     maxY -= offsetY;
/* 115 */     maxZ -= offsetZ;
/*     */     
/* 117 */     for (int j = 0; j < vertices.length; j += 3) {
/* 118 */       vertices[j] = vertices[j] - offsetX;
/* 119 */       vertices[j + 1] = vertices[j + 1] - offsetY;
/* 120 */       vertices[j + 2] = vertices[j + 2] - offsetZ;
/*     */     } 
/*     */     
/* 123 */     int numFaces = faceIndices.length;
/*     */     
/* 125 */     DoubleArrayList doubleArrayList = new DoubleArrayList(4 * numFaces);
/*     */     
/* 127 */     for (int k = 0; k < faceIndices.length; k++) {
/* 128 */       int[] face = faceIndices[k];
/*     */       
/* 130 */       int vert0 = face[0];
/* 131 */       int vert1 = face[1];
/* 132 */       int vert2 = face[2];
/*     */       
/* 134 */       double d1 = vertices[vert0 * 3];
/* 135 */       double y = vertices[vert0 * 3 + 1];
/* 136 */       double z = vertices[vert0 * 3 + 2];
/*     */       
/* 138 */       Vector3d vector1 = new Vector3d(d1 - vertices[vert1 * 3], y - vertices[vert1 * 3 + 1], z - vertices[vert1 * 3 + 2]);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 143 */       Vector3d vector2 = new Vector3d(d1 - vertices[vert2 * 3], y - vertices[vert2 * 3 + 1], z - vertices[vert2 * 3 + 2]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 149 */       vector1.cross((Vector3dc)vector2);
/* 150 */       vector1.normalize();
/*     */       
/* 152 */       double d2 = vector1.x * d1 + vector1.y * y + vector1.z * z;
/*     */       
/* 154 */       doubleArrayList.add(vector1.x);
/* 155 */       doubleArrayList.add(vector1.y);
/* 156 */       doubleArrayList.add(vector1.z);
/* 157 */       doubleArrayList.add(d2);
/*     */     } 
/*     */     
/* 160 */     add2dConstraints((DoubleList)doubleArrayList, vertices, 0, true);
/* 161 */     add2dConstraints((DoubleList)doubleArrayList, vertices, 1, true);
/* 162 */     add2dConstraints((DoubleList)doubleArrayList, vertices, 2, true);
/*     */     
/* 164 */     double[] planesArray = doubleArrayList.toDoubleArray();
/*     */     
/* 166 */     for (int x = minX; x <= maxX; x++) {
/* 167 */       for (int y = minY; y <= maxY; y++) {
/*     */         
/* 169 */         for (int z = minZ; z <= maxZ; z++) {
/* 170 */           int m = 0; while (true) { if (m < planesArray.length) {
/* 171 */               if (x * planesArray[m] + y * planesArray[m + 1] + z * planesArray[m + 2] > planesArray[m + 3] + 0.5D)
/*     */                 break; 
/*     */               m += 4;
/*     */               continue;
/*     */             } 
/* 176 */             region.addBlockWithoutDirty(x + offsetX, y + offsetY, z + offsetZ, block);
/*     */             break; }
/*     */         
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   } private static void add2dConstraints(DoubleList doubles, double[] vertices, int ignoreAxis, boolean make3d) {
/* 183 */     Vector2d[] points2d = new Vector2d[vertices.length / 3];
/* 184 */     for (int i = 0; i < vertices.length; i += 3) {
/* 185 */       if (ignoreAxis == 0) {
/* 186 */         points2d[i / 3] = new Vector2d(vertices[i + 1], vertices[i + 2]);
/* 187 */       } else if (ignoreAxis == 1) {
/* 188 */         points2d[i / 3] = new Vector2d(vertices[i], vertices[i + 2]);
/* 189 */       } else if (ignoreAxis == 2) {
/* 190 */         points2d[i / 3] = new Vector2d(vertices[i], vertices[i + 1]);
/*     */       } else {
/* 192 */         throw new FaultyImplementationError();
/*     */       } 
/*     */     } 
/* 195 */     Vector2d[] points = GrahamScan2d.getVertices(points2d);
/*     */     
/* 197 */     if (points != null && points.length >= 3) {
/* 198 */       for (int j = 0; j < points.length; j++) {
/* 199 */         Vector2d point = points[j];
/* 200 */         Vector2d nextPoint = (j == points.length - 1) ? points[0] : points[j + 1];
/*     */         
/* 202 */         double dx = point.x - nextPoint.x;
/* 203 */         double dy = point.y - nextPoint.y;
/*     */         
/* 205 */         double normalX = -dy;
/* 206 */         double normalY = dx;
/* 207 */         double invLength = 1.0D / Math.sqrt(normalX * normalX + normalY * normalY);
/* 208 */         normalX *= invLength;
/* 209 */         normalY *= invLength;
/*     */         
/* 211 */         double k = point.x * normalX + point.y * normalY;
/*     */         
/* 213 */         if (make3d && ignoreAxis == 0) doubles.add(0.0D); 
/* 214 */         doubles.add(normalX);
/* 215 */         if (make3d && ignoreAxis == 1) doubles.add(0.0D); 
/* 216 */         doubles.add(normalY);
/* 217 */         if (make3d && ignoreAxis == 2) doubles.add(0.0D); 
/* 218 */         doubles.add(k);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static boolean coplanarBlockRegion(ChunkedBlockRegion region, class_2680 block, double[] points) {
/* 224 */     double normalX = 0.0D;
/* 225 */     double normalY = 0.0D;
/* 226 */     double normalZ = 0.0D;
/*     */     
/* 228 */     boolean foundNormal = false;
/*     */     
/*     */     int i;
/* 231 */     label88: for (i = 0; i < points.length - 6; i += 3) {
/* 232 */       double oneX = points[i];
/* 233 */       double oneY = points[i + 1];
/* 234 */       double oneZ = points[i + 2];
/* 235 */       for (int m = i + 3; m < points.length - 3; m += 3) {
/* 236 */         double leftX = oneX - points[m];
/* 237 */         double leftY = oneY - points[m + 1];
/* 238 */         double leftZ = oneZ - points[m + 2];
/* 239 */         for (int n = i + 6; n < points.length; n += 3) {
/* 240 */           double rightX = oneX - points[n];
/* 241 */           double rightY = oneY - points[n + 1];
/* 242 */           double rightZ = oneZ - points[n + 2];
/*     */ 
/*     */           
/* 245 */           normalX = leftY * rightZ - leftZ * rightY;
/* 246 */           normalY = leftZ * rightX - leftX * rightZ;
/* 247 */           normalZ = leftX * rightY - leftY * rightX;
/*     */           
/* 249 */           double dx = normalX * normalX;
/* 250 */           double dy = normalY * normalY;
/* 251 */           double dz = normalZ * normalZ;
/* 252 */           double normalLengthSq = dx * dx + dy * dy + dz * dz;
/*     */           
/* 254 */           if (normalLengthSq > 1.0E-5D) {
/* 255 */             foundNormal = true;
/*     */             
/*     */             break label88;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 262 */     if (!foundNormal) {
/* 263 */       return false;
/*     */     }
/*     */     
/* 266 */     double k = -(points[0] * normalX + points[1] * normalY + points[2] * normalZ);
/*     */     
/* 268 */     double absNormalX = Math.abs(normalX);
/* 269 */     double absNormalY = Math.abs(normalY);
/* 270 */     double absNormalZ = Math.abs(normalZ);
/*     */     
/* 272 */     int minX = Integer.MAX_VALUE;
/* 273 */     int minY = Integer.MAX_VALUE;
/* 274 */     int minZ = Integer.MAX_VALUE;
/* 275 */     int maxX = Integer.MIN_VALUE;
/* 276 */     int maxY = Integer.MIN_VALUE;
/* 277 */     int maxZ = Integer.MIN_VALUE;
/*     */     
/* 279 */     for (int j = 0; j < points.length; j += 3) {
/* 280 */       int x = (int)points[j];
/* 281 */       int y = (int)points[j + 1];
/* 282 */       int z = (int)points[j + 2];
/*     */       
/* 284 */       minX = Math.min(minX, x);
/* 285 */       minY = Math.min(minY, y);
/* 286 */       minZ = Math.min(minZ, z);
/* 287 */       maxX = Math.max(maxX, x);
/* 288 */       maxY = Math.max(maxY, y);
/* 289 */       maxZ = Math.max(maxZ, z);
/*     */     } 
/*     */     
/* 292 */     if (absNormalX > absNormalY && absNormalX > absNormalZ)
/* 293 */     { DoubleArrayList doubleArrayList = new DoubleArrayList();
/* 294 */       add2dConstraints((DoubleList)doubleArrayList, points, 0, false);
/*     */       
/* 296 */       double[] edges = doubleArrayList.toDoubleArray();
/*     */       
/* 298 */       for (int y = minY; y <= maxY; y++) {
/*     */         
/* 300 */         for (int z = minZ; z <= maxZ; z++) {
/* 301 */           int m = 0; while (true) { if (m < edges.length) {
/* 302 */               if (y * edges[m] + z * edges[m + 1] > edges[m + 2] + 0.5D)
/*     */                 break; 
/*     */               m += 3;
/*     */               continue;
/*     */             } 
/* 307 */             int x = (int)Math.round(-(y * normalY + z * normalZ + k) / normalX);
/* 308 */             region.addBlockWithoutDirty(x, y, z, block); break; } 
/*     */         } 
/*     */       }  }
/* 311 */     else if (absNormalY > absNormalZ)
/* 312 */     { DoubleArrayList doubleArrayList = new DoubleArrayList();
/* 313 */       add2dConstraints((DoubleList)doubleArrayList, points, 1, false);
/*     */       
/* 315 */       double[] edges = doubleArrayList.toDoubleArray();
/*     */       
/* 317 */       for (int x = minX; x <= maxX; x++) {
/*     */         
/* 319 */         for (int z = minZ; z <= maxZ; z++) {
/* 320 */           int m = 0; while (true) { if (m < edges.length) {
/* 321 */               if (x * edges[m] + z * edges[m + 1] > edges[m + 2] + 0.5D)
/*     */                 break; 
/*     */               m += 3;
/*     */               continue;
/*     */             } 
/* 326 */             int y = (int)Math.round(-(x * normalX + z * normalZ + k) / normalY);
/* 327 */             region.addBlockWithoutDirty(x, y, z, block); break; }
/*     */         
/*     */         } 
/*     */       }  }
/* 331 */     else { DoubleArrayList doubleArrayList = new DoubleArrayList();
/* 332 */       add2dConstraints((DoubleList)doubleArrayList, points, 2, false);
/*     */       
/* 334 */       double[] edges = doubleArrayList.toDoubleArray();
/*     */       
/* 336 */       for (int x = minX; x <= maxX; x++) {
/*     */         
/* 338 */         for (int y = minY; y <= maxY; y++) {
/* 339 */           int m = 0; while (true) { if (m < edges.length) {
/* 340 */               if (x * edges[m] + y * edges[m + 1] > edges[m + 2] + 0.5D)
/*     */                 break; 
/*     */               m += 3;
/*     */               continue;
/*     */             } 
/* 345 */             int z = (int)Math.round(-(x * normalX + y * normalY + k) / normalZ);
/* 346 */             region.addBlockWithoutDirty(x, y, z, block); break; }
/*     */         
/*     */         } 
/*     */       }  }
/*     */     
/* 351 */     return true;
/*     */   }
/*     */   
/*     */   public static void quickHullPositionSet(PositionSet set, double[] points) {
/* 355 */     if (points.length % 3 != 0) {
/* 356 */       throw new IllegalArgumentException();
/*     */     }
/* 358 */     if (points.length == 0)
/*     */       return; 
/* 360 */     if (points.length == 3) {
/*     */       
/* 362 */       set.add((int)Math.round(points[0]), (int)Math.round(points[1]), (int)Math.round(points[2])); return;
/*     */     } 
/* 364 */     if (points.length == 6) {
/*     */       
/* 366 */       class_2338 from = new class_2338((int)Math.round(points[0]), (int)Math.round(points[1]), (int)Math.round(points[2]));
/* 367 */       class_2338 to = new class_2338((int)Math.round(points[3]), (int)Math.round(points[4]), (int)Math.round(points[5]));
/* 368 */       Rasterization3D.bresenham((class_2382)from, (class_2382)to, (x, y, z) -> set.add(x, y, z)); return;
/*     */     } 
/* 370 */     if (points.length == 9) {
/* 371 */       if (coplanarPositionSet(set, points)) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 376 */       class_2338 from = new class_2338((int)Math.round(points[0]), (int)Math.round(points[1]), (int)Math.round(points[2]));
/* 377 */       for (int m = 3; m < points.length; m += 3) {
/* 378 */         class_2338 to = new class_2338((int)Math.round(points[m]), (int)Math.round(points[m + 1]), (int)Math.round(points[m + 2]));
/* 379 */         Rasterization3D.bresenham((class_2382)from, (class_2382)to, (x, y, z) -> set.add(x, y, z));
/* 380 */         from = to;
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/* 385 */     QuickHull3D hull = new QuickHull3D();
/*     */     try {
/* 387 */       hull.build(points);
/* 388 */     } catch (IllegalArgumentException exception) {
/* 389 */       if (exception.getMessage().contains("coplanar") && 
/* 390 */         coplanarPositionSet(set, points)) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 396 */       class_2338 from = new class_2338((int)Math.round(points[0]), (int)Math.round(points[1]), (int)Math.round(points[2]));
/* 397 */       for (int m = 3; m < points.length; m += 3) {
/* 398 */         class_2338 to = new class_2338((int)Math.round(points[m]), (int)Math.round(points[m + 1]), (int)Math.round(points[m + 2]));
/* 399 */         Objects.requireNonNull(set); Rasterization3D.bresenham((class_2382)from, (class_2382)to, set::add);
/* 400 */         from = to;
/*     */       } 
/*     */       return;
/* 403 */     } catch (Exception e) {
/*     */       return;
/*     */     } 
/*     */     
/* 407 */     int numVertices = hull.getNumVertices();
/*     */     
/* 409 */     double[] vertices = new double[numVertices * 3];
/* 410 */     hull.getVertices(vertices);
/*     */     
/* 412 */     int[][] faceIndices = hull.getFaces();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 421 */     int minX = Integer.MAX_VALUE;
/* 422 */     int minY = Integer.MAX_VALUE;
/* 423 */     int minZ = Integer.MAX_VALUE;
/* 424 */     int maxX = Integer.MIN_VALUE;
/* 425 */     int maxY = Integer.MIN_VALUE;
/* 426 */     int maxZ = Integer.MIN_VALUE;
/*     */     
/* 428 */     for (int i = 0; i < numVertices; i++) {
/* 429 */       int m = (int)vertices[i * 3];
/* 430 */       int y = (int)vertices[i * 3 + 1];
/* 431 */       int z = (int)vertices[i * 3 + 2];
/*     */       
/* 433 */       minX = Math.min(minX, m);
/* 434 */       minY = Math.min(minY, y);
/* 435 */       minZ = Math.min(minZ, z);
/* 436 */       maxX = Math.max(maxX, m);
/* 437 */       maxY = Math.max(maxY, y);
/* 438 */       maxZ = Math.max(maxZ, z);
/*     */     } 
/*     */     
/* 441 */     if (minX > maxX || minY > maxY || minZ > maxZ) {
/*     */       return;
/*     */     }
/* 444 */     int offsetX = (maxX + minX) / 2;
/* 445 */     int offsetY = (maxY + minY) / 2;
/* 446 */     int offsetZ = (maxZ + minZ) / 2;
/*     */     
/* 448 */     minX -= offsetX;
/* 449 */     minY -= offsetY;
/* 450 */     minZ -= offsetZ;
/* 451 */     maxX -= offsetX;
/* 452 */     maxY -= offsetY;
/* 453 */     maxZ -= offsetZ;
/*     */     
/* 455 */     for (int j = 0; j < vertices.length; j += 3) {
/* 456 */       vertices[j] = vertices[j] - offsetX;
/* 457 */       vertices[j + 1] = vertices[j + 1] - offsetY;
/* 458 */       vertices[j + 2] = vertices[j + 2] - offsetZ;
/*     */     } 
/*     */     
/* 461 */     int numFaces = faceIndices.length;
/*     */     
/* 463 */     DoubleArrayList doubleArrayList = new DoubleArrayList(4 * numFaces);
/*     */     
/* 465 */     for (int k = 0; k < faceIndices.length; k++) {
/* 466 */       int[] face = faceIndices[k];
/*     */       
/* 468 */       int vert0 = face[0];
/* 469 */       int vert1 = face[1];
/* 470 */       int vert2 = face[2];
/*     */       
/* 472 */       double d1 = vertices[vert0 * 3];
/* 473 */       double y = vertices[vert0 * 3 + 1];
/* 474 */       double z = vertices[vert0 * 3 + 2];
/*     */       
/* 476 */       Vector3d vector1 = new Vector3d(d1 - vertices[vert1 * 3], y - vertices[vert1 * 3 + 1], z - vertices[vert1 * 3 + 2]);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 481 */       Vector3d vector2 = new Vector3d(d1 - vertices[vert2 * 3], y - vertices[vert2 * 3 + 1], z - vertices[vert2 * 3 + 2]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 487 */       vector1.cross((Vector3dc)vector2);
/* 488 */       vector1.normalize();
/*     */       
/* 490 */       double d2 = vector1.x * d1 + vector1.y * y + vector1.z * z;
/*     */       
/* 492 */       doubleArrayList.add(vector1.x);
/* 493 */       doubleArrayList.add(vector1.y);
/* 494 */       doubleArrayList.add(vector1.z);
/* 495 */       doubleArrayList.add(d2);
/*     */     } 
/*     */     
/* 498 */     add2dConstraints((DoubleList)doubleArrayList, vertices, 0, true);
/* 499 */     add2dConstraints((DoubleList)doubleArrayList, vertices, 1, true);
/* 500 */     add2dConstraints((DoubleList)doubleArrayList, vertices, 2, true);
/*     */     
/* 502 */     double[] planesArray = doubleArrayList.toDoubleArray();
/*     */     
/* 504 */     for (int x = minX; x <= maxX; x++) {
/* 505 */       for (int y = minY; y <= maxY; y++) {
/*     */         
/* 507 */         for (int z = minZ; z <= maxZ; z++) {
/* 508 */           int m = 0; while (true) { if (m < planesArray.length) {
/* 509 */               if (x * planesArray[m] + y * planesArray[m + 1] + z * planesArray[m + 2] > planesArray[m + 3] + 0.5D)
/*     */                 break; 
/*     */               m += 4;
/*     */               continue;
/*     */             } 
/* 514 */             set.add(x + offsetX, y + offsetY, z + offsetZ);
/*     */             break; }
/*     */         
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   } private static boolean coplanarPositionSet(PositionSet set, double[] points) {
/* 521 */     double normalX = 0.0D;
/* 522 */     double normalY = 0.0D;
/* 523 */     double normalZ = 0.0D;
/*     */     
/* 525 */     boolean foundNormal = false;
/*     */     
/*     */     int i;
/* 528 */     label88: for (i = 0; i < points.length - 6; i += 3) {
/* 529 */       double oneX = points[i];
/* 530 */       double oneY = points[i + 1];
/* 531 */       double oneZ = points[i + 2];
/* 532 */       for (int m = i + 3; m < points.length - 3; m += 3) {
/* 533 */         double leftX = oneX - points[m];
/* 534 */         double leftY = oneY - points[m + 1];
/* 535 */         double leftZ = oneZ - points[m + 2];
/* 536 */         for (int n = i + 6; n < points.length; n += 3) {
/* 537 */           double rightX = oneX - points[n];
/* 538 */           double rightY = oneY - points[n + 1];
/* 539 */           double rightZ = oneZ - points[n + 2];
/*     */ 
/*     */           
/* 542 */           normalX = leftY * rightZ - leftZ * rightY;
/* 543 */           normalY = leftZ * rightX - leftX * rightZ;
/* 544 */           normalZ = leftX * rightY - leftY * rightX;
/*     */           
/* 546 */           double dx = normalX * normalX;
/* 547 */           double dy = normalY * normalY;
/* 548 */           double dz = normalZ * normalZ;
/* 549 */           double normalLengthSq = dx * dx + dy * dy + dz * dz;
/*     */           
/* 551 */           if (normalLengthSq > 1.0E-5D) {
/* 552 */             foundNormal = true;
/*     */             
/*     */             break label88;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 559 */     if (!foundNormal) {
/* 560 */       return false;
/*     */     }
/*     */     
/* 563 */     double k = -(points[0] * normalX + points[1] * normalY + points[2] * normalZ);
/*     */     
/* 565 */     double absNormalX = Math.abs(normalX);
/* 566 */     double absNormalY = Math.abs(normalY);
/* 567 */     double absNormalZ = Math.abs(normalZ);
/*     */     
/* 569 */     int minX = Integer.MAX_VALUE;
/* 570 */     int minY = Integer.MAX_VALUE;
/* 571 */     int minZ = Integer.MAX_VALUE;
/* 572 */     int maxX = Integer.MIN_VALUE;
/* 573 */     int maxY = Integer.MIN_VALUE;
/* 574 */     int maxZ = Integer.MIN_VALUE;
/*     */     
/* 576 */     for (int j = 0; j < points.length; j += 3) {
/* 577 */       int x = (int)points[j];
/* 578 */       int y = (int)points[j + 1];
/* 579 */       int z = (int)points[j + 2];
/*     */       
/* 581 */       minX = Math.min(minX, x);
/* 582 */       minY = Math.min(minY, y);
/* 583 */       minZ = Math.min(minZ, z);
/* 584 */       maxX = Math.max(maxX, x);
/* 585 */       maxY = Math.max(maxY, y);
/* 586 */       maxZ = Math.max(maxZ, z);
/*     */     } 
/*     */     
/* 589 */     if (absNormalX > absNormalY && absNormalX > absNormalZ)
/* 590 */     { DoubleArrayList doubleArrayList = new DoubleArrayList();
/* 591 */       add2dConstraints((DoubleList)doubleArrayList, points, 0, false);
/*     */       
/* 593 */       double[] edges = doubleArrayList.toDoubleArray();
/*     */       
/* 595 */       for (int y = minY; y <= maxY; y++) {
/*     */         
/* 597 */         for (int z = minZ; z <= maxZ; z++) {
/* 598 */           int m = 0; while (true) { if (m < edges.length) {
/* 599 */               if (y * edges[m] + z * edges[m + 1] > edges[m + 2] + 0.5D)
/*     */                 break; 
/*     */               m += 3;
/*     */               continue;
/*     */             } 
/* 604 */             int x = (int)Math.round(-(y * normalY + z * normalZ + k) / normalX);
/* 605 */             set.add(x, y, z); break; } 
/*     */         } 
/*     */       }  }
/* 608 */     else if (absNormalY > absNormalZ)
/* 609 */     { DoubleArrayList doubleArrayList = new DoubleArrayList();
/* 610 */       add2dConstraints((DoubleList)doubleArrayList, points, 1, false);
/*     */       
/* 612 */       double[] edges = doubleArrayList.toDoubleArray();
/*     */       
/* 614 */       for (int x = minX; x <= maxX; x++) {
/*     */         
/* 616 */         for (int z = minZ; z <= maxZ; z++) {
/* 617 */           int m = 0; while (true) { if (m < edges.length) {
/* 618 */               if (x * edges[m] + z * edges[m + 1] > edges[m + 2] + 0.5D)
/*     */                 break; 
/*     */               m += 3;
/*     */               continue;
/*     */             } 
/* 623 */             int y = (int)Math.round(-(x * normalX + z * normalZ + k) / normalY);
/* 624 */             set.add(x, y, z); break; }
/*     */         
/*     */         } 
/*     */       }  }
/* 628 */     else { DoubleArrayList doubleArrayList = new DoubleArrayList();
/* 629 */       add2dConstraints((DoubleList)doubleArrayList, points, 2, false);
/*     */       
/* 631 */       double[] edges = doubleArrayList.toDoubleArray();
/*     */       
/* 633 */       for (int x = minX; x <= maxX; x++) {
/*     */         
/* 635 */         for (int y = minY; y <= maxY; y++) {
/* 636 */           int m = 0; while (true) { if (m < edges.length) {
/* 637 */               if (x * edges[m] + y * edges[m + 1] > edges[m + 2] + 0.5D)
/*     */                 break; 
/*     */               m += 3;
/*     */               continue;
/*     */             } 
/* 642 */             int z = (int)Math.round(-(x * normalX + y * normalY + k) / normalZ);
/* 643 */             set.add(x, y, z); break; }
/*     */         
/*     */         } 
/*     */       }  }
/*     */     
/* 648 */     return true;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\HullRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */