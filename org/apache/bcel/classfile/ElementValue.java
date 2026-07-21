/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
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
/*     */ public abstract class ElementValue
/*     */ {
/*     */   public static final byte STRING = 115;
/*     */   public static final byte ENUM_CONSTANT = 101;
/*     */   public static final byte CLASS = 99;
/*     */   public static final byte ANNOTATION = 64;
/*     */   public static final byte ARRAY = 91;
/*     */   public static final byte PRIMITIVE_INT = 73;
/*     */   public static final byte PRIMITIVE_BYTE = 66;
/*     */   public static final byte PRIMITIVE_CHAR = 67;
/*     */   public static final byte PRIMITIVE_DOUBLE = 68;
/*     */   public static final byte PRIMITIVE_FLOAT = 70;
/*     */   public static final byte PRIMITIVE_LONG = 74;
/*     */   public static final byte PRIMITIVE_SHORT = 83;
/*     */   public static final byte PRIMITIVE_BOOLEAN = 90;
/*     */   @java.lang.Deprecated
/*     */   protected int type;
/*     */   @java.lang.Deprecated
/*     */   protected ConstantPool cpool;
/*     */   
/*     */   public static ElementValue readElementValue(DataInput input, ConstantPool cpool) throws IOException {
/*     */     int numArrayVals;
/*     */     ElementValue[] evalues;
/*     */     int j;
/*  50 */     byte type = input.readByte();
/*  51 */     switch (type) {
/*     */       case 66:
/*     */       case 67:
/*     */       case 68:
/*     */       case 70:
/*     */       case 73:
/*     */       case 74:
/*     */       case 83:
/*     */       case 90:
/*     */       case 115:
/*  61 */         return new SimpleElementValue(type, input.readUnsignedShort(), cpool);
/*     */       
/*     */       case 101:
/*  64 */         return new EnumElementValue(101, input.readUnsignedShort(), input.readUnsignedShort(), cpool);
/*     */       
/*     */       case 99:
/*  67 */         return new ClassElementValue(99, input.readUnsignedShort(), cpool);
/*     */ 
/*     */       
/*     */       case 64:
/*  71 */         return new AnnotationElementValue(64, AnnotationEntry.read(input, cpool, false), cpool);
/*     */       
/*     */       case 91:
/*  74 */         numArrayVals = input.readUnsignedShort();
/*  75 */         evalues = new ElementValue[numArrayVals];
/*  76 */         for (j = 0; j < numArrayVals; j++) {
/*  77 */           evalues[j] = readElementValue(input, cpool);
/*     */         }
/*  79 */         return new ArrayElementValue(91, evalues, cpool);
/*     */     } 
/*     */     
/*  82 */     throw new IllegalArgumentException("Unexpected element value kind in annotation: " + type);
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
/*     */   protected ElementValue(int type, ConstantPool cpool) {
/*  98 */     this.type = type;
/*  99 */     this.cpool = cpool;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract void dump(DataOutputStream paramDataOutputStream) throws IOException;
/*     */   
/*     */   final ConstantPool getConstantPool() {
/* 106 */     return this.cpool;
/*     */   }
/*     */   
/*     */   public int getElementValueType() {
/* 110 */     return this.type;
/*     */   }
/*     */ 
/*     */   
/*     */   final int getType() {
/* 115 */     return this.type;
/*     */   }
/*     */   
/*     */   public abstract String stringifyValue();
/*     */   
/*     */   public String toShortString() {
/* 121 */     return stringifyValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 126 */     return stringifyValue();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ElementValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */