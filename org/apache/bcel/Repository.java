/*     */ package org.apache.bcel;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import org.apache.bcel.classfile.JavaClass;
/*     */ import org.apache.bcel.util.ClassPath;
/*     */ import org.apache.bcel.util.Repository;
/*     */ import org.apache.bcel.util.SyntheticRepository;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Repository
/*     */ {
/*  34 */   private static Repository repository = (Repository)SyntheticRepository.getInstance();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JavaClass addClass(JavaClass clazz) {
/*  42 */     JavaClass old = repository.findClass(clazz.getClassName());
/*  43 */     repository.storeClass(clazz);
/*  44 */     return old;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void clearCache() {
/*  51 */     repository.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JavaClass[] getInterfaces(JavaClass clazz) throws ClassNotFoundException {
/*  60 */     return clazz.getAllInterfaces();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JavaClass[] getInterfaces(String className) throws ClassNotFoundException {
/*  70 */     return getInterfaces(lookupClass(className));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Repository getRepository() {
/*  77 */     return repository;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JavaClass[] getSuperClasses(JavaClass clazz) throws ClassNotFoundException {
/*  85 */     return clazz.getSuperClasses();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JavaClass[] getSuperClasses(String className) throws ClassNotFoundException {
/*  93 */     return getSuperClasses(lookupClass(className));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean implementationOf(JavaClass clazz, JavaClass inter) throws ClassNotFoundException {
/* 101 */     return clazz.implementationOf(inter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean implementationOf(JavaClass clazz, String inter) throws ClassNotFoundException {
/* 109 */     return implementationOf(clazz, lookupClass(inter));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean implementationOf(String clazz, JavaClass inter) throws ClassNotFoundException {
/* 117 */     return implementationOf(lookupClass(clazz), inter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean implementationOf(String clazz, String inter) throws ClassNotFoundException {
/* 125 */     return implementationOf(lookupClass(clazz), lookupClass(inter));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean instanceOf(JavaClass clazz, JavaClass superclass) throws ClassNotFoundException {
/* 135 */     return clazz.instanceOf(superclass);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean instanceOf(JavaClass clazz, String superclass) throws ClassNotFoundException {
/* 143 */     return instanceOf(clazz, lookupClass(superclass));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean instanceOf(String clazz, JavaClass superclass) throws ClassNotFoundException {
/* 151 */     return instanceOf(lookupClass(clazz), superclass);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean instanceOf(String clazz, String superclass) throws ClassNotFoundException {
/* 159 */     return instanceOf(lookupClass(clazz), lookupClass(superclass));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JavaClass lookupClass(Class<?> clazz) throws ClassNotFoundException {
/* 170 */     return repository.loadClass(clazz);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JavaClass lookupClass(String className) throws ClassNotFoundException {
/* 180 */     return repository.loadClass(className);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ClassPath.ClassFile lookupClassFile(String className) {
/* 188 */     try (ClassPath path = repository.getClassPath()) {
/* 189 */       if (path == null) {
/* 190 */         return null;
/*     */       }
/* 192 */       return path.getClassFile(className);
/* 193 */     } catch (IOException e) {
/* 194 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void removeClass(JavaClass clazz) {
/* 202 */     repository.removeClass(clazz);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void removeClass(String clazz) {
/* 209 */     repository.removeClass(repository.findClass(clazz));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setRepository(Repository rep) {
/* 216 */     repository = rep;
/*     */   }
/*     */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bcel\Repository.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */