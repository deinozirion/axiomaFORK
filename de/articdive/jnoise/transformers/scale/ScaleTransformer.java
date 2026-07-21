/*    */ package de.articdive.jnoise.transformers.scale;
/*    */ 
/*    */ import de.articdive.jnoise.core.api.transformers.SimpleTransformer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ScaleTransformer
/*    */   implements SimpleTransformer
/*    */ {
/*    */   private final double scaleX;
/*    */   private final double scaleY;
/*    */   private final double scaleZ;
/*    */   private final double scaleW;
/*    */   
/*    */   public ScaleTransformer(double scale) {
/* 20 */     this(scale, scale, scale, scale);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ScaleTransformer(double scaleX, double scaleY, double scaleZ, double scaleW) {
/* 30 */     if (scaleX == 0.0D || scaleY == 0.0D || scaleZ == 0.0D || scaleW == 0.0D) {
/* 31 */       throw new IllegalArgumentException("A scale value must be a non-zero value");
/*    */     }
/* 33 */     this.scaleX = scaleX;
/* 34 */     this.scaleY = scaleY;
/* 35 */     this.scaleZ = scaleZ;
/* 36 */     this.scaleW = scaleW;
/*    */   }
/*    */ 
/*    */   
/*    */   public double transformX(double x) {
/* 41 */     return x * this.scaleX;
/*    */   }
/*    */ 
/*    */   
/*    */   public double transformY(double y) {
/* 46 */     return y * this.scaleY;
/*    */   }
/*    */ 
/*    */   
/*    */   public double transformZ(double z) {
/* 51 */     return z * this.scaleZ;
/*    */   }
/*    */ 
/*    */   
/*    */   public double transformW(double w) {
/* 56 */     return w * this.scaleW;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\de\articdive\jnoise\transformers\scale\ScaleTransformer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */