/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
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
/*     */ public abstract class FieldOrMethod
/*     */   extends AccessFlags
/*     */   implements Cloneable, Node
/*     */ {
/*     */   @java.lang.Deprecated
/*     */   protected int name_index;
/*     */   @java.lang.Deprecated
/*     */   protected int signature_index;
/*     */   @java.lang.Deprecated
/*     */   protected Attribute[] attributes;
/*     */   @java.lang.Deprecated
/*     */   protected int attributes_count;
/*     */   private AnnotationEntry[] annotationEntries;
/*     */   @java.lang.Deprecated
/*     */   protected ConstantPool constant_pool;
/*     */   private String signatureAttributeString;
/*     */   private boolean searchedForSignatureAttribute;
/*     */   
/*     */   FieldOrMethod() {}
/*     */   
/*     */   protected FieldOrMethod(DataInput file, ConstantPool constantPool) throws IOException {
/*  76 */     this(file.readUnsignedShort(), file.readUnsignedShort(), file.readUnsignedShort(), null, constantPool);
/*  77 */     int attributesCount = file.readUnsignedShort();
/*  78 */     this.attributes = new Attribute[attributesCount];
/*  79 */     for (int i = 0; i < attributesCount; i++) {
/*  80 */       this.attributes[i] = Attribute.readAttribute(file, constantPool);
/*     */     }
/*  82 */     this.attributes_count = attributesCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @java.lang.Deprecated
/*     */   protected FieldOrMethod(DataInputStream file, ConstantPool constantPool) throws IOException {
/*  94 */     this(file, constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected FieldOrMethod(FieldOrMethod c) {
/* 102 */     this(c.getAccessFlags(), c.getNameIndex(), c.getSignatureIndex(), c.getAttributes(), c.getConstantPool());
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
/*     */   protected FieldOrMethod(int accessFlags, int nameIndex, int signatureIndex, Attribute[] attributes, ConstantPool constantPool) {
/* 114 */     super(accessFlags);
/* 115 */     this.name_index = nameIndex;
/* 116 */     this.signature_index = signatureIndex;
/* 117 */     this.constant_pool = constantPool;
/* 118 */     setAttributes(attributes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected FieldOrMethod copy_(ConstantPool constantPool) {
/*     */     try {
/* 126 */       FieldOrMethod c = (FieldOrMethod)clone();
/* 127 */       c.constant_pool = constantPool;
/* 128 */       c.attributes = new Attribute[this.attributes.length];
/* 129 */       c.attributes_count = this.attributes_count;
/* 130 */       Arrays.setAll(c.attributes, i -> this.attributes[i].copy(constantPool));
/* 131 */       return c;
/* 132 */     } catch (CloneNotSupportedException e) {
/* 133 */       throw new IllegalStateException(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void dump(DataOutputStream file) throws IOException {
/* 144 */     file.writeShort(getAccessFlags());
/* 145 */     file.writeShort(this.name_index);
/* 146 */     file.writeShort(this.signature_index);
/* 147 */     file.writeShort(this.attributes_count);
/* 148 */     if (this.attributes != null) {
/* 149 */       for (Attribute attribute : this.attributes) {
/* 150 */         attribute.dump(file);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnnotationEntry[] getAnnotationEntries() {
/* 160 */     if (this.annotationEntries == null) {
/* 161 */       this.annotationEntries = AnnotationEntry.createAnnotationEntries(getAttributes());
/*     */     }
/*     */     
/* 164 */     return this.annotationEntries;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final Attribute[] getAttributes() {
/* 171 */     return this.attributes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final ConstantPool getConstantPool() {
/* 178 */     return this.constant_pool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getGenericSignature() {
/* 189 */     if (!this.searchedForSignatureAttribute) {
/* 190 */       boolean found = false;
/* 191 */       for (int i = 0; !found && i < this.attributes.length; i++) {
/* 192 */         if (this.attributes[i] instanceof Signature) {
/* 193 */           this.signatureAttributeString = ((Signature)this.attributes[i]).getSignature();
/* 194 */           found = true;
/*     */         } 
/*     */       } 
/* 197 */       this.searchedForSignatureAttribute = true;
/*     */     } 
/* 199 */     return this.signatureAttributeString;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getName() {
/* 206 */     return this.constant_pool.getConstantUtf8(this.name_index).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNameIndex() {
/* 213 */     return this.name_index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getSignature() {
/* 220 */     return this.constant_pool.getConstantUtf8(this.signature_index).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getSignatureIndex() {
/* 227 */     return this.signature_index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setAttributes(Attribute[] attributes) {
/* 234 */     this.attributes = attributes;
/* 235 */     this.attributes_count = (attributes != null) ? attributes.length : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setConstantPool(ConstantPool constantPool) {
/* 242 */     this.constant_pool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setNameIndex(int nameIndex) {
/* 249 */     this.name_index = nameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setSignatureIndex(int signatureIndex) {
/* 256 */     this.signature_index = signatureIndex;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\FieldOrMethod.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */