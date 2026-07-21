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
/*    */ 
/*    */ 
/*    */ public class OpacityFilter
/*    */   extends PointFilter
/*    */   implements Serializable
/*    */ {
/*    */   static final long serialVersionUID = 5644263685527598345L;
/*    */   private int opacity;
/*    */   private int opacity24;
/*    */   
/*    */   public OpacityFilter() {
/* 36 */     this(136);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public OpacityFilter(int opacity) {
/* 43 */     setOpacity(opacity);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setOpacity(int opacity) {
/* 51 */     this.opacity = opacity;
/* 52 */     this.opacity24 = opacity << 24;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getOpacity() {
/* 60 */     return this.opacity;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 64 */     if ((rgb & 0xFF000000) != 0)
/* 65 */       return rgb & 0xFFFFFF | this.opacity24; 
/* 66 */     return rgb;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 70 */     return "Colors/Transparency...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\OpacityFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */