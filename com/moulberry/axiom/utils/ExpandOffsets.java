/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ import com.moulberry.axiomclientapi.pathers.BallShape;
/*    */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExpandOffsets
/*    */ {
/*    */   public static int[][] create(BallShape shape, int radius, int radiusSquared) {
/* 13 */     int[][] offsets = new int[64][];
/* 14 */     for (int index = 0; index < 64; index++) {
/* 15 */       int minRadiusX = ((index & 0x1) == 0) ? 0 : (-radius - 1);
/* 16 */       int minRadiusY = ((index & 0x2) == 0) ? 0 : (-radius - 1);
/* 17 */       int minRadiusZ = ((index & 0x4) == 0) ? 0 : (-radius - 1);
/* 18 */       int maxRadiusX = ((index & 0x8) == 0) ? 0 : (radius + 1);
/* 19 */       int maxRadiusY = ((index & 0x10) == 0) ? 0 : (radius + 1);
/* 20 */       int maxRadiusZ = ((index & 0x20) == 0) ? 0 : (radius + 1);
/*    */       
/* 22 */       IntArrayList off = new IntArrayList();
/*    */       
/* 24 */       for (int xo = minRadiusX; xo <= maxRadiusX; xo++) {
/* 25 */         for (int yo = minRadiusY; yo <= maxRadiusY; yo++) {
/* 26 */           for (int zo = minRadiusZ; zo <= maxRadiusZ; zo++) {
/* 27 */             if ((xo != 0 || yo != 0 || zo != 0) && 
/* 28 */               shape.distanceSq(xo, yo, zo) <= radiusSquared) {
/* 29 */               off.add(xo);
/* 30 */               off.add(yo);
/* 31 */               off.add(zo);
/*    */             } 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */       
/* 37 */       offsets[index] = off.toIntArray();
/*    */     } 
/*    */     
/* 40 */     return offsets;
/*    */   }
/*    */   
/*    */   public static int[][] create(BallShape shape, int radius) {
/* 44 */     return create(shape, radius, radius * radius + radius);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\ExpandOffsets.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */