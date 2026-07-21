/*     */ package imgui;
/*     */ 
/*     */ import java.util.Objects;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ImVec4
/*     */   implements Cloneable
/*     */ {
/*     */   public float x;
/*     */   public float y;
/*     */   public float z;
/*     */   public float w;
/*     */   
/*     */   public ImVec4() {}
/*     */   
/*     */   public ImVec4(float x, float y, float z, float w) {
/*  18 */     set(x, y, z, w);
/*     */   }
/*     */   
/*     */   public ImVec4(ImVec4 value) {
/*  22 */     this(value.x, value.y, value.z, value.w);
/*     */   }
/*     */   
/*     */   public ImVec4 set(float x, float y, float z, float w) {
/*  26 */     this.x = x;
/*  27 */     this.y = y;
/*  28 */     this.z = z;
/*  29 */     this.w = w;
/*  30 */     return this;
/*     */   }
/*     */   
/*     */   public ImVec4 set(ImVec4 value) {
/*  34 */     return set(value.x, value.y, value.z, value.w);
/*     */   }
/*     */   
/*     */   public ImVec4 plus(float x, float y, float z, float w) {
/*  38 */     this.x += x;
/*  39 */     this.y += y;
/*  40 */     this.z += z;
/*  41 */     this.w += w;
/*  42 */     return this;
/*     */   }
/*     */   
/*     */   public ImVec4 plus(ImVec4 value) {
/*  46 */     return plus(value.x, value.y, value.z, value.w);
/*     */   }
/*     */   
/*     */   public ImVec4 minus(float x, float y, float z, float w) {
/*  50 */     this.x -= x;
/*  51 */     this.y -= y;
/*  52 */     this.z -= z;
/*  53 */     this.w -= w;
/*  54 */     return this;
/*     */   }
/*     */   
/*     */   public ImVec4 minus(ImVec4 value) {
/*  58 */     return minus(value.x, value.y, value.z, value.w);
/*     */   }
/*     */   
/*     */   public ImVec4 times(float x, float y, float z, float w) {
/*  62 */     this.x *= x;
/*  63 */     this.y *= y;
/*  64 */     this.z *= z;
/*  65 */     this.w *= w;
/*  66 */     return this;
/*     */   }
/*     */   
/*     */   public ImVec4 times(ImVec4 value) {
/*  70 */     return times(value.x, value.y, value.z, value.w);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  75 */     return "ImVec4{x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", w=" + this.w + '}';
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  85 */     if (this == o) {
/*  86 */       return true;
/*     */     }
/*  88 */     if (o == null || getClass() != o.getClass()) {
/*  89 */       return false;
/*     */     }
/*  91 */     ImVec4 imVec4 = (ImVec4)o;
/*  92 */     return (Float.compare(imVec4.x, this.x) == 0 && Float.compare(imVec4.y, this.y) == 0 && Float.compare(imVec4.z, this.z) == 0 && Float.compare(imVec4.w, this.w) == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  97 */     return Objects.hash(new Object[] { Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.z), Float.valueOf(this.w) });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ImVec4 clone() {
/* 103 */     return new ImVec4(this);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImVec4.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */