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
/*    */ public abstract class LoadInstruction
/*    */   extends LocalVariableInstruction
/*    */   implements PushInstruction
/*    */ {
/*    */   LoadInstruction(short canonTag, short cTag) {
/* 29 */     super(canonTag, cTag);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected LoadInstruction(short opcode, short cTag, int n) {
/* 38 */     super(opcode, cTag, n);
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
/* 49 */     v.visitStackProducer(this);
/* 50 */     v.visitPushInstruction(this);
/* 51 */     v.visitTypedInstruction(this);
/* 52 */     v.visitLocalVariableInstruction(this);
/* 53 */     v.visitLoadInstruction(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LoadInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */