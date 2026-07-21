/*      */ package org.apache.bcel.classfile;
/*      */ 
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.io.CharArrayReader;
/*      */ import java.io.CharArrayWriter;
/*      */ import java.io.FilterReader;
/*      */ import java.io.FilterWriter;
/*      */ import java.io.IOException;
/*      */ import java.io.PrintStream;
/*      */ import java.io.PrintWriter;
/*      */ import java.io.Reader;
/*      */ import java.io.Writer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.zip.GZIPInputStream;
/*      */ import java.util.zip.GZIPOutputStream;
/*      */ import org.apache.bcel.Const;
/*      */ import org.apache.bcel.util.ByteSequence;
/*      */ import org.apache.commons.lang3.ArrayUtils;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class Utility
/*      */ {
/*      */   private static class JavaReader
/*      */     extends FilterReader
/*      */   {
/*      */     public JavaReader(Reader in) {
/*   54 */       super(in);
/*      */     }
/*      */ 
/*      */     
/*      */     public int read() throws IOException {
/*   59 */       int b = this.in.read();
/*   60 */       if (b != 36) {
/*   61 */         return b;
/*      */       }
/*   63 */       int i = this.in.read();
/*   64 */       if (i < 0) {
/*   65 */         return -1;
/*      */       }
/*   67 */       if ((i >= 48 && i <= 57) || (i >= 97 && i <= 102)) {
/*   68 */         int j = this.in.read();
/*   69 */         if (j < 0) {
/*   70 */           return -1;
/*      */         }
/*   72 */         char[] tmp = { (char)i, (char)j };
/*   73 */         return Integer.parseInt(new String(tmp), 16);
/*      */       } 
/*   75 */       return Utility.MAP_CHAR[i];
/*      */     }
/*      */ 
/*      */     
/*      */     public int read(char[] cbuf, int off, int len) throws IOException {
/*   80 */       for (int i = 0; i < len; i++) {
/*   81 */         cbuf[off + i] = (char)read();
/*      */       }
/*   83 */       return len;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static class JavaWriter
/*      */     extends FilterWriter
/*      */   {
/*      */     public JavaWriter(Writer out) {
/*   94 */       super(out);
/*      */     }
/*      */ 
/*      */     
/*      */     public void write(char[] cbuf, int off, int len) throws IOException {
/*   99 */       for (int i = 0; i < len; i++) {
/*  100 */         write(cbuf[off + i]);
/*      */       }
/*      */     }
/*      */ 
/*      */     
/*      */     public void write(int b) throws IOException {
/*  106 */       if (Utility.isJavaIdentifierPart((char)b) && b != 36) {
/*  107 */         this.out.write(b);
/*      */       } else {
/*  109 */         this.out.write(36);
/*      */         
/*  111 */         if (b >= 0 && b < 48) {
/*  112 */           this.out.write(Utility.CHAR_MAP[b]);
/*      */         } else {
/*  114 */           char[] tmp = Integer.toHexString(b).toCharArray();
/*  115 */           if (tmp.length == 1) {
/*  116 */             this.out.write(48);
/*  117 */             this.out.write(tmp[0]);
/*      */           } else {
/*  119 */             this.out.write(tmp[0]);
/*  120 */             this.out.write(tmp[1]);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public void write(String str, int off, int len) throws IOException {
/*  128 */       write(str.toCharArray(), off, len);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  136 */   private static final ThreadLocal<Integer> CONSUMER_CHARS = ThreadLocal.withInitial(() -> Integer.valueOf(0));
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean wide;
/*      */ 
/*      */ 
/*      */   
/*      */   private static final int FREE_CHARS = 48;
/*      */ 
/*      */ 
/*      */   
/*  148 */   private static final int[] CHAR_MAP = new int[48];
/*      */   
/*  150 */   private static final int[] MAP_CHAR = new int[256];
/*      */   
/*      */   private static final char ESCAPE_CHAR = '$';
/*      */   
/*      */   static {
/*  155 */     int j = 0; int i;
/*  156 */     for (i = 65; i <= 90; i++) {
/*  157 */       CHAR_MAP[j] = i;
/*  158 */       MAP_CHAR[i] = j;
/*  159 */       j++;
/*      */     } 
/*  161 */     for (i = 103; i <= 122; i++) {
/*  162 */       CHAR_MAP[j] = i;
/*  163 */       MAP_CHAR[i] = j;
/*  164 */       j++;
/*      */     } 
/*  166 */     CHAR_MAP[j] = 36;
/*  167 */     MAP_CHAR[36] = j;
/*  168 */     j++;
/*  169 */     CHAR_MAP[j] = 95;
/*  170 */     MAP_CHAR[95] = j;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String accessToString(int accessFlags) {
/*  180 */     return accessToString(accessFlags, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String accessToString(int accessFlags, boolean forClass) {
/*  194 */     StringBuilder buf = new StringBuilder();
/*  195 */     int p = 0;
/*  196 */     for (int i = 0; p < 32768; i++) {
/*  197 */       p = pow2(i);
/*  198 */       if ((accessFlags & p) != 0)
/*      */       {
/*      */ 
/*      */ 
/*      */         
/*  203 */         if (!forClass || (p != 32 && p != 512))
/*      */         {
/*      */           
/*  206 */           buf.append(Const.getAccessName(i)).append(" "); } 
/*      */       }
/*      */     } 
/*  209 */     return buf.toString().trim();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static short byteToShort(byte b) {
/*  216 */     return (b < 0) ? (short)(256 + b) : (short)b;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String classOrInterface(int accessFlags) {
/*  225 */     return ((accessFlags & 0x200) != 0) ? "interface" : "class";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int clearBit(int flag, int i) {
/*  232 */     int bit = pow2(i);
/*  233 */     return ((flag & bit) == 0) ? flag : (flag ^ bit);
/*      */   }
/*      */   
/*      */   public static String codeToString(byte[] code, ConstantPool constantPool, int index, int length) {
/*  237 */     return codeToString(code, constantPool, index, length, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String codeToString(byte[] code, ConstantPool constantPool, int index, int length, boolean verbose) {
/*  252 */     StringBuilder buf = new StringBuilder(code.length * 20);
/*  253 */     try (ByteSequence stream = new ByteSequence(code)) {
/*  254 */       int i; for (i = 0; i < index; i++) {
/*  255 */         codeToString(stream, constantPool, verbose);
/*      */       }
/*  257 */       for (i = 0; stream.available() > 0; i++) {
/*  258 */         if (length < 0 || i < length) {
/*  259 */           String indices = fillup(stream.getIndex() + ":", 6, true, ' ');
/*  260 */           buf.append(indices).append(codeToString(stream, constantPool, verbose)).append('\n');
/*      */         } 
/*      */       } 
/*  263 */     } catch (IOException e) {
/*  264 */       throw new ClassFormatException("Byte code error: " + buf.toString(), e);
/*      */     } 
/*  266 */     return buf.toString();
/*      */   }
/*      */   
/*      */   public static String codeToString(ByteSequence bytes, ConstantPool constantPool) throws IOException {
/*  270 */     return codeToString(bytes, constantPool, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String codeToString(ByteSequence bytes, ConstantPool constantPool, boolean verbose) throws IOException {
/*      */     int low, high, npairs, index, vindex, constant, match[], jumpTable[], offset, i;
/*      */     Constant c;
/*      */     int nargs, dimensions;
/*  284 */     short opcode = (short)bytes.readUnsignedByte();
/*  285 */     int defaultOffset = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  294 */     int noPadBytes = 0;
/*      */     
/*  296 */     StringBuilder buf = new StringBuilder(Const.getOpcodeName(opcode));
/*      */ 
/*      */ 
/*      */     
/*  300 */     if (opcode == 170 || opcode == 171) {
/*  301 */       int remainder = bytes.getIndex() % 4;
/*  302 */       noPadBytes = (remainder == 0) ? 0 : (4 - remainder);
/*  303 */       for (int j = 0; j < noPadBytes; j++) {
/*      */         byte b;
/*  305 */         if ((b = bytes.readByte()) != 0) {
/*  306 */           System.err.println("Warning: Padding byte != 0 in " + Const.getOpcodeName(opcode) + ":" + b);
/*      */         }
/*      */       } 
/*      */       
/*  310 */       defaultOffset = bytes.readInt();
/*      */     } 
/*  312 */     switch (opcode)
/*      */     
/*      */     { 
/*      */       
/*      */       case 170:
/*  317 */         low = bytes.readInt();
/*  318 */         high = bytes.readInt();
/*  319 */         offset = bytes.getIndex() - 12 - noPadBytes - 1;
/*  320 */         defaultOffset += offset;
/*  321 */         buf.append("\tdefault = ").append(defaultOffset).append(", low = ").append(low).append(", high = ").append(high).append("(");
/*  322 */         jumpTable = new int[high - low + 1];
/*  323 */         for (i = 0; i < jumpTable.length; i++) {
/*  324 */           jumpTable[i] = offset + bytes.readInt();
/*  325 */           buf.append(jumpTable[i]);
/*  326 */           if (i < jumpTable.length - 1) {
/*  327 */             buf.append(", ");
/*      */           }
/*      */         } 
/*  330 */         buf.append(")");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  533 */         return buf.toString();case 171: npairs = bytes.readInt(); offset = bytes.getIndex() - 8 - noPadBytes - 1; match = new int[npairs]; jumpTable = new int[npairs]; defaultOffset += offset; buf.append("\tdefault = ").append(defaultOffset).append(", npairs = ").append(npairs).append(" ("); for (i = 0; i < npairs; i++) { match[i] = bytes.readInt(); jumpTable[i] = offset + bytes.readInt(); buf.append("(").append(match[i]).append(", ").append(jumpTable[i]).append(")"); if (i < npairs - 1) buf.append(", ");  }  buf.append(")"); return buf.toString();case 153: case 154: case 155: case 156: case 157: case 158: case 159: case 160: case 161: case 162: case 163: case 164: case 165: case 166: case 167: case 168: case 198: case 199: buf.append("\t\t#").append(bytes.getIndex() - 1 + bytes.readShort()); return buf.toString();case 200: case 201: buf.append("\t\t#").append(bytes.getIndex() - 1 + bytes.readInt()); return buf.toString();case 21: case 22: case 23: case 24: case 25: case 54: case 55: case 56: case 57: case 58: case 169: if (wide) { vindex = bytes.readUnsignedShort(); wide = false; } else { vindex = bytes.readUnsignedByte(); }  buf.append("\t\t%").append(vindex); return buf.toString();case 196: wide = true; buf.append("\t(wide)"); return buf.toString();case 188: buf.append("\t\t<").append(Const.getTypeName(bytes.readByte())).append(">"); return buf.toString();case 178: case 179: case 180: case 181: index = bytes.readUnsignedShort(); buf.append("\t\t").append(constantPool.constantToString(index, (byte)9)).append(verbose ? (" (" + index + ")") : ""); return buf.toString();case 187: case 192: buf.append("\t");case 193: index = bytes.readUnsignedShort(); buf.append("\t<").append(constantPool.constantToString(index, (byte)7)).append(">").append(verbose ? (" (" + index + ")") : ""); return buf.toString();case 183: case 184: index = bytes.readUnsignedShort(); c = constantPool.getConstant(index); buf.append("\t").append(constantPool.constantToString(index, c.getTag())).append(verbose ? (" (" + index + ")") : ""); return buf.toString();case 182: index = bytes.readUnsignedShort(); buf.append("\t").append(constantPool.constantToString(index, (byte)10)).append(verbose ? (" (" + index + ")") : ""); return buf.toString();case 185: index = bytes.readUnsignedShort(); nargs = bytes.readUnsignedByte(); buf.append("\t").append(constantPool.constantToString(index, (byte)11)).append(verbose ? (" (" + index + ")\t") : "").append(nargs).append("\t").append(bytes.readUnsignedByte()); return buf.toString();case 186: index = bytes.readUnsignedShort(); buf.append("\t").append(constantPool.constantToString(index, (byte)18)).append(verbose ? (" (" + index + ")\t") : "").append(bytes.readUnsignedByte()).append(bytes.readUnsignedByte()); return buf.toString();case 19: case 20: index = bytes.readUnsignedShort(); buf.append("\t\t").append(constantPool.constantToString(index, constantPool.<Constant>getConstant(index).getTag())).append(verbose ? (" (" + index + ")") : ""); return buf.toString();case 18: index = bytes.readUnsignedByte(); buf.append("\t\t").append(constantPool.constantToString(index, constantPool.<Constant>getConstant(index).getTag())).append(verbose ? (" (" + index + ")") : ""); return buf.toString();case 189: index = bytes.readUnsignedShort(); buf.append("\t\t<").append(compactClassName(constantPool.getConstantString(index, (byte)7), false)).append(">").append(verbose ? (" (" + index + ")") : ""); return buf.toString();case 197: index = bytes.readUnsignedShort(); dimensions = bytes.readUnsignedByte(); buf.append("\t<").append(compactClassName(constantPool.getConstantString(index, (byte)7), false)).append(">\t").append(dimensions).append(verbose ? (" (" + index + ")") : ""); return buf.toString();case 132: if (wide) { vindex = bytes.readUnsignedShort(); constant = bytes.readShort(); wide = false; } else { vindex = bytes.readUnsignedByte(); constant = bytes.readByte(); }  buf.append("\t\t%").append(vindex).append("\t").append(constant); return buf.toString(); }  if (Const.getNoOfOperands(opcode) > 0) for (int j = 0; j < Const.getOperandTypeCount(opcode); j++) { buf.append("\t\t"); switch (Const.getOperandType(opcode, j)) { case 8: buf.append(bytes.readByte()); break;case 9: buf.append(bytes.readShort()); break;case 10: buf.append(bytes.readInt()); break;default: throw new IllegalStateException("Unreachable default case reached!"); }  }   return buf.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String compactClassName(String str) {
/*  543 */     return compactClassName(str, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String compactClassName(String str, boolean chopit) {
/*  555 */     return compactClassName(str, "java.lang.", chopit);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String compactClassName(String str, String prefix, boolean chopit) {
/*  568 */     int len = prefix.length();
/*  569 */     str = pathToPackage(str);
/*      */     
/*  571 */     if (chopit && str.startsWith(prefix) && str.substring(len).indexOf('.') == -1) {
/*  572 */       str = str.substring(len);
/*      */     }
/*  574 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String pathToPackage(String str) {
/*  585 */     return str.replace('/', '.');
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String convertString(String label) {
/*  592 */     char[] ch = label.toCharArray();
/*  593 */     StringBuilder buf = new StringBuilder();
/*  594 */     for (char element : ch) {
/*  595 */       switch (element) {
/*      */         case '\n':
/*  597 */           buf.append("\\n");
/*      */           break;
/*      */         case '\r':
/*  600 */           buf.append("\\r");
/*      */           break;
/*      */         case '"':
/*  603 */           buf.append("\\\"");
/*      */           break;
/*      */         case '\'':
/*  606 */           buf.append("\\'");
/*      */           break;
/*      */         case '\\':
/*  609 */           buf.append("\\\\");
/*      */           break;
/*      */         default:
/*  612 */           buf.append(element);
/*      */           break;
/*      */       } 
/*      */     } 
/*  616 */     return buf.toString();
/*      */   }
/*      */   
/*      */   private static int countBrackets(String brackets) {
/*  620 */     char[] chars = brackets.toCharArray();
/*  621 */     int count = 0;
/*  622 */     boolean open = false;
/*  623 */     for (char c : chars) {
/*  624 */       switch (c) {
/*      */         case '[':
/*  626 */           if (open) {
/*  627 */             throw new IllegalArgumentException("Illegally nested brackets:" + brackets);
/*      */           }
/*  629 */           open = true;
/*      */           break;
/*      */         case ']':
/*  632 */           if (!open) {
/*  633 */             throw new IllegalArgumentException("Illegally nested brackets:" + brackets);
/*      */           }
/*  635 */           open = false;
/*  636 */           count++;
/*      */           break;
/*      */       } 
/*      */ 
/*      */ 
/*      */     
/*      */     } 
/*  643 */     if (open) {
/*  644 */       throw new IllegalArgumentException("Illegally nested brackets:" + brackets);
/*      */     }
/*  646 */     return count;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] decode(String s, boolean uncompress) throws IOException {
/*      */     byte[] bytes;
/*  659 */     try(JavaReader jr = new JavaReader(new CharArrayReader(s.toCharArray())); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
/*      */       int ch;
/*  661 */       while ((ch = jr.read()) >= 0) {
/*  662 */         bos.write(ch);
/*      */       }
/*  664 */       bytes = bos.toByteArray();
/*      */     } 
/*  666 */     if (uncompress) {
/*  667 */       GZIPInputStream gis = new GZIPInputStream(new ByteArrayInputStream(bytes));
/*  668 */       byte[] tmp = new byte[bytes.length * 3];
/*  669 */       int count = 0;
/*      */       int b;
/*  671 */       while ((b = gis.read()) >= 0) {
/*  672 */         tmp[count++] = (byte)b;
/*      */       }
/*  674 */       bytes = Arrays.copyOf(tmp, count);
/*      */     } 
/*  676 */     return bytes;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String encode(byte[] bytes, boolean compress) throws IOException {
/*  699 */     if (compress) {
/*  700 */       try(ByteArrayOutputStream baos = new ByteArrayOutputStream(); GZIPOutputStream gos = new GZIPOutputStream(baos)) {
/*  701 */         gos.write(bytes, 0, bytes.length);
/*  702 */         gos.close();
/*  703 */         bytes = baos.toByteArray();
/*      */       } 
/*      */     }
/*  706 */     CharArrayWriter caw = new CharArrayWriter();
/*  707 */     try (JavaWriter jw = new JavaWriter(caw)) {
/*  708 */       for (byte b : bytes) {
/*  709 */         int in = b & 0xFF;
/*  710 */         jw.write(in);
/*      */       } 
/*      */     } 
/*  713 */     return caw.toString();
/*      */   }
/*      */   
/*      */   static boolean equals(byte[] a, byte[] b) {
/*      */     int size;
/*  718 */     if ((size = a.length) != b.length) {
/*  719 */       return false;
/*      */     }
/*  721 */     for (int i = 0; i < size; i++) {
/*  722 */       if (a[i] != b[i]) {
/*  723 */         return false;
/*      */       }
/*      */     } 
/*  726 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String fillup(String str, int length, boolean leftJustify, char fill) {
/*  739 */     int len = length - str.length();
/*  740 */     char[] buf = new char[Math.max(len, 0)];
/*  741 */     Arrays.fill(buf, fill);
/*  742 */     if (leftJustify) {
/*  743 */       return str + new String(buf);
/*      */     }
/*  745 */     return new String(buf) + str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String format(int i, int length, boolean leftJustify, char fill) {
/*  782 */     return fillup(Integer.toString(i), length, leftJustify, fill);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getSignature(String type) {
/*  793 */     StringBuilder buf = new StringBuilder();
/*  794 */     char[] chars = type.toCharArray();
/*  795 */     boolean charFound = false;
/*  796 */     boolean delim = false;
/*  797 */     int index = -1;
/*  798 */     for (int i = 0; i < chars.length; i++) {
/*  799 */       switch (chars[i]) {
/*      */         case '\t':
/*      */         case '\n':
/*      */         case '\f':
/*      */         case '\r':
/*      */         case ' ':
/*  805 */           if (charFound) {
/*  806 */             delim = true;
/*      */           }
/*      */           break;
/*      */         case '[':
/*  810 */           if (!charFound) {
/*  811 */             throw new IllegalArgumentException("Illegal type: " + type);
/*      */           }
/*  813 */           index = i;
/*      */           break;
/*      */         default:
/*  816 */           charFound = true;
/*  817 */           if (!delim)
/*  818 */             buf.append(chars[i]); 
/*      */           break;
/*      */       } 
/*      */     } 
/*  822 */     int brackets = 0;
/*  823 */     if (index > 0) {
/*  824 */       brackets = countBrackets(type.substring(index));
/*      */     }
/*  826 */     type = buf.toString();
/*  827 */     buf.setLength(0);
/*  828 */     for (int j = 0; j < brackets; j++) {
/*  829 */       buf.append('[');
/*      */     }
/*  831 */     boolean found = false;
/*  832 */     for (int k = 4; k <= 12 && !found; k++) {
/*  833 */       if (Const.getTypeName(k).equals(type)) {
/*  834 */         found = true;
/*  835 */         buf.append(Const.getShortTypeName(k));
/*      */       } 
/*      */     } 
/*  838 */     if (!found) {
/*  839 */       buf.append('L').append(type.replace('.', '/')).append(';');
/*      */     }
/*  841 */     return buf.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isJavaIdentifierPart(char ch) {
/*  850 */     return ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9') || ch == '_');
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isSet(int flag, int i) {
/*  857 */     return ((flag & pow2(i)) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] methodSignatureArgumentTypes(String signature) throws ClassFormatException {
/*  868 */     return methodSignatureArgumentTypes(signature, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String[] methodSignatureArgumentTypes(String signature, boolean chopit) throws ClassFormatException {
/*  880 */     List<String> vec = new ArrayList<>();
/*      */ 
/*      */     
/*      */     try {
/*  884 */       int index = signature.indexOf('(') + 1;
/*  885 */       if (index <= 0) {
/*  886 */         throw new ClassFormatException("Invalid method signature: " + signature);
/*      */       }
/*  888 */       while (signature.charAt(index) != ')') {
/*  889 */         vec.add(typeSignatureToString(signature.substring(index), chopit));
/*      */         
/*  891 */         index += unwrap(CONSUMER_CHARS);
/*      */       } 
/*  893 */     } catch (StringIndexOutOfBoundsException e) {
/*  894 */       throw new ClassFormatException("Invalid method signature: " + signature, e);
/*      */     } 
/*  896 */     return vec.<String>toArray(ArrayUtils.EMPTY_STRING_ARRAY);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String methodSignatureReturnType(String signature) throws ClassFormatException {
/*  907 */     return methodSignatureReturnType(signature, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String methodSignatureReturnType(String signature, boolean chopit) throws ClassFormatException {
/*      */     String type;
/*      */     try {
/*  923 */       int index = signature.lastIndexOf(')') + 1;
/*  924 */       if (index <= 0) {
/*  925 */         throw new ClassFormatException("Invalid method signature: " + signature);
/*      */       }
/*  927 */       type = typeSignatureToString(signature.substring(index), chopit);
/*  928 */     } catch (StringIndexOutOfBoundsException e) {
/*  929 */       throw new ClassFormatException("Invalid method signature: " + signature, e);
/*      */     } 
/*  931 */     return type;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String methodSignatureToString(String signature, String name, String access) {
/*  943 */     return methodSignatureToString(signature, name, access, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String methodSignatureToString(String signature, String name, String access, boolean chopit) {
/*  956 */     return methodSignatureToString(signature, name, access, chopit, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String methodSignatureToString(String signature, String name, String access, boolean chopit, LocalVariableTable vars) throws ClassFormatException {
/*      */     String type;
/*  973 */     StringBuilder buf = new StringBuilder("(");
/*      */ 
/*      */     
/*  976 */     int varIndex = access.contains("static") ? 0 : 1;
/*      */     
/*      */     try {
/*  979 */       int index = signature.indexOf('(') + 1;
/*  980 */       if (index <= 0) {
/*  981 */         throw new ClassFormatException("Invalid method signature: " + signature);
/*      */       }
/*  983 */       while (signature.charAt(index) != ')') {
/*  984 */         String paramType = typeSignatureToString(signature.substring(index), chopit);
/*  985 */         buf.append(paramType);
/*  986 */         if (vars != null) {
/*  987 */           LocalVariable l = vars.getLocalVariable(varIndex, 0);
/*  988 */           if (l != null) {
/*  989 */             buf.append(" ").append(l.getName());
/*      */           }
/*      */         } else {
/*  992 */           buf.append(" arg").append(varIndex);
/*      */         } 
/*  994 */         if ("double".equals(paramType) || "long".equals(paramType)) {
/*  995 */           varIndex += 2;
/*      */         } else {
/*  997 */           varIndex++;
/*      */         } 
/*  999 */         buf.append(", ");
/*      */         
/* 1001 */         index += unwrap(CONSUMER_CHARS);
/*      */       } 
/* 1003 */       index++;
/*      */       
/* 1005 */       type = typeSignatureToString(signature.substring(index), chopit);
/* 1006 */     } catch (StringIndexOutOfBoundsException e) {
/* 1007 */       throw new ClassFormatException("Invalid method signature: " + signature, e);
/*      */     } 
/*      */     
/* 1010 */     if (buf.length() > 1) {
/* 1011 */       buf.setLength(buf.length() - 2);
/*      */     }
/* 1013 */     buf.append(")");
/* 1014 */     return access + (!access.isEmpty() ? " " : "") + type + " " + name + buf
/* 1015 */       .toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String methodTypeToSignature(String ret, String[] argv) throws ClassFormatException {
/* 1028 */     StringBuilder buf = new StringBuilder("(");
/*      */     
/* 1030 */     if (argv != null) {
/* 1031 */       for (String element : argv) {
/* 1032 */         String str1 = getSignature(element);
/* 1033 */         if (str1.endsWith("V")) {
/* 1034 */           throw new ClassFormatException("Invalid type: " + element);
/*      */         }
/* 1036 */         buf.append(str1);
/*      */       } 
/*      */     }
/* 1039 */     String str = getSignature(ret);
/* 1040 */     buf.append(")").append(str);
/* 1041 */     return buf.toString();
/*      */   }
/*      */   
/*      */   private static int pow2(int n) {
/* 1045 */     return 1 << n;
/*      */   }
/*      */   
/*      */   public static String printArray(Object[] obj) {
/* 1049 */     return printArray(obj, true);
/*      */   }
/*      */   
/*      */   public static String printArray(Object[] obj, boolean braces) {
/* 1053 */     return printArray(obj, braces, false);
/*      */   }
/*      */   
/*      */   public static String printArray(Object[] obj, boolean braces, boolean quote) {
/* 1057 */     if (obj == null) {
/* 1058 */       return null;
/*      */     }
/* 1060 */     StringBuilder buf = new StringBuilder();
/* 1061 */     if (braces) {
/* 1062 */       buf.append('{');
/*      */     }
/* 1064 */     for (int i = 0; i < obj.length; i++) {
/* 1065 */       if (obj[i] != null) {
/* 1066 */         buf.append(quote ? "\"" : "").append(obj[i]).append(quote ? "\"" : "");
/*      */       } else {
/* 1068 */         buf.append("null");
/*      */       } 
/* 1070 */       if (i < obj.length - 1) {
/* 1071 */         buf.append(", ");
/*      */       }
/*      */     } 
/* 1074 */     if (braces) {
/* 1075 */       buf.append('}');
/*      */     }
/* 1077 */     return buf.toString();
/*      */   }
/*      */   
/*      */   public static void printArray(PrintStream out, Object[] obj) {
/* 1081 */     out.println(printArray(obj, true));
/*      */   }
/*      */   
/*      */   public static void printArray(PrintWriter out, Object[] obj) {
/* 1085 */     out.println(printArray(obj, true));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String replace(String str, String old, String new_) {
/*      */     try {
/* 1100 */       if (str.contains(old)) {
/* 1101 */         StringBuilder buf = new StringBuilder();
/* 1102 */         int oldIndex = 0;
/*      */         int index;
/* 1104 */         while ((index = str.indexOf(old, oldIndex)) != -1) {
/* 1105 */           buf.append(str, oldIndex, index);
/* 1106 */           buf.append(new_);
/* 1107 */           oldIndex = index + old.length();
/*      */         } 
/* 1109 */         buf.append(str.substring(oldIndex));
/* 1110 */         str = buf.toString();
/*      */       } 
/* 1112 */     } catch (StringIndexOutOfBoundsException e) {
/* 1113 */       System.err.println(e);
/*      */     } 
/* 1115 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static short searchOpcode(String name) {
/* 1122 */     name = name.toLowerCase(Locale.ENGLISH);
/* 1123 */     for (short i = 0; i < Const.OPCODE_NAMES_LENGTH; i = (short)(i + 1)) {
/* 1124 */       if (Const.getOpcodeName(i).equals(name)) {
/* 1125 */         return i;
/*      */       }
/*      */     } 
/* 1128 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int setBit(int flag, int i) {
/* 1135 */     return flag | pow2(i);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String signatureToString(String signature) {
/* 1146 */     return signatureToString(signature, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String signatureToString(String signature, boolean chopit) {
/* 1158 */     String type = "";
/* 1159 */     String typeParams = "";
/* 1160 */     int index = 0;
/* 1161 */     if (signature.charAt(0) == '<') {
/*      */       
/* 1163 */       typeParams = typeParamTypesToString(signature, chopit);
/* 1164 */       index += unwrap(CONSUMER_CHARS);
/*      */     } 
/* 1166 */     if (signature.charAt(index) == '(') {
/*      */ 
/*      */       
/* 1169 */       type = typeParams + typeSignaturesToString(signature.substring(index), chopit, ')');
/* 1170 */       index += unwrap(CONSUMER_CHARS);
/*      */       
/* 1172 */       type = type + typeSignatureToString(signature.substring(index), chopit);
/* 1173 */       index += unwrap(CONSUMER_CHARS);
/*      */       
/* 1175 */       return type;
/*      */     } 
/*      */     
/* 1178 */     type = typeSignatureToString(signature.substring(index), chopit);
/* 1179 */     index += unwrap(CONSUMER_CHARS);
/* 1180 */     if (typeParams.isEmpty() && index == signature.length())
/*      */     {
/* 1182 */       return type;
/*      */     }
/*      */     
/* 1185 */     StringBuilder typeClass = new StringBuilder(typeParams);
/* 1186 */     typeClass.append(" extends ");
/* 1187 */     typeClass.append(type);
/* 1188 */     if (index < signature.length()) {
/* 1189 */       typeClass.append(" implements ");
/* 1190 */       typeClass.append(typeSignatureToString(signature.substring(index), chopit));
/* 1191 */       index += unwrap(CONSUMER_CHARS);
/*      */     } 
/* 1193 */     while (index < signature.length()) {
/* 1194 */       typeClass.append(", ");
/* 1195 */       typeClass.append(typeSignatureToString(signature.substring(index), chopit));
/* 1196 */       index += unwrap(CONSUMER_CHARS);
/*      */     } 
/* 1198 */     return typeClass.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String toHexString(byte[] bytes) {
/* 1209 */     StringBuilder buf = new StringBuilder();
/* 1210 */     for (int i = 0; i < bytes.length; i++) {
/* 1211 */       short b = byteToShort(bytes[i]);
/* 1212 */       String hex = Integer.toHexString(b);
/* 1213 */       if (b < 16) {
/* 1214 */         buf.append('0');
/*      */       }
/* 1216 */       buf.append(hex);
/* 1217 */       if (i < bytes.length - 1) {
/* 1218 */         buf.append(' ');
/*      */       }
/*      */     } 
/* 1221 */     return buf.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte typeOfMethodSignature(String signature) throws ClassFormatException {
/*      */     try {
/* 1236 */       if (signature.charAt(0) != '(') {
/* 1237 */         throw new ClassFormatException("Invalid method signature: " + signature);
/*      */       }
/* 1239 */       int index = signature.lastIndexOf(')') + 1;
/* 1240 */       return typeOfSignature(signature.substring(index));
/* 1241 */     } catch (StringIndexOutOfBoundsException e) {
/* 1242 */       throw new ClassFormatException("Invalid method signature: " + signature, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte typeOfSignature(String signature) throws ClassFormatException {
/*      */     try {
/* 1257 */       switch (signature.charAt(0)) {
/*      */         case 'B':
/* 1259 */           return 8;
/*      */         case 'C':
/* 1261 */           return 5;
/*      */         case 'D':
/* 1263 */           return 7;
/*      */         case 'F':
/* 1265 */           return 6;
/*      */         case 'I':
/* 1267 */           return 10;
/*      */         case 'J':
/* 1269 */           return 11;
/*      */         case 'L':
/*      */         case 'T':
/* 1272 */           return 14;
/*      */         case '[':
/* 1274 */           return 13;
/*      */         case 'V':
/* 1276 */           return 12;
/*      */         case 'Z':
/* 1278 */           return 4;
/*      */         case 'S':
/* 1280 */           return 9;
/*      */         case '!':
/*      */         case '*':
/*      */         case '+':
/* 1284 */           return typeOfSignature(signature.substring(1));
/*      */       } 
/* 1286 */       throw new ClassFormatException("Invalid method signature: " + signature);
/*      */     }
/* 1288 */     catch (StringIndexOutOfBoundsException e) {
/* 1289 */       throw new ClassFormatException("Invalid method signature: " + signature, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static String typeParamTypesToString(String signature, boolean chopit) {
/* 1302 */     StringBuilder typeParams = new StringBuilder("<");
/* 1303 */     int index = 1;
/*      */     
/* 1305 */     typeParams.append(typeParamTypeToString(signature.substring(index), chopit));
/* 1306 */     index += unwrap(CONSUMER_CHARS);
/*      */     
/* 1308 */     while (signature.charAt(index) != '>') {
/* 1309 */       typeParams.append(", ");
/* 1310 */       typeParams.append(typeParamTypeToString(signature.substring(index), chopit));
/* 1311 */       index += unwrap(CONSUMER_CHARS);
/*      */     } 
/* 1313 */     wrap(CONSUMER_CHARS, index + 1);
/* 1314 */     return typeParams.append(">").toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static String typeParamTypeToString(String signature, boolean chopit) {
/* 1325 */     int index = signature.indexOf(':');
/* 1326 */     if (index <= 0) {
/* 1327 */       throw new ClassFormatException("Invalid type parameter signature: " + signature);
/*      */     }
/*      */     
/* 1330 */     StringBuilder typeParam = new StringBuilder(signature.substring(0, index));
/* 1331 */     index++;
/* 1332 */     if (signature.charAt(index) != ':') {
/*      */       
/* 1334 */       typeParam.append(" extends ");
/* 1335 */       typeParam.append(typeSignatureToString(signature.substring(index), chopit));
/* 1336 */       index += unwrap(CONSUMER_CHARS);
/*      */     } 
/*      */     
/* 1339 */     while (signature.charAt(index) == ':') {
/* 1340 */       index++;
/* 1341 */       typeParam.append(" & ");
/* 1342 */       typeParam.append(typeSignatureToString(signature.substring(index), chopit));
/* 1343 */       index += unwrap(CONSUMER_CHARS);
/*      */     } 
/* 1345 */     wrap(CONSUMER_CHARS, index);
/* 1346 */     return typeParam.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static String typeSignaturesToString(String signature, boolean chopit, char term) {
/* 1359 */     StringBuilder typeList = new StringBuilder(signature.substring(0, 1));
/* 1360 */     int index = 1;
/*      */     
/* 1362 */     if (signature.charAt(index) != term) {
/* 1363 */       typeList.append(typeSignatureToString(signature.substring(index), chopit));
/* 1364 */       index += unwrap(CONSUMER_CHARS);
/*      */     } 
/*      */     
/* 1367 */     while (signature.charAt(index) != term) {
/* 1368 */       typeList.append(", ");
/* 1369 */       typeList.append(typeSignatureToString(signature.substring(index), chopit));
/* 1370 */       index += unwrap(CONSUMER_CHARS);
/*      */     } 
/* 1372 */     wrap(CONSUMER_CHARS, index + 1);
/* 1373 */     return typeList.append(term).toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String typeSignatureToString(String signature, boolean chopit) throws ClassFormatException {
/* 1389 */     wrap(CONSUMER_CHARS, 1); try {
/*      */       int index; int fromIndex; int n; int i; StringBuilder brackets; int bracketIndex; String type; StringBuilder stringBuilder1; int consumedChars; int j; int temp;
/* 1391 */       switch (signature.charAt(0)) {
/*      */         case 'B':
/* 1393 */           return "byte";
/*      */         case 'C':
/* 1395 */           return "char";
/*      */         case 'D':
/* 1397 */           return "double";
/*      */         case 'F':
/* 1399 */           return "float";
/*      */         case 'I':
/* 1401 */           return "int";
/*      */         case 'J':
/* 1403 */           return "long";
/*      */         case 'T':
/* 1405 */           index = signature.indexOf(';');
/* 1406 */           if (index < 0) {
/* 1407 */             throw new ClassFormatException("Invalid type variable signature: " + signature);
/*      */           }
/*      */           
/* 1410 */           wrap(CONSUMER_CHARS, index + 1);
/* 1411 */           return compactClassName(signature.substring(1, index), chopit);
/*      */ 
/*      */ 
/*      */         
/*      */         case 'L':
/* 1416 */           fromIndex = signature.indexOf('<');
/* 1417 */           if (fromIndex < 0) {
/* 1418 */             fromIndex = 0;
/*      */           } else {
/* 1420 */             fromIndex = signature.indexOf('>', fromIndex);
/* 1421 */             if (fromIndex < 0) {
/* 1422 */               throw new ClassFormatException("Invalid signature: " + signature);
/*      */             }
/*      */           } 
/* 1425 */           i = signature.indexOf(';', fromIndex);
/* 1426 */           if (i < 0) {
/* 1427 */             throw new ClassFormatException("Invalid signature: " + signature);
/*      */           }
/*      */ 
/*      */           
/* 1431 */           bracketIndex = signature.substring(0, i).indexOf('<');
/* 1432 */           if (bracketIndex < 0) {
/*      */             
/* 1434 */             wrap(CONSUMER_CHARS, i + 1);
/* 1435 */             return compactClassName(signature.substring(1, i), chopit);
/*      */           } 
/*      */           
/* 1438 */           fromIndex = signature.indexOf(';');
/* 1439 */           if (fromIndex < 0) {
/* 1440 */             throw new ClassFormatException("Invalid signature: " + signature);
/*      */           }
/* 1442 */           if (fromIndex < bracketIndex) {
/*      */             
/* 1444 */             wrap(CONSUMER_CHARS, fromIndex + 1);
/* 1445 */             return compactClassName(signature.substring(1, fromIndex), chopit);
/*      */           } 
/*      */ 
/*      */ 
/*      */           
/* 1450 */           stringBuilder1 = (new StringBuilder(compactClassName(signature.substring(1, bracketIndex), chopit))).append("<");
/* 1451 */           j = bracketIndex + 1;
/*      */ 
/*      */           
/* 1454 */           if (signature.charAt(j) == '+') {
/* 1455 */             stringBuilder1.append("? extends ");
/* 1456 */             j++;
/* 1457 */           } else if (signature.charAt(j) == '-') {
/* 1458 */             stringBuilder1.append("? super ");
/* 1459 */             j++;
/*      */           } 
/*      */ 
/*      */           
/* 1463 */           if (signature.charAt(j) == '*') {
/* 1464 */             stringBuilder1.append("?");
/* 1465 */             j++;
/*      */           } else {
/* 1467 */             stringBuilder1.append(typeSignatureToString(signature.substring(j), chopit));
/*      */             
/* 1469 */             j = unwrap(CONSUMER_CHARS) + j;
/* 1470 */             wrap(CONSUMER_CHARS, j);
/*      */           } 
/*      */ 
/*      */           
/* 1474 */           while (signature.charAt(j) != '>') {
/* 1475 */             stringBuilder1.append(", ");
/*      */             
/* 1477 */             if (signature.charAt(j) == '+') {
/* 1478 */               stringBuilder1.append("? extends ");
/* 1479 */               j++;
/* 1480 */             } else if (signature.charAt(j) == '-') {
/* 1481 */               stringBuilder1.append("? super ");
/* 1482 */               j++;
/*      */             } 
/* 1484 */             if (signature.charAt(j) == '*') {
/* 1485 */               stringBuilder1.append("?");
/* 1486 */               j++; continue;
/*      */             } 
/* 1488 */             stringBuilder1.append(typeSignatureToString(signature.substring(j), chopit));
/*      */             
/* 1490 */             j = unwrap(CONSUMER_CHARS) + j;
/* 1491 */             wrap(CONSUMER_CHARS, j);
/*      */           } 
/*      */ 
/*      */ 
/*      */           
/* 1496 */           j++;
/* 1497 */           stringBuilder1.append(">");
/*      */           
/* 1499 */           if (signature.charAt(j) == '.') {
/*      */             
/* 1501 */             stringBuilder1.append(".");
/*      */ 
/*      */             
/* 1504 */             stringBuilder1.append(typeSignatureToString("L" + signature.substring(j + 1), chopit));
/*      */ 
/*      */ 
/*      */             
/* 1508 */             j = unwrap(CONSUMER_CHARS) + j;
/* 1509 */             wrap(CONSUMER_CHARS, j);
/* 1510 */             return stringBuilder1.toString();
/*      */           } 
/* 1512 */           if (signature.charAt(j) != ';') {
/* 1513 */             throw new ClassFormatException("Invalid signature: " + signature);
/*      */           }
/* 1515 */           wrap(CONSUMER_CHARS, j + 1);
/* 1516 */           return stringBuilder1.toString();
/*      */         
/*      */         case 'S':
/* 1519 */           return "short";
/*      */         case 'Z':
/* 1521 */           return "boolean";
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         case '[':
/* 1527 */           brackets = new StringBuilder();
/*      */           
/* 1529 */           for (n = 0; signature.charAt(n) == '['; n++) {
/* 1530 */             brackets.append("[]");
/*      */           }
/* 1532 */           consumedChars = n;
/*      */           
/* 1534 */           type = typeSignatureToString(signature.substring(n), chopit);
/*      */ 
/*      */           
/* 1537 */           temp = unwrap(CONSUMER_CHARS) + consumedChars;
/* 1538 */           wrap(CONSUMER_CHARS, temp);
/* 1539 */           return type + brackets.toString();
/*      */         
/*      */         case 'V':
/* 1542 */           return "void";
/*      */       } 
/* 1544 */       throw new ClassFormatException("Invalid signature: `" + signature + "'");
/*      */     }
/* 1546 */     catch (StringIndexOutOfBoundsException e) {
/* 1547 */       throw new ClassFormatException("Invalid signature: " + signature, e);
/*      */     } 
/*      */   }
/*      */   
/*      */   private static int unwrap(ThreadLocal<Integer> tl) {
/* 1552 */     return ((Integer)tl.get()).intValue();
/*      */   }
/*      */   
/*      */   private static void wrap(ThreadLocal<Integer> tl, int value) {
/* 1556 */     tl.set(Integer.valueOf(value));
/*      */   }
/*      */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Utility.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */