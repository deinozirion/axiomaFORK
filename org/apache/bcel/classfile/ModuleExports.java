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
/*     */ public final class ModuleExports
/*     */   implements Cloneable, Node
/*     */ {
/*     */   private final int exportsIndex;
/*     */   private final int exportsFlags;
/*     */   private final int exportsToCount;
/*     */   private final int[] exportsToIndex;
/*     */   
/*     */   ModuleExports(DataInput file) throws IOException {
/*  47 */     this.exportsIndex = file.readUnsignedShort();
/*  48 */     this.exportsFlags = file.readUnsignedShort();
/*  49 */     this.exportsToCount = file.readUnsignedShort();
/*  50 */     this.exportsToIndex = new int[this.exportsToCount];
/*  51 */     for (int i = 0; i < this.exportsToCount; i++) {
/*  52 */       this.exportsToIndex[i] = file.readUnsignedShort();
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
/*     */   public void accept(Visitor v) {
/*  64 */     v.visitModuleExports(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleExports copy() {
/*     */     try {
/*  74 */       return (ModuleExports)clone();
/*  75 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/*  78 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/*  88 */     file.writeShort(this.exportsIndex);
/*  89 */     file.writeShort(this.exportsFlags);
/*  90 */     file.writeShort(this.exportsToCount);
/*  91 */     for (int entry : this.exportsToIndex) {
/*  92 */       file.writeShort(entry);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 101 */     return "exports(" + this.exportsIndex + ", " + this.exportsFlags + ", " + this.exportsToCount + ", ...)";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool constantPool) {
/* 108 */     StringBuilder buf = new StringBuilder();
/* 109 */     String packageName = constantPool.constantToString(this.exportsIndex, (byte)20);
/* 110 */     buf.append(Utility.compactClassName(packageName, false));
/* 111 */     buf.append(", ").append(String.format("%04x", new Object[] { Integer.valueOf(this.exportsFlags) }));
/* 112 */     buf.append(", to(").append(this.exportsToCount).append("):\n");
/* 113 */     for (int index : this.exportsToIndex) {
/* 114 */       String moduleName = constantPool.getConstantString(index, (byte)19);
/* 115 */       buf.append("      ").append(Utility.compactClassName(moduleName, false)).append("\n");
/*     */     } 
/* 117 */     return buf.substring(0, buf.length() - 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ModuleExports.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */