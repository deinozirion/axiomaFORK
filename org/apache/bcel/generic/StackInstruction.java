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
/*    */ public abstract class StackInstruction
/*    */   extends Instruction
/*    */ {
/*    */   StackInstruction() {}
/*    */   
/*    */   protected StackInstruction(short opcode) {
/* 34 */     super(opcode, (short)1);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 41 */     return Type.UNKNOWN;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\StackInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */