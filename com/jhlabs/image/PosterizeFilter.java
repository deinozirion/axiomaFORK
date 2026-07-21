/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.io.Serializable;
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
/*    */ public class PosterizeFilter
/*    */   extends PointFilter
/*    */   implements Serializable
/*    */ {
/*    */   private int numLevels;
/*    */   private int[] levels;
/*    */   private boolean initialized = false;
/*    */   
/*    */   public PosterizeFilter() {
/* 29 */     setNumLevels(6);
/*    */   }
/*    */   
/*    */   public void setNumLevels(int numLevels) {
/* 33 */     this.numLevels = numLevels;
/* 34 */     this.initialized = false;
/*    */   }
/*    */   
/*    */   public int getNumLevels() {
/* 38 */     return this.numLevels;
/*    */   }
/*    */   
/*    */   protected void initialize() {
/* 42 */     this.levels = new int[256];
/* 43 */     if (this.numLevels != 1)
/* 44 */       for (int i = 0; i < 256; i++)
/* 45 */         this.levels[i] = 255 * this.numLevels * i / 256 / (this.numLevels - 1);  
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 49 */     if (!this.initialized) {
/* 50 */       this.initialized = true;
/* 51 */       initialize();
/*    */     } 
/* 53 */     int a = rgb & 0xFF000000;
/* 54 */     int r = rgb >> 16 & 0xFF;
/* 55 */     int g = rgb >> 8 & 0xFF;
/* 56 */     int b = rgb & 0xFF;
/* 57 */     r = this.levels[r];
/* 58 */     g = this.levels[g];
/* 59 */     b = this.levels[b];
/* 60 */     return a | r << 16 | g << 8 | b;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 64 */     return "Colors/Posterize...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\PosterizeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */