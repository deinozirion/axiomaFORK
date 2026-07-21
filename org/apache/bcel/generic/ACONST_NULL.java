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
/*    */ public class ACONST_NULL
/*    */   extends Instruction
/*    */   implements PushInstruction, TypedInstruction
/*    */ {
/*    */   public ACONST_NULL() {
/* 32 */     super((short)1, (short)1);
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
/* 43 */     v.visitStackProducer(this);
/* 44 */     v.visitPushInstruction(this);
/* 45 */     v.visitTypedInstruction(this);
/* 46 */     v.visitACONST_NULL(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 54 */     return Type.NULL;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ACONST_NULL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */