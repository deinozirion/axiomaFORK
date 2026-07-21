/*    */ package org.apache.bcel.util;
/*    */ 
/*    */ import java.util.LinkedHashMap;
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
/*    */ 
/*    */ 
/*    */ public class LruCacheClassPathRepository
/*    */   extends AbstractClassPathRepository
/*    */ {
/*    */   private final LinkedHashMap<String, JavaClass> loadedClasses;
/*    */   
/*    */   public LruCacheClassPathRepository(ClassPath path, final int cacheSize) {
/* 39 */     super(path);
/*    */     
/* 41 */     if (cacheSize < 1) {
/* 42 */       throw new IllegalArgumentException("cacheSize must be a positive number.");
/*    */     }
/* 44 */     int initialCapacity = (int)(0.75D * cacheSize);
/* 45 */     boolean accessOrder = true;
/* 46 */     this.loadedClasses = new LinkedHashMap<String, JavaClass>(initialCapacity, cacheSize, true)
/*    */       {
/*    */         private static final long serialVersionUID = 1L;
/*    */ 
/*    */         
/*    */         protected boolean removeEldestEntry(Map.Entry<String, JavaClass> eldest) {
/* 52 */           return (size() > cacheSize);
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 59 */     this.loadedClasses.clear();
/*    */   }
/*    */ 
/*    */   
/*    */   public JavaClass findClass(String className) {
/* 64 */     return this.loadedClasses.get(className);
/*    */   }
/*    */ 
/*    */   
/*    */   public void removeClass(JavaClass javaClass) {
/* 69 */     this.loadedClasses.remove(javaClass.getClassName());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void storeClass(JavaClass javaClass) {
/* 75 */     this.loadedClasses.put(javaClass.getClassName(), javaClass);
/* 76 */     javaClass.setRepository(this);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\LruCacheClassPathRepository.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */