/*    */ package com.moulberry.axiom.utils;
/*    */ 
/*    */ public class ARGB32
/*    */ {
/*    */   public static int red(int r) {
/*  6 */     return r >> 16 & 0xFF;
/*    */   }
/*    */   
/*    */   public static int green(int g) {
/* 10 */     return g >> 8 & 0xFF;
/*    */   }
/*    */   
/*    */   public static int blue(int b) {
/* 14 */     return b & 0xFF;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axio\\utils\ARGB32.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */