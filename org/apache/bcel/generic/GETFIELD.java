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
/*    */ public class GETFIELD
/*    */   extends FieldInstruction
/*    */   implements ExceptionThrower, StackConsumer, StackProducer
/*    */ {
/*    */   GETFIELD() {}
/*    */   
/*    */   public GETFIELD(int index) {
/* 44 */     super((short)180, index);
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
/* 57 */     v.visitStackProducer(this);
/* 58 */     v.visitTypedInstruction(this);
/* 59 */     v.visitLoadClass(this);
/* 60 */     v.visitCPInstruction(this);
/* 61 */     v.visitFieldOrMethod(this);
/* 62 */     v.visitFieldInstruction(this);
/* 63 */     v.visitGETFIELD(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 68 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_FIELD_AND_METHOD_RESOLUTION, new Class[] { ExceptionConst.NULL_POINTER_EXCEPTION, ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int produceStack(ConstantPoolGen cpg) {
/* 74 */     return getFieldSize(cpg);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\GETFIELD.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */