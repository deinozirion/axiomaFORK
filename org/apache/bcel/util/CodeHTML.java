/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.nio.charset.Charset;
/*     */ import java.util.BitSet;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.classfile.Attribute;
/*     */ import org.apache.bcel.classfile.Code;
/*     */ import org.apache.bcel.classfile.CodeException;
/*     */ import org.apache.bcel.classfile.ConstantFieldref;
/*     */ import org.apache.bcel.classfile.ConstantInterfaceMethodref;
/*     */ import org.apache.bcel.classfile.ConstantInvokeDynamic;
/*     */ import org.apache.bcel.classfile.ConstantMethodref;
/*     */ import org.apache.bcel.classfile.ConstantNameAndType;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.LocalVariable;
/*     */ import org.apache.bcel.classfile.LocalVariableTable;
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
/*     */ final class CodeHTML
/*     */ {
/*     */   private static boolean wide;
/*     */   private final String className;
/*     */   private final PrintWriter printWriter;
/*     */   private BitSet gotoSet;
/*     */   private final ConstantPool constantPool;
/*     */   private final ConstantHTML constantHtml;
/*     */   
/*     */   CodeHTML(String dir, String className, Method[] methods, ConstantPool constantPool, ConstantHTML constantHtml, Charset charset) throws IOException {
/*  53 */     this.className = className;
/*     */     
/*  55 */     this.constantPool = constantPool;
/*  56 */     this.constantHtml = constantHtml;
/*  57 */     try (PrintWriter newPrintWriter = new PrintWriter(dir + className + "_code.html", charset.name())) {
/*  58 */       this.printWriter = newPrintWriter;
/*  59 */       this.printWriter.print("<HTML><head><meta charset=\"");
/*  60 */       this.printWriter.print(charset.name());
/*  61 */       this.printWriter.println("\"></head>");
/*  62 */       this.printWriter.println("<BODY BGCOLOR=\"#C0C0C0\">");
/*  63 */       for (int i = 0; i < methods.length; i++) {
/*  64 */         writeMethod(methods[i], i);
/*     */       }
/*  66 */       this.printWriter.println("</BODY></HTML>");
/*     */     }  } private String codeToHTML(ByteSequence bytes, int methodNumber) throws IOException {
/*     */     String name, signature;
/*     */     int low, high, index, classIndex, vindex, constant, jumpTable[], offset, i, npairs, j, windex;
/*     */     ConstantFieldref c1;
/*     */     String fieldName;
/*     */     int mIndex;
/*     */     String str;
/*     */     ConstantNameAndType c2;
/*     */     String args[], type;
/*     */     int k, dimensions;
/*  77 */     short opcode = (short)bytes.readUnsignedByte();
/*     */ 
/*     */     
/*  80 */     int defaultOffset = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     int noPadBytes = 0;
/*     */     
/*  90 */     StringBuilder buf = new StringBuilder(256);
/*  91 */     buf.append("<TT>").append(Const.getOpcodeName(opcode)).append("</TT></TD><TD>");
/*     */ 
/*     */ 
/*     */     
/*  95 */     if (opcode == 170 || opcode == 171) {
/*  96 */       int remainder = bytes.getIndex() % 4;
/*  97 */       noPadBytes = (remainder == 0) ? 0 : (4 - remainder);
/*  98 */       for (int m = 0; m < noPadBytes; m++) {
/*  99 */         bytes.readByte();
/*     */       }
/*     */       
/* 102 */       defaultOffset = bytes.readInt();
/*     */     } 
/* 104 */     switch (opcode)
/*     */     { case 170:
/* 106 */         low = bytes.readInt();
/* 107 */         high = bytes.readInt();
/* 108 */         offset = bytes.getIndex() - 12 - noPadBytes - 1;
/* 109 */         defaultOffset += offset;
/* 110 */         buf.append("<TABLE BORDER=1><TR>");
/*     */         
/* 112 */         jumpTable = new int[high - low + 1];
/* 113 */         for (i = 0; i < jumpTable.length; i++) {
/* 114 */           jumpTable[i] = offset + bytes.readInt();
/* 115 */           buf.append("<TH>").append(low + i).append("</TH>");
/*     */         } 
/* 117 */         buf.append("<TH>default</TH></TR>\n<TR>");
/*     */         
/* 119 */         for (int element : jumpTable) {
/* 120 */           buf.append("<TD><A HREF=\"#code").append(methodNumber).append("@").append(element).append("\">").append(element).append("</A></TD>");
/*     */         }
/* 122 */         buf.append("<TD><A HREF=\"#code").append(methodNumber).append("@").append(defaultOffset).append("\">").append(defaultOffset)
/* 123 */           .append("</A></TD></TR>\n</TABLE>\n");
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
/*     */ 
/*     */ 
/*     */         
/* 362 */         buf.append("</TD>");
/* 363 */         return buf.toString();case 171: npairs = bytes.readInt(); offset = bytes.getIndex() - 8 - noPadBytes - 1; jumpTable = new int[npairs]; defaultOffset += offset; buf.append("<TABLE BORDER=1><TR>"); for (j = 0; j < npairs; j++) { int match = bytes.readInt(); jumpTable[j] = offset + bytes.readInt(); buf.append("<TH>").append(match).append("</TH>"); }  buf.append("<TH>default</TH></TR>\n<TR>"); for (j = 0; j < npairs; j++) buf.append("<TD><A HREF=\"#code").append(methodNumber).append("@").append(jumpTable[j]).append("\">").append(jumpTable[j]).append("</A></TD>");  buf.append("<TD><A HREF=\"#code").append(methodNumber).append("@").append(defaultOffset).append("\">").append(defaultOffset).append("</A></TD></TR>\n</TABLE>\n"); buf.append("</TD>"); return buf.toString();case 153: case 154: case 155: case 156: case 157: case 158: case 159: case 160: case 161: case 162: case 163: case 164: case 165: case 166: case 167: case 168: case 198: case 199: index = bytes.getIndex() + bytes.readShort() - 1; buf.append("<A HREF=\"#code").append(methodNumber).append("@").append(index).append("\">").append(index).append("</A>"); buf.append("</TD>"); return buf.toString();case 200: case 201: windex = bytes.getIndex() + bytes.readInt() - 1; buf.append("<A HREF=\"#code").append(methodNumber).append("@").append(windex).append("\">").append(windex).append("</A>"); buf.append("</TD>"); return buf.toString();case 21: case 22: case 23: case 24: case 25: case 54: case 55: case 56: case 57: case 58: case 169: if (wide) { vindex = bytes.readShort(); wide = false; } else { vindex = bytes.readUnsignedByte(); }  buf.append("%").append(vindex); buf.append("</TD>"); return buf.toString();case 196: wide = true; buf.append("(wide)"); buf.append("</TD>"); return buf.toString();case 188: buf.append("<FONT COLOR=\"#00FF00\">").append(Const.getTypeName(bytes.readByte())).append("</FONT>"); buf.append("</TD>"); return buf.toString();case 178: case 179: case 180: case 181: index = bytes.readShort(); c1 = (ConstantFieldref)this.constantPool.getConstant(index, (byte)9, ConstantFieldref.class); classIndex = c1.getClassIndex(); name = this.constantPool.getConstantString(classIndex, (byte)7); name = Utility.compactClassName(name, false); index = c1.getNameAndTypeIndex(); fieldName = this.constantPool.constantToString(index, (byte)12); if (name.equals(this.className)) { buf.append("<A HREF=\"").append(this.className).append("_methods.html#field").append(fieldName).append("\" TARGET=Methods>").append(fieldName).append("</A>\n"); } else { buf.append(this.constantHtml.referenceConstant(classIndex)).append(".").append(fieldName); }  buf.append("</TD>"); return buf.toString();case 187: case 192: case 193: index = bytes.readShort(); buf.append(this.constantHtml.referenceConstant(index)); buf.append("</TD>"); return buf.toString();case 182: case 183: case 184: case 185: case 186: mIndex = bytes.readShort(); if (opcode == 185) { bytes.readUnsignedByte(); bytes.readUnsignedByte(); ConstantInterfaceMethodref c = (ConstantInterfaceMethodref)this.constantPool.getConstant(mIndex, (byte)11, ConstantInterfaceMethodref.class); classIndex = c.getClassIndex(); index = c.getNameAndTypeIndex(); name = Class2HTML.referenceClass(classIndex); } else if (opcode == 186) { bytes.readUnsignedByte(); bytes.readUnsignedByte(); ConstantInvokeDynamic c = (ConstantInvokeDynamic)this.constantPool.getConstant(mIndex, (byte)18, ConstantInvokeDynamic.class); index = c.getNameAndTypeIndex(); name = "#" + c.getBootstrapMethodAttrIndex(); } else { ConstantMethodref c = (ConstantMethodref)this.constantPool.getConstant(mIndex, (byte)10, ConstantMethodref.class); classIndex = c.getClassIndex(); index = c.getNameAndTypeIndex(); name = Class2HTML.referenceClass(classIndex); }  str = Class2HTML.toHTML(this.constantPool.constantToString(this.constantPool.getConstant(index, (byte)12))); c2 = (ConstantNameAndType)this.constantPool.getConstant(index, (byte)12, ConstantNameAndType.class); signature = this.constantPool.constantToString(c2.getSignatureIndex(), (byte)1); args = Utility.methodSignatureArgumentTypes(signature, false); type = Utility.methodSignatureReturnType(signature, false); buf.append(name).append(".<A HREF=\"").append(this.className).append("_cp.html#cp").append(mIndex).append("\" TARGET=ConstantPool>").append(str).append("</A>").append("("); for (k = 0; k < args.length; k++) { buf.append(Class2HTML.referenceType(args[k])); if (k < args.length - 1) buf.append(", ");  }  buf.append("):").append(Class2HTML.referenceType(type)); buf.append("</TD>"); return buf.toString();case 19: case 20: index = bytes.readShort(); buf.append("<A HREF=\"").append(this.className).append("_cp.html#cp").append(index).append("\" TARGET=\"ConstantPool\">").append(Class2HTML.toHTML(this.constantPool.constantToString(index, this.constantPool.getConstant(index).getTag()))).append("</a>"); buf.append("</TD>"); return buf.toString();case 18: index = bytes.readUnsignedByte(); buf.append("<A HREF=\"").append(this.className).append("_cp.html#cp").append(index).append("\" TARGET=\"ConstantPool\">").append(Class2HTML.toHTML(this.constantPool.constantToString(index, this.constantPool.getConstant(index).getTag()))).append("</a>"); buf.append("</TD>"); return buf.toString();case 189: index = bytes.readShort(); buf.append(this.constantHtml.referenceConstant(index)); buf.append("</TD>"); return buf.toString();case 197: index = bytes.readShort(); dimensions = bytes.readByte(); buf.append(this.constantHtml.referenceConstant(index)).append(":").append(dimensions).append("-dimensional"); buf.append("</TD>"); return buf.toString();case 132: if (wide) { vindex = bytes.readShort(); constant = bytes.readShort(); wide = false; } else { vindex = bytes.readUnsignedByte(); constant = bytes.readByte(); }  buf.append("%").append(vindex).append(" ").append(constant); buf.append("</TD>"); return buf.toString(); }  if (Const.getNoOfOperands(opcode) > 0) for (int m = 0; m < Const.getOperandTypeCount(opcode); m++) { switch (Const.getOperandType(opcode, m)) { case 8: buf.append(bytes.readUnsignedByte()); break;case 9: buf.append(bytes.readShort()); break;case 10: buf.append(bytes.readInt()); break;default: throw new IllegalStateException("Unreachable default case reached! " + Const.getOperandType(opcode, m)); }  buf.append("&nbsp;"); }   buf.append("</TD>"); return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void findGotos(ByteSequence bytes, Code code) throws IOException {
/* 372 */     this.gotoSet = new BitSet(bytes.available());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 378 */     if (code != null) {
/* 379 */       CodeException[] ce = code.getExceptionTable();
/* 380 */       for (CodeException cex : ce) {
/* 381 */         this.gotoSet.set(cex.getStartPC());
/* 382 */         this.gotoSet.set(cex.getEndPC());
/* 383 */         this.gotoSet.set(cex.getHandlerPC());
/*     */       } 
/*     */       
/* 386 */       Attribute[] attributes = code.getAttributes();
/* 387 */       for (Attribute attribute : attributes) {
/* 388 */         if (attribute.getTag() == 5) {
/* 389 */           ((LocalVariableTable)attribute).forEach(var -> {
/*     */                 int start = var.getStartPC();
/*     */                 
/*     */                 this.gotoSet.set(start);
/*     */                 this.gotoSet.set(start + var.getLength());
/*     */               });
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 399 */     while (bytes.available() > 0) {
/* 400 */       int index, remainder, noPadBytes, defaultOffset, offset, j, npairs, i, opcode = bytes.readUnsignedByte();
/*     */       
/* 402 */       switch (opcode) {
/*     */         
/*     */         case 170:
/*     */         case 171:
/* 406 */           remainder = bytes.getIndex() % 4;
/* 407 */           noPadBytes = (remainder == 0) ? 0 : (4 - remainder);
/*     */ 
/*     */           
/* 410 */           for (j = 0; j < noPadBytes; j++) {
/* 411 */             bytes.readByte();
/*     */           }
/*     */           
/* 414 */           defaultOffset = bytes.readInt();
/* 415 */           if (opcode == 170) {
/* 416 */             int low = bytes.readInt();
/* 417 */             int high = bytes.readInt();
/* 418 */             int k = bytes.getIndex() - 12 - noPadBytes - 1;
/* 419 */             defaultOffset += k;
/* 420 */             this.gotoSet.set(defaultOffset);
/* 421 */             for (int m = 0; m < high - low + 1; m++) {
/* 422 */               int n = k + bytes.readInt();
/* 423 */               this.gotoSet.set(n);
/*     */             }  continue;
/*     */           } 
/* 426 */           npairs = bytes.readInt();
/* 427 */           offset = bytes.getIndex() - 8 - noPadBytes - 1;
/* 428 */           defaultOffset += offset;
/* 429 */           this.gotoSet.set(defaultOffset);
/* 430 */           for (i = 0; i < npairs; i++) {
/*     */             
/* 432 */             bytes.readInt();
/* 433 */             int k = offset + bytes.readInt();
/* 434 */             this.gotoSet.set(k);
/*     */           } 
/*     */           continue;
/*     */ 
/*     */         
/*     */         case 153:
/*     */         case 154:
/*     */         case 155:
/*     */         case 156:
/*     */         case 157:
/*     */         case 158:
/*     */         case 159:
/*     */         case 160:
/*     */         case 161:
/*     */         case 162:
/*     */         case 163:
/*     */         case 164:
/*     */         case 165:
/*     */         case 166:
/*     */         case 167:
/*     */         case 168:
/*     */         case 198:
/*     */         case 199:
/* 457 */           index = bytes.getIndex() + bytes.readShort() - 1;
/* 458 */           this.gotoSet.set(index);
/*     */           continue;
/*     */         
/*     */         case 200:
/*     */         case 201:
/* 463 */           index = bytes.getIndex() + bytes.readInt() - 1;
/* 464 */           this.gotoSet.set(index);
/*     */           continue;
/*     */       } 
/* 467 */       bytes.unreadByte();
/* 468 */       codeToHTML(bytes, 0);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void writeMethod(Method method, int methodNumber) throws IOException {
/* 478 */     String signature = method.getSignature();
/*     */     
/* 480 */     String[] args = Utility.methodSignatureArgumentTypes(signature, false);
/*     */     
/* 482 */     String type = Utility.methodSignatureReturnType(signature, false);
/*     */     
/* 484 */     String name = method.getName();
/* 485 */     String htmlName = Class2HTML.toHTML(name);
/*     */     
/* 487 */     String access = Utility.accessToString(method.getAccessFlags());
/* 488 */     access = Utility.replace(access, " ", "&nbsp;");
/*     */     
/* 490 */     Attribute[] attributes = method.getAttributes();
/* 491 */     this.printWriter.print("<P><B><FONT COLOR=\"#FF0000\">" + access + "</FONT>&nbsp;<A NAME=method" + methodNumber + ">" + Class2HTML.referenceType(type) + "</A>&nbsp<A HREF=\"" + this.className + "_methods.html#method" + methodNumber + "\" TARGET=Methods>" + htmlName + "</A>(");
/*     */     
/* 493 */     for (int i = 0; i < args.length; i++) {
/* 494 */       this.printWriter.print(Class2HTML.referenceType(args[i]));
/* 495 */       if (i < args.length - 1) {
/* 496 */         this.printWriter.print(",&nbsp;");
/*     */       }
/*     */     } 
/* 499 */     this.printWriter.println(")</B></P>");
/* 500 */     Code c = null;
/* 501 */     byte[] code = null;
/* 502 */     if (attributes.length > 0) {
/* 503 */       this.printWriter.print("<H4>Attributes</H4><UL>\n");
/* 504 */       for (int j = 0; j < attributes.length; j++) {
/* 505 */         byte tag = attributes[j].getTag();
/* 506 */         if (tag != -1) {
/* 507 */           this.printWriter.print("<LI><A HREF=\"" + this.className + "_attributes.html#method" + methodNumber + "@" + j + "\" TARGET=Attributes>" + 
/* 508 */               Const.getAttributeName(tag) + "</A></LI>\n");
/*     */         } else {
/* 510 */           this.printWriter.print("<LI>" + attributes[j] + "</LI>");
/*     */         } 
/* 512 */         if (tag == 2) {
/* 513 */           c = (Code)attributes[j];
/* 514 */           Attribute[] attributes2 = c.getAttributes();
/* 515 */           code = c.getCode();
/* 516 */           this.printWriter.print("<UL>");
/* 517 */           for (int k = 0; k < attributes2.length; k++) {
/* 518 */             tag = attributes2[k].getTag();
/* 519 */             this.printWriter.print("<LI><A HREF=\"" + this.className + "_attributes.html#method" + methodNumber + "@" + j + "@" + k + "\" TARGET=Attributes>" + 
/* 520 */                 Const.getAttributeName(tag) + "</A></LI>\n");
/*     */           } 
/* 522 */           this.printWriter.print("</UL>");
/*     */         } 
/*     */       } 
/* 525 */       this.printWriter.println("</UL>");
/*     */     } 
/* 527 */     if (code != null) {
/*     */ 
/*     */       
/* 530 */       try (ByteSequence stream = new ByteSequence(code)) {
/* 531 */         stream.mark(stream.available());
/* 532 */         findGotos(stream, c);
/* 533 */         stream.reset();
/* 534 */         this.printWriter.println("<TABLE BORDER=0><TR><TH ALIGN=LEFT>Byte<BR>offset</TH><TH ALIGN=LEFT>Instruction</TH><TH ALIGN=LEFT>Argument</TH>");
/* 535 */         while (stream.available() > 0) {
/* 536 */           String anchor2; int offset = stream.getIndex();
/* 537 */           String str = codeToHTML(stream, methodNumber);
/* 538 */           String anchor = "";
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 543 */           if (this.gotoSet.get(offset)) {
/* 544 */             anchor = "<A NAME=code" + methodNumber + "@" + offset + "></A>";
/*     */           }
/*     */           
/* 547 */           if (stream.getIndex() == code.length) {
/* 548 */             anchor2 = "<A NAME=code" + methodNumber + "@" + code.length + ">" + offset + "</A>";
/*     */           } else {
/* 550 */             anchor2 = "" + offset;
/*     */           } 
/* 552 */           this.printWriter.println("<TR VALIGN=TOP><TD>" + anchor2 + "</TD><TD>" + anchor + str + "</TR>");
/*     */         } 
/*     */       } 
/*     */       
/* 556 */       this.printWriter.println("<TR><TD> </A></TD></TR>");
/* 557 */       this.printWriter.println("</TABLE>");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\CodeHTML.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */