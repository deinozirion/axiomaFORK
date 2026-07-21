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
/*    */ public class FCONST
/*    */   extends Instruction
/*    */   implements ConstantPushInstruction
/*    */ {
/*    */   private float value;
/*    */   
/*    */   FCONST() {}
/*    */   
/*    */   public FCONST(float f) {
/* 37 */     super((short)11, (short)1);
/* 38 */     if (f == 0.0D) {
/* 39 */       setOpcode((short)11);
/* 40 */     } else if (f == 1.0D) {
/* 41 */       setOpcode((short)12);
/* 42 */     } else if (f == 2.0D) {
/* 43 */       setOpcode((short)13);
/*    */     } else {
/* 45 */       throw new ClassGenException("FCONST can be used only for 0.0, 1.0 and 2.0: " + f);
/*    */     } 
/* 47 */     this.value = f;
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
/* 58 */     v.visitPushInstruction(this);
/* 59 */     v.visitStackProducer(this);
/* 60 */     v.visitTypedInstruction(this);
/* 61 */     v.visitConstantPushInstruction(this);
/* 62 */     v.visitFCONST(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 70 */     return Type.FLOAT;
/*    */   }
/*    */ 
/*    */   
/*    */   public Number getValue() {
/* 75 */     return Float.valueOf(this.value);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\FCONST.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */