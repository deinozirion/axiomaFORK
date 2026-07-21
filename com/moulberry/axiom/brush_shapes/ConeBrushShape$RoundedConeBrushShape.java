/*     */ package com.moulberry.axiom.brush_shapes;
/*     */ 
/*     */ import com.moulberry.axiom.rasterization.RasterizationHelper;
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
/*     */ public final class RoundedConeBrushShape
/*     */   implements ConeBrushShape
/*     */ {
/*     */   private final float invMaxRadiusSq;
/*     */   private final int radius;
/*     */   private final int height;
/*     */   private final float invHeight;
/*     */   private final Box boundingBox;
/*     */   private final float rounding;
/*     */   private final float ellipsoidScale;
/*     */   private final float ellipsoidOffset;
/*     */   private final float ellipsoidRadiusY;
/*     */   private final float ellipsoidInvRadiusSqY;
/*     */   private final float maxEllipsoidDistance;
/*     */   private final int coneDirection;
/*     */   
/*     */   public RoundedConeBrushShape(int radius, int height, float rounding, int coneDirection) {
/*  48 */     this.invMaxRadiusSq = 1.0F / (radius + 0.5F) * (radius + 0.5F);
/*  49 */     this.radius = radius;
/*  50 */     this.height = height;
/*  51 */     this.rounding = rounding;
/*  52 */     this.coneDirection = coneDirection;
/*  53 */     this.invHeight = 1.0F / height;
/*  54 */     this.boundingBox = new Box(-radius, -height, -radius, radius, height, radius);
/*     */     
/*  56 */     float s = 2.0F;
/*  57 */     float mNumer = this.rounding * this.rounding * 12.0F;
/*  58 */     float mDenom = 8.0F;
/*  59 */     this.ellipsoidScale = (float)Math.sqrt((mNumer / mDenom));
/*     */     
/*  61 */     float v = this.rounding * 2.0F - 2.0F + (float)Math.sqrt((2.0F * this.ellipsoidScale * this.ellipsoidScale - 2.0F * this.rounding * this.rounding));
/*  62 */     v = v * this.height / 2.0F + 0.5F;
/*  63 */     this.ellipsoidOffset = v;
/*     */     
/*  65 */     this.ellipsoidRadiusY = this.height / 2.0F * (float)Math.sqrt(2.0D) - 0.5F;
/*  66 */     this.ellipsoidInvRadiusSqY = RasterizationHelper.calcInvRadiusSq(this.ellipsoidRadiusY);
/*     */     
/*  68 */     this.maxEllipsoidDistance = RasterizationHelper.distancePointEllipsoid((this.radius + 0.5F) * this.ellipsoidScale, (this.ellipsoidRadiusY + 0.5F) * this.ellipsoidScale, (this.radius + 0.5F) * this.ellipsoidScale, 0.0F, this.height * (1.0F - this.rounding) + this.ellipsoidOffset, 0.0F, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box boundingBox() {
/*  75 */     return this.boundingBox;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInsideShape(int x, int y, int z) {
/*  80 */     if (y != 0 && this.coneDirection != 0) {
/*  81 */       if (((y > 0) ? true : false) != ((this.coneDirection == 1) ? true : false)) {
/*  82 */         return false;
/*     */       }
/*     */     }
/*     */     
/*  86 */     float rhs = 1.0F - Math.abs(y) * this.invHeight;
/*  87 */     if (rhs < 0.0F) return false;
/*     */     
/*  89 */     if (rhs < this.rounding) {
/*  90 */       float yo = Math.abs(y) + this.ellipsoidOffset;
/*  91 */       return ((x * x + z * z) * this.invMaxRadiusSq <= this.ellipsoidScale * this.ellipsoidScale - yo * yo * this.ellipsoidInvRadiusSqY);
/*     */     } 
/*  93 */     return ((x * x + z * z) * this.invMaxRadiusSq <= rhs * rhs);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float sdfSq(int x, int y, int z) {
/*  99 */     float sdf = sdf(x, y, z);
/* 100 */     return sdf * sdf;
/*     */   }
/*     */ 
/*     */   
/*     */   public float sdf(int x, int y, int z) {
/* 105 */     float scaledHeight = Math.abs(y) * this.invHeight;
/* 106 */     if (scaledHeight >= 1.0F - this.rounding) {
/* 107 */       float surfaceDistance = RasterizationHelper.distancePointEllipsoid((this.radius + 0.5F) * this.ellipsoidScale, (this.ellipsoidRadiusY + 0.5F) * this.ellipsoidScale, (this.radius + 0.5F) * this.ellipsoidScale, x, 
/*     */           
/* 109 */           Math.abs(y) + this.ellipsoidOffset, z, null);
/*     */       
/* 111 */       if (!isInsideShape(x, y, z)) {
/* 112 */         surfaceDistance *= -1.0F;
/*     */       }
/*     */       
/* 115 */       if (surfaceDistance > this.maxEllipsoidDistance) {
/* 116 */         return 0.0F;
/*     */       }
/*     */       
/* 119 */       return 1.0F - this.rounding + this.rounding * (this.maxEllipsoidDistance - surfaceDistance) / this.maxEllipsoidDistance;
/*     */     } 
/* 121 */     return scaledHeight + (float)Math.sqrt(((x * x + z * z) * this.invMaxRadiusSq));
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\brush_shapes\ConeBrushShape$RoundedConeBrushShape.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */