/*    */ package com.jhlabs.image;
/*    */ 
/*    */ import java.awt.image.BufferedImage;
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
/*    */ public class ChromeFilter
/*    */   extends LightFilter
/*    */ {
/* 25 */   private float amount = 0.5F;
/* 26 */   private float exposure = 1.0F;
/*    */   
/*    */   public void setAmount(float amount) {
/* 29 */     this.amount = amount;
/*    */   }
/*    */   
/*    */   public float getAmount() {
/* 33 */     return this.amount;
/*    */   }
/*    */   
/*    */   public void setExposure(float exposure) {
/* 37 */     this.exposure = exposure;
/*    */   }
/*    */   
/*    */   public float getExposure() {
/* 41 */     return this.exposure;
/*    */   }
/*    */   
/*    */   public BufferedImage filter(BufferedImage src, BufferedImage dst) {
/* 45 */     setColorSource(1);
/* 46 */     dst = super.filter(src, dst);
/* 47 */     TransferFilter tf = new TransferFilter(this) {
/*    */         protected float transferFunction(float v) {
/* 49 */           v += this.this$0.amount * (float)Math.sin((v * 2.0F) * Math.PI);
/* 50 */           return 1.0F - (float)Math.exp((-v * this.this$0.exposure));
/*    */         } private final ChromeFilter this$0;
/*    */       };
/* 53 */     return tf.filter(dst, dst);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 57 */     return "Effects/Chrome...";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\image\ChromeFilter.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */