/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class StackMap
/*     */   extends Attribute
/*     */ {
/*     */   private StackMapEntry[] table;
/*     */   
/*     */   StackMap(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  50 */     this(nameIndex, length, (StackMapEntry[])null, constantPool);
/*  51 */     int mapLength = input.readUnsignedShort();
/*  52 */     this.table = new StackMapEntry[mapLength];
/*  53 */     for (int i = 0; i < mapLength; i++) {
/*  54 */       this.table[i] = new StackMapEntry(input, constantPool);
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
/*     */   public StackMap(int nameIndex, int length, StackMapEntry[] map, ConstantPool constantPool) {
/*  68 */     super((byte)11, nameIndex, length, constantPool);
/*  69 */     this.table = map;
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
/*  80 */     v.visitStackMap(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  88 */     StackMap c = (StackMap)clone();
/*  89 */     c.table = new StackMapEntry[this.table.length];
/*  90 */     Arrays.setAll(c.table, i -> this.table[i].copy());
/*  91 */     c.setConstantPool(constantPool);
/*  92 */     return c;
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
/* 103 */     super.dump(file);
/* 104 */     file.writeShort(this.table.length);
/* 105 */     for (StackMapEntry entry : this.table) {
/* 106 */       entry.dump(file);
/*     */     }
/*     */   }
/*     */   
/*     */   public int getMapLength() {
/* 111 */     return (this.table == null) ? 0 : this.table.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StackMapEntry[] getStackMap() {
/* 118 */     return this.table;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStackMap(StackMapEntry[] table) {
/* 125 */     this.table = table;
/* 126 */     int len = 2;
/* 127 */     for (StackMapEntry element : table) {
/* 128 */       len += element.getMapEntrySize();
/*     */     }
/* 130 */     setLength(len);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 138 */     StringBuilder buf = new StringBuilder("StackMap(");
/* 139 */     int runningOffset = -1;
/* 140 */     for (int i = 0; i < this.table.length; i++) {
/* 141 */       runningOffset = this.table[i].getByteCodeOffset() + runningOffset + 1;
/* 142 */       buf.append(String.format("%n@%03d %s", new Object[] { Integer.valueOf(runningOffset), this.table[i] }));
/* 143 */       if (i < this.table.length - 1) {
/* 144 */         buf.append(", ");
/*     */       }
/*     */     } 
/* 147 */     buf.append(')');
/* 148 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\StackMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */