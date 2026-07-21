/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import org.apache.bcel.classfile.LineNumber;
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
/*     */ public class LineNumberGen
/*     */   implements InstructionTargeter, Cloneable
/*     */ {
/*  32 */   static final LineNumberGen[] EMPTY_ARRAY = new LineNumberGen[0];
/*     */ 
/*     */   
/*     */   private InstructionHandle ih;
/*     */ 
/*     */   
/*     */   private int srcLine;
/*     */ 
/*     */ 
/*     */   
/*     */   public LineNumberGen(InstructionHandle ih, int srcLine) {
/*  43 */     setInstruction(ih);
/*  44 */     setSourceLine(srcLine);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/*  50 */       return super.clone();
/*  51 */     } catch (CloneNotSupportedException e) {
/*  52 */       throw new Error("Clone Not Supported");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean containsTarget(InstructionHandle ih) {
/*  61 */     return (this.ih == ih);
/*     */   }
/*     */   
/*     */   public InstructionHandle getInstruction() {
/*  65 */     return this.ih;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LineNumber getLineNumber() {
/*  75 */     return new LineNumber(this.ih.getPosition(), this.srcLine);
/*     */   }
/*     */   
/*     */   public int getSourceLine() {
/*  79 */     return this.srcLine;
/*     */   }
/*     */   
/*     */   public void setInstruction(InstructionHandle instructionHandle) {
/*  83 */     Objects.requireNonNull(instructionHandle, "instructionHandle");
/*  84 */     BranchInstruction.notifyTarget(this.ih, instructionHandle, this);
/*  85 */     this.ih = instructionHandle;
/*     */   }
/*     */   
/*     */   public void setSourceLine(int srcLine) {
/*  89 */     this.srcLine = srcLine;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTarget(InstructionHandle oldIh, InstructionHandle newIh) {
/*  98 */     if (oldIh != this.ih) {
/*  99 */       throw new ClassGenException("Not targeting " + oldIh + ", but " + this.ih + "}");
/*     */     }
/* 101 */     setInstruction(newIh);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LineNumberGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */