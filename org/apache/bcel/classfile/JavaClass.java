/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.OutputStream;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.StringTokenizer;
/*     */ import java.util.TreeSet;
/*     */ import org.apache.bcel.generic.Type;
/*     */ import org.apache.bcel.util.BCELComparator;
/*     */ import org.apache.bcel.util.ClassQueue;
/*     */ import org.apache.bcel.util.Repository;
/*     */ import org.apache.bcel.util.SyntheticRepository;
/*     */ import org.apache.commons.lang3.ArrayUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JavaClass
/*     */   extends AccessFlags
/*     */   implements Cloneable, Node, Comparable<JavaClass>
/*     */ {
/*  55 */   public static final JavaClass[] EMPTY_ARRAY = new JavaClass[0];
/*     */   
/*     */   public static final byte HEAP = 1;
/*     */   public static final byte FILE = 2;
/*     */   public static final byte ZIP = 3;
/*  60 */   private static final boolean debug = Boolean.getBoolean("JavaClass.debug");
/*  61 */   private static BCELComparator bcelComparator = new BCELComparator()
/*     */     {
/*     */       public boolean equals(Object o1, Object o2)
/*     */       {
/*  65 */         JavaClass THIS = (JavaClass)o1;
/*  66 */         JavaClass THAT = (JavaClass)o2;
/*  67 */         return Objects.equals(THIS.getClassName(), THAT.getClassName());
/*     */       }
/*     */ 
/*     */       
/*     */       public int hashCode(Object o) {
/*  72 */         JavaClass THIS = (JavaClass)o;
/*  73 */         return THIS.getClassName().hashCode();
/*     */       }
/*     */     };
/*     */   
/*     */   private String fileName;
/*     */   private final String packageName;
/*     */   
/*     */   static void Debug(String str) {
/*  81 */     if (debug) {
/*  82 */       System.out.println(str);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BCELComparator getComparator() {
/*  90 */     return bcelComparator;
/*     */   }
/*     */   
/*     */   private static String indent(Object obj) {
/*  94 */     StringTokenizer tokenizer = new StringTokenizer(obj.toString(), "\n");
/*  95 */     StringBuilder buf = new StringBuilder();
/*  96 */     while (tokenizer.hasMoreTokens()) {
/*  97 */       buf.append("\t").append(tokenizer.nextToken()).append("\n");
/*     */     }
/*  99 */     return buf.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setComparator(BCELComparator comparator) {
/* 106 */     bcelComparator = comparator;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 111 */   private String sourceFileName = "<Unknown>";
/*     */   
/*     */   private int classNameIndex;
/*     */   private int superclassNameIndex;
/*     */   private String className;
/*     */   private String superclassName;
/*     */   private int major;
/*     */   private int minor;
/*     */   private ConstantPool constantPool;
/*     */   private int[] interfaces;
/*     */   private String[] interfaceNames;
/*     */   private Field[] fields;
/*     */   private Method[] methods;
/*     */   private Attribute[] attributes;
/*     */   private AnnotationEntry[] annotations;
/* 126 */   private byte source = 1;
/*     */ 
/*     */   
/*     */   private boolean isAnonymous;
/*     */ 
/*     */   
/*     */   private boolean isNested;
/*     */ 
/*     */   
/*     */   private boolean computedNestedTypeStatus;
/*     */ 
/*     */   
/* 138 */   private transient Repository repository = (Repository)SyntheticRepository.getInstance();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass(int classNameIndex, int superclassNameIndex, String fileName, int major, int minor, int accessFlags, ConstantPool constantPool, int[] interfaces, Field[] fields, Method[] methods, Attribute[] attributes) {
/* 157 */     this(classNameIndex, superclassNameIndex, fileName, major, minor, accessFlags, constantPool, interfaces, fields, methods, attributes, (byte)1);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass(int classNameIndex, int superclassNameIndex, String fileName, int major, int minor, int accessFlags, ConstantPool constantPool, int[] interfaces, Field[] fields, Method[] methods, Attribute[] attributes, byte source) {
/* 179 */     super(accessFlags);
/* 180 */     if (interfaces == null) {
/* 181 */       interfaces = ArrayUtils.EMPTY_INT_ARRAY;
/*     */     }
/* 183 */     if (attributes == null) {
/* 184 */       attributes = Attribute.EMPTY_ARRAY;
/*     */     }
/* 186 */     if (fields == null) {
/* 187 */       fields = Field.EMPTY_FIELD_ARRAY;
/*     */     }
/* 189 */     if (methods == null) {
/* 190 */       methods = Method.EMPTY_METHOD_ARRAY;
/*     */     }
/* 192 */     this.classNameIndex = classNameIndex;
/* 193 */     this.superclassNameIndex = superclassNameIndex;
/* 194 */     this.fileName = fileName;
/* 195 */     this.major = major;
/* 196 */     this.minor = minor;
/* 197 */     this.constantPool = constantPool;
/* 198 */     this.interfaces = interfaces;
/* 199 */     this.fields = fields;
/* 200 */     this.methods = methods;
/* 201 */     this.attributes = attributes;
/* 202 */     this.source = source;
/*     */     
/* 204 */     for (Attribute attribute : attributes) {
/* 205 */       if (attribute instanceof SourceFile) {
/* 206 */         this.sourceFileName = ((SourceFile)attribute).getSourceFileName();
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 214 */     this.className = constantPool.getConstantString(classNameIndex, (byte)7);
/* 215 */     this.className = Utility.compactClassName(this.className, false);
/* 216 */     int index = this.className.lastIndexOf('.');
/* 217 */     if (index < 0) {
/* 218 */       this.packageName = "";
/*     */     } else {
/* 220 */       this.packageName = this.className.substring(0, index);
/*     */     } 
/* 222 */     if (superclassNameIndex > 0) {
/*     */       
/* 224 */       this.superclassName = constantPool.getConstantString(superclassNameIndex, (byte)7);
/* 225 */       this.superclassName = Utility.compactClassName(this.superclassName, false);
/*     */     } else {
/* 227 */       this.superclassName = "java.lang.Object";
/*     */     } 
/* 229 */     this.interfaceNames = new String[interfaces.length];
/* 230 */     for (int i = 0; i < interfaces.length; i++) {
/* 231 */       String str = constantPool.getConstantString(interfaces[i], (byte)7);
/* 232 */       this.interfaceNames[i] = Utility.compactClassName(str, false);
/*     */     } 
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
/* 244 */     v.visitJavaClass(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int compareTo(JavaClass obj) {
/* 254 */     return getClassName().compareTo(obj.getClassName());
/*     */   }
/*     */   
/*     */   private void computeNestedTypeStatus() {
/* 258 */     if (this.computedNestedTypeStatus) {
/*     */       return;
/*     */     }
/* 261 */     for (Attribute attribute : this.attributes) {
/* 262 */       if (attribute instanceof InnerClasses) {
/* 263 */         ((InnerClasses)attribute).forEach(innerClass -> {
/*     */               boolean innerClassAttributeRefersToMe = false;
/*     */               String innerClassName = this.constantPool.getConstantString(innerClass.getInnerClassIndex(), (byte)7);
/*     */               innerClassName = Utility.compactClassName(innerClassName, false);
/*     */               if (innerClassName.equals(getClassName())) {
/*     */                 innerClassAttributeRefersToMe = true;
/*     */               }
/*     */               if (innerClassAttributeRefersToMe) {
/*     */                 this.isNested = true;
/*     */                 if (innerClass.getInnerNameIndex() == 0) {
/*     */                   this.isAnonymous = true;
/*     */                 }
/*     */               } 
/*     */             });
/*     */       }
/*     */     } 
/* 279 */     this.computedNestedTypeStatus = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass copy() {
/*     */     try {
/* 287 */       JavaClass c = (JavaClass)clone();
/* 288 */       c.constantPool = this.constantPool.copy();
/* 289 */       c.interfaces = (int[])this.interfaces.clone();
/* 290 */       c.interfaceNames = (String[])this.interfaceNames.clone();
/* 291 */       c.fields = new Field[this.fields.length];
/* 292 */       Arrays.setAll(c.fields, i -> this.fields[i].copy(c.constantPool));
/* 293 */       c.methods = new Method[this.methods.length];
/* 294 */       Arrays.setAll(c.methods, i -> this.methods[i].copy(c.constantPool));
/* 295 */       c.attributes = new Attribute[this.attributes.length];
/* 296 */       Arrays.setAll(c.attributes, i -> this.attributes[i].copy(c.constantPool));
/* 297 */       return c;
/* 298 */     } catch (CloneNotSupportedException e) {
/* 299 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 310 */     file.writeInt(-889275714);
/* 311 */     file.writeShort(this.minor);
/* 312 */     file.writeShort(this.major);
/* 313 */     this.constantPool.dump(file);
/* 314 */     file.writeShort(getAccessFlags());
/* 315 */     file.writeShort(this.classNameIndex);
/* 316 */     file.writeShort(this.superclassNameIndex);
/* 317 */     file.writeShort(this.interfaces.length);
/* 318 */     for (int interface1 : this.interfaces) {
/* 319 */       file.writeShort(interface1);
/*     */     }
/* 321 */     file.writeShort(this.fields.length);
/* 322 */     for (Field field : this.fields) {
/* 323 */       field.dump(file);
/*     */     }
/* 325 */     file.writeShort(this.methods.length);
/* 326 */     for (Method method : this.methods) {
/* 327 */       method.dump(file);
/*     */     }
/* 329 */     if (this.attributes != null) {
/* 330 */       file.writeShort(this.attributes.length);
/* 331 */       for (Attribute attribute : this.attributes) {
/* 332 */         attribute.dump(file);
/*     */       }
/*     */     } else {
/* 335 */       file.writeShort(0);
/*     */     } 
/* 337 */     file.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(File file) throws IOException {
/* 347 */     String parent = file.getParent();
/* 348 */     if (parent != null) {
/* 349 */       File dir = new File(parent);
/* 350 */       if (!dir.mkdirs() && !dir.isDirectory()) {
/* 351 */         throw new IOException("Could not create the directory " + dir);
/*     */       }
/*     */     } 
/* 354 */     try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
/* 355 */       dump(dos);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(OutputStream file) throws IOException {
/* 366 */     dump(new DataOutputStream(file));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(String fileName) throws IOException {
/* 376 */     dump(new File(fileName));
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
/* 387 */     return bcelComparator.equals(this, obj);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass[] getAllInterfaces() throws ClassNotFoundException {
/* 394 */     ClassQueue queue = new ClassQueue();
/* 395 */     Set<JavaClass> allInterfaces = new TreeSet<>();
/* 396 */     queue.enqueue(this);
/* 397 */     while (!queue.empty()) {
/* 398 */       JavaClass clazz = queue.dequeue();
/* 399 */       JavaClass souper = clazz.getSuperClass();
/* 400 */       JavaClass[] interfaces = clazz.getInterfaces();
/* 401 */       if (clazz.isInterface()) {
/* 402 */         allInterfaces.add(clazz);
/* 403 */       } else if (souper != null) {
/* 404 */         queue.enqueue(souper);
/*     */       } 
/* 406 */       for (JavaClass iface : interfaces) {
/* 407 */         queue.enqueue(iface);
/*     */       }
/*     */     } 
/* 410 */     return allInterfaces.<JavaClass>toArray(EMPTY_ARRAY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnnotationEntry[] getAnnotationEntries() {
/* 418 */     if (this.annotations == null) {
/* 419 */       this.annotations = AnnotationEntry.createAnnotationEntries(getAttributes());
/*     */     }
/*     */     
/* 422 */     return this.annotations;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Attribute[] getAttributes() {
/* 429 */     return this.attributes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getBytes() {
/* 436 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/* 437 */     try (DataOutputStream dos = new DataOutputStream(baos)) {
/* 438 */       dump(dos);
/* 439 */     } catch (IOException e) {
/* 440 */       e.printStackTrace();
/*     */     } 
/* 442 */     return baos.toByteArray();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getClassName() {
/* 449 */     return this.className;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getClassNameIndex() {
/* 456 */     return this.classNameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool getConstantPool() {
/* 463 */     return this.constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Field[] getFields() {
/* 471 */     return this.fields;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFileName() {
/* 478 */     return this.fileName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getInterfaceIndices() {
/* 485 */     return this.interfaces;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String[] getInterfaceNames() {
/* 492 */     return this.interfaceNames;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass[] getInterfaces() throws ClassNotFoundException {
/* 499 */     String[] interfaces = getInterfaceNames();
/* 500 */     JavaClass[] classes = new JavaClass[interfaces.length];
/* 501 */     for (int i = 0; i < interfaces.length; i++) {
/* 502 */       classes[i] = this.repository.loadClass(interfaces[i]);
/*     */     }
/* 504 */     return classes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMajor() {
/* 511 */     return this.major;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method getMethod(Method m) {
/* 518 */     for (Method method : this.methods) {
/* 519 */       if (m.getName().equals(method.getName()) && m.getModifiers() == method.getModifiers() && Type.getSignature(m).equals(method.getSignature())) {
/* 520 */         return method;
/*     */       }
/*     */     } 
/* 523 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method[] getMethods() {
/* 530 */     return this.methods;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMinor() {
/* 537 */     return this.minor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPackageName() {
/* 544 */     return this.packageName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Repository getRepository() {
/* 552 */     return this.repository;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final byte getSource() {
/* 559 */     return this.source;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSourceFileName() {
/* 566 */     return this.sourceFileName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass getSuperClass() throws ClassNotFoundException {
/* 574 */     if ("java.lang.Object".equals(getClassName())) {
/* 575 */       return null;
/*     */     }
/* 577 */     return this.repository.loadClass(getSuperclassName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass[] getSuperClasses() throws ClassNotFoundException {
/* 585 */     JavaClass clazz = this;
/* 586 */     List<JavaClass> allSuperClasses = new ArrayList<>();
/* 587 */     for (clazz = clazz.getSuperClass(); clazz != null; clazz = clazz.getSuperClass()) {
/* 588 */       allSuperClasses.add(clazz);
/*     */     }
/* 590 */     return allSuperClasses.<JavaClass>toArray(EMPTY_ARRAY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getSuperclassName() {
/* 600 */     return this.superclassName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSuperclassNameIndex() {
/* 607 */     return this.superclassNameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 617 */     return bcelComparator.hashCode(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean implementationOf(JavaClass inter) throws ClassNotFoundException {
/* 625 */     if (!inter.isInterface()) {
/* 626 */       throw new IllegalArgumentException(inter.getClassName() + " is no interface");
/*     */     }
/* 628 */     if (equals(inter)) {
/* 629 */       return true;
/*     */     }
/* 631 */     JavaClass[] superInterfaces = getAllInterfaces();
/* 632 */     for (JavaClass superInterface : superInterfaces) {
/* 633 */       if (superInterface.equals(inter)) {
/* 634 */         return true;
/*     */       }
/*     */     } 
/* 637 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean instanceOf(JavaClass superclass) throws ClassNotFoundException {
/* 647 */     if (equals(superclass)) {
/* 648 */       return true;
/*     */     }
/* 650 */     for (JavaClass clazz : getSuperClasses()) {
/* 651 */       if (clazz.equals(superclass)) {
/* 652 */         return true;
/*     */       }
/*     */     } 
/* 655 */     if (superclass.isInterface()) {
/* 656 */       return implementationOf(superclass);
/*     */     }
/* 658 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isAnonymous() {
/* 665 */     computeNestedTypeStatus();
/* 666 */     return this.isAnonymous;
/*     */   }
/*     */   
/*     */   public final boolean isClass() {
/* 670 */     return ((getAccessFlags() & 0x200) == 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isNested() {
/* 677 */     computeNestedTypeStatus();
/* 678 */     return this.isNested;
/*     */   }
/*     */   
/*     */   public final boolean isSuper() {
/* 682 */     return ((getAccessFlags() & 0x20) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAttributes(Attribute[] attributes) {
/* 689 */     this.attributes = attributes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClassName(String className) {
/* 696 */     this.className = className;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClassNameIndex(int classNameIndex) {
/* 703 */     this.classNameIndex = classNameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setConstantPool(ConstantPool constantPool) {
/* 710 */     this.constantPool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFields(Field[] fields) {
/* 717 */     this.fields = fields;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFileName(String fileName) {
/* 724 */     this.fileName = fileName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInterfaceNames(String[] interfaceNames) {
/* 731 */     this.interfaceNames = interfaceNames;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInterfaces(int[] interfaces) {
/* 738 */     this.interfaces = interfaces;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMajor(int major) {
/* 745 */     this.major = major;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMethods(Method[] methods) {
/* 752 */     this.methods = methods;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMinor(int minor) {
/* 759 */     this.minor = minor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRepository(Repository repository) {
/* 766 */     this.repository = repository;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSourceFileName(String sourceFileName) {
/* 773 */     this.sourceFileName = sourceFileName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSuperclassName(String superclassName) {
/* 780 */     this.superclassName = superclassName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSuperclassNameIndex(int superclassNameIndex) {
/* 787 */     this.superclassNameIndex = superclassNameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 795 */     String access = Utility.accessToString(getAccessFlags(), true);
/* 796 */     access = access.isEmpty() ? "" : (access + " ");
/* 797 */     StringBuilder buf = new StringBuilder(128);
/* 798 */     buf.append(access).append(Utility.classOrInterface(getAccessFlags())).append(" ").append(this.className).append(" extends ")
/* 799 */       .append(Utility.compactClassName(this.superclassName, false)).append('\n');
/* 800 */     int size = this.interfaces.length;
/* 801 */     if (size > 0) {
/* 802 */       buf.append("implements\t\t");
/* 803 */       for (int i = 0; i < size; i++) {
/* 804 */         buf.append(this.interfaceNames[i]);
/* 805 */         if (i < size - 1) {
/* 806 */           buf.append(", ");
/*     */         }
/*     */       } 
/* 809 */       buf.append('\n');
/*     */     } 
/* 811 */     buf.append("file name\t\t").append(this.fileName).append('\n');
/* 812 */     buf.append("compiled from\t\t").append(this.sourceFileName).append('\n');
/* 813 */     buf.append("compiler version\t").append(this.major).append(".").append(this.minor).append('\n');
/* 814 */     buf.append("access flags\t\t").append(getAccessFlags()).append('\n');
/* 815 */     buf.append("constant pool\t\t").append(this.constantPool.getLength()).append(" entries\n");
/* 816 */     buf.append("ACC_SUPER flag\t\t").append(isSuper()).append("\n");
/* 817 */     if (this.attributes.length > 0) {
/* 818 */       buf.append("\nAttribute(s):\n");
/* 819 */       for (Attribute attribute : this.attributes) {
/* 820 */         buf.append(indent(attribute));
/*     */       }
/*     */     } 
/* 823 */     AnnotationEntry[] annotations = getAnnotationEntries();
/* 824 */     if (annotations != null && annotations.length > 0) {
/* 825 */       buf.append("\nAnnotation(s):\n");
/* 826 */       for (AnnotationEntry annotation : annotations) {
/* 827 */         buf.append(indent(annotation));
/*     */       }
/*     */     } 
/* 830 */     if (this.fields.length > 0) {
/* 831 */       buf.append("\n").append(this.fields.length).append(" fields:\n");
/* 832 */       for (Field field : this.fields) {
/* 833 */         buf.append("\t").append(field).append('\n');
/*     */       }
/*     */     } 
/* 836 */     if (this.methods.length > 0) {
/* 837 */       buf.append("\n").append(this.methods.length).append(" methods:\n");
/* 838 */       for (Method method : this.methods) {
/* 839 */         buf.append("\t").append(method).append('\n');
/*     */       }
/*     */     } 
/* 842 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\JavaClass.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */