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
/*    */ 
/*    */ 
/*    */ public class DREM
/*    */   extends ArithmeticInstruction
/*    */ {
/*    */   public DREM() {
/* 34 */     super((short)115);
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
/* 45 */     v.visitTypedInstruction(this);
/* 46 */     v.visitStackProducer(this);
/* 47 */     v.visitStackConsumer(this);
/* 48 */     v.visitArithmeticInstruction(this);
/* 49 */     v.visitDREM(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\DREM.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */