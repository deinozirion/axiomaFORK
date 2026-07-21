/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Iterator;
/*     */ import java.util.stream.Stream;
/*     */ import org.apache.bcel.Const;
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
/*     */ public abstract class Annotations
/*     */   extends Attribute
/*     */   implements Iterable<AnnotationEntry>
/*     */ {
/*     */   private AnnotationEntry[] annotationTable;
/*     */   private final boolean isRuntimeVisible;
/*     */   
/*     */   public Annotations(byte annotationType, int nameIndex, int length, AnnotationEntry[] annotationTable, ConstantPool constantPool, boolean isRuntimeVisible) {
/*  49 */     super(annotationType, nameIndex, length, constantPool);
/*  50 */     this.annotationTable = annotationTable;
/*  51 */     this.isRuntimeVisible = isRuntimeVisible;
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
/*     */ 
/*     */ 
/*     */   
/*     */   Annotations(byte annotationType, int nameIndex, int length, DataInput input, ConstantPool constantPool, boolean isRuntimeVisible) throws IOException {
/*  67 */     this(annotationType, nameIndex, length, (AnnotationEntry[])null, constantPool, isRuntimeVisible);
/*  68 */     int annotationTableLength = input.readUnsignedShort();
/*  69 */     this.annotationTable = new AnnotationEntry[annotationTableLength];
/*  70 */     for (int i = 0; i < annotationTableLength; i++) {
/*  71 */       this.annotationTable[i] = AnnotationEntry.read(input, constantPool, isRuntimeVisible);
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
/*     */   public void accept(Visitor v) {
/*  84 */     v.visitAnnotation(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/*  90 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnnotationEntry[] getAnnotationEntries() {
/*  97 */     return this.annotationTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNumAnnotations() {
/* 106 */     if (this.annotationTable == null) {
/* 107 */       return 0;
/*     */     }
/* 109 */     return this.annotationTable.length;
/*     */   }
/*     */   
/*     */   public boolean isRuntimeVisible() {
/* 113 */     return this.isRuntimeVisible;
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterator<AnnotationEntry> iterator() {
/* 118 */     return Stream.<AnnotationEntry>of(this.annotationTable).iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setAnnotationTable(AnnotationEntry[] annotationTable) {
/* 127 */     this.annotationTable = annotationTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String toString() {
/* 137 */     StringBuilder buf = new StringBuilder(Const.getAttributeName(getTag()));
/* 138 */     buf.append(":\n");
/* 139 */     for (int i = 0; i < this.annotationTable.length; i++) {
/* 140 */       buf.append("  ").append(this.annotationTable[i]);
/* 141 */       if (i < this.annotationTable.length - 1) {
/* 142 */         buf.append('\n');
/*     */       }
/*     */     } 
/* 145 */     return buf.toString();
/*     */   }
/*     */   
/*     */   protected void writeAnnotations(DataOutputStream dos) throws IOException {
/* 149 */     if (this.annotationTable == null) {
/*     */       return;
/*     */     }
/* 152 */     dos.writeShort(this.annotationTable.length);
/* 153 */     for (AnnotationEntry element : this.annotationTable)
/* 154 */       element.dump(dos); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Annotations.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */