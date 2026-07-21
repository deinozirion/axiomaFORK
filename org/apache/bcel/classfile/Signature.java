/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.nio.charset.StandardCharsets;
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
/*     */ public final class Signature
/*     */   extends Attribute
/*     */ {
/*     */   private int signatureIndex;
/*     */   
/*     */   private static final class MyByteArrayInputStream
/*     */     extends ByteArrayInputStream
/*     */   {
/*     */     MyByteArrayInputStream(String data) {
/*  40 */       super(data.getBytes(StandardCharsets.UTF_8));
/*     */     }
/*     */     
/*     */     String getData() {
/*  44 */       return new String(this.buf, StandardCharsets.UTF_8);
/*     */     }
/*     */     
/*     */     void unread() {
/*  48 */       if (this.pos > 0) {
/*  49 */         this.pos--;
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   private static boolean identStart(int ch) {
/*  55 */     return (ch == 84 || ch == 76);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isActualParameterList(String s) {
/*  60 */     return (s.startsWith("L") && s.endsWith(">;"));
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isFormalParameterList(String s) {
/*  65 */     return (s.startsWith("<") && s.indexOf(':') > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void matchGJIdent(MyByteArrayInputStream in, StringBuilder buf) {
/*  70 */     matchIdent(in, buf);
/*  71 */     int ch = in.read();
/*  72 */     if (ch == 60 || ch == 40) {
/*     */       
/*  74 */       buf.append((char)ch);
/*  75 */       matchGJIdent(in, buf);
/*  76 */       while ((ch = in.read()) != 62 && ch != 41) {
/*  77 */         if (ch == -1) {
/*  78 */           throw new IllegalArgumentException("Illegal signature: " + in.getData() + " reaching EOF");
/*     */         }
/*     */         
/*  81 */         buf.append(", ");
/*  82 */         in.unread();
/*  83 */         matchGJIdent(in, buf);
/*     */       } 
/*     */       
/*  86 */       buf.append((char)ch);
/*     */     } else {
/*  88 */       in.unread();
/*     */     } 
/*  90 */     ch = in.read();
/*  91 */     if (identStart(ch)) {
/*  92 */       in.unread();
/*  93 */       matchGJIdent(in, buf);
/*  94 */     } else if (ch == 41) {
/*  95 */       in.unread();
/*  96 */     } else if (ch != 59) {
/*  97 */       throw new IllegalArgumentException("Illegal signature: " + in.getData() + " read " + (char)ch);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void matchIdent(MyByteArrayInputStream in, StringBuilder buf) {
/*     */     int ch;
/* 103 */     if ((ch = in.read()) == -1) {
/* 104 */       throw new IllegalArgumentException("Illegal signature: " + in.getData() + " no ident, reaching EOF");
/*     */     }
/*     */     
/* 107 */     if (!identStart(ch)) {
/* 108 */       StringBuilder stringBuilder = new StringBuilder();
/* 109 */       int count = 1;
/* 110 */       while (Character.isJavaIdentifierPart((char)ch)) {
/* 111 */         stringBuilder.append((char)ch);
/* 112 */         count++;
/* 113 */         ch = in.read();
/*     */       } 
/* 115 */       if (ch == 58) {
/* 116 */         int skipExpected = "Ljava/lang/Object".length();
/* 117 */         long skipActual = in.skip(skipExpected);
/* 118 */         if (skipActual != skipExpected) {
/* 119 */           throw new IllegalStateException(String.format("Unexpected skip: expected=%,d, actual=%,d", new Object[] { Integer.valueOf(skipExpected), Long.valueOf(skipActual) }));
/*     */         }
/* 121 */         buf.append(stringBuilder);
/* 122 */         ch = in.read();
/* 123 */         in.unread();
/*     */       } else {
/*     */         
/* 126 */         for (int i = 0; i < count; i++) {
/* 127 */           in.unread();
/*     */         }
/*     */       } 
/*     */       return;
/*     */     } 
/* 132 */     StringBuilder buf2 = new StringBuilder();
/* 133 */     ch = in.read();
/*     */     do {
/* 135 */       buf2.append((char)ch);
/* 136 */       ch = in.read();
/*     */     }
/* 138 */     while (ch != -1 && (Character.isJavaIdentifierPart((char)ch) || ch == 47));
/* 139 */     buf.append(Utility.pathToPackage(buf2.toString()));
/*     */     
/* 141 */     if (ch != -1) {
/* 142 */       in.unread();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static String translate(String s) {
/* 148 */     StringBuilder buf = new StringBuilder();
/* 149 */     matchGJIdent(new MyByteArrayInputStream(s), buf);
/* 150 */     return buf.toString();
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
/*     */   Signature(int nameIndex, int length, DataInput input, ConstantPool constantPool) throws IOException {
/* 165 */     this(nameIndex, length, input.readUnsignedShort(), constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Signature(int nameIndex, int length, int signatureIndex, ConstantPool constantPool) {
/* 175 */     super((byte)10, nameIndex, length, constantPool);
/* 176 */     this.signatureIndex = signatureIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Signature(Signature c) {
/* 184 */     this(c.getNameIndex(), c.getLength(), c.getSignatureIndex(), c.getConstantPool());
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
/*     */   public void accept(Visitor v) {
/* 196 */     v.visitSignature(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute copy(ConstantPool constantPool) {
/* 204 */     return (Attribute)clone();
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
/* 215 */     super.dump(file);
/* 216 */     file.writeShort(this.signatureIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSignature() {
/* 223 */     return getConstantPool().getConstantUtf8(this.signatureIndex).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSignatureIndex() {
/* 230 */     return this.signatureIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSignatureIndex(int signatureIndex) {
/* 237 */     this.signatureIndex = signatureIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 245 */     String s = getSignature();
/* 246 */     return "Signature: " + s;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Signature.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */