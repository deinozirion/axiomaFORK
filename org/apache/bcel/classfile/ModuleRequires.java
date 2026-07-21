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
/*     */ public final class ModuleRequires
/*     */   implements Cloneable, Node
/*     */ {
/*     */   private final int requiresIndex;
/*     */   private final int requiresFlags;
/*     */   private final int requiresVersionIndex;
/*     */   
/*     */   ModuleRequires(DataInput file) throws IOException {
/*  46 */     this.requiresIndex = file.readUnsignedShort();
/*  47 */     this.requiresFlags = file.readUnsignedShort();
/*  48 */     this.requiresVersionIndex = file.readUnsignedShort();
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
/*  59 */     v.visitModuleRequires(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleRequires copy() {
/*     */     try {
/*  69 */       return (ModuleRequires)clone();
/*  70 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/*  73 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/*  83 */     file.writeShort(this.requiresIndex);
/*  84 */     file.writeShort(this.requiresFlags);
/*  85 */     file.writeShort(this.requiresVersionIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  93 */     return "requires(" + this.requiresIndex + ", " + String.format("%04x", new Object[] { Integer.valueOf(this.requiresFlags) }) + ", " + this.requiresVersionIndex + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(ConstantPool constantPool) {
/* 100 */     StringBuilder buf = new StringBuilder();
/* 101 */     String moduleName = constantPool.constantToString(this.requiresIndex, (byte)19);
/* 102 */     buf.append(Utility.compactClassName(moduleName, false));
/* 103 */     buf.append(", ").append(String.format("%04x", new Object[] { Integer.valueOf(this.requiresFlags) }));
/* 104 */     String version = (this.requiresVersionIndex == 0) ? "0" : constantPool.getConstantString(this.requiresVersionIndex, (byte)1);
/* 105 */     buf.append(", ").append(version);
/* 106 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ModuleRequires.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */