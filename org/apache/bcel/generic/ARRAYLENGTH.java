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
/*    */ 
/*    */ public class ARRAYLENGTH
/*    */   extends Instruction
/*    */   implements ExceptionThrower, StackProducer, StackConsumer
/*    */ {
/*    */   public ARRAYLENGTH() {
/* 34 */     super((short)190, (short)1);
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
/* 45 */     v.visitExceptionThrower(this);
/* 46 */     v.visitStackProducer(this);
/* 47 */     v.visitARRAYLENGTH(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 55 */     return new Class[] { ExceptionConst.NULL_POINTER_EXCEPTION };
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ARRAYLENGTH.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */