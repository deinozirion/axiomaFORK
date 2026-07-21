/*     */ package com.jhlabs.image;
/*     */ 
/*     */ import java.awt.Color;
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.Rectangle;
/*     */ import java.awt.Shape;
/*     */ import java.awt.geom.AffineTransform;
/*     */ import java.awt.geom.Point2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.util.Random;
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
/*     */ public class ShatterFilter
/*     */   extends AbstractBufferedImageOp
/*     */ {
/*  25 */   private float centreX = 0.5F, centreY = 0.5F;
/*     */   private float distance;
/*     */   private float transition;
/*     */   private float rotation;
/*     */   private float zoom;
/*  30 */   private float startAlpha = 1.0F;
/*  31 */   private float endAlpha = 1.0F;
/*  32 */   private int iterations = 5;
/*     */ 
/*     */   
/*     */   private int tile;
/*     */ 
/*     */   
/*     */   public void setTransition(float transition) {
/*  39 */     this.transition = transition;
/*     */   }
/*     */   
/*     */   public float getTransition() {
/*  43 */     return this.transition;
/*     */   }
/*     */   
/*     */   public void setDistance(float distance) {
/*  47 */     this.distance = distance;
/*     */   }
/*     */   
/*     */   public float getDistance() {
/*  51 */     return this.distance;
/*     */   }
/*     */   
/*     */   public void setRotation(float rotation) {
/*  55 */     this.rotation = rotation;
/*     */   }
/*     */   
/*     */   public float getRotation() {
/*  59 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public void setZoom(float zoom) {
/*  63 */     this.zoom = zoom;
/*     */   }
/*     */   
/*     */   public float getZoom() {
/*  67 */     return this.zoom;
/*     */   }
/*     */   
/*     */   public void setStartAlpha(float startAlpha) {
/*  71 */     this.startAlpha = startAlpha;
/*     */   }
/*     */   
/*     */   public float getStartAlpha() {
/*  75 */     return this.startAlpha;
/*     */   }
/*     */   
/*     */   public void setEndAlpha(float endAlpha) {
/*  79 */     this.endAlpha = endAlpha;
/*     */   }
/*     */   
/*     */   public float getEndAlpha() {
/*  83 */     return this.endAlpha;
/*     */   }
/*     */   
/*     */   public void setCentreX(float centreX) {
/*  87 */     this.centreX = centreX;
/*     */   }
/*     */   
/*     */   public float getCentreX() {
/*  91 */     return this.centreX;
/*     */   }
/*     */   
/*     */   public void setCentreY(float centreY) {
/*  95 */     this.centreY = centreY;
/*     */   }
/*     */   
/*     */   public float getCentreY() {
/*  99 */     return this.centreY;
/*     */   }
/*     */   
/*     */   public void setCentre(Point2D centre) {
/* 103 */     this.centreX = (float)centre.getX();
/* 104 */     this.centreY = (float)centre.getY();
/*     */   }
/*     */   
/*     */   public Point2D getCentre() {
/* 108 */     return new Point2D.Float(this.centreX, this.centreY);
/*     */   }
/*     */   
/*     */   public void setIterations(int iterations) {
/* 112 */     this.iterations = iterations;
/*     */   }
/*     */   
/*     */   public int getIterations() {
/* 116 */     return this.iterations;
/*     */   }
/*     */   
/*     */   public void setTile(int tile) {
/* 120 */     this.tile = tile;
/*     */   }
/*     */   
/*     */   public int getTile() {
/* 124 */     return this.tile;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 134 */     if (dst == null)
/* 135 */       dst = createCompatibleDestImage(src, null); 
/* 136 */     float width = src.getWidth();
/* 137 */     float height = src.getHeight();
/* 138 */     float cx = src.getWidth() * this.centreX;
/* 139 */     float cy = src.getHeight() * this.centreY;
/* 140 */     float imageRadius = (float)Math.sqrt((cx * cx + cy * cy));
/*     */ 
/*     */     
/* 143 */     int numTiles = this.iterations * this.iterations;
/* 144 */     Tile[] shapes = new Tile[numTiles];
/* 145 */     float[] rx = new float[numTiles];
/* 146 */     float[] ry = new float[numTiles];
/* 147 */     float[] rz = new float[numTiles];
/*     */     
/* 149 */     Graphics2D g = dst.createGraphics();
/*     */ 
/*     */     
/* 152 */     Random random = new Random(0L);
/* 153 */     float lastx = 0.0F, lasty = 0.0F;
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
/* 178 */     for (int y = 0; y < this.iterations; y++) {
/* 179 */       int y1 = (int)height * y / this.iterations;
/* 180 */       int y2 = (int)height * (y + 1) / this.iterations;
/* 181 */       for (int x = 0; x < this.iterations; x++) {
/* 182 */         int j = y * this.iterations + x;
/* 183 */         int x1 = (int)width * x / this.iterations;
/* 184 */         int x2 = (int)width * (x + 1) / this.iterations;
/* 185 */         rx[j] = this.tile * random.nextFloat();
/* 186 */         ry[j] = this.tile * random.nextFloat();
/* 187 */         rx[j] = 0.0F;
/* 188 */         ry[j] = 0.0F;
/* 189 */         rz[j] = this.tile * (2.0F * random.nextFloat() - 1.0F);
/* 190 */         Shape p = new Rectangle(x1, y1, x2 - x1, y2 - y1);
/* 191 */         shapes[j] = new Tile();
/* 192 */         (shapes[j]).shape = p;
/* 193 */         (shapes[j]).x = (x1 + x2) * 0.5F;
/* 194 */         (shapes[j]).y = (y1 + y2) * 0.5F;
/* 195 */         (shapes[j]).vx = width - cx - x;
/* 196 */         (shapes[j]).vy = height - cy - y;
/* 197 */         (shapes[j]).w = (x2 - x1);
/* 198 */         (shapes[j]).h = (y2 - y1);
/*     */       } 
/*     */     } 
/*     */     
/* 202 */     for (int i = 0; i < numTiles; i++) {
/* 203 */       float h = i / numTiles;
/* 204 */       double angle = (h * 2.0F) * Math.PI;
/* 205 */       float x = this.transition * width * (float)Math.cos(angle);
/* 206 */       float f1 = this.transition * height * (float)Math.sin(angle);
/*     */       
/* 208 */       Tile tile = shapes[i];
/* 209 */       Rectangle r = tile.shape.getBounds();
/* 210 */       AffineTransform t = g.getTransform();
/* 211 */       x = tile.x + this.transition * tile.vx;
/* 212 */       f1 = tile.y + this.transition * tile.vy;
/* 213 */       g.translate(x, f1);
/*     */       
/* 215 */       g.rotate((this.transition * rz[i]));
/*     */ 
/*     */       
/* 218 */       g.setColor(Color.getHSBColor(h, 1.0F, 1.0F));
/* 219 */       Shape clip = g.getClip();
/* 220 */       g.clip(tile.shape);
/* 221 */       g.drawImage(src, 0, 0, null);
/* 222 */       g.setClip(clip);
/* 223 */       g.setTransform(t);
/*     */     } 
/*     */     
/* 226 */     g.dispose();
/* 227 */     return dst;
/*     */   } static class Tile {
/*     */     float x; float y; float vx; float vy; float w; float h; float rotation; Shape shape; }
/*     */   public String toString() {
/* 231 */     return "Transition/Shatter...";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ShatterFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */