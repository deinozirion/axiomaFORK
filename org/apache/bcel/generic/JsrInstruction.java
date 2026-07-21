/*    */ package org.apache.bcel.generic;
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
/*    */ public abstract class JsrInstruction
/*    */   extends BranchInstruction
/*    */   implements UnconditionalBranch, TypedInstruction, StackProducer
/*    */ {
/*    */   JsrInstruction() {}
/*    */   
/*    */   JsrInstruction(short opcode, InstructionHandle target) {
/* 31 */     super(opcode, target);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 39 */     return new ReturnaddressType(physicalSuccessor());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InstructionHandle physicalSuccessor() {
/* 50 */     InstructionHandle ih = getTarget();
/*    */     
/* 52 */     while (ih.getPrev() != null) {
/* 53 */       ih = ih.getPrev();
/*    */     }
/*    */     
/* 56 */     while (ih.getInstruction() != this) {
/* 57 */       ih = ih.getNext();
/*    */     }
/* 59 */     InstructionHandle toThis = ih;
/* 60 */     while (ih != null) {
/* 61 */       ih = ih.getNext();
/* 62 */       if (ih != null && ih.getInstruction() == this) {
/* 63 */         throw new IllegalStateException("physicalSuccessor() called on a shared JsrInstruction.");
/*    */       }
/*    */     } 
/*    */     
/* 67 */     return toThis.getNext();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\JsrInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */