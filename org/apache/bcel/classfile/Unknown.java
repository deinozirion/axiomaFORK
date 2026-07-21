/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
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
/*     */ public final class Unknown
/*     */   extends Attribute
/*     */ {
/*  40 */   private static final Unknown[] EMPTY_ARRAY = new Unknown[0];
/*     */   
/*  42 */   private static final Map<String, Unknown> UNKNOWN_ATTRIBUTES = new HashMap<>();
/*     */   
/*     */   private byte[] bytes;
/*     */   private final String name;
/*     */   
/*     */   static Unknown[] getUnknownAttributes() {
/*     */     try {
/*  49 */       return (Unknown[])UNKNOWN_ATTRIBUTES.values().toArray((Object[])EMPTY_ARRAY);
/*     */     } finally {
/*     */       
/*  52 */       UNKNOWN_ATTRIBUTES.clear();
/*     */     } 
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
/*     */   public Unknown(int nameIndex, int length, byte[] bytes, ConstantPool constantPool) {
/*  69 */     super((byte)-1, nameIndex, length, constantPool);
/*  70 */     this.bytes = bytes;
/*  71 */     this.name = constantPool.getConstantUtf8(nameIndex).getBytes();
/*  72 */     UNKNOWN_ATTRIBUTES.put(this.name, this);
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
/*     */   Unknown(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/*  85 */     this(nameIndex, length, (byte[])null, constantPool);
/*  86 */     if (length > 0) {
/*  87 */       this.bytes = new byte[length];
/*  88 */       input.readFully(this.bytes);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Unknown(Unknown c) {
/*  97 */     this(c.getNameIndex(), c.getLength(), c.getBytes(), c.getConstantPool());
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
/* 108 */     v.visitUnknown(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/* 116 */     Unknown c = (Unknown)clone();
/* 117 */     if (this.bytes != null) {
/* 118 */       c.bytes = (byte[])this.bytes.clone();
/*     */     }
/* 120 */     c.setConstantPool(constantPool);
/* 121 */     return c;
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
/* 132 */     super.dump(file);
/* 133 */     if (getLength() > 0) {
/* 134 */       file.write(this.bytes, 0, getLength());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getBytes() {
/* 142 */     return this.bytes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 150 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBytes(byte[] bytes) {
/* 157 */     this.bytes = bytes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*     */     String hex;
/* 165 */     if (getLength() == 0 || this.bytes == null) {
/* 166 */       return "(Unknown attribute " + this.name + ")";
/*     */     }
/*     */     
/* 169 */     int limit = 10;
/* 170 */     if (getLength() > 10) {
/* 171 */       byte[] tmp = Arrays.copyOf(this.bytes, 10);
/* 172 */       hex = Utility.toHexString(tmp) + "... (truncated)";
/*     */     } else {
/* 174 */       hex = Utility.toHexString(this.bytes);
/*     */     } 
/* 176 */     return "(Unknown attribute " + this.name + ": " + hex + ")";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Unknown.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */