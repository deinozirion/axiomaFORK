/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.ExceptionConst;
/*     */ import org.apache.bcel.classfile.Constant;
/*     */ import org.apache.bcel.classfile.ConstantClass;
/*     */ import org.apache.bcel.classfile.ConstantFloat;
/*     */ import org.apache.bcel.classfile.ConstantInteger;
/*     */ import org.apache.bcel.classfile.ConstantString;
/*     */ import org.apache.bcel.classfile.ConstantUtf8;
/*     */ import org.apache.bcel.util.ByteSequence;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LDC
/*     */   extends CPInstruction
/*     */   implements PushInstruction, ExceptionThrower
/*     */ {
/*     */   LDC() {}
/*     */   
/*     */   public LDC(int index) {
/*  41 */     super((short)19, index);
/*  42 */     setSize();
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
/*  53 */     v.visitStackProducer(this);
/*  54 */     v.visitPushInstruction(this);
/*  55 */     v.visitExceptionThrower(this);
/*  56 */     v.visitTypedInstruction(this);
/*  57 */     v.visitCPInstruction(this);
/*  58 */     v.visitLDC(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream out) throws IOException {
/*  68 */     out.writeByte(getOpcode());
/*  69 */     if (getLength() == 2) {
/*  70 */       out.writeByte(getIndex());
/*     */     } else {
/*  72 */       out.writeShort(getIndex());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Class<?>[] getExceptions() {
/*  78 */     return ExceptionConst.createExceptions(ExceptionConst.EXCS.EXCS_STRING_RESOLUTION, new Class[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public Type getType(ConstantPoolGen cpg) {
/*  83 */     switch (cpg.getConstantPool().getConstant(getIndex()).getTag()) {
/*     */       case 8:
/*  85 */         return Type.STRING;
/*     */       case 4:
/*  87 */         return Type.FLOAT;
/*     */       case 3:
/*  89 */         return Type.INT;
/*     */       case 7:
/*  91 */         return Type.CLASS;
/*     */     } 
/*  93 */     throw new IllegalArgumentException("Unknown or invalid constant type at " + getIndex());
/*     */   }
/*     */   
/*     */   public Object getValue(ConstantPoolGen cpg) {
/*     */     int i, nameIndex;
/*  98 */     Constant c = cpg.getConstantPool().getConstant(getIndex());
/*  99 */     switch (c.getTag()) {
/*     */       case 8:
/* 101 */         i = ((ConstantString)c).getStringIndex();
/* 102 */         c = cpg.getConstantPool().getConstant(i);
/* 103 */         return ((ConstantUtf8)c).getBytes();
/*     */       case 4:
/* 105 */         return Float.valueOf(((ConstantFloat)c).getBytes());
/*     */       case 3:
/* 107 */         return Integer.valueOf(((ConstantInteger)c).getBytes());
/*     */       case 7:
/* 109 */         nameIndex = ((ConstantClass)c).getNameIndex();
/* 110 */         c = cpg.getConstantPool().getConstant(nameIndex);
/* 111 */         return new ObjectType(((ConstantUtf8)c).getBytes());
/*     */     } 
/* 113 */     throw new IllegalArgumentException("Unknown or invalid constant type at " + getIndex());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initFromFile(ByteSequence bytes, boolean wide) throws IOException {
/* 122 */     setLength(2);
/* 123 */     super.setIndex(bytes.readUnsignedByte());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setIndex(int index) {
/* 131 */     super.setIndex(index);
/* 132 */     setSize();
/*     */   }
/*     */ 
/*     */   
/*     */   protected final void setSize() {
/* 137 */     if (getIndex() <= 255) {
/* 138 */       setOpcode((short)18);
/* 139 */       setLength(2);
/*     */     } else {
/* 141 */       setOpcode((short)19);
/* 142 */       setLength(3);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\LDC.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */