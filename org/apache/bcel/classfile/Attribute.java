/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.DataOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import org.apache.bcel.Const;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Attribute
/*     */   implements Cloneable, Node
/*     */ {
/*  47 */   private static final boolean debug = Boolean.getBoolean(Attribute.class.getCanonicalName() + ".debug");
/*     */   
/*  49 */   private static final Map<String, Object> READERS = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  56 */   public static final Attribute[] EMPTY_ARRAY = new Attribute[0];
/*     */   @java.lang.Deprecated
/*     */   protected int name_index;
/*     */   @java.lang.Deprecated
/*     */   protected int length;
/*     */   @java.lang.Deprecated
/*     */   protected byte tag;
/*     */   @java.lang.Deprecated
/*     */   protected ConstantPool constant_pool;
/*     */   
/*     */   @java.lang.Deprecated
/*     */   public static void addAttributeReader(String name, AttributeReader attributeReader) {
/*  68 */     READERS.put(name, attributeReader);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void addAttributeReader(String name, UnknownAttributeReader unknownAttributeReader) {
/*  79 */     READERS.put(name, unknownAttributeReader);
/*     */   }
/*     */   
/*     */   protected static void println(String msg) {
/*  83 */     if (debug) {
/*  84 */       System.err.println(msg);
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
/*     */   public static Attribute readAttribute(DataInput file, ConstantPool constantPool) throws IOException {
/*     */     Object r;
/* 102 */     byte tag = -1;
/*     */     
/* 104 */     int nameIndex = file.readUnsignedShort();
/* 105 */     String name = constantPool.getConstantUtf8(nameIndex).getBytes();
/*     */ 
/*     */     
/* 108 */     int length = file.readInt();
/*     */     
/*     */     byte i;
/* 111 */     for (i = 0; i < 27; i = (byte)(i + 1)) {
/* 112 */       if (name.equals(Const.getAttributeName(i))) {
/* 113 */         tag = i;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     switch (tag) {
/*     */       case -1:
/* 121 */         r = READERS.get(name);
/* 122 */         if (r instanceof UnknownAttributeReader) {
/* 123 */           return ((UnknownAttributeReader)r).createAttribute(nameIndex, length, file, constantPool);
/*     */         }
/* 125 */         return new Unknown(nameIndex, length, file, constantPool);
/*     */       case 1:
/* 127 */         return new ConstantValue(nameIndex, length, file, constantPool);
/*     */       case 0:
/* 129 */         return new SourceFile(nameIndex, length, file, constantPool);
/*     */       case 2:
/* 131 */         return new Code(nameIndex, length, file, constantPool);
/*     */       case 3:
/* 133 */         return new ExceptionTable(nameIndex, length, file, constantPool);
/*     */       case 4:
/* 135 */         return new LineNumberTable(nameIndex, length, file, constantPool);
/*     */       case 5:
/* 137 */         return new LocalVariableTable(nameIndex, length, file, constantPool);
/*     */       case 6:
/* 139 */         return new InnerClasses(nameIndex, length, file, constantPool);
/*     */       case 7:
/* 141 */         return new Synthetic(nameIndex, length, file, constantPool);
/*     */       case 8:
/* 143 */         return new Deprecated(nameIndex, length, file, constantPool);
/*     */       case 9:
/* 145 */         return new PMGClass(nameIndex, length, file, constantPool);
/*     */       case 10:
/* 147 */         return new Signature(nameIndex, length, file, constantPool);
/*     */ 
/*     */       
/*     */       case 11:
/* 151 */         println("Warning: Obsolete StackMap attribute ignored.");
/* 152 */         return new Unknown(nameIndex, length, file, constantPool);
/*     */       case 12:
/* 154 */         return new RuntimeVisibleAnnotations(nameIndex, length, file, constantPool);
/*     */       case 13:
/* 156 */         return new RuntimeInvisibleAnnotations(nameIndex, length, file, constantPool);
/*     */       case 14:
/* 158 */         return new RuntimeVisibleParameterAnnotations(nameIndex, length, file, constantPool);
/*     */       case 15:
/* 160 */         return new RuntimeInvisibleParameterAnnotations(nameIndex, length, file, constantPool);
/*     */       case 16:
/* 162 */         return new AnnotationDefault(nameIndex, length, file, constantPool);
/*     */       case 17:
/* 164 */         return new LocalVariableTypeTable(nameIndex, length, file, constantPool);
/*     */       case 18:
/* 166 */         return new EnclosingMethod(nameIndex, length, file, constantPool);
/*     */ 
/*     */       
/*     */       case 19:
/* 170 */         return new StackMap(nameIndex, length, file, constantPool);
/*     */       case 20:
/* 172 */         return new BootstrapMethods(nameIndex, length, file, constantPool);
/*     */       case 21:
/* 174 */         return new MethodParameters(nameIndex, length, file, constantPool);
/*     */       case 22:
/* 176 */         return new Module(nameIndex, length, file, constantPool);
/*     */       case 23:
/* 178 */         return new ModulePackages(nameIndex, length, file, constantPool);
/*     */       case 24:
/* 180 */         return new ModuleMainClass(nameIndex, length, file, constantPool);
/*     */       case 25:
/* 182 */         return new NestHost(nameIndex, length, file, constantPool);
/*     */       case 26:
/* 184 */         return new NestMembers(nameIndex, length, file, constantPool);
/*     */     } 
/*     */     
/* 187 */     throw new IllegalStateException("Unrecognized attribute type tag parsed: " + tag);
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
/*     */   public static Attribute readAttribute(DataInputStream file, ConstantPool constantPool) throws IOException {
/* 204 */     return readAttribute(file, constantPool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void removeAttributeReader(String name) {
/* 213 */     READERS.remove(name);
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
/*     */   protected Attribute(byte tag, int nameIndex, int length, ConstantPool constantPool) {
/* 241 */     this.tag = tag;
/* 242 */     this.name_index = nameIndex;
/* 243 */     this.length = length;
/* 244 */     this.constant_pool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract void accept(Visitor paramVisitor);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object clone() {
/* 263 */     Attribute attr = null;
/*     */     try {
/* 265 */       attr = (Attribute)super.clone();
/* 266 */     } catch (CloneNotSupportedException e) {
/* 267 */       throw new Error("Clone Not Supported");
/*     */     } 
/* 269 */     return attr;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract Attribute copy(ConstantPool paramConstantPool);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(DataOutputStream file) throws IOException {
/* 284 */     file.writeShort(this.name_index);
/* 285 */     file.writeInt(this.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final ConstantPool getConstantPool() {
/* 293 */     return this.constant_pool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getLength() {
/* 300 */     return this.length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 308 */     return this.constant_pool.getConstantUtf8(this.name_index).getBytes();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getNameIndex() {
/* 315 */     return this.name_index;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final byte getTag() {
/* 322 */     return this.tag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setConstantPool(ConstantPool constantPool) {
/* 330 */     this.constant_pool = constantPool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setLength(int length) {
/* 337 */     this.length = length;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setNameIndex(int nameIndex) {
/* 344 */     this.name_index = nameIndex;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 352 */     return Const.getAttributeName(this.tag);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\Attribute.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */