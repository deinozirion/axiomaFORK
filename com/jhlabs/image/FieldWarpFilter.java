/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Point;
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
/*     */ public class FieldWarpFilter
/*     */   extends TransformFilter
/*     */ {
/*     */   public static class Line
/*     */   {
/*     */     public int x1;
/*     */     public int y1;
/*     */     public int x2;
/*     */     public int y2;
/*     */     public int dx;
/*     */     public int dy;
/*     */     public float length;
/*     */     public float lengthSquared;
/*     */     
/*     */     public Line(int x1, int y1, int x2, int y2) {
/*  33 */       this.x1 = x1;
/*  34 */       this.y1 = y1;
/*  35 */       this.x2 = x2;
/*  36 */       this.y2 = y2;
/*     */     }
/*     */     
/*     */     public void setup() {
/*  40 */       this.dx = this.x2 - this.x1;
/*  41 */       this.dy = this.y2 - this.y1;
/*  42 */       this.lengthSquared = (this.dx * this.dx + this.dy * this.dy);
/*  43 */       this.length = (float)Math.sqrt(this.lengthSquared);
/*     */     }
/*     */   }
/*     */   
/*  47 */   private float amount = 1.0F;
/*  48 */   private float power = 1.0F;
/*  49 */   private float strength = 2.0F;
/*     */   
/*     */   private Line[] inLines;
/*     */   
/*     */   private Line[] outLines;
/*     */   private Line[] intermediateLines;
/*     */   private float width;
/*     */   private float height;
/*     */   
/*     */   public void setAmount(float amount) {
/*  59 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public float getAmount() {
/*  63 */     return this.amount;
/*     */   }
/*     */   
/*     */   public void setPower(float power) {
/*  67 */     this.power = power;
/*     */   }
/*     */   
/*     */   public float getPower() {
/*  71 */     return this.power;
/*     */   }
/*     */   
/*     */   public void setStrength(float strength) {
/*  75 */     this.strength = strength;
/*     */   }
/*     */   
/*     */   public float getStrength() {
/*  79 */     return this.strength;
/*     */   }
/*     */   
/*     */   public void setInLines(Line[] inLines) {
/*  83 */     this.inLines = inLines;
/*     */   }
/*     */   
/*     */   public Line[] getInLines() {
/*  87 */     return this.inLines;
/*     */   }
/*     */   
/*     */   public void setOutLines(Line[] outLines) {
/*  91 */     this.outLines = outLines;
/*     */   }
/*     */   
/*     */   public Line[] getOutLines() {
/*  95 */     return this.outLines;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void transform(int x, int y, Point out) {}
/*     */   
/*     */   protected void transformInverse(int x, int y, float[] out) {
/* 102 */     float u = 0.0F, v = 0.0F;
/* 103 */     float fraction = 0.0F;
/*     */ 
/*     */ 
/*     */     
/* 107 */     float a = 0.001F;
/* 108 */     float b = 1.5F * this.strength + 0.5F;
/* 109 */     float p = this.power;
/*     */     
/* 111 */     float totalWeight = 0.0F;
/* 112 */     float sumX = 0.0F;
/* 113 */     float sumY = 0.0F;
/*     */     
/* 115 */     for (int line = 0; line < this.inLines.length; line++) {
/* 116 */       float distance; Line l1 = this.inLines[line];
/* 117 */       Line l = this.intermediateLines[line];
/* 118 */       float dx = (x - l.x1);
/* 119 */       float dy = (y - l.y1);
/*     */       
/* 121 */       fraction = (dx * l.dx + dy * l.dy) / l.lengthSquared;
/* 122 */       float fdist = (dy * l.dx - dx * l.dy) / l.length;
/* 123 */       if (fraction <= 0.0F) {
/* 124 */         distance = (float)Math.sqrt((dx * dx + dy * dy));
/* 125 */       } else if (fraction >= 1.0F) {
/* 126 */         dx = (x - l.x2);
/* 127 */         dy = (y - l.y2);
/* 128 */         distance = (float)Math.sqrt((dx * dx + dy * dy));
/* 129 */       } else if (fdist >= 0.0F) {
/* 130 */         distance = fdist;
/*     */       } else {
/* 132 */         distance = -fdist;
/* 133 */       }  u = l1.x1 + fraction * l1.dx - fdist * l1.dy / l1.length;
/* 134 */       v = l1.y1 + fraction * l1.dy + fdist * l1.dx / l1.length;
/*     */       
/* 136 */       float weight = (float)Math.pow(Math.pow(l.length, p) / (a + distance), b);
/*     */       
/* 138 */       sumX += (u - x) * weight;
/* 139 */       sumY += (v - y) * weight;
/*     */       
/* 141 */       totalWeight += weight;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 146 */     out[0] = x + sumX / totalWeight + 0.5F;
/* 147 */     out[1] = y + sumY / totalWeight + 0.5F;
/*     */   }
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 151 */     this.width = this.width;
/* 152 */     this.height = this.height;
/* 153 */     if (this.inLines != null && this.outLines != null) {
/* 154 */       this.intermediateLines = new Line[this.inLines.length];
/* 155 */       for (int line = 0; line < this.inLines.length; line++) {
/* 156 */         Line l = this.intermediateLines[line] = new Line(ImageMath.lerp(this.amount, (this.inLines[line]).x1, (this.outLines[line]).x1), ImageMath.lerp(this.amount, (this.inLines[line]).y1, (this.outLines[line]).y1), ImageMath.lerp(this.amount, (this.inLines[line]).x2, (this.outLines[line]).x2), ImageMath.lerp(this.amount, (this.inLines[line]).y2, (this.outLines[line]).y2));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 162 */         l.setup();
/* 163 */         this.inLines[line].setup();
/*     */       } 
/* 165 */       dst = super.filter(src, dst);
/* 166 */       this.intermediateLines = null;
/* 167 */       return dst;
/*     */     } 
/* 169 */     return src;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 173 */     return "Distort/Field Warp...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\FieldWarpFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */