/*    */ package com.moulberry.axiom.utils;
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
/*    */ public class OkLabColourUtils
/*    */ {
/*    */   public static float forwardGamma(float component) {
/* 23 */     return component * component;
/*    */   }
/*    */   
/*    */   public static float reverseGamma(float component) {
/* 27 */     return (float)Math.sqrt(component);
/*    */   }
/*    */   
/*    */   public static float forwardLight(float L) {
/* 31 */     return (float)Math.sqrt((L * L * L));
/*    */   }
/*    */   
/*    */   public static float reverseLight(double L) {
/* 35 */     return (float)Math.cbrt(L * L);
/*    */   }
/*    */   
/*    */   public static double cube(double value) {
/* 39 */     return value * value * value;
/*    */   }
/*    */   
/*    */   public static void rgb2lab(float R, float G, float B, double[] lab) {
/* 43 */     float r = forwardGamma(R * 0.003921569F);
/* 44 */     float g = forwardGamma(G * 0.003921569F);
/* 45 */     float b = forwardGamma(B * 0.003921569F);
/* 46 */     float l = (float)Math.cbrt((0.4121656F * r + 0.5362752F * g + 0.051457565F * b));
/* 47 */     float m = (float)Math.cbrt((0.2118591F * r + 0.68071896F * g + 0.10740658F * b));
/* 48 */     float s = (float)Math.cbrt((0.088309795F * r + 0.28184742F * g + 0.63026136F * b));
/*    */     
/* 50 */     lab[0] = (forwardLight(0.21045426F * l + 0.7936178F * m - 0.004072047F * s) * 100.0F);
/* 51 */     lab[1] = ((1.9779985F * l - 2.4285922F * m + 0.4505937F * s) * 127.5F);
/* 52 */     lab[2] = ((0.025904037F * l + 0.78277177F * m - 0.80867577F * s) * 127.5F);
/*    */   }
/*    */   
/*    */   public static int lab2rgb(double L, double A, double B) {
/* 56 */     L = reverseLight(L / 100.0D);
/* 57 */     A /= 127.5D;
/* 58 */     B /= 127.5D;
/* 59 */     float l = (float)cube(L + 0.3963377774D * A + 0.2158037573D * B);
/* 60 */     float m = (float)cube(L - 0.1055613458D * A - 0.0638541728D * B);
/* 61 */     float s = (float)cube(L - 0.0894841775D * A - 1.291485548D * B);
/* 62 */     int r = (int)(reverseGamma(Math.min(Math.max(4.0767245F * l - 3.307217F * m + 0.23075905F * s, 0.0F), 1.0F)) * 255.999F);
/* 63 */     int g = (int)(reverseGamma(Math.min(Math.max(-1.2681438F * l + 2.6093323F * m - 0.34113443F * s, 0.0F), 1.0F)) * 255.999F);
/* 64 */     int b = (int)(reverseGamma(Math.min(Math.max(-0.0041119885F * l - 0.7034763F * m + 1.7068626F * s, 0.0F), 1.0F)) * 255.999F);
/* 65 */     return r << 16 | g << 8 | b;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\OkLabColourUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */