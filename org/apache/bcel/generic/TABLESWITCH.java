/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.util.ByteSequence;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TABLESWITCH
/*     */   extends Select
/*     */ {
/*     */   TABLESWITCH() {}
/*     */   
/*     */   public TABLESWITCH(int[] match, InstructionHandle[] targets, InstructionHandle defaultTarget) {
/*  43 */     super((short)170, match, targets, defaultTarget);
/*     */     
/*  45 */     short length = (short)(13 + getMatchLength() * 4);
/*  46 */     setLength(length);
/*  47 */     setFixedLength(length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/*  58 */     v.visitVariableLengthInstruction(this);
/*  59 */     v.visitStackConsumer(this);
/*  60 */     v.visitBranchInstruction(this);
/*  61 */     v.visitSelect(this);
/*  62 */     v.visitTABLESWITCH(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  72 */     super.dump(out);
/*  73 */     int matchLength = getMatchLength();
/*  74 */     int low = (matchLength > 0) ? getMatch(0) : 0;
/*  75 */     out.writeInt(low);
/*  76 */     int high = (matchLength > 0) ? getMatch(matchLength - 1) : 0;
/*  77 */     out.writeInt(high);
/*  78 */     for (int i = 0; i < matchLength; i++) {
/*  79 */       out.writeInt(setIndices(i, getTargetOffset(getTarget(i))));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/*  88 */     super.initFromFile(bytes, wide);
/*  89 */     int low = bytes.readInt();
/*  90 */     int high = bytes.readInt();
/*  91 */     int matchLength = high - low + 1;
/*  92 */     setMatchLength(matchLength);
/*  93 */     short fixedLength = (short)(13 + matchLength * 4);
/*  94 */     setFixedLength(fixedLength);
/*  95 */     setLength((short)(fixedLength + getPadding()));
/*  96 */     setMatches(new int[matchLength]);
/*  97 */     setIndices(new int[matchLength]);
/*  98 */     setTargets(new InstructionHandle[matchLength]);
/*  99 */     for (int i = 0; i < matchLength; i++) {
/* 100 */       setMatch(i, low + i);
/* 101 */       setIndices(i, bytes.readInt());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\TABLESWITCH.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */