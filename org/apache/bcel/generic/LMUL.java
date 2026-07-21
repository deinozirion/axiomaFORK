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
/*    */ public class LMUL
/*    */   extends ArithmeticInstruction
/*    */ {
/*    */   public LMUL() {
/* 31 */     super((short)105);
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
/* 42 */     v.visitTypedInstruction(this);
/* 43 */     v.visitStackProducer(this);
/* 44 */     v.visitStackConsumer(this);
/* 45 */     v.visitArithmeticInstruction(this);
/* 46 */     v.visitLMUL(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LMUL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */