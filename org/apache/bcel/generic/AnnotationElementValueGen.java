/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
/*    */ import org.apache.bcel.classfile.AnnotationElementValue;
/*    */ import org.apache.bcel.classfile.ElementValue;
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
/*    */ public class AnnotationElementValueGen
/*    */   extends ElementValueGen
/*    */ {
/*    */   private final AnnotationEntryGen a;
/*    */   
/*    */   public AnnotationElementValueGen(AnnotationElementValue value, ConstantPoolGen cpool, boolean copyPoolEntries) {
/* 33 */     super(64, cpool);
/* 34 */     this.a = new AnnotationEntryGen(value.getAnnotationEntry(), cpool, copyPoolEntries);
/*    */   }
/*    */   
/*    */   public AnnotationElementValueGen(AnnotationEntryGen a, ConstantPoolGen cpool) {
/* 38 */     super(64, cpool);
/* 39 */     this.a = a;
/*    */   }
/*    */   
/*    */   public AnnotationElementValueGen(int type, AnnotationEntryGen annotation, ConstantPoolGen cpool) {
/* 43 */     super(type, cpool);
/* 44 */     if (type != 64) {
/* 45 */       throw new IllegalArgumentException("Only element values of type annotation can be built with this ctor - type specified: " + type);
/*    */     }
/* 47 */     this.a = annotation;
/*    */   }
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream dos) throws IOException {
/* 52 */     dos.writeByte(getElementValueType());
/* 53 */     this.a.dump(dos);
/*    */   }
/*    */   
/*    */   public AnnotationEntryGen getAnnotation() {
/* 57 */     return this.a;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ElementValue getElementValue() {
/* 65 */     return (ElementValue)new AnnotationElementValue(getElementValueType(), this.a.getAnnotation(), getConstantPool().getConstantPool());
/*    */   }
/*    */ 
/*    */   
/*    */   public String stringifyValue() {
/* 70 */     throw new UnsupportedOperationException("Not implemented yet");
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\AnnotationElementValueGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */