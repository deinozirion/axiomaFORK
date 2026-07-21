/*    */ package org.apache.bcel.classfile;
/*    */ 
/*    */ import java.io.DataInput;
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
/*    */ public class AnnotationDefault
/*    */   extends Attribute
/*    */ {
/*    */   private ElementValue defaultValue;
/*    */   
/*    */   AnnotationDefault(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/* 42 */     this(nameIndex, length, (ElementValue)null, constantPool);
/* 43 */     this.defaultValue = ElementValue.readElementValue(input, constantPool);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AnnotationDefault(int nameIndex, int length, ElementValue defaultValue, ConstantPool constantPool) {
/* 53 */     super((byte)16, nameIndex, length, constantPool);
/* 54 */     this.defaultValue = defaultValue;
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
/* 65 */     v.visitAnnotationDefault(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public Attribute copy(ConstantPool constantPool) {
/* 70 */     return (Attribute)clone();
/*    */   }
/*    */ 
/*    */   
/*    */   public final void dump(DataOutputStream dos) throws IOException {
/* 75 */     super.dump(dos);
/* 76 */     this.defaultValue.dump(dos);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final ElementValue getDefaultValue() {
/* 83 */     return this.defaultValue;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void setDefaultValue(ElementValue defaultValue) {
/* 90 */     this.defaultValue = defaultValue;
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\AnnotationDefault.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */