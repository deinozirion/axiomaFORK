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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ElementValuePair
/*    */ {
/* 29 */   static final ElementValuePair[] EMPTY_ARRAY = new ElementValuePair[0];
/*    */   
/*    */   private final ElementValue elementValue;
/*    */   
/*    */   private final ConstantPool constantPool;
/*    */   
/*    */   private final int elementNameIndex;
/*    */   
/*    */   public ElementValuePair(int elementNameIndex, ElementValue elementValue, ConstantPool constantPool) {
/* 38 */     this.elementValue = elementValue;
/* 39 */     this.elementNameIndex = elementNameIndex;
/* 40 */     this.constantPool = constantPool;
/*    */   }
/*    */   
/*    */   protected void dump(DataOutputStream dos) throws IOException {
/* 44 */     dos.writeShort(this.elementNameIndex);
/* 45 */     this.elementValue.dump(dos);
/*    */   }
/*    */   
/*    */   public int getNameIndex() {
/* 49 */     return this.elementNameIndex;
/*    */   }
/*    */   
/*    */   public String getNameString() {
/* 53 */     return this.constantPool.getConstantUtf8(this.elementNameIndex).getBytes();
/*    */   }
/*    */   
/*    */   public final ElementValue getValue() {
/* 57 */     return this.elementValue;
/*    */   }
/*    */   
/*    */   public String toShortString() {
/* 61 */     StringBuilder result = new StringBuilder();
/* 62 */     result.append(getNameString()).append("=").append(getValue().toShortString());
/* 63 */     return result.toString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ElementValuePair.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */