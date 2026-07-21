/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import com.jhlabs.math.BinaryFunction;
/*    */ import com.jhlabs.math.BlackFunction;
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
/*    */ public abstract class BinaryFilter
/*    */   extends WholeImageFilter
/*    */ {
/* 25 */   protected int newColor = -16777216;
/* 26 */   protected BinaryFunction blackFunction = (BinaryFunction)new BlackFunction();
/* 27 */   protected int iterations = 1;
/*    */   protected Colormap colormap;
/*    */   
/*    */   public void setIterations(int iterations) {
/* 31 */     this.iterations = iterations;
/*    */   }
/*    */   
/*    */   public int getIterations() {
/* 35 */     return this.iterations;
/*    */   }
/*    */   
/*    */   public void setColormap(Colormap colormap) {
/* 39 */     this.colormap = colormap;
/*    */   }
/*    */   
/*    */   public Colormap getColormap() {
/* 43 */     return this.colormap;
/*    */   }
/*    */   
/*    */   public void setNewColor(int newColor) {
/* 47 */     this.newColor = newColor;
/*    */   }
/*    */   
/*    */   public int getNewColor() {
/* 51 */     return this.newColor;
/*    */   }
/*    */   
/*    */   public void setBlackFunction(BinaryFunction blackFunction) {
/* 55 */     this.blackFunction = blackFunction;
/*    */   }
/*    */   
/*    */   public BinaryFunction getBlackFunction() {
/* 59 */     return this.blackFunction;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\BinaryFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */