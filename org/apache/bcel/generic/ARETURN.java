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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ARETURN
/*    */   extends ReturnInstruction
/*    */ {
/*    */   public ARETURN() {
/* 32 */     super((short)176);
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
/* 43 */     v.visitExceptionThrower(this);
/* 44 */     v.visitTypedInstruction(this);
/* 45 */     v.visitStackConsumer(this);
/* 46 */     v.visitReturnInstruction(this);
/* 47 */     v.visitARETURN(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ARETURN.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */