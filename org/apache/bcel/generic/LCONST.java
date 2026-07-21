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
/*    */ public class LCONST
/*    */   extends Instruction
/*    */   implements ConstantPushInstruction
/*    */ {
/*    */   private long value;
/*    */   
/*    */   LCONST() {}
/*    */   
/*    */   public LCONST(long l) {
/* 37 */     super((short)9, (short)1);
/* 38 */     if (l == 0L) {
/* 39 */       setOpcode((short)9);
/* 40 */     } else if (l == 1L) {
/* 41 */       setOpcode((short)10);
/*    */     } else {
/* 43 */       throw new ClassGenException("LCONST can be used only for 0 and 1: " + l);
/*    */     } 
/* 45 */     this.value = l;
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
/* 60 */     v.visitLCONST(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 68 */     return Type.LONG;
/*    */   }
/*    */ 
/*    */   
/*    */   public Number getValue() {
/* 73 */     return Long.valueOf(this.value);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LCONST.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */