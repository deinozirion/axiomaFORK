/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.Constants;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class LocalVariable
/*     */   implements Cloneable, Node, Constants
/*     */ {
/*     */   private int startPc;
/*     */   private int length;
/*     */   private int nameIndex;
/*     */   private int signatureIndex;
/*     */   private int index;
/*     */   private ConstantPool constantPool;
/*     */   private int origIndex;
/*     */   
/*     */   LocalVariable(DataInput file, ConstantPool constantPool) throws IOException {
/*  58 */     this(file.readUnsignedShort(), file.readUnsignedShort(), file.readUnsignedShort(), file.readUnsignedShort(), file.readUnsignedShort(), constantPool);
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
/*     */   public LocalVariable(int startPc, int length, int nameIndex, int signatureIndex, int index, ConstantPool constantPool) {
/*  70 */     this.startPc = startPc;
/*  71 */     this.length = length;
/*  72 */     this.nameIndex = nameIndex;
/*  73 */     this.signatureIndex = signatureIndex;
/*  74 */     this.index = index;
/*  75 */     this.constantPool = constantPool;
/*  76 */     this.origIndex = index;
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
/*     */   
/*     */   public LocalVariable(int startPc, int length, int nameIndex, int signatureIndex, int index, ConstantPool constantPool, int origIndex) {
/*  90 */     this.startPc = startPc;
/*  91 */     this.length = length;
/*  92 */     this.nameIndex = nameIndex;
/*  93 */     this.signatureIndex = signatureIndex;
/*  94 */     this.index = index;
/*  95 */     this.constantPool = constantPool;
/*  96 */     this.origIndex = origIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LocalVariable(LocalVariable localVariable) {
/* 106 */     this(localVariable.getStartPC(), localVariable.getLength(), localVariable.getNameIndex(), localVariable.getSignatureIndex(), localVariable.getIndex(), localVariable
/* 107 */         .getConstantPool());
/* 108 */     this.origIndex = localVariable.getOrigIndex();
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
/* 119 */     v.visitLocalVariable(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LocalVariable copy() {
/*     */     try {
/* 127 */       return (LocalVariable)clone();
/* 128 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/* 131 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream dataOutputStream) throws IOException {
/* 142 */     dataOutputStream.writeShort(this.startPc);
/* 143 */     dataOutputStream.writeShort(this.length);
/* 144 */     dataOutputStream.writeShort(this.nameIndex);
/* 145 */     dataOutputStream.writeShort(this.signatureIndex);
/* 146 */     dataOutputStream.writeShort(this.index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool getConstantPool() {
/* 153 */     return this.constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIndex() {
/* 160 */     return this.index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLength() {
/* 167 */     return this.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 174 */     return this.constantPool.getConstantUtf8(this.nameIndex).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNameIndex() {
/* 181 */     return this.nameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getOrigIndex() {
/* 188 */     return this.origIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSignature() {
/* 195 */     return this.constantPool.getConstantUtf8(this.signatureIndex).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSignatureIndex() {
/* 202 */     return this.signatureIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStartPC() {
/* 209 */     return this.startPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setConstantPool(ConstantPool constantPool) {
/* 216 */     this.constantPool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIndex(int index) {
/* 223 */     this.index = index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLength(int length) {
/* 230 */     this.length = length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNameIndex(int nameIndex) {
/* 237 */     this.nameIndex = nameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSignatureIndex(int signatureIndex) {
/* 244 */     this.signatureIndex = signatureIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStartPC(int startPc) {
/* 251 */     this.startPc = startPc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 259 */     return toStringShared(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   String toStringShared(boolean typeTable) {
/* 266 */     String name = getName();
/* 267 */     String signature = Utility.signatureToString(getSignature(), false);
/* 268 */     String label = "LocalVariable" + (typeTable ? "Types" : "");
/* 269 */     return label + "(startPc = " + this.startPc + ", length = " + this.length + ", index = " + this.index + ":" + signature + " " + name + ")";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\LocalVariable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */