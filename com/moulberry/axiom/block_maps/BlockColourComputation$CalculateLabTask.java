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
/*     */ final class CalculateLabTask
/*     */   implements Callable<double[]>
/*     */ {
/*     */   private final class_1011 image;
/*     */   
/*     */   private CalculateLabTask(class_1011 image) {
/* 198 */     this.image = image;
/*     */   }
/*     */ 
/*     */   
/*     */   public double[] call() {
/* 203 */     double[] lab = new double[4];
/*     */     
/* 205 */     double totalL = 0.0D;
/* 206 */     double totalA = 0.0D;
/* 207 */     double totalB = 0.0D;
/* 208 */     double totalAlpha = 0.0D;
/*     */     
/* 210 */     int width = this.image.method_4307();
/* 211 */     int height = this.image.method_4323();
/*     */     
/* 213 */     int lastArgb = 0;
/*     */     
/* 215 */     for (int u = 0; u < width; u++) {
/* 216 */       for (int v = 0; v < height; v++) {
/* 217 */         int argb = this.image.method_61940(u, v);
/*     */         
/* 219 */         int alpha = argb >> 24 & 0xFF;
/* 220 */         if (alpha != 0) {
/*     */           
/* 222 */           if (argb != lastArgb) {
/* 223 */             lastArgb = argb;
/*     */             
/* 225 */             int red = argb >> 16 & 0xFF;
/* 226 */             int green = argb >> 8 & 0xFF;
/* 227 */             int blue = argb & 0xFF;
/*     */             
/* 229 */             OkLabColourUtils.rgb2lab(red, green, blue, lab);
/*     */           } 
/*     */           
/* 232 */           float scale = alpha / 255.0F;
/* 233 */           totalL += lab[0] * scale;
/* 234 */           totalA += lab[1] * scale;
/* 235 */           totalB += lab[2] * scale;
/* 236 */           totalAlpha += scale;
/*     */         } 
/*     */       } 
/*     */     } 
/* 240 */     lab[0] = totalL;
/* 241 */     lab[1] = totalA;
/* 242 */     lab[2] = totalB;
/* 243 */     lab[3] = totalAlpha;
/* 244 */     return lab;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\block_maps\BlockColourComputation$CalculateLabTask.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */