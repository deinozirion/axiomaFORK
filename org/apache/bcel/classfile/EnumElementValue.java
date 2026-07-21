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
/*    */ public class EnumElementValue
/*    */   extends ElementValue
/*    */ {
/*    */   private final int typeIdx;
/*    */   private final int valueIdx;
/*    */   
/*    */   public EnumElementValue(int type, int typeIdx, int valueIdx, ConstantPool cpool) {
/* 32 */     super(type, cpool);
/* 33 */     if (type != 101) {
/* 34 */       throw new IllegalArgumentException("Only element values of type enum can be built with this ctor - type specified: " + type);
/*    */     }
/* 36 */     this.typeIdx = typeIdx;
/* 37 */     this.valueIdx = valueIdx;
/*    */   }
/*    */ 
/*    */   
/*    */   public void dump(DataOutputStream dos) throws IOException {
/* 42 */     dos.writeByte(getType());
/* 43 */     dos.writeShort(this.typeIdx);
/* 44 */     dos.writeShort(this.valueIdx);
/*    */   }
/*    */   
/*    */   public String getEnumTypeString() {
/* 48 */     return getConstantPool().getConstantUtf8(this.typeIdx).getBytes();
/*    */   }
/*    */   
/*    */   public String getEnumValueString() {
/* 52 */     return getConstantPool().getConstantUtf8(this.valueIdx).getBytes();
/*    */   }
/*    */   
/*    */   public int getTypeIndex() {
/* 56 */     return this.typeIdx;
/*    */   }
/*    */   
/*    */   public int getValueIndex() {
/* 60 */     return this.valueIdx;
/*    */   }
/*    */ 
/*    */   
/*    */   public String stringifyValue() {
/* 65 */     return getConstantPool().getConstantUtf8(this.valueIdx).getBytes();
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\EnumElementValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */