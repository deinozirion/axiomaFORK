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
/*    */ public class LOOKUPSWITCH
/*    */   extends Select
/*    */ {
/*    */   LOOKUPSWITCH() {}
/*    */   
/*    */   public LOOKUPSWITCH(int[] match, InstructionHandle[] targets, InstructionHandle defaultTarget) {
/* 38 */     super((short)171, match, targets, defaultTarget);
/*    */     
/* 40 */     short length = (short)(9 + getMatchLength() * 8);
/* 41 */     setLength(length);
/* 42 */     setFixedLength(length);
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
/* 53 */     v.visitVariableLengthInstruction(this);
/* 54 */     v.visitStackConsumer(this);
/* 55 */     v.visitBranchInstruction(this);
/* 56 */     v.visitSelect(this);
/* 57 */     v.visitLOOKUPSWITCH(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream out) throws IOException {
/* 67 */     super.dump(out);
/* 68 */     int matchLength = getMatchLength();
/* 69 */     out.writeInt(matchLength);
/* 70 */     for (int i = 0; i < matchLength; i++) {
/* 71 */       out.writeInt(getMatch(i));
/* 72 */       out.writeInt(setIndices(i, getTargetOffset(getTarget(i))));
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 81 */     super.initFromFile(bytes, wide);
/* 82 */     int matchLength = bytes.readInt();
/* 83 */     setMatchLength(matchLength);
/* 84 */     short fixedLength = (short)(9 + matchLength * 8);
/* 85 */     setFixedLength(fixedLength);
/* 86 */     short length = (short)(matchLength + getPadding());
/* 87 */     setLength(length);
/* 88 */     setMatches(new int[matchLength]);
/* 89 */     setIndices(new int[matchLength]);
/* 90 */     setTargets(new InstructionHandle[matchLength]);
/* 91 */     for (int i = 0; i < matchLength; i++) {
/* 92 */       setMatch(i, bytes.readInt());
/* 93 */       setIndices(i, bytes.readInt());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LOOKUPSWITCH.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */