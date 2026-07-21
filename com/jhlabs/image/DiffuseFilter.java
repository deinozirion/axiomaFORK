/*    */ package com.jhlabs.image;
/*    */ 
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
/*    */ 
/*    */ public class DiffuseFilter
/*    */   extends TransformFilter
/*    */ {
/*    */   public float[] sinTable;
/*    */   public float[] cosTable;
/* 29 */   public float scale = 4.0F;
/*    */   
/*    */   public DiffuseFilter() {
/* 32 */     setEdgeAction(1);
/*    */   }
/*    */   
/*    */   public void setScale(float scale) {
/* 36 */     this.scale = scale;
/*    */   }
/*    */   
/*    */   public float getScale() {
/* 40 */     return this.scale;
/*    */   }
/*    */   
/*    */   protected void transformInverse(int x, int y, float[] out) {
/* 44 */     int angle = (int)(Math.random() * 255.0D);
/* 45 */     float distance = (float)Math.random();
/* 46 */     out[0] = x + distance * this.sinTable[angle];
/* 47 */     out[1] = y + distance * this.cosTable[angle];
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 51 */     this.sinTable = new float[256];
/* 52 */     this.cosTable = new float[256];
/* 53 */     for (int i = 0; i < 256; i++) {
/* 54 */       float angle = 6.2831855F * i / 256.0F;
/* 55 */       this.sinTable[i] = (float)(this.scale * Math.sin(angle));
/* 56 */       this.cosTable[i] = (float)(this.scale * Math.cos(angle));
/*    */     } 
/* 58 */     return super.filter(src, dst);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 62 */     return "Distort/Diffuse...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\DiffuseFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */