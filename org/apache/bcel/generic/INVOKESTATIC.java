/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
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
/*    */ public class INVOKESTATIC
/*    */   extends InvokeInstruction
/*    */ {
/*    */   INVOKESTATIC() {}
/*    */   
/*    */   public INVOKESTATIC(int index) {
/* 44 */     super((short)184, index);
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
/* 56 */     v.visitTypedInstruction(this);
/* 57 */     v.visitStackConsumer(this);
/* 58 */     v.visitStackProducer(this);
/* 59 */     v.visitLoadClass(this);
/* 60 */     v.visitCPInstruction(this);
/* 61 */     v.visitFieldOrMethod(this);
/* 62 */     v.visitInvokeInstruction(this);
/* 63 */     v.visitINVOKESTATIC(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream out) throws IOException {
/* 73 */     out.writeByte(getOpcode());
/* 74 */     out.writeShort(getIndex());
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 79 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_FIELD_AND_METHOD_RESOLUTION, new Class[] { ExceptionConst.UNSATISFIED_LINK_ERROR, ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\INVOKESTATIC.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */