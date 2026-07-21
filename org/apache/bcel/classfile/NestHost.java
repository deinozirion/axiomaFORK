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
/*     */ public final class NestHost
/*     */   extends Attribute
/*     */ {
/*     */   private int hostClassIndex;
/*     */   
/*     */   NestHost(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  46 */     this(nameIndex, length, 0, constantPool);
/*  47 */     this.hostClassIndex = input.readUnsignedShort();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestHost(int nameIndex, int length, int hostClassIndex, ConstantPool constantPool) {
/*  57 */     super((byte)26, nameIndex, length, constantPool);
/*  58 */     this.hostClassIndex = hostClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestHost(NestHost c) {
/*  66 */     this(c.getNameIndex(), c.getLength(), c.getHostClassIndex(), c.getConstantPool());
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
/*  77 */     v.visitNestHost(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  85 */     NestHost c = (NestHost)clone();
/*  86 */     c.setConstantPool(constantPool);
/*  87 */     return c;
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
/*  99 */     file.writeShort(this.hostClassIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHostClassIndex() {
/* 106 */     return this.hostClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHostClassIndex(int hostClassIndex) {
/* 113 */     this.hostClassIndex = hostClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 121 */     StringBuilder buf = new StringBuilder();
/* 122 */     buf.append("NestHost: ");
/* 123 */     String className = getConstantPool().getConstantString(this.hostClassIndex, (byte)7);
/* 124 */     buf.append(Utility.compactClassName(className, false));
/* 125 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\NestHost.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */