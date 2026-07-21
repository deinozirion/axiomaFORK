/*    */ package com.github.luben.zstd;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum EndDirective
/*    */ {
/*  8 */   CONTINUE(0),
/*  9 */   FLUSH(1),
/* 10 */   END(2);
/*    */   private final int value;
/*    */   
/*    */   EndDirective(int paramInt1) {
/* 14 */     this.value = paramInt1;
/*    */   }
/*    */   
/*    */   int value() {
/* 18 */     return this.value;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\github\luben\zstd\EndDirective.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */