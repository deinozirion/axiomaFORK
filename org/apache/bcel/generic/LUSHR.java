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
/*    */ public class LUSHR
/*    */   extends ArithmeticInstruction
/*    */ {
/*    */   public LUSHR() {
/* 29 */     super((short)125);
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
/* 40 */     v.visitTypedInstruction(this);
/* 41 */     v.visitStackProducer(this);
/* 42 */     v.visitStackConsumer(this);
/* 43 */     v.visitArithmeticInstruction(this);
/* 44 */     v.visitLUSHR(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LUSHR.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */