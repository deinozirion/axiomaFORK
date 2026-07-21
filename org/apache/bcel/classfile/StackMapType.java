/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.Const;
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
/*     */ public final class StackMapType
/*     */   implements Cloneable
/*     */ {
/*     */   private byte type;
/*  35 */   private int index = -1;
/*     */ 
/*     */   
/*     */   private ConstantPool constantPool;
/*     */ 
/*     */ 
/*     */   
/*     */   public StackMapType(byte type, int index, ConstantPool constantPool) {
/*  43 */     if (type < 0 || type > 8) {
/*  44 */       throw new IllegalArgumentException("Illegal type for StackMapType: " + type);
/*     */     }
/*  46 */     this.type = type;
/*  47 */     this.index = index;
/*  48 */     this.constantPool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   StackMapType(DataInput file, ConstantPool constantPool) throws IOException {
/*  58 */     this(file.readByte(), -1, constantPool);
/*  59 */     if (hasIndex()) {
/*  60 */       this.index = file.readShort();
/*     */     }
/*  62 */     this.constantPool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StackMapType copy() {
/*     */     try {
/*  70 */       return (StackMapType)clone();
/*  71 */     } catch (CloneNotSupportedException cloneNotSupportedException) {
/*     */ 
/*     */       
/*  74 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/*  84 */     file.writeByte(this.type);
/*  85 */     if (hasIndex()) {
/*  86 */       file.writeShort(getIndex());
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool getConstantPool() {
/*  94 */     return this.constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getIndex() {
/* 102 */     return this.index;
/*     */   }
/*     */   
/*     */   public byte getType() {
/* 106 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasIndex() {
/* 113 */     return (this.type == 7 || this.type == 8);
/*     */   }
/*     */   
/*     */   private String printIndex() {
/* 117 */     if (this.type == 7) {
/* 118 */       if (this.index < 0) {
/* 119 */         return ", class=<unknown>";
/*     */       }
/* 121 */       return ", class=" + this.constantPool.constantToString(this.index, (byte)7);
/*     */     } 
/* 123 */     if (this.type == 8) {
/* 124 */       return ", offset=" + this.index;
/*     */     }
/* 126 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setConstantPool(ConstantPool constantPool) {
/* 133 */     this.constantPool = constantPool;
/*     */   }
/*     */   
/*     */   public void setIndex(int t) {
/* 137 */     this.index = t;
/*     */   }
/*     */   
/*     */   public void setType(byte t) {
/* 141 */     if (t < 0 || t > 8) {
/* 142 */       throw new IllegalArgumentException("Illegal type for StackMapType: " + t);
/*     */     }
/* 144 */     this.type = t;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 152 */     return "(type=" + Const.getItemName(this.type) + printIndex() + ")";
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\StackMapType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */