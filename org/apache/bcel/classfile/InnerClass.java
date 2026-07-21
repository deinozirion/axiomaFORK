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
/*     */ public final class InnerClass
/*     */   implements Cloneable, Node
/*     */ {
/*     */   private int innerClassIndex;
/*     */   private int outerClassIndex;
/*     */   private int innerNameIndex;
/*     */   private int innerAccessFlags;
/*     */   
/*     */   InnerClass(DataInput file) throws IOException {
/*  45 */     this(file.readUnsignedShort(), file.readUnsignedShort(), file.readUnsignedShort(), file.readUnsignedShort());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InnerClass(InnerClass c) {
/*  52 */     this(c.getInnerClassIndex(), c.getOuterClassIndex(), c.getInnerNameIndex(), c.getInnerAccessFlags());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InnerClass(int innerClassIndex, int outerClassIndex, int innerNameIndex, int innerAccessFlags) {
/*  62 */     this.innerClassIndex = innerClassIndex;
/*  63 */     this.outerClassIndex = outerClassIndex;
/*  64 */     this.innerNameIndex = innerNameIndex;
/*  65 */     this.innerAccessFlags = innerAccessFlags;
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
/*  76 */     v.visitInnerClass(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InnerClass copy() {
/*     */     try {
/*  84 */       return (InnerClass)clone();
/*  85 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/*  88 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/*  98 */     file.writeShort(this.innerClassIndex);
/*  99 */     file.writeShort(this.outerClassIndex);
/* 100 */     file.writeShort(this.innerNameIndex);
/* 101 */     file.writeShort(this.innerAccessFlags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getInnerAccessFlags() {
/* 108 */     return this.innerAccessFlags;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getInnerClassIndex() {
/* 115 */     return this.innerClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getInnerNameIndex() {
/* 122 */     return this.innerNameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getOuterClassIndex() {
/* 129 */     return this.outerClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInnerAccessFlags(int innerAccessFlags) {
/* 136 */     this.innerAccessFlags = innerAccessFlags;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInnerClassIndex(int innerClassIndex) {
/* 143 */     this.innerClassIndex = innerClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInnerNameIndex(int innerNameIndex) {
/* 150 */     this.innerNameIndex = innerNameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOuterClassIndex(int outerClassIndex) {
/* 157 */     this.outerClassIndex = outerClassIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 165 */     return "InnerClass(" + this.innerClassIndex + ", " + this.outerClassIndex + ", " + this.innerNameIndex + ", " + this.innerAccessFlags + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool constantPool) {
/* 174 */     String outerClassName, innerName, innerClassName = constantPool.getConstantString(this.innerClassIndex, (byte)7);
/* 175 */     innerClassName = Utility.compactClassName(innerClassName, false);
/* 176 */     if (this.outerClassIndex != 0) {
/* 177 */       outerClassName = constantPool.getConstantString(this.outerClassIndex, (byte)7);
/* 178 */       outerClassName = " of class " + Utility.compactClassName(outerClassName, false);
/*     */     } else {
/* 180 */       outerClassName = "";
/*     */     } 
/* 182 */     if (this.innerNameIndex != 0) {
/* 183 */       innerName = constantPool.getConstantUtf8(this.innerNameIndex).getBytes();
/*     */     } else {
/* 185 */       innerName = "(anonymous)";
/*     */     } 
/* 187 */     String access = Utility.accessToString(this.innerAccessFlags, true);
/* 188 */     access = access.isEmpty() ? "" : (access + " ");
/* 189 */     return "  " + access + innerName + "=class " + innerClassName + outerClassName;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\InnerClass.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */