/*    */ package com.moulberry.axiom.brush_shapes;
/*    */ 
/*    */ import com.moulberry.axiom.utils.Box;
/*    */ 
/*    */ public interface FlatDiskBrushShape
/*    */   extends BrushShape {
/*    */   static FlatDiskBrushShape create(int radius) {
/*  8 */     return new BrushShape(radius);
/*    */   }
/*    */   
/*    */   public static final class BrushShape implements FlatDiskBrushShape {
/*    */     private final int maxRadiusSq;
/*    */     private final float invMaxRadiusSq;
/*    */     private final Box boundingBox;
/*    */     
/*    */     public BrushShape(int radius) {
/* 17 */       this.maxRadiusSq = radius * radius + radius;
/* 18 */       this.invMaxRadiusSq = 1.0F / this.maxRadiusSq;
/* 19 */       this.boundingBox = new Box(-radius, 0, -radius, radius, 0, radius);
/*    */     }
/*    */ 
/*    */     
/*    */     public Box boundingBox() {
/* 24 */       return this.boundingBox;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean isInsideShape(int x, int y, int z) {
/* 29 */       return (y == 0 && x * x + z * z <= this.maxRadiusSq);
/*    */     }
/*    */ 
/*    */     
/*    */     public float sdfSq(int x, int y, int z) {
/* 34 */       return (x * x + z * z) * this.invMaxRadiusSq;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\FlatDiskBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */