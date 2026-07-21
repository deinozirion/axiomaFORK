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
/*    */ 
/*    */ 
/*    */ public class LDIV
/*    */   extends ArithmeticInstruction
/*    */   implements ExceptionThrower
/*    */ {
/*    */   public LDIV() {
/* 33 */     super((short)109);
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
/* 44 */     v.visitExceptionThrower(this);
/* 45 */     v.visitTypedInstruction(this);
/* 46 */     v.visitStackProducer(this);
/* 47 */     v.visitStackConsumer(this);
/* 48 */     v.visitArithmeticInstruction(this);
/* 49 */     v.visitLDIV(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 54 */     return new Class[] { ExceptionConst.ARITHMETIC_EXCEPTION };
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LDIV.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */