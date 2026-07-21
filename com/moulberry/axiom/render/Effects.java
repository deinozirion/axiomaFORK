/*    */ package com.moulberry.axiom.render;
/*    */ 
/*    */ 
/*    */ public class Effects
/*    */ {
/*    */   public static final int BLUE = 1;
/*    */   public static final int RED = 2;
/*    */   public static final int OUTLINE = 4;
/*    */   public static final int REMOVAL = 8;
/*    */   public static final int SELECTION = 7;
/*    */   private static final int ALL = 15;
/*    */   
/*    */   public static boolean blueOrRed(int effects) {
/* 14 */     return ((effects & 0x3) != 0);
/*    */   }
/*    */   
/*    */   public static boolean any(int effects) {
/* 18 */     return ((effects & 0xF) != 0);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\render\Effects.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */