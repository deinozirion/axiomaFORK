/*    */ package org.apache.bcel.util;
/*    */ 
/*    */ import java.lang.ref.SoftReference;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import org.apache.bcel.classfile.JavaClass;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MemorySensitiveClassPathRepository
/*    */   extends AbstractClassPathRepository
/*    */ {
/* 35 */   private final Map<String, SoftReference<JavaClass>> loadedClasses = new HashMap<>();
/*    */   
/*    */   public MemorySensitiveClassPathRepository(ClassPath path) {
/* 38 */     super(path);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void clear() {
/* 46 */     this.loadedClasses.clear();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public JavaClass findClass(String className) {
/* 54 */     SoftReference<JavaClass> ref = this.loadedClasses.get(className);
/* 55 */     if (ref == null) {
/* 56 */       return null;
/*    */     }
/* 58 */     return ref.get();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void removeClass(JavaClass clazz) {
/* 66 */     this.loadedClasses.remove(clazz.getClassName());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void storeClass(JavaClass clazz) {
/* 75 */     this.loadedClasses.put(clazz.getClassName(), new SoftReference<>(clazz));
/* 76 */     clazz.setRepository(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\MemorySensitiveClassPathRepository.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */