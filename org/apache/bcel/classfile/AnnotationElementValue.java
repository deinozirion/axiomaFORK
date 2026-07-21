/*    */ package org.apache.bcel.classfile;
/*    */ 
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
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
/*    */ public class AnnotationElementValue
/*    */   extends ElementValue
/*    */ {
/*    */   private final AnnotationEntry annotationEntry;
/*    */   
/*    */   public AnnotationElementValue(int type, AnnotationEntry annotationEntry, ConstantPool cpool) {
/* 30 */     super(type, cpool);
/* 31 */     if (type != 64) {
/* 32 */       throw new IllegalArgumentException("Only element values of type annotation can be built with this ctor - type specified: " + type);
/*    */     }
/* 34 */     this.annotationEntry = annotationEntry;
/*    */   }
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream dos) throws IOException {
/* 39 */     dos.writeByte(getType());
/* 40 */     this.annotationEntry.dump(dos);
/*    */   }
/*    */   
/*    */   public AnnotationEntry getAnnotationEntry() {
/* 44 */     return this.annotationEntry;
/*    */   }
/*    */ 
/*    */   
/*    */   public String stringifyValue() {
/* 49 */     return this.annotationEntry.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 54 */     return stringifyValue();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\AnnotationElementValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */