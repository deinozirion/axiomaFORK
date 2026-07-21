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
/*    */ public class ATHROW
/*    */   extends Instruction
/*    */   implements UnconditionalBranch, ExceptionThrower
/*    */ {
/*    */   public ATHROW() {
/* 34 */     super((short)191, (short)1);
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
/* 45 */     v.visitUnconditionalBranch(this);
/* 46 */     v.visitExceptionThrower(this);
/* 47 */     v.visitATHROW(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 55 */     return new Class[] { ExceptionConst.THROWABLE };
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ATHROW.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */