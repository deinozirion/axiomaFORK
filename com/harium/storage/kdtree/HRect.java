/*     */ package com.harium.storage.kdtree;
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
/*     */ class HRect
/*     */   implements Serializable
/*     */ {
/*     */   protected HPoint min;
/*     */   protected HPoint max;
/*     */   
/*     */   protected HRect(int ndims) {
/*  34 */     this.min = new HPoint(ndims);
/*  35 */     this.max = new HPoint(ndims);
/*     */   }
/*     */ 
/*     */   
/*     */   protected HRect(HPoint vmin, HPoint vmax) {
/*  40 */     this.min = (HPoint)vmin.clone();
/*  41 */     this.max = (HPoint)vmax.clone();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Object clone() {
/*  46 */     return new HRect(this.min, this.max);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected HPoint closest(HPoint t) {
/*  52 */     HPoint p = new HPoint(t.coord.length);
/*     */     
/*  54 */     for (int i = 0; i < t.coord.length; i++) {
/*  55 */       if (t.coord[i] <= this.min.coord[i]) {
/*  56 */         p.coord[i] = this.min.coord[i];
/*  57 */       } else if (t.coord[i] >= this.max.coord[i]) {
/*  58 */         p.coord[i] = this.max.coord[i];
/*     */       } else {
/*  60 */         p.coord[i] = t.coord[i];
/*     */       } 
/*     */     } 
/*     */     
/*  64 */     return p;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static HRect infiniteHRect(int d) {
/*  70 */     HPoint vmin = new HPoint(d);
/*  71 */     HPoint vmax = new HPoint(d);
/*     */     
/*  73 */     for (int i = 0; i < d; i++) {
/*  74 */       vmin.coord[i] = Double.NEGATIVE_INFINITY;
/*  75 */       vmax.coord[i] = Double.POSITIVE_INFINITY;
/*     */     } 
/*     */     
/*  78 */     return new HRect(vmin, vmax);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected HRect intersection(HRect r) {
/*  84 */     HPoint newmin = new HPoint(this.min.coord.length);
/*  85 */     HPoint newmax = new HPoint(this.min.coord.length);
/*     */     
/*  87 */     for (int i = 0; i < this.min.coord.length; i++) {
/*  88 */       newmin.coord[i] = Math.max(this.min.coord[i], r.min.coord[i]);
/*  89 */       newmax.coord[i] = Math.min(this.max.coord[i], r.max.coord[i]);
/*  90 */       if (newmin.coord[i] >= newmax.coord[i]) return null;
/*     */     
/*     */     } 
/*  93 */     return new HRect(newmin, newmax);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected double area() {
/*  99 */     double a = 1.0D;
/*     */     
/* 101 */     for (int i = 0; i < this.min.coord.length; i++) {
/* 102 */       a *= this.max.coord[i] - this.min.coord[i];
/*     */     }
/*     */     
/* 105 */     return a;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 109 */     return this.min + "\n" + this.max + "\n";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\harium\storage\kdtree\HRect.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */