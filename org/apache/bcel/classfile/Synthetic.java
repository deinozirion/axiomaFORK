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
/*     */ public final class Synthetic
/*     */   extends Attribute
/*     */ {
/*     */   private byte[] bytes;
/*     */   
/*     */   public Synthetic(int nameIndex, int length, byte[] bytes, ConstantPool constantPool) {
/*  44 */     super((byte)7, nameIndex, length, constantPool);
/*  45 */     this.bytes = bytes;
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
/*     */   Synthetic(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  58 */     this(nameIndex, length, (byte[])null, constantPool);
/*  59 */     if (length > 0) {
/*  60 */       this.bytes = new byte[length];
/*  61 */       input.readFully(this.bytes);
/*  62 */       println("Synthetic attribute with length > 0");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Synthetic(Synthetic c) {
/*  71 */     this(c.getNameIndex(), c.getLength(), c.getBytes(), c.getConstantPool());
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
/*  82 */     v.visitSynthetic(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  90 */     Synthetic c = (Synthetic)clone();
/*  91 */     if (this.bytes != null) {
/*  92 */       c.bytes = (byte[])this.bytes.clone();
/*     */     }
/*  94 */     c.setConstantPool(constantPool);
/*  95 */     return c;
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
/* 106 */     super.dump(file);
/* 107 */     if (getLength() > 0) {
/* 108 */       file.write(this.bytes, 0, getLength());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getBytes() {
/* 116 */     return this.bytes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBytes(byte[] bytes) {
/* 123 */     this.bytes = bytes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 131 */     StringBuilder buf = new StringBuilder("Synthetic");
/* 132 */     if (getLength() > 0) {
/* 133 */       buf.append(" ").append(Utility.toHexString(this.bytes));
/*     */     }
/* 135 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Synthetic.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */