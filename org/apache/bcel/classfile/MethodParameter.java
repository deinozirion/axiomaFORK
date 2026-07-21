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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MethodParameter
/*     */   implements Cloneable
/*     */ {
/*     */   private int nameIndex;
/*     */   private int accessFlags;
/*     */   
/*     */   public MethodParameter() {}
/*     */   
/*     */   MethodParameter(DataInput input) throws IOException {
/*  52 */     this.nameIndex = input.readUnsignedShort();
/*  53 */     this.accessFlags = input.readUnsignedShort();
/*     */   }
/*     */   
/*     */   public void accept(Visitor v) {
/*  57 */     v.visitMethodParameter(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MethodParameter copy() {
/*     */     try {
/*  65 */       return (MethodParameter)clone();
/*  66 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/*  69 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void dump(DataOutputStream file) throws IOException {
/*  79 */     file.writeShort(this.nameIndex);
/*  80 */     file.writeShort(this.accessFlags);
/*     */   }
/*     */   
/*     */   public int getAccessFlags() {
/*  84 */     return this.accessFlags;
/*     */   }
/*     */   
/*     */   public int getNameIndex() {
/*  88 */     return this.nameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getParameterName(ConstantPool constantPool) {
/*  95 */     if (this.nameIndex == 0) {
/*  96 */       return null;
/*     */     }
/*  98 */     return constantPool.getConstantUtf8(this.nameIndex).getBytes();
/*     */   }
/*     */   
/*     */   public boolean isFinal() {
/* 102 */     return ((this.accessFlags & 0x10) != 0);
/*     */   }
/*     */   
/*     */   public boolean isMandated() {
/* 106 */     return ((this.accessFlags & 0xFFFF8000) != 0);
/*     */   }
/*     */   
/*     */   public boolean isSynthetic() {
/* 110 */     return ((this.accessFlags & 0x1000) != 0);
/*     */   }
/*     */   
/*     */   public void setAccessFlags(int accessFlags) {
/* 114 */     this.accessFlags = accessFlags;
/*     */   }
/*     */   
/*     */   public void setNameIndex(int nameIndex) {
/* 118 */     this.nameIndex = nameIndex;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\MethodParameter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */