/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
/*    */ import org.apache.bcel.util.ByteSequence;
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
/*    */ 
/*    */ public class SIPUSH
/*    */   extends Instruction
/*    */   implements ConstantPushInstruction
/*    */ {
/*    */   private short b;
/*    */   
/*    */   SIPUSH() {}
/*    */   
/*    */   public SIPUSH(short b) {
/* 42 */     super((short)17, (short)3);
/* 43 */     this.b = b;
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
/* 54 */     v.visitPushInstruction(this);
/* 55 */     v.visitStackProducer(this);
/* 56 */     v.visitTypedInstruction(this);
/* 57 */     v.visitConstantPushInstruction(this);
/* 58 */     v.visitSIPUSH(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream out) throws IOException {
/* 66 */     super.dump(out);
/* 67 */     out.writeShort(this.b);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Type getType(ConstantPoolGen cp) {
/* 75 */     return Type.SHORT;
/*    */   }
/*    */ 
/*    */   
/*    */   public Number getValue() {
/* 80 */     return Integer.valueOf(this.b);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 88 */     setLength(3);
/* 89 */     this.b = bytes.readShort();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString(boolean verbose) {
/* 97 */     return super.toString(verbose) + " " + this.b;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\SIPUSH.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */