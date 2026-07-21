/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.apache.bcel.classfile.ArrayElementValue;
/*     */ import org.apache.bcel.classfile.ElementValue;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArrayElementValueGen
/*     */   extends ElementValueGen
/*     */ {
/*     */   private final List<ElementValueGen> evalues;
/*     */   
/*     */   public ArrayElementValueGen(ArrayElementValue value, ConstantPoolGen cpool, boolean copyPoolEntries) {
/*  40 */     super(91, cpool);
/*  41 */     this.evalues = new ArrayList<>();
/*  42 */     ElementValue[] in = value.getElementValuesArray();
/*  43 */     for (ElementValue element : in) {
/*  44 */       this.evalues.add(ElementValueGen.copy(element, cpool, copyPoolEntries));
/*     */     }
/*     */   }
/*     */   
/*     */   public ArrayElementValueGen(ConstantPoolGen cp) {
/*  49 */     super(91, cp);
/*  50 */     this.evalues = new ArrayList<>();
/*     */   }
/*     */   
/*     */   public ArrayElementValueGen(int type, ElementValue[] datums, ConstantPoolGen cpool) {
/*  54 */     super(type, cpool);
/*  55 */     if (type != 91) {
/*  56 */       throw new IllegalArgumentException("Only element values of type array can be built with this ctor - type specified: " + type);
/*     */     }
/*  58 */     this.evalues = new ArrayList<>();
/*  59 */     for (ElementValue datum : datums) {
/*  60 */       this.evalues.add(ElementValueGen.copy(datum, cpool, true));
/*     */     }
/*     */   }
/*     */   
/*     */   public void addElement(ElementValueGen gen) {
/*  65 */     this.evalues.add(gen);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream dos) throws IOException {
/*  70 */     dos.writeByte(getElementValueType());
/*  71 */     dos.writeShort(this.evalues.size());
/*  72 */     for (ElementValueGen element : this.evalues) {
/*  73 */       element.dump(dos);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ElementValue getElementValue() {
/*  82 */     ElementValue[] immutableData = new ElementValue[this.evalues.size()];
/*  83 */     int i = 0;
/*  84 */     for (ElementValueGen element : this.evalues) {
/*  85 */       immutableData[i++] = element.getElementValue();
/*     */     }
/*  87 */     return (ElementValue)new ArrayElementValue(getElementValueType(), immutableData, getConstantPool().getConstantPool());
/*     */   }
/*     */   
/*     */   public List<ElementValueGen> getElementValues() {
/*  91 */     return this.evalues;
/*     */   }
/*     */   
/*     */   public int getElementValuesSize() {
/*  95 */     return this.evalues.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public String stringifyValue() {
/* 100 */     StringBuilder sb = new StringBuilder();
/* 101 */     sb.append("[");
/* 102 */     String comma = "";
/* 103 */     for (ElementValueGen element : this.evalues) {
/* 104 */       sb.append(comma);
/* 105 */       comma = ",";
/* 106 */       sb.append(element.stringifyValue());
/*     */     } 
/* 108 */     sb.append("]");
/* 109 */     return sb.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ArrayElementValueGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */