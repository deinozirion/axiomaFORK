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
/*    */ public class ICONST
/*    */   extends Instruction
/*    */   implements ConstantPushInstruction
/*    */ {
/*    */   private int value;
/*    */   
/*    */   ICONST() {}
/*    */   
/*    */   public ICONST(int i) {
/* 37 */     super((short)3, (short)1);
/* 38 */     if (i < -1 || i > 5) {
/* 39 */       throw new ClassGenException("ICONST can be used only for value between -1 and 5: " + i);
/*    */     }
/* 41 */     setOpcode((short)(3 + i));
/* 42 */     this.value = i;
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
/* 53 */     v.visitPushInstruction(this);
/* 54 */     v.visitStackProducer(this);
/* 55 */     v.visitTypedInstruction(this);
/* 56 */     v.visitConstantPushInstruction(this);
/* 57 */     v.visitICONST(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 65 */     return Type.INT;
/*    */   }
/*    */ 
/*    */   
/*    */   public Number getValue() {
/* 70 */     return Integer.valueOf(this.value);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ICONST.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */