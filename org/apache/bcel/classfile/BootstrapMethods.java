/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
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
/*     */ public class BootstrapMethods
/*     */   extends Attribute
/*     */   implements Iterable<BootstrapMethod>
/*     */ {
/*     */   private BootstrapMethod[] bootstrapMethods;
/*     */   
/*     */   public BootstrapMethods(BootstrapMethods c) {
/*  44 */     this(c.getNameIndex(), c.getLength(), c.getBootstrapMethods(), c.getConstantPool());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BootstrapMethods(int nameIndex, int length, BootstrapMethod[] bootstrapMethods, ConstantPool constantPool) {
/*  54 */     super((byte)20, nameIndex, length, constantPool);
/*  55 */     this.bootstrapMethods = bootstrapMethods;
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
/*     */   BootstrapMethods(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  68 */     this(nameIndex, length, (BootstrapMethod[])null, constantPool);
/*     */     
/*  70 */     int numBootstrapMethods = input.readUnsignedShort();
/*  71 */     this.bootstrapMethods = new BootstrapMethod[numBootstrapMethods];
/*  72 */     for (int i = 0; i < numBootstrapMethods; i++) {
/*  73 */       this.bootstrapMethods[i] = new BootstrapMethod(input);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/*  82 */     v.visitBootstrapMethods(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BootstrapMethods copy(ConstantPool constantPool) {
/*  90 */     BootstrapMethods c = (BootstrapMethods)clone();
/*  91 */     c.bootstrapMethods = new BootstrapMethod[this.bootstrapMethods.length];
/*     */     
/*  93 */     for (int i = 0; i < this.bootstrapMethods.length; i++) {
/*  94 */       c.bootstrapMethods[i] = this.bootstrapMethods[i].copy();
/*     */     }
/*  96 */     c.setConstantPool(constantPool);
/*  97 */     return c;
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
/* 108 */     super.dump(file);
/*     */     
/* 110 */     file.writeShort(this.bootstrapMethods.length);
/* 111 */     for (BootstrapMethod bootstrapMethod : this.bootstrapMethods) {
/* 112 */       bootstrapMethod.dump(file);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final BootstrapMethod[] getBootstrapMethods() {
/* 120 */     return this.bootstrapMethods;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<BootstrapMethod> iterator() {
/* 125 */     return Stream.<BootstrapMethod>of(this.bootstrapMethods).iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setBootstrapMethods(BootstrapMethod[] bootstrapMethods) {
/* 132 */     this.bootstrapMethods = bootstrapMethods;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String toString() {
/* 140 */     StringBuilder buf = new StringBuilder();
/* 141 */     buf.append("BootstrapMethods(");
/* 142 */     buf.append(this.bootstrapMethods.length);
/* 143 */     buf.append("):");
/* 144 */     for (int i = 0; i < this.bootstrapMethods.length; i++) {
/* 145 */       buf.append("\n");
/* 146 */       int start = buf.length();
/* 147 */       buf.append("  ").append(i).append(": ");
/* 148 */       int indentCount = buf.length() - start;
/* 149 */       String[] lines = this.bootstrapMethods[i].toString(getConstantPool()).split("\\r?\\n");
/* 150 */       buf.append(lines[0]);
/* 151 */       for (int j = 1; j < lines.length; j++) {
/* 152 */         buf.append("\n").append("          ", 0, indentCount).append(lines[j]);
/*     */       }
/*     */     } 
/* 155 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\BootstrapMethods.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */