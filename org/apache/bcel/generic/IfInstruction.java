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
/*    */ public abstract class IfInstruction
/*    */   extends BranchInstruction
/*    */   implements StackConsumer
/*    */ {
/*    */   IfInstruction() {}
/*    */   
/*    */   protected IfInstruction(short opcode, InstructionHandle target) {
/* 35 */     super(opcode, target);
/*    */   }
/*    */   
/*    */   public abstract IfInstruction negate();
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\IfInstruction.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */