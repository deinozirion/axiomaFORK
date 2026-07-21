/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ import org.apache.commons.lang3.ArrayUtils;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Code
/*     */   extends Attribute
/*     */ {
/*     */   private int maxStack;
/*     */   private int maxLocals;
/*     */   private byte[] code;
/*     */   private CodeException[] exceptionTable;
/*     */   private Attribute[] attributes;
/*     */   
/*     */   public Code(Code c) {
/*  53 */     this(c.getNameIndex(), c.getLength(), c.getMaxStack(), c.getMaxLocals(), c.getCode(), c.getExceptionTable(), c.getAttributes(), c.getConstantPool());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Code(int nameIndex, int length, DataInput file, ConstantPool constantPool) throws IOException {
/*  64 */     this(nameIndex, length, file.readUnsignedShort(), file.readUnsignedShort(), (byte[])null, (CodeException[])null, (Attribute[])null, constantPool);
/*  65 */     int codeLength = file.readInt();
/*  66 */     this.code = new byte[codeLength];
/*  67 */     file.readFully(this.code);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  72 */     int exceptionTableLength = file.readUnsignedShort();
/*  73 */     this.exceptionTable = new CodeException[exceptionTableLength];
/*  74 */     for (int i = 0; i < exceptionTableLength; i++) {
/*  75 */       this.exceptionTable[i] = new CodeException(file);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  80 */     int attributesCount = file.readUnsignedShort();
/*  81 */     this.attributes = new Attribute[attributesCount];
/*  82 */     for (int j = 0; j < attributesCount; j++) {
/*  83 */       this.attributes[j] = Attribute.readAttribute(file, constantPool);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  89 */     setLength(length);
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
/*     */   public Code(int nameIndex, int length, int maxStack, int maxLocals, byte[] code, CodeException[] exceptionTable, Attribute[] attributes, ConstantPool constantPool) {
/* 104 */     super((byte)2, nameIndex, length, constantPool);
/* 105 */     this.maxStack = maxStack;
/* 106 */     this.maxLocals = maxLocals;
/* 107 */     this.code = (code != null) ? code : ArrayUtils.EMPTY_BYTE_ARRAY;
/* 108 */     this.exceptionTable = (exceptionTable != null) ? exceptionTable : CodeException.EMPTY_CODE_EXCEPTION_ARRAY;
/* 109 */     this.attributes = (attributes != null) ? attributes : EMPTY_ARRAY;
/* 110 */     setLength(calculateLength());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor v) {
/* 121 */     v.visitCode(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int calculateLength() {
/* 129 */     int len = 0;
/* 130 */     if (this.attributes != null) {
/* 131 */       for (Attribute attribute : this.attributes) {
/* 132 */         len += attribute.getLength() + 6;
/*     */       }
/*     */     }
/* 135 */     return len + getInternalLength();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/* 145 */     Code c = (Code)clone();
/* 146 */     if (this.code != null) {
/* 147 */       c.code = (byte[])this.code.clone();
/*     */     }
/* 149 */     c.setConstantPool(constantPool);
/* 150 */     c.exceptionTable = new CodeException[this.exceptionTable.length];
/* 151 */     Arrays.setAll(c.exceptionTable, i -> this.exceptionTable[i].copy());
/* 152 */     c.attributes = new Attribute[this.attributes.length];
/* 153 */     Arrays.setAll(c.attributes, i -> this.attributes[i].copy(constantPool));
/* 154 */     return c;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 165 */     super.dump(file);
/* 166 */     file.writeShort(this.maxStack);
/* 167 */     file.writeShort(this.maxLocals);
/* 168 */     file.writeInt(this.code.length);
/* 169 */     file.write(this.code, 0, this.code.length);
/* 170 */     file.writeShort(this.exceptionTable.length);
/* 171 */     for (CodeException exception : this.exceptionTable) {
/* 172 */       exception.dump(file);
/*     */     }
/* 174 */     file.writeShort(this.attributes.length);
/* 175 */     for (Attribute attribute : this.attributes) {
/* 176 */       attribute.dump(file);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute[] getAttributes() {
/* 185 */     return this.attributes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getCode() {
/* 192 */     return this.code;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CodeException[] getExceptionTable() {
/* 200 */     return this.exceptionTable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int getInternalLength() {
/* 207 */     return 8 + this.code.length + 2 + 8 * ((this.exceptionTable == null) ? 0 : this.exceptionTable.length) + 2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LineNumberTable getLineNumberTable() {
/* 218 */     for (Attribute attribute : this.attributes) {
/* 219 */       if (attribute instanceof LineNumberTable) {
/* 220 */         return (LineNumberTable)attribute;
/*     */       }
/*     */     } 
/* 223 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LocalVariableTable getLocalVariableTable() {
/* 230 */     for (Attribute attribute : this.attributes) {
/* 231 */       if (attribute instanceof LocalVariableTable) {
/* 232 */         return (LocalVariableTable)attribute;
/*     */       }
/*     */     } 
/* 235 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxLocals() {
/* 242 */     return this.maxLocals;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxStack() {
/* 249 */     return this.maxStack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAttributes(Attribute[] attributes) {
/* 256 */     this.attributes = (attributes != null) ? attributes : EMPTY_ARRAY;
/* 257 */     setLength(calculateLength());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCode(byte[] code) {
/* 264 */     this.code = (code != null) ? code : ArrayUtils.EMPTY_BYTE_ARRAY;
/* 265 */     setLength(calculateLength());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setExceptionTable(CodeException[] exceptionTable) {
/* 272 */     this.exceptionTable = (exceptionTable != null) ? exceptionTable : CodeException.EMPTY_CODE_EXCEPTION_ARRAY;
/* 273 */     setLength(calculateLength());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxLocals(int maxLocals) {
/* 280 */     this.maxLocals = maxLocals;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxStack(int maxStack) {
/* 287 */     this.maxStack = maxStack;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 295 */     return toString(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString(boolean verbose) {
/* 302 */     StringBuilder buf = new StringBuilder(100);
/* 303 */     buf.append("Code(maxStack = ").append(this.maxStack).append(", maxLocals = ").append(this.maxLocals).append(", code_length = ").append(this.code.length).append(")\n")
/* 304 */       .append(Utility.codeToString(this.code, getConstantPool(), 0, -1, verbose));
/* 305 */     if (this.exceptionTable.length > 0) {
/* 306 */       buf.append("\nException handler(s) = \n").append("From\tTo\tHandler\tType\n");
/* 307 */       for (CodeException exception : this.exceptionTable) {
/* 308 */         buf.append(exception.toString(getConstantPool(), verbose)).append("\n");
/*     */       }
/*     */     } 
/* 311 */     if (this.attributes.length > 0) {
/* 312 */       buf.append("\nAttribute(s) = ");
/* 313 */       for (Attribute attribute : this.attributes) {
/* 314 */         buf.append("\n").append(attribute.getName()).append(":");
/* 315 */         buf.append("\n").append(attribute);
/*     */       } 
/*     */     } 
/* 318 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Code.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */