/*    */ package com.jhlabs.math;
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
/*    */ public class MathFunction1D
/*    */   implements Function1D
/*    */ {
/*    */   public static final int SIN = 1;
/*    */   public static final int COS = 2;
/*    */   public static final int TAN = 3;
/*    */   public static final int SQRT = 4;
/*    */   public static final int ASIN = -1;
/*    */   public static final int ACOS = -2;
/*    */   public static final int ATAN = -3;
/*    */   public static final int SQR = -4;
/*    */   private int operation;
/*    */   
/*    */   public MathFunction1D(int operation) {
/* 33 */     this.operation = operation;
/*    */   }
/*    */   
/*    */   public float evaluate(float v) {
/* 37 */     switch (this.operation) {
/*    */       case 1:
/* 39 */         return (float)Math.sin(v);
/*    */       case 2:
/* 41 */         return (float)Math.cos(v);
/*    */       case 3:
/* 43 */         return (float)Math.tan(v);
/*    */       case 4:
/* 45 */         return (float)Math.sqrt(v);
/*    */       case -1:
/* 47 */         return (float)Math.asin(v);
/*    */       case -2:
/* 49 */         return (float)Math.acos(v);
/*    */       case -3:
/* 51 */         return (float)Math.atan(v);
/*    */       case -4:
/* 53 */         return v * v;
/*    */     } 
/* 55 */     return v;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\jhlabs\math\MathFunction1D.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */