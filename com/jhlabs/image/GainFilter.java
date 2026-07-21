/*    */ package com.jhlabs.image;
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
/*    */ public class GainFilter
/*    */   extends TransferFilter
/*    */ {
/* 24 */   private float gain = 0.5F;
/* 25 */   private float bias = 0.5F;
/*    */   
/*    */   protected float transferFunction(float f) {
/* 28 */     f = ImageMath.gain(f, this.gain);
/* 29 */     f = ImageMath.bias(f, this.bias);
/* 30 */     return f;
/*    */   }
/*    */   
/*    */   public void setGain(float gain) {
/* 34 */     this.gain = gain;
/* 35 */     this.initialized = false;
/*    */   }
/*    */   
/*    */   public float getGain() {
/* 39 */     return this.gain;
/*    */   }
/*    */   
/*    */   public void setBias(float bias) {
/* 43 */     this.bias = bias;
/* 44 */     this.initialized = false;
/*    */   }
/*    */   
/*    */   public float getBias() {
/* 48 */     return this.bias;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 52 */     return "Colors/Gain...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\GainFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */