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
/*    */ public class DCONST
/*    */   extends Instruction
/*    */   implements ConstantPushInstruction
/*    */ {
/*    */   private double value;
/*    */   
/*    */   DCONST() {}
/*    */   
/*    */   public DCONST(double f) {
/* 37 */     super((short)14, (short)1);
/* 38 */     if (f == 0.0D) {
/* 39 */       setOpcode((short)14);
/* 40 */     } else if (f == 1.0D) {
/* 41 */       setOpcode((short)15);
/*    */     } else {
/* 43 */       throw new ClassGenException("DCONST can be used only for 0.0 and 1.0: " + f);
/*    */     } 
/* 45 */     this.value = f;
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
/* 56 */     v.visitPushInstruction(this);
/* 57 */     v.visitStackProducer(this);
/* 58 */     v.visitTypedInstruction(this);
/* 59 */     v.visitConstantPushInstruction(this);
/* 60 */     v.visitDCONST(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 68 */     return Type.DOUBLE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Number getValue() {
/* 73 */     return Double.valueOf(this.value);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\DCONST.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */