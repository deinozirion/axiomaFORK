/*     */ package com.moulberry.axiom.brush_shapes;
/*     */ 
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ 
/*     */ public interface CubeBrushShape
/*     */   extends BrushShape {
/*     */   static CubeBrushShape create(int radius) {
/*   8 */     return new SimpleCubeBrushShape(radius);
/*     */   }
/*     */   
/*     */   static CubeBrushShape create(int radiusX, int radiusY, int radiusZ) {
/*  12 */     if (radiusX == radiusY && radiusX == radiusZ) {
/*  13 */       return create(radiusX);
/*     */     }
/*  15 */     return new SeparateCubeBrushShape(radiusX, radiusY, radiusZ);
/*     */   }
/*     */   
/*     */   public static final class SimpleCubeBrushShape
/*     */     implements CubeBrushShape {
/*     */     private final int size;
/*     */     private final float invSize;
/*     */     private final float invSizeSq;
/*     */     private final Box boundingBox;
/*     */     
/*     */     public SimpleCubeBrushShape(int size) {
/*  26 */       this.size = size;
/*  27 */       this.invSize = 1.0F / size;
/*  28 */       this.invSizeSq = 1.0F / (size * size);
/*  29 */       this.boundingBox = new Box(-size, -size, -size, size, size, size);
/*     */     }
/*     */ 
/*     */     
/*     */     public Box boundingBox() {
/*  34 */       return this.boundingBox;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isInsideShape(int x, int y, int z) {
/*  39 */       return (Math.abs(x) <= this.size && Math.abs(y) <= this.size && Math.abs(z) <= this.size);
/*     */     }
/*     */ 
/*     */     
/*     */     public float sdfSq(int x, int y, int z) {
/*  44 */       return Math.max(x * x, Math.max(y * y, z * z)) * this.invSizeSq;
/*     */     }
/*     */ 
/*     */     
/*     */     public float sdf(int x, int y, int z) {
/*  49 */       return Math.max(Math.abs(x), Math.max(Math.abs(y), Math.abs(z))) * this.invSize;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object o) {
/*  54 */       if (this == o) return true; 
/*  55 */       if (o == null || getClass() != o.getClass()) return false;
/*     */       
/*  57 */       SimpleCubeBrushShape that = (SimpleCubeBrushShape)o;
/*     */       
/*  59 */       return (this.size == that.size);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/*  64 */       return this.size;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class SeparateCubeBrushShape implements CubeBrushShape {
/*     */     private final int radiusX;
/*     */     private final int radiusY;
/*     */     private final int radiusZ;
/*     */     private final float invRadiusX;
/*     */     private final float invRadiusY;
/*     */     private final float invRadiusZ;
/*     */     private final Box boundingBox;
/*     */     
/*     */     public SeparateCubeBrushShape(int radiusX, int radiusY, int radiusZ) {
/*  78 */       this.radiusX = radiusX;
/*  79 */       this.radiusY = radiusY;
/*  80 */       this.radiusZ = radiusZ;
/*  81 */       this.boundingBox = new Box(-radiusX, -radiusY, -radiusZ, radiusX, radiusY, radiusZ);
/*     */       
/*  83 */       float invRadiusX = 1.0F / this.radiusX;
/*  84 */       float invRadiusY = 1.0F / this.radiusY;
/*  85 */       float invRadiusZ = 1.0F / this.radiusZ;
/*  86 */       if (!Float.isFinite(invRadiusX)) invRadiusX = Float.MAX_VALUE; 
/*  87 */       if (!Float.isFinite(invRadiusY)) invRadiusY = Float.MAX_VALUE; 
/*  88 */       if (!Float.isFinite(invRadiusZ)) invRadiusZ = Float.MAX_VALUE; 
/*  89 */       this.invRadiusX = invRadiusX;
/*  90 */       this.invRadiusY = invRadiusY;
/*  91 */       this.invRadiusZ = invRadiusZ;
/*     */     }
/*     */ 
/*     */     
/*     */     public Box boundingBox() {
/*  96 */       return this.boundingBox;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isInsideShape(int x, int y, int z) {
/* 101 */       return (Math.abs(x) <= this.radiusX && Math.abs(y) <= this.radiusY && Math.abs(z) <= this.radiusZ);
/*     */     }
/*     */ 
/*     */     
/*     */     public float sdfSq(int x, int y, int z) {
/* 106 */       return Math.max((x * x) * this.invRadiusX * this.invRadiusX, Math.max((y * y) * this.invRadiusY * this.invRadiusY, (z * z) * this.invRadiusZ * this.invRadiusZ));
/*     */     }
/*     */ 
/*     */     
/*     */     public float sdf(int x, int y, int z) {
/* 111 */       return Math.max(Math.abs(x) * this.invRadiusX, Math.max(Math.abs(y) * this.invRadiusY, Math.abs(z) * this.invRadiusZ));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object o) {
/* 116 */       if (this == o) return true; 
/* 117 */       if (o == null || getClass() != o.getClass()) return false;
/*     */       
/* 119 */       SeparateCubeBrushShape that = (SeparateCubeBrushShape)o;
/*     */       
/* 121 */       if (this.radiusX != that.radiusX) return false; 
/* 122 */       if (this.radiusY != that.radiusY) return false; 
/* 123 */       return (this.radiusZ == that.radiusZ);
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 128 */       int result = this.radiusX;
/* 129 */       result = 31 * result + this.radiusY;
/* 130 */       result = 31 * result + this.radiusZ;
/* 131 */       return result;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\CubeBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */