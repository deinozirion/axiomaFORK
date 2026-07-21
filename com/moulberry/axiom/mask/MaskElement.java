/*    */ package com.moulberry.axiom.mask;
/*    */ 
/*    */ import com.moulberry.axiom.exceptions.FaultyImplementationError;
/*    */ 
/*    */ public interface MaskElement
/*    */ {
/*    */   public static final int EQ = 0;
/*    */   public static final int NEQ = 1;
/*    */   public static final int LT = 2;
/*    */   public static final int GT = 3;
/*    */   public static final int LTEQ = 4;
/*    */   public static final int GTEQ = 5;
/*    */   
/*    */   static int invertComparison(int comparison) {
/* 15 */     switch (comparison) { case 0: 
/*    */       case 1: 
/*    */       case 2: 
/*    */       case 4: 
/*    */       case 3:
/*    */       
/*    */       case 5:
/* 22 */        }  throw new FaultyImplementationError();
/*    */   }
/*    */   
/*    */   boolean test(MaskContext paramMaskContext, int paramInt1, int paramInt2, int paramInt3);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\MaskElement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */