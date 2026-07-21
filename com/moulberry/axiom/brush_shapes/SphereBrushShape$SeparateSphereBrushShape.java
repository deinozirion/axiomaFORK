/*     */ package com.moulberry.axiom.brush_shapes;
/*     */ 
/*     */ import com.moulberry.axiom.utils.Box;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SeparateSphereBrushShape
/*     */   implements SphereBrushShape
/*     */ {
/*     */   private final float invMaxRadiusSqX;
/*     */   private final float invMaxRadiusSqY;
/*     */   private final float invMaxRadiusSqZ;
/*     */   private final Box boundingBox;
/*     */   
/*     */   public SeparateSphereBrushShape(int radiusX, int radiusY, int radiusZ) {
/*  79 */     this.boundingBox = new Box(-radiusX, -radiusY, -radiusZ, radiusX, radiusY, radiusZ);
/*     */     
/*  81 */     float invMaxRadiusSqX = 1.0F / (radiusX * radiusX + radiusX);
/*  82 */     float invMaxRadiusSqY = 1.0F / (radiusY * radiusY + radiusY);
/*  83 */     float invMaxRadiusSqZ = 1.0F / (radiusZ * radiusZ + radiusZ);
/*  84 */     if (!Float.isFinite(invMaxRadiusSqX)) invMaxRadiusSqX = Float.MAX_VALUE; 
/*  85 */     if (!Float.isFinite(invMaxRadiusSqY)) invMaxRadiusSqY = Float.MAX_VALUE; 
/*  86 */     if (!Float.isFinite(invMaxRadiusSqZ)) invMaxRadiusSqZ = Float.MAX_VALUE; 
/*  87 */     this.invMaxRadiusSqX = invMaxRadiusSqX;
/*  88 */     this.invMaxRadiusSqY = invMaxRadiusSqY;
/*  89 */     this.invMaxRadiusSqZ = invMaxRadiusSqZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public Box boundingBox() {
/*  94 */     return this.boundingBox;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInsideShape(int x, int y, int z) {
/*  99 */     return ((x * x) * this.invMaxRadiusSqX + (y * y) * this.invMaxRadiusSqY + (z * z) * this.invMaxRadiusSqZ <= 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public float sdfSq(int x, int y, int z) {
/* 104 */     return (x * x) * this.invMaxRadiusSqX + (y * y) * this.invMaxRadiusSqY + (z * z) * this.invMaxRadiusSqZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 109 */     if (this == o) return true; 
/* 110 */     if (o == null || getClass() != o.getClass()) return false;
/*     */     
/* 112 */     SeparateSphereBrushShape that = (SeparateSphereBrushShape)o;
/*     */     
/* 114 */     if (Float.compare(that.invMaxRadiusSqX, this.invMaxRadiusSqX) != 0) return false; 
/* 115 */     if (Float.compare(that.invMaxRadiusSqY, this.invMaxRadiusSqY) != 0) return false; 
/* 116 */     return (Float.compare(that.invMaxRadiusSqZ, this.invMaxRadiusSqZ) == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 121 */     int result = (this.invMaxRadiusSqX != 0.0F) ? Float.floatToIntBits(this.invMaxRadiusSqX) : 0;
/* 122 */     result = 31 * result + ((this.invMaxRadiusSqY != 0.0F) ? Float.floatToIntBits(this.invMaxRadiusSqY) : 0);
/* 123 */     result = 31 * result + ((this.invMaxRadiusSqZ != 0.0F) ? Float.floatToIntBits(this.invMaxRadiusSqZ) : 0);
/* 124 */     return result;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\SphereBrushShape$SeparateSphereBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */