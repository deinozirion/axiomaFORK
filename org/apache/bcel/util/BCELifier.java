/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.io.PrintWriter;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.Locale;
/*     */ import org.apache.bcel.Const;
/*     */ import org.apache.bcel.Repository;
/*     */ import org.apache.bcel.classfile.ClassParser;
/*     */ import org.apache.bcel.classfile.ConstantValue;
/*     */ import org.apache.bcel.classfile.EmptyVisitor;
/*     */ import org.apache.bcel.classfile.Field;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.classfile.Method;
/*     */ import org.apache.bcel.classfile.Utility;
/*     */ import org.apache.bcel.classfile.Visitor;
/*     */ import org.apache.bcel.generic.ArrayType;
/*     */ import org.apache.bcel.generic.ConstantPoolGen;
/*     */ import org.apache.bcel.generic.MethodGen;
/*     */ import org.apache.bcel.generic.Type;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BCELifier
/*     */   extends EmptyVisitor
/*     */ {
/*     */   public enum FLAGS
/*     */   {
/*  51 */     UNKNOWN, CLASS, METHOD;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  56 */   private static final String BASE_PACKAGE = Const.class.getPackage().getName();
/*  57 */   private static final String CONSTANT_PREFIX = Const.class.getSimpleName() + ".";
/*     */   private final JavaClass clazz;
/*     */   
/*     */   static JavaClass getJavaClass(String name) throws ClassNotFoundException, IOException {
/*     */     JavaClass javaClass;
/*  62 */     if ((javaClass = Repository.lookupClass(name)) == null) {
/*  63 */       javaClass = (new ClassParser(name)).parse();
/*     */     }
/*  65 */     return javaClass;
/*     */   }
/*     */   
/*     */   private final PrintWriter printWriter;
/*     */   private final ConstantPoolGen constantPoolGen;
/*     */   
/*     */   public static void main(String[] argv) throws Exception {
/*  72 */     if (argv.length != 1) {
/*  73 */       System.out.println("Usage: BCELifier className");
/*  74 */       System.out.println("\tThe class must exist on the classpath");
/*     */       return;
/*     */     } 
/*  77 */     BCELifier bcelifier = new BCELifier(getJavaClass(argv[0]), System.out);
/*  78 */     bcelifier.start();
/*     */   }
/*     */   
/*     */   static String printArgumentTypes(Type[] argTypes) {
/*  82 */     if (argTypes.length == 0) {
/*  83 */       return "Type.NO_ARGS";
/*     */     }
/*  85 */     StringBuilder args = new StringBuilder();
/*  86 */     for (int i = 0; i < argTypes.length; i++) {
/*  87 */       args.append(printType(argTypes[i]));
/*  88 */       if (i < argTypes.length - 1) {
/*  89 */         args.append(", ");
/*     */       }
/*     */     } 
/*  92 */     return "new Type[] { " + args.toString() + " }";
/*     */   }
/*     */   
/*     */   static String printFlags(int flags) {
/*  96 */     return printFlags(flags, FLAGS.UNKNOWN);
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
/*     */   public static String printFlags(int flags, FLAGS location) {
/* 108 */     if (flags == 0) {
/* 109 */       return "0";
/*     */     }
/* 111 */     StringBuilder buf = new StringBuilder();
/* 112 */     for (int i = 0, pow = 1; pow <= 32768; i++) {
/* 113 */       if ((flags & pow) != 0) {
/* 114 */         if (pow == 32 && location == FLAGS.CLASS) {
/* 115 */           buf.append(CONSTANT_PREFIX).append("ACC_SUPER | ");
/* 116 */         } else if (pow == 64 && location == FLAGS.METHOD) {
/* 117 */           buf.append(CONSTANT_PREFIX).append("ACC_BRIDGE | ");
/* 118 */         } else if (pow == 128 && location == FLAGS.METHOD) {
/* 119 */           buf.append(CONSTANT_PREFIX).append("ACC_VARARGS | ");
/* 120 */         } else if (i < Const.ACCESS_NAMES_LENGTH) {
/* 121 */           buf.append(CONSTANT_PREFIX).append("ACC_").append(Const.getAccessName(i).toUpperCase(Locale.ENGLISH)).append(" | ");
/*     */         } else {
/* 123 */           buf.append(String.format(CONSTANT_PREFIX + "ACC_BIT %x | ", new Object[] { Integer.valueOf(pow) }));
/*     */         } 
/*     */       }
/* 126 */       pow <<= 1;
/*     */     } 
/* 128 */     String str = buf.toString();
/* 129 */     return str.substring(0, str.length() - 3);
/*     */   }
/*     */   
/*     */   static String printType(String signature) {
/* 133 */     Type type = Type.getType(signature);
/* 134 */     byte t = type.getType();
/* 135 */     if (t <= 12) {
/* 136 */       return "Type." + Const.getTypeName(t).toUpperCase(Locale.ENGLISH);
/*     */     }
/* 138 */     if (type.toString().equals("java.lang.String")) {
/* 139 */       return "Type.STRING";
/*     */     }
/* 141 */     if (type.toString().equals("java.lang.Object")) {
/* 142 */       return "Type.OBJECT";
/*     */     }
/* 144 */     if (type.toString().equals("java.lang.StringBuffer")) {
/* 145 */       return "Type.STRINGBUFFER";
/*     */     }
/* 147 */     if (type instanceof ArrayType) {
/* 148 */       ArrayType at = (ArrayType)type;
/* 149 */       return "new ArrayType(" + printType(at.getBasicType()) + ", " + at.getDimensions() + ")";
/*     */     } 
/* 151 */     return "new ObjectType(\"" + Utility.signatureToString(signature, false) + "\")";
/*     */   }
/*     */   
/*     */   static String printType(Type type) {
/* 155 */     return printType(type.getSignature());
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
/*     */   
/*     */   public BCELifier(JavaClass clazz, OutputStream out) {
/* 171 */     this.clazz = clazz;
/* 172 */     this.printWriter = new PrintWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8), false);
/* 173 */     this.constantPoolGen = new ConstantPoolGen(this.clazz.getConstantPool());
/*     */   }
/*     */   
/*     */   private void printCreate() {
/* 177 */     this.printWriter.println("  public void create(OutputStream out) throws IOException {");
/* 178 */     Field[] fields = this.clazz.getFields();
/* 179 */     if (fields.length > 0) {
/* 180 */       this.printWriter.println("    createFields();");
/*     */     }
/* 182 */     Method[] methods = this.clazz.getMethods();
/* 183 */     for (int i = 0; i < methods.length; i++) {
/* 184 */       this.printWriter.println("    createMethod_" + i + "();");
/*     */     }
/* 186 */     this.printWriter.println("    _cg.getJavaClass().dump(out);");
/* 187 */     this.printWriter.println("  }");
/* 188 */     this.printWriter.println();
/*     */   }
/*     */   
/*     */   private void printMain() {
/* 192 */     String className = this.clazz.getClassName();
/* 193 */     this.printWriter.println("  public static void main(String[] args) throws Exception {");
/* 194 */     this.printWriter.println("    " + className + "Creator creator = new " + className + "Creator();");
/* 195 */     this.printWriter.println("    creator.create(new FileOutputStream(\"" + className + ".class\"));");
/* 196 */     this.printWriter.println("  }");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 203 */     visitJavaClass(this.clazz);
/* 204 */     this.printWriter.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitField(Field field) {
/* 209 */     this.printWriter.println();
/* 210 */     this.printWriter.println("    field = new FieldGen(" + 
/* 211 */         printFlags(field.getAccessFlags()) + ", " + printType(field.getSignature()) + ", \"" + field.getName() + "\", _cp);");
/* 212 */     ConstantValue cv = field.getConstantValue();
/* 213 */     if (cv != null) {
/* 214 */       this.printWriter.println("    field.setInitValue(" + cv + ")");
/*     */     }
/* 216 */     this.printWriter.println("    _cg.addField(field.getField());");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitJavaClass(JavaClass clazz) {
/* 221 */     String className = clazz.getClassName();
/* 222 */     String superName = clazz.getSuperclassName();
/* 223 */     String packageName = clazz.getPackageName();
/* 224 */     String inter = Utility.printArray((Object[])clazz.getInterfaceNames(), false, true);
/* 225 */     if (StringUtils.isNotEmpty(inter)) {
/* 226 */       className = className.substring(packageName.length() + 1);
/* 227 */       this.printWriter.println("package " + packageName + ";");
/* 228 */       this.printWriter.println();
/*     */     } 
/* 230 */     this.printWriter.println("import " + BASE_PACKAGE + ".generic.*;");
/* 231 */     this.printWriter.println("import " + BASE_PACKAGE + ".classfile.*;");
/* 232 */     this.printWriter.println("import " + BASE_PACKAGE + ".*;");
/* 233 */     this.printWriter.println("import java.io.*;");
/* 234 */     this.printWriter.println();
/* 235 */     this.printWriter.println("public class " + className + "Creator {");
/* 236 */     this.printWriter.println("  private InstructionFactory _factory;");
/* 237 */     this.printWriter.println("  private ConstantPoolGen    _cp;");
/* 238 */     this.printWriter.println("  private ClassGen           _cg;");
/* 239 */     this.printWriter.println();
/* 240 */     this.printWriter.println("  public " + className + "Creator() {");
/* 241 */     this.printWriter.println("    _cg = new ClassGen(\"" + (packageName.isEmpty() ? className : (packageName + "." + className)) + "\", \"" + superName + "\", \"" + clazz
/* 242 */         .getSourceFileName() + "\", " + printFlags(clazz.getAccessFlags(), FLAGS.CLASS) + ", new String[] { " + inter + " });");
/* 243 */     this.printWriter.println("    _cg.setMajor(" + clazz.getMajor() + ");");
/* 244 */     this.printWriter.println("    _cg.setMinor(" + clazz.getMinor() + ");");
/* 245 */     this.printWriter.println();
/* 246 */     this.printWriter.println("    _cp = _cg.getConstantPool();");
/* 247 */     this.printWriter.println("    _factory = new InstructionFactory(_cg, _cp);");
/* 248 */     this.printWriter.println("  }");
/* 249 */     this.printWriter.println();
/* 250 */     printCreate();
/* 251 */     Field[] fields = clazz.getFields();
/* 252 */     if (fields.length > 0) {
/* 253 */       this.printWriter.println("  private void createFields() {");
/* 254 */       this.printWriter.println("    FieldGen field;");
/* 255 */       for (Field field : fields) {
/* 256 */         field.accept((Visitor)this);
/*     */       }
/* 258 */       this.printWriter.println("  }");
/* 259 */       this.printWriter.println();
/*     */     } 
/* 261 */     Method[] methods = clazz.getMethods();
/* 262 */     for (int i = 0; i < methods.length; i++) {
/* 263 */       this.printWriter.println("  private void createMethod_" + i + "() {");
/* 264 */       methods[i].accept((Visitor)this);
/* 265 */       this.printWriter.println("  }");
/* 266 */       this.printWriter.println();
/*     */     } 
/* 268 */     printMain();
/* 269 */     this.printWriter.println("}");
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitMethod(Method method) {
/* 274 */     MethodGen mg = new MethodGen(method, this.clazz.getClassName(), this.constantPoolGen);
/* 275 */     this.printWriter.println("    InstructionList il = new InstructionList();");
/* 276 */     this.printWriter.println("    MethodGen method = new MethodGen(" + printFlags(method.getAccessFlags(), FLAGS.METHOD) + ", " + printType(mg.getReturnType()) + ", " + 
/* 277 */         printArgumentTypes(mg.getArgumentTypes()) + ", new String[] { " + Utility.printArray((Object[])mg.getArgumentNames(), false, true) + " }, \"" + method
/* 278 */         .getName() + "\", \"" + this.clazz.getClassName() + "\", il, _cp);");
/* 279 */     this.printWriter.println();
/* 280 */     BCELFactory factory = new BCELFactory(mg, this.printWriter);
/* 281 */     factory.start();
/* 282 */     this.printWriter.println("    method.setMaxStack();");
/* 283 */     this.printWriter.println("    method.setMaxLocals();");
/* 284 */     this.printWriter.println("    _cg.addMethod(method.getMethod());");
/* 285 */     this.printWriter.println("    il.dispose();");
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\BCELifier.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */