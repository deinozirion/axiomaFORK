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
/*    */ public class DSUB
/*    */   extends ArithmeticInstruction
/*    */ {
/*    */   public DSUB() {
/* 34 */     super((short)103);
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
/* 49 */     v.visitDSUB(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\DSUB.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */