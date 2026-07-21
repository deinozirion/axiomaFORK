/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ import java.util.Iterator;
/*     */ import java.util.stream.Stream;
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
/*     */ public final class LineNumberTable
/*     */   extends Attribute
/*     */   implements Iterable<LineNumber>
/*     */ {
/*     */   private static final int MAX_LINE_LENGTH = 72;
/*     */   private LineNumber[] lineNumberTable;
/*     */   
/*     */   LineNumberTable(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  50 */     this(nameIndex, length, (LineNumber[])null, constantPool);
/*  51 */     int lineNumberTableLength = input.readUnsignedShort();
/*  52 */     this.lineNumberTable = new LineNumber[lineNumberTableLength];
/*  53 */     for (int i = 0; i < lineNumberTableLength; i++) {
/*  54 */       this.lineNumberTable[i] = new LineNumber(input);
/*     */     }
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
/*     */   public LineNumberTable(int nameIndex, int length, LineNumber[] lineNumberTable, ConstantPool constantPool) {
/*  68 */     super((byte)4, nameIndex, length, constantPool);
/*  69 */     this.lineNumberTable = lineNumberTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LineNumberTable(LineNumberTable c) {
/*  77 */     this(c.getNameIndex(), c.getLength(), c.getLineNumberTable(), c.getConstantPool());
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
/*  88 */     v.visitLineNumberTable(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  98 */     LineNumberTable c = (LineNumberTable)clone();
/*  99 */     c.lineNumberTable = new LineNumber[this.lineNumberTable.length];
/* 100 */     Arrays.setAll(c.lineNumberTable, i -> this.lineNumberTable[i].copy());
/* 101 */     c.setConstantPool(constantPool);
/* 102 */     return c;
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
/* 113 */     super.dump(file);
/* 114 */     file.writeShort(this.lineNumberTable.length);
/* 115 */     for (LineNumber lineNumber : this.lineNumberTable) {
/* 116 */       lineNumber.dump(file);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LineNumber[] getLineNumberTable() {
/* 124 */     return this.lineNumberTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSourceLine(int pos) {
/* 134 */     int l = 0;
/* 135 */     int r = this.lineNumberTable.length - 1;
/* 136 */     if (r < 0) {
/* 137 */       return -1;
/*     */     }
/* 139 */     int minIndex = -1;
/* 140 */     int min = -1;
/*     */ 
/*     */ 
/*     */     
/*     */     do {
/* 145 */       int i = l + r >>> 1;
/* 146 */       int j = this.lineNumberTable[i].getStartPC();
/* 147 */       if (j == pos) {
/* 148 */         return this.lineNumberTable[i].getLineNumber();
/*     */       }
/* 150 */       if (pos < j) {
/* 151 */         r = i - 1;
/*     */       } else {
/* 153 */         l = i + 1;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 159 */       if (j >= pos || j <= min)
/* 160 */         continue;  min = j;
/* 161 */       minIndex = i;
/*     */     }
/* 163 */     while (l <= r);
/*     */ 
/*     */ 
/*     */     
/* 167 */     if (minIndex < 0) {
/* 168 */       return -1;
/*     */     }
/* 170 */     return this.lineNumberTable[minIndex].getLineNumber();
/*     */   }
/*     */   
/*     */   public int getTableLength() {
/* 174 */     return (this.lineNumberTable == null) ? 0 : this.lineNumberTable.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<LineNumber> iterator() {
/* 179 */     return Stream.<LineNumber>of(this.lineNumberTable).iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLineNumberTable(LineNumber[] lineNumberTable) {
/* 186 */     this.lineNumberTable = lineNumberTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 194 */     StringBuilder buf = new StringBuilder();
/* 195 */     StringBuilder line = new StringBuilder();
/* 196 */     String newLine = System.getProperty("line.separator", "\n");
/* 197 */     for (int i = 0; i < this.lineNumberTable.length; i++) {
/* 198 */       line.append(this.lineNumberTable[i].toString());
/* 199 */       if (i < this.lineNumberTable.length - 1) {
/* 200 */         line.append(", ");
/*     */       }
/* 202 */       if (line.length() > 72 && i < this.lineNumberTable.length - 1) {
/* 203 */         line.append(newLine);
/* 204 */         buf.append(line);
/* 205 */         line.setLength(0);
/*     */       } 
/*     */     } 
/* 208 */     buf.append(line);
/* 209 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\LineNumberTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */