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
/*     */ public class LocalVariableTypeTable
/*     */   extends Attribute
/*     */   implements Iterable<LocalVariable>
/*     */ {
/*     */   private LocalVariable[] localVariableTypeTable;
/*     */   
/*     */   LocalVariableTypeTable(int nameIdx, int len, DataInput input, ConstantPool cpool) throws IOException {
/*  65 */     this(nameIdx, len, (LocalVariable[])null, cpool);
/*     */     
/*  67 */     int localVariableTypeTableLength = input.readUnsignedShort();
/*  68 */     this.localVariableTypeTable = new LocalVariable[localVariableTypeTableLength];
/*     */     
/*  70 */     for (int i = 0; i < localVariableTypeTableLength; i++) {
/*  71 */       this.localVariableTypeTable[i] = new LocalVariable(input, cpool);
/*     */     }
/*     */   }
/*     */   
/*     */   public LocalVariableTypeTable(int nameIndex, int length, LocalVariable[] localVariableTable, ConstantPool constantPool) {
/*  76 */     super((byte)17, nameIndex, length, constantPool);
/*  77 */     this.localVariableTypeTable = localVariableTable;
/*     */   }
/*     */   
/*     */   public LocalVariableTypeTable(LocalVariableTypeTable c) {
/*  81 */     this(c.getNameIndex(), c.getLength(), c.getLocalVariableTypeTable(), c.getConstantPool());
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/*  86 */     v.visitLocalVariableTypeTable(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  94 */     LocalVariableTypeTable c = (LocalVariableTypeTable)clone();
/*     */     
/*  96 */     c.localVariableTypeTable = new LocalVariable[this.localVariableTypeTable.length];
/*  97 */     Arrays.setAll(c.localVariableTypeTable, i -> this.localVariableTypeTable[i].copy());
/*  98 */     c.setConstantPool(constantPool);
/*  99 */     return c;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void dump(DataOutputStream file) throws IOException {
/* 104 */     super.dump(file);
/* 105 */     file.writeShort(this.localVariableTypeTable.length);
/* 106 */     for (LocalVariable variable : this.localVariableTypeTable) {
/* 107 */       variable.dump(file);
/*     */     }
/*     */   }
/*     */   
/*     */   public final LocalVariable getLocalVariable(int index) {
/* 112 */     for (LocalVariable variable : this.localVariableTypeTable) {
/* 113 */       if (variable.getIndex() == index) {
/* 114 */         return variable;
/*     */       }
/*     */     } 
/*     */     
/* 118 */     return null;
/*     */   }
/*     */   
/*     */   public final LocalVariable[] getLocalVariableTypeTable() {
/* 122 */     return this.localVariableTypeTable;
/*     */   }
/*     */   
/*     */   public final int getTableLength() {
/* 126 */     return (this.localVariableTypeTable == null) ? 0 : this.localVariableTypeTable.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<LocalVariable> iterator() {
/* 131 */     return Stream.<LocalVariable>of(this.localVariableTypeTable).iterator();
/*     */   }
/*     */   
/*     */   public final void setLocalVariableTable(LocalVariable[] localVariableTable) {
/* 135 */     this.localVariableTypeTable = localVariableTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String toString() {
/* 143 */     StringBuilder buf = new StringBuilder();
/*     */     
/* 145 */     for (int i = 0; i < this.localVariableTypeTable.length; i++) {
/* 146 */       buf.append(this.localVariableTypeTable[i].toStringShared(true));
/*     */       
/* 148 */       if (i < this.localVariableTypeTable.length - 1) {
/* 149 */         buf.append('\n');
/*     */       }
/*     */     } 
/*     */     
/* 153 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\LocalVariableTypeTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */