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
/*    */ public class CHECKCAST
/*    */   extends CPInstruction
/*    */   implements LoadClass, ExceptionThrower, StackProducer, StackConsumer
/*    */ {
/*    */   CHECKCAST() {}
/*    */   
/*    */   public CHECKCAST(int index) {
/* 42 */     super((short)192, index);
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
/* 53 */     v.visitLoadClass(this);
/* 54 */     v.visitExceptionThrower(this);
/* 55 */     v.visitStackProducer(this);
/* 56 */     v.visitStackConsumer(this);
/* 57 */     v.visitTypedInstruction(this);
/* 58 */     v.visitCPInstruction(this);
/* 59 */     v.visitCHECKCAST(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 67 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_CLASS_AND_INTERFACE_RESOLUTION, new Class[] { ExceptionConst.CLASS_CAST_EXCEPTION });
/*    */   }
/*    */ 
/*    */   
/*    */   public ObjectType getLoadClassType(ConstantPoolGen cpg) {
/* 72 */     Type t = getType(cpg);
/* 73 */     if (t instanceof ArrayType) {
/* 74 */       t = ((ArrayType)t).getBasicType();
/*    */     }
/* 76 */     return (t instanceof ObjectType) ? (ObjectType)t : null;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\CHECKCAST.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */