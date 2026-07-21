/*    */ package org.apache.bcel.classfile;
/*    */ 
/*    */ import java.io.DataInput;
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParameterAnnotationEntry
/*    */   implements Node
/*    */ {
/* 33 */   static final ParameterAnnotationEntry[] EMPTY_ARRAY = new ParameterAnnotationEntry[0];
/*    */   private final AnnotationEntry[] annotationTable;
/*    */   
/*    */   public static ParameterAnnotationEntry[] createParameterAnnotationEntries(Attribute[] attrs) {
/* 37 */     List<ParameterAnnotationEntry> accumulatedAnnotations = new ArrayList<>(attrs.length);
/* 38 */     for (Attribute attribute : attrs) {
/* 39 */       if (attribute instanceof ParameterAnnotations) {
/* 40 */         ParameterAnnotations runtimeAnnotations = (ParameterAnnotations)attribute;
/* 41 */         Collections.addAll(accumulatedAnnotations, runtimeAnnotations.getParameterAnnotationEntries());
/*    */       } 
/*    */     } 
/* 44 */     return accumulatedAnnotations.<ParameterAnnotationEntry>toArray(EMPTY_ARRAY);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   ParameterAnnotationEntry(DataInput input, ConstantPool constantPool) throws IOException {
/* 56 */     int annotationTableLength = input.readUnsignedShort();
/* 57 */     this.annotationTable = new AnnotationEntry[annotationTableLength];
/* 58 */     for (int i = 0; i < annotationTableLength; i++)
/*    */     {
/* 60 */       this.annotationTable[i] = AnnotationEntry.read(input, constantPool, false);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void accept(Visitor v) {
/* 72 */     v.visitParameterAnnotationEntry(this);
/*    */   }
/*    */   
/*    */   public void dump(DataOutputStream dos) throws IOException {
/* 76 */     dos.writeShort(this.annotationTable.length);
/* 77 */     for (AnnotationEntry entry : this.annotationTable) {
/* 78 */       entry.dump(dos);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AnnotationEntry[] getAnnotationEntries() {
/* 86 */     return this.annotationTable;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ParameterAnnotationEntry.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */