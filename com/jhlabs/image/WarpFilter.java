/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.image.BufferedImage;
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
/*     */ public class WarpFilter
/*     */   extends WholeImageFilter
/*     */ {
/*     */   static final long serialVersionUID = 1299148944426051330L;
/*     */   private WarpGrid sourceGrid;
/*     */   private WarpGrid destGrid;
/*  36 */   private int frames = 1;
/*     */ 
/*     */ 
/*     */   
/*     */   private BufferedImage morphImage;
/*     */ 
/*     */ 
/*     */   
/*     */   private float time;
/*     */ 
/*     */ 
/*     */   
/*     */   public WarpFilter() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public WarpFilter(WarpGrid sourceGrid, WarpGrid destGrid) {
/*  53 */     this.sourceGrid = sourceGrid;
/*  54 */     this.destGrid = destGrid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSourceGrid(WarpGrid sourceGrid) {
/*  62 */     this.sourceGrid = sourceGrid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WarpGrid getSourceGrid() {
/*  70 */     return this.sourceGrid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDestGrid(WarpGrid destGrid) {
/*  78 */     this.destGrid = destGrid;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WarpGrid getDestGrid() {
/*  86 */     return this.destGrid;
/*     */   }
/*     */   
/*     */   public void setFrames(int frames) {
/*  90 */     this.frames = frames;
/*     */   }
/*     */   
/*     */   public int getFrames() {
/*  94 */     return this.frames;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMorphImage(BufferedImage morphImage) {
/* 101 */     this.morphImage = morphImage;
/*     */   }
/*     */   
/*     */   public BufferedImage getMorphImage() {
/* 105 */     return this.morphImage;
/*     */   }
/*     */   
/*     */   public void setTime(float time) {
/* 109 */     this.time = time;
/*     */   }
/*     */   
/*     */   public float getTime() {
/* 113 */     return this.time;
/*     */   }
/*     */   
/*     */   protected void transformSpace(Rectangle r) {
/* 117 */     r.width *= this.frames;
/*     */   }
/*     */   
/*     */   protected int[] filterPixels(int width, int height, int[] inPixels, Rectangle transformedSpace) {
/* 121 */     int[] outPixels = new int[width * height];
/*     */     
/* 123 */     if (this.morphImage != null) {
/* 124 */       int[] morphPixels = getRGB(this.morphImage, 0, 0, width, height, null);
/* 125 */       morph(inPixels, morphPixels, outPixels, this.sourceGrid, this.destGrid, width, height, this.time);
/* 126 */     } else if (this.frames <= 1) {
/* 127 */       this.sourceGrid.warp(inPixels, width, height, this.sourceGrid, this.destGrid, outPixels);
/*     */     } else {
/* 129 */       WarpGrid newGrid = new WarpGrid(this.sourceGrid.rows, this.sourceGrid.cols, width, height);
/* 130 */       for (int i = 0; i < this.frames; i++) {
/* 131 */         float t = i / (this.frames - 1);
/* 132 */         this.sourceGrid.lerp(t, this.destGrid, newGrid);
/* 133 */         this.sourceGrid.warp(inPixels, width, height, this.sourceGrid, newGrid, outPixels);
/*     */       } 
/*     */     } 
/* 136 */     return outPixels;
/*     */   }
/*     */   
/*     */   public void morph(int[] srcPixels, int[] destPixels, int[] outPixels, WarpGrid srcGrid, WarpGrid destGrid, int width, int height, float t) {
/* 140 */     WarpGrid newGrid = new WarpGrid(srcGrid.rows, srcGrid.cols, width, height);
/* 141 */     srcGrid.lerp(t, destGrid, newGrid);
/* 142 */     srcGrid.warp(srcPixels, width, height, srcGrid, newGrid, outPixels);
/* 143 */     int[] destPixels2 = new int[width * height];
/* 144 */     destGrid.warp(destPixels, width, height, destGrid, newGrid, destPixels2);
/* 145 */     crossDissolve(outPixels, destPixels2, width, height, t);
/*     */   }
/*     */   
/*     */   public void crossDissolve(int[] pixels1, int[] pixels2, int width, int height, float t) {
/* 149 */     int index = 0;
/* 150 */     for (int y = 0; y < height; y++) {
/* 151 */       for (int x = 0; x < width; x++) {
/* 152 */         pixels1[index] = ImageMath.mixColors(t, pixels1[index], pixels2[index]);
/* 153 */         index++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 159 */     return "Distort/Mesh Warp...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\WarpFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */