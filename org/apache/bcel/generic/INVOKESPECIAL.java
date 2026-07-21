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
/*    */ 
/*    */ public class INVOKESPECIAL
/*    */   extends InvokeInstruction
/*    */ {
/*    */   INVOKESPECIAL() {}
/*    */   
/*    */   public INVOKESPECIAL(int index) {
/* 45 */     super((short)183, index);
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
/* 56 */     v.visitExceptionThrower(this);
/* 57 */     v.visitTypedInstruction(this);
/* 58 */     v.visitStackConsumer(this);
/* 59 */     v.visitStackProducer(this);
/* 60 */     v.visitLoadClass(this);
/* 61 */     v.visitCPInstruction(this);
/* 62 */     v.visitFieldOrMethod(this);
/* 63 */     v.visitInvokeInstruction(this);
/* 64 */     v.visitINVOKESPECIAL(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream out) throws IOException {
/* 74 */     out.writeByte(getOpcode());
/* 75 */     out.writeShort(getIndex());
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 80 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_FIELD_AND_METHOD_RESOLUTION, new Class[] { ExceptionConst.NULL_POINTER_EXCEPTION, ExceptionConst.INCOMPATIBLE_CLASS_CHANGE_ERROR, ExceptionConst.ABSTRACT_METHOD_ERROR, ExceptionConst.UNSATISFIED_LINK_ERROR });
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\INVOKESPECIAL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */