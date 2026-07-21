/*    */ package com.moulberry.axiom.brush_shapes;
/*    */ 
/*    */ import com.moulberry.axiom.utils.Box;
/*    */ 
/*    */ public interface OctahedronBrushShape
/*    */   extends BrushShape {
/*    */   static OctahedronBrushShape create(int radius) {
/*  8 */     return new SimpleOctahedronBrushShape(radius);
/*    */   }
/*    */   
/*    */   public static final class SimpleOctahedronBrushShape implements OctahedronBrushShape {
/*    */     private final int size;
/*    */     private final float invSize;
/*    */     private final Box boundingBox;
/*    */     
/*    */     public SimpleOctahedronBrushShape(int size) {
/* 17 */       this.size = size;
/* 18 */       this.invSize = 1.0F / size;
/* 19 */       this.boundingBox = new Box(-size, -size, -size, size, size, size);
/*    */     }
/*    */ 
/*    */     
/*    */     public Box boundingBox() {
/* 24 */       return this.boundingBox;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean isInsideShape(int x, int y, int z) {
/* 29 */       return (Math.abs(x) + Math.abs(y) + Math.abs(z) <= this.size);
/*    */     }
/*    */ 
/*    */     
/*    */     public float sdfSq(int x, int y, int z) {
/* 34 */       float sdf = sdf(x, y, z);
/* 35 */       return sdf * sdf;
/*    */     }
/*    */ 
/*    */     
/*    */     public float sdf(int x, int y, int z) {
/* 40 */       return (Math.abs(x) + Math.abs(y) + Math.abs(z)) * this.invSize;
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean equals(Object o) {
/* 45 */       if (this == o) return true; 
/* 46 */       if (o == null || getClass() != o.getClass()) return false;
/*    */       
/* 48 */       SimpleOctahedronBrushShape that = (SimpleOctahedronBrushShape)o;
/*    */       
/* 50 */       return (this.size == that.size);
/*    */     }
/*    */ 
/*    */     
/*    */     public int hashCode() {
/* 55 */       return this.size;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\OctahedronBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */