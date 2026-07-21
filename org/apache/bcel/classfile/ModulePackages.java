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
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ModulePackages
/*     */   extends Attribute
/*     */ {
/*     */   private int[] packageIndexTable;
/*     */   
/*     */   ModulePackages(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  48 */     this(nameIndex, length, (int[])null, constantPool);
/*  49 */     int packageCount = input.readUnsignedShort();
/*  50 */     this.packageIndexTable = new int[packageCount];
/*  51 */     for (int i = 0; i < packageCount; i++) {
/*  52 */       this.packageIndexTable[i] = input.readUnsignedShort();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModulePackages(int nameIndex, int length, int[] packageIndexTable, ConstantPool constantPool) {
/*  63 */     super((byte)23, nameIndex, length, constantPool);
/*  64 */     this.packageIndexTable = (packageIndexTable != null) ? packageIndexTable : ArrayUtils.EMPTY_INT_ARRAY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModulePackages(ModulePackages c) {
/*  72 */     this(c.getNameIndex(), c.getLength(), c.getPackageIndexTable(), c.getConstantPool());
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
/*  83 */     v.visitModulePackages(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  91 */     ModulePackages c = (ModulePackages)clone();
/*  92 */     if (this.packageIndexTable != null) {
/*  93 */       c.packageIndexTable = (int[])this.packageIndexTable.clone();
/*     */     }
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
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 107 */     super.dump(file);
/* 108 */     file.writeShort(this.packageIndexTable.length);
/* 109 */     for (int index : this.packageIndexTable) {
/* 110 */       file.writeShort(index);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumberOfPackages() {
/* 118 */     return (this.packageIndexTable == null) ? 0 : this.packageIndexTable.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getPackageIndexTable() {
/* 125 */     return this.packageIndexTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getPackageNames() {
/* 132 */     String[] names = new String[this.packageIndexTable.length];
/* 133 */     Arrays.setAll(names, i -> Utility.pathToPackage(getConstantPool().getConstantString(this.packageIndexTable[i], (byte)20)));
/* 134 */     return names;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackageIndexTable(int[] packageIndexTable) {
/* 141 */     this.packageIndexTable = (packageIndexTable != null) ? packageIndexTable : ArrayUtils.EMPTY_INT_ARRAY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 149 */     StringBuilder buf = new StringBuilder();
/* 150 */     buf.append("ModulePackages(");
/* 151 */     buf.append(this.packageIndexTable.length);
/* 152 */     buf.append("):\n");
/* 153 */     for (int index : this.packageIndexTable) {
/* 154 */       String packageName = getConstantPool().getConstantString(index, (byte)20);
/* 155 */       buf.append("  ").append(Utility.compactClassName(packageName, false)).append("\n");
/*     */     } 
/* 157 */     return buf.substring(0, buf.length() - 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ModulePackages.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */