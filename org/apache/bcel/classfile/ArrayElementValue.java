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
/*    */ public class ArrayElementValue
/*    */   extends ElementValue
/*    */ {
/*    */   private final ElementValue[] elementValues;
/*    */   
/*    */   public ArrayElementValue(int type, ElementValue[] datums, ConstantPool cpool) {
/* 30 */     super(type, cpool);
/* 31 */     if (type != 91) {
/* 32 */       throw new IllegalArgumentException("Only element values of type array can be built with this ctor - type specified: " + type);
/*    */     }
/* 34 */     this.elementValues = datums;
/*    */   }
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream dos) throws IOException {
/* 39 */     dos.writeByte(getType());
/* 40 */     dos.writeShort(this.elementValues.length);
/* 41 */     for (ElementValue evalue : this.elementValues) {
/* 42 */       evalue.dump(dos);
/*    */     }
/*    */   }
/*    */   
/*    */   public ElementValue[] getElementValuesArray() {
/* 47 */     return this.elementValues;
/*    */   }
/*    */   
/*    */   public int getElementValuesArraySize() {
/* 51 */     return this.elementValues.length;
/*    */   }
/*    */ 
/*    */   
/*    */   public String stringifyValue() {
/* 56 */     StringBuilder sb = new StringBuilder();
/* 57 */     sb.append("[");
/* 58 */     for (int i = 0; i < this.elementValues.length; i++) {
/* 59 */       sb.append(this.elementValues[i].stringifyValue());
/* 60 */       if (i + 1 < this.elementValues.length) {
/* 61 */         sb.append(",");
/*    */       }
/*    */     } 
/* 64 */     sb.append("]");
/* 65 */     return sb.toString();
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 70 */     StringBuilder sb = new StringBuilder();
/* 71 */     sb.append("{");
/* 72 */     for (int i = 0; i < this.elementValues.length; i++) {
/* 73 */       sb.append(this.elementValues[i]);
/* 74 */       if (i + 1 < this.elementValues.length) {
/* 75 */         sb.append(",");
/*    */       }
/*    */     } 
/* 78 */     sb.append("}");
/* 79 */     return sb.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ArrayElementValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */