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
/*    */ public class SALOAD
/*    */   extends ArrayInstruction
/*    */   implements StackProducer
/*    */ {
/*    */   public SALOAD() {
/* 29 */     super((short)53);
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
/* 40 */     v.visitStackProducer(this);
/* 41 */     v.visitExceptionThrower(this);
/* 42 */     v.visitTypedInstruction(this);
/* 43 */     v.visitArrayInstruction(this);
/* 44 */     v.visitSALOAD(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\SALOAD.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */