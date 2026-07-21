/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ import net.minecraft.class_243;
/*     */ 
/*     */ public class PositionUtils
/*     */ {
/*  10 */   public static final long MIN_POSITION_LONG = class_2338.method_10064(-33554432, -2048, -33554432);
/*     */   static {
/*  12 */     if (MIN_POSITION_LONG != -9223371899415820288L) {
/*  13 */       throw new FaultyImplementationError("BlockPos representation changed!");
/*     */     }
/*     */   }
/*     */   
/*     */   public static class_2350 getNearestDirection(double x, double y, double z) {
/*  18 */     class_2350 direction = class_2350.field_11043;
/*  19 */     double largestDot = 1.401298464324817E-45D;
/*  20 */     for (class_2350 candidate : class_2350.values()) {
/*  21 */       double dot = x * candidate.method_10148() + y * candidate.method_10164() + z * candidate.method_10165();
/*  22 */       if (dot > largestDot) {
/*  23 */         largestDot = dot;
/*  24 */         direction = candidate;
/*     */       } 
/*     */     } 
/*  27 */     return direction;
/*     */   }
/*     */   
/*     */   public static class_2350[] orderedByNearest(class_243 look) {
/*  31 */     double absX = Math.abs(look.field_1352);
/*  32 */     double absY = Math.abs(look.field_1351);
/*  33 */     double absZ = Math.abs(look.field_1350);
/*     */     
/*  35 */     class_2350 directionX = (look.field_1352 > 0.0D) ? class_2350.field_11034 : class_2350.field_11039;
/*  36 */     class_2350 directionY = (look.field_1351 > 0.0D) ? class_2350.field_11036 : class_2350.field_11033;
/*  37 */     class_2350 directionZ = (look.field_1350 > 0.0D) ? class_2350.field_11035 : class_2350.field_11043;
/*  38 */     if (absX > absZ) {
/*  39 */       if (absY > absX) {
/*  40 */         return new class_2350[] { directionY, directionX, directionZ, directionZ.method_10153(), directionX.method_10153(), directionY.method_10153() };
/*     */       }
/*  42 */       if (absZ > absY) {
/*  43 */         return new class_2350[] { directionX, directionZ, directionY, directionY.method_10153(), directionZ.method_10153(), directionX.method_10153() };
/*     */       }
/*  45 */       return new class_2350[] { directionX, directionY, directionZ, directionZ.method_10153(), directionY.method_10153(), directionX.method_10153() };
/*     */     } 
/*  47 */     if (absY > absZ) {
/*  48 */       return new class_2350[] { directionY, directionZ, directionX, directionX.method_10153(), directionZ.method_10153(), directionY.method_10153() };
/*     */     }
/*  50 */     if (absX > absY) {
/*  51 */       return new class_2350[] { directionZ, directionX, directionY, directionY.method_10153(), directionX.method_10153(), directionZ.method_10153() };
/*     */     }
/*  53 */     return new class_2350[] { directionZ, directionY, directionX, directionX.method_10153(), directionY.method_10153(), directionZ.method_10153() };
/*     */   }
/*     */ 
/*     */   
/*     */   public static class_2350 directionFromDelta(int x, int y, int z) {
/*  58 */     if (x == 0) {
/*  59 */       if (y == 0) {
/*  60 */         if (z > 0) {
/*  61 */           return class_2350.field_11035;
/*     */         }
/*  63 */         if (z < 0) {
/*  64 */           return class_2350.field_11043;
/*     */         }
/*  66 */       } else if (z == 0) {
/*  67 */         if (y > 0) {
/*  68 */           return class_2350.field_11036;
/*     */         }
/*  70 */         return class_2350.field_11033;
/*     */       } 
/*  72 */     } else if (y == 0 && z == 0) {
/*  73 */       if (x > 0) {
/*  74 */         return class_2350.field_11034;
/*     */       }
/*  76 */       return class_2350.field_11039;
/*     */     } 
/*  78 */     return null;
/*     */   }
/*     */   
/*     */   public static class_2338 findClosestPoint(class_2338 min, class_2338 max, class_2338 point) {
/*  82 */     return new class_2338(
/*  83 */         Math.max(min.method_10263(), Math.min(max.method_10263(), point.method_10263())), 
/*  84 */         Math.max(min.method_10264(), Math.min(max.method_10264(), point.method_10264())), 
/*  85 */         Math.max(min.method_10260(), Math.min(max.method_10260(), point.method_10260())));
/*     */   }
/*     */ 
/*     */   
/*     */   public static class_2338 findFurthestPoint(class_2338 min, class_2338 max, class_2338 point) {
/*  90 */     class_2338 furthest = null;
/*  91 */     int furthestDistanceSq = Integer.MIN_VALUE;
/*     */     
/*  93 */     for (int i = 0; i < 8; i++) {
/*  94 */       int x = ((i & 0x1) == 0) ? min.method_10263() : max.method_10263();
/*  95 */       int y = ((i & 0x2) == 0) ? min.method_10264() : max.method_10264();
/*  96 */       int z = ((i & 0x4) == 0) ? min.method_10260() : max.method_10260();
/*     */       
/*  98 */       int dx = x - point.method_10263();
/*  99 */       int dy = y - point.method_10264();
/* 100 */       int dz = z - point.method_10260();
/*     */       
/* 102 */       int distanceSq = dx * dx + dy * dy + dz * dz;
/*     */       
/* 104 */       if (furthest == null || distanceSq > furthestDistanceSq) {
/* 105 */         furthest = new class_2338(x, y, z);
/* 106 */         furthestDistanceSq = distanceSq;
/*     */       } 
/*     */     } 
/*     */     
/* 110 */     return furthest;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\PositionUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */