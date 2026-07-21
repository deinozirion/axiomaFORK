/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.classfile.AnnotationElementValue;
/*     */ import org.apache.bcel.classfile.AnnotationEntry;
/*     */ import org.apache.bcel.classfile.ArrayElementValue;
/*     */ import org.apache.bcel.classfile.ClassElementValue;
/*     */ import org.apache.bcel.classfile.ElementValue;
/*     */ import org.apache.bcel.classfile.EnumElementValue;
/*     */ import org.apache.bcel.classfile.SimpleElementValue;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ElementValueGen
/*     */ {
/*     */   public static final int STRING = 115;
/*     */   public static final int ENUM_CONSTANT = 101;
/*     */   public static final int CLASS = 99;
/*     */   public static final int ANNOTATION = 64;
/*     */   public static final int ARRAY = 91;
/*     */   public static final int PRIMITIVE_INT = 73;
/*     */   public static final int PRIMITIVE_BYTE = 66;
/*     */   public static final int PRIMITIVE_CHAR = 67;
/*     */   public static final int PRIMITIVE_DOUBLE = 68;
/*     */   public static final int PRIMITIVE_FLOAT = 70;
/*     */   public static final int PRIMITIVE_LONG = 74;
/*     */   public static final int PRIMITIVE_SHORT = 83;
/*     */   public static final int PRIMITIVE_BOOLEAN = 90;
/*     */   @Deprecated
/*     */   protected int type;
/*     */   @Deprecated
/*     */   protected ConstantPoolGen cpGen;
/*     */   
/*     */   public static ElementValueGen copy(ElementValue value, ConstantPoolGen cpool, boolean copyPoolEntries) {
/*  65 */     switch (value.getElementValueType()) {
/*     */       case 66:
/*     */       case 67:
/*     */       case 68:
/*     */       case 70:
/*     */       case 73:
/*     */       case 74:
/*     */       case 83:
/*     */       case 90:
/*     */       case 115:
/*  75 */         return new SimpleElementValueGen((SimpleElementValue)value, cpool, copyPoolEntries);
/*     */       case 101:
/*  77 */         return new EnumElementValueGen((EnumElementValue)value, cpool, copyPoolEntries);
/*     */       case 64:
/*  79 */         return new AnnotationElementValueGen((AnnotationElementValue)value, cpool, copyPoolEntries);
/*     */       case 91:
/*  81 */         return new ArrayElementValueGen((ArrayElementValue)value, cpool, copyPoolEntries);
/*     */       case 99:
/*  83 */         return new ClassElementValueGen((ClassElementValue)value, cpool, copyPoolEntries);
/*     */     } 
/*  85 */     throw new UnsupportedOperationException("Not implemented yet! (" + value.getElementValueType() + ")");
/*     */   }
/*     */   public static ElementValueGen readElementValue(DataInput dis, ConstantPoolGen cpGen) throws IOException {
/*     */     int numArrayVals;
/*     */     ElementValue[] evalues;
/*  90 */     int j, type = dis.readUnsignedByte();
/*  91 */     switch (type) {
/*     */       case 66:
/*  93 */         return new SimpleElementValueGen(66, dis.readUnsignedShort(), cpGen);
/*     */       case 67:
/*  95 */         return new SimpleElementValueGen(67, dis.readUnsignedShort(), cpGen);
/*     */       case 68:
/*  97 */         return new SimpleElementValueGen(68, dis.readUnsignedShort(), cpGen);
/*     */       case 70:
/*  99 */         return new SimpleElementValueGen(70, dis.readUnsignedShort(), cpGen);
/*     */       case 73:
/* 101 */         return new SimpleElementValueGen(73, dis.readUnsignedShort(), cpGen);
/*     */       case 74:
/* 103 */         return new SimpleElementValueGen(74, dis.readUnsignedShort(), cpGen);
/*     */       case 83:
/* 105 */         return new SimpleElementValueGen(83, dis.readUnsignedShort(), cpGen);
/*     */       case 90:
/* 107 */         return new SimpleElementValueGen(90, dis.readUnsignedShort(), cpGen);
/*     */       case 115:
/* 109 */         return new SimpleElementValueGen(115, dis.readUnsignedShort(), cpGen);
/*     */       case 101:
/* 111 */         return new EnumElementValueGen(dis.readUnsignedShort(), dis.readUnsignedShort(), cpGen);
/*     */       case 99:
/* 113 */         return new ClassElementValueGen(dis.readUnsignedShort(), cpGen);
/*     */ 
/*     */       
/*     */       case 64:
/* 117 */         return new AnnotationElementValueGen(64, new AnnotationEntryGen(AnnotationEntry.read(dis, cpGen.getConstantPool(), true), cpGen, false), cpGen);
/*     */       
/*     */       case 91:
/* 120 */         numArrayVals = dis.readUnsignedShort();
/* 121 */         evalues = new ElementValue[numArrayVals];
/* 122 */         for (j = 0; j < numArrayVals; j++) {
/* 123 */           evalues[j] = ElementValue.readElementValue(dis, cpGen.getConstantPool());
/*     */         }
/* 125 */         return new ArrayElementValueGen(91, evalues, cpGen);
/*     */     } 
/* 127 */     throw new IllegalArgumentException("Unexpected element value kind in annotation: " + type);
/*     */   }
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
/*     */   protected ElementValueGen(int type, ConstantPoolGen cpGen) {
/* 144 */     this.type = type;
/* 145 */     this.cpGen = cpGen;
/*     */   }
/*     */   
/*     */   public abstract void dump(DataOutputStream paramDataOutputStream) throws IOException;
/*     */   
/*     */   protected ConstantPoolGen getConstantPool() {
/* 151 */     return this.cpGen;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract ElementValue getElementValue();
/*     */ 
/*     */   
/*     */   public int getElementValueType() {
/* 160 */     return this.type;
/*     */   }
/*     */   
/*     */   public abstract String stringifyValue();
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ElementValueGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */