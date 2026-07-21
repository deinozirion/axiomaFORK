/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ import org.apache.commons.lang3.ArrayUtils;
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
/*     */ public final class ExceptionTable
/*     */   extends Attribute
/*     */ {
/*     */   private int[] exceptionIndexTable;
/*     */   
/*     */   public ExceptionTable(ExceptionTable c) {
/*  45 */     this(c.getNameIndex(), c.getLength(), c.getExceptionIndexTable(), c.getConstantPool());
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
/*     */   ExceptionTable(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  58 */     this(nameIndex, length, (int[])null, constantPool);
/*  59 */     int exceptionCount = input.readUnsignedShort();
/*  60 */     this.exceptionIndexTable = new int[exceptionCount];
/*  61 */     for (int i = 0; i < exceptionCount; i++) {
/*  62 */       this.exceptionIndexTable[i] = input.readUnsignedShort();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExceptionTable(int nameIndex, int length, int[] exceptionIndexTable, ConstantPool constantPool) {
/*  73 */     super((byte)3, nameIndex, length, constantPool);
/*  74 */     this.exceptionIndexTable = (exceptionIndexTable != null) ? exceptionIndexTable : ArrayUtils.EMPTY_INT_ARRAY;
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
/*  85 */     v.visitExceptionTable(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  93 */     ExceptionTable c = (ExceptionTable)clone();
/*  94 */     if (this.exceptionIndexTable != null) {
/*  95 */       c.exceptionIndexTable = (int[])this.exceptionIndexTable.clone();
/*     */     }
/*  97 */     c.setConstantPool(constantPool);
/*  98 */     return c;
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
/* 109 */     super.dump(file);
/* 110 */     file.writeShort(this.exceptionIndexTable.length);
/* 111 */     for (int index : this.exceptionIndexTable) {
/* 112 */       file.writeShort(index);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getExceptionIndexTable() {
/* 120 */     return this.exceptionIndexTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getExceptionNames() {
/* 127 */     String[] names = new String[this.exceptionIndexTable.length];
/* 128 */     Arrays.setAll(names, i -> Utility.pathToPackage(getConstantPool().getConstantString(this.exceptionIndexTable[i], (byte)7)));
/* 129 */     return names;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumberOfExceptions() {
/* 136 */     return (this.exceptionIndexTable == null) ? 0 : this.exceptionIndexTable.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setExceptionIndexTable(int[] exceptionIndexTable) {
/* 144 */     this.exceptionIndexTable = (exceptionIndexTable != null) ? exceptionIndexTable : ArrayUtils.EMPTY_INT_ARRAY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 152 */     StringBuilder buf = new StringBuilder();
/*     */     
/* 154 */     buf.append("Exceptions: ");
/* 155 */     for (int i = 0; i < this.exceptionIndexTable.length; i++) {
/* 156 */       String str = getConstantPool().getConstantString(this.exceptionIndexTable[i], (byte)7);
/* 157 */       buf.append(Utility.compactClassName(str, false));
/* 158 */       if (i < this.exceptionIndexTable.length - 1) {
/* 159 */         buf.append(", ");
/*     */       }
/*     */     } 
/* 162 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ExceptionTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */