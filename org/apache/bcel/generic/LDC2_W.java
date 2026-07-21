/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import org.apache.bcel.classfile.Constant;
/*    */ import org.apache.bcel.classfile.ConstantDouble;
/*    */ import org.apache.bcel.classfile.ConstantLong;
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
/*    */ public class LDC2_W
/*    */   extends CPInstruction
/*    */   implements PushInstruction
/*    */ {
/*    */   LDC2_W() {}
/*    */   
/*    */   public LDC2_W(int index) {
/* 35 */     super((short)20, index);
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
/* 46 */     v.visitStackProducer(this);
/* 47 */     v.visitPushInstruction(this);
/* 48 */     v.visitTypedInstruction(this);
/* 49 */     v.visitCPInstruction(this);
/* 50 */     v.visitLDC2_W(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cpg) {
/* 55 */     switch (cpg.getConstantPool().getConstant(getIndex()).getTag()) {
/*    */       case 5:
/* 57 */         return Type.LONG;
/*    */       case 6:
/* 59 */         return Type.DOUBLE;
/*    */     } 
/* 61 */     throw new IllegalArgumentException("Unknown constant type " + getOpcode());
/*    */   }
/*    */ 
/*    */   
/*    */   public Number getValue(ConstantPoolGen cpg) {
/* 66 */     Constant c = cpg.getConstantPool().getConstant(getIndex());
/* 67 */     switch (c.getTag()) {
/*    */       case 5:
/* 69 */         return Long.valueOf(((ConstantLong)c).getBytes());
/*    */       case 6:
/* 71 */         return Double.valueOf(((ConstantDouble)c).getBytes());
/*    */     } 
/* 73 */     throw new IllegalArgumentException("Unknown or invalid constant type at " + getIndex());
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LDC2_W.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */