/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.io.Serializable;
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
/*     */ public class ArrayColormap
/*     */   implements Colormap, Cloneable, Serializable
/*     */ {
/*     */   static final long serialVersionUID = -7990431442314209043L;
/*     */   protected int[] map;
/*     */   
/*     */   public ArrayColormap() {
/*  35 */     this.map = new int[256];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ArrayColormap(int[] map) {
/*  43 */     this.map = map;
/*     */   }
/*     */   
/*     */   public Object clone() {
/*     */     try {
/*  48 */       ArrayColormap g = (ArrayColormap)super.clone();
/*  49 */       g.map = (int[])this.map.clone();
/*  50 */       return g;
/*     */     }
/*  52 */     catch (CloneNotSupportedException e) {
/*     */       
/*  54 */       return null;
/*     */     } 
/*     */   }
/*     */   public void setMap(int[] map) {
/*  58 */     this.map = map;
/*     */   }
/*     */   
/*     */   public int[] getMap() {
/*  62 */     return this.map;
/*     */   }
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
/*     */   public int getColor(float v) {
/*  81 */     int n = (int)(v * 255.0F);
/*  82 */     if (n < 0) {
/*  83 */       n = 0;
/*  84 */     } else if (n > 255) {
/*  85 */       n = 255;
/*  86 */     }  return this.map[n];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColorInterpolated(int index, int firstIndex, int lastIndex, int color) {
/*  95 */     int firstColor = this.map[firstIndex];
/*  96 */     int lastColor = this.map[lastIndex]; int i;
/*  97 */     for (i = firstIndex; i <= index; i++)
/*  98 */       this.map[i] = ImageMath.mixColors((i - firstIndex) / (index - firstIndex), firstColor, color); 
/*  99 */     for (i = index; i < lastIndex; i++)
/* 100 */       this.map[i] = ImageMath.mixColors((i - index) / (lastIndex - index), color, lastColor); 
/*     */   }
/*     */   
/*     */   public void setColorRange(int firstIndex, int lastIndex, int color1, int color2) {
/* 104 */     for (int i = firstIndex; i <= lastIndex; i++)
/* 105 */       this.map[i] = ImageMath.mixColors((i - firstIndex) / (lastIndex - firstIndex), color1, color2); 
/*     */   }
/*     */   
/*     */   public void setColorRange(int firstIndex, int lastIndex, int color) {
/* 109 */     for (int i = firstIndex; i <= lastIndex; i++)
/* 110 */       this.map[i] = color; 
/*     */   }
/*     */   
/*     */   public void setColor(int index, int color) {
/* 114 */     this.map[index] = color;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ArrayColormap.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */