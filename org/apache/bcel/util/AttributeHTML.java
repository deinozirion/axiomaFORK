/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.Closeable;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.nio.charset.Charset;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.classfile.Attribute;
/*     */ import org.apache.bcel.classfile.Code;
/*     */ import org.apache.bcel.classfile.CodeException;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.ConstantValue;
/*     */ import org.apache.bcel.classfile.ExceptionTable;
/*     */ import org.apache.bcel.classfile.InnerClass;
/*     */ import org.apache.bcel.classfile.InnerClasses;
/*     */ import org.apache.bcel.classfile.LineNumber;
/*     */ import org.apache.bcel.classfile.LineNumberTable;
/*     */ import org.apache.bcel.classfile.LocalVariable;
/*     */ import org.apache.bcel.classfile.LocalVariableTable;
/*     */ import org.apache.bcel.classfile.SourceFile;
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
/*     */ final class AttributeHTML
/*     */   implements Closeable
/*     */ {
/*     */   private final String className;
/*     */   private final PrintWriter printWriter;
/*     */   private int attrCount;
/*     */   private final ConstantHTML constantHtml;
/*     */   private final ConstantPool constantPool;
/*     */   
/*     */   AttributeHTML(String dir, String className, ConstantPool constantPool, ConstantHTML constantHtml, Charset charset) throws FileNotFoundException, UnsupportedEncodingException {
/*  53 */     this.className = className;
/*  54 */     this.constantPool = constantPool;
/*  55 */     this.constantHtml = constantHtml;
/*  56 */     this.printWriter = new PrintWriter(dir + className + "_attributes.html", charset.name());
/*  57 */     this.printWriter.print("<HTML><head><meta charset=\"");
/*  58 */     this.printWriter.print(charset.name());
/*  59 */     this.printWriter.println("\"></head>");
/*  60 */     this.printWriter.println("<BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/*  65 */     this.printWriter.println("</TABLE></BODY></HTML>");
/*  66 */     this.printWriter.close();
/*     */   }
/*     */   
/*     */   private String codeLink(int link, int methodNumber) {
/*  70 */     return "<A HREF=\"" + this.className + "_code.html#code" + methodNumber + "@" + link + "\" TARGET=Code>" + link + "</A>";
/*     */   }
/*     */   
/*     */   void writeAttribute(Attribute attribute, String anchor) {
/*  74 */     writeAttribute(attribute, anchor, 0); } void writeAttribute(Attribute attribute, String anchor, int methodNumber) { int index; Code c; CodeException[] ce;
/*     */     int len, indices[];
/*     */     LineNumber[] lineNumbers;
/*     */     int i;
/*  78 */     byte tag = attribute.getTag();
/*     */     
/*  80 */     if (tag == -1) {
/*     */       return;
/*     */     }
/*  83 */     this.attrCount++;
/*  84 */     if (this.attrCount % 2 == 0) {
/*  85 */       this.printWriter.print("<TR BGCOLOR=\"#C0C0C0\"><TD>");
/*     */     } else {
/*  87 */       this.printWriter.print("<TR BGCOLOR=\"#A0A0A0\"><TD>");
/*     */     } 
/*  89 */     this.printWriter.println("<H4><A NAME=\"" + anchor + "\">" + this.attrCount + " " + Const.getAttributeName(tag) + "</A></H4>");
/*     */ 
/*     */ 
/*     */     
/*  93 */     switch (tag) {
/*     */       case 2:
/*  95 */         c = (Code)attribute;
/*     */         
/*  97 */         this.printWriter.print("<UL><LI>Maximum stack size = " + c.getMaxStack() + "</LI>\n<LI>Number of local variables = " + c.getMaxLocals() + "</LI>\n<LI><A HREF=\"" + this.className + "_code.html#method" + methodNumber + "\" TARGET=Code>Byte code</A></LI></UL>\n");
/*     */ 
/*     */         
/* 100 */         ce = c.getExceptionTable();
/* 101 */         len = ce.length;
/* 102 */         if (len > 0) {
/* 103 */           this.printWriter.print("<P><B>Exceptions handled</B><UL>");
/* 104 */           for (CodeException cex : ce) {
/* 105 */             int catchType = cex.getCatchType();
/* 106 */             this.printWriter.print("<LI>");
/* 107 */             if (catchType != 0) {
/* 108 */               this.printWriter.print(this.constantHtml.referenceConstant(catchType));
/*     */             } else {
/* 110 */               this.printWriter.print("Any Exception");
/*     */             } 
/* 112 */             this.printWriter.print("<BR>(Ranging from lines " + codeLink(cex.getStartPC(), methodNumber) + " to " + codeLink(cex.getEndPC(), methodNumber) + ", handled at line " + 
/* 113 */                 codeLink(cex.getHandlerPC(), methodNumber) + ")</LI>");
/*     */           } 
/* 115 */           this.printWriter.print("</UL>");
/*     */         } 
/*     */         break;
/*     */       case 1:
/* 119 */         index = ((ConstantValue)attribute).getConstantValueIndex();
/*     */         
/* 121 */         this.printWriter
/* 122 */           .print("<UL><LI><A HREF=\"" + this.className + "_cp.html#cp" + index + "\" TARGET=\"ConstantPool\">Constant value index(" + index + ")</A></UL>\n");
/*     */         break;
/*     */       case 0:
/* 125 */         index = ((SourceFile)attribute).getSourceFileIndex();
/*     */         
/* 127 */         this.printWriter
/* 128 */           .print("<UL><LI><A HREF=\"" + this.className + "_cp.html#cp" + index + "\" TARGET=\"ConstantPool\">Source file index(" + index + ")</A></UL>\n");
/*     */         break;
/*     */       
/*     */       case 3:
/* 132 */         indices = ((ExceptionTable)attribute).getExceptionIndexTable();
/* 133 */         this.printWriter.print("<UL>");
/* 134 */         for (int indice : indices) {
/* 135 */           this.printWriter
/* 136 */             .print("<LI><A HREF=\"" + this.className + "_cp.html#cp" + indice + "\" TARGET=\"ConstantPool\">Exception class index(" + indice + ")</A>\n");
/*     */         }
/* 138 */         this.printWriter.print("</UL>\n");
/*     */         break;
/*     */       case 4:
/* 141 */         lineNumbers = ((LineNumberTable)attribute).getLineNumberTable();
/*     */         
/* 143 */         this.printWriter.print("<P>");
/* 144 */         for (i = 0; i < lineNumbers.length; i++) {
/* 145 */           this.printWriter.print("(" + lineNumbers[i].getStartPC() + ",&nbsp;" + lineNumbers[i].getLineNumber() + ")");
/* 146 */           if (i < lineNumbers.length - 1) {
/* 147 */             this.printWriter.print(", ");
/*     */           }
/*     */         } 
/*     */         break;
/*     */       
/*     */       case 5:
/* 153 */         this.printWriter.print("<UL>");
/* 154 */         ((LocalVariableTable)attribute).forEach(var -> {
/*     */               int sigIdx = var.getSignatureIndex();
/*     */               
/*     */               String signature = this.constantPool.getConstantUtf8(sigIdx).getBytes();
/*     */               
/*     */               signature = Utility.signatureToString(signature, false);
/*     */               int start = var.getStartPC();
/*     */               int end = start + var.getLength();
/*     */               this.printWriter.println("<LI>" + Class2HTML.referenceType(signature) + "&nbsp;<B>" + var.getName() + "</B> in slot %" + var.getIndex() + "<BR>Valid from lines <A HREF=\"" + this.className + "_code.html#code" + methodNumber + "@" + start + "\" TARGET=Code>" + start + "</A> to <A HREF=\"" + this.className + "_code.html#code" + methodNumber + "@" + end + "\" TARGET=Code>" + end + "</A></LI>");
/*     */             });
/* 164 */         this.printWriter.print("</UL>\n");
/*     */         break;
/*     */       
/*     */       case 6:
/* 168 */         this.printWriter.print("<UL>");
/* 169 */         for (InnerClass clazz : ((InnerClasses)attribute).getInnerClasses()) {
/*     */           String name;
/*     */           
/* 172 */           index = clazz.getInnerNameIndex();
/* 173 */           if (index > 0) {
/* 174 */             name = this.constantPool.getConstantUtf8(index).getBytes();
/*     */           } else {
/* 176 */             name = "&lt;anonymous&gt;";
/*     */           } 
/* 178 */           String access = Utility.accessToString(clazz.getInnerAccessFlags());
/* 179 */           this.printWriter.print("<LI><FONT COLOR=\"#FF0000\">" + access + "</FONT> " + this.constantHtml.referenceConstant(clazz.getInnerClassIndex()) + " in&nbsp;class " + this.constantHtml
/* 180 */               .referenceConstant(clazz.getOuterClassIndex()) + " named " + name + "</LI>\n");
/*     */         } 
/* 182 */         this.printWriter.print("</UL>\n");
/*     */         break;
/*     */       default:
/* 185 */         this.printWriter.print("<P>" + attribute); break;
/*     */     } 
/* 187 */     this.printWriter.println("</TD></TR>");
/* 188 */     this.printWriter.flush(); }
/*     */ 
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\AttributeHTML.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */