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
/*     */ public final class ModuleProvides
/*     */   implements Cloneable, Node
/*     */ {
/*     */   private final int providesIndex;
/*     */   private final int providesWithCount;
/*     */   private final int[] providesWithIndex;
/*     */   
/*     */   ModuleProvides(DataInput file) throws IOException {
/*  46 */     this.providesIndex = file.readUnsignedShort();
/*  47 */     this.providesWithCount = file.readUnsignedShort();
/*  48 */     this.providesWithIndex = new int[this.providesWithCount];
/*  49 */     for (int i = 0; i < this.providesWithCount; i++) {
/*  50 */       this.providesWithIndex[i] = file.readUnsignedShort();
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
/*  62 */     v.visitModuleProvides(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleProvides copy() {
/*     */     try {
/*  72 */       return (ModuleProvides)clone();
/*  73 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/*  76 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/*  86 */     file.writeShort(this.providesIndex);
/*  87 */     file.writeShort(this.providesWithCount);
/*  88 */     for (int entry : this.providesWithIndex) {
/*  89 */       file.writeShort(entry);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  98 */     return "provides(" + this.providesIndex + ", " + this.providesWithCount + ", ...)";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool constantPool) {
/* 105 */     StringBuilder buf = new StringBuilder();
/* 106 */     String interfaceName = constantPool.constantToString(this.providesIndex, (byte)7);
/* 107 */     buf.append(Utility.compactClassName(interfaceName, false));
/* 108 */     buf.append(", with(").append(this.providesWithCount).append("):\n");
/* 109 */     for (int index : this.providesWithIndex) {
/* 110 */       String className = constantPool.getConstantString(index, (byte)7);
/* 111 */       buf.append("      ").append(Utility.compactClassName(className, false)).append("\n");
/*     */     } 
/* 113 */     return buf.substring(0, buf.length() - 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ModuleProvides.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */