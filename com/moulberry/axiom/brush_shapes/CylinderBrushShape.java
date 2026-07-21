/*    */ package com.moulberry.axiom.brush_shapes;
/*    */ 
/*    */ import com.moulberry.axiom.utils.Box;
/*    */ 
/*    */ public interface CylinderBrushShape
/*    */   extends BrushShape {
/*    */   static BrushShape create(int radius, int height) {
/*  8 */     if (height <= 0) {
/*  9 */       return FlatDiskBrushShape.create(radius);
/*    */     }
/* 11 */     return new SimpleCylinderBrushShape(radius, height);
/*    */   }
/*    */   
/*    */   public static final class SimpleCylinderBrushShape implements CylinderBrushShape {
/*    */     private final int maxRadiusSq;
/*    */     private final float invMaxRadiusSq;
/*    */     private final int heightSq;
/*    */     private final float invHeightSq;
/*    */     private final Box boundingBox;
/*    */     
/*    */     public SimpleCylinderBrushShape(int radius, int height) {
/* 22 */       this.maxRadiusSq = radius * radius + radius;
/* 23 */       this.heightSq = height * height;
/* 24 */       this.boundingBox = new Box(-radius, -height, -radius, radius, height, radius);
/*    */       
/* 26 */       float invMaxRadiusSq = 1.0F / this.maxRadiusSq;
/* 27 */       float invHeightSq = 1.0F / this.heightSq;
/* 28 */       if (!Float.isFinite(invMaxRadiusSq)) invMaxRadiusSq = Float.MAX_VALUE; 
/* 29 */       if (!Float.isFinite(invHeightSq)) invHeightSq = Float.MAX_VALUE; 
/* 30 */       this.invMaxRadiusSq = invMaxRadiusSq;
/* 31 */       this.invHeightSq = invHeightSq;
/*    */     }
/*    */ 
/*    */     
/*    */     public Box boundingBox() {
/* 36 */       return this.boundingBox;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean isInsideShape(int x, int y, int z) {
/* 41 */       return (Math.max(y * y * this.maxRadiusSq, (x * x + z * z) * this.heightSq) <= this.maxRadiusSq * this.heightSq);
/*    */     }
/*    */ 
/*    */     
/*    */     public float sdfSq(int x, int y, int z) {
/* 46 */       return Math.max((y * y) * this.invHeightSq, (x * x + z * z) * this.invMaxRadiusSq);
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\CylinderBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */