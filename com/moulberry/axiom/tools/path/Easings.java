/*    */ package com.moulberry.axiom.tools.path;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
/*    */ 
/*    */ public class Easings
/*    */ {
/*  7 */   public static final FloatUnaryOperator LINEAR = FloatUnaryOperator.identity();
/*    */   static {
/*  9 */     EASE_IN_SLIGHT = (x -> (float)Math.sqrt((x * x * x)));
/* 10 */     EASE_OUT_SLIGHT = (x -> {
/*    */         float inv = 1.0F - x;
/*    */         return 1.0F - (float)Math.sqrt((inv * inv * inv));
/*    */       });
/* 14 */     EASE_IN_OUT_SLIGHT = (x -> {
/*    */         if (x < 0.5D) {
/*    */           return (float)Math.sqrt((2.0F * x * x * x));
/*    */         }
/*    */         
/*    */         float a = -2.0F * x + 2.0F;
/*    */         
/*    */         return 1.0F - (float)Math.sqrt((a * a * a)) / 2.0F;
/*    */       });
/* 23 */     EASE_IN_QUAD = (x -> x * x);
/* 24 */     EASE_OUT_QUAD = (x -> 1.0F - (1.0F - x) * (1.0F - x));
/* 25 */     EASE_IN_OUT_QUAD = (x -> (x < 0.5D) ? (2.0F * x * x) : (1.0F - 2.0F * x * x + 4.0F * x - 2.0F));
/*    */     
/* 27 */     EASE_IN_CUBIC = (x -> x * x * x);
/* 28 */     EASE_OUT_CUBIC = (x -> {
/*    */         float inv = 1.0F - x;
/*    */         
/*    */         return 1.0F - inv * inv * inv;
/*    */       });
/* 33 */     EASE_IN_OUT_CUBIC = (x -> {
/*    */         if (x < 0.5D) {
/*    */           return 4.0F * x * x * x;
/*    */         }
/*    */         
/*    */         float a = -2.0F * x + 2.0F;
/*    */         
/*    */         return 1.0F - a * a * a / 2.0F;
/*    */       });
/* 42 */     EASE_IN_QUARTIC = (x -> x * x * x * x);
/* 43 */     EASE_OUT_QUARTIC = (x -> {
/*    */         float inv = 1.0F - x;
/*    */         
/*    */         return 1.0F - inv * inv * inv * inv;
/*    */       });
/* 48 */     EASE_IN_OUT_QUARTIC = (x -> {
/*    */         if (x < 0.5D)
/*    */           return 8.0F * x * x * x * x; 
/*    */         float a = -2.0F * x + 2.0F;
/*    */         return 1.0F - a * a * a * a / 2.0F;
/*    */       });
/*    */   }
/*    */   
/*    */   public static final FloatUnaryOperator EASE_IN_SLIGHT;
/*    */   public static final FloatUnaryOperator EASE_OUT_SLIGHT;
/*    */   public static final FloatUnaryOperator EASE_IN_OUT_SLIGHT;
/*    */   public static final FloatUnaryOperator EASE_IN_QUAD;
/*    */   public static final FloatUnaryOperator EASE_OUT_QUAD;
/*    */   public static final FloatUnaryOperator EASE_IN_OUT_QUAD;
/*    */   public static final FloatUnaryOperator EASE_IN_CUBIC;
/*    */   public static final FloatUnaryOperator EASE_OUT_CUBIC;
/*    */   public static final FloatUnaryOperator EASE_IN_OUT_CUBIC;
/*    */   public static final FloatUnaryOperator EASE_IN_QUARTIC;
/*    */   public static final FloatUnaryOperator EASE_OUT_QUARTIC;
/*    */   public static final FloatUnaryOperator EASE_IN_OUT_QUARTIC;
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\tools\path\Easings.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */