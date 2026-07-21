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
/*    */ public class ANEWARRAY
/*    */   extends CPInstruction
/*    */   implements LoadClass, AllocationInstruction, ExceptionThrower, StackConsumer, StackProducer
/*    */ {
/*    */   ANEWARRAY() {}
/*    */   
/*    */   public ANEWARRAY(int index) {
/* 37 */     super((short)189, index);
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
/* 54 */     v.visitANEWARRAY(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 59 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_CLASS_AND_INTERFACE_RESOLUTION, new Class[] { ExceptionConst.NEGATIVE_ARRAY_SIZE_EXCEPTION });
/*    */   }
/*    */ 
/*    */   
/*    */   public ObjectType getLoadClassType(ConstantPoolGen cpg) {
/* 64 */     Type t = getType(cpg);
/* 65 */     if (t instanceof ArrayType) {
/* 66 */       t = ((ArrayType)t).getBasicType();
/*    */     }
/* 68 */     return (t instanceof ObjectType) ? (ObjectType)t : null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ANEWARRAY.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */