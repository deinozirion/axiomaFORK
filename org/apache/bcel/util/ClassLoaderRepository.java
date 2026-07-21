/*     */ package org.apache.bcel.util;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import org.apache.bcel.classfile.ClassParser;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ClassLoaderRepository
/*     */   implements Repository
/*     */ {
/*     */   private final java.lang.ClassLoader loader;
/*  37 */   private final Map<String, JavaClass> loadedClasses = new HashMap<>();
/*     */   
/*     */   public ClassLoaderRepository(java.lang.ClassLoader loader) {
/*  40 */     this.loader = loader;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/*  48 */     this.loadedClasses.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass findClass(String className) {
/*  56 */     return this.loadedClasses.get(className);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ClassPath getClassPath() {
/*  64 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public JavaClass loadClass(Class<?> clazz) throws ClassNotFoundException {
/*  69 */     return loadClass(clazz.getName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JavaClass loadClass(String className) throws ClassNotFoundException {
/*  77 */     String classFile = className.replace('.', '/');
/*  78 */     JavaClass RC = findClass(className);
/*  79 */     if (RC != null) {
/*  80 */       return RC;
/*     */     }
/*  82 */     try (InputStream is = this.loader.getResourceAsStream(classFile + ".class")) {
/*  83 */       if (is == null) {
/*  84 */         throw new ClassNotFoundException(className + " not found.");
/*     */       }
/*  86 */       ClassParser parser = new ClassParser(is, className);
/*  87 */       RC = parser.parse();
/*  88 */       storeClass(RC);
/*  89 */       return RC;
/*  90 */     } catch (IOException e) {
/*  91 */       throw new ClassNotFoundException(className + " not found: " + e, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeClass(JavaClass clazz) {
/* 100 */     this.loadedClasses.remove(clazz.getClassName());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void storeClass(JavaClass clazz) {
/* 108 */     this.loadedClasses.put(clazz.getClassName(), clazz);
/* 109 */     clazz.setRepository(this);
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ClassLoaderRepository.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */