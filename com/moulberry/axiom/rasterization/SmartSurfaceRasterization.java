/*     */ package com.moulberry.axiom.rasterization;
/*     */ 
/*     */ import com.moulberry.axiom.render.regions.ChunkedBlockRegion;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*     */ import java.util.BitSet;
/*     */ import java.util.PriorityQueue;
/*     */ import net.minecraft.class_2246;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2680;
/*     */ import org.joml.Vector3d;
/*     */ import org.joml.Vector4d;
/*     */ 
/*     */ public class SmartSurfaceRasterization {
/*     */   static final class Triangle extends Record { private final int v1;
/*     */     private final int v2;
/*     */     private final int v3;
/*     */     private final double heuristic;
/*     */     
/*  20 */     Triangle(int v1, int v2, int v3, double heuristic) { this.v1 = v1; this.v2 = v2; this.v3 = v3; this.heuristic = heuristic; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #20	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*  20 */       //   0	7	0	this	Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle; } public int v1() { return this.v1; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #20	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle; } public final boolean equals(Object o) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #20	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lcom/moulberry/axiom/rasterization/SmartSurfaceRasterization$Triangle;
/*  20 */       //   0	8	1	o	Ljava/lang/Object; } public int v2() { return this.v2; } public int v3() { return this.v3; } public double heuristic() { return this.heuristic; }
/*     */      }
/*  22 */   private static final class_2680[] VISUALIZATION_BLOCKS = new class_2680[] { class_2246.field_10446
/*  23 */       .method_9564(), class_2246.field_10095
/*  24 */       .method_9564(), class_2246.field_10215
/*  25 */       .method_9564(), class_2246.field_10294
/*  26 */       .method_9564(), class_2246.field_10490
/*  27 */       .method_9564(), class_2246.field_10028
/*  28 */       .method_9564(), class_2246.field_10459
/*  29 */       .method_9564(), class_2246.field_10423
/*  30 */       .method_9564(), class_2246.field_10222
/*  31 */       .method_9564(), class_2246.field_10619
/*  32 */       .method_9564(), class_2246.field_10259
/*  33 */       .method_9564(), class_2246.field_10514
/*  34 */       .method_9564(), class_2246.field_10113
/*  35 */       .method_9564(), class_2246.field_10170
/*  36 */       .method_9564(), class_2246.field_10314
/*  37 */       .method_9564(), class_2246.field_10146
/*  38 */       .method_9564() };
/*     */ 
/*     */   
/*     */   public static void smartSurface(ChunkedBlockRegion region, class_2680 block, class_2338[] points, boolean visualizeMesh) {
/*  42 */     if (points.length == 0)
/*     */       return; 
/*  44 */     if (points.length == 1) {
/*     */       
/*  46 */       if (visualizeMesh) {
/*  47 */         region.addBlock(points[0], VISUALIZATION_BLOCKS[1]);
/*     */       } else {
/*  49 */         region.addBlock(points[0], block);
/*     */       }  return;
/*     */     } 
/*  52 */     if (points.length == 2) {
/*     */       
/*  54 */       if (visualizeMesh) {
/*  55 */         Rasterization3D.bresenham((class_2382)points[0], (class_2382)points[1], (x, y, z) -> region.addBlock(x, y, z, VISUALIZATION_BLOCKS[1]));
/*     */       } else {
/*  57 */         Rasterization3D.bresenham((class_2382)points[0], (class_2382)points[1], (x, y, z) -> region.addBlock(x, y, z, block));
/*     */       }  return;
/*     */     } 
/*  60 */     if (points.length == 3) {
/*  61 */       if (visualizeMesh) {
/*  62 */         Rasterization3D.triangle(points[0], points[1], points[2], (x, y, z) -> region.addBlock(x, y, z, VISUALIZATION_BLOCKS[1]));
/*     */       } else {
/*  64 */         Rasterization3D.triangle(points[0], points[1], points[2], (x, y, z) -> region.addBlock(x, y, z, block));
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/*  69 */     PriorityQueue<Triangle> triangles = new PriorityQueue<>(Comparator.comparingDouble(Triangle::heuristic));
/*  70 */     IntOpenHashSet intOpenHashSet1 = new IntOpenHashSet();
/*     */     
/*  72 */     Triangle minTriangle = null;
/*     */     
/*  74 */     for (int i = 0; i < points.length - 2; i++) {
/*  75 */       class_2338 one = points[i];
/*  76 */       for (int j = i + 1; j < points.length - 1; j++) {
/*  77 */         class_2338 two = points[j];
/*  78 */         for (int k = i + 2; k < points.length; k++) {
/*  79 */           class_2338 three = points[k];
/*     */           
/*  81 */           if (calculateNormal(one, two, three) != null) {
/*     */ 
/*     */ 
/*     */             
/*  85 */             double heuristic = calculateHeuristic(one, two, three);
/*  86 */             if (heuristic >= 0.0D && (minTriangle == null || heuristic < minTriangle.heuristic)) {
/*  87 */               minTriangle = new Triangle(i, j, k, heuristic);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*  93 */     if (minTriangle == null) {
/*     */       return;
/*     */     }
/*  96 */     triangles.add(minTriangle);
/*  97 */     intOpenHashSet1.add(calculateTriangleId(minTriangle.v1, minTriangle.v2, minTriangle.v3, points.length));
/*     */ 
/*     */     
/* 100 */     BitSet usedVertices = new BitSet();
/* 101 */     Int2ByteOpenHashMap int2ByteOpenHashMap = new Int2ByteOpenHashMap();
/*     */     
/* 103 */     int remainingVertices = points.length;
/*     */     
/* 105 */     IntOpenHashSet intOpenHashSet2 = new IntOpenHashSet();
/*     */     
/* 107 */     int blockIndex = 0;
/*     */ 
/*     */     
/* 110 */     boolean nearlyDone = false;
/*     */     
/* 112 */     List<Triangle> failedNearlyDone = new ArrayList<>();
/*     */     
/* 114 */     while (!triangles.isEmpty()) {
/* 115 */       double angle; Triangle triangle = triangles.poll();
/* 116 */       int thisTriangleId = calculateTriangleId(triangle.v1, triangle.v2, triangle.v3, points.length);
/*     */       
/* 118 */       if (intOpenHashSet2.contains(thisTriangleId)) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */       
/* 123 */       class_2338 one = points[triangle.v1];
/* 124 */       class_2338 two = points[triangle.v2];
/* 125 */       class_2338 three = points[triangle.v3];
/*     */       
/* 127 */       Vector3d normal = calculateNormal(one, two, three);
/* 128 */       if (normal == null) {
/*     */         continue;
/*     */       }
/*     */       
/* 132 */       int edge1 = (triangle.v2 < triangle.v3) ? (triangle.v2 + triangle.v3 * points.length) : (triangle.v3 + triangle.v2 * points.length);
/*     */       
/* 134 */       int edge1Connections = int2ByteOpenHashMap.getOrDefault(edge1, (byte)0);
/* 135 */       if (edge1Connections >= 2) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 141 */       int edge2 = (triangle.v1 < triangle.v3) ? (triangle.v1 + triangle.v3 * points.length) : (triangle.v3 + triangle.v1 * points.length);
/*     */       
/* 143 */       int edge2Connections = int2ByteOpenHashMap.getOrDefault(edge2, (byte)0);
/* 144 */       if (edge2Connections >= 2) {
/*     */         continue;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 150 */       int edge3 = (triangle.v1 < triangle.v2) ? (triangle.v1 + triangle.v2 * points.length) : (triangle.v2 + triangle.v1 * points.length);
/*     */       
/* 152 */       int edge3Connections = int2ByteOpenHashMap.getOrDefault(edge3, (byte)0);
/* 153 */       if (edge3Connections >= 2) {
/*     */         continue;
/*     */       }
/*     */       
/* 157 */       boolean usedVert1 = usedVertices.get(triangle.v1);
/* 158 */       boolean usedVert2 = usedVertices.get(triangle.v2);
/* 159 */       boolean usedVert3 = usedVertices.get(triangle.v3);
/*     */ 
/*     */       
/* 162 */       if (usedVert1 && edge2Connections == 0 && edge3Connections == 0) {
/* 163 */         failedNearlyDone.add(triangle); continue;
/*     */       } 
/* 165 */       if (usedVert2 && edge1Connections == 0 && edge3Connections == 0) {
/* 166 */         failedNearlyDone.add(triangle); continue;
/*     */       } 
/* 168 */       if (usedVert3 && edge1Connections == 0 && edge2Connections == 0) {
/* 169 */         failedNearlyDone.add(triangle);
/*     */         
/*     */         continue;
/*     */       } 
/* 173 */       if (nearlyDone) {
/*     */         
/* 175 */         boolean allow = false;
/*     */         
/* 177 */         if (edge1Connections + edge2Connections + edge3Connections == 2) {
/*     */ 
/*     */           
/* 180 */           if (edge1Connections == 0) {
/* 181 */             angle = getAngle(one, two, three);
/* 182 */           } else if (edge2Connections == 0) {
/* 183 */             angle = getAngle(two, three, one);
/* 184 */           } else if (edge3Connections == 0) {
/* 185 */             angle = getAngle(three, one, two);
/*     */           } else {
/* 187 */             throw new FaultyImplementationError();
/*     */           } 
/*     */           
/* 190 */           if (Math.toDegrees(angle) <= 120.0D) {
/* 191 */             allow = true;
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 196 */         int j = allow | ((edge1Connections == 1 && edge2Connections == 1 && edge3Connections == 1) ? 1 : 0);
/*     */         
/* 198 */         if (j == 0) {
/* 199 */           failedNearlyDone.add(triangle);
/*     */           continue;
/*     */         } 
/* 202 */         triangles.addAll(failedNearlyDone);
/* 203 */         failedNearlyDone.clear();
/*     */       } 
/*     */ 
/*     */       
/* 207 */       int2ByteOpenHashMap.put(edge1, (byte)(edge1Connections + 1));
/* 208 */       int2ByteOpenHashMap.put(edge2, (byte)(edge2Connections + 1));
/* 209 */       int2ByteOpenHashMap.put(edge3, (byte)(edge3Connections + 1));
/*     */ 
/*     */       
/* 212 */       if (visualizeMesh) {
/* 213 */         blockIndex++;
/* 214 */         if (blockIndex >= VISUALIZATION_BLOCKS.length) blockIndex = 0; 
/* 215 */         class_2680 visualizationBlock = VISUALIZATION_BLOCKS[blockIndex];
/* 216 */         Rasterization3D.triangle(one, two, three, (x, y, z) -> region.addBlock(x, y, z, visualizationBlock));
/*     */       } else {
/* 218 */         Rasterization3D.triangle(one, two, three, (x, y, z) -> region.addBlock(x, y, z, block));
/*     */       } 
/*     */ 
/*     */       
/* 222 */       int best1 = -1;
/* 223 */       double heuristic1 = Double.MAX_VALUE;
/* 224 */       int best2 = -1;
/* 225 */       double heuristic2 = Double.MAX_VALUE;
/* 226 */       int best3 = -1;
/* 227 */       double heuristic3 = Double.MAX_VALUE;
/*     */       
/* 229 */       Vector4d edgeDirection1 = calculateEdgeDirection(two, three, one, normal);
/* 230 */       Vector4d edgeDirection2 = calculateEdgeDirection(one, three, two, normal);
/* 231 */       Vector4d edgeDirection3 = calculateEdgeDirection(one, two, three, normal);
/*     */       
/* 233 */       for (int k = 0; k < points.length; k++) {
/* 234 */         class_2338 kPos = points[k];
/*     */         
/* 236 */         if (k != triangle.v2 && k != triangle.v3) {
/* 237 */           int triangleId = calculateTriangleId(k, triangle.v2, triangle.v3, points.length);
/* 238 */           if (kPos.method_10263() * edgeDirection1.x + kPos.method_10264() * edgeDirection1.y + kPos.method_10260() * edgeDirection1.z < edgeDirection1.w) {
/* 239 */             intOpenHashSet2.add(triangleId);
/* 240 */           } else if (!nearlyDone && !intOpenHashSet1.contains(triangleId) && calculateNormal(kPos, two, three) != null) {
/* 241 */             double heuristic = calculateHeuristic(kPos, two, three);
/* 242 */             if (heuristic >= 0.0D && heuristic < heuristic1) {
/* 243 */               angle = heuristic;
/* 244 */               best1 = k;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 249 */         if (k != triangle.v1 && k != triangle.v3) {
/* 250 */           int triangleId = calculateTriangleId(triangle.v1, k, triangle.v3, points.length);
/* 251 */           if (kPos.method_10263() * edgeDirection2.x + kPos.method_10264() * edgeDirection2.y + kPos.method_10260() * edgeDirection2.z < edgeDirection2.w) {
/* 252 */             intOpenHashSet2.add(triangleId);
/* 253 */           } else if (!nearlyDone && !intOpenHashSet1.contains(triangleId) && calculateNormal(one, kPos, three) != null) {
/* 254 */             double heuristic = calculateHeuristic(one, kPos, three);
/* 255 */             if (heuristic >= 0.0D && heuristic < heuristic2) {
/* 256 */               heuristic2 = heuristic;
/* 257 */               best2 = k;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 262 */         if (k != triangle.v1 && k != triangle.v2) {
/* 263 */           int triangleId = calculateTriangleId(triangle.v1, triangle.v2, k, points.length);
/* 264 */           if (kPos.method_10263() * edgeDirection3.x + kPos.method_10264() * edgeDirection3.y + kPos.method_10260() * edgeDirection3.z < edgeDirection3.w) {
/* 265 */             intOpenHashSet2.add(triangleId);
/* 266 */           } else if (!nearlyDone && !intOpenHashSet1.contains(triangleId) && calculateNormal(one, two, kPos) != null) {
/* 267 */             double heuristic = calculateHeuristic(one, two, kPos);
/*     */             
/* 269 */             if (heuristic >= 0.0D && heuristic < heuristic3) {
/* 270 */               heuristic3 = heuristic;
/* 271 */               best3 = k;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 277 */       if (best1 >= 0) {
/* 278 */         triangles.add(new Triangle(best1, triangle.v2, triangle.v3, angle));
/* 279 */         intOpenHashSet1.add(calculateTriangleId(best1, triangle.v2, triangle.v3, points.length));
/*     */       } 
/* 281 */       if (best2 >= 0) {
/* 282 */         triangles.add(new Triangle(triangle.v1, best2, triangle.v3, heuristic2));
/* 283 */         intOpenHashSet1.add(calculateTriangleId(triangle.v1, best2, triangle.v3, points.length));
/*     */       } 
/* 285 */       if (best3 >= 0) {
/* 286 */         triangles.add(new Triangle(triangle.v1, triangle.v2, best3, heuristic3));
/* 287 */         intOpenHashSet1.add(calculateTriangleId(triangle.v1, triangle.v2, best3, points.length));
/*     */       } 
/*     */ 
/*     */       
/* 291 */       if (!nearlyDone) {
/* 292 */         if (!usedVert1) {
/* 293 */           usedVertices.set(triangle.v1);
/* 294 */           remainingVertices--;
/*     */         } 
/* 296 */         if (!usedVert2) {
/* 297 */           usedVertices.set(triangle.v2);
/* 298 */           remainingVertices--;
/*     */         } 
/* 300 */         if (!usedVert3) {
/* 301 */           usedVertices.set(triangle.v3);
/* 302 */           remainingVertices--;
/*     */         } 
/*     */         
/* 305 */         if (remainingVertices <= 0) {
/* 306 */           triangles.addAll(failedNearlyDone);
/* 307 */           nearlyDone = true;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int calculateTriangleId(int v1, int v2, int v3, int numPoints) {
/*     */     int min1;
/*     */     int min2;
/*     */     int min3;
/* 319 */     if (v1 < v2 && v1 < v3) {
/* 320 */       min1 = v1;
/* 321 */       if (v2 < v3) {
/* 322 */         min2 = v2;
/* 323 */         min3 = v3;
/*     */       } else {
/* 325 */         min2 = v3;
/* 326 */         min3 = v2;
/*     */       } 
/* 328 */     } else if (v2 < v3) {
/* 329 */       min1 = v2;
/* 330 */       if (v1 < v3) {
/* 331 */         min2 = v1;
/* 332 */         min3 = v3;
/*     */       } else {
/* 334 */         min2 = v3;
/* 335 */         min3 = v1;
/*     */       } 
/*     */     } else {
/* 338 */       min1 = v3;
/* 339 */       if (v1 < v2) {
/* 340 */         min2 = v1;
/* 341 */         min3 = v2;
/*     */       } else {
/* 343 */         min2 = v2;
/* 344 */         min3 = v1;
/*     */       } 
/*     */     } 
/*     */     
/* 348 */     return min1 + min2 * numPoints + min3 * numPoints * numPoints;
/*     */   }
/*     */   private static double calculateHeuristic(class_2338 one, class_2338 two, class_2338 three) {
/*     */     double multiplier;
/* 352 */     int leftX = one.method_10263() - two.method_10263();
/* 353 */     int leftY = one.method_10264() - two.method_10264();
/* 354 */     int leftZ = one.method_10260() - two.method_10260();
/*     */     
/* 356 */     int rightX = one.method_10263() - three.method_10263();
/* 357 */     int rightY = one.method_10264() - three.method_10264();
/* 358 */     int rightZ = one.method_10260() - three.method_10260();
/*     */     
/* 360 */     double angle1 = getAngle(one, two, three);
/* 361 */     double angle2 = getAngle(three, one, two);
/* 362 */     double angle3 = getAngle(two, three, one);
/*     */     
/* 364 */     double maxAngle = Math.toDegrees(Math.max(angle1, Math.max(angle2, angle3)));
/* 365 */     if (maxAngle > 160.0D) return -1.0D;
/*     */ 
/*     */     
/* 368 */     if (maxAngle <= 120.0D) {
/* 369 */       multiplier = 1.0D;
/*     */     } else {
/* 371 */       multiplier = 60.0D / (180.0D - maxAngle);
/*     */     } 
/*     */     
/* 374 */     int otherX = two.method_10263() - three.method_10263();
/* 375 */     int otherY = two.method_10264() - three.method_10264();
/* 376 */     int otherZ = two.method_10260() - three.method_10260();
/*     */     
/* 378 */     double edgeLength1 = Math.sqrt((leftX * leftX + leftY * leftY + leftZ * leftZ));
/* 379 */     double edgeLength2 = Math.sqrt((rightX * rightX + rightY * rightY + rightZ * rightZ));
/* 380 */     double edgeLength3 = Math.sqrt((otherX * otherX + otherY * otherY + otherZ * otherZ));
/*     */     
/* 382 */     double edgeLength = Math.max(edgeLength1, Math.max(edgeLength2, edgeLength3));
/* 383 */     return edgeLength * multiplier;
/*     */   }
/*     */   
/*     */   private static double getAngle(class_2338 one, class_2338 two, class_2338 three) {
/* 387 */     int x1 = one.method_10263();
/* 388 */     int x2 = two.method_10263();
/* 389 */     int x3 = three.method_10263();
/* 390 */     int y1 = one.method_10264();
/* 391 */     int y2 = two.method_10264();
/* 392 */     int y3 = three.method_10264();
/* 393 */     int z1 = one.method_10260();
/* 394 */     int z2 = two.method_10260();
/* 395 */     int z3 = three.method_10260();
/*     */     
/* 397 */     int num = (x2 - x1) * (x3 - x1) + (y2 - y1) * (y3 - y1) + (z2 - z1) * (z3 - z1);
/*     */ 
/*     */     
/* 400 */     double den = Math.sqrt(Math.pow((x2 - x1), 2.0D) + Math.pow((y2 - y1), 2.0D) + Math.pow((z2 - z1), 2.0D)) * Math.sqrt(Math.pow((x3 - x1), 2.0D) + Math.pow((y3 - y1), 2.0D) + Math.pow((z3 - z1), 2.0D));
/*     */     
/* 402 */     return Math.acos(num / den);
/*     */   }
/*     */   @Nullable
/*     */   private static Vector3d calculateNormal(class_2338 one, class_2338 two, class_2338 three) {
/* 406 */     int leftX = one.method_10263() - two.method_10263();
/* 407 */     int leftY = one.method_10264() - two.method_10264();
/* 408 */     int leftZ = one.method_10260() - two.method_10260();
/*     */     
/* 410 */     int rightX = one.method_10263() - three.method_10263();
/* 411 */     int rightY = one.method_10264() - three.method_10264();
/* 412 */     int rightZ = one.method_10260() - three.method_10260();
/*     */ 
/*     */     
/* 415 */     long normalX = leftY * rightZ - leftZ * rightY;
/* 416 */     long normalY = leftZ * rightX - leftX * rightZ;
/* 417 */     long normalZ = leftX * rightY - leftY * rightX;
/*     */     
/* 419 */     long normalLengthSq = normalX * normalX + normalY * normalY + normalZ * normalZ;
/*     */     
/* 421 */     if (normalLengthSq > 1.0E-5D) {
/* 422 */       double normalLength = Math.sqrt(normalLengthSq);
/* 423 */       return new Vector3d(normalX / normalLength, normalY / normalLength, normalZ / normalLength);
/*     */     } 
/* 425 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Vector4d calculateEdgeDirection(class_2338 one, class_2338 two, class_2338 three, Vector3d normal) {
/* 430 */     double leftX = (one.method_10263() - two.method_10263());
/* 431 */     double leftY = (one.method_10264() - two.method_10264());
/* 432 */     double leftZ = (one.method_10260() - two.method_10260());
/*     */     
/* 434 */     double rightX = normal.x;
/* 435 */     double rightY = normal.y;
/* 436 */     double rightZ = normal.z;
/*     */ 
/*     */     
/* 439 */     double crossX = leftY * rightZ - leftZ * rightY;
/* 440 */     double crossY = leftZ * rightX - leftX * rightZ;
/* 441 */     double crossZ = leftX * rightY - leftY * rightX;
/* 442 */     double k = one.method_10263() * crossX + one.method_10264() * crossY + one.method_10260() * crossZ;
/*     */     
/* 444 */     if (three.method_10263() * crossX + three.method_10264() * crossY + three.method_10260() * crossZ >= k) {
/* 445 */       crossX *= -1.0D;
/* 446 */       crossY *= -1.0D;
/* 447 */       crossZ *= -1.0D;
/* 448 */       k = one.method_10263() * crossX + one.method_10264() * crossY + one.method_10260() * crossZ;
/*     */     } 
/*     */     
/* 451 */     return new Vector4d(crossX, crossY, crossZ, k);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\rasterization\SmartSurfaceRasterization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */