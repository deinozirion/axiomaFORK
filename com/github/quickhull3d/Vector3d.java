/*     */ package com.github.quickhull3d;
/*     */ 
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
/*     */ public class Vector3d
/*     */ {
/*     */   private static final double DOUBLE_PREC = 2.220446049250313E-16D;
/*     */   public double x;
/*     */   public double y;
/*     */   public double z;
/*     */   
/*     */   public Vector3d() {}
/*     */   
/*     */   public Vector3d(Vector3d v) {
/*  70 */     set(v);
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
/*     */   public Vector3d(double x, double y, double z) {
/*  84 */     set(x, y, z);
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
/*     */   public double get(int i) {
/*  97 */     switch (i) {
/*     */       case 0:
/*  99 */         return this.x;
/*     */       
/*     */       case 1:
/* 102 */         return this.y;
/*     */       
/*     */       case 2:
/* 105 */         return this.z;
/*     */     } 
/*     */     
/* 108 */     throw new ArrayIndexOutOfBoundsException(i);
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
/*     */   public void set(int i, double value) {
/* 125 */     switch (i) {
/*     */       case 0:
/* 127 */         this.x = value;
/*     */         return;
/*     */       
/*     */       case 1:
/* 131 */         this.y = value;
/*     */         return;
/*     */       
/*     */       case 2:
/* 135 */         this.z = value;
/*     */         return;
/*     */     } 
/*     */     
/* 139 */     throw new ArrayIndexOutOfBoundsException(i);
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
/*     */   public void set(Vector3d v1) {
/* 151 */     this.x = v1.x;
/* 152 */     this.y = v1.y;
/* 153 */     this.z = v1.z;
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
/*     */   public void add(Vector3d v1, Vector3d v2) {
/* 165 */     v1.x += v2.x;
/* 166 */     v1.y += v2.y;
/* 167 */     v1.z += v2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(Vector3d v1) {
/* 177 */     this.x += v1.x;
/* 178 */     this.y += v1.y;
/* 179 */     this.z += v1.z;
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
/*     */   public void sub(Vector3d v1, Vector3d v2) {
/* 191 */     v1.x -= v2.x;
/* 192 */     v1.y -= v2.y;
/* 193 */     v1.z -= v2.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sub(Vector3d v1) {
/* 203 */     this.x -= v1.x;
/* 204 */     this.y -= v1.y;
/* 205 */     this.z -= v1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void scale(double s) {
/* 215 */     this.x = s * this.x;
/* 216 */     this.y = s * this.y;
/* 217 */     this.z = s * this.z;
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
/*     */   public void scale(double s, Vector3d v1) {
/* 230 */     this.x = s * v1.x;
/* 231 */     this.y = s * v1.y;
/* 232 */     this.z = s * v1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double norm() {
/* 242 */     return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double normSquared() {
/* 252 */     return this.x * this.x + this.y * this.y + this.z * this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double distance(Vector3d v) {
/* 261 */     double dx = this.x - v.x;
/* 262 */     double dy = this.y - v.y;
/* 263 */     double dz = this.z - v.z;
/*     */     
/* 265 */     return Math.sqrt(dx * dx + dy * dy + dz * dz);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double distanceSquared(Vector3d v) {
/* 275 */     double dx = this.x - v.x;
/* 276 */     double dy = this.y - v.y;
/* 277 */     double dz = this.z - v.z;
/*     */     
/* 279 */     return dx * dx + dy * dy + dz * dz;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double dot(Vector3d v1) {
/* 290 */     return this.x * v1.x + this.y * v1.y + this.z * v1.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void normalize() {
/* 297 */     double lenSqr = this.x * this.x + this.y * this.y + this.z * this.z;
/* 298 */     double err = lenSqr - 1.0D;
/* 299 */     if (err > 4.440892098500626E-16D || err < -4.440892098500626E-16D) {
/* 300 */       double len = Math.sqrt(lenSqr);
/* 301 */       this.x /= len;
/* 302 */       this.y /= len;
/* 303 */       this.z /= len;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setZero() {
/* 311 */     this.x = 0.0D;
/* 312 */     this.y = 0.0D;
/* 313 */     this.z = 0.0D;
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
/*     */   public void set(double x, double y, double z) {
/* 327 */     this.x = x;
/* 328 */     this.y = y;
/* 329 */     this.z = z;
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
/*     */   public void cross(Vector3d v1, Vector3d v2) {
/* 342 */     double tmpx = v1.y * v2.z - v1.z * v2.y;
/* 343 */     double tmpy = v1.z * v2.x - v1.x * v2.z;
/* 344 */     double tmpz = v1.x * v2.y - v1.y * v2.x;
/*     */     
/* 346 */     this.x = tmpx;
/* 347 */     this.y = tmpy;
/* 348 */     this.z = tmpz;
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
/*     */   protected void setRandom(double lower, double upper, Random generator) {
/* 363 */     double range = upper - lower;
/*     */     
/* 365 */     this.x = generator.nextDouble() * range + lower;
/* 366 */     this.y = generator.nextDouble() * range + lower;
/* 367 */     this.z = generator.nextDouble() * range + lower;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 377 */     return this.x + " " + this.y + " " + this.z;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\quickhull3d\Vector3d.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */