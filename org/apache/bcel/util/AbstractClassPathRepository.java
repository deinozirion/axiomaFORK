/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import org.apache.bcel.classfile.ClassParser;
/*     */ import org.apache.bcel.classfile.JavaClass;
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
/*     */ abstract class AbstractClassPathRepository
/*     */   implements Repository
/*     */ {
/*     */   private final ClassPath classPath;
/*     */   
/*     */   AbstractClassPathRepository(ClassPath classPath) {
/*  41 */     this.classPath = classPath;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract void clear();
/*     */ 
/*     */   
/*     */   public abstract JavaClass findClass(String paramString);
/*     */ 
/*     */   
/*     */   public ClassPath getClassPath() {
/*  52 */     return this.classPath;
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
/*     */   public JavaClass loadClass(Class<?> clazz) throws ClassNotFoundException {
/*  67 */     String className = clazz.getName();
/*  68 */     JavaClass repositoryClass = findClass(className);
/*  69 */     if (repositoryClass != null) {
/*  70 */       return repositoryClass;
/*     */     }
/*  72 */     String name = className;
/*  73 */     int i = name.lastIndexOf('.');
/*  74 */     if (i > 0) {
/*  75 */       name = name.substring(i + 1);
/*     */     }
/*     */     
/*  78 */     try (InputStream clsStream = clazz.getResourceAsStream(name + ".class")) {
/*  79 */       return loadClass(clsStream, className);
/*  80 */     } catch (IOException e) {
/*  81 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private JavaClass loadClass(InputStream inputStream, String className) throws ClassNotFoundException {
/*     */     try {
/*  87 */       if (inputStream != null) {
/*  88 */         ClassParser parser = new ClassParser(inputStream, className);
/*  89 */         JavaClass clazz = parser.parse();
/*  90 */         storeClass(clazz);
/*  91 */         return clazz;
/*     */       } 
/*  93 */     } catch (IOException e) {
/*  94 */       throw new ClassNotFoundException("Exception while looking for class " + className + ": " + e, e);
/*     */     } 
/*  96 */     throw new ClassNotFoundException("ClassRepository could not load " + className);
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
/*     */   public JavaClass loadClass(String className) throws ClassNotFoundException {
/* 109 */     if (className == null || className.isEmpty()) {
/* 110 */       throw new IllegalArgumentException("Invalid class name " + className);
/*     */     }
/* 112 */     className = Utility.pathToPackage(className);
/* 113 */     JavaClass clazz = findClass(className);
/* 114 */     if (clazz != null) {
/* 115 */       return clazz;
/*     */     }
/* 117 */     try (InputStream inputStream = this.classPath.getInputStream(className)) {
/* 118 */       return loadClass(inputStream, className);
/* 119 */     } catch (IOException e) {
/* 120 */       throw new ClassNotFoundException("Exception while looking for class " + className + ": " + e, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public abstract void removeClass(JavaClass paramJavaClass);
/*     */   
/*     */   public abstract void storeClass(JavaClass paramJavaClass);
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\AbstractClassPathRepository.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */