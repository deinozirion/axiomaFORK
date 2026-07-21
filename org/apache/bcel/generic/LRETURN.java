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
/*    */ public class LRETURN
/*    */   extends ReturnInstruction
/*    */ {
/*    */   public LRETURN() {
/* 29 */     super((short)173);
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
/* 44 */     v.visitLRETURN(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LRETURN.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */