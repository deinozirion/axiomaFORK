/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import com.jhlabs.math.Noise;
/*    */ import java.awt.image.BufferedImage;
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
/*    */ public class MarbleFilter
/*    */   extends TransformFilter
/*    */ {
/*    */   public float[] sinTable;
/*    */   public float[] cosTable;
/* 29 */   public float xScale = 4.0F;
/* 30 */   public float yScale = 4.0F;
/* 31 */   public float amount = 1.0F;
/* 32 */   public float turbulence = 1.0F;
/*    */   
/*    */   public MarbleFilter() {
/* 35 */     setEdgeAction(1);
/*    */   }
/*    */   
/*    */   public void setXScale(float xScale) {
/* 39 */     this.xScale = xScale;
/*    */   }
/*    */   
/*    */   public float getXScale() {
/* 43 */     return this.xScale;
/*    */   }
/*    */   
/*    */   public void setYScale(float yScale) {
/* 47 */     this.yScale = yScale;
/*    */   }
/*    */   
/*    */   public float getYScale() {
/* 51 */     return this.yScale;
/*    */   }
/*    */   
/*    */   public void setAmount(float amount) {
/* 55 */     this.amount = amount;
/*    */   }
/*    */   
/*    */   public float getAmount() {
/* 59 */     return this.amount;
/*    */   }
/*    */   
/*    */   public void setTurbulence(float turbulence) {
/* 63 */     this.turbulence = turbulence;
/*    */   }
/*    */   
/*    */   public float getTurbulence() {
/* 67 */     return this.turbulence;
/*    */   }
/*    */   
/*    */   private void initialize() {
/* 71 */     this.sinTable = new float[256];
/* 72 */     this.cosTable = new float[256];
/* 73 */     for (int i = 0; i < 256; i++) {
/* 74 */       float angle = 6.2831855F * i / 256.0F * this.turbulence;
/* 75 */       this.sinTable[i] = (float)(-this.yScale * Math.sin(angle));
/* 76 */       this.cosTable[i] = (float)(this.yScale * Math.cos(angle));
/*    */     } 
/*    */   }
/*    */   
/*    */   private int displacementMap(int x, int y) {
/* 81 */     return PixelUtils.clamp((int)(127.0F * (1.0F + Noise.noise2(x / this.xScale, y / this.xScale))));
/*    */   }
/*    */   
/*    */   protected void transformInverse(int x, int y, float[] out) {
/* 85 */     int displacement = displacementMap(x, y);
/* 86 */     out[0] = x + this.sinTable[displacement];
/* 87 */     out[1] = y + this.cosTable[displacement];
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 91 */     initialize();
/* 92 */     return super.filter(src, dst);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 96 */     return "Distort/Marble...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MarbleFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */