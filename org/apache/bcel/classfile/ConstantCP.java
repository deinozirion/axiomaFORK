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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ConstantCP
/*     */   extends Constant
/*     */ {
/*     */   @java.lang.Deprecated
/*     */   protected int class_index;
/*     */   @java.lang.Deprecated
/*     */   protected int name_and_type_index;
/*     */   
/*     */   ConstantCP(byte tag, DataInput file) throws IOException {
/*  61 */     this(tag, file.readUnsignedShort(), file.readUnsignedShort());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ConstantCP(byte tag, int classIndex, int nameAndTypeIndex) {
/*  69 */     super(tag);
/*  70 */     this.class_index = classIndex;
/*  71 */     this.name_and_type_index = nameAndTypeIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantCP(ConstantCP c) {
/*  78 */     this(c.getTag(), c.getClassIndex(), c.getNameAndTypeIndex());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void dump(DataOutputStream file) throws IOException {
/*  89 */     file.writeByte(getTag());
/*  90 */     file.writeShort(this.class_index);
/*  91 */     file.writeShort(this.name_and_type_index);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClass(ConstantPool cp) {
/*  98 */     return cp.constantToString(this.class_index, (byte)7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getClassIndex() {
/* 105 */     return this.class_index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNameAndTypeIndex() {
/* 112 */     return this.name_and_type_index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setClassIndex(int classIndex) {
/* 119 */     this.class_index = classIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setNameAndTypeIndex(int nameAndTypeIndex) {
/* 126 */     this.name_and_type_index = nameAndTypeIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 136 */     return super.toString() + "(class_index = " + this.class_index + ", name_and_type_index = " + this.name_and_type_index + ")";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantCP.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */