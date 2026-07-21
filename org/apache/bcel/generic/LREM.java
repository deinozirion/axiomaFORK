/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import org.apache.bcel.ExceptionConst;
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
/*    */ public class LREM
/*    */   extends ArithmeticInstruction
/*    */   implements ExceptionThrower
/*    */ {
/*    */   public LREM() {
/* 31 */     super((short)113);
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
/* 42 */     v.visitExceptionThrower(this);
/* 43 */     v.visitTypedInstruction(this);
/* 44 */     v.visitStackProducer(this);
/* 45 */     v.visitStackConsumer(this);
/* 46 */     v.visitArithmeticInstruction(this);
/* 47 */     v.visitLREM(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 52 */     return new Class[] { ExceptionConst.ARITHMETIC_EXCEPTION };
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LREM.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */