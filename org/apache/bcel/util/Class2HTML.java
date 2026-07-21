/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.nio.charset.Charset;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import org.apache.bcel.Constants;
/*     */ import org.apache.bcel.classfile.Attribute;
/*     */ import org.apache.bcel.classfile.ClassParser;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.JavaClass;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Class2HTML
/*     */   implements Constants
/*     */ {
/*     */   private static String classPackage;
/*     */   private static String className;
/*     */   private static ConstantPool constantPool;
/*  59 */   private static final Set<String> basicTypes = new HashSet<>(); private final JavaClass javaClass;
/*     */   static {
/*  61 */     basicTypes.add("int");
/*  62 */     basicTypes.add("short");
/*  63 */     basicTypes.add("boolean");
/*  64 */     basicTypes.add("void");
/*  65 */     basicTypes.add("char");
/*  66 */     basicTypes.add("byte");
/*  67 */     basicTypes.add("long");
/*  68 */     basicTypes.add("double");
/*  69 */     basicTypes.add("float");
/*     */   }
/*     */   private final String dir;
/*     */   public static void main(String[] argv) throws IOException {
/*  73 */     String[] fileName = new String[argv.length];
/*  74 */     int files = 0;
/*  75 */     ClassParser parser = null;
/*  76 */     JavaClass javaClass = null;
/*  77 */     String zipFile = null;
/*  78 */     char sep = File.separatorChar;
/*  79 */     String dir = "." + sep;
/*     */     
/*     */     int i;
/*     */     
/*  83 */     for (i = 0; i < argv.length; i++) {
/*  84 */       if (argv[i].charAt(0) == '-') {
/*  85 */         if (argv[i].equals("-d")) {
/*  86 */           dir = argv[++i];
/*  87 */           if (!dir.endsWith("" + sep)) {
/*  88 */             dir = dir + sep;
/*     */           }
/*  90 */           File store = new File(dir);
/*  91 */           if (!store.isDirectory()) {
/*  92 */             boolean created = store.mkdirs();
/*  93 */             if (!created && !store.isDirectory()) {
/*  94 */               System.out.println("Tried to create the directory " + dir + " but failed");
/*     */             }
/*     */           } 
/*  97 */         } else if (argv[i].equals("-zip")) {
/*  98 */           zipFile = argv[++i];
/*     */         } else {
/* 100 */           System.out.println("Unknown option " + argv[i]);
/*     */         } 
/*     */       } else {
/* 103 */         fileName[files++] = argv[i];
/*     */       } 
/*     */     } 
/* 106 */     if (files == 0) {
/* 107 */       System.err.println("Class2HTML: No input files specified.");
/*     */     } else {
/* 109 */       for (i = 0; i < files; i++) {
/* 110 */         System.out.print("Processing " + fileName[i] + "...");
/* 111 */         if (zipFile == null) {
/* 112 */           parser = new ClassParser(fileName[i]);
/*     */         } else {
/* 114 */           parser = new ClassParser(zipFile, fileName[i]);
/*     */         } 
/* 116 */         javaClass = parser.parse();
/* 117 */         new Class2HTML(javaClass, dir);
/* 118 */         System.out.println("Done.");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static String referenceClass(int index) {
/* 127 */     String str = constantPool.getConstantString(index, (byte)7);
/* 128 */     str = Utility.compactClassName(str);
/* 129 */     str = Utility.compactClassName(str, classPackage + ".", true);
/* 130 */     return "<A HREF=\"" + className + "_cp.html#cp" + index + "\" TARGET=ConstantPool>" + str + "</A>";
/*     */   }
/*     */   
/*     */   static String referenceType(String type) {
/* 134 */     String shortType = Utility.compactClassName(type);
/* 135 */     shortType = Utility.compactClassName(shortType, classPackage + ".", true);
/* 136 */     int index = type.indexOf('[');
/* 137 */     String baseType = type;
/* 138 */     if (index > -1) {
/* 139 */       baseType = type.substring(0, index);
/*     */     }
/*     */     
/* 142 */     if (basicTypes.contains(baseType)) {
/* 143 */       return "<FONT COLOR=\"#00FF00\">" + type + "</FONT>";
/*     */     }
/* 145 */     return "<A HREF=\"" + baseType + ".html\" TARGET=_top>" + shortType + "</A>";
/*     */   }
/*     */   
/*     */   static String toHTML(String str) {
/* 149 */     StringBuilder buf = new StringBuilder();
/* 150 */     for (int i = 0; i < str.length(); i++) {
/*     */       char ch;
/* 152 */       switch (ch = str.charAt(i)) {
/*     */         case '<':
/* 154 */           buf.append("&lt;");
/*     */           break;
/*     */         case '>':
/* 157 */           buf.append("&gt;");
/*     */           break;
/*     */         case '\n':
/* 160 */           buf.append("\\n");
/*     */           break;
/*     */         case '\r':
/* 163 */           buf.append("\\r");
/*     */           break;
/*     */         default:
/* 166 */           buf.append(ch); break;
/*     */       } 
/*     */     } 
/* 169 */     return buf.toString();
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
/*     */   public Class2HTML(JavaClass javaClass, String dir) throws IOException {
/* 183 */     this(javaClass, dir, StandardCharsets.UTF_8);
/*     */   }
/*     */   
/*     */   private Class2HTML(JavaClass javaClass, String dir, Charset charset) throws IOException {
/* 187 */     Method[] methods = javaClass.getMethods();
/* 188 */     this.javaClass = javaClass;
/* 189 */     this.dir = dir;
/* 190 */     className = javaClass.getClassName();
/* 191 */     constantPool = javaClass.getConstantPool();
/*     */     
/* 193 */     int index = className.lastIndexOf('.');
/* 194 */     if (index > -1) {
/* 195 */       classPackage = className.substring(0, index);
/*     */     } else {
/* 197 */       classPackage = "";
/*     */     } 
/* 199 */     ConstantHTML constantHtml = new ConstantHTML(dir, className, classPackage, methods, constantPool, charset);
/*     */ 
/*     */ 
/*     */     
/* 203 */     try (AttributeHTML attributeHtml = new AttributeHTML(dir, className, constantPool, constantHtml, charset)) {
/* 204 */       new MethodHTML(dir, className, methods, javaClass.getFields(), constantHtml, attributeHtml, charset);
/*     */       
/* 206 */       writeMainHTML(attributeHtml, charset);
/* 207 */       new CodeHTML(dir, className, methods, constantPool, constantHtml, charset);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void writeMainHTML(AttributeHTML attributeHtml, Charset charset) throws FileNotFoundException, UnsupportedEncodingException {
/* 212 */     try (PrintWriter file = new PrintWriter(this.dir + className + ".html", charset.name())) {
/* 213 */       file.println("<HTML>\n<HEAD><TITLE>Documentation for " + className + "</TITLE></HEAD>\n<FRAMESET BORDER=1 cols=\"30%,*\">\n<FRAMESET BORDER=1 rows=\"80%,*\">\n<FRAME NAME=\"ConstantPool\" SRC=\"" + className + "_cp.html\"\n MARGINWIDTH=\"0\" MARGINHEIGHT=\"0\" FRAMEBORDER=\"1\" SCROLLING=\"AUTO\">\n<FRAME NAME=\"Attributes\" SRC=\"" + className + "_attributes.html\"\n MARGINWIDTH=\"0\" MARGINHEIGHT=\"0\" FRAMEBORDER=\"1\" SCROLLING=\"AUTO\">\n</FRAMESET>\n<FRAMESET BORDER=1 rows=\"80%,*\">\n<FRAME NAME=\"Code\" SRC=\"" + className + "_code.html\"\n MARGINWIDTH=0 MARGINHEIGHT=0 FRAMEBORDER=1 SCROLLING=\"AUTO\">\n<FRAME NAME=\"Methods\" SRC=\"" + className + "_methods.html\"\n MARGINWIDTH=0 MARGINHEIGHT=0 FRAMEBORDER=1 SCROLLING=\"AUTO\">\n</FRAMESET></FRAMESET></HTML>");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 221 */     Attribute[] attributes = this.javaClass.getAttributes();
/* 222 */     for (int i = 0; i < attributes.length; i++)
/* 223 */       attributeHtml.writeAttribute(attributes[i], "class" + i); 
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\Class2HTML.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */