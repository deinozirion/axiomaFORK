/*    */ package com.jhlabs.image;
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
/*    */ public class GammaFilter
/*    */   extends TransferFilter
/*    */ {
/*    */   private float rGamma;
/*    */   private float gGamma;
/*    */   private float bGamma;
/*    */   
/*    */   public GammaFilter() {
/* 30 */     this(1.0F);
/*    */   }
/*    */   
/*    */   public GammaFilter(float gamma) {
/* 34 */     this(gamma, gamma, gamma);
/*    */   }
/*    */   
/*    */   public GammaFilter(float rGamma, float gGamma, float bGamma) {
/* 38 */     setGamma(rGamma, gGamma, bGamma);
/*    */   }
/*    */   
/*    */   public void setGamma(float rGamma, float gGamma, float bGamma) {
/* 42 */     this.rGamma = rGamma;
/* 43 */     this.gGamma = gGamma;
/* 44 */     this.bGamma = bGamma;
/* 45 */     this.initialized = false;
/*    */   }
/*    */   
/*    */   public void setGamma(float gamma) {
/* 49 */     setGamma(gamma, gamma, gamma);
/*    */   }
/*    */   
/*    */   public float getGamma() {
/* 53 */     return this.rGamma;
/*    */   }
/*    */   
/*    */   protected void initialize() {
/* 57 */     this.rTable = makeTable(this.rGamma);
/*    */     
/* 59 */     if (this.gGamma == this.rGamma) {
/* 60 */       this.gTable = this.rTable;
/*    */     } else {
/* 62 */       this.gTable = makeTable(this.gGamma);
/*    */     } 
/* 64 */     if (this.bGamma == this.rGamma) {
/* 65 */       this.bTable = this.rTable;
/* 66 */     } else if (this.bGamma == this.gGamma) {
/* 67 */       this.bTable = this.gTable;
/*    */     } else {
/* 69 */       this.bTable = makeTable(this.bGamma);
/*    */     } 
/*    */   }
/*    */   protected int[] makeTable(float gamma) {
/* 73 */     int[] table = new int[256];
/* 74 */     for (int i = 0; i < 256; i++) {
/* 75 */       int v = (int)(255.0D * Math.pow(i / 255.0D, 1.0D / gamma) + 0.5D);
/* 76 */       if (v > 255)
/* 77 */         v = 255; 
/* 78 */       table[i] = v;
/*    */     } 
/* 80 */     return table;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 84 */     return "Colors/Gamma...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\GammaFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */