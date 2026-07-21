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
/*     */ public abstract class ParameterAnnotations
/*     */   extends Attribute
/*     */   implements Iterable<ParameterAnnotationEntry>
/*     */ {
/*     */   private ParameterAnnotationEntry[] parameterAnnotationTable;
/*     */   
/*     */   ParameterAnnotations(byte parameterAnnotationType, int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  44 */     this(parameterAnnotationType, nameIndex, length, (ParameterAnnotationEntry[])null, constantPool);
/*  45 */     int numParameters = input.readUnsignedByte();
/*  46 */     this.parameterAnnotationTable = new ParameterAnnotationEntry[numParameters];
/*  47 */     for (int i = 0; i < numParameters; i++) {
/*  48 */       this.parameterAnnotationTable[i] = new ParameterAnnotationEntry(input, constantPool);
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
/*     */   public ParameterAnnotations(byte parameterAnnotationType, int nameIndex, int length, ParameterAnnotationEntry[] parameterAnnotationTable, ConstantPool constantPool) {
/*  61 */     super(parameterAnnotationType, nameIndex, length, constantPool);
/*  62 */     this.parameterAnnotationTable = parameterAnnotationTable;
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
/*  73 */     v.visitParameterAnnotation(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  81 */     return (Attribute)clone();
/*     */   }
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream dos) throws IOException {
/*  86 */     super.dump(dos);
/*  87 */     dos.writeByte(this.parameterAnnotationTable.length);
/*     */     
/*  89 */     for (ParameterAnnotationEntry element : this.parameterAnnotationTable) {
/*  90 */       element.dump(dos);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ParameterAnnotationEntry[] getParameterAnnotationEntries() {
/*  99 */     return this.parameterAnnotationTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final ParameterAnnotationEntry[] getParameterAnnotationTable() {
/* 106 */     return this.parameterAnnotationTable;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<ParameterAnnotationEntry> iterator() {
/* 111 */     return Stream.<ParameterAnnotationEntry>of(this.parameterAnnotationTable).iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setParameterAnnotationTable(ParameterAnnotationEntry[] parameterAnnotationTable) {
/* 118 */     this.parameterAnnotationTable = parameterAnnotationTable;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ParameterAnnotations.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */