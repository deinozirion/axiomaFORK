/*     */ package org.apache.bcel.classfile;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.zip.ZipEntry;
/*     */ import java.util.zip.ZipFile;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ClassParser
/*     */ {
/*     */   private static final int BUFSIZE = 8192;
/*     */   private DataInputStream dataInputStream;
/*     */   private final boolean fileOwned;
/*     */   private final String fileName;
/*     */   private String zipFile;
/*     */   private int classNameIndex;
/*     */   private int superclassNameIndex;
/*     */   private int major;
/*     */   private int minor;
/*     */   private int accessFlags;
/*     */   private int[] interfaces;
/*     */   private ConstantPool constantPool;
/*     */   private Field[] fields;
/*     */   private Method[] methods;
/*     */   private Attribute[] attributes;
/*     */   private final boolean isZip;
/*     */   
/*     */   public ClassParser(InputStream inputStream, String fileName) {
/*  64 */     this.fileName = fileName;
/*  65 */     this.fileOwned = false;
/*  66 */     String clazz = inputStream.getClass().getName();
/*  67 */     this.isZip = (clazz.startsWith("java.util.zip.") || clazz.startsWith("java.util.jar."));
/*  68 */     if (inputStream instanceof DataInputStream) {
/*  69 */       this.dataInputStream = (DataInputStream)inputStream;
/*     */     } else {
/*  71 */       this.dataInputStream = new DataInputStream(new BufferedInputStream(inputStream, 8192));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassParser(String fileName) {
/*  81 */     this.isZip = false;
/*  82 */     this.fileName = fileName;
/*  83 */     this.fileOwned = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassParser(String zipFile, String fileName) {
/*  93 */     this.isZip = true;
/*  94 */     this.fileOwned = true;
/*  95 */     this.zipFile = zipFile;
/*  96 */     this.fileName = fileName;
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
/*     */   public JavaClass parse() throws IOException, ClassFormatException {
/* 109 */     ZipFile zip = null;
/*     */     try {
/* 111 */       if (this.fileOwned) {
/* 112 */         if (this.isZip) {
/* 113 */           zip = new ZipFile(this.zipFile);
/* 114 */           ZipEntry entry = zip.getEntry(this.fileName);
/*     */           
/* 116 */           if (entry == null) {
/* 117 */             throw new IOException("File " + this.fileName + " not found");
/*     */           }
/*     */           
/* 120 */           this.dataInputStream = new DataInputStream(new BufferedInputStream(zip.getInputStream(entry), 8192));
/*     */         } else {
/* 122 */           this.dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(this.fileName), 8192));
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 127 */       readID();
/*     */       
/* 129 */       readVersion();
/*     */ 
/*     */       
/* 132 */       readConstantPool();
/*     */       
/* 134 */       readClassInfo();
/*     */       
/* 136 */       readInterfaces();
/*     */ 
/*     */       
/* 139 */       readFields();
/*     */       
/* 141 */       readMethods();
/*     */       
/* 143 */       readAttributes();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     finally {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 160 */       if (this.fileOwned) {
/*     */         try {
/* 162 */           if (this.dataInputStream != null) {
/* 163 */             this.dataInputStream.close();
/*     */           }
/* 165 */         } catch (IOException iOException) {}
/*     */       }
/*     */ 
/*     */       
/*     */       try {
/* 170 */         if (zip != null) {
/* 171 */           zip.close();
/*     */         }
/* 173 */       } catch (IOException iOException) {}
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 178 */     return new JavaClass(this.classNameIndex, this.superclassNameIndex, this.fileName, this.major, this.minor, this.accessFlags, this.constantPool, this.interfaces, this.fields, this.methods, this.attributes, this.isZip ? 3 : 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readAttributes() throws IOException, ClassFormatException {
/* 189 */     int attributesCount = this.dataInputStream.readUnsignedShort();
/* 190 */     this.attributes = new Attribute[attributesCount];
/* 191 */     for (int i = 0; i < attributesCount; i++) {
/* 192 */       this.attributes[i] = Attribute.readAttribute(this.dataInputStream, this.constantPool);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readClassInfo() throws IOException, ClassFormatException {
/* 203 */     this.accessFlags = this.dataInputStream.readUnsignedShort();
/*     */ 
/*     */ 
/*     */     
/* 207 */     if ((this.accessFlags & 0x200) != 0) {
/* 208 */       this.accessFlags |= 0x400;
/*     */     }
/* 210 */     if ((this.accessFlags & 0x400) != 0 && (this.accessFlags & 0x10) != 0) {
/* 211 */       throw new ClassFormatException("Class " + this.fileName + " can't be both final and abstract");
/*     */     }
/* 213 */     this.classNameIndex = this.dataInputStream.readUnsignedShort();
/* 214 */     this.superclassNameIndex = this.dataInputStream.readUnsignedShort();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readConstantPool() throws IOException, ClassFormatException {
/* 224 */     this.constantPool = new ConstantPool(this.dataInputStream);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readFields() throws IOException, ClassFormatException {
/* 234 */     int fieldsCount = this.dataInputStream.readUnsignedShort();
/* 235 */     this.fields = new Field[fieldsCount];
/* 236 */     for (int i = 0; i < fieldsCount; i++) {
/* 237 */       this.fields[i] = new Field(this.dataInputStream, this.constantPool);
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
/*     */   private void readID() throws IOException, ClassFormatException {
/* 249 */     if (this.dataInputStream.readInt() != -889275714) {
/* 250 */       throw new ClassFormatException(this.fileName + " is not a Java .class file");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readInterfaces() throws IOException, ClassFormatException {
/* 261 */     int interfacesCount = this.dataInputStream.readUnsignedShort();
/* 262 */     this.interfaces = new int[interfacesCount];
/* 263 */     for (int i = 0; i < interfacesCount; i++) {
/* 264 */       this.interfaces[i] = this.dataInputStream.readUnsignedShort();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readMethods() throws IOException {
/* 275 */     int methodsCount = this.dataInputStream.readUnsignedShort();
/* 276 */     this.methods = new Method[methodsCount];
/* 277 */     for (int i = 0; i < methodsCount; i++) {
/* 278 */       this.methods[i] = new Method(this.dataInputStream, this.constantPool);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void readVersion() throws IOException, ClassFormatException {
/* 289 */     this.minor = this.dataInputStream.readUnsignedShort();
/* 290 */     this.major = this.dataInputStream.readUnsignedShort();
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\classfile\ClassParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */