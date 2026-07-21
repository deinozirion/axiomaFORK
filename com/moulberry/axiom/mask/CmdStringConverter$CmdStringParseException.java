/*    */ package com.moulberry.axiom.mask;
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
/*    */ public final class CmdStringParseException
/*    */   extends RuntimeException
/*    */ {
/*    */   public final int start;
/*    */   public final int end;
/*    */   public final String message;
/*    */   
/*    */   public CmdStringParseException(int start, int end, String message) {
/* 45 */     this.start = start;
/* 46 */     this.end = end;
/* 47 */     this.message = message;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\com\moulberry\axiom\mask\CmdStringConverter$CmdStringParseException.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */