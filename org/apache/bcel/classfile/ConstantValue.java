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
/*     */ public final class ConstantValue
/*     */   extends Attribute
/*     */ {
/*     */   private int constantValueIndex;
/*     */   
/*     */   public ConstantValue(ConstantValue c) {
/*  40 */     this(c.getNameIndex(), c.getLength(), c.getConstantValueIndex(), c.getConstantPool());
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
/*     */   ConstantValue(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  53 */     this(nameIndex, length, input.readUnsignedShort(), constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantValue(int nameIndex, int length, int constantValueIndex, ConstantPool constantPool) {
/*  63 */     super((byte)1, nameIndex, length, constantPool);
/*  64 */     this.constantValueIndex = constantValueIndex;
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
/*  75 */     v.visitConstantValue(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  83 */     ConstantValue c = (ConstantValue)clone();
/*  84 */     c.setConstantPool(constantPool);
/*  85 */     return c;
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
/*  96 */     super.dump(file);
/*  97 */     file.writeShort(this.constantValueIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getConstantValueIndex() {
/* 104 */     return this.constantValueIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setConstantValueIndex(int constantValueIndex) {
/* 111 */     this.constantValueIndex = constantValueIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*     */     String buf;
/*     */     int i;
/* 119 */     Constant c = getConstantPool().getConstant(this.constantValueIndex);
/*     */ 
/*     */ 
/*     */     
/* 123 */     switch (c.getTag()) {
/*     */       case 5:
/* 125 */         buf = String.valueOf(((ConstantLong)c).getBytes());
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
/* 144 */         return buf;case 4: buf = String.valueOf(((ConstantFloat)c).getBytes()); return buf;case 6: buf = String.valueOf(((ConstantDouble)c).getBytes()); return buf;case 3: buf = String.valueOf(((ConstantInteger)c).getBytes()); return buf;case 8: i = ((ConstantString)c).getStringIndex(); c = getConstantPool().getConstantUtf8(i); buf = "\"" + Utility.convertString(((ConstantUtf8)c).getBytes()) + "\""; return buf;
/*     */     } 
/*     */     throw new IllegalStateException("Type of ConstValue invalid: " + c);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ConstantValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */