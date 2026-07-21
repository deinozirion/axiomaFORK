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
/*     */ public final class ConstantPackage
/*     */   extends Constant
/*     */   implements ConstantObject
/*     */ {
/*     */   private int nameIndex;
/*     */   
/*     */   public ConstantPackage(ConstantPackage c) {
/*  43 */     this(c.getNameIndex());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   ConstantPackage(DataInput file) throws IOException {
/*  53 */     this(file.readUnsignedShort());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPackage(int nameIndex) {
/*  60 */     super((byte)20);
/*  61 */     this.nameIndex = nameIndex;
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
/*  72 */     v.visitConstantPackage(this);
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
/*  83 */     file.writeByte(getTag());
/*  84 */     file.writeShort(this.nameIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBytes(ConstantPool cp) {
/*  91 */     return (String)getConstantValue(cp);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getConstantValue(ConstantPool cp) {
/*  99 */     return cp.getConstantUtf8(this.nameIndex).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNameIndex() {
/* 106 */     return this.nameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNameIndex(int nameIndex) {
/* 113 */     this.nameIndex = nameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 121 */     return super.toString() + "(nameIndex = " + this.nameIndex + ")";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantPackage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */