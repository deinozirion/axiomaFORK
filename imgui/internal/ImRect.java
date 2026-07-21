/*    */ package imgui.internal;
/*    */ 
/*    */ import imgui.ImVec2;
/*    */ import java.util.Objects;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ImRect
/*    */   implements Cloneable
/*    */ {
/* 15 */   public final ImVec2 min = new ImVec2();
/*    */ 
/*    */ 
/*    */   
/* 19 */   public final ImVec2 max = new ImVec2();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ImRect(ImVec2 min, ImVec2 max) {
/* 25 */     this.min.x = min.x;
/* 26 */     this.min.y = min.y;
/* 27 */     this.max.x = max.x;
/* 28 */     this.max.y = max.y;
/*    */   }
/*    */   
/*    */   public ImRect(float x1, float y1, float x2, float y2) {
/* 32 */     this.min.x = x1;
/* 33 */     this.min.y = y1;
/* 34 */     this.max.x = x2;
/* 35 */     this.max.y = y2;
/*    */   }
/*    */   
/*    */   public ImRect(ImRect imRect) {
/* 39 */     this(imRect.min, imRect.max);
/*    */   }
/*    */   
/*    */   public void set(ImRect value) {
/* 43 */     this.min.x = value.min.x;
/* 44 */     this.min.y = value.min.y;
/* 45 */     this.max.x = value.max.x;
/* 46 */     this.max.y = value.max.y;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 51 */     return "ImRect{min=" + this.min + ", max=" + this.max + '}';
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 59 */     if (this == o) {
/* 60 */       return true;
/*    */     }
/*    */     
/* 63 */     if (o == null || getClass() != o.getClass()) {
/* 64 */       return false;
/*    */     }
/*    */     
/* 67 */     ImRect imRect = (ImRect)o;
/* 68 */     return (Objects.equals(this.min, imRect.min) && Objects.equals(this.max, imRect.max));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 73 */     return Objects.hash(new Object[] { this.min, this.max });
/*    */   }
/*    */ 
/*    */   
/*    */   public ImRect clone() {
/* 78 */     return new ImRect(this);
/*    */   }
/*    */   
/*    */   public ImRect() {}
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\imgui\internal\ImRect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */