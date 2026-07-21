/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import org.apache.bcel.classfile.AccessFlags;
/*     */ import org.apache.bcel.classfile.AnnotationEntry;
/*     */ import org.apache.bcel.classfile.Attribute;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.Field;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.classfile.Method;
/*     */ import org.apache.bcel.classfile.RuntimeInvisibleAnnotations;
/*     */ import org.apache.bcel.classfile.RuntimeVisibleAnnotations;
/*     */ import org.apache.bcel.classfile.SourceFile;
/*     */ import org.apache.bcel.classfile.Utility;
/*     */ import org.apache.bcel.util.BCELComparator;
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
/*     */ public class ClassGen
/*     */   extends AccessFlags
/*     */   implements Cloneable
/*     */ {
/*  47 */   private static BCELComparator bcelComparator = new BCELComparator()
/*     */     {
/*     */       public boolean equals(Object o1, Object o2)
/*     */       {
/*  51 */         ClassGen THIS = (ClassGen)o1;
/*  52 */         ClassGen THAT = (ClassGen)o2;
/*  53 */         return Objects.equals(THIS.getClassName(), THAT.getClassName());
/*     */       }
/*     */ 
/*     */       
/*     */       public int hashCode(Object o) {
/*  58 */         ClassGen THIS = (ClassGen)o;
/*  59 */         return THIS.getClassName().hashCode();
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private String className;
/*     */   
/*     */   public static BCELComparator getComparator() {
/*  67 */     return bcelComparator;
/*     */   }
/*     */   
/*     */   private String superClassName;
/*     */   private final String fileName;
/*     */   
/*     */   public static void setComparator(BCELComparator comparator) {
/*  74 */     bcelComparator = comparator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  83 */   private int classNameIndex = -1;
/*  84 */   private int superclassNameIndex = -1;
/*  85 */   private int major = 45;
/*  86 */   private int minor = 3;
/*     */   
/*     */   private ConstantPoolGen cp;
/*  89 */   private final List<Field> fieldList = new ArrayList<>();
/*  90 */   private final List<Method> methodList = new ArrayList<>();
/*     */   
/*  92 */   private final List<Attribute> attributeList = new ArrayList<>();
/*     */   
/*  94 */   private final List<String> interfaceList = new ArrayList<>();
/*     */   
/*  96 */   private final List<AnnotationEntryGen> annotationList = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   private List<ClassObserver> observers;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassGen(JavaClass clazz) {
/* 106 */     super(clazz.getAccessFlags());
/* 107 */     this.classNameIndex = clazz.getClassNameIndex();
/* 108 */     this.superclassNameIndex = clazz.getSuperclassNameIndex();
/* 109 */     this.className = clazz.getClassName();
/* 110 */     this.superClassName = clazz.getSuperclassName();
/* 111 */     this.fileName = clazz.getSourceFileName();
/* 112 */     this.cp = new ConstantPoolGen(clazz.getConstantPool());
/* 113 */     this.major = clazz.getMajor();
/* 114 */     this.minor = clazz.getMinor();
/* 115 */     Attribute[] attributes = clazz.getAttributes();
/*     */     
/* 117 */     AnnotationEntryGen[] annotations = unpackAnnotations(attributes);
/* 118 */     Collections.addAll(this.interfaceList, clazz.getInterfaceNames());
/* 119 */     for (Attribute attribute : attributes) {
/* 120 */       if (!(attribute instanceof org.apache.bcel.classfile.Annotations)) {
/* 121 */         addAttribute(attribute);
/*     */       }
/*     */     } 
/* 124 */     Collections.addAll(this.annotationList, annotations);
/* 125 */     Collections.addAll(this.methodList, clazz.getMethods());
/* 126 */     Collections.addAll(this.fieldList, clazz.getFields());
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
/*     */   public ClassGen(String className, String superClassName, String fileName, int accessFlags, String[] interfaces) {
/* 139 */     this(className, superClassName, fileName, accessFlags, interfaces, new ConstantPoolGen());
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
/*     */   public ClassGen(String className, String superClassName, String fileName, int accessFlags, String[] interfaces, ConstantPoolGen cp) {
/* 154 */     super(accessFlags);
/* 155 */     this.className = className;
/* 156 */     this.superClassName = superClassName;
/* 157 */     this.fileName = fileName;
/* 158 */     this.cp = cp;
/*     */     
/* 160 */     if (fileName != null) {
/* 161 */       addAttribute((Attribute)new SourceFile(cp.addUtf8("SourceFile"), 2, cp.addUtf8(fileName), cp.getConstantPool()));
/*     */     }
/* 163 */     this.classNameIndex = cp.addClass(className);
/* 164 */     this.superclassNameIndex = cp.addClass(superClassName);
/* 165 */     if (interfaces != null) {
/* 166 */       Collections.addAll(this.interfaceList, interfaces);
/*     */     }
/*     */   }
/*     */   
/*     */   public void addAnnotationEntry(AnnotationEntryGen a) {
/* 171 */     this.annotationList.add(a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAttribute(Attribute a) {
/* 180 */     this.attributeList.add(a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addEmptyConstructor(int accessFlags) {
/* 191 */     InstructionList il = new InstructionList();
/* 192 */     il.append(InstructionConst.THIS);
/* 193 */     il.append(new INVOKESPECIAL(this.cp.addMethodref(this.superClassName, "<init>", "()V")));
/* 194 */     il.append(InstructionConst.RETURN);
/* 195 */     MethodGen mg = new MethodGen(accessFlags, Type.VOID, Type.NO_ARGS, null, "<init>", this.className, il, this.cp);
/* 196 */     mg.setMaxStack(1);
/* 197 */     addMethod(mg.getMethod());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addField(Field f) {
/* 206 */     this.fieldList.add(f);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addInterface(String name) {
/* 215 */     this.interfaceList.add(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addMethod(Method m) {
/* 224 */     this.methodList.add(m);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addObserver(ClassObserver o) {
/* 231 */     if (this.observers == null) {
/* 232 */       this.observers = new ArrayList<>();
/*     */     }
/* 234 */     this.observers.add(o);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object clone() {
/*     */     try {
/* 240 */       return super.clone();
/* 241 */     } catch (CloneNotSupportedException e) {
/* 242 */       throw new Error("Clone Not Supported");
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean containsField(Field f) {
/* 247 */     return this.fieldList.contains(f);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Field containsField(String name) {
/* 254 */     for (Field f : this.fieldList) {
/* 255 */       if (f.getName().equals(name)) {
/* 256 */         return f;
/*     */       }
/*     */     } 
/* 259 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Method containsMethod(String name, String signature) {
/* 266 */     for (Method m : this.methodList) {
/* 267 */       if (m.getName().equals(name) && m.getSignature().equals(signature)) {
/* 268 */         return m;
/*     */       }
/*     */     } 
/* 271 */     return null;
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
/* 282 */     return bcelComparator.equals(this, obj);
/*     */   }
/*     */ 
/*     */   
/*     */   public AnnotationEntryGen[] getAnnotationEntries() {
/* 287 */     return this.annotationList.<AnnotationEntryGen>toArray(AnnotationEntryGen.EMPTY_ARRAY);
/*     */   }
/*     */   
/*     */   public Attribute[] getAttributes() {
/* 291 */     return this.attributeList.<Attribute>toArray(Attribute.EMPTY_ARRAY);
/*     */   }
/*     */   
/*     */   public String getClassName() {
/* 295 */     return this.className;
/*     */   }
/*     */   
/*     */   public int getClassNameIndex() {
/* 299 */     return this.classNameIndex;
/*     */   }
/*     */   
/*     */   public ConstantPoolGen getConstantPool() {
/* 303 */     return this.cp;
/*     */   }
/*     */   
/*     */   public Field[] getFields() {
/* 307 */     return this.fieldList.<Field>toArray(Field.EMPTY_ARRAY);
/*     */   }
/*     */   
/*     */   public String getFileName() {
/* 311 */     return this.fileName;
/*     */   }
/*     */   
/*     */   public String[] getInterfaceNames() {
/* 315 */     return this.interfaceList.<String>toArray(ArrayUtils.EMPTY_STRING_ARRAY);
/*     */   }
/*     */   
/*     */   public int[] getInterfaces() {
/* 319 */     int size = this.interfaceList.size();
/* 320 */     int[] interfaces = new int[size];
/* 321 */     Arrays.setAll(interfaces, i -> this.cp.addClass(this.interfaceList.get(i)));
/* 322 */     return interfaces;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass getJavaClass() {
/* 329 */     int[] interfaces = getInterfaces();
/* 330 */     Field[] fields = getFields();
/* 331 */     Method[] methods = getMethods();
/* 332 */     Attribute[] attributes = null;
/* 333 */     if (this.annotationList.isEmpty()) {
/* 334 */       attributes = getAttributes();
/*     */     } else {
/*     */       
/* 337 */       Attribute[] annAttributes = AnnotationEntryGen.getAnnotationAttributes(this.cp, getAnnotationEntries());
/* 338 */       attributes = new Attribute[this.attributeList.size() + annAttributes.length];
/* 339 */       this.attributeList.toArray(attributes);
/* 340 */       System.arraycopy(annAttributes, 0, attributes, this.attributeList.size(), annAttributes.length);
/*     */     } 
/*     */     
/* 343 */     ConstantPool cp = this.cp.getFinalConstantPool();
/* 344 */     return new JavaClass(this.classNameIndex, this.superclassNameIndex, this.fileName, this.major, this.minor, getAccessFlags(), cp, interfaces, fields, methods, attributes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMajor() {
/* 352 */     return this.major;
/*     */   }
/*     */   
/*     */   public Method getMethodAt(int pos) {
/* 356 */     return this.methodList.get(pos);
/*     */   }
/*     */   
/*     */   public Method[] getMethods() {
/* 360 */     return this.methodList.<Method>toArray(Method.EMPTY_ARRAY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMinor() {
/* 367 */     return this.minor;
/*     */   }
/*     */   
/*     */   public String getSuperclassName() {
/* 371 */     return this.superClassName;
/*     */   }
/*     */   
/*     */   public int getSuperclassNameIndex() {
/* 375 */     return this.superclassNameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 385 */     return bcelComparator.hashCode(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeAttribute(Attribute a) {
/* 394 */     this.attributeList.remove(a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeField(Field f) {
/* 403 */     this.fieldList.remove(f);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeInterface(String name) {
/* 412 */     this.interfaceList.remove(name);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeMethod(Method m) {
/* 421 */     this.methodList.remove(m);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeObserver(ClassObserver o) {
/* 428 */     if (this.observers != null) {
/* 429 */       this.observers.remove(o);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void replaceField(Field old, Field newField) {
/* 437 */     if (newField == null) {
/* 438 */       throw new ClassGenException("Replacement method must not be null");
/*     */     }
/* 440 */     int i = this.fieldList.indexOf(old);
/* 441 */     if (i < 0) {
/* 442 */       this.fieldList.add(newField);
/*     */     } else {
/* 444 */       this.fieldList.set(i, newField);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void replaceMethod(Method old, Method newMethod) {
/* 452 */     if (newMethod == null) {
/* 453 */       throw new ClassGenException("Replacement method must not be null");
/*     */     }
/* 455 */     int i = this.methodList.indexOf(old);
/* 456 */     if (i < 0) {
/* 457 */       this.methodList.add(newMethod);
/*     */     } else {
/* 459 */       this.methodList.set(i, newMethod);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setClassName(String name) {
/* 464 */     this.className = Utility.pathToPackage(name);
/* 465 */     this.classNameIndex = this.cp.addClass(name);
/*     */   }
/*     */   
/*     */   public void setClassNameIndex(int classNameIndex) {
/* 469 */     this.classNameIndex = classNameIndex;
/* 470 */     this.className = Utility.pathToPackage(this.cp.getConstantPool().getConstantString(classNameIndex, (byte)7));
/*     */   }
/*     */   
/*     */   public void setConstantPool(ConstantPoolGen constantPool) {
/* 474 */     this.cp = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMajor(int major) {
/* 483 */     this.major = major;
/*     */   }
/*     */   
/*     */   public void setMethodAt(Method method, int pos) {
/* 487 */     this.methodList.set(pos, method);
/*     */   }
/*     */   
/*     */   public void setMethods(Method[] methods) {
/* 491 */     this.methodList.clear();
/* 492 */     Collections.addAll(this.methodList, methods);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMinor(int minor) {
/* 501 */     this.minor = minor;
/*     */   }
/*     */   
/*     */   public void setSuperclassName(String name) {
/* 505 */     this.superClassName = Utility.pathToPackage(name);
/* 506 */     this.superclassNameIndex = this.cp.addClass(name);
/*     */   }
/*     */   
/*     */   public void setSuperclassNameIndex(int superclassNameIndex) {
/* 510 */     this.superclassNameIndex = superclassNameIndex;
/* 511 */     this.superClassName = Utility.pathToPackage(this.cp.getConstantPool().getConstantString(superclassNameIndex, (byte)7));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private AnnotationEntryGen[] unpackAnnotations(Attribute[] attrs) {
/* 518 */     List<AnnotationEntryGen> annotationGenObjs = new ArrayList<>();
/* 519 */     for (Attribute attr : attrs) {
/* 520 */       if (attr instanceof RuntimeVisibleAnnotations) {
/* 521 */         RuntimeVisibleAnnotations rva = (RuntimeVisibleAnnotations)attr;
/* 522 */         rva.forEach(a -> annotationGenObjs.add(new AnnotationEntryGen(a, getConstantPool(), false)));
/* 523 */       } else if (attr instanceof RuntimeInvisibleAnnotations) {
/* 524 */         RuntimeInvisibleAnnotations ria = (RuntimeInvisibleAnnotations)attr;
/* 525 */         ria.forEach(a -> annotationGenObjs.add(new AnnotationEntryGen(a, getConstantPool(), false)));
/*     */       } 
/*     */     } 
/* 528 */     return annotationGenObjs.<AnnotationEntryGen>toArray(AnnotationEntryGen.EMPTY_ARRAY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/* 536 */     if (this.observers != null)
/* 537 */       for (ClassObserver observer : this.observers)
/* 538 */         observer.notify(this);  
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ClassGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */