/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.classfile.ConstantUtf8;
/*     */ import org.apache.bcel.classfile.ElementValue;
/*     */ import org.apache.bcel.classfile.EnumElementValue;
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
/*     */ public class EnumElementValueGen
/*     */   extends ElementValueGen
/*     */ {
/*     */   private final int typeIdx;
/*     */   private final int valueIdx;
/*     */   
/*     */   public EnumElementValueGen(EnumElementValue value, ConstantPoolGen cpool, boolean copyPoolEntries) {
/*  36 */     super(101, cpool);
/*  37 */     if (copyPoolEntries) {
/*  38 */       this.typeIdx = cpool.addUtf8(value.getEnumTypeString());
/*     */       
/*  40 */       this.valueIdx = cpool.addUtf8(value.getEnumValueString());
/*     */     } else {
/*     */       
/*  43 */       this.typeIdx = value.getTypeIndex();
/*  44 */       this.valueIdx = value.getValueIndex();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected EnumElementValueGen(int typeIdx, int valueIdx, ConstantPoolGen cpool) {
/*  53 */     super(101, cpool);
/*  54 */     if (getElementValueType() != 101) {
/*  55 */       throw new IllegalArgumentException("Only element values of type enum can be built with this ctor - type specified: " + getElementValueType());
/*     */     }
/*  57 */     this.typeIdx = typeIdx;
/*  58 */     this.valueIdx = valueIdx;
/*     */   }
/*     */   
/*     */   public EnumElementValueGen(ObjectType t, String value, ConstantPoolGen cpool) {
/*  62 */     super(101, cpool);
/*  63 */     this.typeIdx = cpool.addUtf8(t.getSignature());
/*  64 */     this.valueIdx = cpool.addUtf8(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream dos) throws IOException {
/*  69 */     dos.writeByte(getElementValueType());
/*  70 */     dos.writeShort(this.typeIdx);
/*  71 */     dos.writeShort(this.valueIdx);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ElementValue getElementValue() {
/*  79 */     System.err.println("Duplicating value: " + getEnumTypeString() + ":" + getEnumValueString());
/*  80 */     return (ElementValue)new EnumElementValue(getElementValueType(), this.typeIdx, this.valueIdx, getConstantPool().getConstantPool());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEnumTypeString() {
/*  91 */     return ((ConstantUtf8)getConstantPool().getConstant(this.typeIdx)).getBytes();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEnumValueString() {
/*  96 */     return ((ConstantUtf8)getConstantPool().getConstant(this.valueIdx)).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTypeIndex() {
/* 104 */     return this.typeIdx;
/*     */   }
/*     */   
/*     */   public int getValueIndex() {
/* 108 */     return this.valueIdx;
/*     */   }
/*     */ 
/*     */   
/*     */   public String stringifyValue() {
/* 113 */     ConstantUtf8 cu8 = (ConstantUtf8)getConstantPool().getConstant(this.valueIdx);
/* 114 */     return cu8.getBytes();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\EnumElementValueGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */