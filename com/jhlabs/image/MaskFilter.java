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
/*    */ public class MaskFilter
/*    */   extends PointFilter
/*    */   implements Serializable
/*    */ {
/*    */   private int mask;
/*    */   
/*    */   public MaskFilter() {
/* 31 */     this(-16711681);
/*    */   }
/*    */   
/*    */   public MaskFilter(int mask) {
/* 35 */     this.canFilterIndexColorModel = true;
/* 36 */     setMask(mask);
/*    */   }
/*    */   
/*    */   public void setMask(int mask) {
/* 40 */     this.mask = mask;
/*    */   }
/*    */   
/*    */   public int getMask() {
/* 44 */     return this.mask;
/*    */   }
/*    */   
/*    */   public int filterRGB(int x, int y, int rgb) {
/* 48 */     return rgb & this.mask;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 52 */     return "Mask";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\MaskFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */