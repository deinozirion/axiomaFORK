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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SourceFile
/*     */   extends Attribute
/*     */ {
/*     */   private int sourceFileIndex;
/*     */   
/*     */   SourceFile(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  46 */     this(nameIndex, length, input.readUnsignedShort(), constantPool);
/*     */   }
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
/*     */   public SourceFile(int nameIndex, int length, int sourceFileIndex, ConstantPool constantPool) {
/*  59 */     super((byte)0, nameIndex, length, constantPool);
/*  60 */     this.sourceFileIndex = sourceFileIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SourceFile(SourceFile c) {
/*  68 */     this(c.getNameIndex(), c.getLength(), c.getSourceFileIndex(), c.getConstantPool());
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
/*  79 */     v.visitSourceFile(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  87 */     return (Attribute)clone();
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
/*  98 */     super.dump(file);
/*  99 */     file.writeShort(this.sourceFileIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSourceFileIndex() {
/* 106 */     return this.sourceFileIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSourceFileName() {
/* 113 */     return getConstantPool().getConstantUtf8(this.sourceFileIndex).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSourceFileIndex(int sourceFileIndex) {
/* 120 */     this.sourceFileIndex = sourceFileIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 128 */     return "SourceFile: " + getSourceFileName();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\SourceFile.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */