/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Point;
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
/*    */ public class BlockFilter
/*    */   extends TransformFilter
/*    */ {
/*    */   static final long serialVersionUID = 8077109551486196569L;
/* 29 */   private int blockSize = 2;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setBlockSize(int blockSize) {
/* 36 */     this.blockSize = blockSize;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getBlockSize() {
/* 44 */     return this.blockSize;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void transform(int x, int y, Point out) {
/* 52 */     out.x = x / this.blockSize * this.blockSize;
/* 53 */     out.y = y / this.blockSize * this.blockSize;
/*    */   }
/*    */   
/*    */   protected void transformInverse(int x, int y, float[] out) {
/* 57 */     out[0] = (x / this.blockSize * this.blockSize);
/* 58 */     out[1] = (y / this.blockSize * this.blockSize);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 62 */     return "Stylize/Mosaic...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\BlockFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */