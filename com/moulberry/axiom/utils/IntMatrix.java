/*     */ package com.moulberry.axiom.utils;
/*     */ 
/*     */ import net.minecraft.class_2338;
/*     */ import net.minecraft.class_2350;
/*     */ 
/*     */ public class IntMatrix {
/*     */   public int m00;
/*     */   public int m01;
/*     */   public int m02;
/*     */   public int m10;
/*     */   
/*     */   public IntMatrix() {
/*  13 */     this.m00 = 1;
/*  14 */     this.m11 = 1;
/*  15 */     this.m22 = 1;
/*     */   }
/*     */   public int m11; public int m12; public int m20; public int m21; public int m22;
/*     */   public IntMatrix(IntMatrix other) {
/*  19 */     this.m00 = other.m00;
/*  20 */     this.m01 = other.m01;
/*  21 */     this.m02 = other.m02;
/*  22 */     this.m10 = other.m10;
/*  23 */     this.m11 = other.m11;
/*  24 */     this.m12 = other.m12;
/*  25 */     this.m20 = other.m20;
/*  26 */     this.m21 = other.m21;
/*  27 */     this.m22 = other.m22;
/*     */   }
/*     */   
/*     */   public boolean isIdentity() {
/*  31 */     if (this.m00 != 1) return false; 
/*  32 */     if (this.m01 != 0) return false; 
/*  33 */     if (this.m02 != 0) return false; 
/*  34 */     if (this.m10 != 0) return false; 
/*  35 */     if (this.m11 != 1) return false; 
/*  36 */     if (this.m12 != 0) return false; 
/*  37 */     if (this.m20 != 0) return false; 
/*  38 */     if (this.m21 != 0) return false; 
/*  39 */     if (this.m22 != 1) return false; 
/*  40 */     return true;
/*     */   }
/*     */   
/*     */   public void identity() {
/*  44 */     this.m00 = 1;
/*  45 */     this.m01 = 0;
/*  46 */     this.m02 = 0;
/*  47 */     this.m10 = 0;
/*  48 */     this.m11 = 1;
/*  49 */     this.m12 = 0;
/*  50 */     this.m20 = 0;
/*  51 */     this.m21 = 0;
/*  52 */     this.m22 = 1;
/*     */   }
/*     */   
/*     */   public IntMatrix copy() {
/*  56 */     return new IntMatrix(this);
/*     */   }
/*     */   
/*     */   public void invert() {
/*  60 */     int a = this.m00 * this.m11 - this.m01 * this.m10;
/*  61 */     int b = this.m02 * this.m10 - this.m00 * this.m12;
/*  62 */     int c = this.m01 * this.m12 - this.m02 * this.m11;
/*  63 */     int d = a * this.m22 + b * this.m21 + c * this.m20;
/*  64 */     int nm00 = (this.m11 * this.m22 - this.m21 * this.m12) / d;
/*  65 */     int nm01 = (this.m21 * this.m02 - this.m01 * this.m22) / d;
/*  66 */     int nm02 = c / d;
/*  67 */     int nm10 = (this.m20 * this.m12 - this.m10 * this.m22) / d;
/*  68 */     int nm11 = (this.m00 * this.m22 - this.m20 * this.m02) / d;
/*  69 */     int nm12 = b / d;
/*  70 */     int nm20 = (this.m10 * this.m21 - this.m20 * this.m11) / d;
/*  71 */     int nm21 = (this.m20 * this.m01 - this.m00 * this.m21) / d;
/*  72 */     int nm22 = a / d;
/*  73 */     this.m00 = nm00;
/*  74 */     this.m01 = nm01;
/*  75 */     this.m02 = nm02;
/*  76 */     this.m10 = nm10;
/*  77 */     this.m11 = nm11;
/*  78 */     this.m12 = nm12;
/*  79 */     this.m20 = nm20;
/*  80 */     this.m21 = nm21;
/*  81 */     this.m22 = nm22;
/*     */   }
/*     */   
/*     */   public class_2338 transform(class_2338 pos) {
/*  85 */     int lx = pos.method_10263();
/*  86 */     int ly = pos.method_10264();
/*  87 */     int lz = pos.method_10260();
/*     */     
/*  89 */     return new class_2338(lx * this.m00 + ly * this.m10 + lz * this.m20, lx * this.m01 + ly * this.m11 + lz * this.m21, lx * this.m02 + ly * this.m12 + lz * this.m22);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int transformX(int x, int y, int z) {
/*  97 */     return x * this.m00 + y * this.m10 + z * this.m20;
/*     */   }
/*     */   
/*     */   public int transformY(int x, int y, int z) {
/* 101 */     return x * this.m01 + y * this.m11 + z * this.m21;
/*     */   }
/*     */   
/*     */   public int transformZ(int x, int y, int z) {
/* 105 */     return x * this.m02 + y * this.m12 + z * this.m22;
/*     */   }
/*     */   
/*     */   public float transformFloatX(float x, float y, float z) {
/* 109 */     return x * this.m00 + y * this.m10 + z * this.m20;
/*     */   }
/*     */   
/*     */   public float transformFloatY(float x, float y, float z) {
/* 113 */     return x * this.m01 + y * this.m11 + z * this.m21;
/*     */   }
/*     */   
/*     */   public float transformFloatZ(float x, float y, float z) {
/* 117 */     return x * this.m02 + y * this.m12 + z * this.m22;
/*     */   }
/*     */   
/*     */   public double transformDoubleX(double x, double y, double z) {
/* 121 */     return x * this.m00 + y * this.m10 + z * this.m20;
/*     */   }
/*     */   
/*     */   public double transformDoubleY(double x, double y, double z) {
/* 125 */     return x * this.m01 + y * this.m11 + z * this.m21;
/*     */   }
/*     */   
/*     */   public double transformDoubleZ(double x, double y, double z) {
/* 129 */     return x * this.m02 + y * this.m12 + z * this.m22;
/*     */   }
/*     */   
/*     */   public void rotate(class_2350.class_2351 axis, int count) {
/* 133 */     switch (axis) { case field_11048:
/* 134 */         rotateX(count); break;
/* 135 */       case field_11052: rotateY(count); break;
/* 136 */       case field_11051: rotateZ(count);
/*     */         break; }
/*     */   
/*     */   }
/*     */   public void rotateX(int count) {
/* 141 */     count %= 4;
/* 142 */     if (count < 0) count += 4;
/*     */     
/* 144 */     if (count == 1) {
/* 145 */       int nm01 = -this.m02;
/* 146 */       int nm11 = -this.m12;
/* 147 */       int nm21 = -this.m22;
/* 148 */       this.m02 = this.m01;
/* 149 */       this.m12 = this.m11;
/* 150 */       this.m22 = this.m21;
/* 151 */       this.m01 = nm01;
/* 152 */       this.m11 = nm11;
/* 153 */       this.m21 = nm21;
/* 154 */     } else if (count == 2) {
/* 155 */       this.m02 *= -1;
/* 156 */       this.m12 *= -1;
/* 157 */       this.m22 *= -1;
/* 158 */       this.m01 *= -1;
/* 159 */       this.m11 *= -1;
/* 160 */       this.m21 *= -1;
/* 161 */     } else if (count == 3) {
/* 162 */       int nm01 = this.m02;
/* 163 */       int nm11 = this.m12;
/* 164 */       int nm21 = this.m22;
/* 165 */       this.m02 = -this.m01;
/* 166 */       this.m12 = -this.m11;
/* 167 */       this.m22 = -this.m21;
/* 168 */       this.m01 = nm01;
/* 169 */       this.m11 = nm11;
/* 170 */       this.m21 = nm21;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void rotateY(int count) {
/* 175 */     count %= 4;
/* 176 */     if (count < 0) count += 4;
/*     */     
/* 178 */     if (count == 1) {
/* 179 */       int nm00 = this.m02;
/* 180 */       int nm10 = this.m12;
/* 181 */       int nm20 = this.m22;
/* 182 */       this.m02 = -this.m00;
/* 183 */       this.m12 = -this.m10;
/* 184 */       this.m22 = -this.m20;
/* 185 */       this.m00 = nm00;
/* 186 */       this.m10 = nm10;
/* 187 */       this.m20 = nm20;
/* 188 */     } else if (count == 2) {
/* 189 */       this.m02 *= -1;
/* 190 */       this.m12 *= -1;
/* 191 */       this.m22 *= -1;
/* 192 */       this.m00 *= -1;
/* 193 */       this.m10 *= -1;
/* 194 */       this.m20 *= -1;
/* 195 */     } else if (count == 3) {
/* 196 */       int nm00 = -this.m02;
/* 197 */       int nm10 = -this.m12;
/* 198 */       int nm20 = -this.m22;
/* 199 */       this.m02 = this.m00;
/* 200 */       this.m12 = this.m10;
/* 201 */       this.m22 = this.m20;
/* 202 */       this.m00 = nm00;
/* 203 */       this.m10 = nm10;
/* 204 */       this.m20 = nm20;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void rotateZ(int count) {
/* 209 */     count %= 4;
/* 210 */     if (count < 0) count += 4;
/*     */     
/* 212 */     if (count == 1) {
/* 213 */       int nm00 = -this.m01;
/* 214 */       int nm10 = -this.m11;
/* 215 */       int nm20 = -this.m21;
/* 216 */       this.m01 = this.m00;
/* 217 */       this.m11 = this.m10;
/* 218 */       this.m21 = this.m20;
/* 219 */       this.m00 = nm00;
/* 220 */       this.m10 = nm10;
/* 221 */       this.m20 = nm20;
/* 222 */     } else if (count == 2) {
/* 223 */       this.m01 *= -1;
/* 224 */       this.m11 *= -1;
/* 225 */       this.m21 *= -1;
/* 226 */       this.m00 *= -1;
/* 227 */       this.m10 *= -1;
/* 228 */       this.m20 *= -1;
/* 229 */     } else if (count == 3) {
/* 230 */       int nm00 = this.m01;
/* 231 */       int nm10 = this.m11;
/* 232 */       int nm20 = this.m21;
/* 233 */       this.m01 = -this.m00;
/* 234 */       this.m11 = -this.m10;
/* 235 */       this.m21 = -this.m20;
/* 236 */       this.m00 = nm00;
/* 237 */       this.m10 = nm10;
/* 238 */       this.m20 = nm20;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void flip(class_2350.class_2351 axis) {
/* 243 */     switch (axis) {
/*     */       case field_11048:
/* 245 */         this.m00 *= -1;
/* 246 */         this.m10 *= -1;
/* 247 */         this.m20 *= -1;
/*     */         break;
/*     */       case field_11052:
/* 250 */         this.m01 *= -1;
/* 251 */         this.m11 *= -1;
/* 252 */         this.m21 *= -1;
/*     */         break;
/*     */       case field_11051:
/* 255 */         this.m02 *= -1;
/* 256 */         this.m12 *= -1;
/* 257 */         this.m22 *= -1;
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 264 */     return "IntMatrix{m00=" + this.m00 + ", m01=" + this.m01 + ", m02=" + this.m02 + ", m10=" + this.m10 + ", m11=" + this.m11 + ", m12=" + this.m12 + ", m20=" + this.m20 + ", m21=" + this.m21 + ", m22=" + this.m22 + "}";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\IntMatrix.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */