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
/*    */ public class NEW
/*    */   extends CPInstruction
/*    */   implements LoadClass, AllocationInstruction, ExceptionThrower, StackProducer
/*    */ {
/*    */   NEW() {}
/*    */   
/*    */   public NEW(int index) {
/* 37 */     super((short)187, index);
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
/* 48 */     v.visitLoadClass(this);
/* 49 */     v.visitAllocationInstruction(this);
/* 50 */     v.visitExceptionThrower(this);
/* 51 */     v.visitStackProducer(this);
/* 52 */     v.visitTypedInstruction(this);
/* 53 */     v.visitCPInstruction(this);
/* 54 */     v.visitNEW(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 59 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_CLASS_AND_INTERFACE_RESOLUTION, new Class[] { ExceptionConst.ILLEGAL_ACCESS_ERROR, ExceptionConst.INSTANTIATION_ERROR });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ObjectType getLoadClassType(ConstantPoolGen cpg) {
/* 65 */     return (ObjectType)getType(cpg);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\NEW.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */