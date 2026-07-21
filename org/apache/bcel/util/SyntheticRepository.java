/*    */ package org.apache.bcel.util;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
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
/*    */ public class SyntheticRepository
/*    */   extends MemorySensitiveClassPathRepository
/*    */ {
/* 36 */   private static final Map<ClassPath, SyntheticRepository> MAP = new HashMap<>();
/*    */   
/*    */   public static SyntheticRepository getInstance() {
/* 39 */     return getInstance(ClassPath.SYSTEM_CLASS_PATH);
/*    */   }
/*    */   
/*    */   public static SyntheticRepository getInstance(ClassPath classPath) {
/* 43 */     return MAP.computeIfAbsent(classPath, SyntheticRepository::new);
/*    */   }
/*    */   
/*    */   private SyntheticRepository(ClassPath path) {
/* 47 */     super(path);
/*    */   }
/*    */ }


/* Location:              D:\Program Files (x86)\MultiMC\instances\1.21.4\.minecraft\mods\Axiom-5.0.1-for-MC1.21.4.jar!\org\apache\bce\\util\SyntheticRepository.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */