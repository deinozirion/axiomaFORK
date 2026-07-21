/*    */ package com.moulberry.axiom.brush_shapes;
/*    */ 
/*    */ import com.moulberry.axiom.utils.Box;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class SimpleSphereBrushShape
/*    */   implements SphereBrushShape
/*    */ {
/*    */   private final int maxRadiusSq;
/*    */   private final float invMaxRadiusSq;
/*    */   private final Box boundingBox;
/*    */   
/*    */   public SimpleSphereBrushShape(int radius) {
/* 37 */     this.maxRadiusSq = radius * radius + radius;
/* 38 */     this.invMaxRadiusSq = 1.0F / this.maxRadiusSq;
/* 39 */     this.boundingBox = new Box(-radius, -radius, -radius, radius, radius, radius);
/*    */   }
/*    */ 
/*    */   
/*    */   public Box boundingBox() {
/* 44 */     return this.boundingBox;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isInsideShape(int x, int y, int z) {
/* 49 */     return (x * x + y * y + z * z <= this.maxRadiusSq);
/*    */   }
/*    */ 
/*    */   
/*    */   public float sdfSq(int x, int y, int z) {
/* 54 */     return (x * x + y * y + z * z) * this.invMaxRadiusSq;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 59 */     if (this == o) return true; 
/* 60 */     if (o == null || getClass() != o.getClass()) return false;
/*    */     
/* 62 */     SimpleSphereBrushShape that = (SimpleSphereBrushShape)o;
/* 63 */     return (this.maxRadiusSq == that.maxRadiusSq);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 68 */     return this.maxRadiusSq;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\SphereBrushShape$SimpleSphereBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */