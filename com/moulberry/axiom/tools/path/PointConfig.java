/*    */ package com.moulberry.axiom.tools.path;
/*    */ 
/*    */ import com.moulberry.axiom.custom_blocks.CustomBlockState;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public final class PointConfig
/*    */ {
/*    */   public boolean overrideBlock;
/*    */   public boolean overrideRadius;
/*    */   public CustomBlockState block;
/*    */   public int[] radius;
/*    */   public int[] easing;
/*    */   public int[] easingType;
/*    */   
/*    */   public PointConfig(PointConfig other) {
/* 16 */     this(other.overrideBlock, other.overrideRadius, other.block, other.radius[0], other.easing[0], other.easingType[0]);
/*    */   }
/*    */ 
/*    */   
/*    */   public PointConfig(boolean overrideBlock, boolean overrideRadius, CustomBlockState block, int radius) {
/* 21 */     this(overrideBlock, overrideRadius, block, radius, 0, 0);
/*    */   }
/*    */   
/*    */   public PointConfig(boolean overrideBlock, boolean overrideRadius, CustomBlockState block, int radius, int easing, int easingType) {
/* 25 */     this.overrideBlock = overrideBlock;
/* 26 */     this.overrideRadius = overrideRadius;
/* 27 */     this.block = block;
/* 28 */     this.radius = new int[] { radius };
/* 29 */     this.easing = new int[] { easing };
/* 30 */     this.easingType = new int[] { easingType };
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object obj) {
/* 35 */     if (obj == this) return true; 
/* 36 */     if (obj == null || obj.getClass() != getClass()) return false; 
/* 37 */     PointConfig that = (PointConfig)obj;
/* 38 */     return (this.overrideBlock == that.overrideBlock && this.overrideRadius == that.overrideRadius && 
/*    */       
/* 40 */       Objects.equals(this.block, that.block) && this.radius == that.radius);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 46 */     return Objects.hash(new Object[] { Boolean.valueOf(this.overrideBlock), Boolean.valueOf(this.overrideRadius), this.block, this.radius });
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 51 */     return "PointConfig[overrideBlock=" + this.overrideBlock + ", overrideRadius=" + this.overrideRadius + ", block=" + String.valueOf(this.block) + ", radius=" + String.valueOf(this.radius) + "]";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\PointConfig.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */