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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class IF_ICMPEQ
/*    */   extends IfInstruction
/*    */ {
/*    */   IF_ICMPEQ() {}
/*    */   
/*    */   public IF_ICMPEQ(InstructionHandle target) {
/* 35 */     super((short)159, target);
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
/* 46 */     v.visitStackConsumer(this);
/* 47 */     v.visitBranchInstruction(this);
/* 48 */     v.visitIfInstruction(this);
/* 49 */     v.visitIF_ICMPEQ(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public IfInstruction negate() {
/* 57 */     return new IF_ICMPNE(getTarget());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\IF_ICMPEQ.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */