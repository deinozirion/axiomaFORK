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
/*    */ public class GOTO_W
/*    */   extends GotoInstruction
/*    */ {
/*    */   GOTO_W() {}
/*    */   
/*    */   public GOTO_W(InstructionHandle target) {
/* 36 */     super((short)200, target);
/* 37 */     setLength(5);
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
/* 48 */     v.visitUnconditionalBranch(this);
/* 49 */     v.visitBranchInstruction(this);
/* 50 */     v.visitGotoInstruction(this);
/* 51 */     v.visitGOTO_W(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream out) throws IOException {
/* 61 */     setIndex(getTargetOffset());
/* 62 */     out.writeByte(getOpcode());
/* 63 */     out.writeInt(getIndex());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 71 */     setIndex(bytes.readInt());
/* 72 */     setLength(5);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\GOTO_W.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */