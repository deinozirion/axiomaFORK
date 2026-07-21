/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
/*    */ import org.apache.bcel.classfile.ConstantUtf8;
/*    */ import org.apache.bcel.classfile.ElementValue;
/*    */ import org.apache.bcel.classfile.ElementValuePair;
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
/*    */ public class ElementValuePairGen
/*    */ {
/*    */   private final int nameIdx;
/*    */   private final ElementValueGen value;
/*    */   private final ConstantPoolGen constantPoolGen;
/*    */   
/*    */   public ElementValuePairGen(ElementValuePair nvp, ConstantPoolGen cpool, boolean copyPoolEntries) {
/* 37 */     this.constantPoolGen = cpool;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 46 */     if (copyPoolEntries) {
/* 47 */       this.nameIdx = cpool.addUtf8(nvp.getNameString());
/*    */     } else {
/* 49 */       this.nameIdx = nvp.getNameIndex();
/*    */     } 
/* 51 */     this.value = ElementValueGen.copy(nvp.getValue(), cpool, copyPoolEntries);
/*    */   }
/*    */   
/*    */   protected ElementValuePairGen(int idx, ElementValueGen value, ConstantPoolGen cpool) {
/* 55 */     this.nameIdx = idx;
/* 56 */     this.value = value;
/* 57 */     this.constantPoolGen = cpool;
/*    */   }
/*    */   
/*    */   public ElementValuePairGen(String name, ElementValueGen value, ConstantPoolGen cpool) {
/* 61 */     this.nameIdx = cpool.addUtf8(name);
/* 62 */     this.value = value;
/* 63 */     this.constantPoolGen = cpool;
/*    */   }
/*    */   
/*    */   protected void dump(DataOutputStream dos) throws IOException {
/* 67 */     dos.writeShort(this.nameIdx);
/* 68 */     this.value.dump(dos);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ElementValuePair getElementNameValuePair() {
/* 75 */     ElementValue immutableValue = this.value.getElementValue();
/* 76 */     return new ElementValuePair(this.nameIdx, immutableValue, this.constantPoolGen.getConstantPool());
/*    */   }
/*    */   
/*    */   public int getNameIndex() {
/* 80 */     return this.nameIdx;
/*    */   }
/*    */ 
/*    */   
/*    */   public final String getNameString() {
/* 85 */     return ((ConstantUtf8)this.constantPoolGen.getConstant(this.nameIdx)).getBytes();
/*    */   }
/*    */   
/*    */   public final ElementValueGen getValue() {
/* 89 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 94 */     return "ElementValuePair:[" + getNameString() + "=" + this.value.stringifyValue() + "]";
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ElementValuePairGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */