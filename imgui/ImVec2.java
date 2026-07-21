/*    */ package imgui;
/*    */ 
/*    */ import java.util.Objects;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ImVec2
/*    */   implements Cloneable
/*    */ {
/*    */   public float x;
/*    */   public float y;
/*    */   
/*    */   public ImVec2() {}
/*    */   
/*    */   public ImVec2(float x, float y) {
/* 16 */     set(x, y);
/*    */   }
/*    */   
/*    */   public ImVec2(ImVec2 value) {
/* 20 */     this(value.x, value.y);
/*    */   }
/*    */   
/*    */   public ImVec2 set(float x, float y) {
/* 24 */     this.x = x;
/* 25 */     this.y = y;
/* 26 */     return this;
/*    */   }
/*    */   
/*    */   public ImVec2 set(ImVec2 value) {
/* 30 */     return set(value.x, value.y);
/*    */   }
/*    */   
/*    */   public ImVec2 plus(float x, float y) {
/* 34 */     this.x += x;
/* 35 */     this.y += y;
/* 36 */     return this;
/*    */   }
/*    */   
/*    */   public ImVec2 plus(ImVec2 value) {
/* 40 */     return plus(value.x, value.y);
/*    */   }
/*    */   
/*    */   public ImVec2 minus(float x, float y) {
/* 44 */     this.x -= x;
/* 45 */     this.y -= y;
/* 46 */     return this;
/*    */   }
/*    */   
/*    */   public ImVec2 minus(ImVec2 value) {
/* 50 */     return minus(value.x, value.y);
/*    */   }
/*    */   
/*    */   public ImVec2 times(float x, float y) {
/* 54 */     this.x *= x;
/* 55 */     this.y *= y;
/* 56 */     return this;
/*    */   }
/*    */   
/*    */   public ImVec2 times(ImVec2 value) {
/* 60 */     return times(value.x, value.y);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 65 */     return "ImVec2{x=" + this.x + ", y=" + this.y + '}';
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 73 */     if (this == o) {
/* 74 */       return true;
/*    */     }
/* 76 */     if (o == null || getClass() != o.getClass()) {
/* 77 */       return false;
/*    */     }
/* 79 */     ImVec2 imVec2 = (ImVec2)o;
/* 80 */     return (Float.compare(imVec2.x, this.x) == 0 && Float.compare(imVec2.y, this.y) == 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 85 */     return Objects.hash(new Object[] { Float.valueOf(this.x), Float.valueOf(this.y) });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ImVec2 clone() {
/* 91 */     return new ImVec2(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\ImVec2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */