/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.classfile.ConstantDouble;
/*     */ import org.apache.bcel.classfile.ConstantFloat;
/*     */ import org.apache.bcel.classfile.ConstantInteger;
/*     */ import org.apache.bcel.classfile.ConstantLong;
/*     */ import org.apache.bcel.classfile.ConstantUtf8;
/*     */ import org.apache.bcel.classfile.ElementValue;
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
/*     */ public class SimpleElementValueGen
/*     */   extends ElementValueGen
/*     */ {
/*     */   private final int idx;
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, boolean value) {
/*  40 */     super(type, cpGen);
/*  41 */     if (value) {
/*  42 */       this.idx = getConstantPool().addInteger(1);
/*     */     } else {
/*  44 */       this.idx = getConstantPool().addInteger(0);
/*     */     } 
/*     */   }
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, byte value) {
/*  49 */     super(type, cpGen);
/*  50 */     this.idx = getConstantPool().addInteger(value);
/*     */   }
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, char value) {
/*  54 */     super(type, cpGen);
/*  55 */     this.idx = getConstantPool().addInteger(value);
/*     */   }
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, double value) {
/*  59 */     super(type, cpGen);
/*  60 */     this.idx = getConstantPool().addDouble(value);
/*     */   }
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, float value) {
/*  64 */     super(type, cpGen);
/*  65 */     this.idx = getConstantPool().addFloat(value);
/*     */   }
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, int value) {
/*  69 */     super(type, cpGen);
/*  70 */     this.idx = getConstantPool().addInteger(value);
/*     */   }
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, long value) {
/*  74 */     super(type, cpGen);
/*  75 */     this.idx = getConstantPool().addLong(value);
/*     */   }
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, short value) {
/*  79 */     super(type, cpGen);
/*  80 */     this.idx = getConstantPool().addInteger(value);
/*     */   }
/*     */   
/*     */   public SimpleElementValueGen(int type, ConstantPoolGen cpGen, String value) {
/*  84 */     super(type, cpGen);
/*  85 */     this.idx = getConstantPool().addUtf8(value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected SimpleElementValueGen(int type, int idx, ConstantPoolGen cpGen) {
/*  95 */     super(type, cpGen);
/*  96 */     this.idx = idx;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SimpleElementValueGen(SimpleElementValue value, ConstantPoolGen cpool, boolean copyPoolEntries) {
/* 104 */     super(value.getElementValueType(), cpool);
/* 105 */     if (!copyPoolEntries) {
/*     */ 
/*     */       
/* 108 */       this.idx = value.getIndex();
/*     */     } else {
/* 110 */       switch (value.getElementValueType()) {
/*     */         case 115:
/* 112 */           this.idx = cpool.addUtf8(value.getValueString());
/*     */           return;
/*     */         case 73:
/* 115 */           this.idx = cpool.addInteger(value.getValueInt());
/*     */           return;
/*     */         case 66:
/* 118 */           this.idx = cpool.addInteger(value.getValueByte());
/*     */           return;
/*     */         case 67:
/* 121 */           this.idx = cpool.addInteger(value.getValueChar());
/*     */           return;
/*     */         case 74:
/* 124 */           this.idx = cpool.addLong(value.getValueLong());
/*     */           return;
/*     */         case 70:
/* 127 */           this.idx = cpool.addFloat(value.getValueFloat());
/*     */           return;
/*     */         case 68:
/* 130 */           this.idx = cpool.addDouble(value.getValueDouble());
/*     */           return;
/*     */         case 90:
/* 133 */           if (value.getValueBoolean()) {
/* 134 */             this.idx = cpool.addInteger(1);
/*     */           } else {
/* 136 */             this.idx = cpool.addInteger(0);
/*     */           } 
/*     */           return;
/*     */         case 83:
/* 140 */           this.idx = cpool.addInteger(value.getValueShort());
/*     */           return;
/*     */       } 
/* 143 */       throw new IllegalArgumentException("SimpleElementValueGen class does not know how to copy this type " + getElementValueType());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream dos) throws IOException {
/* 150 */     dos.writeByte(getElementValueType());
/* 151 */     switch (getElementValueType()) {
/*     */       case 66:
/*     */       case 67:
/*     */       case 68:
/*     */       case 70:
/*     */       case 73:
/*     */       case 74:
/*     */       case 83:
/*     */       case 90:
/*     */       case 115:
/* 161 */         dos.writeShort(this.idx);
/*     */         return;
/*     */     } 
/* 164 */     throw new IllegalStateException("SimpleElementValueGen doesnt know how to write out type " + getElementValueType());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ElementValue getElementValue() {
/* 173 */     return (ElementValue)new SimpleElementValue(getElementValueType(), this.idx, getConstantPool().getConstantPool());
/*     */   }
/*     */   
/*     */   public int getIndex() {
/* 177 */     return this.idx;
/*     */   }
/*     */   
/*     */   public int getValueInt() {
/* 181 */     if (getElementValueType() != 73) {
/* 182 */       throw new IllegalStateException("Dont call getValueString() on a non STRING ElementValue");
/*     */     }
/* 184 */     ConstantInteger c = (ConstantInteger)getConstantPool().getConstant(this.idx);
/* 185 */     return c.getBytes();
/*     */   }
/*     */   
/*     */   public String getValueString() {
/* 189 */     if (getElementValueType() != 115) {
/* 190 */       throw new IllegalStateException("Dont call getValueString() on a non STRING ElementValue");
/*     */     }
/* 192 */     ConstantUtf8 c = (ConstantUtf8)getConstantPool().getConstant(this.idx);
/* 193 */     return c.getBytes(); } public String stringifyValue() { ConstantInteger c; ConstantLong j; ConstantDouble d; ConstantFloat f;
/*     */     ConstantInteger s;
/*     */     ConstantInteger b;
/*     */     ConstantInteger ch;
/*     */     ConstantInteger bo;
/*     */     ConstantUtf8 cu8;
/* 199 */     switch (getElementValueType()) {
/*     */       case 73:
/* 201 */         c = (ConstantInteger)getConstantPool().getConstant(this.idx);
/* 202 */         return Integer.toString(c.getBytes());
/*     */       case 74:
/* 204 */         j = (ConstantLong)getConstantPool().getConstant(this.idx);
/* 205 */         return Long.toString(j.getBytes());
/*     */       case 68:
/* 207 */         d = (ConstantDouble)getConstantPool().getConstant(this.idx);
/* 208 */         return Double.toString(d.getBytes());
/*     */       case 70:
/* 210 */         f = (ConstantFloat)getConstantPool().getConstant(this.idx);
/* 211 */         return Float.toString(f.getBytes());
/*     */       case 83:
/* 213 */         s = (ConstantInteger)getConstantPool().getConstant(this.idx);
/* 214 */         return Integer.toString(s.getBytes());
/*     */       case 66:
/* 216 */         b = (ConstantInteger)getConstantPool().getConstant(this.idx);
/* 217 */         return Integer.toString(b.getBytes());
/*     */       case 67:
/* 219 */         ch = (ConstantInteger)getConstantPool().getConstant(this.idx);
/* 220 */         return Integer.toString(ch.getBytes());
/*     */       case 90:
/* 222 */         bo = (ConstantInteger)getConstantPool().getConstant(this.idx);
/* 223 */         if (bo.getBytes() == 0) {
/* 224 */           return "false";
/*     */         }
/* 226 */         return "true";
/*     */       case 115:
/* 228 */         cu8 = (ConstantUtf8)getConstantPool().getConstant(this.idx);
/* 229 */         return cu8.getBytes();
/*     */     } 
/* 231 */     throw new IllegalStateException("SimpleElementValueGen class does not know how to stringify type " + getElementValueType()); }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\SimpleElementValueGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */