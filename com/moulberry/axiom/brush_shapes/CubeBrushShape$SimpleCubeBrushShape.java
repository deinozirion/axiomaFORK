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
/*    */ public final class SimpleCubeBrushShape
/*    */   implements CubeBrushShape
/*    */ {
/*    */   private final int size;
/*    */   private final float invSize;
/*    */   private final float invSizeSq;
/*    */   private final Box boundingBox;
/*    */   
/*    */   public SimpleCubeBrushShape(int size) {
/* 26 */     this.size = size;
/* 27 */     this.invSize = 1.0F / size;
/* 28 */     this.invSizeSq = 1.0F / (size * size);
/* 29 */     this.boundingBox = new Box(-size, -size, -size, size, size, size);
/*    */   }
/*    */ 
/*    */   
/*    */   public Box boundingBox() {
/* 34 */     return this.boundingBox;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isInsideShape(int x, int y, int z) {
/* 39 */     return (Math.abs(x) <= this.size && Math.abs(y) <= this.size && Math.abs(z) <= this.size);
/*    */   }
/*    */ 
/*    */   
/*    */   public float sdfSq(int x, int y, int z) {
/* 44 */     return Math.max(x * x, Math.max(y * y, z * z)) * this.invSizeSq;
/*    */   }
/*    */ 
/*    */   
/*    */   public float sdf(int x, int y, int z) {
/* 49 */     return Math.max(Math.abs(x), Math.max(Math.abs(y), Math.abs(z))) * this.invSize;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 54 */     if (this == o) return true; 
/* 55 */     if (o == null || getClass() != o.getClass()) return false;
/*    */     
/* 57 */     SimpleCubeBrushShape that = (SimpleCubeBrushShape)o;
/*    */     
/* 59 */     return (this.size == that.size);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 64 */     return this.size;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\CubeBrushShape$SimpleCubeBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */