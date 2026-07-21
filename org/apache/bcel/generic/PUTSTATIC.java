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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PUTSTATIC
/*    */   extends FieldInstruction
/*    */   implements ExceptionThrower, PopInstruction
/*    */ {
/*    */   PUTSTATIC() {}
/*    */   
/*    */   public PUTSTATIC(int index) {
/* 44 */     super((short)179, index);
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
/* 55 */     v.visitExceptionThrower(this);
/* 56 */     v.visitStackConsumer(this);
/* 57 */     v.visitPopInstruction(this);
/* 58 */     v.visitTypedInstruction(this);
/* 59 */     v.visitLoadClass(this);
/* 60 */     v.visitCPInstruction(this);
/* 61 */     v.visitFieldOrMethod(this);
/* 62 */     v.visitFieldInstruction(this);
/* 63 */     v.visitPUTSTATIC(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public int consumeStack(ConstantPoolGen cpg) {
/* 68 */     return getFieldSize(cpg);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 73 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_FIELD_AND_METHOD_RESOLUTION, new Class[] { ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\PUTSTATIC.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */