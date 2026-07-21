/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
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
/*     */ public final class ConstantMethodHandle
/*     */   extends Constant
/*     */ {
/*     */   private int referenceKind;
/*     */   private int referenceIndex;
/*     */   
/*     */   public ConstantMethodHandle(ConstantMethodHandle c) {
/*  40 */     this(c.getReferenceKind(), c.getReferenceIndex());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ConstantMethodHandle(DataInput file) throws IOException {
/*  50 */     this(file.readUnsignedByte(), file.readUnsignedShort());
/*     */   }
/*     */   
/*     */   public ConstantMethodHandle(int referenceKind, int referenceIndex) {
/*  54 */     super((byte)15);
/*  55 */     this.referenceKind = referenceKind;
/*  56 */     this.referenceIndex = referenceIndex;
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
/*  67 */     v.visitConstantMethodHandle(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/*  78 */     file.writeByte(getTag());
/*  79 */     file.writeByte(this.referenceKind);
/*  80 */     file.writeShort(this.referenceIndex);
/*     */   }
/*     */   
/*     */   public int getReferenceIndex() {
/*  84 */     return this.referenceIndex;
/*     */   }
/*     */   
/*     */   public int getReferenceKind() {
/*  88 */     return this.referenceKind;
/*     */   }
/*     */   
/*     */   public void setReferenceIndex(int referenceIndex) {
/*  92 */     this.referenceIndex = referenceIndex;
/*     */   }
/*     */   
/*     */   public void setReferenceKind(int referenceKind) {
/*  96 */     this.referenceKind = referenceKind;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 104 */     return super.toString() + "(referenceKind = " + this.referenceKind + ", referenceIndex = " + this.referenceIndex + ")";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantMethodHandle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */