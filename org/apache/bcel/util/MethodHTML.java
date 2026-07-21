/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.nio.charset.Charset;
/*     */ import org.apache.bcel.classfile.Attribute;
/*     */ import org.apache.bcel.classfile.Code;
/*     */ import org.apache.bcel.classfile.ExceptionTable;
/*     */ import org.apache.bcel.classfile.Field;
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
/*     */ 
/*     */ final class MethodHTML
/*     */ {
/*     */   private final String className;
/*     */   private final PrintWriter printWriter;
/*     */   private final ConstantHTML constantHtml;
/*     */   private final AttributeHTML attributeHtml;
/*     */   
/*     */   MethodHTML(String dir, String className, Method[] methods, Field[] fields, ConstantHTML constantHtml, AttributeHTML attributeHtml, Charset charset) throws FileNotFoundException, UnsupportedEncodingException {
/*  44 */     this.className = className;
/*  45 */     this.attributeHtml = attributeHtml;
/*  46 */     this.constantHtml = constantHtml;
/*  47 */     try (PrintWriter newPrintWriter = new PrintWriter(dir + className + "_methods.html", charset.name())) {
/*  48 */       this.printWriter = newPrintWriter;
/*  49 */       this.printWriter.print("<HTML><head><meta charset=\"");
/*  50 */       this.printWriter.print(charset.name());
/*  51 */       this.printWriter.println("\"></head>");
/*  52 */       this.printWriter.println("<BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");
/*  53 */       this.printWriter.println("<TR><TH ALIGN=LEFT>Access&nbsp;flags</TH><TH ALIGN=LEFT>Type</TH><TH ALIGN=LEFT>Field&nbsp;name</TH></TR>");
/*  54 */       for (Field field : fields) {
/*  55 */         writeField(field);
/*     */       }
/*  57 */       this.printWriter.println("</TABLE>");
/*  58 */       this.printWriter.println("<TABLE BORDER=0><TR><TH ALIGN=LEFT>Access&nbsp;flags</TH><TH ALIGN=LEFT>Return&nbsp;type</TH><TH ALIGN=LEFT>Method&nbsp;name</TH><TH ALIGN=LEFT>Arguments</TH></TR>");
/*     */       
/*  60 */       for (int i = 0; i < methods.length; i++) {
/*  61 */         writeMethod(methods[i], i);
/*     */       }
/*  63 */       this.printWriter.println("</TABLE></BODY></HTML>");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void writeField(Field field) {
/*  73 */     String type = Utility.signatureToString(field.getSignature());
/*  74 */     String name = field.getName();
/*  75 */     String access = Utility.accessToString(field.getAccessFlags());
/*     */     
/*  77 */     access = Utility.replace(access, " ", "&nbsp;");
/*  78 */     this.printWriter.print("<TR><TD><FONT COLOR=\"#FF0000\">" + access + "</FONT></TD>\n<TD>" + Class2HTML.referenceType(type) + "</TD><TD><A NAME=\"field" + name + "\">" + name + "</A></TD>");
/*     */     
/*  80 */     Attribute[] attributes = field.getAttributes();
/*     */     int i;
/*  82 */     for (i = 0; i < attributes.length; i++) {
/*  83 */       this.attributeHtml.writeAttribute(attributes[i], name + "@" + i);
/*     */     }
/*  85 */     for (i = 0; i < attributes.length; i++) {
/*  86 */       if (attributes[i].getTag() == 1) {
/*  87 */         String str = attributes[i].toString();
/*     */         
/*  89 */         this.printWriter.print("<TD>= <A HREF=\"" + this.className + "_attributes.html#" + name + "@" + i + "\" TARGET=\"Attributes\">" + str + "</TD>\n");
/*     */         break;
/*     */       } 
/*     */     } 
/*  93 */     this.printWriter.println("</TR>");
/*     */   }
/*     */ 
/*     */   
/*     */   private void writeMethod(Method method, int methodNumber) {
/*  98 */     String signature = method.getSignature();
/*     */     
/* 100 */     String[] args = Utility.methodSignatureArgumentTypes(signature, false);
/*     */     
/* 102 */     String type = Utility.methodSignatureReturnType(signature, false);
/*     */     
/* 104 */     String name = method.getName();
/*     */ 
/*     */     
/* 107 */     String access = Utility.accessToString(method.getAccessFlags());
/*     */     
/* 109 */     Attribute[] attributes = method.getAttributes();
/*     */ 
/*     */ 
/*     */     
/* 113 */     access = Utility.replace(access, " ", "&nbsp;");
/* 114 */     String htmlName = Class2HTML.toHTML(name);
/* 115 */     this.printWriter.print("<TR VALIGN=TOP><TD><FONT COLOR=\"#FF0000\"><A NAME=method" + methodNumber + ">" + access + "</A></FONT></TD>");
/* 116 */     this.printWriter.print("<TD>" + Class2HTML.referenceType(type) + "</TD><TD><A HREF=" + this.className + "_code.html#method" + methodNumber + " TARGET=Code>" + htmlName + "</A></TD>\n<TD>(");
/*     */     int i;
/* 118 */     for (i = 0; i < args.length; i++) {
/* 119 */       this.printWriter.print(Class2HTML.referenceType(args[i]));
/* 120 */       if (i < args.length - 1) {
/* 121 */         this.printWriter.print(", ");
/*     */       }
/*     */     } 
/* 124 */     this.printWriter.print(")</TD></TR>");
/*     */     
/* 126 */     for (i = 0; i < attributes.length; i++) {
/* 127 */       this.attributeHtml.writeAttribute(attributes[i], "method" + methodNumber + "@" + i, methodNumber);
/* 128 */       byte tag = attributes[i].getTag();
/* 129 */       if (tag == 3) {
/* 130 */         this.printWriter.print("<TR VALIGN=TOP><TD COLSPAN=2></TD><TH ALIGN=LEFT>throws</TH><TD>");
/* 131 */         int[] exceptions = ((ExceptionTable)attributes[i]).getExceptionIndexTable();
/* 132 */         for (int j = 0; j < exceptions.length; j++) {
/* 133 */           this.printWriter.print(this.constantHtml.referenceConstant(exceptions[j]));
/* 134 */           if (j < exceptions.length - 1) {
/* 135 */             this.printWriter.print(", ");
/*     */           }
/*     */         } 
/* 138 */         this.printWriter.println("</TD></TR>");
/* 139 */       } else if (tag == 2) {
/* 140 */         Attribute[] attributeArray = ((Code)attributes[i]).getAttributes();
/* 141 */         for (int j = 0; j < attributeArray.length; j++)
/* 142 */           this.attributeHtml.writeAttribute(attributeArray[j], "method" + methodNumber + "@" + i + "@" + j, methodNumber); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\MethodHTML.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */