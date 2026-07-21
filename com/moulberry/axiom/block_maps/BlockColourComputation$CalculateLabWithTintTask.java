/*     */ package com.moulberry.axiom.block_maps;
/*     */ 
/*     */ import com.moulberry.axiom.utils.OkLabColourUtils;
/*     */ import java.util.concurrent.Callable;
/*     */ import net.minecraft.class_1011;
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
/*     */ final class CalculateLabWithTintTask
/*     */   implements Callable<double[]>
/*     */ {
/*     */   private final class_1011 image;
/*     */   private final int tint;
/*     */   
/*     */   private CalculateLabWithTintTask(class_1011 image, int tint) {
/* 253 */     this.image = image;
/* 254 */     this.tint = tint;
/*     */   }
/*     */ 
/*     */   
/*     */   public double[] call() {
/* 259 */     double[] lab = new double[4];
/*     */     
/* 261 */     float redMult = (this.tint >> 16 & 0xFF) / 255.0F;
/* 262 */     float greenMult = (this.tint >> 8 & 0xFF) / 255.0F;
/* 263 */     float blueMult = (this.tint & 0xFF) / 255.0F;
/*     */     
/* 265 */     double totalL = 0.0D;
/* 266 */     double totalA = 0.0D;
/* 267 */     double totalB = 0.0D;
/* 268 */     double totalAlpha = 0.0D;
/*     */     
/* 270 */     int width = this.image.method_4307();
/* 271 */     int height = this.image.method_4323();
/*     */     
/* 273 */     int lastArgb = 0;
/*     */     
/* 275 */     for (int u = 0; u < width; u++) {
/* 276 */       for (int v = 0; v < height; v++) {
/* 277 */         int argb = this.image.method_61940(u, v);
/*     */         
/* 279 */         int alpha = argb >> 24 & 0xFF;
/* 280 */         if (alpha != 0) {
/*     */           
/* 282 */           if (argb != lastArgb) {
/* 283 */             lastArgb = argb;
/*     */             
/* 285 */             int red = (int)((argb >> 16 & 0xFF) * redMult);
/* 286 */             int green = (int)((argb >> 8 & 0xFF) * greenMult);
/* 287 */             int blue = (int)((argb & 0xFF) * blueMult);
/*     */             
/* 289 */             OkLabColourUtils.rgb2lab(red, green, blue, lab);
/*     */           } 
/*     */           
/* 292 */           float scale = alpha / 255.0F;
/* 293 */           totalL += lab[0] * scale;
/* 294 */           totalA += lab[1] * scale;
/* 295 */           totalB += lab[2] * scale;
/* 296 */           totalAlpha += scale;
/*     */         } 
/*     */       } 
/*     */     } 
/* 300 */     lab[0] = totalL;
/* 301 */     lab[1] = totalA;
/* 302 */     lab[2] = totalB;
/* 303 */     lab[3] = totalAlpha;
/* 304 */     return lab;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\BlockColourComputation$CalculateLabWithTintTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */