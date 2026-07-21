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
/*    */ public class GOTO
/*    */   extends GotoInstruction
/*    */   implements VariableLengthInstruction
/*    */ {
/*    */   GOTO() {}
/*    */   
/*    */   public GOTO(InstructionHandle target) {
/* 34 */     super((short)167, target);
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
/* 45 */     v.visitVariableLengthInstruction(this);
/* 46 */     v.visitUnconditionalBranch(this);
/* 47 */     v.visitBranchInstruction(this);
/* 48 */     v.visitGotoInstruction(this);
/* 49 */     v.visitGOTO(this);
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
/* 60 */     short opcode = getOpcode();
/* 61 */     if (opcode == 167) {
/* 62 */       super.dump(out);
/*    */     } else {
/* 64 */       setIndex(getTargetOffset());
/* 65 */       out.writeByte(opcode);
/* 66 */       out.writeInt(getIndex());
/*    */     } 
/*    */   }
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
/*    */   protected int updatePosition(int offset, int maxOffset) {
/* 80 */     int i = getTargetOffset();
/* 81 */     setPosition(getPosition() + offset);
/* 82 */     if (Math.abs(i) >= 32767 - maxOffset) {
/* 83 */       setOpcode((short)200);
/* 84 */       short oldLength = (short)getLength();
/* 85 */       setLength(5);
/* 86 */       return getLength() - oldLength;
/*    */     } 
/* 88 */     return 0;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\GOTO.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */