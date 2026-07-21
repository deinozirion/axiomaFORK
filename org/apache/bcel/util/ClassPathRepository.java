/*    */ package org.apache.bcel.util;
/*    */ 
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
/*    */ public class ClassPathRepository
/*    */   extends AbstractClassPathRepository
/*    */ {
/* 33 */   private final Map<String, JavaClass> loadedClasses = new HashMap<>();
/*    */   
/*    */   public ClassPathRepository(ClassPath classPath) {
/* 36 */     super(classPath);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void clear() {
/* 44 */     this.loadedClasses.clear();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public JavaClass findClass(String className) {
/* 52 */     return this.loadedClasses.get(className);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void removeClass(JavaClass javaClass) {
/* 60 */     this.loadedClasses.remove(javaClass.getClassName());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void storeClass(JavaClass javaClass) {
/* 68 */     this.loadedClasses.put(javaClass.getClassName(), javaClass);
/* 69 */     javaClass.setRepository(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\ClassPathRepository.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */