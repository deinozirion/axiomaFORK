/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.nio.charset.Charset;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.classfile.Constant;
/*     */ import org.apache.bcel.classfile.ConstantClass;
/*     */ import org.apache.bcel.classfile.ConstantFieldref;
/*     */ import org.apache.bcel.classfile.ConstantInterfaceMethodref;
/*     */ import org.apache.bcel.classfile.ConstantMethodref;
/*     */ import org.apache.bcel.classfile.ConstantNameAndType;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.ConstantString;
/*     */ import org.apache.bcel.classfile.Method;
/*     */ import org.apache.bcel.classfile.Utility;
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
/*     */ final class ConstantHTML
/*     */ {
/*     */   private final String className;
/*     */   private final String classPackage;
/*     */   private final ConstantPool constantPool;
/*     */   private final PrintWriter printWriter;
/*     */   private final String[] constantRef;
/*     */   private final Constant[] constants;
/*     */   private final Method[] methods;
/*     */   
/*     */   ConstantHTML(String dir, String className, String classPackage, Method[] methods, ConstantPool constantPool, Charset charset) throws FileNotFoundException, UnsupportedEncodingException {
/*  51 */     this.className = className;
/*  52 */     this.classPackage = classPackage;
/*  53 */     this.constantPool = constantPool;
/*  54 */     this.methods = methods;
/*  55 */     this.constants = constantPool.getConstantPool();
/*  56 */     try (PrintWriter newPrintWriter = new PrintWriter(dir + className + "_cp.html", charset.name())) {
/*  57 */       this.printWriter = newPrintWriter;
/*  58 */       this.constantRef = new String[this.constants.length];
/*  59 */       this.constantRef[0] = "&lt;unknown&gt;";
/*  60 */       this.printWriter.print("<HTML><head><meta charset=\"");
/*  61 */       this.printWriter.print(charset.name());
/*  62 */       this.printWriter.println("\"></head>");
/*  63 */       this.printWriter.println("<BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");
/*     */       
/*  65 */       for (int i = 1; i < this.constants.length; i++) {
/*  66 */         if (i % 2 == 0) {
/*  67 */           this.printWriter.print("<TR BGCOLOR=\"#C0C0C0\"><TD>");
/*     */         } else {
/*  69 */           this.printWriter.print("<TR BGCOLOR=\"#A0A0A0\"><TD>");
/*     */         } 
/*  71 */         if (this.constants[i] != null) {
/*  72 */           writeConstant(i);
/*     */         }
/*  74 */         this.printWriter.print("</TD></TR>\n");
/*     */       } 
/*  76 */       this.printWriter.println("</TABLE></BODY></HTML>");
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getMethodNumber(String str) {
/*  81 */     for (int i = 0; i < this.methods.length; i++) {
/*  82 */       String cmp = this.methods[i].getName() + this.methods[i].getSignature();
/*  83 */       if (cmp.equals(str)) {
/*  84 */         return i;
/*     */       }
/*     */     } 
/*  87 */     return -1;
/*     */   }
/*     */   
/*     */   String referenceConstant(int index) {
/*  91 */     return this.constantRef[index]; } private void writeConstant(int index) { int classIndex, nameIndex; String ref, methodName, htmlMethodName, methodClass, shortMethodClass; ConstantNameAndType c2; String signature, args[], type, retType; StringBuilder buf; int i; String argTypes; ConstantFieldref c3; String fieldClass, shortFieldClass, fieldName; ConstantClass c4; String className2, shortClassName; ConstantString c5;
/*     */     String str;
/*     */     ConstantNameAndType c6;
/*     */     int signatureIndex;
/*  95 */     byte tag = this.constants[index].getTag();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     this.printWriter.println("<H4> <A NAME=cp" + index + ">" + index + "</A> " + Const.getConstantName(tag) + "</H4>");
/*     */ 
/*     */ 
/*     */     
/* 104 */     switch (tag) {
/*     */       
/*     */       case 10:
/*     */       case 11:
/* 108 */         if (tag == 10) {
/* 109 */           ConstantMethodref c = (ConstantMethodref)this.constantPool.getConstant(index, (byte)10, ConstantMethodref.class);
/* 110 */           classIndex = c.getClassIndex();
/* 111 */           nameIndex = c.getNameAndTypeIndex();
/*     */         } else {
/* 113 */           ConstantInterfaceMethodref c1 = (ConstantInterfaceMethodref)this.constantPool.getConstant(index, (byte)11, ConstantInterfaceMethodref.class);
/* 114 */           classIndex = c1.getClassIndex();
/* 115 */           nameIndex = c1.getNameAndTypeIndex();
/*     */         } 
/*     */         
/* 118 */         methodName = this.constantPool.constantToString(nameIndex, (byte)12);
/* 119 */         htmlMethodName = Class2HTML.toHTML(methodName);
/*     */         
/* 121 */         methodClass = this.constantPool.constantToString(classIndex, (byte)7);
/* 122 */         shortMethodClass = Utility.compactClassName(methodClass);
/* 123 */         shortMethodClass = Utility.compactClassName(shortMethodClass, this.classPackage + ".", true);
/*     */         
/* 125 */         c2 = (ConstantNameAndType)this.constantPool.getConstant(nameIndex, (byte)12, ConstantNameAndType.class);
/* 126 */         signature = this.constantPool.constantToString(c2.getSignatureIndex(), (byte)1);
/*     */         
/* 128 */         args = Utility.methodSignatureArgumentTypes(signature, false);
/*     */         
/* 130 */         type = Utility.methodSignatureReturnType(signature, false);
/* 131 */         retType = Class2HTML.referenceType(type);
/* 132 */         buf = new StringBuilder("(");
/* 133 */         for (i = 0; i < args.length; i++) {
/* 134 */           buf.append(Class2HTML.referenceType(args[i]));
/* 135 */           if (i < args.length - 1) {
/* 136 */             buf.append(",&nbsp;");
/*     */           }
/*     */         } 
/* 139 */         buf.append(")");
/* 140 */         argTypes = buf.toString();
/* 141 */         if (methodClass.equals(this.className)) {
/* 142 */           ref = "<A HREF=\"" + this.className + "_code.html#method" + getMethodNumber(methodName + signature) + "\" TARGET=Code>" + htmlMethodName + "</A>";
/*     */         } else {
/* 144 */           ref = "<A HREF=\"" + methodClass + ".html\" TARGET=_top>" + shortMethodClass + "</A>." + htmlMethodName;
/*     */         } 
/* 146 */         this.constantRef[index] = retType + "&nbsp;<A HREF=\"" + this.className + "_cp.html#cp" + classIndex + "\" TARGET=Constants>" + shortMethodClass + "</A>.<A HREF=\"" + this.className + "_cp.html#cp" + index + "\" TARGET=ConstantPool>" + htmlMethodName + "</A>&nbsp;" + argTypes;
/*     */         
/* 148 */         this.printWriter.println("<P><TT>" + retType + "&nbsp;" + ref + argTypes + "&nbsp;</TT>\n<UL><LI><A HREF=\"#cp" + classIndex + "\">Class index(" + classIndex + ")</A>\n<LI><A HREF=\"#cp" + nameIndex + "\">NameAndType index(" + nameIndex + ")</A></UL>");
/*     */         return;
/*     */ 
/*     */       
/*     */       case 9:
/* 153 */         c3 = (ConstantFieldref)this.constantPool.getConstant(index, (byte)9, ConstantFieldref.class);
/* 154 */         classIndex = c3.getClassIndex();
/* 155 */         nameIndex = c3.getNameAndTypeIndex();
/*     */         
/* 157 */         fieldClass = this.constantPool.constantToString(classIndex, (byte)7);
/* 158 */         shortFieldClass = Utility.compactClassName(fieldClass);
/* 159 */         shortFieldClass = Utility.compactClassName(shortFieldClass, this.classPackage + ".", true);
/* 160 */         fieldName = this.constantPool.constantToString(nameIndex, (byte)12);
/* 161 */         if (fieldClass.equals(this.className)) {
/* 162 */           ref = "<A HREF=\"" + fieldClass + "_methods.html#field" + fieldName + "\" TARGET=Methods>" + fieldName + "</A>";
/*     */         } else {
/* 164 */           ref = "<A HREF=\"" + fieldClass + ".html\" TARGET=_top>" + shortFieldClass + "</A>." + fieldName + "\n";
/*     */         } 
/* 166 */         this.constantRef[index] = "<A HREF=\"" + this.className + "_cp.html#cp" + classIndex + "\" TARGET=Constants>" + shortFieldClass + "</A>.<A HREF=\"" + this.className + "_cp.html#cp" + index + "\" TARGET=ConstantPool>" + fieldName + "</A>";
/*     */         
/* 168 */         this.printWriter.println("<P><TT>" + ref + "</TT><BR>\n<UL><LI><A HREF=\"#cp" + classIndex + "\">Class(" + classIndex + ")</A><BR>\n<LI><A HREF=\"#cp" + nameIndex + "\">NameAndType(" + nameIndex + ")</A></UL>");
/*     */         return;
/*     */       
/*     */       case 7:
/* 172 */         c4 = (ConstantClass)this.constantPool.getConstant(index, (byte)7, ConstantClass.class);
/* 173 */         nameIndex = c4.getNameIndex();
/* 174 */         className2 = this.constantPool.constantToString(index, tag);
/* 175 */         shortClassName = Utility.compactClassName(className2);
/* 176 */         shortClassName = Utility.compactClassName(shortClassName, this.classPackage + ".", true);
/* 177 */         ref = "<A HREF=\"" + className2 + ".html\" TARGET=_top>" + shortClassName + "</A>";
/* 178 */         this.constantRef[index] = "<A HREF=\"" + this.className + "_cp.html#cp" + index + "\" TARGET=ConstantPool>" + shortClassName + "</A>";
/* 179 */         this.printWriter.println("<P><TT>" + ref + "</TT><UL><LI><A HREF=\"#cp" + nameIndex + "\">Name index(" + nameIndex + ")</A></UL>\n");
/*     */         return;
/*     */       case 8:
/* 182 */         c5 = (ConstantString)this.constantPool.getConstant(index, (byte)8, ConstantString.class);
/* 183 */         nameIndex = c5.getStringIndex();
/* 184 */         str = Class2HTML.toHTML(this.constantPool.constantToString(index, tag));
/* 185 */         this.printWriter.println("<P><TT>" + str + "</TT><UL><LI><A HREF=\"#cp" + nameIndex + "\">Name index(" + nameIndex + ")</A></UL>\n");
/*     */         return;
/*     */       case 12:
/* 188 */         c6 = (ConstantNameAndType)this.constantPool.getConstant(index, (byte)12, ConstantNameAndType.class);
/* 189 */         nameIndex = c6.getNameIndex();
/* 190 */         signatureIndex = c6.getSignatureIndex();
/* 191 */         this.printWriter.println("<P><TT>" + Class2HTML.toHTML(this.constantPool.constantToString(index, tag)) + "</TT><UL><LI><A HREF=\"#cp" + nameIndex + "\">Name index(" + nameIndex + ")</A>\n<LI><A HREF=\"#cp" + signatureIndex + "\">Signature index(" + signatureIndex + ")</A></UL>\n");
/*     */         return;
/*     */     } 
/*     */     
/* 195 */     this.printWriter.println("<P><TT>" + Class2HTML.toHTML(this.constantPool.constantToString(index, tag)) + "</TT>\n"); }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ConstantHTML.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */