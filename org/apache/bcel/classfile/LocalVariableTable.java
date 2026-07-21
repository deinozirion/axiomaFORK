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
/*     */ public class LocalVariableTable
/*     */   extends Attribute
/*     */   implements Iterable<LocalVariable>
/*     */ {
/*     */   private LocalVariable[] localVariableTable;
/*     */   
/*     */   LocalVariableTable(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  49 */     this(nameIndex, length, (LocalVariable[])null, constantPool);
/*  50 */     int localVariableTableLength = input.readUnsignedShort();
/*  51 */     this.localVariableTable = new LocalVariable[localVariableTableLength];
/*  52 */     for (int i = 0; i < localVariableTableLength; i++) {
/*  53 */       this.localVariableTable[i] = new LocalVariable(input, constantPool);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LocalVariableTable(int nameIndex, int length, LocalVariable[] localVariableTable, ConstantPool constantPool) {
/*  64 */     super((byte)5, nameIndex, length, constantPool);
/*  65 */     this.localVariableTable = localVariableTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LocalVariableTable(LocalVariableTable c) {
/*  73 */     this(c.getNameIndex(), c.getLength(), c.getLocalVariableTable(), c.getConstantPool());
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
/*  84 */     v.visitLocalVariableTable(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  92 */     LocalVariableTable c = (LocalVariableTable)clone();
/*  93 */     c.localVariableTable = new LocalVariable[this.localVariableTable.length];
/*  94 */     Arrays.setAll(c.localVariableTable, i -> this.localVariableTable[i].copy());
/*  95 */     c.setConstantPool(constantPool);
/*  96 */     return c;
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
/* 107 */     super.dump(file);
/* 108 */     file.writeShort(this.localVariableTable.length);
/* 109 */     for (LocalVariable variable : this.localVariableTable) {
/* 110 */       variable.dump(file);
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
/*     */   @java.lang.Deprecated
/*     */   public final LocalVariable getLocalVariable(int index) {
/* 125 */     for (LocalVariable variable : this.localVariableTable) {
/* 126 */       if (variable.getIndex() == index) {
/* 127 */         return variable;
/*     */       }
/*     */     } 
/* 130 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final LocalVariable getLocalVariable(int index, int pc) {
/* 141 */     for (LocalVariable variable : this.localVariableTable) {
/* 142 */       if (variable.getIndex() == index) {
/* 143 */         int startPc = variable.getStartPC();
/* 144 */         int endPc = startPc + variable.getLength();
/* 145 */         if (pc >= startPc && pc <= endPc) {
/* 146 */           return variable;
/*     */         }
/*     */       } 
/*     */     } 
/* 150 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final LocalVariable[] getLocalVariableTable() {
/* 157 */     return this.localVariableTable;
/*     */   }
/*     */   
/*     */   public final int getTableLength() {
/* 161 */     return (this.localVariableTable == null) ? 0 : this.localVariableTable.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<LocalVariable> iterator() {
/* 166 */     return Stream.<LocalVariable>of(this.localVariableTable).iterator();
/*     */   }
/*     */   
/*     */   public final void setLocalVariableTable(LocalVariable[] localVariableTable) {
/* 170 */     this.localVariableTable = localVariableTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String toString() {
/* 178 */     StringBuilder buf = new StringBuilder();
/* 179 */     for (int i = 0; i < this.localVariableTable.length; i++) {
/* 180 */       buf.append(this.localVariableTable[i]);
/* 181 */       if (i < this.localVariableTable.length - 1) {
/* 182 */         buf.append('\n');
/*     */       }
/*     */     } 
/* 185 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\LocalVariableTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */