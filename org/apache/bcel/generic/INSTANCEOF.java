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
/*    */ public class INSTANCEOF
/*    */   extends CPInstruction
/*    */   implements LoadClass, ExceptionThrower, StackProducer, StackConsumer
/*    */ {
/*    */   INSTANCEOF() {}
/*    */   
/*    */   public INSTANCEOF(int index) {
/* 37 */     super((short)193, index);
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
/* 49 */     v.visitExceptionThrower(this);
/* 50 */     v.visitStackProducer(this);
/* 51 */     v.visitStackConsumer(this);
/* 52 */     v.visitTypedInstruction(this);
/* 53 */     v.visitCPInstruction(this);
/* 54 */     v.visitINSTANCEOF(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<?>[] getExceptions() {
/* 59 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_CLASS_AND_INTERFACE_RESOLUTION, new Class[0]);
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


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\INSTANCEOF.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */