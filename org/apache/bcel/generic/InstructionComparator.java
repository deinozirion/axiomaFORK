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
/*    */ public interface InstructionComparator
/*    */ {
/*    */   public static final InstructionComparator DEFAULT;
/*    */   
/*    */   static {
/* 32 */     DEFAULT = ((i1, i2) -> (i1.getOpcode() == i2.getOpcode()) ? ((i1 instanceof BranchInstruction) ? false : ((i1 instanceof ConstantPushInstruction) ? ((ConstantPushInstruction)i1).getValue().equals(((ConstantPushInstruction)i2).getValue()) : ((i1 instanceof IndexedInstruction) ? ((((IndexedInstruction)i1).getIndex() == ((IndexedInstruction)i2).getIndex())) : ((i1 instanceof NEWARRAY) ? ((((NEWARRAY)i1).getTypecode() == ((NEWARRAY)i2).getTypecode())) : true)))) : false);
/*    */   }
/*    */   
/*    */   boolean equals(Instruction paramInstruction1, Instruction paramInstruction2);
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\InstructionComparator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */