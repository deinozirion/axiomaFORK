/*    */ package org.apache.bcel.generic;
/*    */ 
/*    */ import java.io.DataOutputStream;
/*    */ import java.io.IOException;
/*    */ import org.apache.bcel.classfile.ClassElementValue;
/*    */ import org.apache.bcel.classfile.ConstantUtf8;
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
/*    */ 
/*    */ 
/*    */ public class ClassElementValueGen
/*    */   extends ElementValueGen
/*    */ {
/*    */   private final int idx;
/*    */   
/*    */   public ClassElementValueGen(ClassElementValue value, ConstantPoolGen cpool, boolean copyPoolEntries) {
/* 36 */     super(99, cpool);
/* 37 */     if (copyPoolEntries) {
/*    */       
/* 39 */       this.idx = cpool.addUtf8(value.getClassString());
/*    */     } else {
/* 41 */       this.idx = value.getIndex();
/*    */     } 
/*    */   }
/*    */   
/*    */   protected ClassElementValueGen(int typeIdx, ConstantPoolGen cpool) {
/* 46 */     super(99, cpool);
/* 47 */     this.idx = typeIdx;
/*    */   }
/*    */   
/*    */   public ClassElementValueGen(ObjectType t, ConstantPoolGen cpool) {
/* 51 */     super(99, cpool);
/*    */     
/* 53 */     this.idx = cpool.addUtf8(t.getSignature());
/*    */   }
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream dos) throws IOException {
/* 58 */     dos.writeByte(getElementValueType());
/* 59 */     dos.writeShort(this.idx);
/*    */   }
/*    */   
/*    */   public String getClassString() {
/* 63 */     ConstantUtf8 cu8 = (ConstantUtf8)getConstantPool().getConstant(this.idx);
/* 64 */     return cu8.getBytes();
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
/*    */   public ElementValue getElementValue() {
/* 76 */     return (ElementValue)new ClassElementValue(getElementValueType(), this.idx, getConstantPool().getConstantPool());
/*    */   }
/*    */   
/*    */   public int getIndex() {
/* 80 */     return this.idx;
/*    */   }
/*    */ 
/*    */   
/*    */   public String stringifyValue() {
/* 85 */     return getClassString();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ClassElementValueGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */