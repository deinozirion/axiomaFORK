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
/*     */ public final class ModuleOpens
/*     */   implements Cloneable, Node
/*     */ {
/*     */   private final int opensIndex;
/*     */   private final int opensFlags;
/*     */   private final int opensToCount;
/*     */   private final int[] opensToIndex;
/*     */   
/*     */   ModuleOpens(DataInput file) throws IOException {
/*  47 */     this.opensIndex = file.readUnsignedShort();
/*  48 */     this.opensFlags = file.readUnsignedShort();
/*  49 */     this.opensToCount = file.readUnsignedShort();
/*  50 */     this.opensToIndex = new int[this.opensToCount];
/*  51 */     for (int i = 0; i < this.opensToCount; i++) {
/*  52 */       this.opensToIndex[i] = file.readUnsignedShort();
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
/*  64 */     v.visitModuleOpens(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleOpens copy() {
/*     */     try {
/*  74 */       return (ModuleOpens)clone();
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
/*  88 */     file.writeShort(this.opensIndex);
/*  89 */     file.writeShort(this.opensFlags);
/*  90 */     file.writeShort(this.opensToCount);
/*  91 */     for (int entry : this.opensToIndex) {
/*  92 */       file.writeShort(entry);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 101 */     return "opens(" + this.opensIndex + ", " + this.opensFlags + ", " + this.opensToCount + ", ...)";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool constantPool) {
/* 108 */     StringBuilder buf = new StringBuilder();
/* 109 */     String packageName = constantPool.constantToString(this.opensIndex, (byte)20);
/* 110 */     buf.append(Utility.compactClassName(packageName, false));
/* 111 */     buf.append(", ").append(String.format("%04x", new Object[] { Integer.valueOf(this.opensFlags) }));
/* 112 */     buf.append(", to(").append(this.opensToCount).append("):\n");
/* 113 */     for (int index : this.opensToIndex) {
/* 114 */       String moduleName = constantPool.getConstantString(index, (byte)19);
/* 115 */       buf.append("      ").append(Utility.compactClassName(moduleName, false)).append("\n");
/*     */     } 
/* 117 */     return buf.substring(0, buf.length() - 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ModuleOpens.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */