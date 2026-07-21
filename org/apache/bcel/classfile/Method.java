/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.IOException;
/*     */ import java.util.Objects;
/*     */ import org.apache.bcel.generic.Type;
/*     */ import org.apache.bcel.util.BCELComparator;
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
/*     */ public final class Method
/*     */   extends FieldOrMethod
/*     */ {
/*  37 */   public static final Method[] EMPTY_ARRAY = new Method[0];
/*     */   
/*  39 */   private static BCELComparator bcelComparator = new BCELComparator()
/*     */     {
/*     */       public boolean equals(Object o1, Object o2)
/*     */       {
/*  43 */         Method THIS = (Method)o1;
/*  44 */         Method THAT = (Method)o2;
/*  45 */         return (Objects.equals(THIS.getName(), THAT.getName()) && Objects.equals(THIS.getSignature(), THAT.getSignature()));
/*     */       }
/*     */ 
/*     */       
/*     */       public int hashCode(Object o) {
/*  50 */         Method THIS = (Method)o;
/*  51 */         return THIS.getSignature().hashCode() ^ THIS.getName().hashCode();
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  58 */   static final Method[] EMPTY_METHOD_ARRAY = new Method[0];
/*     */   
/*     */   private ParameterAnnotationEntry[] parameterAnnotationEntries;
/*     */ 
/*     */   
/*     */   public static BCELComparator getComparator() {
/*  64 */     return bcelComparator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setComparator(BCELComparator comparator) {
/*  71 */     bcelComparator = comparator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Method(DataInput file, ConstantPool constantPool) throws IOException, ClassFormatException {
/*  91 */     super(file, constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method(int accessFlags, int nameIndex, int signatureIndex, Attribute[] attributes, ConstantPool constantPool) {
/* 102 */     super(accessFlags, nameIndex, signatureIndex, attributes, constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method(Method c) {
/* 110 */     super(c);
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
/* 121 */     v.visitMethod(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method copy(ConstantPool constantPool) {
/* 128 */     return (Method)copy_(constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 139 */     return bcelComparator.equals(this, obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type[] getArgumentTypes() {
/* 146 */     return Type.getArgumentTypes(getSignature());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Code getCode() {
/* 153 */     for (Attribute attribute : getAttributes()) {
/* 154 */       if (attribute instanceof Code) {
/* 155 */         return (Code)attribute;
/*     */       }
/*     */     } 
/* 158 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExceptionTable getExceptionTable() {
/* 166 */     for (Attribute attribute : getAttributes()) {
/* 167 */       if (attribute instanceof ExceptionTable) {
/* 168 */         return (ExceptionTable)attribute;
/*     */       }
/*     */     } 
/* 171 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LineNumberTable getLineNumberTable() {
/* 178 */     Code code = getCode();
/* 179 */     if (code == null) {
/* 180 */       return null;
/*     */     }
/* 182 */     return code.getLineNumberTable();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LocalVariableTable getLocalVariableTable() {
/* 189 */     Code code = getCode();
/* 190 */     if (code == null) {
/* 191 */       return null;
/*     */     }
/* 193 */     return code.getLocalVariableTable();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ParameterAnnotationEntry[] getParameterAnnotationEntries() {
/* 201 */     if (this.parameterAnnotationEntries == null) {
/* 202 */       this.parameterAnnotationEntries = ParameterAnnotationEntry.createParameterAnnotationEntries(getAttributes());
/*     */     }
/* 204 */     return this.parameterAnnotationEntries;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getReturnType() {
/* 211 */     return Type.getReturnType(getSignature());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 222 */     return bcelComparator.hashCode(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 233 */     String access = Utility.accessToString(getAccessFlags());
/*     */     
/* 235 */     ConstantUtf8 c = getConstantPool().getConstantUtf8(getSignatureIndex());
/* 236 */     String signature = c.getBytes();
/* 237 */     c = getConstantPool().getConstantUtf8(getNameIndex());
/* 238 */     String name = c.getBytes();
/* 239 */     signature = Utility.methodSignatureToString(signature, name, access, true, getLocalVariableTable());
/* 240 */     StringBuilder buf = new StringBuilder(signature);
/* 241 */     for (Attribute attribute : getAttributes()) {
/* 242 */       if (!(attribute instanceof Code) && !(attribute instanceof ExceptionTable)) {
/* 243 */         buf.append(" [").append(attribute).append("]");
/*     */       }
/*     */     } 
/* 246 */     ExceptionTable e = getExceptionTable();
/* 247 */     if (e != null) {
/* 248 */       String str = e.toString();
/* 249 */       if (!str.isEmpty()) {
/* 250 */         buf.append("\n\t\tthrows ").append(str);
/*     */       }
/*     */     } 
/* 253 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Method.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */