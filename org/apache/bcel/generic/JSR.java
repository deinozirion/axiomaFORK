/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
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
/*    */ public class JSR
/*    */   extends JsrInstruction
/*    */   implements VariableLengthInstruction
/*    */ {
/*    */   JSR() {}
/*    */   
/*    */   public JSR(InstructionHandle target) {
/* 34 */     super((short)168, target);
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
/* 45 */     v.visitStackProducer(this);
/* 46 */     v.visitVariableLengthInstruction(this);
/* 47 */     v.visitBranchInstruction(this);
/* 48 */     v.visitJsrInstruction(this);
/* 49 */     v.visitJSR(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream out) throws IOException {
/* 59 */     setIndex(getTargetOffset());
/* 60 */     if (getOpcode() == 168) {
/* 61 */       super.dump(out);
/*    */     } else {
/* 63 */       setIndex(getTargetOffset());
/* 64 */       out.writeByte(getOpcode());
/* 65 */       out.writeInt(getIndex());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected int updatePosition(int offset, int maxOffset) {
/* 71 */     int i = getTargetOffset();
/* 72 */     setPosition(getPosition() + offset);
/* 73 */     if (Math.abs(i) >= 32767 - maxOffset) {
/* 74 */       setOpcode((short)201);
/* 75 */       short oldLength = (short)getLength();
/* 76 */       setLength(5);
/* 77 */       return getLength() - oldLength;
/*    */     } 
/* 79 */     return 0;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\JSR.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */