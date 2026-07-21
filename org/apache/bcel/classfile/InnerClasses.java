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
/*     */ public final class InnerClasses
/*     */   extends Attribute
/*     */   implements Iterable<InnerClass>
/*     */ {
/*  39 */   private static final InnerClass[] EMPTY_INNER_CLASSE_ARRAY = new InnerClass[0];
/*     */ 
/*     */ 
/*     */   
/*     */   private InnerClass[] innerClasses;
/*     */ 
/*     */ 
/*     */   
/*     */   public InnerClasses(InnerClasses c) {
/*  48 */     this(c.getNameIndex(), c.getLength(), c.getInnerClasses(), c.getConstantPool());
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
/*     */   InnerClasses(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  61 */     this(nameIndex, length, (InnerClass[])null, constantPool);
/*  62 */     int classCount = input.readUnsignedShort();
/*  63 */     this.innerClasses = new InnerClass[classCount];
/*  64 */     for (int i = 0; i < classCount; i++) {
/*  65 */       this.innerClasses[i] = new InnerClass(input);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InnerClasses(int nameIndex, int length, InnerClass[] innerClasses, ConstantPool constantPool) {
/*  76 */     super((byte)6, nameIndex, length, constantPool);
/*  77 */     this.innerClasses = (innerClasses != null) ? innerClasses : EMPTY_INNER_CLASSE_ARRAY;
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
/*  88 */     v.visitInnerClasses(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  97 */     InnerClasses c = (InnerClasses)clone();
/*  98 */     c.innerClasses = new InnerClass[this.innerClasses.length];
/*  99 */     Arrays.setAll(c.innerClasses, i -> this.innerClasses[i].copy());
/* 100 */     c.setConstantPool(constantPool);
/* 101 */     return c;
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
/* 112 */     super.dump(file);
/* 113 */     file.writeShort(this.innerClasses.length);
/* 114 */     for (InnerClass innerClass : this.innerClasses) {
/* 115 */       innerClass.dump(file);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InnerClass[] getInnerClasses() {
/* 123 */     return this.innerClasses;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<InnerClass> iterator() {
/* 128 */     return Stream.<InnerClass>of(this.innerClasses).iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInnerClasses(InnerClass[] innerClasses) {
/* 135 */     this.innerClasses = (innerClasses != null) ? innerClasses : EMPTY_INNER_CLASSE_ARRAY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 143 */     StringBuilder buf = new StringBuilder();
/* 144 */     buf.append("InnerClasses(");
/* 145 */     buf.append(this.innerClasses.length);
/* 146 */     buf.append("):\n");
/* 147 */     for (InnerClass innerClass : this.innerClasses) {
/* 148 */       buf.append(innerClass.toString(getConstantPool())).append("\n");
/*     */     }
/* 150 */     return buf.substring(0, buf.length() - 1);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\InnerClasses.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */