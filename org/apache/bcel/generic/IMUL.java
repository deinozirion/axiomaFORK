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
/*    */ public class IMUL
/*    */   extends ArithmeticInstruction
/*    */ {
/*    */   public IMUL() {
/* 32 */     super((short)104);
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
/* 43 */     v.visitTypedInstruction(this);
/* 44 */     v.visitStackProducer(this);
/* 45 */     v.visitStackConsumer(this);
/* 46 */     v.visitArithmeticInstruction(this);
/* 47 */     v.visitIMUL(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\IMUL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */