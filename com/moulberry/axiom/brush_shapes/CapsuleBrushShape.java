/*    */ package com.moulberry.axiom.brush_shapes;
/*    */ 
/*    */ import com.moulberry.axiom.utils.Box;
/*    */ 
/*    */ public interface CapsuleBrushShape
/*    */   extends BrushShape {
/*    */   static BrushShape create(int radius, int height) {
/*  8 */     if (height <= 0) {
/*  9 */       return SphereBrushShape.create(radius);
/*    */     }
/* 11 */     return new SimpleCapsuleBrushShape(radius, height);
/*    */   }
/*    */   
/*    */   public static final class SimpleCapsuleBrushShape implements CapsuleBrushShape {
/*    */     private final int maxRadiusSq;
/*    */     private final float invMaxRadiusSq;
/*    */     private final int cylinderHeight;
/*    */     private final int cylinderHeightSq;
/*    */     private final Box boundingBox;
/*    */     
/*    */     public SimpleCapsuleBrushShape(int radius, int height) {
/* 22 */       this.maxRadiusSq = radius * radius + radius;
/* 23 */       this.cylinderHeight = height;
/* 24 */       this.cylinderHeightSq = this.cylinderHeight * this.cylinderHeight;
/* 25 */       this.boundingBox = new Box(-radius, -height - radius, -radius, radius, height + radius, radius);
/*    */       
/* 27 */       float invMaxRadiusSq = 1.0F / this.maxRadiusSq;
/* 28 */       if (!Float.isFinite(invMaxRadiusSq)) invMaxRadiusSq = Float.MAX_VALUE; 
/* 29 */       this.invMaxRadiusSq = invMaxRadiusSq;
/*    */     }
/*    */ 
/*    */     
/*    */     public Box boundingBox() {
/* 34 */       return this.boundingBox;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean isInsideShape(int x, int y, int z) {
/* 39 */       if (y * y <= this.cylinderHeightSq) {
/* 40 */         return (Math.max(y * y * this.maxRadiusSq, (x * x + z * z) * this.cylinderHeightSq) <= this.maxRadiusSq * this.cylinderHeightSq);
/*    */       }
/* 42 */       y = Math.abs(y) - this.cylinderHeight;
/* 43 */       return (x * x + y * y + z * z <= this.maxRadiusSq);
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public float sdfSq(int x, int y, int z) {
/* 49 */       if (y * y <= this.cylinderHeightSq) {
/* 50 */         return (x * x + z * z) * this.invMaxRadiusSq;
/*    */       }
/* 52 */       y = Math.abs(y) - this.cylinderHeight;
/* 53 */       return (x * x + y * y + z * z) * this.invMaxRadiusSq;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\CapsuleBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */