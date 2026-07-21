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
/*     */ public final class Module
/*     */   extends Attribute
/*     */ {
/*     */   private final int moduleNameIndex;
/*     */   private final int moduleFlags;
/*     */   private final int moduleVersionIndex;
/*     */   private ModuleRequires[] requiresTable;
/*     */   private ModuleExports[] exportsTable;
/*     */   private ModuleOpens[] opensTable;
/*     */   private final int usesCount;
/*     */   private final int[] usesIndex;
/*     */   private ModuleProvides[] providesTable;
/*     */   
/*     */   Module(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  57 */     super((byte)22, nameIndex, length, constantPool);
/*     */     
/*  59 */     this.moduleNameIndex = input.readUnsignedShort();
/*  60 */     this.moduleFlags = input.readUnsignedShort();
/*  61 */     this.moduleVersionIndex = input.readUnsignedShort();
/*     */     
/*  63 */     int requiresCount = input.readUnsignedShort();
/*  64 */     this.requiresTable = new ModuleRequires[requiresCount];
/*  65 */     for (int i = 0; i < requiresCount; i++) {
/*  66 */       this.requiresTable[i] = new ModuleRequires(input);
/*     */     }
/*     */     
/*  69 */     int exportsCount = input.readUnsignedShort();
/*  70 */     this.exportsTable = new ModuleExports[exportsCount];
/*  71 */     for (int j = 0; j < exportsCount; j++) {
/*  72 */       this.exportsTable[j] = new ModuleExports(input);
/*     */     }
/*     */     
/*  75 */     int opensCount = input.readUnsignedShort();
/*  76 */     this.opensTable = new ModuleOpens[opensCount]; int k;
/*  77 */     for (k = 0; k < opensCount; k++) {
/*  78 */       this.opensTable[k] = new ModuleOpens(input);
/*     */     }
/*     */     
/*  81 */     this.usesCount = input.readUnsignedShort();
/*  82 */     this.usesIndex = new int[this.usesCount];
/*  83 */     for (k = 0; k < this.usesCount; k++) {
/*  84 */       this.usesIndex[k] = input.readUnsignedShort();
/*     */     }
/*     */     
/*  87 */     int providesCount = input.readUnsignedShort();
/*  88 */     this.providesTable = new ModuleProvides[providesCount];
/*  89 */     for (int m = 0; m < providesCount; m++) {
/*  90 */       this.providesTable[m] = new ModuleProvides(input);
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
/* 102 */     v.visitModule(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/* 112 */     Module c = (Module)clone();
/*     */     
/* 114 */     c.requiresTable = new ModuleRequires[this.requiresTable.length];
/* 115 */     Arrays.setAll(c.requiresTable, i -> this.requiresTable[i].copy());
/*     */     
/* 117 */     c.exportsTable = new ModuleExports[this.exportsTable.length];
/* 118 */     Arrays.setAll(c.exportsTable, i -> this.exportsTable[i].copy());
/*     */     
/* 120 */     c.opensTable = new ModuleOpens[this.opensTable.length];
/* 121 */     Arrays.setAll(c.opensTable, i -> this.opensTable[i].copy());
/*     */     
/* 123 */     c.providesTable = new ModuleProvides[this.providesTable.length];
/* 124 */     Arrays.setAll(c.providesTable, i -> this.providesTable[i].copy());
/*     */     
/* 126 */     c.setConstantPool(constantPool);
/* 127 */     return c;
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
/* 138 */     super.dump(file);
/*     */     
/* 140 */     file.writeShort(this.moduleNameIndex);
/* 141 */     file.writeShort(this.moduleFlags);
/* 142 */     file.writeShort(this.moduleVersionIndex);
/*     */     
/* 144 */     file.writeShort(this.requiresTable.length);
/* 145 */     for (ModuleRequires entry : this.requiresTable) {
/* 146 */       entry.dump(file);
/*     */     }
/*     */     
/* 149 */     file.writeShort(this.exportsTable.length);
/* 150 */     for (ModuleExports entry : this.exportsTable) {
/* 151 */       entry.dump(file);
/*     */     }
/*     */     
/* 154 */     file.writeShort(this.opensTable.length);
/* 155 */     for (ModuleOpens entry : this.opensTable) {
/* 156 */       entry.dump(file);
/*     */     }
/*     */     
/* 159 */     file.writeShort(this.usesIndex.length);
/* 160 */     for (int entry : this.usesIndex) {
/* 161 */       file.writeShort(entry);
/*     */     }
/*     */     
/* 164 */     file.writeShort(this.providesTable.length);
/* 165 */     for (ModuleProvides entry : this.providesTable) {
/* 166 */       entry.dump(file);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleExports[] getExportsTable() {
/* 175 */     return this.exportsTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleOpens[] getOpensTable() {
/* 183 */     return this.opensTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleProvides[] getProvidesTable() {
/* 191 */     return this.providesTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModuleRequires[] getRequiresTable() {
/* 199 */     return this.requiresTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 207 */     ConstantPool cp = getConstantPool();
/* 208 */     StringBuilder buf = new StringBuilder();
/* 209 */     buf.append("Module:\n");
/* 210 */     buf.append("  name:    ").append(Utility.pathToPackage(cp.getConstantString(this.moduleNameIndex, (byte)19))).append("\n");
/* 211 */     buf.append("  flags:   ").append(String.format("%04x", new Object[] { Integer.valueOf(this.moduleFlags) })).append("\n");
/* 212 */     String version = (this.moduleVersionIndex == 0) ? "0" : cp.getConstantString(this.moduleVersionIndex, (byte)1);
/* 213 */     buf.append("  version: ").append(version).append("\n");
/*     */     
/* 215 */     buf.append("  requires(").append(this.requiresTable.length).append("):\n");
/* 216 */     for (ModuleRequires module : this.requiresTable) {
/* 217 */       buf.append("    ").append(module.toString(cp)).append("\n");
/*     */     }
/*     */     
/* 220 */     buf.append("  exports(").append(this.exportsTable.length).append("):\n");
/* 221 */     for (ModuleExports module : this.exportsTable) {
/* 222 */       buf.append("    ").append(module.toString(cp)).append("\n");
/*     */     }
/*     */     
/* 225 */     buf.append("  opens(").append(this.opensTable.length).append("):\n");
/* 226 */     for (ModuleOpens module : this.opensTable) {
/* 227 */       buf.append("    ").append(module.toString(cp)).append("\n");
/*     */     }
/*     */     
/* 230 */     buf.append("  uses(").append(this.usesIndex.length).append("):\n");
/* 231 */     for (int index : this.usesIndex) {
/* 232 */       String className = cp.getConstantString(index, (byte)7);
/* 233 */       buf.append("    ").append(Utility.compactClassName(className, false)).append("\n");
/*     */     } 
/*     */     
/* 236 */     buf.append("  provides(").append(this.providesTable.length).append("):\n");
/* 237 */     for (ModuleProvides module : this.providesTable) {
/* 238 */       buf.append("    ").append(module.toString(cp)).append("\n");
/*     */     }
/*     */     
/* 241 */     return buf.substring(0, buf.length() - 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Module.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */