/*    */ package org.apache.bcel.generic;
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
/*    */ public class RETURN
/*    */   extends ReturnInstruction
/*    */ {
/*    */   public RETURN() {
/* 29 */     super((short)177);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void accept(Visitor v) {
/* 40 */     v.visitExceptionThrower(this);
/* 41 */     v.visitTypedInstruction(this);
/* 42 */     v.visitStackConsumer(this);
/* 43 */     v.visitReturnInstruction(this);
/* 44 */     v.visitRETURN(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\RETURN.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */