/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.Point;
/*    */ import java.awt.Rectangle;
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
/*    */ public class RotateFilter
/*    */   extends TransformFilter
/*    */ {
/*    */   static final long serialVersionUID = 1166374736665848180L;
/*    */   private float angle;
/*    */   private float cos;
/*    */   private float sin;
/*    */   private boolean resize = true;
/*    */   
/*    */   public RotateFilter() {
/* 31 */     this(3.1415927F);
/*    */   }
/*    */   
/*    */   public RotateFilter(float angle) {
/* 35 */     this(angle, true);
/*    */   }
/*    */   
/*    */   public RotateFilter(float angle, boolean resize) {
/* 39 */     setAngle(angle);
/* 40 */     this.resize = resize;
/*    */   }
/*    */   
/*    */   public void setAngle(float angle) {
/* 44 */     this.angle = angle;
/* 45 */     this.cos = (float)Math.cos(this.angle);
/* 46 */     this.sin = (float)Math.sin(this.angle);
/*    */   }
/*    */   
/*    */   public float getAngle() {
/* 50 */     return this.angle;
/*    */   }
/*    */   
/*    */   protected void transformSpace(Rectangle rect) {
/* 54 */     if (this.resize) {
/* 55 */       Point out = new Point(0, 0);
/* 56 */       int minx = Integer.MAX_VALUE;
/* 57 */       int miny = Integer.MAX_VALUE;
/* 58 */       int maxx = Integer.MIN_VALUE;
/* 59 */       int maxy = Integer.MIN_VALUE;
/* 60 */       int w = rect.width;
/* 61 */       int h = rect.height;
/* 62 */       int x = rect.x;
/* 63 */       int y = rect.y;
/*    */       
/* 65 */       for (int i = 0; i < 4; i++) {
/* 66 */         switch (i) { case 0:
/* 67 */             transform(x, y, out); break;
/* 68 */           case 1: transform(x + w, y, out); break;
/* 69 */           case 2: transform(x, y + h, out); break;
/* 70 */           case 3: transform(x + w, y + h, out); break; }
/*    */         
/* 72 */         minx = Math.min(minx, out.x);
/* 73 */         miny = Math.min(miny, out.y);
/* 74 */         maxx = Math.max(maxx, out.x);
/* 75 */         maxy = Math.max(maxy, out.y);
/*    */       } 
/*    */       
/* 78 */       rect.x = minx;
/* 79 */       rect.y = miny;
/* 80 */       rect.width = maxx - rect.x;
/* 81 */       rect.height = maxy - rect.y;
/*    */     } 
/*    */   }
/*    */   
/*    */   protected void transform(int x, int y, Point out) {
/* 86 */     out.x = (int)(x * this.cos + y * this.sin);
/* 87 */     out.y = (int)(y * this.cos - x * this.sin);
/*    */   }
/*    */   
/*    */   protected void transformInverse(int x, int y, float[] out) {
/* 91 */     out[0] = x * this.cos - y * this.sin;
/* 92 */     out[1] = y * this.cos + x * this.sin;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 96 */     return "Rotate " + (int)((this.angle * 180.0F) / Math.PI);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\RotateFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */