/*     */ package org.apache.bcel.generic;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import org.apache.bcel.classfile.Constant;
/*     */ import org.apache.bcel.classfile.ConstantCP;
/*     */ import org.apache.bcel.classfile.ConstantClass;
/*     */ import org.apache.bcel.classfile.ConstantDouble;
/*     */ import org.apache.bcel.classfile.ConstantDynamic;
/*     */ import org.apache.bcel.classfile.ConstantFieldref;
/*     */ import org.apache.bcel.classfile.ConstantFloat;
/*     */ import org.apache.bcel.classfile.ConstantInteger;
/*     */ import org.apache.bcel.classfile.ConstantInterfaceMethodref;
/*     */ import org.apache.bcel.classfile.ConstantInvokeDynamic;
/*     */ import org.apache.bcel.classfile.ConstantLong;
/*     */ import org.apache.bcel.classfile.ConstantMethodref;
/*     */ import org.apache.bcel.classfile.ConstantNameAndType;
/*     */ import org.apache.bcel.classfile.ConstantPool;
/*     */ import org.apache.bcel.classfile.ConstantString;
/*     */ import org.apache.bcel.classfile.ConstantUtf8;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConstantPoolGen
/*     */ {
/*     */   private static final int DEFAULT_BUFFER_SIZE = 256;
/*     */   private static final String METHODREF_DELIM = ":";
/*     */   private static final String IMETHODREF_DELIM = "#";
/*     */   private static final String FIELDREF_DELIM = "&";
/*     */   private static final String NAT_DELIM = "%";
/*     */   @Deprecated
/*     */   protected int size;
/*     */   @Deprecated
/*     */   protected Constant[] constants;
/*     */   @Deprecated
/*  78 */   protected int index = 1;
/*     */ 
/*     */   
/*  81 */   private final Map<String, Integer> stringTable = new HashMap<>();
/*     */   
/*  83 */   private final Map<String, Integer> classTable = new HashMap<>();
/*     */   
/*  85 */   private final Map<String, Integer> utf8Table = new HashMap<>();
/*     */   
/*  87 */   private final Map<String, Integer> natTable = new HashMap<>();
/*     */   
/*  89 */   private final Map<String, Integer> cpTable = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPoolGen() {
/*  95 */     this.size = 256;
/*  96 */     this.constants = new Constant[this.size];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPoolGen(Constant[] cs) {
/* 105 */     StringBuilder sb = new StringBuilder(256);
/*     */     
/* 107 */     this.size = Math.min(Math.max(256, cs.length + 64), 65536);
/* 108 */     this.constants = new Constant[this.size];
/*     */     
/* 110 */     System.arraycopy(cs, 0, this.constants, 0, cs.length);
/* 111 */     if (cs.length > 0) {
/* 112 */       this.index = cs.length;
/*     */     }
/*     */     
/* 115 */     for (int i = 1; i < this.index; i++) {
/* 116 */       Constant c = this.constants[i];
/* 117 */       if (c instanceof ConstantString) {
/* 118 */         ConstantString s = (ConstantString)c;
/* 119 */         ConstantUtf8 u8 = (ConstantUtf8)this.constants[s.getStringIndex()];
/* 120 */         String key = u8.getBytes();
/* 121 */         if (!this.stringTable.containsKey(key)) {
/* 122 */           this.stringTable.put(key, Integer.valueOf(i));
/*     */         }
/* 124 */       } else if (c instanceof ConstantClass) {
/* 125 */         ConstantClass s = (ConstantClass)c;
/* 126 */         ConstantUtf8 u8 = (ConstantUtf8)this.constants[s.getNameIndex()];
/* 127 */         String key = u8.getBytes();
/* 128 */         if (!this.classTable.containsKey(key)) {
/* 129 */           this.classTable.put(key, Integer.valueOf(i));
/*     */         }
/* 131 */       } else if (c instanceof ConstantNameAndType) {
/* 132 */         ConstantNameAndType n = (ConstantNameAndType)c;
/* 133 */         ConstantUtf8 u8 = (ConstantUtf8)this.constants[n.getNameIndex()];
/* 134 */         ConstantUtf8 u8_2 = (ConstantUtf8)this.constants[n.getSignatureIndex()];
/*     */         
/* 136 */         sb.append(u8.getBytes());
/* 137 */         sb.append("%");
/* 138 */         sb.append(u8_2.getBytes());
/* 139 */         String key = sb.toString();
/* 140 */         sb.delete(0, sb.length());
/*     */         
/* 142 */         if (!this.natTable.containsKey(key)) {
/* 143 */           this.natTable.put(key, Integer.valueOf(i));
/*     */         }
/* 145 */       } else if (c instanceof ConstantUtf8) {
/* 146 */         ConstantUtf8 u = (ConstantUtf8)c;
/* 147 */         String key = u.getBytes();
/* 148 */         if (!this.utf8Table.containsKey(key)) {
/* 149 */           this.utf8Table.put(key, Integer.valueOf(i));
/*     */         }
/* 151 */       } else if (c instanceof ConstantCP) {
/* 152 */         String className; ConstantCP m = (ConstantCP)c;
/*     */ 
/*     */ 
/*     */         
/* 156 */         if (c instanceof ConstantInvokeDynamic) {
/* 157 */           className = Integer.toString(((ConstantInvokeDynamic)m).getBootstrapMethodAttrIndex());
/* 158 */         } else if (c instanceof ConstantDynamic) {
/* 159 */           className = Integer.toString(((ConstantDynamic)m).getBootstrapMethodAttrIndex());
/*     */         } else {
/* 161 */           ConstantClass clazz = (ConstantClass)this.constants[m.getClassIndex()];
/* 162 */           ConstantUtf8 constantUtf8 = (ConstantUtf8)this.constants[clazz.getNameIndex()];
/* 163 */           className = Utility.pathToPackage(constantUtf8.getBytes());
/*     */         } 
/*     */         
/* 166 */         ConstantNameAndType n = (ConstantNameAndType)this.constants[m.getNameAndTypeIndex()];
/* 167 */         ConstantUtf8 u8 = (ConstantUtf8)this.constants[n.getNameIndex()];
/* 168 */         String methodName = u8.getBytes();
/* 169 */         u8 = (ConstantUtf8)this.constants[n.getSignatureIndex()];
/* 170 */         String signature = u8.getBytes();
/*     */ 
/*     */         
/* 173 */         String delim = ":";
/* 174 */         if (c instanceof ConstantInterfaceMethodref) {
/* 175 */           delim = "#";
/* 176 */         } else if (c instanceof ConstantFieldref) {
/* 177 */           delim = "&";
/*     */         } 
/*     */         
/* 180 */         sb.append(className);
/* 181 */         sb.append(delim);
/* 182 */         sb.append(methodName);
/* 183 */         sb.append(delim);
/* 184 */         sb.append(signature);
/* 185 */         String key = sb.toString();
/* 186 */         sb.delete(0, sb.length());
/*     */         
/* 188 */         if (!this.cpTable.containsKey(key)) {
/* 189 */           this.cpTable.put(key, Integer.valueOf(i));
/*     */         }
/*     */       } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPoolGen(ConstantPool cp) {
/* 223 */     this(cp.getConstantPool());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addArrayClass(ArrayType type) {
/* 234 */     return addClass_(type.getSignature());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addClass(ObjectType type) {
/* 244 */     return addClass(type.getClassName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addClass(String str) {
/* 254 */     return addClass_(str.replace('.', '/'));
/*     */   }
/*     */   
/*     */   private int addClass_(String clazz) {
/*     */     int cpRet;
/* 259 */     if ((cpRet = lookupClass(clazz)) != -1) {
/* 260 */       return cpRet;
/*     */     }
/* 262 */     adjustSize();
/* 263 */     ConstantClass c = new ConstantClass(addUtf8(clazz));
/* 264 */     int ret = this.index;
/* 265 */     this.constants[this.index++] = (Constant)c;
/* 266 */     return computeIfAbsent(this.classTable, clazz, ret); } public int addConstant(Constant c, ConstantPoolGen cp) { ConstantString constantString; ConstantClass s; ConstantNameAndType n; ConstantCP m;
/*     */     ConstantUtf8 u8;
/*     */     ConstantClass clazz;
/*     */     ConstantUtf8 u8_2;
/*     */     ConstantNameAndType constantNameAndType1;
/*     */     ConstantUtf8 constantUtf81;
/*     */     String className, name, signature;
/* 273 */     Constant[] constants = cp.getConstantPool().getConstantPool();
/* 274 */     switch (c.getTag()) {
/*     */       case 8:
/* 276 */         constantString = (ConstantString)c;
/* 277 */         u8 = (ConstantUtf8)constants[constantString.getStringIndex()];
/* 278 */         return addString(u8.getBytes());
/*     */       
/*     */       case 7:
/* 281 */         s = (ConstantClass)c;
/* 282 */         u8 = (ConstantUtf8)constants[s.getNameIndex()];
/* 283 */         return addClass(u8.getBytes());
/*     */       
/*     */       case 12:
/* 286 */         n = (ConstantNameAndType)c;
/* 287 */         u8 = (ConstantUtf8)constants[n.getNameIndex()];
/* 288 */         u8_2 = (ConstantUtf8)constants[n.getSignatureIndex()];
/* 289 */         return addNameAndType(u8.getBytes(), u8_2.getBytes());
/*     */       
/*     */       case 1:
/* 292 */         return addUtf8(((ConstantUtf8)c).getBytes());
/*     */       case 6:
/* 294 */         return addDouble(((ConstantDouble)c).getBytes());
/*     */       case 4:
/* 296 */         return addFloat(((ConstantFloat)c).getBytes());
/*     */       case 5:
/* 298 */         return addLong(((ConstantLong)c).getBytes());
/*     */       case 3:
/* 300 */         return addInteger(((ConstantInteger)c).getBytes());
/*     */       case 9:
/*     */       case 10:
/*     */       case 11:
/* 304 */         m = (ConstantCP)c;
/* 305 */         clazz = (ConstantClass)constants[m.getClassIndex()];
/* 306 */         constantNameAndType1 = (ConstantNameAndType)constants[m.getNameAndTypeIndex()];
/* 307 */         constantUtf81 = (ConstantUtf8)constants[clazz.getNameIndex()];
/* 308 */         className = Utility.pathToPackage(constantUtf81.getBytes());
/* 309 */         constantUtf81 = (ConstantUtf8)constants[constantNameAndType1.getNameIndex()];
/* 310 */         name = constantUtf81.getBytes();
/* 311 */         constantUtf81 = (ConstantUtf8)constants[constantNameAndType1.getSignatureIndex()];
/* 312 */         signature = constantUtf81.getBytes();
/* 313 */         switch (c.getTag()) {
/*     */           case 11:
/* 315 */             return addInterfaceMethodref(className, name, signature);
/*     */           case 10:
/* 317 */             return addMethodref(className, name, signature);
/*     */           case 9:
/* 319 */             return addFieldref(className, name, signature);
/*     */         } 
/* 321 */         throw new IllegalArgumentException("Unknown constant type " + c);
/*     */     } 
/*     */ 
/*     */     
/* 325 */     throw new IllegalArgumentException("Unknown constant type " + c); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addDouble(double n) {
/*     */     int ret;
/* 337 */     if ((ret = lookupDouble(n)) != -1) {
/* 338 */       return ret;
/*     */     }
/* 340 */     adjustSize();
/* 341 */     ret = this.index;
/* 342 */     this.constants[this.index] = (Constant)new ConstantDouble(n);
/* 343 */     this.index += 2;
/* 344 */     return ret;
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
/*     */   public int addFieldref(String className, String fieldName, String signature) {
/*     */     int cpRet;
/* 357 */     if ((cpRet = lookupFieldref(className, fieldName, signature)) != -1) {
/* 358 */       return cpRet;
/*     */     }
/* 360 */     adjustSize();
/* 361 */     int classIndex = addClass(className);
/* 362 */     int nameAndTypeIndex = addNameAndType(fieldName, signature);
/* 363 */     int ret = this.index;
/* 364 */     this.constants[this.index++] = (Constant)new ConstantFieldref(classIndex, nameAndTypeIndex);
/* 365 */     return computeIfAbsent(this.cpTable, className + "&" + fieldName + "&" + signature, ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addFloat(float n) {
/*     */     int ret;
/* 376 */     if ((ret = lookupFloat(n)) != -1) {
/* 377 */       return ret;
/*     */     }
/* 379 */     adjustSize();
/* 380 */     ret = this.index;
/* 381 */     this.constants[this.index++] = (Constant)new ConstantFloat(n);
/* 382 */     return ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addInteger(int n) {
/*     */     int ret;
/* 393 */     if ((ret = lookupInteger(n)) != -1) {
/* 394 */       return ret;
/*     */     }
/* 396 */     adjustSize();
/* 397 */     ret = this.index;
/* 398 */     this.constants[this.index++] = (Constant)new ConstantInteger(n);
/* 399 */     return ret;
/*     */   }
/*     */   
/*     */   public int addInterfaceMethodref(MethodGen method) {
/* 403 */     return addInterfaceMethodref(method.getClassName(), method.getName(), method.getSignature());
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
/*     */   public int addInterfaceMethodref(String className, String methodName, String signature) {
/*     */     int cpRet;
/* 416 */     if ((cpRet = lookupInterfaceMethodref(className, methodName, signature)) != -1) {
/* 417 */       return cpRet;
/*     */     }
/* 419 */     adjustSize();
/* 420 */     int classIndex = addClass(className);
/* 421 */     int nameAndTypeIndex = addNameAndType(methodName, signature);
/* 422 */     int ret = this.index;
/* 423 */     this.constants[this.index++] = (Constant)new ConstantInterfaceMethodref(classIndex, nameAndTypeIndex);
/* 424 */     return computeIfAbsent(this.cpTable, className + "#" + methodName + "#" + signature, ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addLong(long n) {
/*     */     int ret;
/* 435 */     if ((ret = lookupLong(n)) != -1) {
/* 436 */       return ret;
/*     */     }
/* 438 */     adjustSize();
/* 439 */     ret = this.index;
/* 440 */     this.constants[this.index] = (Constant)new ConstantLong(n);
/* 441 */     this.index += 2;
/* 442 */     return ret;
/*     */   }
/*     */   public int addMethodref(MethodGen method) {
/* 445 */     return addMethodref(method.getClassName(), method.getName(), method.getSignature());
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
/*     */   public int addMethodref(String className, String methodName, String signature) {
/*     */     int cpRet;
/* 458 */     if ((cpRet = lookupMethodref(className, methodName, signature)) != -1) {
/* 459 */       return cpRet;
/*     */     }
/* 461 */     adjustSize();
/* 462 */     int nameAndTypeIndex = addNameAndType(methodName, signature);
/* 463 */     int classIndex = addClass(className);
/* 464 */     int ret = this.index;
/* 465 */     this.constants[this.index++] = (Constant)new ConstantMethodref(classIndex, nameAndTypeIndex);
/* 466 */     return computeIfAbsent(this.cpTable, className + ":" + methodName + ":" + signature, ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addNameAndType(String name, String signature) {
/*     */     int ret;
/* 478 */     if ((ret = lookupNameAndType(name, signature)) != -1) {
/* 479 */       return ret;
/*     */     }
/* 481 */     adjustSize();
/* 482 */     int nameIndex = addUtf8(name);
/* 483 */     int signatureIndex = addUtf8(signature);
/* 484 */     ret = this.index;
/* 485 */     this.constants[this.index++] = (Constant)new ConstantNameAndType(nameIndex, signatureIndex);
/* 486 */     return computeIfAbsent(this.natTable, name + "%" + signature, ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addString(String str) {
/*     */     int ret;
/* 497 */     if ((ret = lookupString(str)) != -1) {
/* 498 */       return ret;
/*     */     }
/* 500 */     int utf8 = addUtf8(str);
/* 501 */     adjustSize();
/* 502 */     ConstantString s = new ConstantString(utf8);
/* 503 */     ret = this.index;
/* 504 */     this.constants[this.index++] = (Constant)s;
/* 505 */     return computeIfAbsent(this.stringTable, str, ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int addUtf8(String n) {
/*     */     int ret;
/* 516 */     if ((ret = lookupUtf8(n)) != -1) {
/* 517 */       return ret;
/*     */     }
/* 519 */     adjustSize();
/* 520 */     ret = this.index;
/* 521 */     this.constants[this.index++] = (Constant)new ConstantUtf8(n);
/* 522 */     return computeIfAbsent(this.utf8Table, n, ret);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void adjustSize() {
/* 530 */     if (this.index + 3 >= 65536) {
/* 531 */       throw new IllegalStateException("The number of constants " + (this.index + 3) + " is over the size of the constant pool: " + Character.MAX_VALUE);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 536 */     if (this.index + 3 >= this.size) {
/* 537 */       Constant[] cs = this.constants;
/* 538 */       this.size *= 2;
/*     */       
/* 540 */       this.size = Math.min(this.size, 65536);
/* 541 */       this.constants = new Constant[this.size];
/* 542 */       System.arraycopy(cs, 0, this.constants, 0, this.index);
/*     */     } 
/*     */   }
/*     */   
/*     */   private int computeIfAbsent(Map<String, Integer> map, String key, int value) {
/* 547 */     return ((Integer)map.computeIfAbsent(key, k -> Integer.valueOf(value))).intValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Constant getConstant(int i) {
/* 555 */     return this.constants[i];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool getConstantPool() {
/* 562 */     return new ConstantPool(this.constants);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConstantPool getFinalConstantPool() {
/* 569 */     return new ConstantPool(Arrays.<Constant>copyOf(this.constants, this.index));
/*     */   }
/*     */   
/*     */   private int getIndex(Map<String, Integer> map, String key) {
/* 573 */     return toIndex(map.get(key));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSize() {
/* 580 */     return this.index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lookupClass(String str) {
/* 590 */     return getIndex(this.classTable, str.replace('.', '/'));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lookupDouble(double n) {
/* 600 */     long bits = Double.doubleToLongBits(n);
/* 601 */     for (int i = 1; i < this.index; i++) {
/* 602 */       if (this.constants[i] instanceof ConstantDouble) {
/* 603 */         ConstantDouble c = (ConstantDouble)this.constants[i];
/* 604 */         if (Double.doubleToLongBits(c.getBytes()) == bits) {
/* 605 */           return i;
/*     */         }
/*     */       } 
/*     */     } 
/* 609 */     return -1;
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
/*     */   public int lookupFieldref(String className, String fieldName, String signature) {
/* 621 */     return getIndex(this.cpTable, className + "&" + fieldName + "&" + signature);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lookupFloat(float n) {
/* 631 */     int bits = Float.floatToIntBits(n);
/* 632 */     for (int i = 1; i < this.index; i++) {
/* 633 */       if (this.constants[i] instanceof ConstantFloat) {
/* 634 */         ConstantFloat c = (ConstantFloat)this.constants[i];
/* 635 */         if (Float.floatToIntBits(c.getBytes()) == bits) {
/* 636 */           return i;
/*     */         }
/*     */       } 
/*     */     } 
/* 640 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lookupInteger(int n) {
/* 650 */     for (int i = 1; i < this.index; i++) {
/* 651 */       if (this.constants[i] instanceof ConstantInteger) {
/* 652 */         ConstantInteger c = (ConstantInteger)this.constants[i];
/* 653 */         if (c.getBytes() == n) {
/* 654 */           return i;
/*     */         }
/*     */       } 
/*     */     } 
/* 658 */     return -1;
/*     */   }
/*     */   
/*     */   public int lookupInterfaceMethodref(MethodGen method) {
/* 662 */     return lookupInterfaceMethodref(method.getClassName(), method.getName(), method.getSignature());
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
/*     */   public int lookupInterfaceMethodref(String className, String methodName, String signature) {
/* 674 */     return getIndex(this.cpTable, className + "#" + methodName + "#" + signature);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lookupLong(long n) {
/* 684 */     for (int i = 1; i < this.index; i++) {
/* 685 */       if (this.constants[i] instanceof ConstantLong) {
/* 686 */         ConstantLong c = (ConstantLong)this.constants[i];
/* 687 */         if (c.getBytes() == n) {
/* 688 */           return i;
/*     */         }
/*     */       } 
/*     */     } 
/* 692 */     return -1;
/*     */   }
/*     */   
/*     */   public int lookupMethodref(MethodGen method) {
/* 696 */     return lookupMethodref(method.getClassName(), method.getName(), method.getSignature());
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
/*     */   public int lookupMethodref(String className, String methodName, String signature) {
/* 708 */     return getIndex(this.cpTable, className + ":" + methodName + ":" + signature);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lookupNameAndType(String name, String signature) {
/* 719 */     return getIndex(this.natTable, name + "%" + signature);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lookupString(String str) {
/* 729 */     return getIndex(this.stringTable, str);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int lookupUtf8(String n) {
/* 739 */     return getIndex(this.utf8Table, n);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setConstant(int i, Constant c) {
/* 749 */     this.constants[i] = c;
/*     */   }
/*     */   
/*     */   private int toIndex(Integer index) {
/* 753 */     return (index != null) ? index.intValue() : -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 761 */     StringBuilder buf = new StringBuilder();
/* 762 */     for (int i = 1; i < this.index; i++) {
/* 763 */       buf.append(i).append(")").append(this.constants[i]).append("\n");
/*     */     }
/* 765 */     return buf.toString();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\generic\ConstantPoolGen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */