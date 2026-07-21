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
/*     */ 
/*     */ public final class NestMembers
/*     */   extends Attribute
/*     */ {
/*     */   private int[] classes;
/*     */   
/*     */   NestMembers(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  49 */     this(nameIndex, length, (int[])null, constantPool);
/*  50 */     int classCount = input.readUnsignedShort();
/*  51 */     this.classes = new int[classCount];
/*  52 */     for (int i = 0; i < classCount; i++) {
/*  53 */       this.classes[i] = input.readUnsignedShort();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestMembers(int nameIndex, int length, int[] classes, ConstantPool constantPool) {
/*  64 */     super((byte)26, nameIndex, length, constantPool);
/*  65 */     this.classes = (classes != null) ? classes : ArrayUtils.EMPTY_INT_ARRAY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NestMembers(NestMembers c) {
/*  73 */     this(c.getNameIndex(), c.getLength(), c.getClasses(), c.getConstantPool());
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
/*  84 */     v.visitNestMembers(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  92 */     NestMembers c = (NestMembers)clone();
/*  93 */     if (this.classes != null) {
/*  94 */       c.classes = (int[])this.classes.clone();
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
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 108 */     super.dump(file);
/* 109 */     file.writeShort(this.classes.length);
/* 110 */     for (int index : this.classes) {
/* 111 */       file.writeShort(index);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getClasses() {
/* 119 */     return this.classes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getClassNames() {
/* 126 */     String[] names = new String[this.classes.length];
/* 127 */     Arrays.setAll(names, i -> Utility.pathToPackage(getConstantPool().getConstantString(this.classes[i], (byte)7)));
/* 128 */     return names;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumberClasses() {
/* 135 */     return (this.classes == null) ? 0 : this.classes.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClasses(int[] classes) {
/* 142 */     this.classes = (classes != null) ? classes : ArrayUtils.EMPTY_INT_ARRAY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 150 */     StringBuilder buf = new StringBuilder();
/* 151 */     buf.append("NestMembers(");
/* 152 */     buf.append(this.classes.length);
/* 153 */     buf.append("):\n");
/* 154 */     for (int index : this.classes) {
/* 155 */       String className = getConstantPool().getConstantString(index, (byte)7);
/* 156 */       buf.append("  ").append(Utility.compactClassName(className, false)).append("\n");
/*     */     } 
/* 158 */     return buf.substring(0, buf.length() - 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\NestMembers.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */