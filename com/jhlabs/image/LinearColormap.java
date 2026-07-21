/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.io.Serializable;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LinearColormap
/*    */   implements Colormap, Serializable
/*    */ {
/*    */   static final long serialVersionUID = 4256182891287368612L;
/*    */   private int color1;
/*    */   private int color2;
/*    */   
/*    */   public LinearColormap() {
/* 33 */     this(-16777216, -1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public LinearColormap(int color1, int color2) {
/* 42 */     this.color1 = color1;
/* 43 */     this.color2 = color2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setColor1(int color1) {
/* 51 */     this.color1 = color1;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getColor1() {
/* 59 */     return this.color1;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setColor2(int color2) {
/* 67 */     this.color2 = color2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getColor2() {
/* 75 */     return this.color2;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getColor(float v) {
/* 84 */     return ImageMath.mixColors(ImageMath.clamp(v, 0.0F, 1.0F), this.color1, this.color2);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\LinearColormap.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */