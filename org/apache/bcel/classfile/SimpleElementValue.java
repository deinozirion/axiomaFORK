/*     */ package org.apache.bcel.classfile;
/*     */ 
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
/*     */ public class SimpleElementValue
/*     */   extends ElementValue
/*     */ {
/*     */   private int index;
/*     */   
/*     */   public SimpleElementValue(int type, int index, ConstantPool cpool) {
/*  31 */     super(type, cpool);
/*  32 */     this.index = index;
/*     */   }
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream dos) throws IOException {
/*  37 */     int type = getType();
/*  38 */     dos.writeByte(type);
/*  39 */     switch (type) {
/*     */       case 66:
/*     */       case 67:
/*     */       case 68:
/*     */       case 70:
/*     */       case 73:
/*     */       case 74:
/*     */       case 83:
/*     */       case 90:
/*     */       case 115:
/*  49 */         dos.writeShort(getIndex());
/*     */         return;
/*     */     } 
/*  52 */     throw new IllegalStateException("SimpleElementValue doesnt know how to write out type " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIndex() {
/*  60 */     return this.index;
/*     */   }
/*     */   
/*     */   public boolean getValueBoolean() {
/*  64 */     if (getType() != 90) {
/*  65 */       throw new IllegalStateException("Dont call getValueBoolean() on a non BOOLEAN ElementValue");
/*     */     }
/*  67 */     ConstantInteger bo = getConstantPool().<ConstantInteger>getConstant(getIndex());
/*  68 */     return (bo.getBytes() != 0);
/*     */   }
/*     */   
/*     */   public byte getValueByte() {
/*  72 */     if (getType() != 66) {
/*  73 */       throw new IllegalStateException("Dont call getValueByte() on a non BYTE ElementValue");
/*     */     }
/*  75 */     return (byte)getConstantPool().getConstantInteger(getIndex()).getBytes();
/*     */   }
/*     */   
/*     */   public char getValueChar() {
/*  79 */     if (getType() != 67) {
/*  80 */       throw new IllegalStateException("Dont call getValueChar() on a non CHAR ElementValue");
/*     */     }
/*  82 */     return (char)getConstantPool().getConstantInteger(getIndex()).getBytes();
/*     */   }
/*     */   
/*     */   public double getValueDouble() {
/*  86 */     if (getType() != 68) {
/*  87 */       throw new IllegalStateException("Dont call getValueDouble() on a non DOUBLE ElementValue");
/*     */     }
/*  89 */     ConstantDouble d = getConstantPool().<ConstantDouble>getConstant(getIndex());
/*  90 */     return d.getBytes();
/*     */   }
/*     */   
/*     */   public float getValueFloat() {
/*  94 */     if (getType() != 70) {
/*  95 */       throw new IllegalStateException("Dont call getValueFloat() on a non FLOAT ElementValue");
/*     */     }
/*  97 */     ConstantFloat f = getConstantPool().<ConstantFloat>getConstant(getIndex());
/*  98 */     return f.getBytes();
/*     */   }
/*     */   
/*     */   public int getValueInt() {
/* 102 */     if (getType() != 73) {
/* 103 */       throw new IllegalStateException("Dont call getValueString() on a non STRING ElementValue");
/*     */     }
/* 105 */     return getConstantPool().getConstantInteger(getIndex()).getBytes();
/*     */   }
/*     */   
/*     */   public long getValueLong() {
/* 109 */     if (getType() != 74) {
/* 110 */       throw new IllegalStateException("Dont call getValueLong() on a non LONG ElementValue");
/*     */     }
/* 112 */     ConstantLong j = getConstantPool().<ConstantLong>getConstant(getIndex());
/* 113 */     return j.getBytes();
/*     */   }
/*     */   
/*     */   public short getValueShort() {
/* 117 */     if (getType() != 83) {
/* 118 */       throw new IllegalStateException("Dont call getValueShort() on a non SHORT ElementValue");
/*     */     }
/* 120 */     ConstantInteger s = getConstantPool().<ConstantInteger>getConstant(getIndex());
/* 121 */     return (short)s.getBytes();
/*     */   }
/*     */   
/*     */   public String getValueString() {
/* 125 */     if (getType() != 115) {
/* 126 */       throw new IllegalStateException("Dont call getValueString() on a non STRING ElementValue");
/*     */     }
/* 128 */     return getConstantPool().getConstantUtf8(getIndex()).getBytes();
/*     */   }
/*     */   
/*     */   public void setIndex(int index) {
/* 132 */     this.index = index;
/*     */   } public String stringifyValue() {
/*     */     ConstantLong j;
/*     */     ConstantDouble d;
/*     */     ConstantFloat f;
/*     */     ConstantInteger s, b, ch, bo;
/* 138 */     ConstantPool cpool = getConstantPool();
/* 139 */     int type = getType();
/* 140 */     switch (type) {
/*     */       case 73:
/* 142 */         return Integer.toString(cpool.getConstantInteger(getIndex()).getBytes());
/*     */       case 74:
/* 144 */         j = cpool.<ConstantLong>getConstant(getIndex(), (byte)5, ConstantLong.class);
/* 145 */         return Long.toString(j.getBytes());
/*     */       case 68:
/* 147 */         d = cpool.<ConstantDouble>getConstant(getIndex(), (byte)6, ConstantDouble.class);
/* 148 */         return Double.toString(d.getBytes());
/*     */       case 70:
/* 150 */         f = cpool.<ConstantFloat>getConstant(getIndex(), (byte)4, ConstantFloat.class);
/* 151 */         return Float.toString(f.getBytes());
/*     */       case 83:
/* 153 */         s = cpool.getConstantInteger(getIndex());
/* 154 */         return Integer.toString(s.getBytes());
/*     */       case 66:
/* 156 */         b = cpool.getConstantInteger(getIndex());
/* 157 */         return Integer.toString(b.getBytes());
/*     */       case 67:
/* 159 */         ch = cpool.getConstantInteger(getIndex());
/* 160 */         return String.valueOf((char)ch.getBytes());
/*     */       case 90:
/* 162 */         bo = cpool.getConstantInteger(getIndex());
/* 163 */         if (bo.getBytes() == 0) {
/* 164 */           return "false";
/*     */         }
/* 166 */         return "true";
/*     */       case 115:
/* 168 */         return cpool.getConstantUtf8(getIndex()).getBytes();
/*     */     } 
/* 170 */     throw new IllegalStateException("SimpleElementValue class does not know how to stringify type " + type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 176 */     return stringifyValue();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\SimpleElementValue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */